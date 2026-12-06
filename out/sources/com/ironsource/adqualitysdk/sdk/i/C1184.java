package com.ironsource.adqualitysdk.sdk.i;

import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.BannerAdShowListener;
import com.moloco.sdk.publisher.FullscreenAd;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.InterstitialAdShowListener;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.RewardedInterstitialAd;
import com.moloco.sdk.publisher.RewardedInterstitialAdShowListener;
import com.moloco.sdk.publisher.init.MolocoInitParams;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticAdActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.灬, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1184 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f3558 = StringFog.decrypt("VeR3nyWglSxd0me5A6KJO1PvYLc=\n", "MoED0krM+k8=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f3557 = StringFog.decrypt("0qfFWWcEOpPHg9VIbgUjutyxxX5oDyY=\n", "tcKxGwZqVPY=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f3556 = StringFog.decrypt("jfzJGn61oTiM2NkLd7S4EZfqyT1xvr0=\n", "/pm9WB/bz10=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f3555 = StringFog.decrypt("6mTNciQCTbXOf/F8NQxpqA==\n", "pwuhHUdtBNs=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f3554 = StringFog.decrypt("quZdxrzZ\n", "54kxqd+2SE4=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f3553 = StringFog.decrypt("TKrh/fFd+OE=\n", "AcWNkpIyuYU=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f3552 = StringFog.decrypt("ETLRdI9TdQUEL+d+\n", "UFaXG/0+FHE=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f3551 = StringFog.decrypt("rQWB6yDWk/GfFbftKtM=\n", "7GHSg0+h35g=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f3550 = StringFog.decrypt("heZjRAiV\n", "x4cNKm3n6NA=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f3549 = StringFog.decrypt("/iRl0tg3bJf+JCaP0TMuiOgpZJXGMGWKswlpkts9cg==\n", "nUsI/LVYAPg=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f3548 = StringFog.decrypt("jE5tFqdVN3+dR2wPjk4Fb6tBZgo=\n", "zi8DeMIndhs=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f3547 = StringFog.decrypt("PxTAywwe8bocD+3D\n", "eWGsp399g98=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f3546 = StringFog.decrypt("awrNFnnn5FBWDdgfSvA=\n", "ImS5cwuUkDk=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f3545 = StringFog.decrypt("1BkEgFbsDW7pHhGJZfsqb/IAPIxX6xxp+AU=\n", "nXdw5SSfeQc=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f3544 = StringFog.decrypt("kOT1i3xvE4yzyP+Ecg==\n", "3YGR4h0beuM=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f3543 = StringFog.decrypt("GNRltCw66OYD32awLC356z7Yc7kfOg==\n", "SrES1V5ejYI=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f3542 = StringFog.decrypt("/EOXw1oqiiLnSJTHWj2bL9pPgc5pKrwuwVGsy1s6iijLVA==\n", "ribgoihO70Y=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f3541 = StringFog.decrypt("wUPICVQMuhDlR8AUSQ==\n", "jDGpYDBN2WQ=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f3540 = StringFog.decrypt("8KscADe6quXwq19dPr7o8vaqHl0p+7Xu+KAUWDG8sqTyqhVcNbyipPKgA0s0saP49rZfRzSho/j9\npR0AN6en4/fqPFw7vKLL8LAYWDOhvw==\n", "k8RxLlrVxoo=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f3539 = StringFog.decrypt("SKhrVrXPdydav35LqsVCOg==\n", "G9wKItysNkM=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f3538 = StringFog.decrypt("JYneByEiJJwliZ1aKCZmiyOI3Fo/YzuXLYLWXyckPN0niNdbIyQs3SeCwUwiKS2BI5SdQCI5LYEo\nh98HPzkphy+FwUwiKS2BI5SdejgsPJolp9doLzkhhS+Syg==\n", "RuazKUxNSPM=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f3537 = StringFog.decrypt("ov0p+Id/jBeC9S71\n", "9JxajMYc+H4=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f3536 = StringFog.decrypt("McjHxO+GfqoxyISZ5oI8vTfJxZnxx2GhOcPPnOmAZuszyc6Y7YB26zPD2I/sjXe3N9WEg+ydd7c8\nxsbE9IhhsXzxy5n2qHGxO9HDnvs=\n", "Uqeq6oLpEsU=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f3535 = StringFog.decrypt("hkL4Eo4ktrilWcMbnzGtuLd29wqUMa2puQ==\n", "wDeUfv1HxN0=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f3534 = StringFog.decrypt("YgU1mqlHzxRiBXbHoEONA2QEN8e3BtAfag49wq9B11VgBDzGq0HHVWAOKtGqTMYJZBh23apcxglv\nCzSasE3OC20LLNG3BtEebw49xqFajR10BjTHp1rGHm9EHsGoRNAYcw892pNNwQ1oDy/1p1zKDWge\nIQ==\n", "AWpYtMQoo3s=\n");

    public C1184(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        try {
            C0692 c0692 = C0904.m11061().f2481;
            String strDecrypt = StringFog.decrypt("4LnQHBpWIBaVudBj\n", "vuW0R0YyDks=\n");
            c0692.getClass();
            return C0692.m10983((Object) null, BuildConfig.class, strDecrypt);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f3558, new C1230(this));
        map.put(f3557, new C1228(this));
        map.put(f3556, new C1216(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ff  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1984684559:
                b = !str.equals(f3554) ? (byte) -1 : (byte) 1;
                break;
            case -1940439161:
                if (str.equals(f3555)) {
                    b = 0;
                    break;
                }
                break;
            case -1921270373:
                if (str.equals(f3537)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case -1483746188:
                if (str.equals(f3552)) {
                    b = 3;
                    break;
                }
                break;
            case -1473265726:
                if (str.equals(f3549)) {
                    b = 6;
                    break;
                }
                break;
            case -1435839138:
                if (str.equals(f3547)) {
                    b = 8;
                    break;
                }
                break;
            case -1413560652:
                if (str.equals(f3551)) {
                    b = 4;
                    break;
                }
                break;
            case -1323289850:
                if (str.equals(f3538)) {
                    b = 17;
                    break;
                }
                break;
            case -789262976:
                if (str.equals(f3539)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case -671875674:
                if (str.equals(f3544)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case -556413696:
                if (str.equals(f3545)) {
                    b = 10;
                    break;
                }
                break;
            case -543102915:
                if (str.equals(f3543)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case -517600968:
                if (str.equals(f3540)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case -316379660:
                if (str.equals(f3553)) {
                    b = 2;
                    break;
                }
                break;
            case -24651571:
                if (str.equals(f3535)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case 320151695:
                if (str.equals(f3546)) {
                    b = 9;
                    break;
                }
                break;
            case 664452134:
                if (str.equals(f3536)) {
                    b = 19;
                    break;
                }
                break;
            case 704479150:
                if (str.equals(f3542)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case 1395486086:
                if (str.equals(f3541)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case 1928690944:
                if (str.equals(f3548)) {
                    b = 7;
                    break;
                }
                break;
            case 1982491468:
                if (str.equals(f3550)) {
                    b = 5;
                    break;
                }
                break;
            case 2065479705:
                if (str.equals(f3534)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                return MolocoInitParams.class;
            case 1:
                return Moloco.class;
            case 2:
                return MolocoAd.class;
            case 3:
                return AdFormatType.class;
            case 4:
                return AdShowListener.class;
            case 5:
            case 6:
                return Banner.class;
            case 7:
                return BannerAdShowListener.class;
            case 8:
                return FullscreenAd.class;
            case 9:
                return InterstitialAd.class;
            case 10:
                return InterstitialAdShowListener.class;
            case 11:
                return MediationInfo.class;
            case 12:
                return RewardedInterstitialAd.class;
            case 13:
                return RewardedInterstitialAdShowListener.class;
            case 14:
            case 15:
                return MraidActivity.class;
            case 16:
            case 17:
                return StaticAdActivity.class;
            case 18:
            case 19:
                return VastActivity.class;
            case 20:
            case 21:
                return FullscreenWebviewActivity.class;
            default:
                return null;
        }
    }
}
