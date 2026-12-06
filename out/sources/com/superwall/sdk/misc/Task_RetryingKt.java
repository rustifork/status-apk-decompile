package com.superwall.sdk.misc;

import com.superwall.sdk.network.NetworkError;
import com.superwall.sdk.network.session.TaskRetryLogic;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: Task+Retrying.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u001aa\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u00032#\b\u0002\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00052\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005H\u0086@¢\u0006\u0002\u0010\r\u001ar\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00100\u000f\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0011\u001a\u00020\u00032\u001e\u0010\u0012\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00052(\u0010\n\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00100\u000f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005H\u0086@¢\u0006\u0002\u0010\r¨\u0006\u0014"}, d2 = {"retryOrNull", "T", "maxRetries", "", "delayMs", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "attempt", "", "operation", "Lkotlin/coroutines/Continuation;", "", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrying", "Lcom/superwall/sdk/misc/Either;", "Lcom/superwall/sdk/network/NetworkError;", "maxRetryCount", "isRetryingCallback", "", "superwall_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class Task_RetryingKt {

    /* JADX INFO: renamed from: com.superwall.sdk.misc.Task_RetryingKt$retryOrNull$1, reason: invalid class name */
    /* JADX INFO: compiled from: Task+Retrying.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.misc.Task_RetryingKt", f = "Task+Retrying.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {17, 19}, m = "retryOrNull", n = {"delayMs", "operation", "maxRetries", "attempt", "delayMs", "operation", "maxRetries"}, s = {"L$0", "L$1", "I$0", "I$2", "L$0", "L$1", "I$0"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Task_RetryingKt.retryOrNull(0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.misc.Task_RetryingKt$retrying$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Task+Retrying.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.misc.Task_RetryingKt", f = "Task+Retrying.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {34, 41, 43, 47}, m = "retrying", n = {"isRetryingCallback", "operation", "job", "maxRetryCount", "attempt", "isRetryingCallback", "operation", "job", "maxRetryCount", "attempt", "isRetryingCallback", "operation", "job", "maxRetryCount", "attempt"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"})
    static final class C57641<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C57641(Continuation<? super C57641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Task_RetryingKt.retrying(0, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long retryOrNull$lambda$0(int i) {
        return ((long) (i + 1)) * 1000;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007b -> B:33:0x00a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x009c -> B:32:0x009f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object retryOrNull(int i, Function1<? super Integer, Long> function1, Function1<? super Continuation<? super T>, ? extends Object> function12, Continuation<? super T> continuation) {
        AnonymousClass1 anonymousClass1;
        int i2;
        int i3;
        Function1<? super Continuation<? super T>, ? extends Object> function13;
        Function1<? super Integer, Long> function14;
        int i4;
        int i5;
        Function1<? super Integer, Long> function15;
        int i6;
        int i7;
        Function1<? super Continuation<? super T>, ? extends Object> function16;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.throwOnFailure(obj);
            i2 = i;
            i3 = 0;
            function13 = function12;
            function14 = function1;
            if (i3 < i2) {
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i6 = anonymousClass1.I$1;
                i7 = anonymousClass1.I$0;
                function16 = (Function1) anonymousClass1.L$1;
                function15 = (Function1) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                function13 = function16;
                i4 = i7;
                i5 = i6;
                i3 = i5 + 1;
                i2 = i4;
                function14 = function15;
                if (i3 < i2) {
                    return null;
                }
                try {
                } catch (Throwable unused) {
                    function15 = function14;
                    i4 = i2;
                    i5 = i3;
                    if (i3 < i4 - 1) {
                    }
                    i3 = i5 + 1;
                    i2 = i4;
                    function14 = function15;
                    if (i3 < i2) {
                    }
                }
                anonymousClass1.L$0 = function14;
                anonymousClass1.L$1 = function13;
                anonymousClass1.I$0 = i2;
                anonymousClass1.I$1 = i3;
                anonymousClass1.I$2 = i3;
                anonymousClass1.label = 1;
                Object objInvoke = function13.invoke(anonymousClass1);
                return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
            }
            i3 = anonymousClass1.I$2;
            i5 = anonymousClass1.I$1;
            i4 = anonymousClass1.I$0;
            Function1<? super Continuation<? super T>, ? extends Object> function17 = (Function1) anonymousClass1.L$1;
            Function1<? super Integer, Long> function18 = (Function1) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                return obj;
            } catch (Throwable unused2) {
                function13 = function17;
                function15 = function18;
                if (i3 < i4 - 1) {
                    long jLongValue = function15.invoke(Boxing.boxInt(i3)).longValue();
                    anonymousClass1.L$0 = function15;
                    anonymousClass1.L$1 = function13;
                    anonymousClass1.I$0 = i4;
                    anonymousClass1.I$1 = i5;
                    anonymousClass1.label = 2;
                    if (DelayKt.delay(jLongValue, anonymousClass1) != coroutine_suspended) {
                        i6 = i5;
                        i7 = i4;
                        function16 = function13;
                        function13 = function16;
                        i4 = i7;
                        i5 = i6;
                    }
                }
                i3 = i5 + 1;
                i2 = i4;
                function14 = function15;
                if (i3 < i2) {
                }
            }
        }
    }

    public static /* synthetic */ Object retryOrNull$default(int i, Function1 function1, Function1 function12, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = new Function1() { // from class: com.superwall.sdk.misc.Task_RetryingKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Long.valueOf(Task_RetryingKt.retryOrNull$lambda$0(((Integer) obj2).intValue()));
                }
            };
        }
        return retryOrNull(i, function1, function12, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f1, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r9, r2) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (r15 != r1) goto L46;
     */
    /* JADX WARN: Path cross not found for [B:33:0x00bf, B:36:0x00d2], limit reached: 49 */
    /* JADX WARN: Path cross not found for [B:36:0x00d2, B:33:0x00bf], limit reached: 49 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f7 A[PHI: r0 r2 r15
      0x00f7: PHI (r0v9 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.superwall.sdk.misc.Either<? extends T, com.superwall.sdk.network.NetworkError>>, ? extends java.lang.Object>) = 
      (r0v5 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.superwall.sdk.misc.Either<? extends T, com.superwall.sdk.network.NetworkError>>, ? extends java.lang.Object>)
      (r0v10 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.superwall.sdk.misc.Either<? extends T, com.superwall.sdk.network.NetworkError>>, ? extends java.lang.Object>)
     binds: [B:42:0x00f6, B:24:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r2v8 com.superwall.sdk.misc.Task_RetryingKt$retrying$1) = (r2v4 com.superwall.sdk.misc.Task_RetryingKt$retrying$1), (r2v9 com.superwall.sdk.misc.Task_RetryingKt$retrying$1) binds: [B:42:0x00f6, B:24:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r15v10 kotlinx.coroutines.CompletableJob) = (r15v5 kotlinx.coroutines.CompletableJob), (r15v13 kotlinx.coroutines.CompletableJob) binds: [B:42:0x00f6, B:24:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00f1 -> B:18:0x0053). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object retrying(int i, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Function1<? super Continuation<? super Either<? extends T, NetworkError>>, ? extends Object> function12, Continuation<? super Either<? extends T, NetworkError>> continuation) {
        C57641 c57641;
        CompletableJob completableJobJob$default;
        int i2;
        int i3;
        C57641 c576412;
        Function1<? super Continuation<? super Either<? extends T, NetworkError>>, ? extends Object> function13;
        Function1<? super Continuation<? super Unit>, ? extends Object> function14;
        CompletableJob completableJob;
        Function1<? super Continuation<? super Unit>, ? extends Object> function15;
        Function1<? super Continuation<? super Either<? extends T, NetworkError>>, ? extends Object> function16;
        Long lDelay;
        if (continuation instanceof C57641) {
            c57641 = (C57641) continuation;
            if ((c57641.label & Integer.MIN_VALUE) != 0) {
                c57641.label -= Integer.MIN_VALUE;
            } else {
                c57641 = new C57641(continuation);
            }
        }
        Object objInvoke = c57641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c57641.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
            i2 = i;
            i3 = 0;
            c576412 = c57641;
            function13 = function12;
            function14 = function1;
            if (i3 >= i2) {
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            i3 = c57641.I$1;
            i2 = c57641.I$0;
            completableJob = (CompletableJob) c57641.L$2;
            function16 = (Function1) c57641.L$1;
            function15 = (Function1) c57641.L$0;
            try {
                ResultKt.throwOnFailure(objInvoke);
            } catch (Throwable unused) {
                if (function15 != null) {
                }
                Function1<? super Continuation<? super Either<? extends T, NetworkError>>, ? extends Object> function17 = function16;
                c576412 = c57641;
                function13 = function17;
                lDelay = TaskRetryLogic.INSTANCE.delay(i3, i2);
                if (lDelay != null) {
                }
            }
            return (Either) objInvoke;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
                return (Either) objInvoke;
            }
            i3 = c57641.I$1;
            i2 = c57641.I$0;
            completableJob = (CompletableJob) c57641.L$2;
            Function1<? super Continuation<? super Either<? extends T, NetworkError>>, ? extends Object> function18 = (Function1) c57641.L$1;
            function15 = (Function1) c57641.L$0;
            ResultKt.throwOnFailure(objInvoke);
            c576412 = c57641;
            function13 = function18;
            completableJobJob$default = completableJob;
            function14 = function15;
            i3++;
            if (i3 >= i2) {
                try {
                } catch (Throwable unused2) {
                    C57641 c576413 = c576412;
                    function16 = function13;
                    c57641 = c576413;
                    function15 = function14;
                    completableJob = completableJobJob$default;
                    if (function15 != null) {
                        c57641.L$0 = function15;
                        c57641.L$1 = function16;
                        c57641.L$2 = completableJob;
                        c57641.I$0 = i2;
                        c57641.I$1 = i3;
                        c57641.label = 2;
                        if (function15.invoke(c57641) != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    Function1<? super Continuation<? super Either<? extends T, NetworkError>>, ? extends Object> function172 = function16;
                    c576412 = c57641;
                    function13 = function172;
                    lDelay = TaskRetryLogic.INSTANCE.delay(i3, i2);
                    if (lDelay != null) {
                    }
                }
                Task_RetryingKt$retrying$2$1 task_RetryingKt$retrying$2$1 = new Task_RetryingKt$retrying$2$1(function13, null);
                c576412.L$0 = function14;
                c576412.L$1 = function13;
                c576412.L$2 = completableJobJob$default;
                c576412.I$0 = i2;
                c576412.I$1 = i3;
                c576412.label = 1;
                Object objWithContext = BuildersKt.withContext(completableJobJob$default, task_RetryingKt$retrying$2$1, c576412);
                if (objWithContext != coroutine_suspended) {
                    function15 = function14;
                    completableJob = completableJobJob$default;
                    objInvoke = objWithContext;
                    C57641 c576414 = c576412;
                    function16 = function13;
                    c57641 = c576414;
                    return (Either) objInvoke;
                }
            } else {
                JobKt.ensureActive((Job) completableJobJob$default);
                c576412.L$0 = null;
                c576412.L$1 = null;
                c576412.L$2 = null;
                c576412.label = 4;
                objInvoke = function13.invoke(c576412);
            }
            return coroutine_suspended;
        }
        i3 = c57641.I$1;
        i2 = c57641.I$0;
        completableJob = (CompletableJob) c57641.L$2;
        function16 = (Function1) c57641.L$1;
        function15 = (Function1) c57641.L$0;
        ResultKt.throwOnFailure(objInvoke);
        Function1<? super Continuation<? super Either<? extends T, NetworkError>>, ? extends Object> function1722 = function16;
        c576412 = c57641;
        function13 = function1722;
        lDelay = TaskRetryLogic.INSTANCE.delay(i3, i2);
        if (lDelay != null) {
            long jLongValue = lDelay.longValue();
            c576412.L$0 = function15;
            c576412.L$1 = function13;
            c576412.L$2 = completableJob;
            c576412.I$0 = i2;
            c576412.I$1 = i3;
            c576412.label = 3;
        } else {
            completableJobJob$default = completableJob;
            JobKt.ensureActive((Job) completableJobJob$default);
            c576412.L$0 = null;
            c576412.L$1 = null;
            c576412.L$2 = null;
            c576412.label = 4;
            objInvoke = function13.invoke(c576412);
        }
    }
}
