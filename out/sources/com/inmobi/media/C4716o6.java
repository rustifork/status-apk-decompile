package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.o6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4716o6 extends C2 {
    public final Md b;
    public final Zn c;
    public final Nk d;
    public final AtomicInteger e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4716o6(final Md nativeBeaconMacroData, Zn nativeBeaconTrackerData, Nk progressReceivedBeacons, Nk progressTriggeredBeacons) {
        super(new Function0() { // from class: com.inmobi.media.o6$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C4716o6.a(nativeBeaconMacroData));
            }
        });
        Intrinsics.checkNotNullParameter(nativeBeaconMacroData, "nativeBeaconMacroData");
        Intrinsics.checkNotNullParameter(nativeBeaconTrackerData, "nativeBeaconTrackerData");
        Intrinsics.checkNotNullParameter(progressReceivedBeacons, "progressReceivedBeacons");
        Intrinsics.checkNotNullParameter(progressTriggeredBeacons, "progressTriggeredBeacons");
        this.b = nativeBeaconMacroData;
        this.c = nativeBeaconTrackerData;
        this.d = progressTriggeredBeacons;
        this.e = new AtomicInteger(-1);
        if (nativeBeaconTrackerData.c.isEmpty()) {
            return;
        }
        progressReceivedBeacons.a(Uf.f6207a);
    }

    public static final boolean a(Md md) {
        return Od.a(md.f6029a);
    }

    @Override // com.inmobi.media.C2
    public final void b(Z2 beaconExtras) {
        Intrinsics.checkNotNullParameter(beaconExtras, "beaconExtras");
        int i = this.b.e;
        int i2 = this.e.get();
        if (i <= this.e.getAndSet(i)) {
            return;
        }
        ArrayList arrayList = this.c.c;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            int i4 = ((C4688n6) obj).f6590a;
            if (i3 <= i4 && i4 <= i) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        this.d.a(Uf.f6207a);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String url = Od.a(((C4688n6) it.next()).b, this.b, MapsKt.emptyMap());
            X3 x3 = X3.f6258a;
            Intrinsics.checkNotNullParameter(url, "url");
            X3.a(url, false, null);
        }
    }
}
