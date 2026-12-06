package com.bytedance.sdk.component.adexpress.IlO.MY;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class lEW {
    private static com.bytedance.sdk.component.adexpress.IlO.EO.IlO IlO;

    public static void IlO() {
        FileInputStream fileInputStream = null;
        try {
            try {
                File file = new File(Cc.lEW(), "temp_pkg_info.json");
                Long lValueOf = Long.valueOf(file.length());
                if (lValueOf.longValue() > 0 && file.exists() && file.isFile()) {
                    byte[] bArr = new byte[lValueOf.intValue()];
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        fileInputStream2.read(bArr);
                        com.bytedance.sdk.component.adexpress.IlO.EO.IlO IlO2 = com.bytedance.sdk.component.adexpress.IlO.EO.IlO.IlO(new JSONObject(new String(bArr, "utf-8")));
                        if (IlO2 != null) {
                            IlO = IlO2;
                            IlO.EO();
                        }
                        fileInputStream = fileInputStream2;
                    } catch (Throwable unused) {
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                            return;
                        }
                        return;
                    }
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
            } catch (IOException unused2) {
            }
        } catch (Throwable unused3) {
        }
    }

    public static synchronized com.bytedance.sdk.component.adexpress.IlO.EO.IlO MY() {
        return IlO;
    }

    public static synchronized void IlO(com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO) {
        if (ilO != null) {
            if (ilO.lEW()) {
                IlO = ilO;
            }
        }
    }

    public static void EO() {
        Cc.IlO(Cc.lEW(), MY(), "temp_pkg_info.json");
    }

    public static boolean IlO(String str) {
        return Cc.IlO(MY(), str);
    }

    public static boolean MY(com.bytedance.sdk.component.adexpress.IlO.EO.IlO ilO) {
        return Cc.EO(MY(), ilO);
    }

    public static void tV() {
        Cc.MY(Cc.lEW(), MY(), "temp_pkg_info.json");
        IlO = null;
    }
}
