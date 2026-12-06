package com.inmobi.media;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: renamed from: com.inmobi.media.fe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4469fe extends P2 {
    public final C4497ge h;
    public final Lazy i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4469fe(CoroutineScope coroutineScope, Ip viewabilityModel, Lp viewabilityCriteria, MutableStateFlow windowObserver) {
        super(coroutineScope, viewabilityModel, viewabilityCriteria, windowObserver);
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(viewabilityModel, "viewabilityModel");
        Intrinsics.checkNotNullParameter(viewabilityCriteria, "viewabilityCriteria");
        Intrinsics.checkNotNullParameter(windowObserver, "windowObserver");
        this.h = new C4497ge(new Xp(viewabilityCriteria.b, viewabilityCriteria.c), this.g.c);
        this.i = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.fe$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4469fe.a(this.f$0);
            }
        });
    }

    public static final Pp a(C4469fe c4469fe) {
        C4497ge viewabilityTrackerView = c4469fe.h;
        Intrinsics.checkNotNullParameter(viewabilityTrackerView, "viewabilityTrackerView");
        return new Pp(new Oh(c4469fe.f6086a, new Qh(c4469fe.b.f6016a), viewabilityTrackerView), new Rp(c4469fe.f6086a, c4469fe.b.d));
    }

    @Override // com.inmobi.media.P2
    public final Pp c() {
        return (Pp) this.i.getValue();
    }
}
