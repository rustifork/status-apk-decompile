package com.moloco.sdk.acm.eventprocessing;

import io.ktor.http.HeadersBuilder;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.acm.http.e f8598a;
    public final com.moloco.sdk.acm.db.d b;
    public final f c;
    public final Function1<HeadersBuilder, Unit> d;
    public final String e;

    @DebugMetadata(c = "com.moloco.sdk.acm.eventprocessing.RequestAndPurgeDBImpl", f = "RequestAndPurgeDB.kt", i = {0, 1}, l = {38, 48}, m = "invoke-IoAF18A", n = {"this", "this"}, s = {"L$0", "L$0"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8599a;
        public /* synthetic */ Object b;
        public int d;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            Object objA = k.this.a(this);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Result.m15023boximpl(objA);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(com.moloco.sdk.acm.http.e metricsRequest, com.moloco.sdk.acm.db.d metricsDAO, f dataAgeChecker, Function1<? super HeadersBuilder, Unit> headers) {
        Intrinsics.checkNotNullParameter(metricsRequest, "metricsRequest");
        Intrinsics.checkNotNullParameter(metricsDAO, "metricsDAO");
        Intrinsics.checkNotNullParameter(dataAgeChecker, "dataAgeChecker");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f8598a = metricsRequest;
        this.b = metricsDAO;
        this.c = dataAgeChecker;
        this.d = headers;
        this.e = "RequestAndPurgeDB";
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.moloco.sdk.acm.eventprocessing.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(Continuation<? super Result<String>> continuation) {
        a aVar;
        k kVar;
        Object objA;
        k kVar2;
        Throwable thM15027exceptionOrNullimpl;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.d = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objA2 = aVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA2);
            com.moloco.sdk.acm.db.d dVar = this.b;
            aVar.f8599a = this;
            aVar.d = 1;
            objA2 = dVar.a(aVar);
            if (objA2 != coroutine_suspended) {
                kVar = this;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kVar2 = (k) aVar.f8599a;
            ResultKt.throwOnFailure(objA2);
            objA = ((Result) objA2).getValue();
            if (Result.m15031isSuccessimpl(objA)) {
                com.moloco.sdk.acm.services.e.b(com.moloco.sdk.acm.services.e.f8620a, kVar2.e, "Request Success", false, 4, null);
            }
            thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objA);
            if (thM15027exceptionOrNullimpl != null) {
                com.moloco.sdk.acm.services.e.a(com.moloco.sdk.acm.services.e.f8620a, kVar2.e, "Request failure: " + thM15027exceptionOrNullimpl.getMessage(), null, false, 12, null);
            }
            return objA;
        }
        kVar = (k) aVar.f8599a;
        ResultKt.throwOnFailure(objA2);
        List<com.moloco.sdk.acm.db.b> list = (List) objA2;
        com.moloco.sdk.acm.services.e.b(com.moloco.sdk.acm.services.e.f8620a, kVar.e, list.size() + " events processed.", false, 4, null);
        com.moloco.sdk.acm.http.d dVarA = new b(kVar.c).a(list);
        if (dVarA.a().isEmpty() && dVarA.b().isEmpty()) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m15024constructorimpl("No metrics to process");
        }
        com.moloco.sdk.acm.http.e eVar = kVar.f8598a;
        Function1<HeadersBuilder, Unit> function1 = kVar.d;
        aVar.f8599a = kVar;
        aVar.d = 2;
        objA = eVar.a(dVarA, function1, aVar);
        if (objA != coroutine_suspended) {
            kVar2 = kVar;
            if (Result.m15031isSuccessimpl(objA)) {
            }
            thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objA);
            if (thM15027exceptionOrNullimpl != null) {
            }
            return objA;
        }
        return coroutine_suspended;
    }
}
