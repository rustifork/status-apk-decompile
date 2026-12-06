package com.inmobi.media;

import android.view.Surface;
import com.inmobi.media.videoPlayer.model.HtmlVideoPlaybackState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.c8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4379c8 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4803r8 f6369a;
    public final /* synthetic */ L8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4379c8(Continuation continuation, C4803r8 c4803r8, L8 l8) {
        super(2, continuation);
        this.f6369a = c4803r8;
        this.b = l8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4379c8(continuation, this.f6369a, this.b);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4379c8((Continuation) obj2, this.f6369a, this.b).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Surface surface;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.f6369a.j.set(Kh.c);
        this.f6369a.f6679n.seekTo(0L);
        U8 u8 = this.f6369a.z;
        if (!u8.g && (surface = u8.e) != null) {
            u8.g = true;
            u8.b.setVideoSurface(surface);
        }
        C4803r8 c4803r8 = this.f6369a;
        HtmlVideoPlaybackState htmlVideoPlaybackState = new HtmlVideoPlaybackState();
        htmlVideoPlaybackState.setDuration(this.b.b / 1000.0f);
        htmlVideoPlaybackState.setVideoUrl(this.b.f6004a);
        htmlVideoPlaybackState.setLatency(Boxing.boxLong(System.currentTimeMillis() - this.f6369a.s));
        htmlVideoPlaybackState.setMuted(this.f6369a.y.e);
        P8[] p8Arr = P8.f6091a;
        htmlVideoPlaybackState.setState("ready");
        htmlVideoPlaybackState.setTime(this.f6369a.f6679n.getCurrentPosition() / 1000.0f);
        c4803r8.a(new M8(htmlVideoPlaybackState, this.b.c));
        return Unit.INSTANCE;
    }
}
