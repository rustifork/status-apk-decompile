package com.moloco.sdk.internal.ortb.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.moloco.sdk.internal.ortb.model.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5110h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f8747a = 0.1f;

    public static final float a(C5107e c5107e) {
        u experimental;
        Float adaptiveBannerBlurGapThreshold;
        Intrinsics.checkNotNullParameter(c5107e, "<this>");
        z configs = c5107e.getExt().getConfigs();
        if (configs == null || (experimental = configs.getExperimental()) == null || (adaptiveBannerBlurGapThreshold = experimental.getAdaptiveBannerBlurGapThreshold()) == null) {
            return 0.1f;
        }
        float fFloatValue = adaptiveBannerBlurGapThreshold.floatValue();
        if (0.0f > fFloatValue || fFloatValue > 1.0f) {
            adaptiveBannerBlurGapThreshold = null;
        }
        if (adaptiveBannerBlurGapThreshold != null) {
            return adaptiveBannerBlurGapThreshold.floatValue();
        }
        return 0.1f;
    }

    public static final boolean b(C5107e c5107e) {
        u experimental;
        Intrinsics.checkNotNullParameter(c5107e, "<this>");
        z configs = c5107e.getExt().getConfigs();
        if (configs == null || (experimental = configs.getExperimental()) == null) {
            return false;
        }
        return Intrinsics.areEqual(experimental.getAdaptiveBannerBlurBgEnabled(), Boolean.TRUE);
    }

    public static final boolean c(C5107e c5107e) {
        u experimental;
        Intrinsics.checkNotNullParameter(c5107e, "<this>");
        z configs = c5107e.getExt().getConfigs();
        if (configs == null || (experimental = configs.getExperimental()) == null) {
            return false;
        }
        return Intrinsics.areEqual(experimental.getComposeRemovalEnabled(), Boolean.TRUE);
    }

    public static final String d(C5107e c5107e) {
        Intrinsics.checkNotNullParameter(c5107e, "<this>");
        String mtid = c5107e.getExt().getMtid();
        return mtid == null ? "UNKNOWN_MTID" : mtid;
    }
}
