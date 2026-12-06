package com.tiktok.util;

import com.google.common.net.HttpHeaders;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTCrashHandler;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class HttpRequestUtil {
    private static final String API_ERR = "api_err";
    private static final String MONITOR_API_TYPE = "monitor";
    private static final String TAG = "com.tiktok.util.HttpRequestUtil";
    private static final TTLogger ttLogger = new TTLogger(HttpRequestUtil.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());

    public static boolean shouldRedirect(int status) {
        if (status != 200) {
            return status == 302 || status == 301 || status == 303 || status == 307;
        }
        return false;
    }

    public static class HttpRequestOptions {
        private static int UNSET = -1;
        public int connectTimeout;
        public int readTimeout;

        public HttpRequestOptions() {
            int i = UNSET;
            this.connectTimeout = i;
            this.readTimeout = i;
        }

        public void configConnection(HttpURLConnection connection) {
            int i = this.connectTimeout;
            if (i != UNSET) {
                connection.setConnectTimeout(i);
            }
            int i2 = this.readTimeout;
            if (i2 != UNSET) {
                connection.setReadTimeout(i2);
            }
        }
    }

    public static HttpsURLConnection connect(String url, Map<String, String> headerParamMap, HttpRequestOptions options, String method, String contentLength) {
        HttpsURLConnection httpsURLConnection;
        HttpsURLConnection httpsURLConnection2 = null;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(url).openConnection();
        } catch (Exception e) {
            e = e;
        }
        try {
            httpsURLConnection.setRequestMethod(method);
            options.configConnection(httpsURLConnection);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setUseCaches(false);
            if (method.equals("GET")) {
                httpsURLConnection.setDoOutput(false);
            } else if (method.equals("POST")) {
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setRequestProperty("Content-Length", contentLength);
            }
            for (Map.Entry<String, String> entry : headerParamMap.entrySet()) {
                httpsURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            httpsURLConnection.setRequestProperty(HttpHeaders.CONTENT_ENCODING, "gzip");
            httpsURLConnection.connect();
            return httpsURLConnection;
        } catch (Exception e2) {
            e = e2;
            httpsURLConnection2 = httpsURLConnection;
            TTCrashHandler.handleCrash(TAG, e, 1);
            if (httpsURLConnection2 != null) {
                try {
                    httpsURLConnection2.disconnect();
                } catch (Exception e3) {
                    TTCrashHandler.handleCrash(TAG, e3, 1);
                }
            }
            return httpsURLConnection2;
        }
    }

    public static String doGet(String url, Map<String, String> headerParamMap, HttpRequestOptions options) {
        String message;
        String strStreamToString;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = "";
        try {
            message = "";
            str = new URL(url).getPath().split("/app_sdk/")[1];
        } catch (Throwable th) {
            message = th.getMessage();
        }
        HttpsURLConnection httpsURLConnectionConnect = connect(url, headerParamMap, options, "GET", null);
        if (httpsURLConnectionConnect == null) {
            return null;
        }
        int responseCode = 0;
        try {
            try {
                if (shouldRedirect(httpsURLConnectionConnect.getResponseCode())) {
                    String headerField = httpsURLConnectionConnect.getHeaderField("Location");
                    httpsURLConnectionConnect.disconnect();
                    httpsURLConnectionConnect = connect(headerField, headerParamMap, options, "GET", null);
                }
                responseCode = httpsURLConnectionConnect.getResponseCode();
                strStreamToString = responseCode == 200 ? streamToString(httpsURLConnectionConnect.getInputStream()) : null;
                if (httpsURLConnectionConnect != null) {
                    try {
                        httpsURLConnectionConnect.disconnect();
                    } catch (Exception e) {
                        message = e.getMessage();
                        TTCrashHandler.handleCrash(TAG, e, 1);
                    }
                }
            } catch (Throwable th2) {
                if (httpsURLConnectionConnect != null) {
                    try {
                        httpsURLConnectionConnect.disconnect();
                    } catch (Exception e2) {
                        e2.getMessage();
                        TTCrashHandler.handleCrash(TAG, e2, 1);
                    }
                }
                throw th2;
            }
        } catch (Exception e3) {
            message = e3.getMessage();
            TTCrashHandler.handleCrash(TAG, e3, 1);
            if (httpsURLConnectionConnect != null) {
                try {
                    httpsURLConnectionConnect.disconnect();
                } catch (Exception e4) {
                    message = e4.getMessage();
                    TTCrashHandler.handleCrash(TAG, e4, 1);
                }
            }
            strStreamToString = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            int codeFromApi = getCodeFromApi(strStreamToString);
            if (codeFromApi != 0) {
                if (responseCode == 200) {
                    message = getMessageFromApi(strStreamToString);
                    responseCode = codeFromApi;
                }
                TikTokBusinessSdk.getAppEventLogger().monitorMetric(API_ERR, TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", jCurrentTimeMillis2 - jCurrentTimeMillis).put("api_type", str).put("status_code", responseCode).put("message", message).put("log_id", getLogIDFromApi(strStreamToString)), null);
            }
        } catch (Exception unused) {
        }
        return strStreamToString;
    }

    public static String doPost(String url, Map<String, String> headerParamMap, String jsonStr, boolean needSignature) {
        HttpRequestOptions httpRequestOptions = new HttpRequestOptions();
        httpRequestOptions.connectTimeout = 2000;
        httpRequestOptions.readTimeout = 5000;
        return doPost(url, headerParamMap, jsonStr, httpRequestOptions, needSignature);
    }

    public static String doPost(String url, Map<String, String> headerParamMap, String jsonStr) {
        return doPost(url, headerParamMap, jsonStr, true);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(2:93|22)|(9:115|23|(1:25)|26|(2:113|28)(1:32)|111|33|(3:35|(1:37)(1:38)|39)|(2:101|41))|(2:95|61)|65|89|66|(1:69)|(1:73)|74) */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0124 A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:66:0x0115, B:69:0x011d, B:71:0x0124, B:73:0x012c), top: B:89:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0102 A[EXC_TOP_SPLITTER, PHI: r0 r2 r12 r14
      0x0102: PHI (r0v11 java.lang.String) = (r0v10 java.lang.String), (r0v25 java.lang.String) binds: [B:60:0x0100, B:45:0x00d8] A[DONT_GENERATE, DONT_INLINE]
      0x0102: PHI (r2v6 java.lang.String) = (r2v3 java.lang.String), (r2v13 java.lang.String) binds: [B:60:0x0100, B:45:0x00d8] A[DONT_GENERATE, DONT_INLINE]
      0x0102: PHI (r12v2 int) = (r12v1 int), (r12v6 int) binds: [B:60:0x0100, B:45:0x00d8] A[DONT_GENERATE, DONT_INLINE]
      0x0102: PHI (r14v3 javax.net.ssl.HttpsURLConnection) = (r14v2 javax.net.ssl.HttpsURLConnection), (r14v6 javax.net.ssl.HttpsURLConnection) binds: [B:60:0x0100, B:45:0x00d8] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String doPost(String url, Map<String, String> headerParamMap, String jsonStr, HttpRequestOptions options, boolean needSignature) {
        String message;
        String strStreamToString;
        HttpsURLConnection httpsURLConnectionConnect;
        OutputStream outputStream;
        int responseCode;
        long jCurrentTimeMillis;
        int codeFromApi;
        byte[] bArrCompress2Gzip;
        String strValueOf;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String str = "";
        try {
            str = new URL(url).getPath().split("/app_sdk/")[1];
            message = "";
        } catch (Throwable th) {
            message = th.getMessage();
        }
        try {
            if (needSignature) {
                headerParamMap.put("X-TT-Signature", DecryptUtil.encryptWithHmac(jsonStr));
            } else {
                headerParamMap.remove("X-TT-Signature");
            }
            bArrCompress2Gzip = compress2Gzip(jsonStr);
            strValueOf = String.valueOf(bArrCompress2Gzip.length);
            httpsURLConnectionConnect = connect(url, headerParamMap, options, "POST", strValueOf);
        } catch (Throwable th2) {
            th = th2;
            strStreamToString = null;
            httpsURLConnectionConnect = null;
            outputStream = null;
        }
        if (httpsURLConnectionConnect == null) {
            if (httpsURLConnectionConnect != null) {
                try {
                    httpsURLConnectionConnect.disconnect();
                } catch (Throwable th3) {
                    th3.getMessage();
                    TTCrashHandler.handleCrash(TAG, th3, 1);
                }
            }
            return null;
        }
        try {
            outputStream = httpsURLConnectionConnect.getOutputStream();
        } catch (Throwable th4) {
            th = th4;
            strStreamToString = null;
            outputStream = null;
        }
        try {
            outputStream.write(bArrCompress2Gzip);
            outputStream.flush();
            if (shouldRedirect(httpsURLConnectionConnect.getResponseCode())) {
                String headerField = httpsURLConnectionConnect.getHeaderField("Location");
                httpsURLConnectionConnect.disconnect();
                httpsURLConnectionConnect = connect(headerField, headerParamMap, options, "POST", strValueOf);
                outputStream = httpsURLConnectionConnect.getOutputStream();
                outputStream.write(bArrCompress2Gzip);
                outputStream.flush();
            }
            responseCode = httpsURLConnectionConnect.getResponseCode();
            if (responseCode == 200) {
                try {
                    strStreamToString = streamToString(httpsURLConnectionConnect.getInputStream());
                } catch (Throwable th5) {
                    th = th5;
                    strStreamToString = null;
                    try {
                        String message2 = th.getMessage();
                        TTCrashHandler.handleCrash(TAG, th, 1);
                        if (outputStream != null) {
                        }
                        message = message2;
                        if (httpsURLConnectionConnect != null) {
                        }
                        jCurrentTimeMillis = System.currentTimeMillis();
                        codeFromApi = getCodeFromApi(strStreamToString);
                        if (codeFromApi != 0) {
                            message = getMessageFromApi(strStreamToString);
                            responseCode = codeFromApi;
                        }
                        if (codeFromApi != 0) {
                            TikTokBusinessSdk.getAppEventLogger().monitorMetric(API_ERR, TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis2)).put("latency", jCurrentTimeMillis - jCurrentTimeMillis2).put("api_type", str).put("status_code", responseCode).put("message", message).put("log_id", getLogIDFromApi(strStreamToString)), null);
                        }
                        return strStreamToString;
                    } finally {
                    }
                }
            } else {
                strStreamToString = null;
            }
            try {
                if (TikTokBusinessSdk.isInSdkDebugMode().booleanValue()) {
                    TTLogger tTLogger = ttLogger;
                    tTLogger.info("doPost request body: %s", jsonStr);
                    tTLogger.info("doPost result: %s", strStreamToString == null ? String.valueOf(responseCode) : strStreamToString);
                }
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th6) {
                        String message3 = th6.getMessage();
                        TTCrashHandler.handleCrash(TAG, th6, 1);
                        message = message3;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                String message22 = th.getMessage();
                TTCrashHandler.handleCrash(TAG, th, 1);
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th8) {
                        message22 = th8.getMessage();
                        TTCrashHandler.handleCrash(TAG, th8, 1);
                    }
                }
                message = message22;
                if (httpsURLConnectionConnect != null) {
                }
            }
        } catch (Throwable th9) {
            th = th9;
            strStreamToString = null;
            responseCode = 0;
            String message222 = th.getMessage();
            TTCrashHandler.handleCrash(TAG, th, 1);
            if (outputStream != null) {
            }
            message = message222;
            if (httpsURLConnectionConnect != null) {
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            codeFromApi = getCodeFromApi(strStreamToString);
            if (codeFromApi != 0) {
            }
            if (codeFromApi != 0) {
            }
            return strStreamToString;
        }
        if (httpsURLConnectionConnect != null) {
            try {
                httpsURLConnectionConnect.disconnect();
            } catch (Throwable th10) {
                String message4 = th10.getMessage();
                TTCrashHandler.handleCrash(TAG, th10, 1);
                message = message4;
            }
        }
        jCurrentTimeMillis = System.currentTimeMillis();
        codeFromApi = getCodeFromApi(strStreamToString);
        if (codeFromApi != 0 && responseCode == 200) {
            message = getMessageFromApi(strStreamToString);
            responseCode = codeFromApi;
        }
        if (codeFromApi != 0 && !url.contains(MONITOR_API_TYPE)) {
            TikTokBusinessSdk.getAppEventLogger().monitorMetric(API_ERR, TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis2)).put("latency", jCurrentTimeMillis - jCurrentTimeMillis2).put("api_type", str).put("status_code", responseCode).put("message", message).put("log_id", getLogIDFromApi(strStreamToString)), null);
        }
        return strStreamToString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.tiktok.util.TTLogger] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.zip.GZIPOutputStream] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.tiktok.util.TTLogger] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static byte[] compress2Gzip(String str) throws Throwable {
        ?? string;
        GZIPOutputStream gZIPOutputStream;
        ?? r0 = 0;
        gZIPOutputStream = null;
        GZIPOutputStream gZIPOutputStream2 = null;
        r0 = 0;
        if (str == null || str.length() == 0) {
            return null;
        }
        int i = 0;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        i = 0;
        byte[] byteArray = new byte[0];
        try {
            try {
                string = new ByteArrayOutputStream();
                try {
                    gZIPOutputStream = new GZIPOutputStream(string);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                String str2 = "utf-8";
                gZIPOutputStream.write(str.getBytes("utf-8"));
                try {
                    gZIPOutputStream.close();
                    r0 = str2;
                } catch (IOException e2) {
                    TTLogger tTLogger = ttLogger;
                    tTLogger.error(e2, e2.toString(), new Object[0]);
                    r0 = tTLogger;
                }
                byteArray = string.toByteArray();
                try {
                    string.close();
                } catch (IOException e3) {
                    r0 = ttLogger;
                    string = e3.toString();
                    i = new Object[0];
                    r0.error(e3, string, i);
                }
            } catch (IOException e4) {
                e = e4;
                gZIPOutputStream2 = gZIPOutputStream;
                ttLogger.error(e, e.toString(), new Object[0]);
                r0 = gZIPOutputStream2;
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                        r0 = gZIPOutputStream2;
                    } catch (IOException e5) {
                        TTLogger tTLogger2 = ttLogger;
                        tTLogger2.error(e5, e5.toString(), new Object[0]);
                        r0 = tTLogger2;
                    }
                }
                if (string != 0) {
                    byteArray = string.toByteArray();
                    try {
                        string.close();
                    } catch (IOException e6) {
                        r0 = ttLogger;
                        string = e6.toString();
                        i = new Object[0];
                        r0.error(e6, string, i);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r0 = gZIPOutputStream;
                if (r0 != 0) {
                    try {
                        r0.close();
                    } catch (IOException e7) {
                        ttLogger.error(e7, e7.toString(), new Object[i]);
                    }
                }
                if (string != 0) {
                    string.toByteArray();
                    try {
                        string.close();
                        throw th;
                    } catch (IOException e8) {
                        ttLogger.error(e8, e8.toString(), new Object[i]);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (IOException e9) {
            e = e9;
            string = 0;
        } catch (Throwable th3) {
            th = th3;
            string = 0;
        }
        return byteArray;
    }

    private static String streamToString(InputStream is) {
        BufferedReader bufferedReader;
        StringBuilder sb;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(is, "UTF-8"));
            try {
                sb = new StringBuilder();
            } finally {
            }
        } catch (Exception e) {
            TTCrashHandler.handleCrash(TAG, e, 1);
            return null;
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                sb.append(line);
            } else {
                String strTrim = sb.toString().trim();
                bufferedReader.close();
                return strTrim;
            }
            TTCrashHandler.handleCrash(TAG, e, 1);
            return null;
        }
    }

    public static int getCodeFromApi(String resp) {
        if (resp == null) {
            return -1;
        }
        try {
            return new JSONObject(resp).getInt("code");
        } catch (Exception unused) {
            return -2;
        }
    }

    public static String getMessageFromApi(String resp) {
        if (resp != null) {
            try {
                return new JSONObject(resp).getString("message");
            } catch (Exception e) {
                return e.getMessage();
            }
        }
        return "result is empty";
    }

    public static String getLogIDFromApi(String resp) {
        if (resp != null) {
            try {
                return new JSONObject(resp).getString("request_id");
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
