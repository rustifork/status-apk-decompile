package com.mbridge.msdk.foundation.download.core;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.DownloadResponse;
import com.mbridge.msdk.foundation.download.DownloadStatus;
import com.mbridge.msdk.foundation.download.core.DownloaderReporter;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.download.utils.Utils;
import com.mbridge.msdk.foundation.same.d;
import com.mbridge.msdk.foundation.same.net.MBridgeHostnameVerifier;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.b0;
import com.mbridge.msdk.thrid.okhttp.c;
import com.mbridge.msdk.thrid.okhttp.v;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.tracker.network.p;
import com.mbridge.msdk.tracker.network.toolbox.OKHTTPEventListener;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes13.dex */
class OkHTTPFileDownloadTask implements IDownloadTask {
    private static final String CLOSE = "close";
    private static final String CONNECTION = "Connection";
    private static final String FORMAT_RANGE = "bytes=%d-";
    private static final String RESPONSE_BODY_IS_NULL = "response body is null";
    private static final String RESPONSE_CODE = "responseCode ";
    private static final String RESPONSE_CONTENT_LENGTH_IS_NULL = "response content length is null";
    private static final String RESPONSE_INPUTSTREAM_IS_NULL = "response inputStream is null";
    private static final String RESPONSE_IS_NULL = "response is null";
    private final IDatabaseHelper _databaseHelper;
    private volatile DownloadMessage _downloadMessage;
    private DownloadModel _downloadModel;
    private final DownloadRequest _downloadRequest;
    private DownloadResponse _downloadResponse;
    private DownloaderReporter.Builder _downloaderReporter;
    private String _etag = "";
    private InputStream _inputStream;
    private DownloadFileOutputStream _outputStream;
    private b0 _responseBody;
    private p monitor;

    private OkHTTPFileDownloadTask(DownloadRequest downloadRequest, DownloadModel downloadModel, IDatabaseHelper iDatabaseHelper, DownloadMessage downloadMessage, DownloaderReporter.Builder builder) {
        this._downloadRequest = downloadRequest;
        this._downloadModel = downloadModel;
        this._databaseHelper = iDatabaseHelper;
        this._downloadMessage = downloadMessage;
        this._downloaderReporter = builder;
    }

