package com.inmobi.media;

import android.transition.TransitionManager;
import android.widget.RelativeLayout;
import com.inmobi.media.videoPlayer.model.VideoViewPosition;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.q8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4775q8 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4803r8 f6653a;
    public final /* synthetic */ VideoViewPosition b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4775q8(Continuation continuation, C4803r8 c4803r8, VideoViewPosition videoViewPosition) {
        super(2, continuation);
        this.f6653a = c4803r8;
        this.b = videoViewPosition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4775q8(continuation, this.f6653a, this.b);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4775q8((Continuation) obj2, this.f6653a, this.b).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        TransitionManager.beginDelayedTransition(this.f6653a.l);
        this.f6653a.e.setVideoViewPosition(this.b);
        int iB = (int) (AbstractC4601k6.b() * this.b.getWidth());
        int iB2 = (int) (AbstractC4601k6.b() * this.b.getHeight());
        C8 c8 = this.f6653a.l;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iB, iB2);
        if (this.f6653a.e.getVideoViewPosition() != null) {
            layoutParams.setMargins((int) (AbstractC4601k6.b() * this.b.getX()), (int) (AbstractC4601k6.b() * this.b.getY()), 0, 0);
        }
        c8.setLayoutParams(layoutParams);
        this.f6653a.l.requestLayout();
        return Unit.INSTANCE;
    }
}
