package com.ironsource.adqualitysdk.sdk.i;

import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.unity3d.ads.AdFormat;
import com.unity3d.ads.IUnityAdsListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsBaseOptions;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.adplayer.FullScreenWebViewDisplay;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.mediation.IUnityAdsExtendedListener;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import com.unity3d.services.banners.BannerErrorCode;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerHide;
import com.unity3d.services.banners.BannerShow;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.BannerViewCache;
import com.unity3d.services.banners.IUnityBannerListener;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.banners.UnityBanners;
import com.unity3d.services.banners.api.Banner;
import com.unity3d.services.banners.api.BannerListener;
import com.unity3d.services.banners.configuration.BannersModuleConfiguration;
import com.unity3d.services.banners.properties.BannerProperties;
import com.unity3d.services.banners.view.BannerEvent;
import com.unity3d.services.banners.view.BannerPosition;
import com.unity3d.services.banners.view.BannerWebPlayerContainer;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.request.WebRequest;
import com.unity3d.services.core.request.WebRequestEvent;
import com.unity3d.services.core.webview.WebView;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.monetization.UnityMonetization;
import com.unity3d.services.monetization.placementcontent.ads.ShowAdListenerAdapter;
import com.unity3d.services.monetization.placementcontent.core.CustomEvent;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.HashMap;

