package com.ironsource.adqualitysdk.sdk.i;

import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.monetization.ads.base.model.reward.RewardData;
import com.yandex.mobile.ads.appopenad.AppOpenAdEventListener;
import com.yandex.mobile.ads.banner.BannerAdEventListener;
import com.yandex.mobile.ads.banner.BannerAdView;
import com.yandex.mobile.ads.common.AdActivity;
import com.yandex.mobile.ads.common.AdInfo;
import com.yandex.mobile.ads.common.AdRequest;
import com.yandex.mobile.ads.common.AdType;
import com.yandex.mobile.ads.common.ImpressionData;
import com.yandex.mobile.ads.common.MobileAds;
import com.yandex.mobile.ads.common.VideoController;
import com.yandex.mobile.ads.common.VideoEventListener;
import com.yandex.mobile.ads.interstitial.InterstitialAd;
import com.yandex.mobile.ads.interstitial.InterstitialAdEventListener;
import com.yandex.mobile.ads.rewarded.Reward;
import com.yandex.mobile.ads.rewarded.RewardedAd;
import com.yandex.mobile.ads.rewarded.RewardedAdEventListener;
import com.yandex.mobile.ads.video.playback.VideoAdPlaybackListener;
import com.yandex.mobile.ads.video.playback.model.MediaFile;
import com.yandex.mobile.ads.video.playback.model.VideoAd;
import java.util.HashMap;

