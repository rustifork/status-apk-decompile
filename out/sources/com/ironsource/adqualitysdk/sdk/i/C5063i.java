package com.ironsource.adqualitysdk.sdk.i;

import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.qq.e.ads.ADActivity;
import com.qq.e.ads.DialogActivity;
import com.qq.e.ads.LandscapeADActivity;
import com.qq.e.ads.LiteAbstractAD;
import com.qq.e.ads.PortraitADActivity;
import com.qq.e.ads.RewardvideoLandscapeADActivity;
import com.qq.e.ads.RewardvideoPortraitADActivity;
import com.qq.e.ads.banner2.UnifiedBannerADListener;
import com.qq.e.ads.banner2.UnifiedBannerView;
import com.qq.e.ads.interstitial2.UnifiedInterstitialAD;
import com.qq.e.ads.interstitial2.UnifiedInterstitialADListener;
import com.qq.e.ads.rewardvideo.RewardVideoAD;
import com.qq.e.ads.rewardvideo.RewardVideoADListener;
import com.qq.e.comm.adevent.ADEvent;
import com.qq.e.comm.adevent.ADListener;
import com.qq.e.comm.constants.LoadAdParams;
import com.qq.e.comm.managers.GDTAdSdk;
import com.qq.e.comm.managers.status.APPStatus;
import com.qq.e.comm.managers.status.SDKStatus;
import com.qq.e.comm.pi.ACTD;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5063i extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f451 = StringFog.decrypt("DJzLl7BU3zk=\n", "S9if1tQHu1I=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f450 = StringFog.decrypt("ylEqKsM4vsn/bA==\n", "ixVrSbdRyKA=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f449 = StringFog.decrypt("V3x1Zt/NYCEacnw7gP0KBVdncT7HyDc=\n", "NBMYSK68TkQ=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f448 = StringFog.decrypt("RllzfLTaWTd2WWR5r8Q=\n", "AjASENu9GFQ=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f447 = StringFog.decrypt("w2NX04lp9EKObV6O1lyzRsxjXbybbLNRyXhD\n", "oAw6/fgY2ic=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f446 = StringFog.decrypt("mkk/SBAoG4GzaRVtAD8Th79cKA==\n", "1ihRLGNLevE=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f445 = StringFog.decrypt("ig10bRjuAp7HA30wR9NNlY0ReiIZ+m2/qAFtKh/2WII=\n", "6WIZQ2mfLPs=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f444 = StringFog.decrypt("KpMulYXXGNc7uB2Cg98Hyg6F\n", "evxc4fe2caM=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f443 = StringFog.decrypt("edkJ41+Bsbo01wC+AKDwrW7EBaRasdueecINu0eE5g==\n", "GrZkzS7wn98=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f442 = StringFog.decrypt("WUHpQDBFKbZvQfFtI087rGhF7kQDZR68f03oSDZY\n", "CySeIUIhX98=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f441 = StringFog.decrypt("c+LIRVTdm9A+7MEYC/7QwnH/wR1MyNDaXOzLD1bP1MV1zOEqRtjcw3n53A==\n", "EI2layWstbU=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f440 = StringFog.decrypt("ePNeoMNwfSBO80aR3mZ/O0v/XYD1VWg9Q+BAtcg=\n", "KpYpwbEUC0k=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f439 = StringFog.decrypt("d/GaXH7ngeM6/5MBIcTK8XXskwRm8srpRPGFBn33xvJV2rYRe//Z72Dn\n", "FJ73cg+Wr4Y=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f438 = StringFog.decrypt("1WBVfNnn4LLuellow/btj+lvUFv0\n", "gA48GrCChPs=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f437 = StringFog.decrypt("KqsqcXeaafoRsSZlbYtkxxakL1Zas2TAC6Atcmw=\n", "f8VDFx7/DbM=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f436 = StringFog.decrypt("Vrd+4sEuJ8Fgt2bC9w==\n", "BNIJg7NKcag=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f435 = StringFog.decrypt("9lKfo9y924PSZJKuzrnKiMU=\n", "txbTyq/Jvu0=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f434 = StringFog.decrypt("6EAGaRnJASjeQB5JL+E+Ms5AH20Z\n", "uiVxCGutV0E=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f433 = StringFog.decrypt("ef9dxvzrBdxH8VHR\n", "NZA8or2PVb0=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f432 = StringFog.decrypt("Zb4F84Xh4iRRvgLwntLvA0c=\n", "MNBsleyEhmY=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f431 = StringFog.decrypt("LK5f+VESCwMYrlj6SjYrDRCzQvpWEh0=\n", "ecA2nzh3b0E=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f430 = StringFog.decrypt("jqTeurQV1w==\n", "z+CbzNF7oxM=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f429 = StringFog.decrypt("qInIekV4zama\n", "6dmYKTEZudw=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f428 = StringFog.decrypt("r5Vl8g==\n", "7tYxtunaRBk=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f427 = StringFog.decrypt("Qhm9iDhmUkp8EaqZOEA=\n", "DnDJ7XkEIT4=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f426 = StringFog.decrypt("cTS654MHCkZVAg==\n", "MHD2jvBzbyg=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f425 = StringFog.decrypt("WalPfXr02hxzrVVdW9I=\n", "Psw7Oj6gm3g=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f424 = StringFog.decrypt("DthaAlhfz+o=\n", "ab0uQygvho4=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f423 = StringFog.decrypt("vCTXTvxCIiKSL8Vk\n", "20GjC4Q2UEM=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f422 = StringFog.decrypt("0fhkgi/u0XDS3HSEM+nV\n", "tp0Q0EqZsAI=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f421 = StringFog.decrypt("8NjrRqctq4bz2PtRui65\n", "l72fFMJayvQ=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f420 = StringFog.decrypt("svK8/nbKmrOm46HDcd+ThK3j\n", "1ZfItxi+/8E=\n");

    public C5063i(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        return SDKStatus.getIntegrationSDKVersion();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f425, new C5048c(this));
        map.put(f424, new C5051d(this));
        map.put(f423, new C5054e(this));
        map.put(f422, new C5057f(this));
        map.put(f421, new C5059g(this));
        map.put(f420, new C5061h(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0130  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1950656211:
                b = !str.equals(f446) ? (byte) -1 : (byte) 5;
                break;
            case -1537668511:
                if (str.equals(f438)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case -1192770783:
                if (str.equals(f442)) {
                    b = 9;
                    break;
                }
                break;
            case -1125491209:
                if (str.equals(f426)) {
                    b = Ascii.EM;
                    break;
                }
                break;
            case -1040623465:
                if (str.equals(f448)) {
                    b = 3;
                    break;
                }
                break;
            case -839956733:
                if (str.equals(f432)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case -570955421:
                if (str.equals(f434)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case -427681737:
                if (str.equals(f430)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case -358530385:
                if (str.equals(f433)) {
                    b = 17;
                    break;
                }
                break;
            case -311779863:
                if (str.equals(f441)) {
                    b = 10;
                    break;
                }
                break;
            case -301299368:
                if (str.equals(f435)) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case -287046183:
                if (str.equals(f440)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case -207731435:
                if (str.equals(f443)) {
                    b = 8;
                    break;
                }
                break;
            case 2003474:
                if (str.equals(f428)) {
                    b = Ascii.ETB;
                    break;
                }
                break;
            case 167349330:
                if (str.equals(f450)) {
                    b = 1;
                    break;
                }
                break;
            case 555831221:
                if (str.equals(f431)) {
                    b = 19;
                    break;
                }
                break;
            case 796884557:
                if (str.equals(f444)) {
                    b = 7;
                    break;
                }
                break;
            case 814717722:
                if (str.equals(f449)) {
                    b = 2;
                    break;
                }
                break;
            case 937653587:
                if (str.equals(f429)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case 1265986405:
                if (str.equals(f445)) {
                    b = 6;
                    break;
                }
                break;
            case 1305853839:
                if (str.equals(f436)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case 1336889139:
                if (str.equals(f427)) {
                    b = Ascii.CAN;
                    break;
                }
                break;
            case 1773421109:
                if (str.equals(f437)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case 1874129984:
                if (str.equals(f451)) {
                    b = 0;
                    break;
                }
                break;
            case 1958130193:
                if (str.equals(f439)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case 2111488863:
                if (str.equals(f447)) {
                    b = 4;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                return GDTAdSdk.class;
            case 1:
            case 2:
                return ADActivity.class;
            case 3:
            case 4:
                return DialogActivity.class;
            case 5:
            case 6:
                return LandscapeADActivity.class;
            case 7:
            case 8:
                return PortraitADActivity.class;
            case 9:
            case 10:
                return RewardvideoLandscapeADActivity.class;
            case 11:
            case 12:
                return RewardvideoPortraitADActivity.class;
            case 13:
                return UnifiedInterstitialAD.class;
            case 14:
                return UnifiedInterstitialADListener.class;
            case 15:
                return RewardVideoAD.class;
            case 16:
                return RewardVideoADListener.class;
            case 17:
                return LoadAdParams.class;
            case 18:
                return UnifiedBannerView.class;
            case 19:
                return UnifiedBannerADListener.class;
            case 20:
                return ADEvent.class;
            case 21:
                return APPStatus.class;
            case 22:
                return RewardVideoAD.ADListenerAdapter.class;
            case 23:
                return ACTD.class;
            case 24:
                return LiteAbstractAD.class;
            case 25:
                return ADListener.class;
            default:
                return null;
        }
    }
}
