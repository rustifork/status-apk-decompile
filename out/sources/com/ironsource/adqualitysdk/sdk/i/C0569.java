package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.libraries.ads.mobile.sdk.MobileAds;
import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenAd;
import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.AdView;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAd;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdActivity;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAd;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.rewarded.OnUserEarnedRewardListener;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAd;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.libraries.ads.mobile.sdk.rewardedinterstitial.RewardedInterstitialAdEventCallback;
import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.п, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0569 extends AbstractC0548 {

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static final String f1413;

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f1414;

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f1415;

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f1416;

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f1417;

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f1418;

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f1419;

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f1420;

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f1421;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f1447 = StringFog.decrypt("7bG3K3EVrj79lqIEeya1Gu4=\n", "itTDahVDx1s=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f1446 = StringFog.decrypt("Y04HmCoVaul2ahebLyht9mE=\n", "BCtz2kt7BIw=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f1445 = StringFog.decrypt("vJejH1wqW9O/l7MMXRxe7L6GtilYKVs=\n", "2/LXTTldOqE=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f1444 = StringFog.decrypt("iW0NVt0Hv8WKbR1F3CK7wI96HU3MFbM=\n", "7gh5BLhw3rc=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f1443 = StringFog.decrypt("m2ML2CXg3qSYYxvDLuPapI9yFv4p9tOXmEcbxyXj3rKdch4=\n", "/AZ/ikCXv9Y=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f1442 = StringFog.decrypt("bNZtaVOW57Fv1n1yWJXjsXjHcE9fgOqCb+F8TFeT4op/1nQ=\n", "C7MZOzbhhsM=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f1441 = StringFog.decrypt("aZGdBs5zcqV9gIA7yWZ7hWuHmSDOdHKeYJKG\n", "DvTpT6AHF9c=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f1440 = StringFog.decrypt("YUiV015oD0ZiSIXAX00LR3ZCj/JeVgBSaQ==\n", "Bi3hgTsfbjQ=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f1439 = StringFog.decrypt("RSebQovOSLlGJ4tZgM1MuVE2hmSH2EWZRzGff4DKTIJMJIA=\n", "IkLvEO65Kcs=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f1438 = StringFog.decrypt("zJCwg5bEsi/FhqGYlw==\n", "q/XE0fO3wkA=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f1437 = StringFog.decrypt("ppaXzlcuPnClsofRVzoodqShhvFIIDRmpLqN5Fc=\n", "wfPjgjhPWhU=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f1436 = StringFog.decrypt("Yb6LBK720Tp0uJoLq8jb\n", "Btv/Rcqlvk8=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f1435 = StringFog.decrypt("L7ruGnhl2rQapw==\n", "bt6veQwMrN0=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f1434 = StringFog.decrypt("HQb49UhAmb44\n", "XHaIujgl9/8=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f1433 = StringFog.decrypt("OyY3ASwUh8YeEzErMgWq5hY6JS8/Gg==\n", "elZHTlxx6Yc=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f1432 = StringFog.decrypt("S45//XqUtdJEhDyyc5+o2kGFPL90majUWoh3oDOavsYGjH2xdJe/m1uFef1+lLfYR488knm6ucFB\nl3unZA==\n", "KOES0x372rU=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f1431 = StringFog.decrypt("MSTqax3riMoP\n", "fEuIAnGOya4=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f1430 = StringFog.decrypt("huRpCZgW\n", "x4A6YOJzSnI=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f1429 = StringFog.decrypt("O4TEc3Av\n", "euCSGhVYIHk=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f1428 = StringFog.decrypt("Pg0zd1vrqskxB3A4UuC3wTQGcDVV5rfPLws7KhLlod1zDzE7VeiggC4GNXde5avAOBBwGFjSrMsq\n", "XWJeWTyExa4=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f1427 = StringFog.decrypt("SgUL8Eb8Vbw=\n", "CGRlniOOFNg=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f1426 = StringFog.decrypt("bf5lKVsy9Oxq6W4pSgPU5EP9aiRV\n", "L58LRz5AtYg=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f1425 = StringFog.decrypt("5z9OyAN4VOX3O1HTA3lh\n", "pV4gpmYKFYE=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f1424 = StringFog.decrypt("MAlbjXa74A8dAXWDdLQ=\n", "cW0X4hffo24=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f1423 = StringFog.decrypt("xRVDxUsAcijw\n", "hHERoDp1F1s=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f1422 = StringFog.decrypt("Gpf5mnuWHug5jNaZRoEJ4yin54RHhw==\n", "XOKV9ij1bI0=\n");

    static {
        StringFog.decrypt("aB2jf2RMdeBWHbA=\n", "JHLCGyUoMJI=\n");
        f1421 = StringFog.decrypt("9NoW1dQIqzzJ0QHJ1g6tHtLWCM4=\n", "pr9noLF7338=\n");
        f1420 = StringFog.decrypt("H9r3OcamCt0s1eokwKkl2zjS9yo=\n", "VrSeTa/HZrQ=\n");
        f1419 = StringFog.decrypt("f4CXqpxjne9Ch4Kjr3Q=\n", "Nu7jz+4Q6YY=\n");
        f1418 = StringFog.decrypt("m0iQxdfmOkemT4XM5PELWLdIkOPE+SJMs0WP\n", "0ibkoKWVTi4=\n");
        f1417 = StringFog.decrypt("p8RLJ+F6QQqaxHsw1m1zCprOUj33fGEFjdg=\n", "6KoeVIQIBGs=\n");
        f1416 = StringFog.decrypt("ar0uIkjqnr95vA==\n", "ONhZQzqO+9s=\n");
        f1415 = StringFog.decrypt("nKx0NSOqH8WPrUYiNKAO4q+lbzYwrRE=\n", "zskDVFHOeqE=\n");
        f1414 = StringFog.decrypt("PBBvI6+wYDMnG2wnr6dxPhoceS6csA==\n", "bnUYQt3UBVc=\n");
        f1413 = StringFog.decrypt("qQL8Gg38TbayCf8eDetcu48O6hc+/G2kngn/OB70RLCaBOA=\n", "+2eLe3+YKNI=\n");
    }

    public C0569(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        return MobileAds.getVersion().toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f1447, new C0614(this));
        map.put(f1446, new C0613(this));
        map.put(f1445, new C0611(this));
        map.put(f1444, new C0606(this));
        map.put(f1443, new C0602(this));
        map.put(f1442, new C0598(this));
        map.put(f1441, new C0590(this));
        map.put(f1440, new C0587(this));
        map.put(f1439, new C0583(this));
        map.put(f1438, new C0640(this));
        map.put(f1437, new C0637(this));
        map.put(f1436, new C0616(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010b  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -2082809970:
                b = !str.equals(f1415) ? (byte) -1 : Ascii.DC4;
                break;
            case -1959585521:
                if (str.equals(f1432)) {
                    b = 1;
                    break;
                }
                break;
            case -1836618638:
                if (str.equals(f1435)) {
                    b = 0;
                    break;
                }
                break;
            case -1791176561:
                if (str.equals(f1427)) {
                    b = 8;
                    break;
                }
                break;
            case -1666698098:
                if (str.equals(f1431)) {
                    b = 2;
                    break;
                }
                break;
            case -1620193212:
                if (str.equals(f1428)) {
                    b = 7;
                    break;
                }
                break;
            case -1394472790:
                if (str.equals(f1422)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case -909742738:
                if (str.equals(f1434)) {
                    b = 3;
                    break;
                }
                break;
            case -796191954:
                if (str.equals(f1424)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case -609786639:
                if (str.equals(f1416)) {
                    b = 19;
                    break;
                }
                break;
            case -572702516:
                if (str.equals(f1423)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case -561136464:
                if (str.equals(f1426)) {
                    b = 9;
                    break;
                }
                break;
            case -543102915:
                if (str.equals(f1414)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case -289968976:
                if (str.equals(f1418)) {
                    b = 17;
                    break;
                }
                break;
            case -284636416:
                if (str.equals(f1425)) {
                    b = 10;
                    break;
                }
                break;
            case -139181519:
                if (str.equals(f1433)) {
                    b = 4;
                    break;
                }
                break;
            case 143003586:
                if (str.equals(f1413)) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case 320151695:
                if (str.equals(f1419)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case 474883106:
                if (str.equals(f1420)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case 761303268:
                if (str.equals(f1417)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case 1334167239:
                if (str.equals(f1421)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case 1955824356:
                if (str.equals(f1430)) {
                    b = 5;
                    break;
                }
                break;
            case 1955913096:
                if (str.equals(f1429)) {
                    b = 6;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return AdActivity.class;
            case 2:
                return MobileAds.class;
            case 3:
                return AppOpenAd.class;
            case 4:
                return AppOpenAdEventCallback.class;
            case 5:
                return AdSize.class;
            case 6:
            case 7:
                return AdView.class;
            case 8:
                return BannerAd.class;
            case 9:
                return BannerAdEventCallback.class;
            case 10:
                return BannerAdRequest.class;
            case 11:
                return AdLoadCallback.class;
            case 12:
                return AdRequest.class;
            case 13:
                return FullScreenContentError.class;
            case 14:
                return RequestConfiguration.class;
            case 15:
                return InitializationConfig.class;
            case 16:
                return InterstitialAd.class;
            case 17:
                return InterstitialAdEventCallback.class;
            case 18:
                return OnUserEarnedRewardListener.class;
            case 19:
                return RewardedAd.class;
            case 20:
                return RewardedAdEventCallback.class;
            case 21:
                return RewardedInterstitialAd.class;
            case 22:
                return RewardedInterstitialAdEventCallback.class;
            default:
                return null;
        }
    }
}
