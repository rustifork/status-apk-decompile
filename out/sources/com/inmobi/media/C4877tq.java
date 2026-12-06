package com.inmobi.media;

import java.nio.charset.Charset;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlinx.coroutines.Deferred;
import okio.ByteString;

/* JADX INFO: renamed from: com.inmobi.media.tq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4877tq extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6739a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Y9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4877tq(String str, Y9 y9, Continuation continuation) {
        super(2, continuation);
        this.b = str;
        this.c = y9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4877tq(this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new C4877tq(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C4793qq c4793qq;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6739a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            xq xqVar = xq.f6826a;
            Deferred deferredA = xq.a(this.b, this.c);
            this.f6739a = 1;
            obj = deferredA.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Of of = (Of) obj;
        xq xqVar2 = xq.f6826a;
        if (of != null && AbstractC4846sn.a(of)) {
            ByteString byteStringD = of.d();
            Charset charset = Charsets.UTF_8;
            if (byteStringD.string(charset).length() > 0 && (c4793qq = xq.c) != null) {
                String str = this.b;
                IntRange intRange = Tf.f6187a;
                Intrinsics.checkNotNullParameter(of, "<this>");
                String strString = of.d().string(charset);
                Y9 y9 = this.c;
                String str2 = this.b;
                if (y9 != null) {
                    ((Z9) y9).c("WebResourceHandler", "downloadResourceAndSaveToCache() response received: " + str2);
                }
                Unit unit = Unit.INSTANCE;
                Boxing.boxBoolean(c4793qq.a(str, strString, this.c));
            }
        }
        return of;
    }
}
