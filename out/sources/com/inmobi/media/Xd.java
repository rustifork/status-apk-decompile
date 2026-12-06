package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Xd implements Ok, InterfaceC4454f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short f6265a;
    public final InMobiAdRequestStatus b;
    public final Ed c;
    public final Jd d;

    public Xd(short s, InMobiAdRequestStatus status, Ed nativeAdUnitComponent, Jd stateMachine) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(nativeAdUnitComponent, "nativeAdUnitComponent");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.f6265a = s;
        this.b = status;
        this.c = nativeAdUnitComponent;
        this.d = stateMachine;
    }

    @Override // com.inmobi.media.Ok
    public final void a() {
        Z9 z9 = this.c.f5846a.f6827a.c;
        if (z9 != null) {
            z9.a("NativeFailedState", "Initialize Called");
        }
        this.c.c.a(this.b, this.f6265a);
    }

    @Override // com.inmobi.media.Ok
    public final void c() {
    }

    @Override // com.inmobi.media.InterfaceC4454f
    public final Object a(Continuation continuation) {
        Z9 z9 = this.c.f5846a.f6827a.c;
        if (z9 != null) {
            z9.a("NativeFailedState", "onDestroy");
        }
        Object objA = this.d.a(new Vd(), this, (ContinuationImpl) continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }
}
