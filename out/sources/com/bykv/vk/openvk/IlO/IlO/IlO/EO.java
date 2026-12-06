package com.bykv.vk.openvk.IlO.IlO.IlO;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.MY.IlO.EV;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    private static EV Cc = null;
    private static String EO = null;
    public static boolean IlO = false;
    private static Context MY = null;
    private static boolean tV = false;
    private static int vCE = 1;

    public static Context IlO() {
        return MY;
    }

    public static String MY() {
        if (TextUtils.isEmpty(EO)) {
            try {
                File file = new File(IlO().getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                EO = file.getAbsolutePath();
            } catch (Throwable unused) {
            }
        }
        return EO;
    }

    public static void IlO(Context context, String str) {
        MY = context;
        EO = str;
    }

    public static boolean EO() {
        return tV;
    }

    public static void IlO(boolean z) {
        tV = z;
    }

    public static EV tV() {
        if (Cc == null) {
            Cc = new EV.IlO("v_config").IlO(10000L, TimeUnit.MILLISECONDS).MY(10000L, TimeUnit.MILLISECONDS).EO(10000L, TimeUnit.MILLISECONDS).IlO();
        }
        return Cc;
    }

    public static void IlO(EV ev) {
        Cc = ev;
    }

    public static boolean Cc() {
        return IlO;
    }

    public static void IlO(int i) {
        vCE = i;
    }

    public static int vCE() {
        return vCE;
    }
}
