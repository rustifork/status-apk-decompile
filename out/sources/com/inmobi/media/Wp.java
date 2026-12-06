package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Wp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6256a;
    public final int b;
    public final C4320a6 c;

    public Wp(AdConfig.VideoPlayerViewabilityConfig viewableConfig) {
        Intrinsics.checkNotNullParameter(viewableConfig, "viewableConfig");
        this.f6256a = viewableConfig.getMinPercentageVisible();
        this.b = viewableConfig.getPollingInterval();
        this.c = AbstractC4874tn.a(viewableConfig.getMinDimensions());
    }
}
