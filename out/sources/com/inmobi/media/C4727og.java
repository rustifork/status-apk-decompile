package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.core.config.models.AdConfig;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: renamed from: com.inmobi.media.og, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4727og extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6620a;
    public /* synthetic */ Object b;
    public final /* synthetic */ AdConfig.OmidConfig c;
    public final /* synthetic */ Context d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4727og(AdConfig.OmidConfig omidConfig, Context context, Continuation continuation) {
        super(2, continuation);
        this.c = omidConfig;
        this.d = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C4727og c4727og = new C4727og(this.c, this.d, continuation);
        c4727og.b = obj;
        return c4727og;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4727og) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b4, code lost:
    
        if (r15 == r1) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objM15024constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6620a;
        try {
        } catch (Throwable th) {
            Result.Companion companion = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AdConfig.OmidConfig omidConfig = this.c;
            Result.Companion companion2 = Result.INSTANCE;
            this.f6620a = 1;
            String url = omidConfig.getUrl();
            int maxRetries = omidConfig.getMaxRetries();
            int retryInterval = omidConfig.getRetryInterval();
            IntRange intRange = Tf.f6187a;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new C4923vg(new Kf(url, null, null, null, new C4391ck(maxRetries, retryInterval * 1000, 0), false, 46), null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        objM15024constructorimpl = Result.m15024constructorimpl((String) obj);
        if (Result.m15027exceptionOrNullimpl(objM15024constructorimpl) != null) {
            C4811rg.b.set(0);
        }
        Context context = this.d;
        if (Result.m15031isSuccessimpl(objM15024constructorimpl)) {
            String str = (String) objM15024constructorimpl;
            C4811rg.b.set(1);
            C4811rg c4811rg = C4811rg.f6687a;
            C4896ug c4896ug = C4811rg.c;
            if (c4896ug == null) {
                c4896ug = new C4896ug(context);
                C4811rg.c = c4896ug;
            }
            this.b = objM15024constructorimpl;
            this.f6620a = 2;
            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C4867tg(c4896ug, str, null), this);
            if (objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
