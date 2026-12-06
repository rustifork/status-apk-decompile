package com.composables.core;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ScrollArea.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u0018\u001a\u00020\u0013H\u0002J\u0006\u0010\u0019\u001a\u00020\u0013J\u0006\u0010\u001a\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/composables/core/TrackPressScroller;", "", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "sliderAdapter", "Lcom/composables/core/SliderAdapter;", "reverseLayout", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/composables/core/SliderAdapter;Z)V", "direction", "", "offset", "", "Ljava/lang/Float;", "job", "Lkotlinx/coroutines/Job;", "directionOfScrollTowards", "scrollTowardsCurrentOffset", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startScrolling", "onPress", "onMovePressed", "cleanupAfterGesture", "onRelease", "onGestureCancelled", "core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class TrackPressScroller {
    private final CoroutineScope coroutineScope;
    private int direction;
    private Job job;
    private Float offset;
    private final boolean reverseLayout;
    private final SliderAdapter sliderAdapter;

    public TrackPressScroller(CoroutineScope coroutineScope, SliderAdapter sliderAdapter, boolean z) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(sliderAdapter, "sliderAdapter");
        this.coroutineScope = coroutineScope;
        this.sliderAdapter = sliderAdapter;
        this.reverseLayout = z;
    }

    private final int directionOfScrollTowards(float offset) {
        IntRange thumbPixelRange = ScrollAreaKt.getThumbPixelRange(this.sliderAdapter);
        if (offset < thumbPixelRange.getFirst()) {
            return this.reverseLayout ? 1 : -1;
        }
        if (offset > thumbPixelRange.getLast()) {
            return this.reverseLayout ? -1 : 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object scrollTowardsCurrentOffset(Continuation<? super Unit> continuation) {
        Float f = this.offset;
        if (f != null) {
            int iDirectionOfScrollTowards = directionOfScrollTowards(f.floatValue());
            if (iDirectionOfScrollTowards != this.direction) {
                return Unit.INSTANCE;
            }
            ScrollAreaState adapter = this.sliderAdapter.getAdapter();
            Object objScrollTo = adapter.scrollTo(adapter.getScrollOffset() + (((double) iDirectionOfScrollTowards) * adapter.getViewportSize()), continuation);
            if (objScrollTo == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objScrollTo;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.composables.core.TrackPressScroller$startScrolling$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScrollArea.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.composables.core.TrackPressScroller$startScrolling$1", f = "ScrollArea.kt", i = {}, l = {600, 601, 603, 604}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TrackPressScroller.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0061 -> B:20:0x0048). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (TrackPressScroller.this.scrollTowardsCurrentOffset(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        this.label = 4;
                        if (DelayKt.delay(100L, this) != coroutine_suspended) {
                            this.label = 3;
                            if (TrackPressScroller.this.scrollTowardsCurrentOffset(this) != coroutine_suspended) {
                                this.label = 4;
                                if (DelayKt.delay(100L, this) != coroutine_suspended) {
                                }
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                ResultKt.throwOnFailure(obj);
                this.label = 3;
                if (TrackPressScroller.this.scrollTowardsCurrentOffset(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 2;
            if (DelayKt.delay(300L, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
    }

    private final void startScrolling() {
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.job = BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(null), 3, null);
    }

    public final void onPress(float offset) {
        this.offset = Float.valueOf(offset);
        int iDirectionOfScrollTowards = directionOfScrollTowards(offset);
        this.direction = iDirectionOfScrollTowards;
        if (iDirectionOfScrollTowards != 0) {
            startScrolling();
        }
    }

    public final void onMovePressed(float offset) {
        this.offset = Float.valueOf(offset);
    }

    private final void cleanupAfterGesture() {
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.direction = 0;
        this.offset = null;
    }

    public final void onRelease() {
        cleanupAfterGesture();
    }

    public final void onGestureCancelled() {
        cleanupAfterGesture();
    }
}
