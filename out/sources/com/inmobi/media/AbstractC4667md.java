package com.inmobi.media;

import com.inmobi.unification.sdk.model.initialization.TimeoutConfigurations;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.md, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4667md {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4695nd a(TimeoutConfigurations.MediationConfig mediationConfig, String placementType, String adTypes, String str) {
        TimeoutConfigurations.AdNonABConfig banner;
        TimeoutConfigurations.AdPreloadConfig banner2;
        TimeoutConfigurations.AdABConfig banner3;
        Intrinsics.checkNotNullParameter(mediationConfig, "mediationConfig");
        Intrinsics.checkNotNullParameter(placementType, "placementType");
        Intrinsics.checkNotNullParameter(adTypes, "adTypes");
        if (placementType.equals("AB")) {
            TimeoutConfigurations.ABConfig ab = mediationConfig.getAb();
            int iHashCode = adTypes.hashCode();
            if (iHashCode != -1396342996) {
                if (iHashCode != -1052618729) {
                    if (iHashCode != 104431) {
                        banner3 = (iHashCode == 93166550 && adTypes.equals("audio")) ? ab.getAudio() : ab.getBanner();
                    } else if (adTypes.equals("int")) {
                        banner3 = ab.getInt();
                    }
                } else if (adTypes.equals("native")) {
                    banner3 = ab.getNative();
                }
            } else if (adTypes.equals("banner")) {
                banner3 = ab.getBanner();
            }
            return new C4695nd(a(str, banner3.getLoadRetryInterval()), a(str, banner3.getMaxLoadRetries()), a(str, banner3.getLoadTimeout()), (Integer) null, 24);
        }
        if (placementType.equals("Preload")) {
            TimeoutConfigurations.PreloadConfig preload = mediationConfig.getPreload();
            int iHashCode2 = adTypes.hashCode();
            if (iHashCode2 != -1396342996) {
                if (iHashCode2 != -1052618729) {
                    if (iHashCode2 != 104431) {
                        banner2 = (iHashCode2 == 93166550 && adTypes.equals("audio")) ? preload.getAudio() : preload.getBanner();
                    } else if (adTypes.equals("int")) {
                        banner2 = preload.getInt();
                    }
                } else if (adTypes.equals("native")) {
                    banner2 = preload.getNative();
                }
            } else if (adTypes.equals("banner")) {
                banner2 = preload.getBanner();
            }
            return new C4695nd(a(str, banner2.getLoadRetryInterval()), a(str, banner2.getMaxLoadRetries()), a(str, banner2.getLoadTimeout()), Integer.valueOf(a(str, banner2.getMuttTimeout())), Integer.valueOf(a(str, banner2.getPreloadTimeout())));
        }
        TimeoutConfigurations.NonABConfig nonAb = mediationConfig.getNonAb();
        int iHashCode3 = adTypes.hashCode();
        if (iHashCode3 != -1396342996) {
            if (iHashCode3 != -1052618729) {
                if (iHashCode3 != 104431) {
                    banner = (iHashCode3 == 93166550 && adTypes.equals("audio")) ? nonAb.getAudio() : nonAb.getBanner();
                } else if (adTypes.equals("int")) {
                    banner = nonAb.getInt();
                }
            } else if (adTypes.equals("native")) {
                banner = nonAb.getNative();
            }
        } else if (adTypes.equals("banner")) {
            banner = nonAb.getBanner();
        }
        return new C4695nd(a(str, banner.getLoadRetryInterval()), a(str, banner.getMaxLoadRetries()), a(str, banner.getLoadTimeout()), Integer.valueOf(a(str, banner.getMuttTimeout())), 16);
    }

    public static int a(String str, JSONObject jSONObject) {
        if (str != null && jSONObject.has(str)) {
            return jSONObject.getInt(str);
        }
        return jSONObject.optInt("default", 0);
    }
}
