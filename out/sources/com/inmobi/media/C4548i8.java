package com.inmobi.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: renamed from: com.inmobi.media.i8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4548i8 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4803r8 f6486a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4548i8(Continuation continuation, C4803r8 c4803r8) {
        super(2, continuation);
        this.f6486a = c4803r8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4548i8(continuation, this.f6486a);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4548i8((Continuation) obj2, this.f6486a).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (this.f6486a.c() == Kh.f) {
            this.f6486a.f6679n.seekTo(0L);
            C4803r8 c4803r8 = this.f6486a;
            c4803r8.j.set(Kh.c);
        }
        C4942w8 c4942w8 = this.f6486a.y;
        if (c4942w8.e) {
            c4942w8.a();
            c4942w8.d.a();
        } else {
            AbstractC4772q5.a(c4942w8.f6790a, new C4915v8(c4942w8, null));
        }
        V6 v6 = this.f6486a.x;
        if (!v6.d.getAndSet(true)) {
            CoroutineScope coroutineScope = v6.b;
            long j = v6.k;
            T6 action = new T6(v6, null);
            Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
            Intrinsics.checkNotNullParameter(action, "action");
            v6.e = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new C4403d4(j, null, action), 2, null);
            CoroutineScope coroutineScope2 = v6.b;
            long j2 = v6.l;
            U6 action2 = new U6(v6, null);
            Intrinsics.checkNotNullParameter(coroutineScope2, "<this>");
            Intrinsics.checkNotNullParameter(action2, "action");
            v6.f = BuildersKt__Builders_commonKt.launch$default(coroutineScope2, Dispatchers.getMain().getImmediate(), null, new C4403d4(j2, null, action2), 2, null);
        }
        this.f6486a.f6679n.play();
        C4803r8 c4803r82 = this.f6486a;
        c4803r82.j.set(Kh.d);
        C4803r8 c4803r83 = this.f6486a;
        c4803r83.a(new C4932vp(c4803r83.f6679n.getCurrentPosition()));
        return Unit.INSTANCE;
    }
}
