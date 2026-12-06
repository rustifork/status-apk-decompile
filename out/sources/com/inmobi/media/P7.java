package com.inmobi.media;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes13.dex */
public final class P7 extends AbstractC4556ih {
    public static final AtomicBoolean h = new AtomicBoolean(false);
    public final Mutex e;
    public Job f;
    public Job g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P7(Gh dao, C4663m9 listener, C4612kg networkHandler) {
        super(dao, listener, networkHandler);
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(networkHandler, "networkHandler");
        this.e = MutexKt.Mutex$default(false, 1, null);
    }

    @Override // com.inmobi.media.AbstractC4556ih
    public final Object b(ContinuationImpl continuationImpl) {
        Object objD = d(continuationImpl);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    @Override // com.inmobi.media.AbstractC4556ih
    public final Object c(ContinuationImpl continuationImpl) {
        if (h.compareAndSet(false, true)) {
            BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.e, null, null, new N7(this, null), 3, null);
        }
        Object objD = d(continuationImpl);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ContinuationImpl continuationImpl) {
        E7 e7;
        Mutex mutex;
        if (continuationImpl instanceof E7) {
            e7 = (E7) continuationImpl;
            int i = e7.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                e7.d = i - Integer.MIN_VALUE;
            } else {
                e7 = new E7(this, continuationImpl);
            }
        }
        Object obj = e7.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = e7.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.e;
            e7.f5841a = mutex;
            e7.d = 1;
            if (mutex.lock(null, e7) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = e7.f5841a;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
        }
        try {
            Job job = this.g;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.g = null;
            Job job2 = this.f;
            if (job2 != null && job2.isActive()) {
                return Unit.INSTANCE;
            }
            this.f = BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.e, null, null, new F7(this, null), 3, null);
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0083, code lost:
    
        if (r7 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008f, code lost:
    
        if (h(r0) == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ContinuationImpl continuationImpl) {
        G7 g7;
        Object objI;
        if (continuationImpl instanceof G7) {
            g7 = (G7) continuationImpl;
            int i = g7.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                g7.c = i - Integer.MIN_VALUE;
            } else {
                g7 = new G7(this, continuationImpl);
            }
        }
        Object objA = g7.f5888a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = g7.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!b()) {
                return Unit.INSTANCE;
            }
            Gh gh = this.f6492a;
            g7.c = 1;
            objA = gh.a("high", g7);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.throwOnFailure(objA);
                return Unit.INSTANCE;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objA);
        if (((Number) objA).intValue() == 0) {
            Intrinsics.checkNotNullExpressionValue("P7", "TAG");
            g7.c = 2;
            EnumC4359bh enumC4359bh = EnumC4359bh.f6356a;
            if (this.d == EnumC4359bh.b) {
                this.d = enumC4359bh;
                objI = i(g7);
                if (objI != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objI = Unit.INSTANCE;
                }
            } else {
                objI = Unit.INSTANCE;
            }
        } else {
            g7.c = 3;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        if (e(r0) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ContinuationImpl continuationImpl) {
        H7 h7;
        if (continuationImpl instanceof H7) {
            h7 = (H7) continuationImpl;
            int i = h7.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                h7.c = i - Integer.MIN_VALUE;
            } else {
                h7 = new H7(this, continuationImpl);
            }
        }
        Object obj = h7.f5911a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = h7.c;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Intrinsics.checkNotNullExpressionValue("P7", "TAG");
            String str = "Error during high priority retry processing: " + e2.getMessage();
            Lazy lazy = Ba.f5784a;
            U9.a(e2);
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Intrinsics.checkNotNullExpressionValue("P7", "TAG");
            int high = AbstractC4556ih.a().getMaxBatchSize().getHigh();
            if (high <= 0) {
                high = 1;
            }
            CoroutineScope coroutineScope = AbstractC4664ma.e;
            Function1 i7 = new I7(this, high, null);
            h7.c = 1;
            if (a(coroutineScope, high, i7, h7) == coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        h7.c = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(ContinuationImpl continuationImpl) {
        J7 j7;
        Exception exc;
        long jCurrentTimeMillis;
        int i;
        CoroutineScope coroutineScope;
        if (continuationImpl instanceof J7) {
            j7 = (J7) continuationImpl;
            int i2 = j7.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j7.c = i2 - Integer.MIN_VALUE;
            } else {
                j7 = new J7(this, continuationImpl);
            }
        }
        Object obj = j7.f5957a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = j7.c;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                Intrinsics.checkNotNullExpressionValue("P7", "TAG");
                jCurrentTimeMillis = System.currentTimeMillis();
                int high = AbstractC4556ih.a().getMaxBatchSize().getHigh();
                i = high <= 0 ? 1 : high;
                coroutineScope = AbstractC4664ma.e;
            } catch (CancellationException e) {
                e = e;
            } catch (Exception e2) {
                e = e2;
            }
            try {
                Function1 k7 = new K7(this, i, jCurrentTimeMillis, null);
                j7.c = 1;
                if (a(coroutineScope, i, k7, j7) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (CancellationException e3) {
                e = e3;
                throw e;
            } catch (Exception e4) {
                e = e4;
                exc = e;
                Intrinsics.checkNotNullExpressionValue("P7", "TAG");
                String str = "Error processing pending high priority pings: " + exc.getMessage();
                Lazy lazy = Ba.f5784a;
                U9.a(exc);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                ResultKt.throwOnFailure(obj);
            } catch (CancellationException e5) {
                throw e5;
            } catch (Exception e6) {
                exc = e6;
                Intrinsics.checkNotNullExpressionValue("P7", "TAG");
                String str2 = "Error processing pending high priority pings: " + exc.getMessage();
                Lazy lazy2 = Ba.f5784a;
                U9.a(exc);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(ContinuationImpl continuationImpl) {
        L7 l7;
        Mutex mutex;
        if (continuationImpl instanceof L7) {
            l7 = (L7) continuationImpl;
            int i = l7.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                l7.d = i - Integer.MIN_VALUE;
            } else {
                l7 = new L7(this, continuationImpl);
            }
        }
        Object obj = l7.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = l7.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.e;
            l7.f6003a = mutex2;
            l7.d = 1;
            if (mutex2.lock(null, l7) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = l7.f6003a;
            ResultKt.throwOnFailure(obj);
        }
        try {
            if (!b()) {
                return Unit.INSTANCE;
            }
            Job job = this.g;
            if (job != null && job.isActive()) {
                return Unit.INSTANCE;
            }
            int high = AbstractC4556ih.a().getInterval().getHigh();
            IntRange intRange = Tf.f6187a;
            long j = high * 1000;
            if (j <= 0) {
                return Unit.INSTANCE;
            }
            Intrinsics.checkNotNullExpressionValue("P7", "TAG");
            String str = "Scheduling high priority retry ping processing in " + j + " ms";
            this.g = BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.e, null, null, new M7(j, this, null), 3, null);
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(ContinuationImpl continuationImpl) {
        O7 o7;
        Mutex mutex;
        if (continuationImpl instanceof O7) {
            o7 = (O7) continuationImpl;
            int i = o7.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                o7.d = i - Integer.MIN_VALUE;
            } else {
                o7 = new O7(this, continuationImpl);
            }
        }
        Object obj = o7.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = o7.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.e;
            o7.f6071a = mutex2;
            o7.d = 1;
            if (mutex2.lock(null, o7) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = o7.f6071a;
            ResultKt.throwOnFailure(obj);
        }
        try {
            Job job = this.g;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.g = null;
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }
}
