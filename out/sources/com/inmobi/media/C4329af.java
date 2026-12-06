package com.inmobi.media;

import android.media.MediaPlayer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.af, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4329af extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4357bf f6337a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4329af(C4357bf c4357bf, Continuation continuation) {
        super(2, continuation);
        this.f6337a = c4357bf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4329af(this.f6337a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4329af(this.f6337a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (this.f6337a.f.e()) {
            C4357bf c4357bf = this.f6337a;
            MediaPlayer mediaPlayer = c4357bf.c;
            Intrinsics.checkNotNullParameter(mediaPlayer, "<this>");
            try {
                mediaPlayer.setVolume(1.0f, 1.0f);
            } catch (IllegalStateException unused) {
            }
            c4357bf.a(c4357bf.k, c4357bf.j);
            AbstractC4772q5.a(c4357bf.e, c4357bf.b, new C4626l2(1.0f, false));
            c4357bf.i = false;
        } else {
            this.f6337a.a();
        }
        return Unit.INSTANCE;
    }
}
