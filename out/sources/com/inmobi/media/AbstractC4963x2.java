package com.inmobi.media;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.inmobi.ads.core.BannerDetachConfig;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.x2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4963x2 {
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076 A[PHI: r4
      0x0076: PHI (r4v5 java.lang.Boolean) = (r4v1 java.lang.Boolean), (r4v7 java.lang.Boolean) binds: [B:28:0x0074, B:23:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f A[PHI: r5
      0x008f: PHI (r5v3 java.lang.Boolean) = (r5v1 java.lang.Boolean), (r5v4 java.lang.Boolean) binds: [B:38:0x008d, B:33:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4936w2 a(String str) {
        Object next;
        Object next2;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        long jLongValue;
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        List<BannerDetachConfig> bannerDetachConfig$media_release = ((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getViewability().getBannerDetachConfig$media_release();
        Iterator<T> it = bannerDetachConfig$media_release.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((BannerDetachConfig) next).getType(), str == null ? DevicePublicKeyStringDef.DIRECT : str)) {
                break;
            }
        }
        BannerDetachConfig bannerDetachConfig = (BannerDetachConfig) next;
        Iterator<T> it2 = bannerDetachConfig$media_release.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            if (Intrinsics.areEqual(((BannerDetachConfig) next2).getType(), "default")) {
                break;
            }
        }
        BannerDetachConfig bannerDetachConfig2 = (BannerDetachConfig) next2;
        if (bannerDetachConfig == null || (enabled = bannerDetachConfig.getEnabled()) == null) {
            Boolean enabled = bannerDetachConfig2 != null ? bannerDetachConfig2.getEnabled() : null;
            zBooleanValue = enabled != null ? enabled.booleanValue() : false;
        }
        if (bannerDetachConfig == null || (observe = bannerDetachConfig.getObserve()) == null) {
            Boolean observe = bannerDetachConfig2 != null ? bannerDetachConfig2.getObserve() : null;
            zBooleanValue2 = observe != null ? observe.booleanValue() : false;
        }
        if (bannerDetachConfig == null || (delayMillis = bannerDetachConfig.getDelayMillis()) == null) {
            Long delayMillis = bannerDetachConfig2 != null ? bannerDetachConfig2.getDelayMillis() : null;
            if (delayMillis != null) {
                Long delayMillis2 = delayMillis;
                jLongValue = delayMillis2.longValue();
            } else {
                jLongValue = 3000;
            }
        } else {
            jLongValue = delayMillis2.longValue();
        }
        return new C4936w2(zBooleanValue, zBooleanValue2, jLongValue);
    }
}
