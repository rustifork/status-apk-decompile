package com.unity3d.services.core.extensions;

import com.unity3d.services.core.log.DeviceLog;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: TaskExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001aq\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\n21\u0010\u000b\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\fH\u0086@¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"withRetry", "T", "retryDelay", "", "retries", "", "scalingFactor", "", "fallbackException", "Ljava/lang/Exception;", "Lkotlin/Exception;", "block", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "attempt", "Lkotlin/coroutines/Continuation;", "", "(JIDLjava/lang/Exception;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskExtensionsKt {

    /* JADX INFO: renamed from: com.unity3d.services.core.extensions.TaskExtensionsKt$withRetry$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskExtensions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.services.core.extensions.TaskExtensionsKt", f = "TaskExtensions.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {17, 30}, m = "withRetry", n = {"fallbackException", "block", "nextDelay", "retryDelay", "retries", "scalingFactor", "attempt", "fallbackException", "block", "nextDelay", "retryDelay", "retries", "scalingFactor"}, s = {"L$0", "L$1", "L$2", "J$0", "I$0", "D$0", "I$2", "L$0", "L$1", "L$2", "J$0", "I$0", "D$0"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        double D$0;
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskExtensionsKt.withRetry(0L, 0, 0.0d, null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0122 -> B:45:0x0128). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x013f -> B:49:0x014a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object withRetry(long j, int i, double d, Exception exc, Function2<? super Integer, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        long j2;
        double d2;
        Function2<? super Integer, ? super Continuation<? super T>, ? extends Object> function22;
        Ref.LongRef longRef;
        AnonymousClass1 anonymousClass12;
        int i2;
        int i3;
        Exception exc2;
        Exception exc3;
        Function2<? super Integer, ? super Continuation<? super T>, ? extends Object> function23;
        Ref.LongRef longRef2;
        long j3;
        int i4;
        double d3;
        int i5;
        int i6;
        Throwable th;
        Object objM15024constructorimpl;
        int i7;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = anonymousClass1.label;
        int i9 = 1;
        if (i8 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Ref.LongRef longRef3 = new Ref.LongRef();
            j2 = j;
            longRef3.element = j2;
            d2 = d;
            function22 = function2;
            longRef = longRef3;
            anonymousClass12 = anonymousClass1;
            i2 = 0;
            i3 = i;
            exc2 = exc;
            if (i2 >= i3) {
            }
        } else if (i8 == 1) {
            i6 = anonymousClass1.I$2;
            i5 = anonymousClass1.I$1;
            d3 = anonymousClass1.D$0;
            i4 = anonymousClass1.I$0;
            j3 = anonymousClass1.J$0;
            longRef2 = (Ref.LongRef) anonymousClass1.L$2;
            function23 = (Function2) anonymousClass1.L$1;
            exc3 = (Exception) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(objInvoke);
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
                int i10 = i5;
                int i11 = i6;
                i7 = i10;
                if (Result.m15031isSuccessimpl(objM15024constructorimpl)) {
                }
            }
            objM15024constructorimpl = Result.m15024constructorimpl(objInvoke);
            int i102 = i5;
            int i112 = i6;
            i7 = i102;
            if (Result.m15031isSuccessimpl(objM15024constructorimpl)) {
            }
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i7 = anonymousClass1.I$1;
            double d4 = anonymousClass1.D$0;
            int i12 = anonymousClass1.I$0;
            long j4 = anonymousClass1.J$0;
            Ref.LongRef longRef4 = (Ref.LongRef) anonymousClass1.L$2;
            Function2<? super Integer, ? super Continuation<? super T>, ? extends Object> function24 = (Function2) anonymousClass1.L$1;
            Exception exc4 = (Exception) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInvoke);
            int i13 = 1;
            longRef4.element = (long) (j4 * d4);
            Ref.LongRef longRef5 = longRef4;
            anonymousClass12 = anonymousClass1;
            i3 = i12;
            Function2<? super Integer, ? super Continuation<? super T>, ? extends Object> function25 = function24;
            longRef2 = longRef5;
            function22 = function25;
            d2 = d4;
            j2 = j4;
            int i14 = i7 + 1;
            i9 = i13;
            exc2 = exc4;
            longRef = longRef2;
            i2 = i14;
            if (i2 >= i3) {
                try {
                } catch (Throwable th3) {
                    th = th3;
                    exc3 = exc2;
                    i6 = i2;
                    longRef2 = longRef;
                    function23 = function22;
                    i4 = i3;
                    anonymousClass1 = anonymousClass12;
                    j3 = j2;
                    d3 = d2;
                    i5 = i6;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
                    int i1022 = i5;
                    int i1122 = i6;
                    i7 = i1022;
                    if (Result.m15031isSuccessimpl(objM15024constructorimpl)) {
                    }
                }
                Result.Companion companion3 = Result.INSTANCE;
                Integer numBoxInt = Boxing.boxInt(i2);
                anonymousClass12.L$0 = exc2;
                anonymousClass12.L$1 = function22;
                anonymousClass12.L$2 = longRef;
                anonymousClass12.J$0 = j2;
                anonymousClass12.I$0 = i3;
                anonymousClass12.D$0 = d2;
                anonymousClass12.I$1 = i2;
                anonymousClass12.I$2 = i2;
                anonymousClass12.label = i9;
                objInvoke = function22.invoke(numBoxInt, anonymousClass12);
                if (objInvoke != coroutine_suspended) {
                    exc3 = exc2;
                    i6 = i2;
                    longRef2 = longRef;
                    function23 = function22;
                    i4 = i3;
                    anonymousClass1 = anonymousClass12;
                    j3 = j2;
                    d3 = d2;
                    i5 = i6;
                    objM15024constructorimpl = Result.m15024constructorimpl(objInvoke);
                    int i10222 = i5;
                    int i11222 = i6;
                    i7 = i10222;
                    if (Result.m15031isSuccessimpl(objM15024constructorimpl)) {
                        ResultKt.throwOnFailure(objM15024constructorimpl);
                        return objM15024constructorimpl;
                    }
                    if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
                        Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
                        if (thM15027exceptionOrNullimpl instanceof AbortRetryException) {
                            throw thM15027exceptionOrNullimpl;
                        }
                        if (i11222 + i9 == i4) {
                            throw exc3;
                        }
                        i13 = i9;
                        DeviceLog.debug("Unity Ads init: retrying in " + longRef2.element + " milliseconds");
                        long j5 = longRef2.element;
                        anonymousClass1.L$0 = exc3;
                        anonymousClass1.L$1 = function23;
                        anonymousClass1.L$2 = longRef2;
                        anonymousClass1.J$0 = j3;
                        anonymousClass1.I$0 = i4;
                        anonymousClass1.D$0 = d3;
                        anonymousClass1.I$1 = i7;
                        anonymousClass1.label = 2;
                        if (DelayKt.delay(j5, anonymousClass1) != coroutine_suspended) {
                            d4 = d3;
                            i12 = i4;
                            j4 = j3;
                            longRef4 = longRef2;
                            function24 = function23;
                            exc4 = exc3;
                            longRef4.element = (long) (j4 * d4);
                            Ref.LongRef longRef52 = longRef4;
                            anonymousClass12 = anonymousClass1;
                            i3 = i12;
                            Function2<? super Integer, ? super Continuation<? super T>, ? extends Object> function252 = function24;
                            longRef2 = longRef52;
                            function22 = function252;
                            d2 = d4;
                            j2 = j4;
                            int i142 = i7 + 1;
                            i9 = i13;
                            exc2 = exc4;
                            longRef = longRef2;
                            i2 = i142;
                            if (i2 >= i3) {
                                throw new IllegalStateException("Unknown exception from withRetry");
                            }
                        }
                    } else {
                        i13 = i9;
                        anonymousClass12 = anonymousClass1;
                        i3 = i4;
                        d2 = d3;
                        j2 = j3;
                        function22 = function23;
                        exc4 = exc3;
                        int i1422 = i7 + 1;
                        i9 = i13;
                        exc2 = exc4;
                        longRef = longRef2;
                        i2 = i1422;
                        if (i2 >= i3) {
                        }
                    }
                }
                return coroutine_suspended;
            }
        }
    }

    public static /* synthetic */ Object withRetry$default(long j, int i, double d, Exception exc, Function2 function2, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = 5000;
        }
        if ((i2 & 2) != 0) {
            i = 6;
        }
        if ((i2 & 4) != 0) {
            d = 2.0d;
        }
        int i3 = i;
        return withRetry(j, i3, d, exc, function2, continuation);
    }
}
