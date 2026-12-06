package com.ironsource.adqualitysdk.sdk.i;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.MBridgeSDK;
import com.mbridge.msdk.activity.DomainMBCommonActivity;
import com.mbridge.msdk.activity.MBBaseActivity;
import com.mbridge.msdk.activity.MBCommonActivity;
import com.mbridge.msdk.click.CommonJumpLoader;
import com.mbridge.msdk.config.activity.BaseActivity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.fragment.BaseFragment;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.MIMManager;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.foundation.webview.WebViewFragment;
import com.mbridge.msdk.interstitial.signalcommon.interstitial;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.interstitialvideo.out.InterstitialVideoListener;
import com.mbridge.msdk.interstitialvideo.out.MBInterstitialVideoHandler;
import com.mbridge.msdk.mbbanner.view.MBBannerWebView;
import com.mbridge.msdk.mbsignalcommon.base.BaseWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.newout.IMBRRewardVideoHandler;
import com.mbridge.msdk.newout.MBBidRewardVideoHandler;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.IDownloadListener;
import com.mbridge.msdk.out.InterstitialListener;
import com.mbridge.msdk.out.LoadingActivity;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.out.MBInterstitialHandler;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.out.OnMBMediaViewListener;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.out.RewardVideoListener;
import com.mbridge.msdk.reward.player.MBRewardVideoActivity;
import com.mbridge.msdk.video.module.MBridgeBaseView;
import com.mbridge.msdk.video.module.MBridgeClickCTAView;
import com.mbridge.msdk.video.module.MBridgeClickMiniCardView;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeH5EndCardView;
import com.mbridge.msdk.video.module.MBridgeLandingPageView;
import com.mbridge.msdk.video.module.MBridgeNativeEndCardView;
import com.mbridge.msdk.video.module.MBridgePlayableView;
import com.mbridge.msdk.video.module.MBridgeVastEndCardView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.activity.AbstractJSActivity;
import com.mbridge.msdk.videocommon.listener.InterVideoOutListener;
import com.mbridge.msdk.widget.MBImageView;
import java.util.HashMap;
import kotlin.io.encoding.Base64;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ľ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0398 extends AbstractC1357 {

    /* JADX INFO: renamed from: ঘ, reason: contains not printable characters */
    public static final String f843;

    /* JADX INFO: renamed from: ষ, reason: contains not printable characters */
    public static final String f844;

    /* JADX INFO: renamed from: ঢ়, reason: contains not printable characters */
    public static final String f845;

    /* JADX INFO: renamed from: ฑ, reason: contains not printable characters */
    public static final String f846;

    /* JADX INFO: renamed from: ต, reason: contains not printable characters */
    public static final String f847;

    /* JADX INFO: renamed from: น, reason: contains not printable characters */
    public static final String f848;

    /* JADX INFO: renamed from: ม, reason: contains not printable characters */
    public static final String f849;

    /* JADX INFO: renamed from: อ, reason: contains not printable characters */
    public static final String f850;

    /* JADX INFO: renamed from: ງ, reason: contains not printable characters */
    public static final String f851;

    /* JADX INFO: renamed from: ე, reason: contains not printable characters */
    public static final String f852;

    /* JADX INFO: renamed from: პ, reason: contains not printable characters */
    public static final String f853;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f901 = StringFog.decrypt("52HHlsfpW03yYda9/P9k\n", "gASz06mNCC4=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f900 = StringFog.decrypt("xmdzmPUEv9HIZWmO+gC7+cU=\n", "oQIH25Rpz7A=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f899 = StringFog.decrypt("qkzkXQdM48KgTP55Ikk=\n", "zSmQDWstgKc=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f898 = StringFog.decrypt("v4myOtMrJ9SqubQU\n", "2OzGeLJFSbE=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f897 = StringFog.decrypt("8te9pJyFq3A=\n", "lbLJ5fjfwgA=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f896 = StringFog.decrypt("d/C1Val5JuNF561Grn4s6HU=\n", "EJXBA8AdQ4w=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f895 = StringFog.decrypt("UNjYNd3p8U9ey8k/yw==\n", "N72sdq+MkDs=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f894 = StringFog.decrypt("EPO5Dnw+VcEb\n", "d5bNTxh2Iaw=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f893 = StringFog.decrypt("TFzjuLbT9TVZceOXuw==\n", "KzmX+te9m1A=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f892 = StringFog.decrypt("dOxWLKmnoS5m+0EZ\n", "E4kifMLA8kE=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f891 = StringFog.decrypt("6S2dhPRn7zn8JA==\n", "jkjpzIAKg2w=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f890 = StringFog.decrypt("97tD8KTMBErPi2Hro8UD\n", "uvkAn8qqbS0=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f889 = StringFog.decrypt("GMb4qvBpsHID7c6q6EmhYjzyw7v+\n", "VYSqz4cIwhY=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f888 = StringFog.decrypt("fgrODrDumfFHMQ==\n", "M0iPbcSH75g=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f887 = StringFog.decrypt("mr8t//3hOluWnhr55uUhTA==\n", "1/1ukJCMVTU=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f886 = StringFog.decrypt("w4hXw1/wo4f6o2rESvmQl/qjaMRf7A==\n", "jsoerSuV0fQ=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f885 = StringFog.decrypt("6ysH3uRGJOjSADrZ8U8e+sgNItXi\n", "pmlOsJAjVps=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f884 = StringFog.decrypt("gRWQvmA1WE64Pq25dTx8VKgytph1Pk5RqSU=\n", "zFfZ0BRQKj0=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f883 = StringFog.decrypt("wA+vazp0e5vpDYFdOmxSiOM/hFwt\n", "jVvoOV8DGuk=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f882 = StringFog.decrypt("M8G1QRyF3OYo6pJX\n", "foP3IHLruZQ=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f881 = StringFog.decrypt("k5H827GOCIyUmfTbsZ8ejt6R5IHyoTinkZD/kK66E4CH\n", "8P6R9dzseuU=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f880 = StringFog.decrypt("Gc73NyzOhOtF1NAXG8mP+Q==\n", "N4O1dU2g6o4=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f879 = StringFog.decrypt("JW345+vaPvYiZfDn68so9Ghv96vn1iL6NCzjoOPPYtIEQPSn6N0+yCNgw6Djzw==\n", "RgKVyYa4TJ8=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f878 = StringFog.decrypt("V0OrIW5M+4NRS7Rubwv4hFBH6G1iVvDZQ0mkeWpA4tl2Xql4cEDnoV1JsQ==\n", "NCzGDwMllfc=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f877 = StringFog.decrypt("eEV4fbNW8VdcYkY=\n", "NQcxENIxlAE=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f876 = StringFog.decrypt("JiJj7394KhghKmvvf2k8Gms6Z6V1fyxfCA9HrHN9PScsKHk=\n", "RU0OwRIaWHE=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f875 = StringFog.decrypt("fdoOzlyFfmN60gbOXJRoYTDYAZNYgGJrctYMjVyIYiR81BCFH6VteXviBoJnjml9\n", "HrVj4DHnDAo=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f874 = StringFog.decrypt("89OT50V4KqX025vnRWk8p77RnLpBfTat/N+RpEV1NuLn1ZCtXns2qb7rl6dMTDmi9eubq35zPbs=\n", "kLz+ySgaWMw=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f873 = StringFog.decrypt("QSqTvem3gm1GIpu96aaUbwwzl/fhut5pTSGL/+H7vUZQLJr04YOZYEcqqPrhog==\n", "IkX+k4TV8AQ=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f872 = StringFog.decrypt("g6j3gUDjYHuEoP+BQPJ2ec6x88tI7jx/j6Pvw0ivX1CSrv7ISNdzYZSC9Mtu4GB2tq7/2A==\n", "4Meary2BEhI=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f871 = StringFog.decrypt("amwQL0zQa9FtZBgvTMF90yd1FGVE3TfVZmcIbUScVPp7ahlmRPx4zGB1GERP1lrZe2craETF\n", "CQN9ASGyGbg=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f870 = StringFog.decrypt("Qrh2vXcwrocLv361dzC/kQn1b7k9OKPbD7R9pTU44rggqXC0PjiPmQu4cpMNHJqcB6w=\n", "YtsZ0FldzPU=\n");

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f869 = StringFog.decrypt("55Zi4U6VVxvgnmrhToRBGaqPZqtGmAsf6516o0bZaDD2kGuoRrVEAeGvZqpU\n", "hPkPzyP3JXI=\n");

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f868 = StringFog.decrypt("bJUntMdgHfVrnS+0x3EL9yGMI/7PbUHxYJ4/9s8sIt59ky79z0ED9WyRB/PEayz9fZ4c8891\n", "D/pKmqoCb5w=\n");

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static final String f867 = StringFog.decrypt("3ZWzl6erXXnanbuXp7pLe5CMt92vpgF90Z6r1a/nYlLMk7rer4pAfsqbt9evu3l5240=\n", "vvreucrJLxA=\n");

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static final String f866 = StringFog.decrypt("POdK0Xh1Nys770LReGQhKXH+TptweGsvMOxSk3A5CAAt4UOYcF9wBzHsZJ5ncxMrOv8=\n", "X4gn/xUXRUI=\n");

    /* JADX INFO: renamed from: ᕄ, reason: contains not printable characters */
    public static final String f865 = StringFog.decrypt("L1OYxqBTjlkoW5DGoEKYW2JKnIyoXtJdI1iAhKgfsXI+VZGPqH2dXihVm4+dUJtVGlWQnw==\n", "TDz16M0x/DA=\n");

    /* JADX INFO: renamed from: ᕃ, reason: contains not printable characters */
    public static final String f864 = StringFog.decrypt("SPFhFhD5ippP+WkWEOicmAXoZVwY9NaeRPp5VBi1tbFZ92hfGMuUklL/blQYzZGW\n", "K54MOH2b+PM=\n");

    /* JADX INFO: renamed from: ᕂ, reason: contains not printable characters */
    public static final String f863 = StringFog.decrypt("VkQIs5QXkhl4fCyUrj6fA21PK5Sr\n", "GSpF8dly9nA=\n");

    /* JADX INFO: renamed from: ᔽ, reason: contains not printable characters */
    public static final String f862 = StringFog.decrypt("KV8FQK8A0BsuXwVMqQDcGhlZHkiyFw==\n", "bTBoIcZunXk=\n");

    /* JADX INFO: renamed from: ᔺ, reason: contains not printable characters */
    public static final String f861 = StringFog.decrypt("IoKtlH04vd0liqWUfSmr32+Mo855LKbAOMOE1X07ptoMr4PVfTeg2gCOtNNmM7vN\n", "Qe3AuhBaz7Q=\n");

    /* JADX INFO: renamed from: ᔹ, reason: contains not printable characters */
    public static final String f860 = StringFog.decrypt("dsSekowkGkB2xLqzrzUWSXTPnpaq\n", "EaHq385WcyQ=\n");

    /* JADX INFO: renamed from: ᔲ, reason: contains not printable characters */
    public static final String f859 = StringFog.decrypt("quVHu6QJ5Eqq5WaYjw/ESg==\n", "zYAz9uZ7jS4=\n");

    /* JADX INFO: renamed from: ᔱ, reason: contains not printable characters */
    public static final String f858 = StringFog.decrypt("wFXaEiNtscPqSeUHOGm3wv9P7QA=\n", "qSaId1QMw6c=\n");

    /* JADX INFO: renamed from: ᓮ, reason: contains not printable characters */
    public static final String f857 = StringFog.decrypt("ANtTlH/wMvYD8Earfw==\n", "Z74nxhqHU4Q=\n");

    /* JADX INFO: renamed from: ᐱ, reason: contains not printable characters */
    public static final String f856 = StringFog.decrypt("Gub8ZxFwmbcZwuVaAWmM\n", "fYOINXQH+MU=\n");

    /* JADX INFO: renamed from: Ꮭ, reason: contains not printable characters */
    public static final String f855 = StringFog.decrypt("aLPORULRY4xBgg==\n", "JfG8LCa2BsU=\n");

    /* JADX INFO: renamed from: Ꮧ, reason: contains not printable characters */
    public static final String f854 = StringFog.decrypt("iP+23Spaqci89Q==\n", "2prBvFg+4KY=\n");

    static {
        StringFog.decrypt("7f5qinZKdlPE/ES8dlJfQM7OQb1h\n", "oKot2BM9FyE=\n");
        f853 = StringFog.decrypt("vwThobF+VAaTNMeevEhUHronzay5SUM=\n", "8kajyNUsMXE=\n");
        f852 = StringFog.decrypt("tQiVN2tsdcSOIYEMXWxt7Z0rswlcew==\n", "/EXXZTkJAqU=\n");
        f851 = StringFog.decrypt("BmGbgAQoJLAsUoW2BDAJqztwibwELQ==\n", "SATs0mFfRcI=\n");
        f850 = StringFog.decrypt("A4Ly1/zZte0sleHM1++19QyE8fPI4qTj\n", "TeeFmr6L0Jo=\n");
        f849 = StringFog.decrypt("tIzt/M10zAuzhOX8zWXaCfmA77zGf9lMtoD0u9Z/yhv5reWl7VTsB6CC8rb2f9oHuKLjpslg1xau\n", "1+OA0qAWvmI=\n");
        f848 = StringFog.decrypt("MVkeD4Axa+kcSAA7iDZ3\n", "fzxpTeFCDqg=\n");
        f847 = StringFog.decrypt("ki50piQWUBeVJnymJAdGFd8iduYvHUVQkCJt4T8dVgffD3z/CxVRG7AibeE/HVYH\n", "8UEZiEl0In4=\n");
        f846 = StringFog.decrypt("b5Zxlr6iJiRHrQ==\n", "It8829/MR0M=\n");
        f845 = StringFog.decrypt("6INmAymF\n", "ruIVd2LThqU=\n");
        f844 = StringFog.decrypt("Ev6JVV5N+w==\n", "QZ/kMBMJziU=\n");
        f843 = StringFog.decrypt("P33URdFhrAYCbMp41nSlOBhr12nRcLs=\n", "cRijDL8VyXQ=\n");
    }

    public C0398(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(StringFog.decrypt("OFbws6up9m84QeWSkYPJ\n", "XzOE/sLHggo=\n"), new C0586(this));
        map.put(StringFog.decrypt("y2GN1SsKNrjLYbfkJww=\n", "rAT5hUppXdk=\n"), new C0516(this));
        map.put(StringFog.decrypt("gkMRsGD+j4CwVAk=\n", "5SZl8wyX7Os=\n"), new C0509(this));
        map.put(StringFog.decrypt("GTHmqdSBHbkHJPc=\n", "flSS5b3vdu0=\n"), new C0480(this));
        map.put(StringFog.decrypt("OdXoGDfuy4gLwvA=\n", "XrCcUVqPrO0=\n"), new C0457(this));
        map.put(StringFog.decrypt("S1+aQ+wcldReVg==\n", "LDruCo9z+4E=\n"), new C0455(this));
        map.put(StringFog.decrypt("hp8SZR0eQQ==\n", "4fpmJHlXJUY=\n"), new C0445(this));
        map.put(StringFog.decrypt("I57P9RTkaNYirdLSAsti/zmIz9Ib73Q=\n", "UPu7t3WKBrM=\n"), new C0442(this));
        map.put(StringFog.decrypt("zR9TK1/5ghvP\n", "qnonajut+2s=\n"), new C0426(this));
        map.put(f901, new C0878(this));
        map.put(f900, new C0876(this));
        map.put(f899, new C0775(this));
        map.put(f898, new C0741(this));
        map.put(f897, new C0676(this));
        map.put(f896, new C0675(this));
        map.put(f895, new C0653(this));
        map.put(f894, new C0646(this));
        map.put(f893, new C0630(this));
        map.put(f892, new C0629(this));
        map.put(f891, new C0582(this));
        map.put(f860, new C0573(this));
        map.put(f859, new C0571(this));
        map.put(f858, new C0570(this));
        map.put(f857, new C0557(this));
        map.put(f856, new C0551(this));
        map.put(StringFog.decrypt("TISGvCZPfFFOt5uWIlRBVUqCmZspXEZTWYiclQ==\n", "K+Hy8kc7FSc=\n"), new C0550(this));
        return map;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    public final String mo10756() {
        C0692 c0692 = C0904.m11061().f2481;
        String strDecrypt = StringFog.decrypt("IK7E+tjp/Fpqr8SwzOm2LCCu\n", "DoSYnvO10gY=\n");
        c0692.getClass();
        return C0692.m10983((Object) null, MBConfiguration.class, strDecrypt);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo10750(String str) {
        byte b;
        byte b2 = 5;
        switch (str.hashCode()) {
            case -2107186802:
                b = !str.equals(StringFog.decrypt("c1aVdogI/eRxXpJrmwPZ8g==\n", "PTfhH/5tvIA=\n")) ? (byte) -1 : Ascii.SYN;
                break;
            case -1980005015:
                b = !str.equals(StringFog.decrypt("1YBOdDRTOWbwhEtPOFg6\n", "guUsIl02TiA=\n")) ? (byte) -1 : Ascii.ESC;
                break;
            case -1945308362:
                b = !str.equals(f871) ? (byte) -1 : (byte) 45;
                break;
            case -1940754118:
                b = !str.equals(StringFog.decrypt("E0JOEtpbu0UYc3wF3FOuWCZZ\n", "UiA9Zqg62DE=\n")) ? (byte) -1 : (byte) 3;
                break;
            case -1874906197:
                b = !str.equals(StringFog.decrypt("BTQ9xChp47kkCzLDOUv/vAs8IdQbZ/Sv\n", "SF1TsE0Okdg=\n")) ? (byte) -1 : (byte) 42;
                break;
            case -1850171958:
                b = !str.equals(f880) ? (byte) -1 : Ascii.SI;
                break;
            case -1766796574:
                b = !str.equals(StringFog.decrypt("K2FOHHN0bfYEY1Eca3Z17RZ0XxtgYw==\n", "ZQA6dQUROYQ=\n")) ? (byte) -1 : Ascii.NAK;
                break;
            case -1728440643:
                b = !str.equals(f873) ? (byte) -1 : (byte) 41;
                break;
            case -1702626105:
                b = !str.equals(StringFog.decrypt("RvEKYzJmGsFnzg1zMm4+yW7v\n", "C5hkF1cBaKA=\n")) ? (byte) -1 : (byte) 40;
                break;
            case -1679044855:
                b = !str.equals(f863) ? (byte) -1 : (byte) 60;
                break;
            case -1656370481:
                b = !str.equals(StringFog.decrypt("6ng6iwU6teTqdDa5Oj6s\n", "vRFU71Nb24E=\n")) ? (byte) -1 : (byte) 38;
                break;
            case -1358506046:
                b = !str.equals(f881) ? (byte) -1 : Ascii.SO;
                break;
            case -1355055839:
                b = !str.equals(f872) ? (byte) -1 : (byte) 43;
                break;
            case -1346045035:
                b = !str.equals(f875) ? (byte) -1 : (byte) 37;
                break;
            case -1119480813:
                b = !str.equals(f862) ? (byte) -1 : (byte) 63;
                break;
            case -1091491584:
                b = !str.equals(f879) ? (byte) -1 : Ascii.DLE;
                break;
            case -1058625022:
                b = !str.equals(StringFog.decrypt("c7ER2d1+s2RTrATW32a4VWG7At7Ke4Z/\n", "INh2t7wS8gY=\n")) ? (byte) -1 : (byte) 62;
                break;
            case -920590771:
                b = !str.equals(StringFog.decrypt("CmuhWVr6JLYrQaBDS/w/uSJwmURa6g==\n", "RwLPLT+dVtc=\n")) ? (byte) -1 : (byte) 52;
                break;
            case -894298414:
                b = !str.equals(StringFog.decrypt("ZJnIx9hephNFvMfd2VC6FXmRwdbrULEF\n", "KfCms7051HI=\n")) ? (byte) -1 : (byte) 56;
                break;
            case -667901878:
                b = !str.equals(StringFog.decrypt("cWGLpBcicVFQQNCVHCFAUU5ss7kXMg==\n", "PAjl0HJFAzA=\n")) ? (byte) -1 : (byte) 54;
                break;
            case -610610019:
                b = !str.equals(f854) ? (byte) -1 : (byte) 66;
                break;
            case -495785498:
                b = !str.equals(f889) ? (byte) -1 : (byte) 2;
                break;
            case -453012127:
                b = !str.equals(f890) ? (byte) -1 : (byte) 0;
                break;
            case -374448056:
                b = !str.equals(f865) ? (byte) -1 : (byte) 57;
                break;
            case -323393690:
                b = !str.equals(f882) ? (byte) -1 : Ascii.CR;
                break;
            case -239039370:
                b = !str.equals(f861) ? (byte) -1 : SignedBytes.MAX_POWER_OF_TWO;
                break;
            case -156796625:
                b = !str.equals(StringFog.decrypt("pO52ABdngKGFxXkHF1abpZ4=\n", "6YcYdHIA8sA=\n")) ? (byte) -1 : (byte) 48;
                break;
            case -126256187:
                b = !str.equals(StringFog.decrypt("BH2fgmzBw/gpdZmGdsjC/D8=\n", "TTnw9QKtrJk=\n")) ? (byte) -1 : (byte) 34;
                break;
            case -121577375:
                b = !str.equals(StringFog.decrypt("W/kYvqTn1X564zKB\n", "FrB2ysGApx8=\n")) ? (byte) -1 : Ascii.US;
                break;
            case -75274960:
                b = !str.equals(StringFog.decrypt("BzwTPALHoT8=\n", "RF1+TGOuxlE=\n")) ? (byte) -1 : (byte) 6;
                break;
            case -33766813:
                b = !str.equals(StringFog.decrypt("F6cpwu07MmgqoDzLySEiZDGFNNTrLShkLA==\n", "Xsldp59IRgE=\n")) ? (byte) -1 : (byte) 9;
                break;
            case 114573451:
                b = !str.equals(f877) ? (byte) -1 : Ascii.GS;
                break;
            case 154057692:
                b = !str.equals(StringFog.decrypt("FF2UecGk0Wg1V5Vj17fCZyo=\n", "WRT6DaTDowk=\n")) ? (byte) -1 : (byte) 32;
                break;
            case 174921027:
                b = !str.equals(f867) ? (byte) -1 : (byte) 53;
                break;
            case 329817920:
                b = !str.equals(StringFog.decrypt("9V0U8G1WHeHDXQzddkE/7cldEQ==\n", "pzhjkR8yS4g=\n")) ? (byte) -1 : (byte) 10;
                break;
            case 336960212:
                b = !str.equals(StringFog.decrypt("E0wAHeu7RLcFQwQZ\n", "UC1tbYrSI9k=\n")) ? (byte) -1 : Ascii.ETB;
                break;
            case 373899945:
                b = !str.equals(f885) ? (byte) -1 : (byte) 17;
                break;
            case 427609920:
                b = !str.equals(f866) ? (byte) -1 : (byte) 55;
                break;
            case 604727084:
                b = !str.equals(StringFog.decrypt("ijWPbUwWMrCXMppk\n", "41v7CD5lRtk=\n")) ? (byte) -1 : (byte) 35;
                break;
            case 675209731:
                b = !str.equals(StringFog.decrypt("/GDeIBYsIY36eQ==\n", "vwGzUHdFRuM=\n")) ? (byte) -1 : (byte) 7;
                break;
            case 713779451:
                b = !str.equals(StringFog.decrypt("jwtwPjIc3GCuIXIjNBDjaKwLXSslH/hopxU=\n", "wmIeSld7rgE=\n")) ? (byte) -1 : (byte) 50;
                break;
            case 745946635:
                b = !str.equals(StringFog.decrypt("ITQv3/sYLK0cIT7Y6A8=\n", "b1Vbto19YMQ=\n")) ? (byte) -1 : Ascii.DC4;
                break;
            case 824636291:
                b = !str.equals(StringFog.decrypt("HvLIXFk1lZky8/NMXy+VjiP50lxZ\n", "V5y8OStj/P0=\n")) ? (byte) -1 : (byte) 8;
                break;
            case 858158177:
                b = !str.equals(f864) ? (byte) -1 : (byte) 59;
                break;
            case 888727913:
                b = !str.equals(StringFog.decrypt("A3bhi5ELDmoibMu0sg0ffyFN9g==\n", "Tj+P//RsfAs=\n")) ? (byte) -1 : (byte) 1;
                break;
            case 892841421:
                b = !str.equals(StringFog.decrypt("7yWBymhowU3EMpk=\n", "rVfuvRsNsxs=\n")) ? (byte) -1 : Ascii.EM;
                break;
            case 897829864:
                b = !str.equals(StringFog.decrypt("F1+a4TIctUs8W54=\n", "VT7phGV51x0=\n")) ? (byte) -1 : (byte) 36;
                break;
            case 950749305:
                b = !str.equals(f869) ? (byte) -1 : (byte) 49;
                break;
            case 989671232:
                b = !str.equals(StringFog.decrypt("fatb3hUh52hcjFTeGTDwTF6mdssCIsNgVbU=\n", "MMI1qnBGlQk=\n")) ? (byte) -1 : (byte) 44;
                break;
            case 1014009286:
                b = !str.equals(StringFog.decrypt("fxjHTvlv+NBeMsVT/2PJ5XMnwF/r\n", "MnGpOpwIirE=\n")) ? (byte) -1 : (byte) 46;
                break;
            case 1050400725:
                b = !str.equals(f874) ? (byte) -1 : (byte) 39;
                break;
            case 1074855404:
                b = !str.equals(StringFog.decrypt("J0zFvW6m0TQGdceocqDBOQ9zwqx8\n", "aiWryQvBo1U=\n")) ? (byte) -1 : (byte) 58;
                break;
            case 1118286493:
                b = !str.equals(f876) ? (byte) -1 : Ascii.RS;
                break;
            case 1139753057:
                b = !str.equals(StringFog.decrypt("6lgRJZeLwQrFXAw0\n", "qDliQNH5oG0=\n")) ? (byte) -1 : Ascii.CAN;
                break;
            case 1297340448:
                b = !str.equals(StringFog.decrypt("xAD8XnkpQaP5B+lXRzNGvugA7Uk=\n", "jW6IOwtaNco=\n")) ? (byte) -1 : Ascii.FF;
                break;
            case 1331885131:
                b = !str.equals(StringFog.decrypt("v0yYqX+9O2yQV5C7f6cl\n", "8yP5zRbTXC0=\n")) ? (byte) -1 : (byte) 33;
                break;
            case 1342927760:
                b = !str.equals(f886) ? (byte) -1 : (byte) 11;
                break;
            case 1357502028:
                b = !str.equals(StringFog.decrypt("Y++3B+s/Tk9N8JYF5TVhSA==\n", "IIDaaoRRBDo=\n")) ? (byte) -1 : Ascii.FS;
                break;
            case 1424096196:
                b = !str.equals(f888) ? (byte) -1 : (byte) 4;
                break;
            case 1492060322:
                b = !str.equals(f855) ? (byte) -1 : (byte) 65;
                break;
            case 1505622627:
                b = !str.equals(StringFog.decrypt("9BKtF01C8O76GrANTV7U+A==\n", "tnPDeSgwsYo=\n")) ? (byte) -1 : Base64.padSymbol;
                break;
            case 1664904176:
                b = !str.equals(f870) ? (byte) -1 : (byte) 47;
                break;
            case 1855930960:
                b = !str.equals(f884) ? (byte) -1 : Ascii.DC2;
                break;
            case 1884374718:
                b = !str.equals(f883) ? (byte) -1 : (byte) 19;
                break;
            case 2041991951:
                b = !str.equals(f887) ? (byte) -1 : (byte) 5;
                break;
            case 2073767153:
                b = !str.equals(f868) ? (byte) -1 : (byte) 51;
                break;
            case 2118015322:
                b = !str.equals(f878) ? (byte) -1 : Ascii.SUB;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return MBConfiguration.class;
            case 1:
                return MBridgeSDKFactory.class;
            case 2:
                return MBRewardVideoActivity.class;
            case 3:
                return AbstractJSActivity.class;
            case 4:
                return MBBaseActivity.class;
            case 5:
                return MBCommonActivity.class;
            case 6:
                return Campaign.class;
            case 7:
                return CampaignEx.class;
            case 8:
                return InterVideoOutListener.class;
            case 9:
                return InterstitialVideoListener.class;
            case 10:
                return RewardVideoListener.class;
            case 11:
                return MBInterstitialActivity.class;
            case 12:
                return InterstitialListener.class;
            case 13:
            case 14:
                return MBBannerView.class;
            case 15:
            case 16:
                return MBBannerWebView.class;
            case 17:
                return MBInterstitialHandler.class;
            case 18:
                return MBInterstitialVideoHandler.class;
            case 19:
                return MBRewardVideoHandler.class;
            case 20:
                return NativeListener.class;
            case 21:
                return NativeListener.NativeTrackingListener.class;
            case 22:
                return NativeListener.NativeAdListener.class;
            case 23:
                return CampaignUnit.class;
            case 24:
                return BaseFragment.class;
            case 25:
            case 26:
                return BrowserView.class;
            case 27:
                return WebViewFragment.class;
            case 28:
                return CommonJumpLoader.class;
            case 29:
            case 30:
                return MBImageView.class;
            case 31:
                return MBridgeSDK.class;
            case 32:
                return MBridgeConstans.class;
            case 33:
                return LoadingActivity.class;
            case 34:
                return IDownloadListener.class;
            case 35:
                return interstitial.class;
            case 36:
            case 37:
                return BaseWebView.class;
            case 38:
            case 39:
                return WindVaneWebView.class;
            case 40:
            case 41:
                return MBridgeVideoView.class;
            case 42:
            case 43:
                return MBridgeVastEndCardView.class;
            case 44:
            case 45:
                return MBridgeNativeEndCardView.class;
            case 46:
            case 47:
                return MBridgeClickCTAView.class;
            case 48:
            case 49:
                return MBridgeBaseView.class;
            case 50:
            case 51:
                return MBridgeClickMiniCardView.class;
            case 52:
            case 53:
                return MBridgeContainerView.class;
            case 54:
            case 55:
                return MBridgeH5EndCardView.class;
            case 56:
            case 57:
                return MBridgeLandingPageView.class;
            case 58:
            case 59:
                return MBridgePlayableView.class;
            case 60:
                return OnMBMediaViewListener.class;
            case 61:
                return BannerAdListener.class;
            case 62:
                return AbstractJSActivity.class;
            case 63:
            case 64:
                return DomainMBCommonActivity.class;
            case 65:
                return MBridgeIds.class;
            case 66:
                return RewardInfo.class;
            default:
                switch (str.hashCode()) {
                    case -1789471684:
                        b2 = !str.equals(f846) ? (byte) -1 : (byte) 8;
                        break;
                    case -1613020512:
                        b2 = !str.equals(f848) ? (byte) -1 : (byte) 6;
                        break;
                    case -1258619456:
                        b2 = !str.equals(f851) ? (byte) -1 : (byte) 3;
                        break;
                    case -828904331:
                        if (!str.equals(f849)) {
                            b2 = -1;
                        }
                        break;
                    case -765829320:
                        b2 = !str.equals(f844) ? (byte) -1 : (byte) 10;
                        break;
                    case -699577952:
                        b2 = !str.equals(f843) ? (byte) -1 : (byte) 11;
                        break;
                    case 450781617:
                        b2 = !str.equals(f847) ? (byte) -1 : (byte) 7;
                        break;
                    case 834115686:
                        b2 = !str.equals(f853) ? (byte) -1 : (byte) 1;
                        break;
                    case 1499766450:
                        b2 = !str.equals(f852) ? (byte) -1 : (byte) 2;
                        break;
                    case 1884374718:
                        b2 = !str.equals(f883) ? (byte) -1 : (byte) 0;
                        break;
                    case 2024253542:
                        b2 = !str.equals(f850) ? (byte) -1 : (byte) 4;
                        break;
                    case 2097161959:
                        b2 = !str.equals(f845) ? (byte) -1 : (byte) 9;
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                switch (b2) {
                    case 0:
                        return com.mbridge.msdk.newout.MBRewardVideoHandler.class;
                    case 1:
                        return MBBidRewardVideoHandler.class;
                    case 2:
                        return IMBRRewardVideoHandler.class;
                    case 3:
                        return com.mbridge.msdk.newout.RewardVideoListener.class;
                    case 4:
                    case 5:
                        return com.mbridge.msdk.config.activity.MBRewardVideoActivity.class;
                    case 6:
                    case 7:
                        return BaseActivity.class;
                    case 8:
                        return MIMManager.class;
                    case 9:
                        return FastKV.class;
                    case 10:
                        return SameMD5.class;
                    case 11:
                        return NewInterstitialListener.class;
                    default:
                        return null;
                }
        }
    }
}
