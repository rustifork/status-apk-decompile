package com.inmobi.media;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class C2 implements Y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f5797a;

    public C2(Function0 predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f5797a = predicate;
    }

    public final void a(Z2 beaconExtras) {
        Intrinsics.checkNotNullParameter(beaconExtras, "beaconExtras");
        if (((Boolean) this.f5797a.invoke()).booleanValue()) {
            String str = "Firing beacon with extras: " + beaconExtras;
            b(beaconExtras);
        }
    }

    public abstract void b(Z2 z2);
}
