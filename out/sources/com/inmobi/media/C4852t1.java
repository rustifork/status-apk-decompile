package com.inmobi.media;

import com.inmobi.media.ads.network.common.model.AdSet;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4852t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC4683n1 f6720a;
    public final C4902um b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public final C4824s1 k;

    public C4852t1(AbstractC4683n1 adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        this.f6720a = adUnit;
        this.b = new C4902um();
        this.k = new C4824s1(this);
    }

    public final String a() {
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        com.inmobi.media.ads.network.common.model.Ad ad;
        String telemetryMetadataBlob;
        AdSet adSetS = this.f6720a.s();
        return (adSetS == null || (ads = adSetS.getAds()) == null || (ad = (com.inmobi.media.ads.network.common.model.Ad) CollectionsKt.firstOrNull((List) ads)) == null || (telemetryMetadataBlob = ad.getTelemetryMetadataBlob()) == null) ? "" : telemetryMetadataBlob;
    }
}
