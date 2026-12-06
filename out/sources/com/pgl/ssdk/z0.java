package com.pgl.ssdk;

import android.os.HandlerThread;
import com.pgl.ssdk.d1;

/* JADX INFO: loaded from: classes14.dex */
public class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c1<a1> f9898a;
    private d1 b;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final z0 f9899a = new z0();
    }

    public static z0 a() {
        return b.f9899a;
    }

    public d1 b() {
        if (this.b == null) {
            synchronized (z0.class) {
                if (this.b == null) {
                    this.b = a("ssdk_net_handler");
                }
            }
        }
        return this.b;
    }

    public d1 c() {
        if (this.b == null) {
            synchronized (z0.class) {
                if (this.b == null) {
                    this.b = a("ssdk_handler");
                }
            }
        }
        return this.b;
    }

    private z0() {
        this.f9898a = c1.a(2);
    }

    public d1 a(String str) {
        return b(null, str);
    }

    private a1 a(d1.a aVar, String str) {
        try {
            HandlerThread handlerThread = new HandlerThread(str);
            handlerThread.start();
            return new a1(handlerThread, aVar);
        } catch (Throwable unused) {
            return null;
        }
    }

    public d1 b(d1.a aVar, String str) {
        a1 a1Var = (a1) this.f9898a.a();
        if (a1Var != null) {
            a1Var.a(aVar);
            a1Var.a(str);
            return a1Var;
        }
        return a(aVar, str);
    }
}
