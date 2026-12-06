package com.bytedance.sdk.component.vCE.IlO.Bc;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.vCE.IlO.Cc;
import com.bytedance.sdk.component.vCE.IlO.lEW;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private static int EO = 3000;
    private static volatile HandlerThread IlO;
    private static volatile Handler MY;

    static {
        EO();
    }

    private static void EO() {
        HandlerThread handlerThreadIlO;
        Cc ccZPa = lEW.Bc().zPa();
        if (ccZPa != null && (handlerThreadIlO = ccZPa.IlO("csj_ad_log", 10)) != null) {
            IlO = handlerThreadIlO;
            return;
        }
        HandlerThread handlerThread = new HandlerThread("csj_ad_log", 10);
        IlO = handlerThread;
        handlerThread.start();
    }

    public static Handler IlO() {
        if (IlO == null || !IlO.isAlive()) {
            synchronized (IlO.class) {
                if (IlO == null || !IlO.isAlive()) {
                    EO();
                    MY = new Handler(IlO.getLooper());
                }
            }
        } else if (MY == null) {
            synchronized (IlO.class) {
                if (MY == null) {
                    MY = new Handler(IlO.getLooper());
                }
            }
        }
        return MY;
    }

    public static int MY() {
        if (EO <= 0) {
            EO = 3000;
        }
        return EO;
    }
}
