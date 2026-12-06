package com.inmobi.media;

import com.google.ads.mediation.AbstractAdViewAdapter;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ig, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4555ig extends I2 {
    public final C4499gg b;
    public final Z9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4555ig(SignalsConfig.NovatiqConfig mConfig, C4499gg data, Z9 z9) {
        super(mConfig.getBeaconUrl());
        Intrinsics.checkNotNullParameter(mConfig, "mConfig");
        Intrinsics.checkNotNullParameter(data, "data");
        this.b = data;
        this.c = z9;
    }

    public final Kf a() {
        Z9 z9 = this.c;
        if (z9 != null) {
            C4499gg c4499gg = this.b;
            z9.a("Novatiq", "preparing Novatiq request with data - hyperId - " + c4499gg.f6450a + " - sspHost - " + c4499gg.b + " - pubId - inmobi");
        }
        String str = this.f5928a;
        Map mapA = Li.a(MapsKt.mapOf(TuplesKt.to("User-Agent", AbstractC4674mk.b())));
        Pair pair = TuplesKt.to("sptoken", this.b.f6450a);
        this.b.getClass();
        Pair pair2 = TuplesKt.to("sspid", "i6i");
        Pair pair3 = TuplesKt.to("ssphost", this.b.b);
        this.b.getClass();
        return new Kf(str, mapA, null, MapsKt.mapOf(pair, pair2, pair3, TuplesKt.to(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, "inmobi")), null, false, 52);
    }
}
