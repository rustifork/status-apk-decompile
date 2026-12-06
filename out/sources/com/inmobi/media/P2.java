package com.inmobi.media;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes13.dex */
public abstract class P2 implements InterfaceC4435e9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f6086a;
    public final Lp b;
    public final MutableStateFlow c;
    public final Mutex d;
    public final AtomicBoolean e;
    public Job f;
    public final Ff g;

    public P2(CoroutineScope coroutineScope, Ip viewabilityModel, Lp viewabilityCriteria, MutableStateFlow lifecycleObserver) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(viewabilityModel, "viewabilityModel");
        Intrinsics.checkNotNullParameter(viewabilityCriteria, "viewabilityCriteria");
        Intrinsics.checkNotNullParameter(lifecycleObserver, "lifecycleObserver");
        this.f6086a = coroutineScope;
        this.b = viewabilityCriteria;
        this.c = lifecycleObserver;
        this.d = MutexKt.Mutex$default(false, 1, null);
        this.e = new AtomicBoolean(false);
        this.g = new Ff(coroutineScope, viewabilityModel);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(P2 p2, ContinuationImpl continuationImpl) {
        L2 l2;
        Mutex mutex;
        p2.getClass();
        if (continuationImpl instanceof L2) {
            l2 = (L2) continuationImpl;
            int i = l2.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                l2.d = i - Integer.MIN_VALUE;
            } else {
                l2 = new L2(p2, continuationImpl);
            }
        }
        Object obj = l2.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = l2.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = p2.d;
            l2.f5999a = mutex2;
            l2.d = 1;
            if (mutex2.lock(null, l2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = l2.f5999a;
            ResultKt.throwOnFailure(obj);
        }
        try {
            Pp ppC = p2.c();
            Oh oh = ppC.f6103a;
            oh.f.set(true);
            AbstractC4547i7.a(oh.e);
            oh.e = null;
            AbstractC4547i7.a(ppC.d.f6125a);
            ppC.d.f6125a = null;
            AbstractC4547i7.a(ppC.e);
            ppC.e = null;
            p2.g.b();
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(P2 p2, ContinuationImpl continuationImpl) {
        M2 m2;
        Mutex mutex;
        p2.getClass();
        if (continuationImpl instanceof M2) {
            m2 = (M2) continuationImpl;
            int i = m2.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                m2.d = i - Integer.MIN_VALUE;
            } else {
                m2 = new M2(p2, continuationImpl);
            }
        }
        Object obj = m2.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = m2.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = p2.d;
            m2.f6021a = mutex2;
            m2.d = 1;
            if (mutex2.lock(null, m2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = m2.f6021a;
            ResultKt.throwOnFailure(obj);
        }
        try {
            if (p2.e.get()) {
                p2.g.a();
            } else {
                p2.g.b();
            }
            if (p2.e.get()) {
                Oh oh = p2.c().f6103a;
                oh.f.set(false);
                oh.a();
            } else {
                Oh oh2 = p2.c().f6103a;
                oh2.b.setValue(EnumC4340aq.f6344a);
                oh2.f.set(true);
                AbstractC4547i7.a(oh2.e);
                oh2.e = null;
            }
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

    public abstract Pp c();

    @Override // com.inmobi.media.InterfaceC4435e9
    public final Flow b() {
        if (this.f == null) {
            this.f = BuildersKt__Builders_commonKt.launch$default(this.f6086a, null, null, new K2(this.c, null, this), 3, null);
            Unit unit = Unit.INSTANCE;
        }
        Pp ppC = c();
        if (ppC.e == null) {
            Oh oh = ppC.f6103a;
            oh.a();
            ppC.e = BuildersKt__Builders_commonKt.launch$default(ppC.b.f6150a, null, null, new Np(oh.b, null, ppC), 3, null);
            Unit unit2 = Unit.INSTANCE;
        }
        return FlowKt.onCompletion(FlowKt.onStart(ppC.c, new N2(this, null)), new O2(this, null));
    }

    @Override // com.inmobi.media.InterfaceC4435e9
    public final void a() {
        this.e.set(false);
        this.g.b();
        Pp ppC = c();
        Oh oh = ppC.f6103a;
        oh.f.set(true);
        AbstractC4547i7.a(oh.e);
        oh.e = null;
        AbstractC4547i7.a(ppC.d.f6125a);
        ppC.d.f6125a = null;
        AbstractC4547i7.a(ppC.e);
        ppC.e = null;
        AbstractC4547i7.a(this.f);
        this.f = null;
    }
}
