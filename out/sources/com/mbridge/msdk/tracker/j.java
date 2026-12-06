package com.mbridge.msdk.tracker;

import android.util.Log;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ExecutorManager.java */
/* JADX INFO: loaded from: classes14.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile ThreadPoolExecutor f8157a;

    /* JADX INFO: compiled from: ExecutorManager.java */
    class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "MBridgeTrackThread");
        }
    }

    /* JADX INFO: compiled from: ExecutorManager.java */
    private static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f8159a;

        public b(Runnable runnable) {
            this.f8159a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y.b(this.f8159a)) {
                return;
            }
            try {
                this.f8159a.run();
            } catch (Exception e) {
                if (com.mbridge.msdk.tracker.a.f8151a) {
                    Log.e("TrackManager", "execute error", e);
                }
            }
        }
    }

    public void a(Runnable runnable) {
        if (this.f8157a == null) {
            this.f8157a = a();
        }
        if (this.f8157a.isShutdown()) {
            return;
        }
        this.f8157a.execute(new b(runnable));
    }

    private ThreadPoolExecutor a() {
        return new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
    }
}