/* JADX INFO: loaded from: classes13.dex */
public class C1 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f203 = StringFog.decrypt("w9SMeex4TR3Q+Jw=\n", "pLH4OIgtI3Q=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f202 = StringFog.decrypt("OHy9cZAgjE4reA==\n", "XxnJI/FXyC8=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f201 = StringFog.decrypt("lY/QbaFA/3qjnMFVvGjzZpKPyl66\n", "5uqkO8gkmhU=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f200 = StringFog.decrypt("MgERtmQWwQ4nFxGWfgzUBxwKA5A=\n", "VWRl/wpltWs=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f199 = StringFog.decrypt("nwAepxxrzAScJAeaDHLZ\n", "+GVq9XkcrXY=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f198 = StringFog.decrypt("EUGOhSLmTg0ScIOnIg==\n", "diT610eRL38=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f197 = StringFog.decrypt("JQJ1fJ1OlawmAmVvnHCauC0=\n", "QmcBLvg59N4=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f196 = StringFog.decrypt("jb6y07FGat+avqLAsHR9yJCviuinRW7Dm6k=\n", "/tvGgdQxC60=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f195 = StringFog.decrypt("FCfdMwEKEccUNsAOBh8Y9AMH3x8BCjjcFDbMFAoM\n", "Z0Kpem9+dLU=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f194 = StringFog.decrypt("V7ws+CU2vah2sDTQFSC4\n", "MNlYtUBS1Mk=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f193 = StringFog.decrypt("Y4kbV9Uh4WVFiCJk2CzlTG2ACg==\n", "BOxvAbxFhAo=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f192 = StringFog.decrypt("stmxsbgRT22U2IyJtxo=\n", "1bzF59F1KgI=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f191 = StringFog.decrypt("8gNy9NisHKPzJ2Lzz6ccss0PdcLcrBe0\n", "gWYGtrnCcsY=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f190 = StringFog.decrypt("kGOxOADKLD2lfg==\n", "0QfwW3SjWlQ=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f189 = StringFog.decrypt("GnTfSh+5F4scY5wJCboQgxw10wAV9hqAFHbdCkiZHa4ab9sSD6wA\n", "eRuyZGbYee8=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f188 = StringFog.decrypt("LSrFbOXQ\n", "bE6MAoO/Q0k=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f187 = StringFog.decrypt("NdktGZA8OIkQ7Cszji0aoQfdODiFKw==\n", "dKldVuBZVsg=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f186 = StringFog.decrypt("eL9dtWuFUWZN\n", "OdsP0BrwNBU=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f185 = StringFog.decrypt("2GT1IXYp\n", "mQChWAZMRxc=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f184 = StringFog.decrypt("XFhTIbDwO396W2cyoeI=\n", "FTUjU9WDSBY=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f183 = StringFog.decrypt("vqziq4UB0qSA\n", "88OAwulkk8A=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f182 = StringFog.decrypt("PeVpDlNL1LYf/mIHUG3J\n", "a4wNazwIu9g=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f181 = StringFog.decrypt("JlcpKDfh8ZEeSgEkK9DimhVM\n", "cD5NTVikh/Q=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f180 = StringFog.decrypt("xibokKxn0+XBMeOQvVn78vAi6Ju7\n", "hEeG/skVkoE=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f179 = StringFog.decrypt("V9VKPw/L4IFD3UEm\n", "FbQkUWq5oeU=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f178 = StringFog.decrypt("/OTbp3EjSOT685jkZyBP7Pql1+17bETh8eXT+yYAR+7x7sTIbBRP5eg=\n", "n4u2iQhCJoA=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f177 = StringFog.decrypt("r33/rVVNY0qSeuqkZlo=\n", "5hOLyCc+FyM=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f176 = StringFog.decrypt("xztePCIxhd36PEs1ESa0wus7XhU5MYXR4DBY\n", "jlUqWVBC8bQ=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f175 = StringFog.decrypt("2Lyrca6l\n", "itncENzBW10=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f174 = StringFog.decrypt("uhodm2+5Ml6pGw==\n", "6H9q+h3dVzo=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f173 = StringFog.decrypt("4LDlRfIKID/zsddS5QAxF9um5kHuCzc=\n", "stWSJIBuRVs=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f172 = StringFog.decrypt("qMHaqXJS6GCSyceufHDnfJfbyqlzdv4=\n", "/qi+zB0TjDA=\n");

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f171 = StringFog.decrypt("9eB6CbwLovLd\n", "uIUeYN1Ny54=\n");

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f170 = StringFog.decrypt("VgjLXRtqpw==\n", "AGGvOHQrw5s=\n");

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static final String f169 = StringFog.decrypt("uNWC1xgWnWCe0Q==\n", "6rD1tmpy2QE=\n");

    public C1(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public String mo10749() {
        return MobileAds.getLibraryVersion();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f203, new s1(this));
        map.put(f202, new t1(this));
        map.put(f201, new u1(this));
        map.put(f200, new v1(this));
        map.put(f199, new w1(this));
        map.put(f198, new x1(this));
        map.put(f197, new y1(this));
        map.put(f196, new z1(this));
        map.put(f195, new A1(this));
        map.put(f194, new o1(this));
        map.put(f193, new p1(this));
        map.put(f192, new q1(this));
        map.put(f191, new r1(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ff  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1850459313:
                b = !str.equals(f175) ? (byte) -1 : Ascii.SI;
                break;
            case -1836618638:
                if (str.equals(f190)) {
                    b = 0;
                    break;
                }
                break;
            case -1666698098:
                if (str.equals(f183)) {
                    b = 7;
                    break;
                }
                break;
            case -1401317165:
                if (str.equals(f181)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case -1338246468:
                if (str.equals(f178)) {
                    b = 9;
                    break;
                }
                break;
            case -1139615429:
                if (str.equals(f189)) {
                    b = 1;
                    break;
                }
                break;
            case -1115843213:
                if (str.equals(f184)) {
                    b = 6;
                    break;
                }
                break;
            case -650052115:
                if (str.equals(f172)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case -610771047:
                if (str.equals(f169)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case -609786639:
                if (str.equals(f174)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case -572702516:
                if (str.equals(f186)) {
                    b = 3;
                    break;
                }
                break;
            case -564429827:
                if (str.equals(f173)) {
                    b = 17;
                    break;
                }
                break;
            case -150968480:
                if (str.equals(f171)) {
                    b = 19;
                    break;
                }
                break;
            case 308060116:
                if (str.equals(f179)) {
                    b = 8;
                    break;
                }
                break;
            case 320151695:
                if (str.equals(f177)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case 871099991:
                if (str.equals(f182)) {
                    b = 10;
                    break;
                }
                break;
            case 957243679:
                if (str.equals(f180)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case 1228411167:
                if (str.equals(f176)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case 1379198624:
                if (str.equals(f187)) {
                    b = 4;
                    break;
                }
                break;
            case 1955530641:
                if (str.equals(f188)) {
                    b = 2;
                    break;
                }
                break;
            case 1955869213:
                if (str.equals(f185)) {
                    b = 5;
                    break;
                }
                break;
            case 2117435870:
                if (str.equals(f170)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return AdActivity.class;
            case 2:
                return AdInfo.class;
            case 3:
                return AdRequest.class;
            case 4:
                return AppOpenAdEventListener.class;
            case 5:
                return AdType.class;
            case 6:
                return ImpressionData.class;
            case 7:
                return MobileAds.class;
            case 8:
            case 9:
                return BannerAdView.class;
            case 10:
                return VideoController.class;
            case 11:
                return VideoEventListener.class;
            case 12:
                return BannerAdEventListener.class;
            case 13:
                return InterstitialAd.class;
            case 14:
                return InterstitialAdEventListener.class;
            case 15:
                return Reward.class;
            case 16:
                return RewardedAd.class;
            case 17:
                return RewardedAdEventListener.class;
            case 18:
                return VideoAdPlaybackListener.class;
            case 19:
                return MediaFile.class;
            case 20:
                return VideoAd.class;
            case 21:
                return RewardData.class;
            default:
                return null;
        }
    }
}
