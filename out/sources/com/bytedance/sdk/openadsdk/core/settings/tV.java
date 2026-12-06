package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    private static String EO = null;
    private static volatile String IlO = "";
    private static volatile String MY = "";
    private static volatile int tV;

    public static void IlO() {
        try {
            AppSet.getClient(cl.IlO()).getAppSetIdInfo().addOnSuccessListener(new OnSuccessListener<AppSetIdInfo>() { // from class: com.bytedance.sdk.openadsdk.core.settings.AppSetIdAndScope$1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public void onSuccess(AppSetIdInfo appSetIdInfo) {
                    String unused = tV.IlO = Integer.toString(appSetIdInfo.getScope());
                    String unused2 = tV.MY = appSetIdInfo.getId();
                    int unused3 = tV.tV = 1;
                }
            });
        } catch (Throwable unused) {
            tV = 2;
        }
    }

    public static String MY() {
        if (tV != 0) {
            return IlO;
        }
        IlO();
        return IlO;
    }

    public static String EO() {
        if (tV != 0) {
            return MY;
        }
        IlO();
        return MY;
    }

    public static String tV() {
        if (TextUtils.isEmpty(EO)) {
            EO = cl.IlO().getPackageManager().getInstallerPackageName(zLG.Cc());
        }
        if (EO == null) {
            EO = "";
        }
        return EO;
    }
}
