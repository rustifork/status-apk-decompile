package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.t4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4855t4 extends C4969x8 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f6722n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4855t4(AdConfig.ViewabilityConfig viewabilityConfig, Y9 y9) {
        super(viewabilityConfig, (byte) 1, y9);
        Q7 visibilityChecker = T7.k;
        Intrinsics.checkNotNullParameter(visibilityChecker, "visibilityChecker");
        this.f6722n = 500;
    }

    @Override // com.inmobi.media.C4969x8, com.inmobi.media.AbstractC4509gq
    public final int c() {
        AdConfig.ViewabilityConfig viewabilityConfig = this.l;
        return viewabilityConfig != null ? viewabilityConfig.getCompanionVisibilityThrottleMillis() : this.f6722n;
    }
}
