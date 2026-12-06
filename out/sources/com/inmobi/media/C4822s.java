package com.inmobi.media;

import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4822s extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4732ol f6696a;
    public int b;
    public final /* synthetic */ C4960x c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4822s(C4960x c4960x, String str, int i, int i2, int i3, Continuation continuation) {
        super(2, continuation);
        this.c = c4960x;
        this.d = str;
        this.e = i;
        this.f = i2;
        this.g = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4822s(this.c, this.d, this.e, this.f, this.g, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4822s) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws C4412dd {
        C4732ol c4732ol;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.b;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            C4732ol c4732ol2 = new C4732ol(this.c.f6806a);
            c4732ol2.setLayoutParams(new ViewGroup.LayoutParams(this.f, this.g));
            C4960x c4960x = this.c;
            String str = this.d;
            int i2 = this.e;
            this.f6696a = c4732ol2;
            this.b = 1;
            Object objA = C4960x.a(c4960x, c4732ol2, str, i2, this);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            c4732ol = c4732ol2;
            obj = objA;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4732ol = this.f6696a;
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return c4732ol;
        }
        throw new C4412dd();
    }
}