    public static IDownloadTask create(DownloadRequest downloadRequest, DownloadModel downloadModel, IDatabaseHelper iDatabaseHelper, DownloadMessage downloadMessage, DownloaderReporter.Builder builder) {
        if (Objects.isNull(builder)) {
            builder = new DownloaderReporter.Builder(DownloadCommon.DOWNLOAD_REPORT_KEY);
        }
        return new OkHTTPFileDownloadTask(downloadRequest, downloadModel, iDatabaseHelper, downloadMessage, builder);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0123 A[PHI: r2 r3
      0x0123: PHI (r2v7 java.security.MessageDigest) = (r2v6 java.security.MessageDigest), (r2v40 java.security.MessageDigest), (r2v40 java.security.MessageDigest) binds: [B:24:0x0114, B:15:0x00fc, B:17:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r3v4 java.lang.String) = (r3v3 java.lang.String), (r3v27 java.lang.String), (r3v27 java.lang.String) binds: [B:24:0x0114, B:15:0x00fc, B:17:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private DownloadResponse handleInputStream(String str, String str2, String str3, String str4) throws IllegalAccessException, IOException {
        String str5;
        DownloadResponse downloadResponse;
        boolean z;
        String str6;
        String str7;
        String md5;
        MessageDigest messageDigest;
        String str8;
        boolean z2;
        DownloadResponse downloadResponse2;
        String str9;
        DownloadResponse downloadResponse3;
        DownloadResponse downloadResponse4 = new DownloadResponse();
        if (Objects.isNull(this._downloadModel)) {
            String downloadId = this._downloadRequest.getDownloadId();
            String downloadUrl = this._downloadMessage.getDownloadUrl();
            String resourceUrl = this._downloadMessage.getResourceUrl();
            String saveFileName = this._downloadMessage.getSaveFileName();
            long totalBytes = this._downloadRequest.getTotalBytes();
            int downloadRate = this._downloadMessage.getDownloadRate();
            DownloadResourceType downloadResourceType = this._downloadMessage.getDownloadResourceType();
            downloadResponse = downloadResponse4;
            z = true;
            str6 = "";
            str7 = IDownloadTask.TAG;
            DownloadModel downloadModelCreate = DownloadModel.create(downloadId, downloadUrl, resourceUrl, str4, str2, saveFileName, totalBytes, 0L, downloadRate, 1, downloadResourceType);
            str5 = str2;
            this._downloadModel = downloadModelCreate;
            this._databaseHelper.insert(downloadModelCreate);
        } else {
            str5 = str2;
            downloadResponse = downloadResponse4;
            z = true;
            str6 = "";
            str7 = IDownloadTask.TAG;
            DownloadModel downloadModelCreate2 = DownloadModel.create(this._downloadModel.getDownloadId(), this._downloadModel.getDownloadUrl(), this._downloadMessage.getResourceUrl(), this._downloadModel.getEtag(), this._downloadModel.getSaveDirectorPath(), this._downloadModel.getSaveFileName(), this._downloadRequest.getTotalBytes(), this._downloadModel.getDownloadedBytes(), this._downloadMessage.getDownloadRate(), this._downloadModel.getUsageCounter() + 1, this._downloadMessage.getDownloadResourceType());
            this._downloadModel = downloadModelCreate2;
            this._databaseHelper.update(downloadModelCreate2, str5);
        }
        DownloadFileOutputStream downloadFileOutputStream = MBResourceManager.getInstance().getDownloadFileOutputStream(new File(str5, str));
        this._outputStream = downloadFileOutputStream;
        downloadFileOutputStream.seek(this._downloadRequest.getDownloadedBytes());
        MessageDigest messageDigest2 = null;
        try {
        } catch (Throwable th) {
            th = th;
            md5 = str6;
        }
        if (this._downloadMessage == null || !this._downloadMessage.isCheckMD5() || TextUtils.isEmpty(this._downloadMessage.getMd5())) {
            messageDigest = null;
            z2 = false;
            str8 = str6;
        } else {
            md5 = this._downloadMessage.getMd5();
            try {
                messageDigest2 = MessageDigest.getInstance("MD5");
            } catch (Throwable th2) {
                th = th2;
                GlobalComponent.getInstance().getLogger().log(str7, th.getMessage());
            }
            if (this._downloadMessage.getDownloadRate() == 100) {
                if (TextUtils.isEmpty(md5)) {
                    messageDigest = messageDigest2;
                    str8 = md5;
                    z2 = false;
                } else {
                    messageDigest = messageDigest2;
                    str8 = md5;
                    z2 = z;
                }
            }
        }
        p pVar = this.monitor;
        if (pVar != null) {
            pVar.d("process_data_start");
        }
        byte[] bArr = new byte[GlobalComponent.getInstance().getByteBufferSize()];
        while (true) {
            int i = this._inputStream.read(bArr);
            if (i == -1) {
                break;
            }
            this._outputStream.write(bArr, 0, i);
            DownloadRequest downloadRequest = this._downloadRequest;
            downloadRequest.setDownloadedBytes(downloadRequest.getDownloadedBytes() + ((long) i));
            if (z2 && messageDigest != null) {
                try {
                    messageDigest.update(bArr, 0, i);
                } catch (Exception unused) {
                }
            }
            this._outputStream.flushAndSync();
            int downloadRate2 = Utils.getDownloadRate(this._downloadRequest.getTotalBytes(), this._downloadRequest.getDownloadedBytes());
            sendProgress(this._downloadRequest, this._downloadMessage, this._downloadRequest.getDownloadedBytes(), this._downloadRequest.getTotalBytes(), downloadRate2);
            p pVar2 = this.monitor;
            if (pVar2 != null) {
                pVar2.c(this._downloadRequest.getDownloadedBytes());
            }
            if (this._downloadMessage.getDownloadRate() != 100 && downloadRate2 >= this._downloadMessage.getDownloadRate()) {
                break;
            }
            if (this._downloadRequest.getStatus() == DownloadStatus.CANCELLED) {
                downloadResponse2 = downloadResponse;
                downloadResponse2.setCancelled(z);
                break;
            }
            z = true;
        }
        downloadResponse2 = downloadResponse;
        p pVar3 = this.monitor;
        if (pVar3 != null) {
            pVar3.d("process_data_end");
        }
        MessageDigest messageDigest3 = messageDigest;
        String str10 = str5;
        DownloadResponse downloadResponse5 = downloadResponse2;
        String str11 = str7;
        GlobalComponent.getInstance().getDatabaseHelper().updateProgress(str3, str10, DownloadModel.create(str3, this._downloadMessage.getDownloadUrl(), this._downloadMessage.getResourceUrl(), str4, str10, this._downloadMessage.getSaveFileName(), this._downloadRequest.getTotalBytes(), this._downloadRequest.getDownloadedBytes(), this._downloadMessage.getDownloadRate(), this._downloadModel.getUsageCounter(), this._downloadMessage.getDownloadResourceType()));
        if (z2) {
            try {
                if (this._downloadRequest.getStatus() != DownloadStatus.CANCELLED) {
                    p pVar4 = this.monitor;
                    if (pVar4 != null) {
                        pVar4.d("validate_data_start");
                    }
                    String strHexEncode = SameMD5.hexEncode(messageDigest3.digest());
                    String lowerCase = TextUtils.isEmpty(str8) ? str6 : str8.toLowerCase(Locale.US);
                    str9 = str11;
                    try {
                        GlobalComponent.getInstance().getLogger().log(str9, strHexEncode + ServerSentEventKt.SPACE + lowerCase);
                        p pVar5 = this.monitor;
                        if (pVar5 != null) {
                            pVar5.d("validate_data_end");
                        }
                        if (!TextUtils.isEmpty(strHexEncode) && !strHexEncode.equals(lowerCase)) {
                            this._downloadMessage.setMd5VerifyResult(1);
                            downloadResponse3 = downloadResponse5;
                            try {
                                downloadResponse3.setFailed(true);
                                downloadResponse3.setError(new DownloadError(new Exception("File MD5 check fail.")));
                            } catch (Throwable th3) {
                                th = th3;
                                GlobalComponent.getInstance().getLogger().log(str9, th.getMessage());
                                if (!downloadResponse3.isCancelled()) {
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        downloadResponse3 = downloadResponse5;
                        GlobalComponent.getInstance().getLogger().log(str9, th.getMessage());
                        if (!downloadResponse3.isCancelled()) {
                        }
                        return downloadResponse3;
                    }
                }
                downloadResponse3 = downloadResponse5;
            } catch (Throwable th5) {
                th = th5;
                str9 = str11;
            }
            if (!downloadResponse3.isCancelled()) {
                downloadResponse3.setSuccessful(true);
            }
        } else {
            downloadResponse3 = downloadResponse5;
            if (!downloadResponse3.isCancelled()) {
            }
        }
        return downloadResponse3;
    }

    private void handlerException(String str, String str2, String str3, Exception exc) {
        try {
            if (Objects.isNotNull(this._databaseHelper) && Objects.isNotNull(this._downloadRequest)) {
                if (!s0.a().a("r_f_s_d_e", true)) {
                    this._databaseHelper.remove(str3, str2);
                    MBResourceManager.getInstance().deleteFile(new File(this._downloadRequest.getCacheDirectoryPath() + this._downloadMessage.getSaveFileName()));
                }
                this._downloadRequest.setDownloadedBytes(0L);
                this._downloadRequest.setTotalBytes(0L);
            }
        } catch (Exception e) {
            GlobalComponent.getInstance().getLogger().log(IDownloadTask.TAG, e.getMessage());
        }
        this._downloadResponse.setError(exc);
    }

    private DownloadResponse handlerRequestSuccessful(String str, String str2, String str3, a0 a0Var, int i) throws IllegalAccessException, IOException {
        DownloadResponse downloadResponse = new DownloadResponse();
        boolean zIsSupportResume = isSupportResume(i, this._downloadModel);
        boolean z = (a0Var == null || this._downloadRequest == null || i != 206 || a0Var.d() == null || this._downloadRequest.getTotalBytes() <= 0 || a0Var.d().k() == this._downloadRequest.getTotalBytes() - this._downloadRequest.getDownloadedBytes()) ? false : true;
        if (!zIsSupportResume && z) {
            this._downloadRequest.setDownloadedBytes(0L);
            this._downloadRequest.setTotalBytes(0L);
            if (Objects.isNotNull(this._databaseHelper)) {
                this._databaseHelper.remove(str3, str2);
            }
            this._downloadModel = null;
            MBResourceManager.getInstance().deleteFile(new File(this._downloadRequest.getCacheDirectoryPath() + this._downloadMessage.getSaveFileName()));
        }
        b0 b0VarD = a0Var.d();
        this._responseBody = b0VarD;
        if (Objects.isNull(b0VarD)) {
            downloadResponse.setError(new IOException(RESPONSE_BODY_IS_NULL));
            this._downloadRequest.setTotalBytes(0L);
            this._downloadRequest.setDownloadedBytes(0L);
            return downloadResponse;
        }
        long jK = this._responseBody.k();
        if (jK <= 0) {
            downloadResponse.setError(new IOException(RESPONSE_CONTENT_LENGTH_IS_NULL));
            return downloadResponse;
        }
        if (this._downloadRequest.getTotalBytes() == 0) {
            this._downloadRequest.setTotalBytes(jK);
        }
        InputStream inputStreamD = this._responseBody.d();
        this._inputStream = inputStreamD;
        if (Objects.isNull(inputStreamD)) {
            downloadResponse.setError(new IOException(RESPONSE_INPUTSTREAM_IS_NULL));
            return downloadResponse;
        }
        this._downloadMessage.setContentLength(this._downloadRequest.getTotalBytes());
        this._downloadRequest.handlerResponseStartEvent(this._downloadMessage);
        return handleInputStream(str, str2, str3, this._etag);
    }

    private boolean isSupportResume(int i, DownloadModel downloadModel) {
        if (i != 206 || TextUtils.isEmpty(this._etag)) {
            return false;
        }
        return downloadModel == null || TextUtils.equals(this._etag, downloadModel.getEtag());
    }

    private void reportDownloadMessage() {
        boolean zIsSuccessful = this._downloadResponse.isSuccessful();
        this._downloaderReporter.add("su", Boolean.toString(zIsSuccessful));
        boolean zIsCancelled = this._downloadResponse.isCancelled();
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_CANCEL, Boolean.toString(zIsCancelled));
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE, String.valueOf(Utils.getDownloadRate(this._downloadRequest.getTotalBytes(), this._downloadRequest.getDownloadedBytes())));
        if (!zIsSuccessful && !zIsCancelled) {
            this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_REASON, this._downloadResponse.getErrorMessage());
        }
        p pVar = this.monitor;
        if (pVar != null) {
            if (zIsSuccessful) {
                pVar.a(1);
            } else {
                String errorMessage = this._downloadResponse.getErrorMessage();
                DownloadError error = this._downloadResponse.getError();
                Exception exception = error == null ? null : error.getException();
                p pVar2 = this.monitor;
                if (zIsCancelled) {
                    exception = new IOException("download request canceled");
                }
                pVar2.a(exception);
                if (TextUtils.equals(errorMessage, "timeout")) {
                    this.monitor.a(3);
                } else {
                    this.monitor.a(2);
                }
            }
        }
        this._downloaderReporter.build().report();
    }

    private void sendProgress(DownloadRequest downloadRequest, DownloadMessage downloadMessage, long j, long j2, int i) {
        if (downloadRequest.getStatus() != DownloadStatus.CANCELLED) {
            if (downloadMessage != null) {
                downloadMessage.setCurrentDownloadRate(i);
                downloadMessage.setContentLength(j2);
            }
            downloadRequest.handlerProcessEvent(downloadMessage, new DownloadProgress(j, j2, i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02b9  */
    /* JADX WARN: Type inference failed for: r4v18 */
    @Override // com.mbridge.msdk.foundation.download.core.IDownloadTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DownloadResponse run() throws Throwable {
        String str;
        String str2;
        a0 a0VarD;
        String str3 = RESPONSE_CODE;
        this._downloadResponse = new DownloadResponse();
        if (this._downloadRequest.getStatus() == DownloadStatus.CANCELLED) {
            this._downloadResponse.setCancelled(true);
            return this._downloadResponse;
        }
        long totalBytes = this._downloadRequest.getTotalBytes();
        long downloadedBytes = this._downloadRequest.getDownloadedBytes();
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_CURRENT_RATE, String.valueOf(Utils.getDownloadRate(totalBytes, downloadedBytes)));
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_DOWNLOAD_BYTES, String.valueOf(downloadedBytes));
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_TOTAL_BYTES, String.valueOf(totalBytes));
        if (totalBytes != 0 && downloadedBytes != 0 && totalBytes == downloadedBytes) {
            this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR_VALUE);
            this._downloaderReporter.build().report();
            this._downloadResponse.setSuccessful(true);
            return this._downloadResponse;
        }
        String saveFileName = this._downloadMessage.getSaveFileName();
        String cacheDirectoryPath = this._downloadRequest.getCacheDirectoryPath();
        String downloadId = this._downloadRequest.getDownloadId();
        String downloadUrl = this._downloadMessage.getDownloadUrl();
        p monitor = this._downloadRequest.getMonitor();
        this.monitor = monitor;
        if (monitor == null && this._downloadRequest.canTrack() && !TextUtils.isEmpty(downloadUrl)) {
            p pVar = new p(d.a((DownloadRequest<?>) this._downloadRequest), "GET");
            this.monitor = pVar;
            pVar.f(downloadUrl);
            this._downloadRequest.setMonitor(this.monitor);
        }
        long timeout = this._downloadRequest.getTimeout();
        long connectTimeout = this._downloadRequest.getConnectTimeout();
        long readTimeout = this._downloadRequest.getReadTimeout();
        long writeTimeout = this._downloadRequest.getWriteTimeout();
        long requestQueueTime = this._downloadRequest.getRequestQueueTime();
        p pVar2 = this.monitor;
        if (pVar2 != null) {
            pVar2.i(timeout);
            this.monitor.e(connectTimeout);
            this.monitor.f(readTimeout);
            this.monitor.j(writeTimeout);
            str = downloadId;
            this.monitor.d("queue");
            this.monitor.a(requestQueueTime);
        } else {
            str = downloadId;
        }
        String str4 = String.format(Locale.ENGLISH, FORMAT_RANGE, Long.valueOf(downloadedBytes));
        try {
            v.b bVarS = GlobalComponent.getInstance().getOkHttpClient().s();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            v vVarA = bVarS.b(connectTimeout, timeUnit).a(new MBridgeHostnameVerifier(downloadUrl)).d(readTimeout, timeUnit).e(writeTimeout, timeUnit).a(Math.max(0L, timeout), timeUnit).a(new OKHTTPEventListener(this.monitor)).b(true).a();
            y yVarA = new y.a().b(downloadUrl).a(new c.a().b().a()).a("Connection", "close").a("Range", str4).a("User-Agent").a("User-Agent", Command.DEFAULT_USER_AGENT).a();
            DownloaderReporter.Builder builder = this._downloaderReporter;
            String strG = yVarA.g().g();
            String str5 = DownloadCommon.DOWNLOAD_REPORT_HOST;
            builder.add(DownloadCommon.DOWNLOAD_REPORT_HOST, strG);
            DownloaderReporter.Builder builder2 = this._downloaderReporter;
            builder2.add("url", downloadUrl);
            com.mbridge.msdk.thrid.okhttp.d dVarA = vVarA.a(yVarA);
            a0 a0Var = null;
            try {
                try {
                    a0VarD = dVarA.d();
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    try {
                        try {
                        } catch (Exception e) {
                            e = e;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str3 = saveFileName;
                        builder2 = cacheDirectoryPath;
                        str5 = str;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    a0Var = a0VarD;
                    Objects.closeInputStream(this._inputStream);
                    Objects.closeOutputStream(this._outputStream);
                    Objects.closeResponse(a0Var);
                    Objects.closeResponseBody(this._responseBody);
                    if (!dVarA.h()) {
                        dVarA.cancel();
                    }
                    reportDownloadMessage();
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
            }
            if (!Objects.isNull(a0VarD) && !Objects.isNull(a0VarD.d())) {
                int iK = a0VarD.k();
                p pVar3 = this.monitor;
                if (pVar3 != null) {
                    try {
                        pVar3.b(iK);
                    } catch (Exception e4) {
                        e = e4;
                        a0Var = a0VarD;
                        str3 = saveFileName;
                        str2 = cacheDirectoryPath;
                        str5 = str;
                        handlerException(str3, str2, str5, e);
                        Objects.closeInputStream(this._inputStream);
                        Objects.closeOutputStream(this._outputStream);
                        Objects.closeResponse(a0Var);
                        Objects.closeResponseBody(this._responseBody);
                        if (!dVarA.h()) {
                        }
                        reportDownloadMessage();
                        return this._downloadResponse;
                    }
                }
                this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RESPONSE_CODE, String.valueOf(iK));
                if (!a0VarD.n()) {
                    this._downloadResponse.setError(new IOException(RESPONSE_CODE + iK));
                    DownloadResponse downloadResponse = this._downloadResponse;
                    Objects.closeInputStream(this._inputStream);
                    Objects.closeOutputStream(this._outputStream);
                    Objects.closeResponse(a0VarD);
                    Objects.closeResponseBody(this._responseBody);
                    if (!dVarA.h()) {
                        dVarA.cancel();
                    }
                    reportDownloadMessage();
                    return downloadResponse;
                }
                this._etag = a0VarD.a("ETag", "");
                str3 = saveFileName;
                String str6 = str;
                try {
                    this._downloadResponse = handlerRequestSuccessful(str3, cacheDirectoryPath, str6, a0VarD, iK);
                    Objects.closeInputStream(this._inputStream);
                    Objects.closeOutputStream(this._outputStream);
                    Objects.closeResponse(a0VarD);
                    Objects.closeResponseBody(this._responseBody);
                } catch (Exception e5) {
                    e = e5;
                    str5 = str6;
                    builder2 = cacheDirectoryPath;
                    a0Var = a0VarD;
                    str2 = builder2;
                    handlerException(str3, str2, str5, e);
                    Objects.closeInputStream(this._inputStream);
                    Objects.closeOutputStream(this._outputStream);
                    Objects.closeResponse(a0Var);
                    Objects.closeResponseBody(this._responseBody);
                    if (!dVarA.h()) {
                    }
                    reportDownloadMessage();
                    return this._downloadResponse;
                }
                if (!dVarA.h()) {
                    dVarA.cancel();
                }
                reportDownloadMessage();
                return this._downloadResponse;
                a0Var = a0VarD;
                str2 = builder2;
                handlerException(str3, str2, str5, e);
                Objects.closeInputStream(this._inputStream);
                Objects.closeOutputStream(this._outputStream);
                Objects.closeResponse(a0Var);
                Objects.closeResponseBody(this._responseBody);
                if (!dVarA.h()) {
                }
                reportDownloadMessage();
                return this._downloadResponse;
            }
            this._downloadResponse.setError(new IOException(RESPONSE_IS_NULL));
            DownloadResponse downloadResponse2 = this._downloadResponse;
            Objects.closeInputStream(this._inputStream);
            Objects.closeOutputStream(this._outputStream);
            Objects.closeResponse(a0VarD);
            Objects.closeResponseBody(this._responseBody);
            if (!dVarA.h()) {
                dVarA.cancel();
            }
            reportDownloadMessage();
            return downloadResponse2;
        } catch (Exception e6) {
            handlerException(saveFileName, cacheDirectoryPath, str, e6);
            this._downloadResponse.setSuccessful(false);
            return this._downloadResponse;
        }
    }
}
