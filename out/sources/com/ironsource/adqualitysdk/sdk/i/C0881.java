package com.ironsource.adqualitysdk.sdk.i;

import com.facebook.imagepipeline.transcoder.JpegTranscoderUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.mbridge.msdk.newreward.player.BaseActivity;
import com.mbridge.msdk.newreward.player.MBRewardVideoActivity;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.MIntegralSDK;
import com.mintegral.msdk.activity.DomainMTGCommonActivity;
import com.mintegral.msdk.activity.MTGCommonActivity;
import com.mintegral.msdk.appwall.BottomRefreshListView;
import com.mintegral.msdk.appwall.MintegralAdActivity;
import com.mintegral.msdk.appwall.ShuffleFragment;
import com.mintegral.msdk.appwall.TabListFragment;
import com.mintegral.msdk.appwall.WallFragment;
import com.mintegral.msdk.appwall.report.eventcache.ImpressionCampaignExModel;
import com.mintegral.msdk.appwall.service.WallService;
import com.mintegral.msdk.appwall.view.WallViewPager;
import com.mintegral.msdk.appwall.viewpager.indicater.TabPageIndicator;
import com.mintegral.msdk.appwallex.TabListView;
import com.mintegral.msdk.appwallex.WallView;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mintegral.msdk.base.fragment.BaseFragment;
import com.mintegral.msdk.base.webview.BrowserView;
import com.mintegral.msdk.base.webview.WebViewFragment;
import com.mintegral.msdk.click.AppReceiver;
import com.mintegral.msdk.click.CommonJumpLoader;
import com.mintegral.msdk.interstitial.jscommon.interstitial;
import com.mintegral.msdk.interstitial.view.MTGInterstitialActivity;
import com.mintegral.msdk.interstitialvideo.out.InterstitialVideoListener;
import com.mintegral.msdk.interstitialvideo.out.MTGBidInterstitialVideoHandler;
import com.mintegral.msdk.interstitialvideo.out.MTGInterstitialVideoHandler;
import com.mintegral.msdk.mtgbanner.view.MTGBannerWebView;
import com.mintegral.msdk.mtgbid.out.BidManager;
import com.mintegral.msdk.mtgbid.out.BidResponsed;
import com.mintegral.msdk.mtgjscommon.authority.activity.MTGAuthorityActivity;
import com.mintegral.msdk.mtgjscommon.base.BaseWebView;
import com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView;
import com.mintegral.msdk.out.AppWallTrackingListener;
import com.mintegral.msdk.out.BannerAdListener;
import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.out.IDownloadListener;
import com.mintegral.msdk.out.InterstitialListener;
import com.mintegral.msdk.out.LoadingActivity;
import com.mintegral.msdk.out.MIntegralSDKFactory;
import com.mintegral.msdk.out.MTGBannerView;
import com.mintegral.msdk.out.MTGBidRewardVideoHandler;
import com.mintegral.msdk.out.MTGConfiguration;
import com.mintegral.msdk.out.MTGInterstitialHandler;
import com.mintegral.msdk.out.MTGOfferWallHandler;
import com.mintegral.msdk.out.MTGRewardVideoHandler;
import com.mintegral.msdk.out.MtgBidCommonHandler;
import com.mintegral.msdk.out.MtgWallHandler;
import com.mintegral.msdk.out.NativeListener;
import com.mintegral.msdk.out.OnMTGMediaViewListener;
import com.mintegral.msdk.out.RewardVideoListener;
import com.mintegral.msdk.reward.player.MTGRewardVideoActivity;
import com.mintegral.msdk.rover.RoverCampaignUnit;
import com.mintegral.msdk.shell.MTGActivity;
import com.mintegral.msdk.video.js.activity.AbstractActivity;
import com.mintegral.msdk.video.js.activity.AbstractJSActivity;
import com.mintegral.msdk.video.js.activity.VideoWebViewActivity;
import com.mintegral.msdk.video.module.MintegralBaseView;
import com.mintegral.msdk.video.module.MintegralClickCTAView;
import com.mintegral.msdk.video.module.MintegralClickMiniCardView;
import com.mintegral.msdk.video.module.MintegralContainerView;
import com.mintegral.msdk.video.module.MintegralH5EndCardView;
import com.mintegral.msdk.video.module.MintegralLandingPageView;
import com.mintegral.msdk.video.module.MintegralNativeEndCardView;
import com.mintegral.msdk.video.module.MintegralPlayableView;
import com.mintegral.msdk.video.module.MintegralVastEndCardView;
import com.mintegral.msdk.video.module.MintegralVideoView;
import com.mintegral.msdk.videocommon.dialog.MTGAlertDialog;
import com.mintegral.msdk.videocommon.listener.InterVideoOutListener;
import com.mintegral.msdk.widget.MTGImageView;
import java.util.HashMap;
import kotlin.io.encoding.Base64;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᓵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0881 extends AbstractC1357 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f2441 = StringFog.decrypt("04NY6VzM/uLdgULvRQ==\n", "tOYsqj2hjoM=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f2440 = StringFog.decrypt("uzVlpUxULEA=\n", "3FAR5CgiZSQ=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f2439 = StringFog.decrypt("Bz7cSyeRwNgtH+lpPJbJ3w==\n", "SmqbCEj/prE=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f2438 = StringFog.decrypt("E2aKaJD3ZNY6ZKRekO9Exypbu1OB+Q==\n", "XjLNOvWABaQ=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f2437 = StringFog.decrypt("glEmkht6L/CmcRg=\n", "zwVh03gORoY=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f2436 = StringFog.decrypt("S/tH0DmnYpFo7mPnP7xmin8=\n", "Bq8Ak1bKD/4=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f2435 = StringFog.decrypt("JDNiFetwI48bDlEt32c/iR8OUS0=\n", "aWclVJ4ES+A=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f2434 = StringFog.decrypt("3m87MbYeWaXgTxUMsQtQn/JVGBS9GA==\n", "kzt8eNhqPNc=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f2433 = StringFog.decrypt("q0VD689Zw/eVZW3WyEzK0491Yc3pTMjhinR2\n", "5hEEoqEtpoU=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f2432 = StringFog.decrypt("HHum5ltwvQA1eYjQW2iUEz9LjdFM\n", "US/htD4H3HI=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f2431 = StringFog.decrypt("atO8yhFDlO9T4on7DE6p6EbrreEcQrLJRumf5B1V\n", "J4f7iHgn3YE=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f2430 = StringFog.decrypt("UoX5qdsWfC1osMyP5BtKLXCZ34XWHks6\n", "H9G+67JyLkg=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f2429 = StringFog.decrypt("saeJLo1yuiKOpacJmw==\n", "/PPObOwc1Ec=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f2428 = StringFog.decrypt("irSsQ/Z3qruMvLMM9zCpvI2w7wLuauqCvZyDDPVwob2/sqQa\n", "6dvBbZsexM8=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f2427 = StringFog.decrypt("XwUW9H7s3a9gBjTUSevWvQ==\n", "ElFRth+Cs8o=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f2426 = StringFog.decrypt("H8rHZqC16o4ZwtgpofLpiRjOhCW5u+abEsvPOuOq7Z8Li+ccip7llBLA2B+ovtKTGdI=\n", "fKWqSM3chPo=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f2425 = StringFog.decrypt("qbWSEzhD8wKTsZAL\n", "/tT+f34xkmU=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f2424 = StringFog.decrypt("kl5xVh/361eUVm4ZHrDoUJVaMhkC7vJCnV0yLxPy6WWDUHsVF/Dx\n", "8TEceHKehSM=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f2423 = StringFog.decrypt("mLYbU2XJ4qmrpwhvbcvpsbC1H2FqwPw=\n", "2cZrBASljv0=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f2422 = StringFog.decrypt("2lYE6KR5nCf8VgHJqGSc\n", "jjdmpM0K6GE=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f2421 = StringFog.decrypt("Kq1nUjE5MVwLpHVZMjsg\n", "ecUSNFdVVBo=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f2420 = StringFog.decrypt("K72qgeSvcgYPoLuG445JEB2Et5D8\n", "adLe9YvCIGM=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f2419 = StringFog.decrypt("XYz1ykEbUCpnif75QQhaEQ==\n", "Ce2XmiB8NWM=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f2418 = StringFog.decrypt("wZtLIMSWi0HGm0Ap4A==\n", "lvonTJL/7jY=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f2417 = StringFog.decrypt("cVCoehTwAv93WLc1FbcB+HZU6zUJ6RvqflPrIhD8G6VFXqk4L/AJ/EJeojEL\n", "Ej/FVHmZbIs=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f2416 = StringFog.decrypt("AdSF3TiYj34/1ow=\n", "VrXpsWv9/Qg=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f2415 = StringFog.decrypt("YjZkKoyaxlZENVc5hJnUVkw1USCkhtFaRw==\n", "K1sUWOnptT8=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f2414 = StringFog.decrypt("mAzUlELUTjilCME=\n", "zG222CunOm4=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f2413 = StringFog.decrypt("BBTzhLKMR24=\n", "U3Wf6OTlIhk=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f2412 = StringFog.decrypt("7jaNODfFzsLoPpJ3NoLNxekyzncq3NfX4TWFbnT7wdrhD4lzLQ==\n", "jVngFlqsoLY=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f2411 = StringFog.decrypt("PZd5/RrmYnw7n2ayG6FhezqTOrEW/GkmKZ12pR7qeyYcinukBOp+XjedYw==\n", "XvgU03ePDAg=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f2410 = StringFog.decrypt("hFqIPTuqiM+fZ6oD\n", "yQ7PdFbL76o=\n");

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f2409 = StringFog.decrypt("8FVIi/D1Q132XVfE8bJAWvdRC9L0+EpM5xRo8drVQEj0X3PM+Os=\n", "kzolpZ2cLSk=\n");

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f2408 = StringFog.decrypt("lIBw6INUrQq2jm/qn0KiDrI=\n", "xu8GjfEXzGc=\n");

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static final String f2407 = StringFog.decrypt("P0g9aJ+vz3QTUj5Tm7E=\n", "cjxaP/7Dozw=\n");

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static final String f2406 = StringFog.decrypt("d9VqXy/+QSNt4EF8AflKNVbkXw==\n", "OoEtEEmYJFE=\n");

    /* JADX INFO: renamed from: ᕄ, reason: contains not printable characters */
    public static final String f2405 = StringFog.decrypt("L3k7APd0v54PYDMs1nGSlQ5oLg==\n", "Yg1cQp4Q/PE=\n");

    /* JADX INFO: renamed from: ᕃ, reason: contains not printable characters */
    public static final String f2404 = StringFog.decrypt("+EHg0uQXEMffWg==\n", "uiiEn4V5caA=\n");

    /* JADX INFO: renamed from: ᕂ, reason: contains not printable characters */
    public static final String f2403 = StringFog.decrypt("ZtDP3e85AcNKys7r\n", "JLmrj4pKcaw=\n");

    /* JADX INFO: renamed from: ᔽ, reason: contains not printable characters */
    public static final String f2402 = StringFog.decrypt("YUwG1dowgvhnRBma23eB/2ZIRZbDPob/YUwGltg3wu5jUA7V9Tif6VVGCa3ePJs=\n", "AiNr+7dZ7Iw=\n");

    /* JADX INFO: renamed from: ᔺ, reason: contains not printable characters */
    public static final String f2401 = StringFog.decrypt("hlDP5LFEvGuAWNCrsAO/bIFUjKeoSrhshlDPp7ND/GiMUca8vUO3MbJWzK6KTLx6slrAnLVIpQ==\n", "5T+iytwt0h8=\n");

    /* JADX INFO: renamed from: ᔹ, reason: contains not printable characters */
    public static final String f2400 = StringFog.decrypt("LrPqYRRenUknjsxMF1w=\n", "Y+etIHg77z0=\n");

    /* JADX INFO: renamed from: ᔲ, reason: contains not printable characters */
    public static final String f2399 = StringFog.decrypt("qpjFqUMqCZ6skNrmQm0Kma2chvFHJwKFqpjF6kEtSY6glsToSW0qvo62xOJcNyODqJvH4A==\n", "yfeohy5DZ+o=\n");

    /* JADX INFO: renamed from: ᔱ, reason: contains not printable characters */
    public static final String f2398 = StringFog.decrypt("AreYrp26hfkEv4fhnP2G/gWz2/aZt47iT7Wa5IW/jqMssZv0lbSZ7A2OnOSVvL3kBK8=\n", "Ydj1gPDT640=\n");

    /* JADX INFO: renamed from: ᓮ, reason: contains not printable characters */
    public static final String f2397 = StringFog.decrypt("jlhWKNHFgniIUEln0IKBf4lcFXDVyIljw1pUYsnAiSKgXlVy2cuebYFhWnXI6YJorlZJYurFiXs=\n", "7Tc7Brys7Aw=\n");

    /* JADX INFO: renamed from: ᐱ, reason: contains not printable characters */
    public static final String f2396 = StringFog.decrypt("jzOLkDji7h6JO5TfOaXtGYg3yMg87+UFwjGJ2iDn5UShNYjKMOzyC4ASh8o8/eUvgjil3yfv1gOJ\nKw==\n", "7FzmvlWLgGo=\n");

    /* JADX INFO: renamed from: Ꮭ, reason: contains not printable characters */
    public static final String f2395 = StringFog.decrypt("18Bn5Z3mD1HRyHiqnKEMVtDEJL2Z6wRKmsJlr4XjBAv5xmS/legTRNjsZqKT5CJx9fljroc=\n", "tK8Ky/CPYSU=\n");

    /* JADX INFO: renamed from: Ꮧ, reason: contains not printable characters */
    public static final String f2394 = StringFog.decrypt("Dt/46mis/3oI1+elaev8fQnbu7JsofRhQ936oHCp9CAg2fuwYKLjbwHy9Ldgk/hrGg==\n", "bbCVxAXFkQ4=\n");

    /* JADX INFO: renamed from: პ, reason: contains not printable characters */
    public static final String f2393 = StringFog.decrypt("341IwMdOe/LZhVePxgl49diJC5jDQ3Dpko9Kit9LcKjxi0uaz0Bn59ChSYfJTFjv0otmj9hDQ+/Z\nlQ==\n", "vOIl7qonFYY=\n");

    /* JADX INFO: renamed from: ე, reason: contains not printable characters */
    public static final String f2392 = StringFog.decrypt("Tr2m+sj+1VNItbm1ybnWVEm55aLM895IA7+ksND73glgu6WgwPDJRkGRpLrR9tJJSKCdvcDg\n", "LdLL1KWXuyc=\n");

    /* JADX INFO: renamed from: ງ, reason: contains not printable characters */
    public static final String f2391 = StringFog.decrypt("y4BIqd83FB/NiFfm3nAXGMyEC/HbOh8EhoJK48cyH0Xlhkvz1zkICsSnEMLcOjkK2otz7tcp\n", "qO8lh7Jeems=\n");

    /* JADX INFO: renamed from: อ, reason: contains not printable characters */
    public static final String f2390 = StringFog.decrypt("SUl3JUKPtpdPQWhqQ8i1kE5NNH1Ggr2MBEt1b1qKvc1nT3R/SoGqgkZqe2VLj7aEekd9bnmPvZQ=\n", "KiYaCy/m2OM=\n");

    /* JADX INFO: renamed from: ม, reason: contains not printable characters */
    public static final String f2389 = StringFog.decrypt("ad2TLUbHZMhv1YxiR4Bnz27Z0HVCym/TJN+RZ17Cb5JH25B3Tsl43WbikmJSz2jQb+SXZlw=\n", "CrL+AyuuCrw=\n");

    /* JADX INFO: renamed from: น, reason: contains not printable characters */
    public static final String f2388 = StringFog.decrypt("RLr7hQlZIhliteC4K2MLFHig078rZg==\n", "C9S20U4UR30=\n");

    /* JADX INFO: renamed from: ต, reason: contains not printable characters */
    public static final String f2387 = StringFog.decrypt("JK5cXgLzhTUngl5SBvKmIAO1WEkC6bE=\n", "YMExP2udyGE=\n");

    /* JADX INFO: renamed from: ฑ, reason: contains not printable characters */
    public static final String f2386 = StringFog.decrypt("YZE9gbUZL7dnmSLOtF4ssGaVfs67BCi1a4opgZwfLKJrkB37nzMurm+RPu67BCi1a4op\n", "Av5Qr9hwQcM=\n");

    /* JADX INFO: renamed from: ঢ়, reason: contains not printable characters */
    public static final String f2385 = StringFog.decrypt("2jupOAGp7wvBEJ84GYn+G/4PkikP\n", "l3n7XXbInW8=\n");

    /* JADX INFO: renamed from: ষ, reason: contains not printable characters */
    public static final String f2384 = StringFog.decrypt("2VfSeEEtVGDeX9p4QTxCYpRW2iFeKlFoyFyRJkAuX2zIFvIUfipRaMhc6T9IKklI2UzWIEU7Xw==\n", "uji/VixPJgk=\n");

    /* JADX INFO: renamed from: ঘ, reason: contains not printable characters */
    public static final String f2383 = StringFog.decrypt("nSvKtrrrvRSpI82q\n", "30q50/uIyX0=\n");

    /* JADX INFO: renamed from: খ, reason: contains not printable characters */
    public static final String f2382 = StringFog.decrypt("8lUbX3Hksw31XRNfcfWlD79UEwZu47YF415YAXDnuAHjFDQQb+OAB+VTABho/w==\n", "kTp2cRyGwWQ=\n");

    public C0881(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(StringFog.decrypt("5O451tu3PaPk+Sz34Z0C\n", "g4tNm7LZScY=\n"), new C1047(this));
        map.put(f2441, new C1025(this));
        map.put(StringFog.decrypt("uTnzgC4IzXS5OcmxIg4=\n", "3lyH0E9rphU=\n"), new C1016(this));
        map.put(StringFog.decrypt("YZSlQLCGLldTg70=\n", "BvHRA9zvTTw=\n"), new C1002(this));
        map.put(StringFog.decrypt("+QXl/yVS1djnEPQ=\n", "nmCRs0w8vow=\n"), new C0980(this));
        map.put(StringFog.decrypt("A2bLdjwY5y0xcdM=\n", "ZAO/P1F5gEg=\n"), new C0975(this));
        map.put(StringFog.decrypt("KujaOLNkBRM/4Q==\n", "TY2ucdALa0Y=\n"), new C0969(this));
        map.put(StringFog.decrypt("eCcYqP7Ntw==\n", "H0Js6ZqE0+g=\n"), new C0930(this));
        map.put(f2440, new C0919(this));
        map.put(StringFog.decrypt("u7ffZ98GQ4a5hMJN2x1+gr2xwEDQFXmErrvFTg==\n", "3NKrKb5yKvA=\n"), new C1099(this));
        map.put(StringFog.decrypt("5s7ztdN+hTXn/e6SxVGPHPzY85LcdZk=\n", "lauH97IQ61A=\n"), new C1098(this));
        map.put(StringFog.decrypt("ZX9xALL17EJn\n", "AhoFQdahlTI=\n"), new C1054(this));
        return map;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    public final String mo10756() {
        C0692 c0692 = C0904.m11061().f2481;
        String strDecrypt = StringFog.decrypt("CmR1qnWoZjRAZXXgYagsQgpk\n", "JE4pzl70SGg=\n");
        c0692.getClass();
        return C0692.m10983((Object) null, MTGConfiguration.class, strDecrypt);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05c9  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -2128525576:
                b = !str.equals(f2414) ? (byte) -1 : (byte) 40;
                break;
            case -2127096804:
                if (str.equals(f2424)) {
                    b = Ascii.SUB;
                    break;
                }
                break;
            case -2107186802:
                if (str.equals(StringFog.decrypt("RTv9TCQ7g6FHM/pRNzCntw==\n", "C1qJJVJewsU=\n"))) {
                    b = Ascii.GS;
                    break;
                }
                break;
            case -2088438133:
                if (str.equals(f2393)) {
                    b = 80;
                    break;
                }
                break;
            case -2083223016:
                if (str.equals(f2431)) {
                    b = Ascii.ETB;
                    break;
                }
                break;
            case -2030516682:
                if (str.equals(f2395)) {
                    b = 76;
                    break;
                }
                break;
            case -1980005015:
                if (str.equals(StringFog.decrypt("s6mSkK/BnAeWrZero8qf\n", "5Mzwxsak60E=\n"))) {
                    b = 47;
                    break;
                }
                break;
            case -1978654101:
                if (str.equals(f2409)) {
                    b = 51;
                    break;
                }
                break;
            case -1969670564:
                if (str.equals(f2389)) {
                    b = 88;
                    break;
                }
                break;
            case -1940754118:
                if (str.equals(StringFog.decrypt("j3atnhxkUA6ER5+JGmxFE7pt\n", "zhTe6m4FM3o=\n"))) {
                    b = 5;
                    break;
                }
                break;
            case -1919192581:
                if (str.equals(StringFog.decrypt("Ql3LK23hw5R8feUWavTKp2x95RRq4d8=\n", "DwmMYgOVpuY=\n"))) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case -1876403509:
                if (str.equals(f2419)) {
                    b = 35;
                    break;
                }
                break;
            case -1874906197:
                if (str.equals(StringFog.decrypt("NqcV9ouIJegXmBrxmqo57TivCea4hjL+\n", "e857gu7vV4k=\n"))) {
                    b = 71;
                    break;
                }
                break;
            case -1812546352:
                if (str.equals(f2396)) {
                    b = 74;
                    break;
                }
                break;
            case -1766796574:
                if (str.equals(StringFog.decrypt("MV2UcMgpAOkeX4tw0CsY8gxIhXfbPg==\n", "fzzgGb5MVJs=\n"))) {
                    b = Ascii.FS;
                    break;
                }
                break;
            case -1702626105:
                if (str.equals(StringFog.decrypt("cR1UB8l8dFhQIlMXyXRQUFkD\n", "PHQ6c6wbBjk=\n"))) {
                    b = 69;
                    break;
                }
                break;
            case -1674303146:
                if (str.equals(f2439)) {
                    b = 0;
                    break;
                }
                break;
            case -1656370481:
                if (str.equals(StringFog.decrypt("kqNEn0DI9eWSr0itf8zs\n", "xcoq+xapm4A=\n"))) {
                    b = 65;
                    break;
                }
                break;
            case -1537112313:
                if (str.equals(StringFog.decrypt("xZrM5hzQsJP4l/3pE9mwn/Slwu0K\n", "lvOriH285/o=\n"))) {
                    b = 94;
                    break;
                }
                break;
            case -1522474666:
                if (str.equals(f2387)) {
                    b = 96;
                    break;
                }
                break;
            case -1507367077:
                if (str.equals(f2430)) {
                    b = Ascii.CAN;
                    break;
                }
                break;
            case -1458291270:
                if (str.equals(f2436)) {
                    b = 7;
                    break;
                }
                break;
            case -1325137233:
                if (str.equals(f2437)) {
                    b = 6;
                    break;
                }
                break;
            case -1265212384:
                if (str.equals(StringFog.decrypt("tArWbxypJruUBuZkH5MNv5A=\n", "52OxAX3FZNo=\n"))) {
                    b = 92;
                    break;
                }
                break;
            case -1077685820:
                if (str.equals(f2406)) {
                    b = 56;
                    break;
                }
                break;
            case -1061727315:
                if (str.equals(f2427)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case -1058625022:
                if (str.equals(StringFog.decrypt("F+6xehOks4o386R1Eby4uwXkon0EoYaR\n", "RIfWFHLI8ug=\n"))) {
                    b = 91;
                    break;
                }
                break;
            case -931831919:
                if (str.equals(f2429)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case -920590771:
                if (str.equals(StringFog.decrypt("INJito2tXZkB+GOsnKtGlgjJWquNvQ==\n", "bbsMwujKL/g=\n"))) {
                    b = 81;
                    break;
                }
                break;
            case -894298414:
                if (str.equals(StringFog.decrypt("lQBIFFZqgcS0JUcOV2SdwogIQQVlZJbS\n", "2GkmYDMN86U=\n"))) {
                    b = 85;
                    break;
                }
                break;
            case -811615267:
                if (str.equals(f2392)) {
                    b = 82;
                    break;
                }
                break;
            case -667901878:
                if (str.equals(StringFog.decrypt("1bQJHiI0Aa30lVIvKTcwreq5MQMiJA==\n", "mN1nakdTc8w=\n"))) {
                    b = 83;
                    break;
                }
                break;
            case -558926374:
                if (str.equals(f2391)) {
                    b = 84;
                    break;
                }
                break;
            case -495785498:
                if (str.equals(f2385)) {
                    b = 98;
                    break;
                }
                break;
            case -464794090:
                if (str.equals(f2423)) {
                    b = Ascii.RS;
                    break;
                }
                break;
            case -461263347:
                if (str.equals(f2417)) {
                    b = 37;
                    break;
                }
                break;
            case -396369642:
                if (str.equals(f2386)) {
                    b = 97;
                    break;
                }
                break;
            case -249445036:
                if (str.equals(f2418)) {
                    b = 36;
                    break;
                }
                break;
            case -228661957:
                if (str.equals(f2397)) {
                    b = 72;
                    break;
                }
                break;
            case -201859056:
                if (str.equals(f2404)) {
                    b = Base64.padSymbol;
                    break;
                }
                break;
            case -156796625:
                if (str.equals(StringFog.decrypt("J+fzCcfy+pYGzPwOx8Phkh0=\n", "ao6dfaKViPc=\n"))) {
                    b = 77;
                    break;
                }
                break;
            case -126256187:
                if (str.equals(StringFog.decrypt("3obYzUvxo8nzjt7JUfiizeU=\n", "l8K3uiWdzKg=\n"))) {
                    b = 59;
                    break;
                }
                break;
            case -121577375:
                if (str.equals(StringFog.decrypt("liYIt4YgD9y3PCKI\n", "229mw+NHfb0=\n"))) {
                    b = 52;
                    break;
                }
                break;
            case -75274960:
                if (str.equals(StringFog.decrypt("hpw5Gx5Sjbo=\n", "xf1Ua3876tQ=\n"))) {
                    b = 9;
                    break;
                }
                break;
            case -33766813:
                if (str.equals(StringFog.decrypt("sXqHRpW8056MfZJPsabDkpdYmlCTqsmSig==\n", "+BTzI+fPp/c=\n"))) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case 148631506:
                if (str.equals(f2435)) {
                    b = 8;
                    break;
                }
                break;
            case 154057692:
                if (str.equals(StringFog.decrypt("ZCs98LxWyshFITzqqkXZx1o=\n", "KWJThNkxuKk=\n"))) {
                    b = 53;
                    break;
                }
                break;
            case 329817920:
                if (str.equals(StringFog.decrypt("4XaLRQDi79/XdpNoG/XN0912jg==\n", "sxP8JHKGubY=\n"))) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case 336960212:
                if (str.equals(StringFog.decrypt("yo5x7jR4OlPcgXXq\n", "ie8cnlURXT0=\n"))) {
                    b = 43;
                    break;
                }
                break;
            case 388542383:
                if (str.equals(f2413)) {
                    b = 41;
                    break;
                }
                break;
            case 522506349:
                if (str.equals(StringFog.decrypt("FAP1hWoxsHkUA/SXRAWhcjQD5Zk=\n", "QmqR4AVm1Rs=\n"))) {
                    b = 3;
                    break;
                }
                break;
            case 604727084:
                if (str.equals(StringFog.decrypt("IhRvVv+PKjQ/E3pf\n", "S3obM438Xl0=\n"))) {
                    b = 60;
                    break;
                }
                break;
            case 675209731:
                if (str.equals(StringFog.decrypt("ONrXGd39kaI+ww==\n", "e7u6abyU9sw=\n"))) {
                    b = 10;
                    break;
                }
                break;
            case 713779451:
                if (str.equals(StringFog.decrypt("r1GNnlPvEHmOe4+DVeMvcYxRoItE7DRxh08=\n", "4jjj6jaIYhg=\n"))) {
                    b = 79;
                    break;
                }
                break;
            case 745946635:
                if (str.equals(StringFog.decrypt("unIVMlYhz8yHZwQ1RTY=\n", "9BNhWyBEg6U=\n"))) {
                    b = Ascii.ESC;
                    break;
                }
                break;
            case 751945826:
                if (str.equals(f2390)) {
                    b = 86;
                    break;
                }
                break;
            case 787683072:
                if (str.equals(f2410)) {
                    b = 50;
                    break;
                }
                break;
            case 824636291:
                if (str.equals(StringFog.decrypt("nwKhHPnUpEWzA5oM/86kUqIJuxz5\n", "1mzVeYuCzSE=\n"))) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case 830238336:
                if (str.equals(f2407)) {
                    b = 55;
                    break;
                }
                break;
            case 849576491:
                if (str.equals(StringFog.decrypt("YcTvQsWumjBA7OV3w72BJ0XZ+A==\n", "LK2BNqDJ6FE=\n"))) {
                    b = 33;
                    break;
                }
                break;
            case 879499863:
                if (str.equals(f2398)) {
                    b = 70;
                    break;
                }
                break;
            case 888727913:
                if (str.equals(StringFog.decrypt("vApHjK2/KI+dEG2zjrk5mp4xUA==\n", "8UMp+MjYWu4=\n"))) {
                    b = 1;
                    break;
                }
                break;
            case 892841421:
                if (str.equals(StringFog.decrypt("Ix25FHbCtvUICqE=\n", "YW/WYwWnxKM=\n"))) {
                    b = 45;
                    break;
                }
                break;
            case 897829864:
                if (str.equals(StringFog.decrypt("VWu3nzllDWN+b7M=\n", "FwrE+m4AbzU=\n"))) {
                    b = 63;
                    break;
                }
                break;
            case 923005467:
                if (str.equals(f2438)) {
                    b = 2;
                    break;
                }
                break;
            case 963675317:
                if (str.equals(f2426)) {
                    b = 19;
                    break;
                }
                break;
            case 985183301:
                if (str.equals(StringFog.decrypt("YhetfVEvAYxkH7IyUGgCi2UT7j5IIRyRZhahP18pApVuFu4xXTUK1kMZszZrIw2uaB23\n", "AXjAUzxGb/g=\n"))) {
                    b = 93;
                    break;
                }
                break;
            case 989671232:
                if (str.equals(StringFog.decrypt("aZyn68JCwJtIu6jrzlPXv0qRiv7VQeSTQYI=\n", "JPXJn6clsvo=\n"))) {
                    b = 73;
                    break;
                }
                break;
            case 1014009286:
                if (str.equals(StringFog.decrypt("z9w++sh2Y1bu9jznznpSY8PjOeva\n", "grVQjq0RETc=\n"))) {
                    b = 75;
                    break;
                }
                break;
            case 1027072306:
                if (str.equals(f2428)) {
                    b = 17;
                    break;
                }
                break;
            case 1031717908:
                if (str.equals(f2384)) {
                    b = 99;
                    break;
                }
                break;
            case 1074855404:
                if (str.equals(StringFog.decrypt("cF9iBSokYiFRZmAQNiJyLFhgZRQ4\n", "PTYMcU9DEEA=\n"))) {
                    b = 87;
                    break;
                }
                break;
            case 1079743836:
                if (str.equals(f2388)) {
                    b = 89;
                    break;
                }
                break;
            case 1090486275:
                if (str.equals(f2399)) {
                    b = 68;
                    break;
                }
                break;
            case 1134055712:
                if (str.equals(f2383)) {
                    b = 100;
                    break;
                }
                break;
            case 1138147458:
                if (str.equals(f2405)) {
                    b = 57;
                    break;
                }
                break;
            case 1139753057:
                if (str.equals(StringFog.decrypt("28WN1sZPAyf0wZDH\n", "maT+s4A9YkA=\n"))) {
                    b = 44;
                    break;
                }
                break;
            case 1163838042:
                if (str.equals(f2425)) {
                    b = Ascii.EM;
                    break;
                }
                break;
            case 1164173445:
                if (str.equals(StringFog.decrypt("ZRJ81beS/8NjGmOattX8xGIWP5aunOLeYRNwl7mU/NppEz+Ms5X1wWcTdNWNkv/TUBx/no2e8+Fv\nGGY=\n", "Bn0R+9r7kbc=\n"))) {
                    b = 95;
                    break;
                }
                break;
            case 1194888483:
                if (str.equals(f2422)) {
                    b = Ascii.US;
                    break;
                }
                break;
            case 1253985693:
                if (str.equals(f2415)) {
                    b = 39;
                    break;
                }
                break;
            case 1297340448:
                if (str.equals(StringFog.decrypt("2OOp0zGjMM/l5LzaD7k30vTjuMQ=\n", "kY3dtkPQRKY=\n"))) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case 1306792763:
                if (str.equals(f2433)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case 1331885131:
                if (str.equals(StringFog.decrypt("ya7hzuq62Crmtenc6qDG\n", "hcGAqoPUv2s=\n"))) {
                    b = 58;
                    break;
                }
                break;
            case 1355875652:
                if (str.equals(f2401)) {
                    b = 66;
                    break;
                }
                break;
            case 1357502028:
                if (str.equals(StringFog.decrypt("LQn0bA2p/MEDFtVuA6PTxg==\n", "bmaZAWLHtrQ=\n"))) {
                    b = 49;
                    break;
                }
                break;
            case 1448823153:
                if (str.equals(StringFog.decrypt("f4JyqeRUQGh/g3W04FxXZQ==\n", "PuAB3ZY1Ixw=\n"))) {
                    b = 4;
                    break;
                }
                break;
            case 1491724830:
                if (str.equals(f2412)) {
                    b = 42;
                    break;
                }
                break;
            case 1505622627:
                if (str.equals(StringFog.decrypt("M7y35IwoRBE9tKr+jDRgBw==\n", "cd3ZiulaBXU=\n"))) {
                    b = 90;
                    break;
                }
                break;
            case 1541095059:
                if (str.equals(f2420)) {
                    b = 34;
                    break;
                }
                break;
            case 1607057168:
                if (str.equals(StringFog.decrypt("DAPnJg9UxcY7FuU=\n", "TXOXdGo3oK8=\n"))) {
                    b = 48;
                    break;
                }
                break;
            case 1658563378:
                if (str.equals(f2382)) {
                    b = 101;
                    break;
                }
                break;
            case 1659288939:
                if (str.equals(f2416)) {
                    b = 38;
                    break;
                }
                break;
            case 1704806948:
                if (str.equals(f2400)) {
                    b = 67;
                    break;
                }
                break;
            case 1746536452:
                if (str.equals(f2402)) {
                    b = SignedBytes.MAX_POWER_OF_TWO;
                    break;
                }
                break;
            case 1792690910:
                if (str.equals(f2434)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case 1884374718:
                if (str.equals(f2432)) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case 1991923194:
                if (str.equals(f2408)) {
                    b = 54;
                    break;
                }
                break;
            case 2004707743:
                if (str.equals(f2394)) {
                    b = 78;
                    break;
                }
                break;
            case 2038381641:
                if (str.equals(f2421)) {
                    b = 32;
                    break;
                }
                break;
            case 2095560678:
                if (str.equals(f2403)) {
                    b = 62;
                    break;
                }
                break;
            case 2118015322:
                if (str.equals(f2411)) {
                    b = 46;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                return MTGConfiguration.class;
            case 1:
                return MIntegralSDKFactory.class;
            case 2:
                return MTGRewardVideoActivity.class;
            case 3:
                return VideoWebViewActivity.class;
            case 4:
                return AbstractActivity.class;
            case 5:
                return AbstractJSActivity.class;
            case 6:
                return MTGActivity.class;
            case 7:
                return MTGCommonActivity.class;
            case 8:
                return MTGAuthorityActivity.class;
            case 9:
                return Campaign.class;
            case 10:
                return CampaignEx.class;
            case 11:
                return InterVideoOutListener.class;
            case 12:
                return InterstitialVideoListener.class;
            case 13:
                return RewardVideoListener.class;
            case 14:
                return MTGInterstitialActivity.class;
            case 15:
                return InterstitialListener.class;
            case 16:
            case 17:
                return MTGBannerView.class;
            case 18:
            case 19:
                return MTGBannerWebView.class;
            case 20:
                return MTGInterstitialHandler.class;
            case 21:
                return MTGInterstitialVideoHandler.class;
            case 22:
                return MTGRewardVideoHandler.class;
            case 23:
                return MTGBidInterstitialVideoHandler.class;
            case 24:
                return MTGBidRewardVideoHandler.class;
            case 25:
            case 26:
                return WallFragment.class;
            case 27:
                return NativeListener.class;
            case 28:
                return NativeListener.NativeTrackingListener.class;
            case 29:
                return NativeListener.NativeAdListener.class;
            case 30:
                return AppWallTrackingListener.class;
            case 31:
                return TabListFragment.class;
            case 32:
                return ShuffleFragment.class;
            case 33:
                return MintegralAdActivity.class;
            case 34:
                return BottomRefreshListView.class;
            case 35:
                return TabPageIndicator.class;
            case 36:
            case 37:
                return WallViewPager.class;
            case 38:
                return WallService.class;
            case 39:
                return ImpressionCampaignExModel.class;
            case 40:
                return TabListView.class;
            case 41:
            case 42:
                return WallView.class;
            case 43:
                return CampaignUnit.class;
            case 44:
                return BaseFragment.class;
            case 45:
            case 46:
                return BrowserView.class;
            case 47:
                return WebViewFragment.class;
            case 48:
                return AppReceiver.class;
            case 49:
                return CommonJumpLoader.class;
            case 50:
            case 51:
                return MTGImageView.class;
            case 52:
                return MIntegralSDK.class;
            case 53:
                return MIntegralConstans.class;
            case 54:
                return RoverCampaignUnit.class;
            case 55:
                return MtgWallHandler.class;
            case 56:
                return MTGOfferWallHandler.class;
            case 57:
                return MtgBidCommonHandler.class;
            case 58:
                return LoadingActivity.class;
            case 59:
                return IDownloadListener.class;
            case 60:
                return interstitial.class;
            case 61:
                return BidManager.class;
            case 62:
                return BidResponsed.class;
            case 63:
            case 64:
                return BaseWebView.class;
            case 65:
            case 66:
                return WindVaneWebView.class;
            case 67:
            case 68:
                return MTGAlertDialog.class;
            case 69:
            case 70:
                return MintegralVideoView.class;
            case 71:
            case 72:
                return MintegralVastEndCardView.class;
            case 73:
            case EACTags.CERTIFICATION_AUTHORITY_PUBLIC_KEY /* 74 */:
                return MintegralNativeEndCardView.class;
            case 75:
            case 76:
                return MintegralClickCTAView.class;
            case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
            case 78:
                return MintegralBaseView.class;
            case 79:
            case 80:
                return MintegralClickMiniCardView.class;
            case 81:
            case EACTags.HISTORICAL_BYTES /* 82 */:
                return MintegralContainerView.class;
            case 83:
            case 84:
                return MintegralH5EndCardView.class;
            case JpegTranscoderUtils.DEFAULT_JPEG_QUALITY /* 85 */:
            case 86:
                return MintegralLandingPageView.class;
            case 87:
            case 88:
                return MintegralPlayableView.class;
            case 89:
                return OnMTGMediaViewListener.class;
            case 90:
                return BannerAdListener.class;
            case 91:
                return com.mintegral.msdk.video.signal.activity.AbstractJSActivity.class;
            case 92:
            case 93:
                return com.mintegral.msdk.mtgsignalcommon.base.BaseWebView.class;
            case MBSupportMuteAdType.REWARD_VIDEO /* 94 */:
            case 95:
                return com.mintegral.msdk.mtgsignalcommon.windvane.WindVaneWebView.class;
            case 96:
            case 97:
                return DomainMTGCommonActivity.class;
            case 98:
            case 99:
                return MBRewardVideoActivity.class;
            case 100:
            case 101:
                return BaseActivity.class;
            default:
                return null;
        }
    }
}
