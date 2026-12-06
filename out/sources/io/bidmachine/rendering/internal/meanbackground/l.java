package io.bidmachine.rendering.internal.meanbackground;

import io.bidmachine.util.log.LoggerInstance;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
public final class l {
    private static final a b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LoggerInstance f11103a;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f11104a;
        Object b;
        long c;
        /* synthetic */ Object d;
        int f;

        b(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return l.this.a(null, null, this);
        }
    }

    static final class c extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11105a;
        final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, long j) {
            super(0);
            this.f11105a = str;
            this.b = j;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return this.f11105a + " took " + (System.currentTimeMillis() - this.b) + " ms";
        }
    }

    public l(LoggerInstance logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f11103a = logger;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, Function1 function1, Continuation continuation) {
        b bVar;
        long jCurrentTimeMillis;
        l lVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.f = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object objInvoke = bVar.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.f;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            jCurrentTimeMillis = System.currentTimeMillis();
            bVar.f11104a = this;
            bVar.b = str;
            bVar.c = jCurrentTimeMillis;
            bVar.f = 1;
            objInvoke = function1.invoke(bVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            lVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j = bVar.c;
            String str2 = (String) bVar.b;
            lVar = (l) bVar.f11104a;
            ResultKt.throwOnFailure(objInvoke);
            jCurrentTimeMillis = j;
            str = str2;
        }
        lVar.f11103a.d("MeanPerformanceMeasurer", new c(str, jCurrentTimeMillis));
        return objInvoke;
    }
}
