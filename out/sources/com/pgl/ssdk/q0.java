package com.pgl.ssdk;

import android.os.Handler;

/* JADX INFO: loaded from: classes14.dex */
public class q0 {
    public static Handler a() {
        return z0.a().b();
    }

    public static Handler b() {
        return z0.a().c();
    }

    public static void a(Runnable runnable) {
        Handler handlerA;
        if (runnable == null || (handlerA = a()) == null) {
            return;
        }
        handlerA.post(runnable);
    }

    public static void b(Runnable runnable) {
        Handler handlerB;
        if (runnable == null || (handlerB = b()) == null) {
            return;
        }
        handlerB.post(runnable);
    }
}
