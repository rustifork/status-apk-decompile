package com.mixpanel.android.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.mixpanel.android.util.MPConstants;
import com.mixpanel.android.util.RemoteService;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes14.dex */
public class HttpService implements RemoteService {
    private static final String CONTENT_ENCODING_HEADER = "Content-Encoding";
    private static final String GZIP_CONTENT_TYPE_HEADER = "gzip";
    private static final int HTTP_OUTPUT_STREAM_BUFFER_SIZE = 8192;
    private static final String LOGTAG = "MixpanelAPI.Message";
    private static final int MAX_UNAVAILABLE_HTTP_RESPONSE_CODE = 599;
    private static final int MIN_UNAVAILABLE_HTTP_RESPONSE_CODE = 500;
    private String mBackupHost;
    private boolean mIsServerBlocked;
    private String mServerHost;
    private final MixpanelNetworkErrorListener networkErrorListener;
    private final boolean shouldGzipRequestPayload;

    boolean isServerBlocked() {
        return this.mIsServerBlocked;
    }

    public HttpService(boolean z, MixpanelNetworkErrorListener mixpanelNetworkErrorListener, String str, String str2) {
        this.shouldGzipRequestPayload = z;
        this.networkErrorListener = mixpanelNetworkErrorListener;
        this.mBackupHost = str;
        this.mServerHost = TextUtils.isEmpty(str2) ? MPConstants.URL.DEFAULT_SERVER_HOST : str2;
    }

    public HttpService(boolean z, MixpanelNetworkErrorListener mixpanelNetworkErrorListener) {
        this(z, mixpanelNetworkErrorListener, null, null);
    }

    public HttpService() {
        this(false, null, null, null);
    }

    public void setBackupHost(String str) {
        this.mBackupHost = str;
    }

