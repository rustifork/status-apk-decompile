package com.mbridge.msdk.foundation.download.download;

import android.webkit.URLUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.same.net.MBridgeHostnameVerifier;
import com.mbridge.msdk.foundation.same.task.a;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.ByteArrayOutputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes13.dex */
public class DownLoadUtils {
    private static final int DOWNLOAD_CONNECTION_TIME_OUT = 20000;
    private static final int DOWNLOAD_READ_TIME_OUT = 30000;
    public static final String END_TAG = "<mbridgeloadend></mbridgeloadend>";
    private static final String TAG = "DownLoadUtils";

    public static void getSourceCodeFromNetUrl(final String str, final H5DownLoadManager.IOnDownLoadH5Source iOnDownLoadH5Source, final boolean z) {
        try {
            if (!a1.a(str) && URLUtil.isNetworkUrl(str)) {
                DownloadTask.getInstance().runTask(new a() { // from class: com.mbridge.msdk.foundation.download.download.DownLoadUtils.1
                    @Override // com.mbridge.msdk.foundation.same.task.a
                    public void cancelTask() {
                    }

                    @Override // com.mbridge.msdk.foundation.same.task.a
                    public void pauseTask(boolean z2) {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:106:0x017b A[Catch: Exception -> 0x0177, TRY_LEAVE, TryCatch #6 {Exception -> 0x0177, blocks: (B:102:0x0173, B:106:0x017b), top: B:116:0x0173 }] */
                    /* JADX WARN: Removed duplicated region for block: B:116:0x0173 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:118:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:126:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:61:0x00fa A[Catch: Exception -> 0x00f6, TRY_LEAVE, TryCatch #8 {Exception -> 0x00f6, blocks: (B:57:0x00f2, B:61:0x00fa), top: B:118:0x00f2 }] */
                    /* JADX WARN: Removed duplicated region for block: B:74:0x011b  */
                    /* JADX WARN: Type inference failed for: r0v18, types: [com.mbridge.msdk.foundation.download.download.H5DownLoadManager$IOnDownLoadH5Source] */
                    /* JADX WARN: Type inference failed for: r11v0 */
                    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v10 */
                    /* JADX WARN: Type inference failed for: r1v11 */
                    /* JADX WARN: Type inference failed for: r1v2 */
                    /* JADX WARN: Type inference failed for: r1v21 */
                    /* JADX WARN: Type inference failed for: r1v22, types: [java.io.InputStream] */
                    /* JADX WARN: Type inference failed for: r1v24, types: [java.io.InputStream] */
                    /* JADX WARN: Type inference failed for: r1v26 */
                    /* JADX WARN: Type inference failed for: r1v27 */
                    /* JADX WARN: Type inference failed for: r1v28 */
                    /* JADX WARN: Type inference failed for: r1v29 */
                    /* JADX WARN: Type inference failed for: r1v3 */
                    /* JADX WARN: Type inference failed for: r1v30 */
                    /* JADX WARN: Type inference failed for: r1v4 */
                    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.InputStream] */
                    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.InputStream] */
                    /* JADX WARN: Type inference failed for: r2v1 */
                    /* JADX WARN: Type inference failed for: r2v18 */
                    /* JADX WARN: Type inference failed for: r2v2 */
                    /* JADX WARN: Type inference failed for: r2v21 */
                    /* JADX WARN: Type inference failed for: r2v30 */
                    /* JADX WARN: Type inference failed for: r2v8 */
                    /* JADX WARN: Type inference failed for: r3v0 */
                    /* JADX WARN: Type inference failed for: r3v1 */
                    /* JADX WARN: Type inference failed for: r3v2 */
                    /* JADX WARN: Type inference failed for: r6v0 */
                    /* JADX WARN: Type inference failed for: r6v14 */
                    /* JADX WARN: Type inference failed for: r6v15, types: [java.io.ByteArrayOutputStream] */
                    /* JADX WARN: Type inference failed for: r6v16 */
                    /* JADX WARN: Type inference failed for: r6v17, types: [java.io.ByteArrayOutputStream] */
                    /* JADX WARN: Type inference failed for: r6v18 */
                    /* JADX WARN: Type inference failed for: r6v19 */
                    /* JADX WARN: Type inference failed for: r6v2 */
                    /* JADX WARN: Type inference failed for: r6v20 */
                    /* JADX WARN: Type inference failed for: r6v21 */
                    /* JADX WARN: Type inference failed for: r6v22 */
                    /* JADX WARN: Type inference failed for: r6v23 */
                    /* JADX WARN: Type inference failed for: r6v24 */
                    /* JADX WARN: Type inference failed for: r6v25 */
                    /* JADX WARN: Type inference failed for: r6v26 */
                    /* JADX WARN: Type inference failed for: r6v3 */
                    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.ByteArrayOutputStream] */
                    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.ByteArrayOutputStream] */
                    /* JADX WARN: Type inference failed for: r6v7 */
                    /* JADX WARN: Type inference failed for: r6v8 */
                    /* JADX WARN: Type inference failed for: r7v17 */
                    /* JADX WARN: Type inference failed for: r7v18 */
                    /* JADX WARN: Type inference failed for: r7v19 */
                    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.String] */
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // com.mbridge.msdk.foundation.same.task.a
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void runTask() throws Throwable {
                        ?? byteArrayOutputStream;
                        ?? r2;
                        byte[] bArr;
                        ?? r6;
                        Object obj;
                        Object obj2;
                        ?? r62;
                        Exception e;
                        ?? r1;
                        String message;
                        byte[] byteArray;
                        ?? r63;
                        ?? r22;
                        ?? r7;
                        ?? r12;
                        ?? r64;
                        String str2;
                        boolean z2;
                        String str3;
                        ?? inputStream = "responseCode is ";
                        ?? r3 = 0;
                        boolean z3 = false;
                        try {
                            try {
                                H5DownLoadManager.IOnDownLoadH5Source iOnDownLoadH5Source2 = iOnDownLoadH5Source;
                                if (iOnDownLoadH5Source2 != null) {
                                    iOnDownLoadH5Source2.onStart();
                                }
                                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                                httpsURLConnection.setHostnameVerifier(new MBridgeHostnameVerifier(str));
                                httpsURLConnection.setReadTimeout(30000);
                                httpsURLConnection.setConnectTimeout(20000);
                                int responseCode = httpsURLConnection.getResponseCode();
                                q0.a(DownLoadUtils.TAG, "response code " + responseCode);
                                if (responseCode == 200) {
                                    inputStream = httpsURLConnection.getInputStream();
                                    try {
                                        byte[] bArr2 = new byte[6144];
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        while (true) {
                                            try {
                                                try {
                                                    int i = inputStream.read(bArr2);
                                                    if (i == -1) {
                                                        break;
                                                    } else {
                                                        byteArrayOutputStream.write(bArr2, 0, i);
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    if (inputStream != 0) {
                                                        try {
                                                            inputStream.close();
                                                        } catch (Exception e2) {
                                                            e2.printStackTrace();
                                                            e2.getMessage();
                                                            throw th;
                                                        }
                                                    }
                                                    if (byteArrayOutputStream != 0) {
                                                        byteArrayOutputStream.close();
                                                    }
                                                    throw th;
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                bArr = null;
                                            }
                                        }
                                        if (byteArrayOutputStream.toByteArray() != null) {
                                            byteArray = byteArrayOutputStream.toByteArray();
                                            try {
                                                str3 = !z ? new String(byteArray) : null;
                                            } catch (Exception e4) {
                                                bArr = byteArray;
                                                e = e4;
                                                obj2 = null;
                                                r1 = inputStream;
                                                r62 = byteArrayOutputStream;
                                                message = e.getMessage();
                                                q0.b(DownLoadUtils.TAG, "getStringFromUrl failed " + e.getLocalizedMessage());
                                                if (r1 != 0) {
                                                    try {
                                                        r1.close();
                                                    } catch (Exception e5) {
                                                        e5.printStackTrace();
                                                        message = e5.getMessage();
                                                        byteArray = bArr;
                                                        inputStream = r1;
                                                        r6 = r62;
                                                        r7 = obj2;
                                                        if (z3) {
                                                        }
                                                    }
                                                }
                                                if (r62 != 0) {
                                                    r62.close();
                                                }
                                                byteArray = bArr;
                                                inputStream = r1;
                                                r6 = r62;
                                                r7 = obj2;
                                            }
                                        } else {
                                            byteArray = null;
                                            str3 = null;
                                        }
                                        message = "";
                                        z2 = true;
                                        r12 = inputStream;
                                        r64 = byteArrayOutputStream;
                                        str2 = str3;
                                    } catch (Exception e6) {
                                        r2 = inputStream;
                                        e = e6;
                                        bArr = null;
                                        byte[] bArr3 = bArr;
                                        obj = bArr3;
                                        r22 = r2;
                                        r63 = bArr3;
                                        ?? r11 = r22;
                                        e = e;
                                        r1 = r11;
                                        r62 = r63;
                                        obj2 = obj;
                                        message = e.getMessage();
                                        q0.b(DownLoadUtils.TAG, "getStringFromUrl failed " + e.getLocalizedMessage());
                                        if (r1 != 0) {
                                        }
                                        if (r62 != 0) {
                                        }
                                        byteArray = bArr;
                                        inputStream = r1;
                                        r6 = r62;
                                        r7 = obj2;
                                        if (z3) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r6 = 0;
                                        r3 = inputStream;
                                        byteArrayOutputStream = r6;
                                        inputStream = r3;
                                        if (inputStream != 0) {
                                        }
                                        if (byteArrayOutputStream != 0) {
                                        }
                                        throw th;
                                    }
                                } else {
                                    message = "responseCode is " + responseCode;
                                    r12 = 0;
                                    byteArray = null;
                                    r64 = 0;
                                    str2 = null;
                                    z2 = false;
                                }
                                try {
                                    httpsURLConnection.disconnect();
                                    if (r12 != 0) {
                                        try {
                                            r12.close();
                                        } catch (Exception e7) {
                                            e7.printStackTrace();
                                            message = e7.getMessage();
                                            inputStream = r12;
                                            r6 = r64;
                                            r7 = str2;
                                        }
                                    }
                                    if (r64 != 0) {
                                        r64.close();
                                    }
                                    z3 = z2;
                                    inputStream = r12;
                                    r6 = r64;
                                    r7 = str2;
                                } catch (Exception e8) {
                                    byte[] bArr4 = byteArray;
                                    r22 = r12;
                                    e = e8;
                                    bArr = bArr4;
                                    r63 = r64;
                                    obj = str2;
                                    ?? r112 = r22;
                                    e = e;
                                    r1 = r112;
                                    r62 = r63;
                                    obj2 = obj;
                                    message = e.getMessage();
                                    q0.b(DownLoadUtils.TAG, "getStringFromUrl failed " + e.getLocalizedMessage());
                                    if (r1 != 0) {
                                    }
                                    if (r62 != 0) {
                                    }
                                    byteArray = bArr;
                                    inputStream = r1;
                                    r6 = r62;
                                    r7 = obj2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            r2 = 0;
                            bArr = null;
                        } catch (Throwable th4) {
                            th = th4;
                            byteArrayOutputStream = 0;
                            inputStream = r3;
                            if (inputStream != 0) {
                            }
                            if (byteArrayOutputStream != 0) {
                            }
                            throw th;
                        }
                        if (z3) {
                            try {
                                if (z && byteArray != null && byteArray.length > 0) {
                                    iOnDownLoadH5Source.onSuccess(null, byteArray, str);
                                } else if (z3 && a1.b(r7) && r7.length() > 0 && r7.contains(DownLoadUtils.END_TAG)) {
                                    ?? r0 = iOnDownLoadH5Source;
                                    if (r0 != 0) {
                                        r0.onSuccess(r7, byteArray, str);
                                    }
                                } else {
                                    H5DownLoadManager.IOnDownLoadH5Source iOnDownLoadH5Source3 = iOnDownLoadH5Source;
                                    if (iOnDownLoadH5Source3 != null) {
                                        iOnDownLoadH5Source3.onFailed("content write failed:" + message);
                                    }
                                }
                            } catch (Throwable th5) {
                                if (MBridgeConstans.DEBUG) {
                                    th5.printStackTrace();
                                }
                                H5DownLoadManager.IOnDownLoadH5Source iOnDownLoadH5Source4 = iOnDownLoadH5Source;
                                if (iOnDownLoadH5Source4 != null) {
                                    try {
                                        iOnDownLoadH5Source4.onFailed(th5.getMessage());
                                    } catch (Exception e10) {
                                        e10.printStackTrace();
                                    }
                                }
                            }
                        }
                    }
                });
                return;
            }
            if (iOnDownLoadH5Source != null) {
                iOnDownLoadH5Source.onFailed("url is error");
            }
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }
}
