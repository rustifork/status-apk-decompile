package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: com.inmobi.media.pd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4752pd extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6636a;
    public final /* synthetic */ C4780qd b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4752pd(C4780qd c4780qd, Continuation continuation) {
        super(2, continuation);
        this.b = c4780qd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4752pd(this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4752pd(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6636a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            C4780qd c4780qd = this.b;
            String str = c4780qd.f6658a;
            int i2 = c4780qd.b;
            int i3 = c4780qd.c;
            IntRange intRange = Tf.f6187a;
            c4780qd.g = new Kf(str, null, null, null, new C4391ck(i2, i3 * 1000, 0), false, 46);
            C4780qd c4780qd2 = this.b;
            Kf kf = c4780qd2.g;
            Context context = AbstractC4674mk.f6581a;
            if (context != null) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter("mraid_js_store", "sharePrefFile");
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db dbA = Cb.a(context, "mraid_js_store");
                Intrinsics.checkNotNullParameter("last_ts", "key");
                if ((System.currentTimeMillis() / ((long) 1000)) - dbA.f5821a.getLong("last_ts", 0L) > c4780qd2.d && kf != null) {
                    C4493ga c4493ga = (C4493ga) If.c.getValue();
                    this.f6636a = 1;
                    objA = c4493ga.f6446a.a(kf, this);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        objA = obj;
        Of of = (Of) objA;
        Context context2 = AbstractC4674mk.f6581a;
        if (!AbstractC4846sn.a(of)) {
            C4780qd c4780qd3 = this.b;
            Y9 y9 = c4780qd3.e;
            if (y9 != null) {
                String str2 = c4780qd3.f;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((Z9) y9).b(str2, "Getting MRAID Js from server failed.");
            }
        } else if (context2 != null) {
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter("mraid_js_store", "sharePrefFile");
            ConcurrentHashMap concurrentHashMap2 = Db.b;
            Db dbA2 = Cb.a(context2, "mraid_js_store");
            IntRange intRange2 = Tf.f6187a;
            Intrinsics.checkNotNullParameter(of, "<this>");
            String value = of.d().string(Charsets.UTF_8);
            Intrinsics.checkNotNullParameter("mraid_js_string", "key");
            Intrinsics.checkNotNullParameter(value, "value");
            dbA2.a("mraid_js_string", value, false);
            dbA2.a("last_ts", System.currentTimeMillis() / ((long) 1000), false);
        }
        return Unit.INSTANCE;
    }
}
