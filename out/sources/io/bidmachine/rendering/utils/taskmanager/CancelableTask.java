package io.bidmachine.rendering.utils.taskmanager;

import io.bidmachine.util.Cancelable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CancelableTask implements Runnable, Cancelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f11274a = new AtomicBoolean(false);

    @Override // io.bidmachine.util.Cancelable
    public boolean isCanceled() {
        return this.f11274a.get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (isCanceled()) {
            return;
        }
        runTask();
    }

    public abstract void runTask();

    @Override // io.bidmachine.util.Cancelable
    public void setCancel(boolean isCancel) {
        this.f11274a.set(isCancel);
    }
}
