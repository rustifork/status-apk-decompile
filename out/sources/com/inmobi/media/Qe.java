package com.inmobi.media;

import android.media.MediaPlayer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Qe extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Te f6115a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Qe(Te te, Continuation continuation) {
        super(2, continuation);
        this.f6115a = te;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Qe(this.f6115a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new Qe(this.f6115a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Te te = this.f6115a;
        if (te.b.b) {
            C4876tp c4876tp = te.l;
            c4876tp.c();
            c4876tp.g = -1;
            c4876tp.b();
            MediaPlayer mediaPlayer = this.f6115a.j;
            Intrinsics.checkNotNullParameter(mediaPlayer, "<this>");
            try {
                mediaPlayer.seekTo(0);
            } catch (IllegalStateException unused) {
            }
            MediaPlayer mediaPlayer2 = this.f6115a.j;
            Intrinsics.checkNotNullParameter(mediaPlayer2, "<this>");
            try {
                mediaPlayer2.start();
            } catch (IllegalStateException unused2) {
            }
        } else {
            te.l.c();
            Oh oh = (Oh) this.f6115a.m.i.d.getValue();
            oh.f.set(true);
            AbstractC4547i7.a(oh.e);
            oh.e = null;
            this.f6115a.g = Kh.f;
        }
        return Unit.INSTANCE;
    }
}
