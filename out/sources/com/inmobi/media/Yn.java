package com.inmobi.media;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
public final class Yn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f6300a;
    public final Md b;
    public final Xn c;

    public Yn(C4957wn vastBeaconData, C4399d0 adLifecycleData, C4905up responseBeaconData) {
        int i;
        int iA;
        Intrinsics.checkNotNullParameter(vastBeaconData, "vastBeaconData");
        Intrinsics.checkNotNullParameter(adLifecycleData, "adLifecycleData");
        Intrinsics.checkNotNullParameter(responseBeaconData, "responseBeaconData");
        this.f6300a = new AtomicInteger(0);
        this.b = new Md(adLifecycleData, vastBeaconData.f6802a, vastBeaconData.b, 24);
        ArrayList arrayList = vastBeaconData.d;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            C4949wf c4949wf = (C4949wf) obj;
            if (!(c4949wf instanceof C4745p6)) {
                String type = c4949wf.b;
                Intrinsics.checkNotNullParameter(type, "type");
                if (!Intrinsics.areEqual(type, "Impression") && !Intrinsics.areEqual(type, CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
                    arrayList2.add(obj);
                }
            }
        }
        ArrayList arrayList3 = vastBeaconData.d;
        ArrayList<C4745p6> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (obj2 instanceof C4745p6) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        for (C4745p6 c4745p6 : arrayList4) {
            int i2 = vastBeaconData.c;
            Intrinsics.checkNotNullParameter(c4745p6, "<this>");
            if (StringsKt.endsWith$default(c4745p6.c, "%", false, 2, (Object) null)) {
                try {
                    i = Integer.parseInt(StringsKt.dropLast(c4745p6.c, 1));
                } catch (Exception unused) {
                    i = 0;
                }
                iA = (i2 * i) / 100;
            } else {
                iA = Vn.a(c4745p6.c);
            }
            arrayList5.add(new C4688n6(c4745p6.f6797a, iA));
        }
        this.c = new Xn(this.b, new Zn(responseBeaconData, arrayList2, arrayList5));
    }
}