    @Override // com.mixpanel.android.util.RemoteService
    public void checkIsServerBlocked() {
        new Thread(new Runnable() { // from class: com.mixpanel.android.util.HttpService$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.checkIsServerBlockedSync();
            }
        }).start();
    }

    void checkIsServerBlockedSync() {
        String str = this.mServerHost;
        String str2 = this.mBackupHost;
        try {
            long jNanoTime = System.nanoTime();
            InetAddress byName = InetAddress.getByName(str);
            if (!isHostBlocked(byName)) {
                this.mIsServerBlocked = false;
                return;
            }
            String str3 = str + " is blocked";
            boolean zIsHostBlocked = true;
            if (!TextUtils.isEmpty(str2)) {
                try {
                    zIsHostBlocked = isHostBlocked(InetAddress.getByName(str2));
                    if (zIsHostBlocked) {
                        str3 = str + " and " + str2 + " are blocked";
                    }
                } catch (Exception unused) {
                    str3 = str + " is blocked, backup check failed";
                }
            }
            this.mIsServerBlocked = zIsHostBlocked;
            if (!zIsHostBlocked) {
                MPLog.v(LOGTAG, "Primary host blocked, but backup host is available.");
            } else {
                MPLog.v(LOGTAG, "AdBlocker is enabled. " + str3);
                onNetworkError(null, str, byName.getHostAddress(), jNanoTime, -1L, -1L, new IOException(str3));
            }
        } catch (Exception e) {
            MPLog.v(LOGTAG, "Primary server blocked-check failed, not assuming blocked", e);
        }
    }

    private boolean isHostBlocked(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress();
    }

    @Override // com.mixpanel.android.util.RemoteService
    public boolean isOnline(Context context, OfflineMode offlineMode) {
        if (this.mIsServerBlocked || onOfflineMode(offlineMode)) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                MPLog.v(LOGTAG, "A default network has not been set so we cannot be certain whether we are offline");
                return true;
            }
            boolean zIsConnectedOrConnecting = activeNetworkInfo.isConnectedOrConnecting();
            MPLog.v(LOGTAG, "ConnectivityManager says we " + (zIsConnectedOrConnecting ? "are" : "are not") + " online");
            return zIsConnectedOrConnecting;
        } catch (SecurityException unused) {
            MPLog.v(LOGTAG, "Don't have permission to check connectivity, will assume we are online");
            return true;
        }
    }

    private boolean onOfflineMode(OfflineMode offlineMode) {
        if (offlineMode != null) {
            try {
                if (offlineMode.isOffline()) {
                    return true;
                }
            } catch (Exception e) {
                MPLog.v(LOGTAG, "Client State should not throw exception, will assume is not on offline mode", e);
            }
        }
        return false;
    }

    @Override // com.mixpanel.android.util.RemoteService
    public RemoteService.RequestResult performRequest(String str, ProxyServerInteractor proxyServerInteractor, Map<String, Object> map, Map<String, String> map2, byte[] bArr, SSLSocketFactory sSLSocketFactory) throws RemoteService.ServiceUnavailableException, IOException {
        return performRequest(RemoteService.HttpMethod.POST, str, proxyServerInteractor, map, map2, bArr, sSLSocketFactory);
    }

    @Override // com.mixpanel.android.util.RemoteService
    public RemoteService.RequestResult performRequest(RemoteService.HttpMethod httpMethod, String str, ProxyServerInteractor proxyServerInteractor, Map<String, Object> map, Map<String, String> map2, byte[] bArr, SSLSocketFactory sSLSocketFactory) throws RemoteService.ServiceUnavailableException, IOException {
        Exception exc = null;
        int i = 0;
        while (i < 3) {
            InternalRequestResult internalRequestResultTryRequestWithHost = tryRequestWithHost(httpMethod, str, "Primary", proxyServerInteractor, map, map2, bArr, sSLSocketFactory);
            if (internalRequestResultTryRequestWithHost.success) {
                return RemoteService.RequestResult.success(internalRequestResultTryRequestWithHost.response, internalRequestResultTryRequestWithHost.requestUrl);
            }
            if (internalRequestResultTryRequestWithHost.isClientError) {
                throw ((RemoteService.ClientErrorException) internalRequestResultTryRequestWithHost.exception);
            }
            exc = internalRequestResultTryRequestWithHost.exception;
            String str2 = this.mBackupHost;
            if (str2 != null && !str2.isEmpty()) {
                String strReplaceHost = replaceHost(str, this.mBackupHost);
                if (strReplaceHost.equals(str)) {
                    MPLog.w(LOGTAG, "Failed to replace host for backup, skipping backup attempt");
                } else {
                    MPLog.v(LOGTAG, "Primary failed, trying backup: " + strReplaceHost);
                    InternalRequestResult internalRequestResultTryRequestWithHost2 = tryRequestWithHost(httpMethod, strReplaceHost, "Backup", proxyServerInteractor, map, map2, bArr, sSLSocketFactory);
                    if (internalRequestResultTryRequestWithHost2.success) {
                        return RemoteService.RequestResult.success(internalRequestResultTryRequestWithHost2.response, internalRequestResultTryRequestWithHost2.requestUrl);
                    }
                    if (internalRequestResultTryRequestWithHost2.isClientError) {
                        throw ((RemoteService.ClientErrorException) internalRequestResultTryRequestWithHost2.exception);
                    }
                    exc = internalRequestResultTryRequestWithHost2.exception;
                    MPLog.w(LOGTAG, "Backup also failed: " + internalRequestResultTryRequestWithHost2.exception.getMessage());
                }
            }
            i++;
            if (i < 3) {
                MPLog.d(LOGTAG, "Attempt " + i + " failed, retrying...");
                try {
                    Thread.sleep(i * 100);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        MPLog.e(LOGTAG, httpMethod + " request to " + str + " failed after " + i + " attempts");
        if (exc instanceof RemoteService.ServiceUnavailableException) {
            throw ((RemoteService.ServiceUnavailableException) exc);
        }
        if (exc instanceof IOException) {
            throw ((IOException) exc);
        }
        if (exc != null) {
            throw new IOException(httpMethod + " request failed after " + i + " attempts", exc);
        }
        throw new IOException(httpMethod + " request failed after " + i + " attempts");
    }

    private String replaceHost(String str, String str2) {
        try {
            URL url = new URL(str);
            return new URL(url.getProtocol(), str2, url.getPort(), url.getFile()).toString();
        } catch (Exception e) {
            MPLog.e(LOGTAG, "Failed to replace host", e);
            return str;
        }
    }

    private InternalRequestResult tryRequestWithHost(RemoteService.HttpMethod httpMethod, String str, String str2, ProxyServerInteractor proxyServerInteractor, Map<String, Object> map, Map<String, String> map2, byte[] bArr, SSLSocketFactory sSLSocketFactory) {
        try {
            byte[] bArrPerformSingleRequest = performSingleRequest(httpMethod, str, proxyServerInteractor, map, map2, bArr, sSLSocketFactory);
            if (bArrPerformSingleRequest == null) {
                MPLog.v(LOGTAG, str2 + " request returned null response");
                return InternalRequestResult.failure(new IOException(str2 + " host returned null response"), false, str);
            }
            return InternalRequestResult.success(bArrPerformSingleRequest, str);
        } catch (RemoteService.ClientErrorException e) {
            MPLog.w(LOGTAG, "Client error from " + str2 + " host, not attempting backup: " + e.getMessage());
            return InternalRequestResult.failure(e, true, str);
        } catch (IOException e2) {
            MPLog.v(LOGTAG, str2 + " request failed: " + e2.getMessage());
            return InternalRequestResult.failure(e2, false, str);
        } catch (Exception e3) {
            MPLog.v(LOGTAG, str2 + " request failed with exception: " + e3.getMessage());
            return InternalRequestResult.failure(e3, false, str);
        }
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private byte[] performSingleRequest(com.mixpanel.android.util.RemoteService.HttpMethod r22, java.lang.String r23, com.mixpanel.android.util.ProxyServerInteractor r24, java.util.Map<java.lang.String, java.lang.Object> r25, java.util.Map<java.lang.String, java.lang.String> r26, byte[] r27, javax.net.ssl.SSLSocketFactory r28) throws com.mixpanel.android.util.RemoteService.ServiceUnavailableException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1869
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.util.HttpService.performSingleRequest(com.mixpanel.android.util.RemoteService$HttpMethod, java.lang.String, com.mixpanel.android.util.ProxyServerInteractor, java.util.Map, java.util.Map, byte[], javax.net.ssl.SSLSocketFactory):byte[]");
    }

    private void onNetworkError(HttpURLConnection httpURLConnection, String str, String str2, long j, long j2, long j3, Exception exc) {
        if (this.networkErrorListener != null) {
            long millis = TimeUnit.NANOSECONDS.toMillis(Math.max(0L, System.nanoTime() - j));
            int responseCode = -1;
            String responseMessage = "";
            if (httpURLConnection != null) {
                try {
                    responseCode = httpURLConnection.getResponseCode();
                    responseMessage = httpURLConnection.getResponseMessage();
                } catch (Exception e) {
                    MPLog.w(LOGTAG, "Could not retrieve response code/message after error", e);
                }
            }
            try {
                this.networkErrorListener.onNetworkError(str, str2 == null ? "N/A" : str2, millis, Math.max(-1L, j2), Math.max(-1L, j3), responseCode, responseMessage, exc);
            } catch (Exception e2) {
                MPLog.e(LOGTAG, "Network error listener threw an exception", e2);
            }
        }
    }

    private OutputStream getBufferedOutputStream(OutputStream outputStream) throws IOException {
        if (this.shouldGzipRequestPayload) {
            return new GZIPOutputStream(new BufferedOutputStream(outputStream), 8192);
        }
        return new BufferedOutputStream(outputStream);
    }

    private static boolean isProxyRequest(String str) {
        return !str.toLowerCase().contains(MPConstants.URL.MIXPANEL_API.toLowerCase());
    }

    private static byte[] slurp(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr, 0, 8192);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    private static class InternalRequestResult {
        final Exception exception;
        final boolean isClientError;
        final String requestUrl;
        final byte[] response;
        final boolean success;

        private InternalRequestResult(byte[] bArr, String str) {
            this.response = bArr;
            this.requestUrl = str;
            this.exception = null;
            this.isClientError = false;
            this.success = true;
        }

        private InternalRequestResult(Exception exc, boolean z, String str) {
            this.response = null;
            this.requestUrl = str;
            this.exception = exc;
            this.isClientError = z;
            this.success = false;
        }

        static InternalRequestResult success(byte[] bArr, String str) {
            return new InternalRequestResult(bArr, str);
        }

        static InternalRequestResult failure(Exception exc, boolean z, String str) {
            return new InternalRequestResult(exc, z, str);
        }
    }
}
