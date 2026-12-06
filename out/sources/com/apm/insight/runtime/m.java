package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: compiled from: NpthHandlerThread.java */
/* JADX INFO: loaded from: classes9.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile p f4621a;
    private static volatile Handler b;

    private static HandlerThread b() {
        if (f4621a == null) {
            synchronized (m.class) {
                if (f4621a == null) {
                    p pVar = new p("default_npth_thread");
                    f4621a = pVar;
                    pVar.b();
                }
            }
        }
        return f4621a.c();
    }

    public static p a() {
        if (f4621a == null) {
            b();
        }
        return f4621a;
    }
}
