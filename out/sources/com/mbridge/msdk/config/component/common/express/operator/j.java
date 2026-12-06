package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.List;

/* JADX INFO: compiled from: OperatorFile.java */
/* JADX INFO: loaded from: classes13.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f7016a;

    public j(com.mbridge.msdk.config.component.common.express.operator.parts.c cVar) {
        this.f7016a = cVar;
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(String str, Object obj, Object obj2) {
        try {
            if (com.mbridge.msdk.config.component.common.util.c.c("870").equals(str)) {
                return a(obj2);
            }
            if (com.mbridge.msdk.config.component.common.util.c.c("901").equals(str)) {
                return b(obj2);
            }
            File file = new File(String.valueOf(obj));
            if (!file.exists()) {
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
            }
            if (!com.mbridge.msdk.config.component.common.util.c.c("871").equals(str) && !com.mbridge.msdk.config.component.common.util.c.c("872").equals(str)) {
                if (com.mbridge.msdk.config.component.common.util.c.c("873").equals(str)) {
                    return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Long.valueOf(file.length()));
                }
                if (com.mbridge.msdk.config.component.common.util.c.c("874").equals(str)) {
                    return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(file));
                }
                q0.b("OperatorFile", "Unknown file operation: " + str);
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
            }
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Long.valueOf(file.lastModified()));
        } catch (Exception e) {
            q0.b("OperatorFile", "Error handling file operation: " + str + ", " + e.getMessage(), e);
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
        }
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String str, Object obj, Object obj2) {
        return TextUtils.isEmpty(str) ? com.mbridge.msdk.config.component.common.express.operator.parts.a.c() : a(str) ? b(str, obj, obj2) : com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.mbridge.msdk.config.component.common.express.operator.parts.a a(Object obj) {
        String strValueOf;
        int i;
        String strG;
        int i2 = 0;
        if (obj instanceof List) {
            List list = (List) obj;
            String strValueOf2 = String.valueOf(list.get(0));
            if (list.size() <= 1) {
                strValueOf = "1";
            } else {
                strValueOf = String.valueOf(list.get(1));
            }
            if (!TextUtils.isEmpty(strValueOf2) && !strValueOf2.equalsIgnoreCase("null")) {
                if (TextUtils.isEmpty(strValueOf) || strValueOf.equalsIgnoreCase("null")) {
                    i = 1;
                    if (i != 1) {
                        strG = com.mbridge.msdk.config.component.common.file.a.c(strValueOf2);
                    } else {
                        strG = com.mbridge.msdk.config.component.common.file.a.g(strValueOf2);
                    }
                    i2 = !TextUtils.isEmpty(strG) ? 1 : 0;
                } else {
                    try {
                        i = Integer.parseInt(strValueOf);
                    } catch (Throwable unused) {
                        i = 1;
                    }
                    if (i != 1) {
                    }
                    i2 = !TextUtils.isEmpty(strG) ? 1 : 0;
                }
            } else {
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
            }
        }
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Integer.valueOf(i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(Object obj) {
        String strG;
        String strValueOf;
        int i;
        if (obj instanceof List) {
            List list = (List) obj;
            String strValueOf2 = String.valueOf(list.get(0));
            if (list.size() <= 1) {
                strValueOf = "1";
            } else {
                strValueOf = String.valueOf(list.get(1));
            }
            if (!TextUtils.isEmpty(strValueOf2) && !strValueOf2.equalsIgnoreCase("null")) {
                if (TextUtils.isEmpty(strValueOf) || strValueOf.equalsIgnoreCase("null")) {
                    i = 1;
                    if (i != 1) {
                        String strConcat = "template".concat(DomExceptionUtils.SEPARATOR).concat(strValueOf2);
                        strG = com.mbridge.msdk.config.component.common.file.a.j(strConcat) ? "assets://".concat(strConcat) : "";
                    } else {
                        strG = com.mbridge.msdk.config.component.common.file.a.g(strValueOf2);
                    }
                } else {
                    try {
                        i = Integer.parseInt(strValueOf);
                    } catch (Throwable unused) {
                        i = 1;
                    }
                    if (i != 1) {
                    }
                }
            } else {
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
            }
        }
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(TextUtils.isEmpty(strG) ? "" : strG);
    }

    private String a(File file) {
        int i;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[8192];
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i2);
            }
            fileInputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
            }
            return sb.toString();
        } catch (Exception e) {
            q0.b("OperatorFile", "Calculate MD5 error: " + e.getMessage());
            return null;
        }
    }

    private boolean a(String str) {
        return str.equals(com.mbridge.msdk.config.component.common.util.c.c("870")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("871")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("872")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("873")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("874")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("901"));
    }
}
