package com.ironsource.adqualitysdk.sdk.i;

import com.facebook.imagepipeline.transcoder.JpegTranscoderUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import kotlin.io.encoding.Base64;
import net.pubnative.lite.sdk.AdCache;
import net.pubnative.lite.sdk.HyBid;
import net.pubnative.lite.sdk.UserDataManager;
import net.pubnative.lite.sdk.api.RequestManager;
import net.pubnative.lite.sdk.auction.AdSourceConfig;
import net.pubnative.lite.sdk.auction.Auction;
import net.pubnative.lite.sdk.auction.HyBidAdSource;
import net.pubnative.lite.sdk.auction.VastTagAdSource;
import net.pubnative.lite.sdk.banner.presenter.BannerPresenterFactory;
import net.pubnative.lite.sdk.banner.presenter.MraidAdPresenter;
import net.pubnative.lite.sdk.banner.presenter.VastAdPresenter;
import net.pubnative.lite.sdk.browser.BrowserManager;
import net.pubnative.lite.sdk.interstitial.HyBidInterstitialAd;
import net.pubnative.lite.sdk.interstitial.HyBidInterstitialBroadcastReceiver;
import net.pubnative.lite.sdk.interstitial.HyBidInterstitialBroadcastSender;
import net.pubnative.lite.sdk.interstitial.PNInterstitialAd;
import net.pubnative.lite.sdk.interstitial.activity.HyBidInterstitialActivity;
import net.pubnative.lite.sdk.interstitial.activity.MraidInterstitialActivity;
import net.pubnative.lite.sdk.interstitial.activity.VastInterstitialActivity;
import net.pubnative.lite.sdk.interstitial.presenter.InterstitialPresenterDecorator;
import net.pubnative.lite.sdk.interstitial.presenter.InterstitialPresenterFactory;
import net.pubnative.lite.sdk.interstitial.presenter.MraidInterstitialPresenter;
import net.pubnative.lite.sdk.interstitial.presenter.VastInterstitialPresenter;
import net.pubnative.lite.sdk.models.Ad;
import net.pubnative.lite.sdk.models.AdData;
import net.pubnative.lite.sdk.models.AdExt;
import net.pubnative.lite.sdk.models.AdResponse;
import net.pubnative.lite.sdk.models.AdvertisingInfo;
import net.pubnative.lite.sdk.models.RemoteConfigAppInfo;
import net.pubnative.lite.sdk.models.VASTtag;
import net.pubnative.lite.sdk.mraid.MRAIDBanner;
import net.pubnative.lite.sdk.mraid.MRAIDInterstitial;
import net.pubnative.lite.sdk.mraid.MRAIDView;
import net.pubnative.lite.sdk.presenter.AdPresenterDecorator;
import net.pubnative.lite.sdk.presenter.PresenterFactory;
import net.pubnative.lite.sdk.rewarded.HyBidRewardedAd;
import net.pubnative.lite.sdk.rewarded.HyBidRewardedBroadcastReceiver;
import net.pubnative.lite.sdk.rewarded.HyBidRewardedBroadcastSender;
import net.pubnative.lite.sdk.rewarded.activity.HyBidRewardedActivity;
import net.pubnative.lite.sdk.rewarded.activity.VastRewardedActivity;
import net.pubnative.lite.sdk.rewarded.presenter.RewardedPresenterDecorator;
import net.pubnative.lite.sdk.rewarded.presenter.RewardedPresenterFactory;
import net.pubnative.lite.sdk.rewarded.presenter.VastRewardedPresenter;
import net.pubnative.lite.sdk.views.HyBidAdView;
import net.pubnative.lite.sdk.views.HyBidBannerAdView;
import net.pubnative.lite.sdk.views.HyBidLeaderboardAdView;
import net.pubnative.lite.sdk.views.HyBidMRectAdView;
import net.pubnative.lite.sdk.views.PNAPIContentInfoView;
import net.pubnative.lite.sdk.views.PNAdView;
import net.pubnative.lite.sdk.views.PNBannerAdView;
import net.pubnative.lite.sdk.views.PNMRectAdView;
import net.pubnative.lite.sdk.views.PNWebView;
import net.pubnative.lite.sdk.visibility.ImpressionManager;
import net.pubnative.lite.sdk.vpaid.PlayerInfo;
import net.pubnative.lite.sdk.vpaid.VideoAd;
import net.pubnative.lite.sdk.vpaid.VideoAdController;
import net.pubnative.lite.sdk.vpaid.VideoAdListener;
import net.pubnative.lite.sdk.vpaid.VideoAdView;
import net.pubnative.lite.sdk.vpaid.models.vast.ClickThrough;
import net.pubnative.lite.sdk.vpaid.models.vast.ClickTracking;
import net.pubnative.lite.sdk.vpaid.models.vast.Companion;
import net.pubnative.lite.sdk.vpaid.models.vast.CompanionAds;
import net.pubnative.lite.sdk.vpaid.models.vast.CompanionClickThrough;
import net.pubnative.lite.sdk.vpaid.models.vast.CompanionClickTracking;
import net.pubnative.lite.sdk.vpaid.models.vast.Creative;
import net.pubnative.lite.sdk.vpaid.models.vast.Creatives;
import net.pubnative.lite.sdk.vpaid.models.vast.InLine;
import net.pubnative.lite.sdk.vpaid.models.vast.MediaFile;
import net.pubnative.lite.sdk.vpaid.models.vast.MediaFiles;
import net.pubnative.lite.sdk.vpaid.models.vast.StaticResource;
import net.pubnative.lite.sdk.vpaid.models.vast.VASTAdTagURI;
import net.pubnative.lite.sdk.vpaid.models.vast.Vast;
import net.pubnative.lite.sdk.vpaid.models.vast.VastAdSource;
import net.pubnative.lite.sdk.vpaid.models.vast.VideoClicks;
import net.pubnative.lite.sdk.vpaid.models.vast.Wrapper;
import net.pubnative.lite.sdk.vpaid.models.vpaid.CreativeParams;
import net.pubnative.lite.sdk.vpaid.response.AdParams;
import net.pubnative.lite.sdk.vpaid.response.VastProcessor;
import net.pubnative.lite.sdk.vpaid.vast.ViewControllerVast;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᵏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1023 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f3053 = StringFog.decrypt("ljAY0CfRGP6aMAI=\n", "8VVskVehTJE=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f3052 = StringFog.decrypt("PyWaJarnSBszMp4pueNVPjI=\n", "VlbIQN2GOn8=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f3051 = StringFog.decrypt("bFwSC1vbxb9eXSo0QcvFvnpL\n", "HzlmXTK/oNA=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f3050 = StringFog.decrypt("fpdN/A37hD13\n", "GfI5vWmx91I=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f3049 = StringFog.decrypt("j1rXWsAJGeqJS8ptwQMP\n", "6D+jG6RKa48=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f3048 = StringFog.decrypt("pGPr0GDuoSW3\n", "wwafkQS4wFY=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f3047 = StringFog.decrypt("IoVOnUkk7IEgqV4=\n", "ReA63C1+g+8=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f3046 = StringFog.decrypt("we6CQgfCgy/H\n", "pov2A2OP5ls=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f3045 = StringFog.decrypt("WkJwrkMMGFtYUw==\n", "PScE7ydNayg=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f3044 = StringFog.decrypt("ChusDFQw+GUOEbY+\n", "bX7YTTBynQQ=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f3043 = StringFog.decrypt("HKUvMHPIcUsetA4Dew==\n", "e8BbcReJAjg=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f3042 = StringFog.decrypt("YsiyDUqGvjJk5bIhQg==\n", "Ba3GTC7C30Y=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f3041 = StringFog.decrypt("UPZVIuHJPT9W2VI=\n", "N5MhY4WNXEs=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f3040 = StringFog.decrypt("LauO+z3k2lUrm4jW\n", "Ss76ulmguyE=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f3039 = StringFog.decrypt("CM75psHLGLQO+PmVzOEehgbO4YM=\n", "b6uN56WPecA=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f3038 = StringFog.decrypt("DRb/xpuX3U04Df7CgLPtQwcX7sKBl/s=\n", "bmSap+/yiQ8=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f3037 = StringFog.decrypt("FzIU0S1LHc4ROhPDPWkV0hc=\n", "cFdgkEkbfLw=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f3036 = StringFog.decrypt("OY959UjNWxA/h379SA==\n", "XuoNtCydOmI=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f3035 = StringFog.decrypt("n4LE8CWFijWZisPnKLGOKKqC1NgzsIgzrZXc\n", "+OewsUHV60c=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f3034 = StringFog.decrypt("8kOn/bF4lBb0S6D5u0y2BedCgdmxQYcB9lKGzrk=\n", "lSbTvNUo9WQ=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f3033 = StringFog.decrypt("SuOYS30/tIZM659ccAuwm27qhWlyHA==\n", "LYbsChlv1fQ=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f3032 = StringFog.decrypt("bA5ZLpzcFAdqBl4qlug2FHkPbgOR7x4G\n", "C2stb/iMdXU=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f3031 = StringFog.decrypt("ENkeat+YX/QW0Rl90qxb6THVBk7uulL1O9UZXw==\n", "d7xqK7vIPoY=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f3030 = StringFog.decrypt("CVGNxV+Ctc8PWYrBVbaX3BxQrPZXnr3OGg==\n", "bjT5hDvS1L0=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f3029 = StringFog.decrypt("FvhYw9iTGGoQ8F8=\n", "cZ0sgrzDeRg=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f3028 = StringFog.decrypt("2JMxT1caOq78mix6VQ0crdaVLk1WDDC02J4=\n", "v/ZFGT5+X8E=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f3027 = StringFog.decrypt("ywdtOjxBIg3vDnAPPlYEDsUBcjgnRCQJxQx+IDxWMw==\n", "rGIZbFUlR2I=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f3026 = StringFog.decrypt("zEb0dvKsFavFSu9b3q0MqcB36EfytAKi\n", "qyOANZ3BZco=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f3025 = StringFog.decrypt("zDlQOmCtZhfCKkE6faV3AsU1SxdTrHQ=\n", "q1wkeRLIB2M=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f3024 = StringFog.decrypt("ktuBWznK9QeQ/Yd3NtL1H5DN\n", "9b71ElemnGk=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f3023 = StringFog.decrypt("81x6e2KbieTwamFYcYuY5uZcb1lqnpjW\n", "lDkOLQPo/aU=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f3022 = StringFog.decrypt("Uv2tGQqgNANz8bUxO6ElFg==\n", "NZjZVG/EXWI=\n");

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f3021 = StringFog.decrypt("FR0ngcyDnnoRKjah15eYcBcsNqrM\n", "cnhT0rji6hM=\n");

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f3020 = StringFog.decrypt("Ab3IjIjZQ7EFitmsk81FuwObzrqdzF6uA4zFr5k=\n", "Zti83/y4N9g=\n");

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static final String f3019 = StringFog.decrypt("XKwgfDZfdcZeuxdZIV9x302sJw==\n", "O8lUK0Q+BbY=\n");

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static final String f3018 = StringFog.decrypt("urGqKJzHMiS4pog+vfIDMIm1uSq87w==\n", "3dTef+6mQlQ=\n");

    /* JADX INFO: renamed from: ᕄ, reason: contains not printable characters */
    public static final String f3017 = StringFog.decrypt("kz5p3JjGTTKdLXjPi9FNK4cYb/qL10UwkR9864s=\n", "9Fsdn+qjLEY=\n");

    /* JADX INFO: renamed from: ᕃ, reason: contains not printable characters */
    public static final String f3016 = StringFog.decrypt("5SGiTOoo09TrMrNf+T/TzfEBuHnxP93O7yG4e84swNM=\n", "gkTWD5hNsqA=\n");

    /* JADX INFO: renamed from: ᕂ, reason: contains not printable characters */
    public static final String f3015 = StringFog.decrypt("xEkfLA4=\n", "jDBdRWroJSI=\n");

    /* JADX INFO: renamed from: ᔽ, reason: contains not printable characters */
    public static final String f3014 = StringFog.decrypt("Pa8do0DtFQ==\n", "fMtewiOFcGo=\n");

    /* JADX INFO: renamed from: ᔺ, reason: contains not printable characters */
    public static final String f3013 = StringFog.decrypt("hCPTxLIHjnCcMdjXkQOI\n", "0VC2tvZm+hE=\n");

    /* JADX INFO: renamed from: ᔹ, reason: contains not printable characters */
    public static final String f3012 = StringFog.decrypt("g1LPOU4Syi+lUfIqRQDeI7g=\n", "yj+/SythuUY=\n");

    /* JADX INFO: renamed from: ᔲ, reason: contains not printable characters */
    public static final String f3011 = StringFog.decrypt("QDwpGnkpD4JzNzkIeSg=\n", "EllYbxxae88=\n");

    /* JADX INFO: renamed from: ᔱ, reason: contains not printable characters */
    public static final String f3010 = StringFog.decrypt("2QViC/13l7zbDl8C4WI=\n", "mGExZIgF9Nk=\n");

    /* JADX INFO: renamed from: ᓮ, reason: contains not printable characters */
    public static final String f3009 = StringFog.decrypt("SduKIw+T54xu17opDg==\n", "AaLISmvSg98=\n");

    /* JADX INFO: renamed from: ᐱ, reason: contains not printable characters */
    public static final String f3008 = StringFog.decrypt("eV+k8eRJ72JLbbjwwkvt\n", "Lz7XhbAoiCM=\n");

    /* JADX INFO: renamed from: Ꮭ, reason: contains not printable characters */
    public static final String f3007 = StringFog.decrypt("tWAdP96zXw==\n", "9BV+S7fcMTE=\n");

    /* JADX INFO: renamed from: Ꮧ, reason: contains not printable characters */
    public static final String f3006 = StringFog.decrypt("uQ6LeqbPahieHIB6t9hILJoMkXuxxA==\n", "+2/lFMO9Omo=\n");

    /* JADX INFO: renamed from: პ, reason: contains not printable characters */
    public static final String f3005 = StringFog.decrypt("LjVA3Jg8ZVMRIlLQkglkcQ==\n", "Y0chtfx9AQM=\n");

    /* JADX INFO: renamed from: ე, reason: contains not printable characters */
    public static final String f3004 = StringFog.decrypt("cT60pfGnL9pCLKK/xKYN\n", "J1/H0bDDf6g=\n");

    /* JADX INFO: renamed from: ງ, reason: contains not printable characters */
    public static final String f3003 = StringFog.decrypt("iFBu+1X/ZYmrTGDrQ+g=\n", "yiIBjCaaF8Q=\n");

    /* JADX INFO: renamed from: อ, reason: contains not printable characters */
    public static final String f3002 = StringFog.decrypt("BqJKTRYI/zMrqXtQGzX4JiKabA==\n", "TtsIJHJBkUc=\n");

    /* JADX INFO: renamed from: ม, reason: contains not printable characters */
    public static final String f3001 = StringFog.decrypt("LPVTw8Gngv8B/mLezJqF6gjOY8XEio/qF/hDz8aLhf0B/g==\n", "ZIwRqqXu7Is=\n");

    /* JADX INFO: renamed from: น, reason: contains not printable characters */
    public static final String f3000 = StringFog.decrypt("TyGCShEGGdFiKrNXHDsexGsaskwUKxTEdCyTRhsrEtc=\n", "B1jAI3VPd6U=\n");

    /* JADX INFO: renamed from: ต, reason: contains not printable characters */
    public static final String f2999 = StringFog.decrypt("c4dpgBAD4sdXoFSHBQrR0A==\n", "I8kg7mRmkLQ=\n");

    /* JADX INFO: renamed from: ฑ, reason: contains not printable characters */
    public static final String f2998 = StringFog.decrypt("QfMQ0J7Fe1R89AXZvMRqTm3zENCe8mpeZ+8FwYPE\n", "CJ1ktey2Dz0=\n");

    /* JADX INFO: renamed from: ঢ়, reason: contains not printable characters */
    public static final String f2997 = StringFog.decrypt("ApyoyycVMuo/m73CBRQj8C6cqMsnICfgP52u1w==\n", "S/LcrlVmRoM=\n");

    /* JADX INFO: renamed from: ষ, reason: contains not printable characters */
    public static final String f2996 = StringFog.decrypt("XXK+YR+V1N51cqx8EqjTy3xQrW0IudTedXI=\n", "EADfCHvcuqo=\n");

    /* JADX INFO: renamed from: ঘ, reason: contains not printable characters */
    public static final String f2995 = StringFog.decrypt("v9Ds7BXIW9GbwuvxKM9O2LnD+us5yFvRmw==\n", "6bGfmFymL7Q=\n");

    /* JADX INFO: renamed from: খ, reason: contains not printable characters */
    public static final String f2994 = StringFog.decrypt("/6dxbhhtU6zwtmw2DTZdq+WnKzMMcx+r/7ZgMhtsWLb4o2luCXtFq+ercTlGUEiA+KZMLhx9Q7Hl\nq3EpCXRwoeWrcykcYQ==\n", "kcIFQGgYMcI=\n");

    /* JADX INFO: renamed from: এ, reason: contains not printable characters */
    public static final String f2993 = StringFog.decrypt("WfiKu/Z6hEd087um+0eDUn3Aq6b7RYNHaA==\n", "EYHI0pIz6jM=\n");

    /* JADX INFO: renamed from: ऱ, reason: contains not printable characters */
    public static final String f2992 = StringFog.decrypt("nB230cobo2STDKqJ30CtY4Yd7YzeBe9jnAymjckaqH6bGa/R2w21Y4QRt4aUI7NrmxyKkc4Ls3mG\nEbeW2wKAaYYRtZbOFw==\n", "8njD/7puwQo=\n");

    /* JADX INFO: renamed from: ܟ, reason: contains not printable characters */
    public static final String f2991 = StringFog.decrypt("708VVWzsn7jHTwdIYdGYrc58F0hh05i42w==\n", "oj10PAil8cw=\n");

    /* JADX INFO: renamed from: ܘ, reason: contains not printable characters */
    public static final String f2990 = StringFog.decrypt("UuHiK+SfueRd8P9z8cS340jhuHbwgfXjUvDzd+eesv5V5for9Ymv40rt4ny6vLr5SM34cfGYqP5V\n8P9k+Ku4/lXy/3Ht\n", "PISWBZTq24o=\n");

    /* JADX INFO: renamed from: ے, reason: contains not printable characters */
    public static final String f2989 = StringFog.decrypt("6bdXFTI2oiLNpVAIDzG3K/61UAgNMaI+\n", "v9YkYXtY1kc=\n");

    /* JADX INFO: renamed from: ۉ, reason: contains not printable characters */
    public static final String f2988 = StringFog.decrypt("9Es=\n", "tS/IIpWdqZs=\n");

    /* JADX INFO: renamed from: ۅ, reason: contains not printable characters */
    public static final String f2987 = StringFog.decrypt("Ud7i2qsj\n", "ELqmu99CaMM=\n");

    /* JADX INFO: renamed from: ڑ, reason: contains not printable characters */
    public static final String f2986 = StringFog.decrypt("jPHACG4=\n", "zZWFcBoXr4E=\n");

    /* JADX INFO: renamed from: پ, reason: contains not printable characters */
    public static final String f2985 = StringFog.decrypt("KfVX7MPQ7g8b9A==\n", "aJEFibCggWE=\n");

    /* JADX INFO: renamed from: ٽ, reason: contains not printable characters */
    public static final String f2984 = StringFog.decrypt("ka6jhd7e96y5pLKpwszx\n", "0MrV4Kyqnt8=\n");

    /* JADX INFO: renamed from: ث, reason: contains not printable characters */
    public static final String f2983 = StringFog.decrypt("g1etpq5oY2i/VKmum31QTr9Urw==\n", "0TLAydoNIAc=\n");

    /* JADX INFO: renamed from: ת, reason: contains not printable characters */
    public static final String f2982 = StringFog.decrypt("+hERgaWplw==\n", "rFBC1dHI8NQ=\n");

    /* JADX INFO: renamed from: ק, reason: contains not printable characters */
    public static final String f2981 = StringFog.decrypt("EXYQALMZzz8r\n", "XCRRSfdPplo=\n");

    /* JADX INFO: renamed from: פ, reason: contains not printable characters */
    public static final String f2980 = StringFog.decrypt("h/AVB2D6jIyv0Cc6TceLmaY=\n", "yqJUTiSz4vg=\n");

    /* JADX INFO: renamed from: ս, reason: contains not printable characters */
    public static final String f2979 = StringFog.decrypt("5caxjzr+BHDG8YI=\n", "qJTwxn68ZR4=\n");

    /* JADX INFO: renamed from: ո, reason: contains not printable characters */
    public static final String f2978 = StringFog.decrypt("IfcUHc3/xL8U9jYrze/OowHnKx0=\n", "YJNEb6iModE=\n");

    /* JADX INFO: renamed from: յ, reason: contains not printable characters */
    public static final String f2977 = StringFog.decrypt("WoB0fCQHAvl4tHBsNQYE5Q==\n", "CvIRD0Fpdpw=\n");

    /* JADX INFO: renamed from: Ն, reason: contains not printable characters */
    public static final String f2976 = StringFog.decrypt("HHjdCHO2u6s1c/sEc6W6\n", "VAGfYRfk3tw=\n");

    /* JADX INFO: renamed from: Ԇ, reason: contains not printable characters */
    public static final String f2975 = StringFog.decrypt("xV8Tn6gqx0zsVDWTqDrQVOxCMpe/DPBe7kM4gKkK\n", "jSZR9sx4ojs=\n");

    /* JADX INFO: renamed from: Ӵ, reason: contains not printable characters */
    public static final String f2974 = StringFog.decrypt("Gt4qax24FvAz1QxnHagB6DPDC2MKniDiPMMNcA==\n", "UqdoAnnqc4c=\n");

    /* JADX INFO: renamed from: ӟ, reason: contains not printable characters */
    public static final String f2973 = StringFog.decrypt("LywZxl1MTxYtOwvUSkZeFw8NC8RAWksGEjs=\n", "fUlupy8oKnI=\n");

    /* JADX INFO: renamed from: Ҭ, reason: contains not printable characters */
    public static final String f2972 = StringFog.decrypt("1M4WzlY0FXLW2QTcQT4Ec/TtAMxQPwJv\n", "hqthryRQcBY=\n");

    /* JADX INFO: renamed from: Ғ, reason: contains not printable characters */
    public static final String f2971 = StringFog.decrypt("Wk61hKNb4zF+S6OUoUzxI2lBspWD\n", "DC/G8PE+lFA=\n");

    /* JADX INFO: renamed from: ѵ, reason: contains not printable characters */
    public static final String f2970 = StringFog.decrypt("ATrC9akk23cOK9+tvH/VcBs6mKi9OpdrCijXqb003TcOPMKyrzjNYEEXz5mwNet8GD7Ev7w1+Hob\nNsCyrSg=\n", "b1+229lRuRk=\n");

    /* JADX INFO: renamed from: п, reason: contains not printable characters */
    public static final String f2969 = StringFog.decrypt("CWwaedIDi/kgZzx10hCN+ihjMWTP\n", "QRVYELZR7o4=\n");

    /* JADX INFO: renamed from: н, reason: contains not printable characters */
    public static final String f2968 = StringFog.decrypt("LLYiw1R0Ldcjpz+bQS8j0Da2eJ5AamHLJ6Q3n0BkK5cjsCKEUmg7wGyFN55QUyrOI6EyiEBALM0r\npT+ZXQ==\n", "QtNW7SQBT7k=\n");

    /* JADX INFO: renamed from: У, reason: contains not printable characters */
    public static final String f2967 = StringFog.decrypt("lf88EpBz4Jmx+ioCg3XjkbX3Ox8=\n", "w55PZsIWl/g=\n");

    /* JADX INFO: renamed from: С, reason: contains not printable characters */
    public static final String f2966 = StringFog.decrypt("otuIbpPF/jE=\n", "8pXJCsWsm0Y=\n");

    /* JADX INFO: renamed from: Ϲ, reason: contains not printable characters */
    public static final String f2965 = StringFog.decrypt("ilcXDBF4O22rSyI=\n", "wi5VZXU5Xzs=\n");

    /* JADX INFO: renamed from: ϵ, reason: contains not printable characters */
    public static final String f2964 = StringFog.decrypt("xVkG3zxoL0zjRTb3PHwnR/o=\n", "jSBEtlgqTiI=\n");

    /* JADX INFO: renamed from: ϯ, reason: contains not printable characters */
    public static final String f2963 = StringFog.decrypt("1Pwe4GoGDUP44C7rYSsaRt3hCuBrPQ==\n", "nIVciQ5KaCI=\n");

    /* JADX INFO: renamed from: Ϯ, reason: contains not printable characters */
    public static final String f2962 = StringFog.decrypt("Q1mGNhw68khoVIU7Lh7FWg==\n", "CyDEX3h3oC0=\n");

    /* JADX INFO: renamed from: ϝ, reason: contains not printable characters */
    public static final String f2961 = StringFog.decrypt("ogy9bQZe6wyGJ5JJBnPiDaQrmUo=\n", "8kL8PU8dhGI=\n");

    /* JADX INFO: renamed from: ϙ, reason: contains not printable characters */
    public static final String f2960 = StringFog.decrypt("smRGS13qqzqjTlJDVvM=\n", "4ioEKjOEzkg=\n");

    /* JADX INFO: renamed from: Λ, reason: contains not printable characters */
    public static final String f2959 = StringFog.decrypt("Yy1/tCXae4pXNVuDNw==\n", "M2My5kC5D8s=\n");

    /* JADX INFO: renamed from: Κ, reason: contains not printable characters */
    public static final String f2958 = StringFog.decrypt("V7p5UimGLFRw\n", "B/QuN0vQRTE=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f2957 = StringFog.decrypt("CbgGI/qu7Q==\n", "X9FiRpXviTQ=\n");

    /* JADX INFO: renamed from: ʜ, reason: contains not printable characters */
    public static final String f2956 = StringFog.decrypt("MyTa3Z3QZ08MPsrdnPRx\n", "ZU2+uPKRAwM=\n");

    /* JADX INFO: renamed from: Ȳ, reason: contains not printable characters */
    public static final String f2955 = StringFog.decrypt("tb7jTMd3uRSKsvA=\n", "49eHKag23UI=\n");

    /* JADX INFO: renamed from: ȝ, reason: contains not printable characters */
    public static final String f2954 = StringFog.decrypt("zY5Ct15/0hD+nEKsfA==\n", "m+8xww4NvXM=\n");

    /* JADX INFO: renamed from: ƈ, reason: contains not printable characters */
    public static final String f2953 = StringFog.decrypt("CrsxkkQuFis8uA==\n", "WtdQ6yFcX0U=\n");

    /* JADX INFO: renamed from: Ɔ, reason: contains not printable characters */
    public static final String f2952 = StringFog.decrypt("LzUrG5Ve+EQCPhoGmGP/UQsNDT6YZOJVCSkb\n", "Z0xpcvEXljA=\n");

    /* JADX INFO: renamed from: Ť, reason: contains not printable characters */
    public static final String f2951 = StringFog.decrypt("NI3X2MYr4tAdhvHUxjjj6xWH4dTMHPU=\n", "fPSVsaJ5h6c=\n");

    /* JADX INFO: renamed from: ţ, reason: contains not printable characters */
    public static final String f2950 = StringFog.decrypt("vFFGFlyB3sedTXMzUbPO9JpNdg==\n", "9CgEfzjAupE=\n");

    /* JADX INFO: renamed from: ō, reason: contains not printable characters */
    public static final String f2949 = StringFog.decrypt("4fxydLNPV0HR8k1uo09WZcc=\n", "tb4kHdcqOAA=\n");

    /* JADX INFO: renamed from: Ł, reason: contains not printable characters */
    public static final String f2948 = StringFog.decrypt("GFP5jonHVEM=\n", "WTep7/umOTA=\n");

    /* JADX INFO: renamed from: Ĵ, reason: contains not printable characters */
    public static final String f2947 = StringFog.decrypt("O8WJklqXRs8fw4CJfIp+2h7Y\n", "bazs5Rn4KLs=\n");

    /* JADX INFO: renamed from: ﾓ, reason: contains not printable characters */
    public static final String f3072 = StringFog.decrypt("93YKVfwf6sHOcRpC/DLi59M=\n", "oR9uMJNejoI=\n");

    /* JADX INFO: renamed from: ﾊ, reason: contains not printable characters */
    public static final String f3071 = StringFog.decrypt("+6ecfwBWpCzOpYs=\n", "rc74Gm8VyEU=\n");

    /* JADX INFO: renamed from: ﾁ, reason: contains not printable characters */
    public static final String f3070 = StringFog.decrypt("yXE34XN9nlHlaDnq\n", "ih1eghgp9iM=\n");

    /* JADX INFO: renamed from: ｽ, reason: contains not printable characters */
    public static final String f3069 = StringFog.decrypt("VUo94R+EjRJ1TT3sEw==\n", "FiZUgnTQ/3M=\n");

    /* JADX INFO: renamed from: ｹ, reason: contains not printable characters */
    public static final String f3068 = StringFog.decrypt("JEOJqSh6ha8J\n", "Zyzk2UkU7MA=\n");

    /* JADX INFO: renamed from: ｸ, reason: contains not printable characters */
    public static final String f3067 = StringFog.decrypt("V7rsRHcGx6d6lOVH\n", "FNWBNBZorsg=\n");

    /* JADX INFO: renamed from: ｷ, reason: contains not printable characters */
    public static final String f3066 = StringFog.decrypt("Yyj6Wov4WRBOBPtDif1kF1Io4k2C\n", "IEeXKuqWMH8=\n");

    /* JADX INFO: renamed from: ｳ, reason: contains not printable characters */
    public static final String f3065 = StringFog.decrypt("caXCSyrz/ZVcicNSKPbAiFOpxFIl+g==\n", "MsqvO0udlPo=\n");

    /* JADX INFO: renamed from: ｦ, reason: contains not printable characters */
    public static final String f3064 = StringFog.decrypt("LvEhTYjVaqA=\n", "bYNELPy8HMU=\n");

    /* JADX INFO: renamed from: ｓ, reason: contains not printable characters */
    public static final String f3063 = StringFog.decrypt("wmCbSzd4Hdvy\n", "gRL+KkMRa74=\n");

    /* JADX INFO: renamed from: ｒ, reason: contains not printable characters */
    public static final String f3062 = StringFog.decrypt("SS4DicJ0\n", "AEBP4KwR440=\n");

    /* JADX INFO: renamed from: ｎ, reason: contains not printable characters */
    public static final String f3061 = StringFog.decrypt("DemYNtSHTzMu+ogn\n", "W4jrQpXjHFw=\n");

    /* JADX INFO: renamed from: ｌ, reason: contains not printable characters */
    public static final String f3060 = StringFog.decrypt("8sJe6s984G/a\n", "v6c6g646iQM=\n");

    /* JADX INFO: renamed from: Ｉ, reason: contains not printable characters */
    public static final String f3059 = StringFog.decrypt("budIcBDvJc1G8Q==\n", "I4IsGXGpTKE=\n");

    /* JADX INFO: renamed from: Ｆ, reason: contains not printable characters */
    public static final String f3058 = StringFog.decrypt("7UfoWlt7SAjNXPxcUX0=\n", "vjOJLjIYGm0=\n");

    /* JADX INFO: renamed from: ﻢ, reason: contains not printable characters */
    public static final String f3057 = StringFog.decrypt("CAa0OA==\n", "XmfHTPPUEXA=\n");

    /* JADX INFO: renamed from: ﻌ, reason: contains not printable characters */
    public static final String f3056 = StringFog.decrypt("j3tdP8zUOg==\n", "2Ak8T7yxSNQ=\n");

    /* JADX INFO: renamed from: ﻋ, reason: contains not printable characters */
    public static final String f3055 = StringFog.decrypt("yDHYcSze9Xz5Jdls\n", "nnCLJW26oR0=\n");

    /* JADX INFO: renamed from: ﺧ, reason: contains not printable characters */
    public static final String f3054 = StringFog.decrypt("aU/jNBZhSud6XPQ0D3s=\n", "Kj2GVWIIPII=\n");

    public C1023(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        return HyBid.getHyBidVersion();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f3053, new C0977(this));
        map.put(f3052, new C0563(this));
        map.put(f3051, new C0431(this));
        map.put(f3050, new C1331(this));
        map.put(f3049, new C1306(this));
        map.put(f3048, new C1285(this));
        map.put(f3047, new C1280(this));
        map.put(f3046, new C1273(this));
        map.put(f3045, new C1215(this));
        map.put(f3044, new C1040(this));
        map.put(f3043, new C1018(this));
        map.put(f3042, new C1017(this));
        map.put(f3041, new C1013(this));
        map.put(f3040, new C1011(this));
        map.put(f3039, new C1009(this));
        map.put(f3038, new C1006(this));
        map.put(f3037, new C0994(this));
        map.put(f3036, new C0993(this));
        map.put(f3035, new C0989(this));
        map.put(f3034, new C0898(this));
        map.put(f3033, new C0861(this));
        map.put(f3032, new C0857(this));
        map.put(f3031, new C0822(this));
        map.put(f3030, new C0804(this));
        map.put(f3029, new C0760(this));
        map.put(f3028, new C0745(this));
        map.put(f3027, new C0704(this));
        map.put(f3026, new C0671(this));
        map.put(f3025, new C0652(this));
        map.put(f3024, new C0556(this));
        map.put(f3023, new C0526(this));
        map.put(f3022, new C0479(this));
        map.put(f3021, new C0475(this));
        map.put(f3020, new C0460(this));
        map.put(f3019, new C0459(this));
        map.put(f3018, new C0450(this));
        map.put(f3017, new C0448(this));
        map.put(f3016, new C0434(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0418  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -2115104349:
                b = !str.equals(f2955) ? (byte) -1 : (byte) 60;
                break;
            case -2101083431:
                if (str.equals(f3062)) {
                    b = 79;
                    break;
                }
                break;
            case -2095699225:
                if (str.equals(f2989)) {
                    b = Ascii.SUB;
                    break;
                }
                break;
            case -2049897434:
                if (str.equals(f3071)) {
                    b = 70;
                    break;
                }
                break;
            case -2030915791:
                if (str.equals(f2968)) {
                    b = 47;
                    break;
                }
                break;
            case -2022878658:
                if (str.equals(f3011)) {
                    b = 4;
                    break;
                }
                break;
            case -1973009238:
                if (str.equals(f3061)) {
                    b = 80;
                    break;
                }
                break;
            case -1867123455:
                if (str.equals(f2970)) {
                    b = 45;
                    break;
                }
                break;
            case -1758764491:
                if (str.equals(f3054)) {
                    b = 87;
                    break;
                }
                break;
            case -1741983831:
                if (str.equals(f2948)) {
                    b = 67;
                    break;
                }
                break;
            case -1692490108:
                if (str.equals(f3063)) {
                    b = 78;
                    break;
                }
                break;
            case -1668741680:
                if (str.equals(f2995)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case -1474059205:
                if (str.equals(f2958)) {
                    b = 57;
                    break;
                }
                break;
            case -1454339106:
                if (str.equals(f3000)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case -1305745411:
                if (str.equals(f2976)) {
                    b = 39;
                    break;
                }
                break;
            case -1042733280:
                if (str.equals(f3010)) {
                    b = 5;
                    break;
                }
                break;
            case -1040143378:
                if (str.equals(f3005)) {
                    b = 10;
                    break;
                }
                break;
            case -1034806157:
                if (str.equals(f3056)) {
                    b = 85;
                    break;
                }
                break;
            case -1007287447:
                if (str.equals(f2969)) {
                    b = 46;
                    break;
                }
                break;
            case -917597044:
                if (str.equals(f2992)) {
                    b = Ascii.ETB;
                    break;
                }
                break;
            case -889171374:
                if (str.equals(f2991)) {
                    b = Ascii.CAN;
                    break;
                }
                break;
            case -844922724:
                if (str.equals(f2981)) {
                    b = 34;
                    break;
                }
                break;
            case -801627293:
                if (str.equals(f2979)) {
                    b = 36;
                    break;
                }
                break;
            case -747024196:
                if (str.equals(f2974)) {
                    b = 41;
                    break;
                }
                break;
            case -729230458:
                if (str.equals(f2954)) {
                    b = Base64.padSymbol;
                    break;
                }
                break;
            case -709708726:
                if (str.equals(f3009)) {
                    b = 6;
                    break;
                }
                break;
            case -617879491:
                if (str.equals(f3070)) {
                    b = 71;
                    break;
                }
                break;
            case -594285390:
                if (str.equals(f2956)) {
                    b = 59;
                    break;
                }
                break;
            case -589715152:
                if (str.equals(f2961)) {
                    b = 54;
                    break;
                }
                break;
            case -587420703:
                if (str.equals(f3055)) {
                    b = 86;
                    break;
                }
                break;
            case -567645543:
                if (str.equals(f2963)) {
                    b = 52;
                    break;
                }
                break;
            case -520974940:
                if (str.equals(f2985)) {
                    b = Ascii.RS;
                    break;
                }
                break;
            case -514201671:
                if (str.equals(f3004)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case -385055469:
                if (str.equals(f3059)) {
                    b = 82;
                    break;
                }
                break;
            case -348198615:
                if (str.equals(f3066)) {
                    b = 75;
                    break;
                }
                break;
            case -242952691:
                if (str.equals(f2999)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case -232966702:
                if (str.equals(f2984)) {
                    b = Ascii.US;
                    break;
                }
                break;
            case -217201711:
                if (str.equals(f2951)) {
                    b = SignedBytes.MAX_POWER_OF_TWO;
                    break;
                }
                break;
            case -205981873:
                if (str.equals(f2953)) {
                    b = 62;
                    break;
                }
                break;
            case -150968480:
                if (str.equals(f3060)) {
                    b = 81;
                    break;
                }
                break;
            case -133293208:
                if (str.equals(f2950)) {
                    b = 65;
                    break;
                }
                break;
            case -114588646:
                if (str.equals(f3072)) {
                    b = 69;
                    break;
                }
                break;
            case 2115:
                if (str.equals(f2988)) {
                    b = Ascii.ESC;
                    break;
                }
                break;
            case 2658924:
                if (str.equals(f3057)) {
                    b = 84;
                    break;
                }
                break;
            case 22955995:
                if (str.equals(f2959)) {
                    b = 56;
                    break;
                }
                break;
            case 63078110:
                if (str.equals(f2986)) {
                    b = Ascii.GS;
                    break;
                }
                break;
            case 70165004:
                if (str.equals(f3015)) {
                    b = 0;
                    break;
                }
                break;
            case 152629510:
                if (str.equals(f2966)) {
                    b = 49;
                    break;
                }
                break;
            case 254077974:
                if (str.equals(f2978)) {
                    b = 37;
                    break;
                }
                break;
            case 271735736:
                if (str.equals(f3013)) {
                    b = 2;
                    break;
                }
                break;
            case 282218207:
                if (str.equals(f2998)) {
                    b = 17;
                    break;
                }
                break;
            case 287435653:
                if (str.equals(f3003)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case 353872196:
                if (str.equals(f3012)) {
                    b = 3;
                    break;
                }
                break;
            case 378666444:
                if (str.equals(f3008)) {
                    b = 7;
                    break;
                }
                break;
            case 424904237:
                if (str.equals(f2947)) {
                    b = 68;
                    break;
                }
                break;
            case 441957133:
                if (str.equals(f2962)) {
                    b = 53;
                    break;
                }
                break;
            case 476474561:
                if (str.equals(f2994)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case 482776408:
                if (str.equals(f3001)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case 485976319:
                if (str.equals(f3014)) {
                    b = 1;
                    break;
                }
                break;
            case 504900231:
                if (str.equals(f2993)) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case 591135468:
                if (str.equals(f3068)) {
                    b = 73;
                    break;
                }
                break;
            case 606183598:
                if (str.equals(f2997)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case 676623548:
                if (str.equals(f3058)) {
                    b = 83;
                    break;
                }
                break;
            case 767767497:
                if (str.equals(f2967)) {
                    b = 48;
                    break;
                }
                break;
            case 789926062:
                if (str.equals(f3006)) {
                    b = 9;
                    break;
                }
                break;
            case 862687632:
                if (str.equals(f2972)) {
                    b = 43;
                    break;
                }
                break;
            case 956069326:
                if (str.equals(f2982)) {
                    b = 33;
                    break;
                }
                break;
            case 1002796579:
                if (str.equals(f3007)) {
                    b = 8;
                    break;
                }
                break;
            case 1044987291:
                if (str.equals(f3002)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case 1150879268:
                if (str.equals(f3067)) {
                    b = 74;
                    break;
                }
                break;
            case 1164559907:
                if (str.equals(f2980)) {
                    b = 35;
                    break;
                }
                break;
            case 1199380782:
                if (str.equals(f2971)) {
                    b = 44;
                    break;
                }
                break;
            case 1228519789:
                if (str.equals(f2990)) {
                    b = Ascii.EM;
                    break;
                }
                break;
            case 1241891335:
                if (str.equals(f2983)) {
                    b = 32;
                    break;
                }
                break;
            case 1250739860:
                if (str.equals(f2965)) {
                    b = 50;
                    break;
                }
                break;
            case 1296210799:
                if (str.equals(f2952)) {
                    b = 63;
                    break;
                }
                break;
            case 1373883333:
                if (str.equals(f2996)) {
                    b = 19;
                    break;
                }
                break;
            case 1402445010:
                if (str.equals(f2960)) {
                    b = 55;
                    break;
                }
                break;
            case 1506578400:
                if (str.equals(f2964)) {
                    b = 51;
                    break;
                }
                break;
            case 1521679714:
                if (str.equals(f2977)) {
                    b = 38;
                    break;
                }
                break;
            case 1607572150:
                if (str.equals(f2975)) {
                    b = 40;
                    break;
                }
                break;
            case 1877773523:
                if (str.equals(f3065)) {
                    b = 76;
                    break;
                }
                break;
            case 1885066191:
                if (str.equals(f3064)) {
                    b = 77;
                    break;
                }
                break;
            case 1955369613:
                if (str.equals(f2987)) {
                    b = Ascii.FS;
                    break;
                }
                break;
            case 1969459009:
                if (str.equals(f2973)) {
                    b = 42;
                    break;
                }
                break;
            case 2079062148:
                if (str.equals(f2949)) {
                    b = 66;
                    break;
                }
                break;
            case 2107600959:
                if (str.equals(f3069)) {
                    b = 72;
                    break;
                }
                break;
            case 2117435870:
                if (str.equals(f2957)) {
                    b = 58;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                return HyBid.class;
            case 1:
                return AdCache.class;
            case 2:
                return UserDataManager.class;
            case 3:
                return ImpressionManager.class;
            case 4:
                return RequestManager.class;
            case 5:
                return AdSourceConfig.class;
            case 6:
                return HyBidAdSource.class;
            case 7:
                return VastTagAdSource.class;
            case 8:
                return Auction.class;
            case 9:
                return BannerPresenterFactory.class;
            case 10:
                return MraidAdPresenter.class;
            case 11:
                return VastAdPresenter.class;
            case 12:
                return BrowserManager.class;
            case 13:
                return HyBidInterstitialAd.class;
            case 14:
                return HyBidInterstitialBroadcastReceiver.class;
            case 15:
                return HyBidInterstitialBroadcastSender.class;
            case 16:
                return PNInterstitialAd.class;
            case 17:
                return InterstitialPresenterDecorator.class;
            case 18:
                return InterstitialPresenterFactory.class;
            case 19:
                return MraidInterstitialPresenter.class;
            case 20:
                return VastInterstitialPresenter.class;
            case 21:
            case 22:
                return HyBidInterstitialActivity.class;
            case 23:
            case 24:
                return MraidInterstitialActivity.class;
            case 25:
            case 26:
                return VastInterstitialActivity.class;
            case 27:
                return Ad.class;
            case 28:
                return AdData.class;
            case 29:
                return AdExt.class;
            case 30:
                return AdResponse.class;
            case 31:
                return AdvertisingInfo.class;
            case 32:
                return RemoteConfigAppInfo.class;
            case 33:
                return VASTtag.class;
            case 34:
                return MRAIDView.class;
            case 35:
                return MRAIDInterstitial.class;
            case 36:
                return MRAIDBanner.class;
            case 37:
                return AdPresenterDecorator.class;
            case 38:
                return PresenterFactory.class;
            case 39:
                return HyBidRewardedAd.class;
            case 40:
                return HyBidRewardedBroadcastReceiver.class;
            case 41:
                return HyBidRewardedBroadcastSender.class;
            case 42:
                return RewardedPresenterDecorator.class;
            case 43:
                return RewardedPresenterFactory.class;
            case 44:
                return VastRewardedPresenter.class;
            case 45:
            case 46:
                return HyBidRewardedActivity.class;
            case 47:
            case 48:
                return VastRewardedActivity.class;
            case 49:
                return PNAdView.class;
            case 50:
                return HyBidAdView.class;
            case 51:
                return HyBidBannerAdView.class;
            case 52:
                return HyBidLeaderboardAdView.class;
            case 53:
                return HyBidMRectAdView.class;
            case 54:
                return PNAPIContentInfoView.class;
            case 55:
                return PNBannerAdView.class;
            case 56:
                return PNMRectAdView.class;
            case 57:
                return PNWebView.class;
            case 58:
                return VideoAd.class;
            case 59:
                return VideoAdListener.class;
            case 60:
                return VideoAdView.class;
            case 61:
                return VastProcessor.class;
            case 62:
                return PlayerInfo.class;
            case 63:
                return HyBidInterstitialAd.Listener.class;
            case 64:
                return HyBidRewardedAd.Listener.class;
            case 65:
                return HyBidAdView.Listener.class;
            case 66:
                return C1144.class;
            case 67:
                return AdParams.class;
            case 68:
                return ViewControllerVast.class;
            case 69:
                return VideoAdController.class;
            case 70:
                return VideoClicks.class;
            case 71:
                return ClickThrough.class;
            case 72:
                return ClickTracking.class;
            case 73:
                return Companion.class;
            case EACTags.CERTIFICATION_AUTHORITY_PUBLIC_KEY /* 74 */:
                return CompanionAds.class;
            case 75:
                return CompanionClickThrough.class;
            case 76:
                return CompanionClickTracking.class;
            case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                return Creative.class;
            case 78:
                return Creatives.class;
            case 79:
                return InLine.class;
            case 80:
                return VastAdSource.class;
            case 81:
                return MediaFile.class;
            case EACTags.HISTORICAL_BYTES /* 82 */:
                return MediaFiles.class;
            case 83:
                return StaticResource.class;
            case 84:
                return Vast.class;
            case JpegTranscoderUtils.DEFAULT_JPEG_QUALITY /* 85 */:
                return Wrapper.class;
            case 86:
                return VASTAdTagURI.class;
            case 87:
                return CreativeParams.class;
            default:
                return null;
        }
    }
}
