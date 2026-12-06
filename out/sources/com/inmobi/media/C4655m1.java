package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4655m1 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC4683n1 f6565a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4655m1(AbstractC4683n1 abstractC4683n1, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f6565a = abstractC4683n1;
        this.b = str;
        this.c = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4655m1(this.f6565a, this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4655m1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        com.inmobi.media.ads.network.common.model.Ad adB = this.f6565a.b(0);
        if (adB == null || !Intrinsics.areEqual(adB.getImpressionId(), this.b)) {
            Z9 z9 = this.f6565a.i;
            if (z9 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                z9.b("n1", "Impression ID is null for saveBlob");
            }
        } else {
            this.f6565a.a(adB, this.c);
            Z9 z92 = this.f6565a.i;
            if (z92 != null) {
                Intrinsics.checkNotNullExpressionValue("n1", "<get-TAG>(...)");
                z92.c("n1", "Updated blob " + this.c);
            }
        }
        return Unit.INSTANCE;
    }
}
