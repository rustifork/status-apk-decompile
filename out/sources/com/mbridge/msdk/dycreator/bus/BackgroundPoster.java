package com.mbridge.msdk.dycreator.bus;

import android.util.Log;

/* JADX INFO: loaded from: classes13.dex */
final class BackgroundPoster implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingPostQueue f7320a = new PendingPostQueue();
    private volatile boolean b;
    private final EventBus c;

    BackgroundPoster(EventBus eventBus) {
        this.c = eventBus;
    }

    public void enqueue(Subscription subscription, Object obj) {
        PendingPost pendingPostA = PendingPost.a(subscription, obj);
        synchronized (this) {
            this.f7320a.a(pendingPostA);
            if (!this.b) {
                this.b = true;
                EventBus.f7321n.execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost pendingPostA;
        while (true) {
            try {
                pendingPostA = this.f7320a.a(1000);
            } catch (InterruptedException e) {
                Log.w("Event", Thread.currentThread().getName() + " was interruppted", e);
                return;
            } finally {
                this.b = false;
            }
            if (pendingPostA == null) {
                synchronized (this) {
                    pendingPostA = this.f7320a.a();
                    if (pendingPostA == null) {
                        return;
                    }
                    this.b = false;
                }
            }
            this.c.a(pendingPostA);
        }
    }
}
