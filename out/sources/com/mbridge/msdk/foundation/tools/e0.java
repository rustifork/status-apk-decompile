package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.MBridgeConstans;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: LimitExecutor.java */
/* JADX INFO: loaded from: classes13.dex */
public class e0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Runnable f7545a;
    private Runnable b;

    /* JADX INFO: compiled from: LimitExecutor.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f7546a;

        a(Runnable runnable) {
            this.f7546a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f7546a.run();
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    q0.b("LimitExecutor", e.getMessage());
                }
            } finally {
                e0.this.a();
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        if (this.f7545a == null) {
            this.f7545a = a(runnable);
            c0.a().execute(this.f7545a);
        } else if (this.b == null) {
            this.b = a(runnable);
        }
    }

    private Runnable a(Runnable runnable) {
        return new a(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        Runnable runnable = this.b;
        this.f7545a = runnable;
        this.b = null;
        if (runnable != null) {
            c0.a().execute(this.f7545a);
        }
    }
}
