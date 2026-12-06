package com.ironsource.adqualitysdk.sdk.i;

import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdView;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.BuildConfig;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeAdView;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import com.facebook.ads.internal.DisplayAdController;
import com.facebook.ads.internal.adapters.AdAdapter;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdSdkVersion;
import com.facebook.ads.internal.view.component.CircularProgressView;
import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴣ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0984 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f2715 = StringFog.decrypt("2+jUxrI3vSHR6M7ilzKYNtPg4fKIP7sz\n", "vI2glt5W3kQ=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f2714 = StringFog.decrypt("ku3dkFzVGfuY7ce0edA87Jrl6KQ=\n", "9YipwDC0ep4=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f2713 = StringFog.decrypt("RXO1BDfsqXtCc68gIQ==\n", "NhbBRVOgwAg=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f2712 = StringFog.decrypt("XVvQqcnwlNZUXcGm2eCK3EhV5YvI/YvaTkfygdnjqcpKW++NxQ==\n", "Oj6k6LyU/bM=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f2711 = StringFog.decrypt("4Z47637uvnvomCrkbv6gcfSQDsl/46F38oIKxG/Jtmziti7YYP+nVeOC\n", "hvtPqguK1x4=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f2710 = StringFog.decrypt("1HrStQs27r7Ua8+IBC7KqOt21YgALO6+\n", "px+m/GVCi8w=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f2709 = StringFog.decrypt("R9f7S0OeoTNJ0cNgW5SlLA==\n", "ILKPDzrwwF4=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f2708 = StringFog.decrypt("PWtt6UtusnM3a3fNc3ahcw==\n", "Wg4ZuScP0RY=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f2707 = StringFog.decrypt("8IRybvPbbWLdl2Nm8dt4RMSTdmTP30pI3pdn\n", "k/YXD4e+OSA=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f2706 = StringFog.decrypt("b68=\n", "LsvuQ8G6Cak=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f2705 = StringFog.decrypt("5ZjTqhR7rvvW\n", "pPySznUL2p4=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f2704 = StringFog.decrypt("T0nm+BuSaA==\n", "Di2jimn9GrY=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f2703 = StringFog.decrypt("IVBhlpuYOdQFRg==\n", "YDQt/+jsXLo=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f2702 = StringFog.decrypt("6/Y7Aex6\n", "qpJtaIkNEcA=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f2701 = StringFog.decrypt("5RMWlKQIpg3kExTR7AihG6g9H+yrDLI=\n", "hnx7usJpxWg=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f2700 = StringFog.decrypt("YfgmifCO26BF8gKx6J3b\n", "IJx25ZHtvs0=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f2699 = StringFog.decrypt("td5JIQJwHzGV9FU/GmMJHJ3SSA==\n", "8bc6UW4RZnA=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f2698 = StringFog.decrypt("54Coh/kFbtPokLiZ8xlm98WBpZj1H3Q=\n", "pvXM7pxrDbY=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f2697 = StringFog.decrypt("+36U0ylQZQf6fpaWYVBiEbZQjJkmVGgB/V+ciThedAnZco2UOVhyGw==\n", "mBH5/U8xBmI=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f2696 = StringFog.decrypt("MHgpzJr8PfsNfzzFqesF+wpiOMeN/Q==\n", "eRZdqeiPSZI=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f2695 = StringFog.decrypt("KbMNxhBFixYUtBjPI1I=\n", "YN15o2I2/38=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f2694 = StringFog.decrypt("eDRIu8I7CPJ8OFu/3x4J2kMiS7/eOh8=\n", "KlE/2rBfbZY=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f2693 = StringFog.decrypt("1ckczYWIXkzRxQ/JmK1f\n", "h6xrrPfsOyg=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f2692 = StringFog.decrypt("W+yI5PYPTLFw9ILg6SBOnmv6lPw=\n", "H5XmhZtmL/0=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f2691 = StringFog.decrypt("3palwUEMLbDSlqLN\n", "kPfRqDdpbNQ=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f2690 = StringFog.decrypt("HYUvg6I3+Qw9ij6YlTY=\n", "U+Rb6tRSu20=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f2689 = StringFog.decrypt("Xyo087bnzWc=\n", "EUtAmsCCjAM=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f2688 = StringFog.decrypt("VftoSDWLbphN83lW\n", "G5ocIUPuL/w=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f2687 = StringFog.decrypt("ZrD/mm3CUHhkuPiHfsl0bg==\n", "KNGL8xunERw=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f2686 = StringFog.decrypt("eDjXuJGQYWtrI8q8lplzam04wKw=\n", "O1Gl2+T8ABk=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f2685 = StringFog.decrypt("D9uJtgDphH8a/ZCyFeu6eyjxirYE\n", "W5nH13SA8ho=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f2684 = StringFog.decrypt("11AoXPZFcMT6Wyhc6XNPyvVeLFjo\n", "mz9LPZoHAqs=\n");

    public C0984(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        try {
            try {
                try {
                    return (String) C0904.m11061().f2482.m11009(AdSdkVersion.class, String.class).get(null);
                } catch (Throwable unused) {
                    return null;
                }
            } catch (Throwable unused2) {
                return (String) C0904.m11061().f2482.m11009(AdSdkVersion.class, String.class).get(null);
            }
        } catch (Throwable unused3) {
            C0692 c0692 = C0904.m11061().f2481;
            String strDecrypt = StringFog.decrypt("pwyr+B7SuQXSfuU=\n", "+VDPo0K2l1g=\n");
            c0692.getClass();
            return C0692.m10983((Object) null, BuildConfig.class, strDecrypt);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f2715, new C1102(this));
        map.put(f2714, new C1101(this));
        map.put(f2713, new C1100(this));
        map.put(f2712, new C1080(this));
        map.put(f2711, new C1077(this));
        map.put(f2710, new C1071(this));
        map.put(f2709, new C1069(this));
        map.put(f2708, new C1053(this));
        map.put(f2707, new C1052(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010c  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -2107186802:
                b = !str.equals(f2687) ? (byte) -1 : (byte) 19;
                break;
            case -1585374524:
                if (str.equals(f2694)) {
                    b = 10;
                    break;
                }
                break;
            case -1513928064:
                if (str.equals(f2697)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case -1256969519:
                if (str.equals(f2686)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case -501313640:
                if (str.equals(f2692)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case -498709917:
                if (str.equals(f2696)) {
                    b = 8;
                    break;
                }
                break;
            case -105717264:
                if (str.equals(f2693)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case 2115:
                if (str.equals(f2706)) {
                    b = 0;
                    break;
                }
                break;
            case 289409084:
                if (str.equals(f2700)) {
                    b = 6;
                    break;
                }
                break;
            case 320151695:
                if (str.equals(f2695)) {
                    b = 9;
                    break;
                }
                break;
            case 435867927:
                if (str.equals(f2684)) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case 488344453:
                if (str.equals(f2704)) {
                    b = 2;
                    break;
                }
                break;
            case 535330969:
                if (str.equals(f2698)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case 553704929:
                if (str.equals(f2699)) {
                    b = 7;
                    break;
                }
                break;
            case 1165508119:
                if (str.equals(f2703)) {
                    b = 3;
                    break;
                }
                break;
            case 1237162638:
                if (str.equals(f2685)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case 1476063628:
                if (str.equals(f2705)) {
                    b = 1;
                    break;
                }
                break;
            case 1838933446:
                if (str.equals(f2690)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case 1908493505:
                if (str.equals(f2701)) {
                    b = 5;
                    break;
                }
                break;
            case 1955913096:
                if (str.equals(f2702)) {
                    b = 4;
                    break;
                }
                break;
            case 2035065003:
                if (str.equals(f2691)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case 2035668095:
                if (str.equals(f2688)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case 2110329530:
                if (str.equals(f2689)) {
                    b = 17;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                return Ad.class;
            case 1:
                return AdAdapter.class;
            case 2:
                return AdError.class;
            case 3:
                return AdListener.class;
            case 4:
            case 5:
                return AdView.class;
            case 6:
                return AdPlacementType.class;
            case 7:
                return DisplayAdController.class;
            case 8:
                return InterstitialAdListener.class;
            case 9:
                return InterstitialAd.class;
            case 10:
                return RewardedVideoAdListener.class;
            case 11:
                return RewardedVideoAd.class;
            case 12:
            case 13:
                return AudienceNetworkActivity.class;
            case 14:
                return DynamicLoaderFactory.class;
            case 15:
                return NativeAdBase.class;
            case 16:
                return NativeBannerAd.class;
            case 17:
                return NativeAd.class;
            case 18:
                return NativeAdView.class;
            case 19:
                return NativeAdListener.class;
            case 20:
                return CircularProgressView.class;
            case 21:
                return C1010.class;
            case 22:
                int i = AbstractC1254.f3849;
                String strDecrypt = StringFog.decrypt("5AwzNQdV7LSrDjgkCVDqvuoDMyQJT/yh5Aw2IA1Opq/qDCMiBkimgOoBNisqTuet4QE2NBxx6aLk\nBTI1\n", "hWJXR2g8iMw=\n");
                String str2 = AbstractC0964.f2663;
                try {
                    return Class.forName(strDecrypt);
                } catch (Throwable unused) {
                    return null;
                }
            default:
                return null;
        }
    }
}
