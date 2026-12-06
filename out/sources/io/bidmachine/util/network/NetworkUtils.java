package io.bidmachine.util.network;

import android.net.Uri;
import io.bidmachine.util.Utils;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0010H\u0007J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u001a\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lio/bidmachine/util/network/NetworkUtils;", "", "()V", "HEADER_CONTENT_LENGTH", "", "HEADER_CONTENT_TYPE", "HEADER_LOCATION", "HTTP_PERMANENT_REDIRECT", "", "HTTP_TEMPORARY_REDIRECT", "PROTOCOL_HTTP", "PROTOCOL_HTTPS", "PROTOCOL_MARKET", "appendQueryParameters", "url", "queryParameters", "", "disconnectSafely", "", "httpURLConnection", "Ljava/net/HttpURLConnection;", "findEndpoint", "urlString", "timeOut", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NetworkUtils {
    public static final String HEADER_CONTENT_LENGTH = "Content-Length";
    public static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final String HEADER_LOCATION = "Location";
    public static final int HTTP_PERMANENT_REDIRECT = 308;
    public static final int HTTP_TEMPORARY_REDIRECT = 307;
    public static final NetworkUtils INSTANCE = new NetworkUtils();
    public static final String PROTOCOL_HTTP = "http";
    public static final String PROTOCOL_HTTPS = "https";
    public static final String PROTOCOL_MARKET = "market";

    @JvmStatic
    public static final String findEndpoint(String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        return findEndpoint$default(urlString, 0, 2, null);
    }

    private NetworkUtils() {
    }

    @JvmStatic
    public static final void disconnectSafely(HttpURLConnection httpURLConnection) {
        NetworkUtilsKt.disconnectSafely(httpURLConnection);
    }

    public static /* synthetic */ String findEndpoint$default(String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 500;
        }
        return findEndpoint(str, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6 A[Catch: Exception -> 0x00c8, all -> 0x00e8, TRY_LEAVE, TryCatch #0 {Exception -> 0x00c8, blocks: (B:20:0x0067, B:25:0x0087, B:32:0x009c, B:35:0x00a2, B:36:0x00a5, B:38:0x00b6), top: B:60:0x0067, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd A[Catch: all -> 0x00e8, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00e8, blocks: (B:4:0x0022, B:7:0x002b, B:53:0x00e1, B:8:0x0031, B:10:0x003c, B:13:0x0044, B:15:0x004e, B:18:0x005c, B:20:0x0067, B:25:0x0087, B:32:0x009c, B:35:0x00a2, B:36:0x00a5, B:38:0x00b6, B:41:0x00bd, B:47:0x00cf, B:44:0x00c8, B:50:0x00d6), top: B:62:0x0022, inners: #0 }] */
    @JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String findEndpoint(String urlString, int timeOut) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        HttpURLConnection httpURLConnection = null;
        try {
            URL url = new URL(urlString);
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection2.setInstanceFollowRedirects(false);
            httpURLConnection2.setConnectTimeout(timeOut);
            httpURLConnection2.setReadTimeout(timeOut);
            try {
                switch (httpURLConnection2.getResponseCode()) {
                    case 301:
                    case 302:
                    case 303:
                    case 305:
                    case 307:
                    case 308:
                        String nextUrl = httpURLConnection2.getHeaderField("Location");
                        String str = nextUrl;
                        if (str != null && str.length() != 0) {
                            Intrinsics.checkNotNullExpressionValue(nextUrl, "nextUrl");
                            if (Utils.isHttpUrl(nextUrl)) {
                                NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                                Intrinsics.checkNotNullExpressionValue(nextUrl, "nextUrl");
                                String strFindEndpoint$default = findEndpoint$default(nextUrl, 0, 2, null);
                                NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                                return strFindEndpoint$default;
                            }
                            if (new URI(nextUrl).getScheme() != null) {
                                Intrinsics.checkNotNullExpressionValue(nextUrl, "nextUrl");
                                NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                                return nextUrl;
                            }
                            try {
                                String string = new URL(url, nextUrl).toString();
                                Intrinsics.checkNotNullExpressionValue(string, "URL(url, nextUrl).toString()");
                                String str2 = string;
                                int length = str2.length() - 1;
                                int i = 0;
                                boolean z = false;
                                while (i <= length) {
                                    boolean z2 = Intrinsics.compare((int) str2.charAt(!z ? i : length), 32) <= 0;
                                    if (z) {
                                        if (!z2) {
                                            if (str2.subSequence(i, length + 1).toString().length() != 0) {
                                                Intrinsics.checkNotNullExpressionValue(nextUrl, "nextUrl");
                                                NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                                                return nextUrl;
                                            }
                                            NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                                            String strFindEndpoint$default2 = findEndpoint$default(string, 0, 2, null);
                                            NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                                            return strFindEndpoint$default2;
                                        }
                                        length--;
                                    } else if (z2) {
                                        i++;
                                    } else {
                                        z = true;
                                    }
                                }
                                if (str2.subSequence(i, length + 1).toString().length() != 0) {
                                }
                            } catch (Exception unused) {
                                Intrinsics.checkNotNullExpressionValue(nextUrl, "nextUrl");
                                NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                                return nextUrl;
                            }
                        }
                        String string2 = url.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "url.toString()");
                        NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                        return string2;
                    case 304:
                    case 306:
                    default:
                        String string3 = url.toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "url.toString()");
                        NetworkUtilsKt.disconnectSafely(httpURLConnection2);
                        return string3;
                }
            } catch (Throwable unused2) {
                httpURLConnection = httpURLConnection2;
            }
            httpURLConnection = httpURLConnection2;
        } catch (Throwable unused3) {
        }
        NetworkUtilsKt.disconnectSafely(httpURLConnection);
        return urlString;
    }

    @JvmStatic
    public static final String appendQueryParameters(String url, Map<String, String> queryParameters) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        if (queryParameters.isEmpty()) {
            return url;
        }
        Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
        for (Map.Entry<String, String> entry : queryParameters.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "parse(url).buildUpon().a…     }.build().toString()");
        return string;
    }
}
