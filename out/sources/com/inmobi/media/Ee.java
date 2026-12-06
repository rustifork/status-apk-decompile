package com.inmobi.media;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: classes13.dex */
public final class Ee extends P2 {
    public final Ge h;
    public final Lazy i;

    /* JADX WARN: Illegal instructions before constructor call */
    public Ee(CoroutineScope coroutineScope, C4630l6 displayMRC50Model, MutableStateFlow windowObserver) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(displayMRC50Model, "displayMRC50Model");
        Intrinsics.checkNotNullParameter(windowObserver, "windowObserver");
        Ip ip = displayMRC50Model.f6546a;
        Lp lp = displayMRC50Model.b;
        super(coroutineScope, ip, lp, windowObserver);
        this.h = new Ge(new Xp(lp.b, lp.c), this.g.c);
        this.i = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.Ee$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Ee.a(this.f$0);
            }
        });
    }

    public static final Pp a(Ee ee) {
        Ge viewabilityTrackerView = ee.h;
        Intrinsics.checkNotNullParameter(viewabilityTrackerView, "viewabilityTrackerView");
        return new Pp(new Oh(ee.f6086a, new Qh(ee.b.f6016a), viewabilityTrackerView), new Rp(ee.f6086a, ee.b.d));
    }

    @Override // com.inmobi.media.P2
    public final Pp c() {
        return (Pp) this.i.getValue();
    }
}
