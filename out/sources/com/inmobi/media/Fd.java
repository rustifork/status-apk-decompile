package com.inmobi.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Fd implements Fq, InterfaceC4454f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ed f5868a;
    public final Jd b;

    public Fd(Ed nativeAdUnitComponent) {
        Intrinsics.checkNotNullParameter(nativeAdUnitComponent, "nativeAdUnitComponent");
        this.f5868a = nativeAdUnitComponent;
        this.b = new Jd(nativeAdUnitComponent);
    }

    public final void a() {
        Ok ok = this.b.c;
        C4895uf c4895uf = ok instanceof C4895uf ? (C4895uf) ok : null;
        if (c4895uf != null) {
            Y9 y9L = c4895uf.l();
            if (y9L != null) {
                ((Z9) y9L).a("NativeRenderedState", "takeAction");
            }
            ((C4581je) c4895uf.b.p.getValue()).b();
        }
    }

    @Override // com.inmobi.media.Fq
    public final String a(double d) {
        return Eq.a(this.f5868a.f5846a, d);
    }

    @Override // com.inmobi.media.Fq
    public final String a(int i, double d) {
        return Eq.a(this.f5868a.f5846a, i, d);
    }

    @Override // com.inmobi.media.InterfaceC4454f
    public final Object a(Continuation continuation) {
        Object objA = this.b.a(continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }
}
