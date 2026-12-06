package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.core.config.models.SignalsConfig;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ci, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4389ci extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6376a;

    public C4389ci(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4389ci(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4389ci((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6376a;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C4530hi c4530hi = C4530hi.f6473a;
                c4530hi.getClass();
                Context context = AbstractC4674mk.f6581a;
                JSONObject jSONObject = null;
                if (context != null) {
                    c4530hi.getClass();
                    if (C4530hi.d == null) {
                        C4530hi.d = new Rh(context, "pub_signals_store");
                    }
                    Rh rh = C4530hi.d;
                    if (rh == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("prefDao");
                        rh = null;
                    }
                    String strA = rh.a("saved_signals");
                    if (strA != null) {
                        jSONObject = new JSONObject(strA);
                    }
                }
                if (jSONObject == null) {
                    return Unit.INSTANCE;
                }
                SignalsConfig.PublisherConfig publisherConfigD = C4530hi.d();
                JSONObject jSONObjectA = AbstractC4557ii.a(AbstractC4557ii.a(AbstractC4557ii.a(jSONObject, "obj_", publisherConfigD.getObj().getExpiry()), "auto_", publisherConfigD.getAuto().getExpiry()), "dir_", publisherConfigD.getDirect().getExpiry());
                this.f6376a = 1;
                if (c4530hi.a(jSONObjectA, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            U9.a(e);
        }
        return Unit.INSTANCE;
    }
}
