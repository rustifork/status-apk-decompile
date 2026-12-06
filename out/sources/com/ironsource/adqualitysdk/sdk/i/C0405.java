package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.ogury.ad.OguryInterstitialAd;
import com.ogury.ad.OguryInterstitialAdListener;
import com.ogury.ad.OguryReward;
import com.ogury.ad.OguryRewardedAd;
import com.ogury.ad.OguryRewardedAdListener;
import com.ogury.ad.interstitial.ui.InterstitialActivity;
import com.ogury.sdk.Ogury;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ŗ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0405 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f916 = StringFog.decrypt("rGQOaimFF6OsdRNXLpAekLtNE1AzlBy0rQ==\n", "3wF6I0fxctE=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f915 = StringFog.decrypt("AYq6AQ9nWg4WiqoSDlxSDwaKoDYY\n", "cu/OU2oQO3w=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f914 = StringFog.decrypt("Xf3C1y5AqvZHvM6db06x8Fvg3I0oU7blUrzakG9usfBb4NyNKFO25VLTzI0oUbbwRw==\n", "PpKv+UEn34Q=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f913 = StringFog.decrypt("XXR6zN3IWcVgc2/F7thZxWJzetA=\n", "FBoOqa+7Law=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f912 = StringFog.decrypt("2NJSwIU=\n", "l7UnsvwnJIk=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f911 = StringFog.decrypt("EjbGPMIOcBo4I8A60jN3DzEQ1w==\n", "XVGzTrtHHm4=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f910 = StringFog.decrypt("xEIxKuFlwQjuVzcs8VjGHedkIBTxX9sZ5UA2\n", "iyVEWJgsr3w=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f909 = StringFog.decrypt("Y/LFT/Um0LlN59RY6DXR\n", "LJWwPYx0tc4=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f908 = StringFog.decrypt("rn6p1I5Na9CAa7jDk15q64hqqMOZenw=\n", "4RncpvcfDqc=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f907 = StringFog.decrypt("ougz8QrHwMyM/SI=\n", "7Y9Gg3OVpbs=\n");

    public C0405(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        try {
            return Ogury.getSdkVersion();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f916, new C0419(this));
        map.put(f915, new C0414(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1704786309:
                b = !str.equals(f913) ? (byte) -1 : (byte) 1;
                break;
            case -734879533:
                if (str.equals(f907)) {
                    b = 7;
                    break;
                }
                break;
            case 76142724:
                if (str.equals(f912)) {
                    b = 2;
                    break;
                }
                break;
            case 82913255:
                if (str.equals(f910)) {
                    b = 4;
                    break;
                }
                break;
            case 186993737:
                if (str.equals(f908)) {
                    b = 6;
                    break;
                }
                break;
            case 1169123445:
                if (str.equals(f909)) {
                    b = 5;
                    break;
                }
                break;
            case 1789379091:
                if (str.equals(f911)) {
                    b = 3;
                    break;
                }
                break;
            case 1866202823:
                if (str.equals(f914)) {
                    b = 0;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return InterstitialActivity.class;
            case 2:
                return Ogury.class;
            case 3:
                return OguryInterstitialAd.class;
            case 4:
                return OguryInterstitialAdListener.class;
            case 5:
                return OguryRewardedAd.class;
            case 6:
                return OguryRewardedAdListener.class;
            case 7:
                return OguryReward.class;
            default:
                return null;
        }
    }
}
