package com.inmobi.media;

import java.util.concurrent.CancellationException;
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

/* JADX INFO: renamed from: com.inmobi.media.eg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4442eg extends AbstractC4556ih {
    public final Mutex e;
    public Job f;
    public Job g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4442eg(Gh dao, O5 listener, C4612kg networkHandler) {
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
        Object objD = d(continuationImpl);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ContinuationImpl continuationImpl) {
        Wf wf;
        Mutex mutex;
        if (continuationImpl instanceof Wf) {
            wf = (Wf) continuationImpl;
            int i = wf.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wf.d = i - Integer.MIN_VALUE;
            } else {
                wf = new Wf(this, continuationImpl);
            }
        }
        Object obj = wf.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = wf.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.e;
            wf.f6250a = mutex;
            wf.d = 1;
            if (mutex.lock(null, wf) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = wf.f6250a;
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
            this.f = BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new Xf(this, null), 3, null);
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x007c, code lost:
    
        if (r7 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0088, code lost:
    
        if (g(r0) == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ContinuationImpl continuationImpl) {
        Yf yf;
        Object objH;
        if (continuationImpl instanceof Yf) {
            yf = (Yf) continuationImpl;
            int i = yf.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                yf.c = i - Integer.MIN_VALUE;
            } else {
                yf = new Yf(this, continuationImpl);
            }
        }
        Object objA = yf.f6293a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = yf.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!b()) {
                return Unit.INSTANCE;
            }
            Gh gh = this.f6492a;
            yf.c = 1;
            objA = gh.a("normal", yf);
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
            yf.c = 2;
            EnumC4359bh enumC4359bh = EnumC4359bh.f6356a;
            if (this.d == EnumC4359bh.b) {
                this.d = enumC4359bh;
                objH = h(yf);
                if (objH != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objH = Unit.INSTANCE;
                }
            } else {
                objH = Unit.INSTANCE;
            }
        } else {
            yf.c = 3;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
    
        if (e(r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ContinuationImpl continuationImpl) {
        Zf zf;
        if (continuationImpl instanceof Zf) {
            zf = (Zf) continuationImpl;
            int i = zf.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zf.c = i - Integer.MIN_VALUE;
            } else {
                zf = new Zf(this, continuationImpl);
            }
        }
        Object obj = zf.f6312a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zf.c;
        try {
        } catch (Exception e) {
            String str = "Error during normal priority ping processing: " + e.getMessage();
            Lazy lazy = Ba.f5784a;
            U9.a(e);
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            int normal = AbstractC4556ih.a().getMaxBatchSize().getNormal();
            if (normal <= 0) {
                normal = 1;
            }
            CoroutineScope coroutineScope = AbstractC4664ma.d;
            Function1 c4330ag = new C4330ag(this, normal, null);
            zf.c = 1;
            if (a(coroutineScope, normal, c4330ag, zf) == coroutine_suspended) {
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
        zf.c = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(ContinuationImpl continuationImpl) {
        C4358bg c4358bg;
        Mutex mutex;
        if (continuationImpl instanceof C4358bg) {
            c4358bg = (C4358bg) continuationImpl;
            int i = c4358bg.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4358bg.d = i - Integer.MIN_VALUE;
            } else {
                c4358bg = new C4358bg(this, continuationImpl);
            }
        }
        Object obj = c4358bg.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4358bg.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.e;
            c4358bg.f6355a = mutex2;
            c4358bg.d = 1;
            if (mutex2.lock(null, c4358bg) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = c4358bg.f6355a;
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
            int normal = AbstractC4556ih.a().getInterval().getNormal();
            IntRange intRange = Tf.f6187a;
            long j = normal * 1000;
            if (j <= 0) {
                return Unit.INSTANCE;
            }
            String str = "Scheduling normal priority ping processing in " + j + " ms";
            this.g = BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new C4387cg(j, this, null), 3, null);
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(ContinuationImpl continuationImpl) {
        C4415dg c4415dg;
        Mutex mutex;
        if (continuationImpl instanceof C4415dg) {
            c4415dg = (C4415dg) continuationImpl;
            int i = c4415dg.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4415dg.d = i - Integer.MIN_VALUE;
            } else {
                c4415dg = new C4415dg(this, continuationImpl);
            }
        }
        Object obj = c4415dg.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4415dg.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.e;
            c4415dg.f6396a = mutex2;
            c4415dg.d = 1;
            if (mutex2.lock(null, c4415dg) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = c4415dg.f6396a;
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
