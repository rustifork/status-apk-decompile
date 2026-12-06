package com.inmobi.media;

import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes13.dex */
public final class Oi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Mutex f6078a = MutexKt.Mutex$default(false, 1, null);
    public WeakReference b = new WeakReference(null);
    public int c;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) {
        Mi mi;
        CoroutineContext coroutineContext;
        if (continuationImpl instanceof Mi) {
            mi = (Mi) continuationImpl;
            int i = mi.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                mi.d = i - Integer.MIN_VALUE;
            } else {
                mi = new Mi(this, continuationImpl);
            }
        }
        Object obj = mi.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mi.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineContext context = mi.getContext();
            System.out.println(mi.getContext());
            if (Intrinsics.areEqual(this.b.get(), context)) {
                this.c++;
                return Unit.INSTANCE;
            }
            Mutex mutex = this.f6078a;
            mi.f6034a = context;
            mi.d = 1;
            if (Mutex.DefaultImpls.lock$default(mutex, null, mi, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            coroutineContext = context;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineContext = mi.f6034a;
            ResultKt.throwOnFailure(obj);
        }
        this.b = new WeakReference(coroutineContext);
        this.c = 1;
        return Unit.INSTANCE;
    }

    public final Unit a(Ni ni) {
        CoroutineContext context = ni.getContext();
        System.out.println(ni.getContext());
        if (Intrinsics.areEqual(this.b.get(), context)) {
            int i = this.c - 1;
            this.c = i;
            if (i == 0) {
                this.b = new WeakReference(null);
                Mutex.DefaultImpls.unlock$default(this.f6078a, null, 1, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("ReentrantMutex is not locked by this coroutine.");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C4459f4 c4459f4, ContinuationImpl continuationImpl) throws Throwable {
        Ni ni;
        Function1 function1;
        if (continuationImpl instanceof Ni) {
            ni = (Ni) continuationImpl;
            int i = ni.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ni.d = i - Integer.MIN_VALUE;
            } else {
                ni = new Ni(this, continuationImpl);
            }
        }
        Object objInvoke = ni.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ni.d;
        try {
        } catch (Throwable th) {
            ni.f6058a = th;
            ni.d = 4;
            if (a(ni) != coroutine_suspended) {
                throw th;
            }
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            ni.f6058a = c4459f4;
            ni.d = 1;
            function1 = c4459f4;
            if (a((ContinuationImpl) ni) != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objInvoke);
                ni.f6058a = objInvoke;
                ni.d = 3;
                return a(ni) != coroutine_suspended ? coroutine_suspended : objInvoke;
            }
            if (i2 == 3) {
                Object obj = ni.f6058a;
                ResultKt.throwOnFailure(objInvoke);
                return obj;
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Throwable th2 = (Throwable) ni.f6058a;
            ResultKt.throwOnFailure(objInvoke);
            throw th2;
        }
        Function1 function12 = (Function1) ni.f6058a;
        ResultKt.throwOnFailure(objInvoke);
        function1 = function12;
        ni.f6058a = null;
        ni.d = 2;
        objInvoke = function1.invoke(ni);
        if (objInvoke != coroutine_suspended) {
            ni.f6058a = objInvoke;
            ni.d = 3;
            if (a(ni) != coroutine_suspended) {
            }
        }
    }
}
