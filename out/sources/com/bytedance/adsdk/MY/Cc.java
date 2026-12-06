package com.bytedance.adsdk.MY;

import android.content.Context;
import android.os.Trace;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public class Cc {
    private static int Bc = 0;
    private static String[] Cc = null;
    private static com.bytedance.adsdk.MY.tV.vCE DmF = null;
    private static boolean EO = true;
    private static volatile com.bytedance.adsdk.MY.tV.lEW EV = null;
    public static boolean IlO = false;
    private static boolean MY = false;
    private static com.bytedance.adsdk.MY.tV.Cc NV = null;
    private static int lEW = 0;
    private static volatile com.bytedance.adsdk.MY.tV.Bc rp = null;
    private static boolean tV = true;
    private static long[] vCE;

    public static void IlO(String str) {
        if (MY) {
            int i = Bc;
            if (i == 20) {
                lEW++;
                return;
            }
            Cc[i] = str;
            vCE[i] = System.nanoTime();
            Trace.beginSection(str);
            Bc++;
        }
    }

    public static float MY(String str) {
        int i = lEW;
        if (i > 0) {
            lEW = i - 1;
            return 0.0f;
        }
        if (!MY) {
            return 0.0f;
        }
        int i2 = Bc - 1;
        Bc = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (!str.equals(Cc[i2])) {
            throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + Cc[Bc] + ".");
        }
        Trace.endSection();
        return (System.nanoTime() - vCE[Bc]) / 1000000.0f;
    }

    public static com.bytedance.adsdk.MY.tV.lEW IlO(Context context) {
        com.bytedance.adsdk.MY.tV.lEW lew;
        com.bytedance.adsdk.MY.tV.lEW lew2 = EV;
        if (lew2 != null) {
            return lew2;
        }
        synchronized (com.bytedance.adsdk.MY.tV.lEW.class) {
            lew = EV;
            if (lew == null) {
                com.bytedance.adsdk.MY.tV.Bc bcMY = MY(context);
                com.bytedance.adsdk.MY.tV.vCE my = DmF;
                if (my == null) {
                    my = new com.bytedance.adsdk.MY.tV.MY();
                }
                lew = new com.bytedance.adsdk.MY.tV.lEW(bcMY, my);
                EV = lew;
            }
        }
        return lew;
    }

    public static com.bytedance.adsdk.MY.tV.Bc MY(Context context) {
        com.bytedance.adsdk.MY.tV.Bc bc;
        if (!EO) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        com.bytedance.adsdk.MY.tV.Bc bc2 = rp;
        if (bc2 != null) {
            return bc2;
        }
        synchronized (com.bytedance.adsdk.MY.tV.Bc.class) {
            bc = rp;
            if (bc == null) {
                com.bytedance.adsdk.MY.tV.Cc cc = NV;
                if (cc == null) {
                    cc = new com.bytedance.adsdk.MY.tV.Cc() { // from class: com.bytedance.adsdk.MY.Cc.1
                        @Override // com.bytedance.adsdk.MY.tV.Cc
                        public File IlO() {
                            return new File(applicationContext.getCacheDir(), "lottie_network_cache");
                        }
                    };
                }
                bc = new com.bytedance.adsdk.MY.tV.Bc(cc);
                rp = bc;
            }
        }
        return bc;
    }

    public static boolean IlO() {
        return tV;
    }
}
