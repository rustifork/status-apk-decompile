package com.ironsource.adqualitysdk.sdk.i;

import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.vungle.ads.BannerAd;
import com.vungle.ads.BannerAdListener;
import com.vungle.ads.BannerAdSize;
import com.vungle.ads.BannerView;
import com.vungle.ads.BaseAd;
import com.vungle.ads.BaseAdListener;
import com.vungle.ads.BaseFullscreenAd;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.FullscreenAd;
import com.vungle.ads.FullscreenAdListener;
import com.vungle.ads.InterstitialAd;
import com.vungle.ads.InterstitialAdListener;
import com.vungle.ads.RewardedAd;
import com.vungle.ads.RewardedAdListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.embeddedbrowser.EmbeddedBrowserActivity;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.AppNode;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.ui.AdActivity;
import com.vungle.ads.internal.ui.VungleActivity;
import com.vungle.ads.internal.ui.VungleWebClient;
import java.util.HashMap;

/* JADX INFO: loaded from: classes13.dex */
public final class G0 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f247 = StringFog.decrypt("wQh+4MKscpf0FQ==\n", "gGw/g7bFBP4=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f246 = StringFog.decrypt("7ZGVuc0kSGTim9b23yIIauCKneXVMEot+5fW1t8QRXfniJHjwg==\n", "jv74l7tRJgM=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f245 = StringFog.decrypt("13o8OWQL8g==\n", "lh59Shduhv4=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f244 = StringFog.decrypt("wrRAV34Hvo3ivA==\n", "g9AJOQpizOM=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f243 = StringFog.decrypt("U1yvo/wVfEp2\n", "Ejj/woV5Eys=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f242 = StringFog.decrypt("ILssTQSZvw==\n", "YctcA2v92mY=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f241 = StringFog.decrypt("0qr9xdioPJQ=\n", "kMuTq73affA=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f240 = StringFog.decrypt("ExdRI3xGvoEdH0w5fFqalw==\n", "UXY/TRk0/+U=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f239 = StringFog.decrypt("MsWJX5VKyNAjzZ1U\n", "cKTnMfA4ibQ=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f238 = StringFog.decrypt("a/GqdKYDGyxM5w==\n", "KZDEGsNxTUU=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f237 = StringFog.decrypt("v/Is54iyhzCw+G+omrTHFb3zL6yMkYAyqw==\n", "3J1Byf7H6Vc=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f236 = StringFog.decrypt("fTGqPtsC\n", "P1DZW5pmLIQ=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f235 = StringFog.decrypt("v6sqAEUqa1WOvjwLYTw=\n", "/cpZZQROJzw=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f234 = StringFog.decrypt("mKC7A5WkYwGporoDtr9OCQ==\n", "2sHIZtPRD20=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f233 = StringFog.decrypt("oBXH3FokI12GJsHEUyQiVI4RysA=\n", "43SktD9FQTE=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f232 = StringFog.decrypt("K+5HEjkCwWgs8UoALgPWTQ33TAE0Et0=\n", "boMld11mpAw=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f231 = StringFog.decrypt("kN6MSE8EeZKf1M8HXQI5nJ3FhBRXEHvbltyDA10VcpGRw44RShRl27bcgwNdFXKRscOOEUoUZbSQ\nxYgQUAVu\n", "87HhZjlxF/U=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f230 = StringFog.decrypt("di8763ZCxLFVNBbj\n", "MFpXhwUhttQ=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f229 = StringFog.decrypt("wPmVz6u2lFLj4rjHlLyVQ+PinNE=\n", "hoz5o9jV5jc=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f228 = StringFog.decrypt("V3Nafkd4PrJqdE93dG8=\n", "Hh0uGzULSts=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f227 = StringFog.decrypt("GaDPSqovH70kp9pDmTgnvSO63kG9Lg==\n", "UM67L9hca9Q=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f226 = StringFog.decrypt("Pod01sLnqOoAsFvr48U=\n", "c9U1n4a32o8=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f225 = StringFog.decrypt("O/17yLGJS70f\n", "a5Eaq9TkLtM=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f224 = StringFog.decrypt("Y9Sgz+Pt3Elw1Q==\n", "MbHXrpGJuS0=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f223 = StringFog.decrypt("/x5eZaHAf9PsH2VtoNB/2cgJ\n", "rXspBNOkGrc=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f222 = StringFog.decrypt("gwKluMGBOhmhHr222Z0=\n", "1XfL363ke3o=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f221 = StringFog.decrypt("w5n56ER7TdnMk7qnVn0N186C8bRcb0+Q1Z+6kEdgRNLFt/eyW3hKytk=\n", "oPaUxjIOI74=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f220 = StringFog.decrypt("RLStap+XB+Rh\n", "EsHDDfPyRoA=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f219 = StringFog.decrypt("3hx+Btm610jhKnwI0LHi\n", "iGkQYbXfljg=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f218 = StringFog.decrypt("jrXwh5wdmjy6g/KJlRa5\n", "2MCe4PB4zVk=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f217 = StringFog.decrypt("JRvNR/49kgs2\n", "Qn65Bppo/GI=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f216 = StringFog.decrypt("mBlNYZIKNPw=\n", "/3w5IOJ6fZg=\n");

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f215 = StringFog.decrypt("vwSjy3U25Z+5A7vtRjD9lrkCsuVxO/mvqg0=\n", "2GHXiBRVjfo=\n");

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f214 = StringFog.decrypt("m/+zkwGRt/mV/ak=\n", "/JrH0GD8x5g=\n");

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static final String f213 = StringFog.decrypt("48xUmNo0y/PpzE68/zE=\n", "hKkgyLZVqJY=\n");

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static final String f212 = StringFog.decrypt("g/3pZBc7wBeF7PhjFyLEEor/7g==\n", "5JidMHJWsHs=\n");

    /* JADX INFO: renamed from: ᕄ, reason: contains not printable characters */
    public static final String f211 = StringFog.decrypt("JDKEp2KhkhwoJYCrcaWP\n", "TUHWwhXA4Hg=\n");

    public G0(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        try {
            return mo10756().split(StringFog.decrypt("Sw==\n", "ZkZ8/5VNuec=\n"))[0];
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f217, new C5097z0(this));
        map.put(f216, new A0(this));
        map.put(f215, new B0(this));
        map.put(f214, new C0(this));
        map.put(f213, new D0(this));
        map.put(f212, new E0(this));
        map.put(f211, new F0(this));
        return map;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String mo10756() {
        try {
            C0692 c0692 = C0904.m11061().f2481;
            String strDecrypt = StringFog.decrypt("BewbP8zSUvdw7BtKupI=\n", "W7B/ZJC2fKo=\n");
            c0692.getClass();
            return C0692.m10983((Object) null, BuildConfig.class, strDecrypt);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0160  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1836618638:
                b = !str.equals(f247) ? (byte) -1 : (byte) 0;
                break;
            case -1791176561:
                if (str.equals(f241)) {
                    b = 6;
                    break;
                }
                break;
            case -1560947009:
                if (str.equals(f237)) {
                    b = 10;
                    break;
                }
                break;
            case -1494265129:
                if (str.equals(f221)) {
                    b = Ascii.SUB;
                    break;
                }
                break;
            case -1435839138:
                if (str.equals(f230)) {
                    b = 17;
                    break;
                }
                break;
            case -1179107681:
                if (str.equals(f220)) {
                    b = Ascii.ESC;
                    break;
                }
                break;
            case -609786639:
                if (str.equals(f224)) {
                    b = Ascii.ETB;
                    break;
                }
                break;
            case -498709917:
                if (str.equals(f227)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case -498060603:
                if (str.equals(f225)) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case -486531311:
                if (str.equals(f226)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case -393802555:
                if (str.equals(f223)) {
                    b = Ascii.CAN;
                    break;
                }
                break;
            case -43797322:
                if (str.equals(f233)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case 307971376:
                if (str.equals(f239)) {
                    b = 8;
                    break;
                }
                break;
            case 320151695:
                if (str.equals(f228)) {
                    b = 19;
                    break;
                }
                break;
            case 324239304:
                if (str.equals(f235)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case 389759008:
                if (str.equals(f244)) {
                    b = 3;
                    break;
                }
                break;
            case 484680813:
                if (str.equals(f245)) {
                    b = 2;
                    break;
                }
                break;
            case 870529955:
                if (str.equals(f242)) {
                    b = 5;
                    break;
                }
                break;
            case 877570637:
                if (str.equals(f232)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case 961844241:
                if (str.equals(f238)) {
                    b = 9;
                    break;
                }
                break;
            case 989853769:
                if (str.equals(f246)) {
                    b = 1;
                    break;
                }
                break;
            case 1205766784:
                if (str.equals(f222)) {
                    b = Ascii.EM;
                    break;
                }
                break;
            case 1208038126:
                if (str.equals(f218)) {
                    b = Ascii.GS;
                    break;
                }
                break;
            case 1442693170:
                if (str.equals(f229)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case 1505622627:
                if (str.equals(f240)) {
                    b = 7;
                    break;
                }
                break;
            case 1560492986:
                if (str.equals(f231)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case 1839869899:
                if (str.equals(f243)) {
                    b = 4;
                    break;
                }
                break;
            case 1853648591:
                if (str.equals(f234)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case 1930966324:
                if (str.equals(f219)) {
                    b = Ascii.FS;
                    break;
                }
                break;
            case 1982630644:
                if (str.equals(f236)) {
                    b = Ascii.VT;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return AdActivity.class;
            case 2:
                return AdAsset.class;
            case 3:
                return AdInternal.class;
            case 4:
                return AdPayload.class;
            case 5:
                return AppNode.class;
            case 6:
                return BannerAd.class;
            case 7:
                return BannerAdListener.class;
            case 8:
                return BannerAdSize.class;
            case 9:
            case 10:
                return BannerView.class;
            case 11:
                return BaseAd.class;
            case 12:
                return BaseAdListener.class;
            case 13:
                return BaseFullscreenAd.class;
            case 14:
                return AdPayload.CacheableReplacement.class;
            case 15:
            case 16:
                return EmbeddedBrowserActivity.class;
            case 17:
                return FullscreenAd.class;
            case 18:
                return FullscreenAdListener.class;
            case 19:
                return InterstitialAd.class;
            case 20:
                return InterstitialAdListener.class;
            case 21:
                return MRAIDPresenter.class;
            case 22:
                return Placement.class;
            case 23:
                return RewardedAd.class;
            case 24:
                return RewardedAdListener.class;
            case 25:
            case 26:
                return VungleActivity.class;
            case 27:
                return VungleAds.class;
            case 28:
                return VungleApiClient.class;
            case 29:
                return VungleWebClient.class;
            default:
                return null;
        }
    }
}
