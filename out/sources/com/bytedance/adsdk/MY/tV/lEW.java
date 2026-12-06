package com.bytedance.adsdk.MY.tV;

import android.content.Context;
import android.util.Pair;
import com.bytedance.adsdk.MY.rp;
import io.bidmachine.util.MimeTypes;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes9.dex */
public class lEW {
    private final Bc IlO;
    private final vCE MY;

    public lEW(Bc bc, vCE vce) {
        this.IlO = bc;
        this.MY = vce;
    }

    public rp<com.bytedance.adsdk.MY.Bc> IlO(Context context, String str, String str2) {
        com.bytedance.adsdk.MY.Bc bcMY = MY(context, str, str2);
        if (bcMY != null) {
            return new rp<>(bcMY);
        }
        return EO(context, str, str2);
    }

    private com.bytedance.adsdk.MY.Bc MY(Context context, String str, String str2) {
        Bc bc;
        Pair<EO, InputStream> pairIlO;
        rp<com.bytedance.adsdk.MY.Bc> rpVarMY;
        if (str2 == null || (bc = this.IlO) == null || (pairIlO = bc.IlO(str)) == null) {
            return null;
        }
        EO eo = (EO) pairIlO.first;
        InputStream inputStream = (InputStream) pairIlO.second;
        if (eo == EO.ZIP) {
            rpVarMY = com.bytedance.adsdk.MY.lEW.IlO(context, new ZipInputStream(inputStream), str2);
        } else {
            rpVarMY = com.bytedance.adsdk.MY.lEW.MY(inputStream, str2);
        }
        if (rpVarMY.IlO() != null) {
            return rpVarMY.IlO();
        }
        return null;
    }

    private rp<com.bytedance.adsdk.MY.Bc> EO(Context context, String str, String str2) {
        tV tVVar = null;
        try {
            try {
                tV tVVarIlO = this.MY.IlO(str);
                if (tVVarIlO.IlO()) {
                    rp<com.bytedance.adsdk.MY.Bc> rpVarIlO = IlO(context, str, tVVarIlO.MY(), tVVarIlO.EO(), str2);
                    rpVarIlO.IlO();
                    if (tVVarIlO != null) {
                        try {
                            tVVarIlO.close();
                        } catch (IOException unused) {
                        }
                    }
                    return rpVarIlO;
                }
                rp<com.bytedance.adsdk.MY.Bc> rpVar = new rp<>(new IllegalArgumentException(tVVarIlO.tV()));
                if (tVVarIlO != null) {
                    try {
                        tVVarIlO.close();
                    } catch (IOException unused2) {
                    }
                }
                return rpVar;
            } catch (Exception e) {
                rp<com.bytedance.adsdk.MY.Bc> rpVar2 = new rp<>(e);
                if (0 != 0) {
                    try {
                        tVVar.close();
                    } catch (IOException unused3) {
                    }
                }
                return rpVar2;
            }
        } finally {
        }
    }

    private rp<com.bytedance.adsdk.MY.Bc> IlO(Context context, String str, InputStream inputStream, String str2, String str3) throws IOException {
        rp<com.bytedance.adsdk.MY.Bc> rpVarIlO;
        EO eo;
        Bc bc;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains(MimeTypes.APPLICATION_ZIP) || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            EO eo2 = EO.ZIP;
            rpVarIlO = IlO(context, str, inputStream, str3);
            eo = eo2;
        } else {
            eo = EO.JSON;
            rpVarIlO = IlO(str, inputStream, str3);
        }
        if (str3 != null && rpVarIlO.IlO() != null && (bc = this.IlO) != null) {
            bc.IlO(str, eo);
        }
        return rpVarIlO;
    }

    private rp<com.bytedance.adsdk.MY.Bc> IlO(Context context, String str, InputStream inputStream, String str2) throws IOException {
        Bc bc;
        if (str2 == null || (bc = this.IlO) == null) {
            return com.bytedance.adsdk.MY.lEW.IlO(context, new ZipInputStream(inputStream), (String) null);
        }
        return com.bytedance.adsdk.MY.lEW.IlO(context, new ZipInputStream(new FileInputStream(bc.IlO(str, inputStream, EO.ZIP))), str);
    }

    private rp<com.bytedance.adsdk.MY.Bc> IlO(String str, InputStream inputStream, String str2) throws IOException {
        Bc bc;
        if (str2 == null || (bc = this.IlO) == null) {
            return com.bytedance.adsdk.MY.lEW.MY(inputStream, (String) null);
        }
        return com.bytedance.adsdk.MY.lEW.MY(new FileInputStream(bc.IlO(str, inputStream, EO.JSON).getAbsolutePath()), str);
    }
}