/* JADX INFO: loaded from: classes13.dex */
public final class Y extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f386 = StringFog.decrypt("3p61gWtP8FLXj5anfGvrUs66sbI=\n", "ufvBwh49gjc=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f385 = StringFog.decrypt("Z9CCy894AopTx4X80nghiXTS\n", "BKLnqrsdVsg=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f384 = StringFog.decrypt("c9xo1FTZT3ZuzUvyQ/1Udnf4bOc=\n", "ALkclyGrPRM=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f383 = StringFog.decrypt("3z76W3q11Rnc\n", "uFuOHBvYsFA=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f382 = StringFog.decrypt("0JUOG8SklFr2lAkCw76URtmVCA==\n", "t/B6TqrN4CM=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f381 = StringFog.decrypt("2OJbYziVs3jq41x6P4+zZMXiXQ==\n", "q4cvNlb8xwE=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f380 = StringFog.decrypt("IeYbcIFYCZ469w9ek04QmSD3E3GSTw==\n", "U4N2H/c9XPA=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f379 = StringFog.decrypt("jAGuVku5FNWsAblPTKMUyYMAuA==\n", "7WXKAyXQYKw=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f378 = StringFog.decrypt("ICaPhpUJ6+4iNL6nlQXJxCY3nrafGcQ=\n", "R0P70fBrvYc=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f377 = StringFog.decrypt("hEudd8nu1+iSW4xT2Mnz6I1a\n", "4y7pIKyMhY0=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f376 = StringFog.decrypt("E0hVPWjzLvkZSE8ZTfY=\n", "dC0hbQSSTZw=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f375 = StringFog.decrypt("NP96Jk3CmLch1mcXWMmYtyE=\n", "U5oOZCys9tI=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f374 = StringFog.decrypt("Qt2nIKUpAVZD9LoRsCIBVkM=\n", "MbjTYsRHbzM=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f373 = StringFog.decrypt("w6WNOvHf/qzDpY068d/+rA==\n", "lsvkToiemt8=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f372 = StringFog.decrypt("BJAAPtpm9QwYqwcj117QGyKyADnXQv8aIw==\n", "Uf5pSqMnkX8=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f371 = StringFog.decrypt("U2MZd4QpcE1PWB5qiRFVWnVICHeYBnBbYkEZcIkNelt0\n", "Bg1wA/1oFD4=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f370 = StringFog.decrypt("Ifnj44P/sVgj8ujBk9uiagTn\n", "dJeKl/q+1Ss=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f369 = StringFog.decrypt("eWXRX5v3DDtaZvZK\n", "LSeGOvmhZV4=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f368 = StringFog.decrypt("SqQKges0F/1utS2l6ysW\n", "HcFo045FYpg=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f367 = StringFog.decrypt("wmBpHfhtfD3jYGU/0ml/HfJqeTI=\n", "lQULS5EIC3g=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f366 = StringFog.decrypt("p/U3dYPaEUCX7zd7m+MXQZw=\n", "8pteAfqXfi4=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f365 = StringFog.decrypt("dpXsSCFsTGxWieZRBXpBYUSN91oS\n", "Jf2DP2AIAAU=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f364 = StringFog.decrypt("WDawKtjhgNB+Lbc=\n", "G0PDXreMxaY=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f363 = StringFog.decrypt("Pt++V/cSyMQazg==\n", "abrcBZJjvaE=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f362 = StringFog.decrypt("BV7AMammz9AHVcsTuYLc\n", "UDCpRdDnq6M=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f361 = StringFog.decrypt("QHsJasoMI7F1dipt1wE=\n", "AR9cBKN4YtI=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f360 = StringFog.decrypt("R8aG+nys\n", "BafolBne6TA=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f359 = StringFog.decrypt("hAZU7Bm05yq/DU/r\n", "0Wg9mGD2hkQ=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f358 = StringFog.decrypt("98sXDYJaOgDMwAwqkmI+\n", "oqV+efsYW24=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f357 = StringFog.decrypt("aPcaJP5n1TtF4Q==\n", "KpZ0SpsVhlM=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f356 = StringFog.decrypt("l2yldqyHpSixaA==\n", "1Q3LGMn17UE=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f355 = StringFog.decrypt("XeVaQn1UDcR66kA=\n", "H4Q0LBgmSLI=\n");

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f354 = StringFog.decrypt("ei7GY8ewgl5LO81jx7A=\n", "OE+oDaLCzjc=\n");

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f353 = StringFog.decrypt("aAKWlnsf7B9FB42Uey7wPEwKn41sDOs7RQ0=\n", "KmP4+B5tn1I=\n");

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static final String f352 = StringFog.decrypt("f46nATwXce9Sn6wdLQxE7g==\n", "Pe/Jb1llIZ0=\n");

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static final String f351 = StringFog.decrypt("fWshoDeuBrBMYzunPbI=\n", "PwpPzlLcVt8=\n");

    /* JADX INFO: renamed from: ᕄ, reason: contains not printable characters */
    public static final String f350 = StringFog.decrypt("hpXdhScOTsSmpN+KOxlr4quax4orEnzT\n", "xPSz60J8GaE=\n");

    /* JADX INFO: renamed from: ᕃ, reason: contains not printable characters */
    public static final String f349 = StringFog.decrypt("5oq0fFOxSBvWhKhRWado\n", "pOvaEjbDDWk=\n");

    /* JADX INFO: renamed from: ᕂ, reason: contains not printable characters */
    public static final String f348 = StringFog.decrypt("OiyuV4nMwKEKIrJwgtjq\n", "eE3AOey+hdM=\n");

    /* JADX INFO: renamed from: ᔽ, reason: contains not printable characters */
    public static final String f347 = StringFog.decrypt("GEPBsfQKgPg/VQ==\n", "WiKv35F41pE=\n");

    /* JADX INFO: renamed from: ᔺ, reason: contains not printable characters */
    public static final String f346 = StringFog.decrypt("aHfx3f2y4mdyK/jd+7n5ZWJ7+YCmvup9ZX3ugKae6n1lfe6l4bn8\n", "Cxic84jcixM=\n");

    /* JADX INFO: renamed from: ᔹ, reason: contains not printable characters */
    public static final String f345 = StringFog.decrypt("3YnGCDkpJSz6n+cKOA==\n", "n+ioZlxbc0U=\n");

    /* JADX INFO: renamed from: ᔲ, reason: contains not printable characters */
    public static final String f344 = StringFog.decrypt("NIDbjhgF014u3NKOHg7IXD6M09NDCdtEOYrE00Md008gwfTBAwXfWAGG09c=\n", "V++2oG1ruio=\n");

    /* JADX INFO: renamed from: ᔱ, reason: contains not printable characters */
    public static final String f343 = StringFog.decrypt("ykotMW3UvCbtXAA+a86P\n", "iCtDXwim6k8=\n");

    /* JADX INFO: renamed from: ᓮ, reason: contains not printable characters */
    public static final String f342 = StringFog.decrypt("k1ginwGY25u0YymEOYjqjr9jKYQ=\n", "2g1M9nXhmfo=\n");

    /* JADX INFO: renamed from: ᐱ, reason: contains not printable characters */
    public static final String f341 = StringFog.decrypt("awFmp0NICQFMF0GFT0krDUcFeg==\n", "KWAIySY6X2g=\n");

    /* JADX INFO: renamed from: Ꮭ, reason: contains not printable characters */
    public static final String f340 = StringFog.decrypt("5d40z/1EDqrCyBbI60I9rcLN\n", "p79aoZg2WMM=\n");

    /* JADX INFO: renamed from: Ꮧ, reason: contains not printable characters */
    public static final String f339 = StringFog.decrypt("Q7+nhzI29xBgpJyOIwPsEHKOopgxOeQM\n", "BcrL60FVhXU=\n");

    /* JADX INFO: renamed from: პ, reason: contains not printable characters */
    public static final String f338 = StringFog.decrypt("oyjW7toxY3S5dN/uzjt5LqEjy6zOJm9y7gHOrMMMaXKlItWXyj1caaUw/6ncL2ZhuQ==\n", "wEe7wK9fCgA=\n");

    /* JADX INFO: renamed from: ე, reason: contains not printable characters */
    public static final String f337 = StringFog.decrypt("M+h25QWupXc=\n", "cow5h2/LxgM=\n");

    /* JADX INFO: renamed from: ງ, reason: contains not printable characters */
    public static final String f336 = StringFog.decrypt("VYBi98rNh4dhgmr2xtaGpHq5Y+fzzYa2VYpW6cTdhrM=\n", "FO4GhaWk48E=\n");

    /* JADX INFO: renamed from: อ, reason: contains not printable characters */
    public static final String f335 = StringFog.decrypt("+eB5WPnP/vvg4XFIz/7u4cPgYw==\n", "rI4QLICOmog=\n");

    /* JADX INFO: renamed from: ม, reason: contains not printable characters */
    public static final String f334 = StringFog.decrypt("v9YYqKHEGNeo2QK5l/UIzYXWAg==\n", "6rhx3NiFfKQ=\n");

    /* JADX INFO: renamed from: น, reason: contains not printable characters */
    public static final String f333 = StringFog.decrypt("jtJfgw91Lkw=\n", "z7YZ7H0YTzg=\n");

    /* JADX INFO: renamed from: ต, reason: contains not printable characters */
    public static final String f332 = StringFog.decrypt("iI6YHqPx/WCkkpQJuezIYQ==\n", "y+Lxe82FrRI=\n");

    /* JADX INFO: renamed from: ฑ, reason: contains not printable characters */
    public static final String f331 = StringFog.decrypt("qBpe64r2XbeFEHr6gfda\n", "7HM/jOSZLsM=\n");

    /* JADX INFO: renamed from: ঢ়, reason: contains not printable characters */
    public static final String f330 = StringFog.decrypt("pIfTuW73hb+egdW/bcKtqJm307Vo\n", "7dK90BqOxNs=\n");

    /* JADX INFO: renamed from: ষ, reason: contains not printable characters */
    public static final String f329 = StringFog.decrypt("Qy25D3ZDtdJQPaMpckqTxA==\n", "JEjNQAYz2qA=\n");

    /* JADX INFO: renamed from: ঘ, reason: contains not printable characters */
    public static final String f328 = StringFog.decrypt("JgO0DoCVDIcsA64qpZApkC4LgTqjlgWHIhI=\n", "QWbAXuz0b+I=\n");

    /* JADX INFO: renamed from: খ, reason: contains not printable characters */
    public static final String f327 = StringFog.decrypt("q0soTgRJYAq8WjVtBVs=\n", "zC5cAmsoBEU=\n");

    /* JADX INFO: renamed from: এ, reason: contains not printable characters */
    public static final String f326 = StringFog.decrypt("8Yk8n2wMjA==\n", "luxI2w147TY=\n");

    /* JADX INFO: renamed from: ऱ, reason: contains not printable characters */
    public static final String f325 = StringFog.decrypt("lwZ2stz5j+uUJXCa0NeGy5UNdqXP+5rHghdrkM4=\n", "8GMC9b2U6qI=\n");

    /* JADX INFO: renamed from: ܟ, reason: contains not printable characters */
    public static final String f324 = StringFog.decrypt("F7P5kHKbSLQds+O0V55tox+7yal/nUW+A6Lko1uMTr8E\n", "cNaNwB76K9E=\n");

    /* JADX INFO: renamed from: ܘ, reason: contains not printable characters */
    public static final String f323 = StringFog.decrypt("udWmsCgH9yi55LOELw==\n", "3rDS41x1nkY=\n");

    /* JADX INFO: renamed from: ے, reason: contains not printable characters */
    public static final String f322 = StringFog.decrypt("VkHKJgh4w61YStkmFXLFqA==\n", "MSS+cnoZoMY=\n");

    public Y(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        String version = UnityAds.getVersion();
        if (version != null) {
            return version.split(StringFog.decrypt("bw==\n", "QokX6OyA8A8=\n"))[0];
        }
        return null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f386, new K(this));
        map.put(f385, new N(this));
        map.put(f384, new O(this));
        map.put(f383, new P(this));
        map.put(f382, new Q(this));
        map.put(f381, new S(this));
        map.put(f379, new T(this));
        map.put(f380, new U(this));
        map.put(f378, new V(this));
        map.put(f377, new A(this));
        map.put(f376, new B(this));
        map.put(f375, new C(this));
        map.put(f374, new D(this));
        map.put(f329, new E(this));
        map.put(f328, new F(this));
        map.put(f327, new G(this));
        map.put(f326, new H(this));
        map.put(f325, new I(this));
        map.put(f324, new J(this));
        map.put(f323, new L(this));
        map.put(f322, new M(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0208  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -2043984616:
                b = !str.equals(f350) ? (byte) -1 : Ascii.ETB;
                break;
            case -2015334886:
                if (str.equals(f333)) {
                    b = 40;
                    break;
                }
                break;
            case -1797664962:
                if (str.equals(f366)) {
                    b = 7;
                    break;
                }
                break;
            case -1769924254:
                if (str.equals(f337)) {
                    b = 36;
                    break;
                }
                break;
            case -1719935914:
                if (str.equals(f345)) {
                    b = 32;
                    break;
                }
                break;
            case -1673897431:
                if (str.equals(f349)) {
                    b = Ascii.CAN;
                    break;
                }
                break;
            case -1673719574:
                if (str.equals(f348)) {
                    b = Ascii.EM;
                    break;
                }
                break;
            case -1627944928:
                if (str.equals(f354)) {
                    b = 19;
                    break;
                }
                break;
            case -1543737546:
                if (str.equals(f373)) {
                    b = 0;
                    break;
                }
                break;
            case -1347165098:
                if (str.equals(f369)) {
                    b = 4;
                    break;
                }
                break;
            case -1258512514:
                if (str.equals(f332)) {
                    b = 41;
                    break;
                }
                break;
            case -1251710408:
                if (str.equals(f344)) {
                    b = 33;
                    break;
                }
                break;
            case -858834302:
                if (str.equals(f358)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case -800280637:
                if (str.equals(f353)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case -618035586:
                if (str.equals(f362)) {
                    b = 10;
                    break;
                }
                break;
            case -598903877:
                if (str.equals(f365)) {
                    b = 8;
                    break;
                }
                break;
            case -553681069:
                if (str.equals(f336)) {
                    b = 37;
                    break;
                }
                break;
            case -327500225:
                if (str.equals(f367)) {
                    b = 6;
                    break;
                }
                break;
            case -324825325:
                if (str.equals(f331)) {
                    b = 42;
                    break;
                }
                break;
            case -324012869:
                if (str.equals(f363)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case -262912338:
                if (str.equals(f355)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case -249507173:
                if (str.equals(f338)) {
                    b = 35;
                    break;
                }
                break;
            case -133620343:
                if (str.equals(f364)) {
                    b = 9;
                    break;
                }
                break;
            case -30759555:
                if (str.equals(f372)) {
                    b = 1;
                    break;
                }
                break;
            case 29694293:
                if (str.equals(f330)) {
                    b = 43;
                    break;
                }
                break;
            case 67119908:
                if (str.equals(f339)) {
                    b = 34;
                    break;
                }
                break;
            case 252148886:
                if (str.equals(f361)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case 539301490:
                if (str.equals(f334)) {
                    b = 39;
                    break;
                }
                break;
            case 626721475:
                if (str.equals(f370)) {
                    b = 3;
                    break;
                }
                break;
            case 692588017:
                if (str.equals(f343)) {
                    b = Ascii.FS;
                    break;
                }
                break;
            case 819533772:
                if (str.equals(f342)) {
                    b = Ascii.GS;
                    break;
                }
                break;
            case 961427118:
                if (str.equals(f356)) {
                    b = 17;
                    break;
                }
                break;
            case 961754217:
                if (str.equals(f357)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case 961844241:
                if (str.equals(f347)) {
                    b = Ascii.SUB;
                    break;
                }
                break;
            case 1067215379:
                if (str.equals(f346)) {
                    b = Ascii.ESC;
                    break;
                }
                break;
            case 1246120607:
                if (str.equals(f368)) {
                    b = 5;
                    break;
                }
                break;
            case 1326268204:
                if (str.equals(f341)) {
                    b = Ascii.RS;
                    break;
                }
                break;
            case 1374920114:
                if (str.equals(f359)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case 1407526303:
                if (str.equals(f352)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case 1646468069:
                if (str.equals(f340)) {
                    b = Ascii.US;
                    break;
                }
                break;
            case 1658279126:
                if (str.equals(f371)) {
                    b = 2;
                    break;
                }
                break;
            case 1982491468:
                if (str.equals(f360)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case 2020034237:
                if (str.equals(f335)) {
                    b = 38;
                    break;
                }
                break;
            case 2068667541:
                if (str.equals(f351)) {
                    b = Ascii.SYN;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                return UnityAds.class;
            case 1:
                return IUnityAdsListener.class;
            case 2:
                return IUnityAdsExtendedListener.class;
            case 3:
                return WebViewApp.class;
            case 4:
                return W.class;
            case 5:
                return WebRequestEvent.class;
            case 6:
                return WebViewEventCategory.class;
            case 7:
                return UnityMonetization.class;
            case 8:
                return ShowAdListenerAdapter.class;
            case 9:
                return CustomEvent.class;
            case 10:
                return WebView.class;
            case 11:
                return WebRequest.class;
            case 12:
                return AdUnitActivity.class;
            case 13:
                return Banner.class;
            case 14:
                return UnityBanners.class;
            case 15:
                return UnityBannerSize.class;
            case 16:
                return BannerShow.class;
            case 17:
                return BannerHide.class;
            case 18:
                return BannerEvent.class;
            case 19:
                return BannerListener.class;
            case 20:
                return BannersModuleConfiguration.class;
            case 21:
                return BannerProperties.class;
            case 22:
                return BannerPosition.class;
            case 23:
                return BannerWebPlayerContainer.class;
            case 24:
                return BannerErrorCode.class;
            case 25:
                return BannerErrorInfo.class;
            case 26:
            case 27:
                return BannerView.class;
            case 28:
                return BannerViewCache.class;
            case 29:
                return IUnityBannerListener.class;
            case 30:
                return BannerView.IListener.class;
            case 31:
                return BannerView.Listener.class;
            case 32:
            case 33:
                return com.unity3d.services.banners.view.BannerView.class;
            case 34:
            case 35:
                return FullScreenWebViewDisplay.class;
            case 36:
                return AdObject.class;
            case 37:
                return AndroidFullscreenWebViewAdPlayer.class;
            case 38:
                return UnityAdsLoadOptions.class;
            case 39:
                return UnityAdsBaseOptions.class;
            case 40:
                return AdFormat.class;
            case 41:
                return ClientProperties.class;
            case 42:
                return DiagnosticEventRequestOuterClass.DiagnosticEvent.class;
            case 43:
                return IUnityAdsShowListener.class;
            default:
                return null;
        }
    }
}
