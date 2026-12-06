package com.posthog.android.replay.internal;

import android.view.View;
import android.view.ViewTreeObserver;
import com.posthog.android.internal.MainHandler;
import com.posthog.internal.PostHogDateProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NextDrawListener.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/posthog/android/replay/internal/NextDrawListener;", "Landroid/view/ViewTreeObserver$OnDrawListener;", "view", "Landroid/view/View;", "mainHandler", "Lcom/posthog/android/internal/MainHandler;", "dateProvider", "Lcom/posthog/internal/PostHogDateProvider;", "throttleDelayMs", "", "onDrawCallback", "Lkotlin/Function0;", "", "onDrawThrottlerCallback", "<init>", "(Landroid/view/View;Lcom/posthog/android/internal/MainHandler;Lcom/posthog/internal/PostHogDateProvider;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "throttler", "Lcom/posthog/android/replay/internal/Throttler;", "onDraw", "safelyRegisterForNextDraw", "Companion", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NextDrawListener implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function0<Unit> onDrawCallback;
    private final Function0<Unit> onDrawThrottlerCallback;
    private final Throttler throttler;
    private final View view;

    public NextDrawListener(View view, MainHandler mainHandler, PostHogDateProvider dateProvider, long j, Function0<Unit> onDrawCallback, Function0<Unit> onDrawThrottlerCallback) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
        Intrinsics.checkNotNullParameter(dateProvider, "dateProvider");
        Intrinsics.checkNotNullParameter(onDrawCallback, "onDrawCallback");
        Intrinsics.checkNotNullParameter(onDrawThrottlerCallback, "onDrawThrottlerCallback");
        this.view = view;
        this.onDrawCallback = onDrawCallback;
        this.onDrawThrottlerCallback = onDrawThrottlerCallback;
        this.throttler = new Throttler(mainHandler, dateProvider, j);
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        this.onDrawCallback.invoke();
        this.throttler.throttle$posthog_android_release(new Runnable() { // from class: com.posthog.android.replay.internal.NextDrawListener$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                NextDrawListener.onDraw$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDraw$lambda$0(NextDrawListener nextDrawListener) {
        nextDrawListener.onDrawThrottlerCallback.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void safelyRegisterForNextDraw() {
        ViewTreeObserver viewTreeObserver;
        if (!NextDrawListenerKt.isAlive(this.view) || (viewTreeObserver = this.view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnDrawListener(this);
    }

    /* JADX INFO: compiled from: NextDrawListener.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/posthog/android/replay/internal/NextDrawListener$Companion;", "", "<init>", "()V", "onNextDraw", "Lcom/posthog/android/replay/internal/NextDrawListener;", "Landroid/view/View;", "mainHandler", "Lcom/posthog/android/internal/MainHandler;", "dateProvider", "Lcom/posthog/internal/PostHogDateProvider;", "throttleDelayMs", "", "onDrawCallback", "Lkotlin/Function0;", "", "onDrawThrottlerCallback", "onNextDraw$posthog_android_release", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NextDrawListener onNextDraw$posthog_android_release(View view, MainHandler mainHandler, PostHogDateProvider dateProvider, long j, Function0<Unit> onDrawCallback, Function0<Unit> onDrawThrottlerCallback) {
            Intrinsics.checkNotNullParameter(view, "<this>");
            Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
            Intrinsics.checkNotNullParameter(dateProvider, "dateProvider");
            Intrinsics.checkNotNullParameter(onDrawCallback, "onDrawCallback");
            Intrinsics.checkNotNullParameter(onDrawThrottlerCallback, "onDrawThrottlerCallback");
            NextDrawListener nextDrawListener = new NextDrawListener(view, mainHandler, dateProvider, j, onDrawCallback, onDrawThrottlerCallback);
            nextDrawListener.safelyRegisterForNextDraw();
            return nextDrawListener;
        }
    }
}
