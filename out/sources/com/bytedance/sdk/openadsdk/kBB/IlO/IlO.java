package com.bytedance.sdk.openadsdk.kBB.IlO;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.lEW;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private static Handler IlO;
    private static HandlerThread MY;

    public static Handler IlO() {
        try {
            HandlerThread handlerThread = MY;
            if (handlerThread == null || !handlerThread.isAlive()) {
                synchronized (IlO.class) {
                    HandlerThread handlerThread2 = MY;
                    if (handlerThread2 == null || !handlerThread2.isAlive()) {
                        MY = lEW.IlO("csj_ev");
                        IlO = new Handler(MY.getLooper());
                    }
                }
            } else if (IlO == null) {
                synchronized (IlO.class) {
                    if (IlO == null) {
                        IlO = new Handler(MY.getLooper());
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return IlO;
    }
}
