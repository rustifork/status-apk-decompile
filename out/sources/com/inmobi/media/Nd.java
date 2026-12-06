package com.inmobi.media;

import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Nd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Md f6055a;
    public final Ld b;

    public Nd(C4957wn c4957wn, C4399d0 adLifecycleData, Yj responseBeaconData) {
        Intrinsics.checkNotNullParameter(adLifecycleData, "adLifecycleData");
        Intrinsics.checkNotNullParameter(responseBeaconData, "responseBeaconData");
        ArrayList arrayList = null;
        this.f6055a = new Md(adLifecycleData, c4957wn != null ? c4957wn.f6802a : null, c4957wn != null ? c4957wn.b : null, 24);
        if (c4957wn != null) {
            ArrayList arrayList2 = c4957wn.d;
            arrayList = new ArrayList();
            for (Object obj : arrayList2) {
                String type = ((C4949wf) obj).b;
                Intrinsics.checkNotNullParameter(type, "type");
                if (Intrinsics.areEqual(type, "Impression")) {
                    arrayList.add(obj);
                }
            }
        }
        this.b = new Ld(this.f6055a, new Pd(responseBeaconData, arrayList));
    }

    public final void a(short s, List trackers) {
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        String str = "[AdFlow] Firing Click Event Beacons for asset type: " + ((int) s);
        this.b.c.a(new Tq(MapsKt.mapOf(TuplesKt.to("[EVENTTYPE]", String.valueOf((int) s))), trackers));
    }
}
