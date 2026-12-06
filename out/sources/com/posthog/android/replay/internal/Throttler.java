package com.posthog.android.replay.internal;

import com.posthog.android.internal.MainHandler;
import com.posthog.internal.PostHogDateProvider;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Throttler.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/posthog/android/replay/internal/Throttler;", "", "mainHandler", "Lcom/posthog/android/internal/MainHandler;", "dateProvider", "Lcom/posthog/internal/PostHogDateProvider;", "throttleDelayMs", "", "<init>", "(Lcom/posthog/android/internal/MainHandler;Lcom/posthog/internal/PostHogDateProvider;J)V", "lastCall", "delayNs", "isThrottling", "Ljava/util/concurrent/atomic/AtomicBoolean;", "throttle", "", "runnable", "Ljava/lang/Runnable;", "throttle$posthog_android_release", "executeAndReleaseThrottle", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Throttler {
    private final PostHogDateProvider dateProvider;
    private final long delayNs;
    private final AtomicBoolean isThrottling;
    private long lastCall;
    private final MainHandler mainHandler;

    public Throttler(MainHandler mainHandler, PostHogDateProvider dateProvider, long j) {
        Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
        Intrinsics.checkNotNullParameter(dateProvider, "dateProvider");
        this.mainHandler = mainHandler;
        this.dateProvider = dateProvider;
        this.delayNs = TimeUnit.MILLISECONDS.toNanos(j);
        this.isThrottling = new AtomicBoolean(false);
    }

    public final void throttle$posthog_android_release(final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        long jNanoTime = this.dateProvider.nanoTime() - this.lastCall;
        if (jNanoTime >= this.delayNs) {
            if (this.isThrottling.getAndSet(true)) {
                return;
            }
            executeAndReleaseThrottle(runnable);
        } else {
            if (this.isThrottling.getAndSet(true)) {
                return;
            }
            this.mainHandler.getHandler().postDelayed(new Runnable() { // from class: com.posthog.android.replay.internal.Throttler$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.executeAndReleaseThrottle(runnable);
                }
            }, TimeUnit.NANOSECONDS.toMillis(this.delayNs - jNanoTime));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeAndReleaseThrottle(Runnable runnable) {
        try {
            this.lastCall = this.dateProvider.nanoTime();
            runnable.run();
        } finally {
            this.isThrottling.set(false);
        }
    }
}
