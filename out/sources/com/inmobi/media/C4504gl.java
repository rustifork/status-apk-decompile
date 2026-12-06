package com.inmobi.media;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.inmobi.media.gl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4504gl extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4560il f6454a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4504gl(C4560il c4560il, Continuation continuation) {
        super(2, continuation);
        this.f6454a = c4560il;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4504gl(this.f6454a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4504gl(this.f6454a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        return Z5.a(this.f6454a.f5883a) ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
    }
}
