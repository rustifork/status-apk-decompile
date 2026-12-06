package com.ironsource.adqualitysdk.sdk.i;

import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.lib.samodelspace.saad.SACreative;
import tv.superawesome.lib.samodelspace.saad.SACreativeFormat;
import tv.superawesome.lib.samodelspace.saad.SADetails;
import tv.superawesome.lib.samodelspace.saad.SAMedia;
import tv.superawesome.lib.samodelspace.saad.SAResponse;
import tv.superawesome.lib.samodelspace.vastad.SAVASTAd;
import tv.superawesome.lib.samodelspace.vastad.SAVASTMedia;
import tv.superawesome.lib.sawebplayer.SAWebPlayer;
import tv.superawesome.lib.sawebplayer.SAWebView;
import tv.superawesome.sdk.publisher.AwesomeAds;
import tv.superawesome.sdk.publisher.SABannerAd;
import tv.superawesome.sdk.publisher.SAEvent;
import tv.superawesome.sdk.publisher.SAInterface;
import tv.superawesome.sdk.publisher.SAInterstitialAd;
import tv.superawesome.sdk.publisher.SAVersion;
import tv.superawesome.sdk.publisher.SAVideoActivity;
import tv.superawesome.sdk.publisher.SAVideoAd;
import tv.superawesome.sdk.publisher.SAVideoClick;
import tv.superawesome.sdk.publisher.managed.AdViewJavaScriptBridge;
import tv.superawesome.sdk.publisher.managed.SACustomWebView;
import tv.superawesome.sdk.publisher.managed.SAManagedAdActivity;
import tv.superawesome.sdk.publisher.managed.SAManagedAdView;
import tv.superawesome.sdk.publisher.video.AdVideoPlayerControllerView;
import tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayer;
import tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerController;
import tv.superawesome.sdk.publisher.videoPlayer.IVideoPlayerControllerView;
import tv.superawesome.sdk.publisher.videoPlayer.VideoPlayerActivity;
import tv.superawesome.sdk.publisher.videoPlayer.VideoPlayerController;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0494 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f1167 = StringFog.decrypt("JZReBOC3N30runoZ5w==\n", "RPAJdonDUik=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f1166 = StringFog.decrypt("2AhHiRPZM0z+CX+2CckzTdof\n", "v20z33q9ViM=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f1165 = StringFog.decrypt("injN6T0VMXmLUdDYKB4xeYs=\n", "+R25q1x7Xxw=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f1164 = StringFog.decrypt("1XUZQfVeZ6zwcQ==\n", "lAJ8MpozAu0=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f1163 = StringFog.decrypt("Uu2sDqgKUSZtxZkM\n", "Aaz6Z8xvPmU=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f1162 = StringFog.decrypt("Y59pSFzStw1U\n", "MN4/ITi32Ew=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f1161 = StringFog.decrypt("lDFUKz+tF4qzGWksKqQknQ==\n", "x3AdRUvIZfk=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f1160 = StringFog.decrypt("dj3w13VUynZjPLvXb0nKKnEvtYpwUc1oazi2wXIK/EVLJarBclfbbXYiv8hBQA==\n", "AkvepAAkrwQ=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f1159 = StringFog.decrypt("Z0+vt02RVHdXepCoQIBC\n", "NA753in0OzY=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f1158 = StringFog.decrypt("rbRVy6ya2oW4tR7Ltofa2aqmEJapn92bsLET3fe5/qGwph7XmInLnq+rD8E=\n", "2cJ7uNnqv/c=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f1157 = StringFog.decrypt("iAfiJvqez2WgKO4w\n", "wVGLQp/xnwk=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f1156 = StringFog.decrypt("ViH10Ok9P0x+DvnGwDscVHoZ+cY=\n", "H3ectIxSbyA=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f1155 = StringFog.decrypt("H9l3qUaMx0Q39nu/YIz5XCTgcqFGkcFBM/g=\n", "Vo8ezSPjlyg=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f1154 = StringFog.decrypt("5hbNid1hxOPOOcGf+2H6+90vyIHdfMLmyjfohMt68eHKMg==\n", "r0Ck7bgOlI8=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f1153 = StringFog.decrypt("VVL3D2zyL799ffsZSvIRp25r8gds7w==\n", "HASeawmdf9M=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f1152 = StringFog.decrypt("wxi1xowPzA3rN7nQqg/yFfghsM6MEtAI+Tq5zIwS\n", "ik7coulgnGE=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f1151 = StringFog.decrypt("1aBCm4oOyQD6rFS/hirMF+q9Xw==\n", "g8km/uVepWE=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f1150 = StringFog.decrypt("etXopSLayqVv1KOlOMfK+X3Hrfgn3827Z9CusyWE2b5qxqmGO8vWsnyNkL8zz8CHYsK/syXrzKNn\n1a+iLg==\n", "DqPG1leqr9c=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f1149 = StringFog.decrypt("G8RFOEZW3Ho0yFMeRmjEaSLBTThb\n", "Ta0hXSkGsBs=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f1148 = StringFog.decrypt("6tiTMcK4FDXH3bw91J4UC9/OqjTKuAkzwtmy\n", "q7zFWKbde2U=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f1147 = StringFog.decrypt("qto9cRNbm4Kd2hRGFF+L\n", "+ZtwEH06/Oc=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f1146 = StringFog.decrypt("rn47iRjZF4GZfhKpFcwZkpRLDw==\n", "/T926Ha4cOQ=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f1145 = StringFog.decrypt("sYLuVGwCMDSkg6VUdh8waLaQqwlpBzcqrIeoQmtcOCerladCfVwGB4iVrkZ+FzEHobWjU3AEPDK8\n", "xfTAJxlyVUY=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f1144 = StringFog.decrypt("IWJnht6nmIwlRkalxLaA\n", "ciMk863T9+E=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f1143 = StringFog.decrypt("7u6mghVkvVXZ66OIAnqHQO34mY8Xdg==\n", "r4rw63AT9zQ=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f1142 = StringFog.decrypt("kC73dv9sohWnK/J86HKYAJM4yHv9fqQdoj7Ecf9p\n", "0UqhH5ob6HQ=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f1141 = StringFog.decrypt("Q0ekvFAPaDRn\n", "EAbz2TJZAVE=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f1140 = StringFog.decrypt("462sk4ve8SPJiYk=\n", "sOz79umOnUI=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f1139 = StringFog.decrypt("hYxgTjHae8o=\n", "1s02D2KOOq4=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f1138 = StringFog.decrypt("RYBvq3TisOFyqFg=\n", "FsE56ie2/YQ=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f1137 = StringFog.decrypt("QGNKwA==\n", "EyILpPwfTwQ=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f1136 = StringFog.decrypt("HIFXt70jrA05pQ==\n", "T8AUxdhC2GQ=\n");

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f1135 = StringFog.decrypt("E83oYbQsdAQ26e18oyBhGQ==\n", "QIyrE9FNAG0=\n");

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f1134 = StringFog.decrypt("Osanf0uOPSka\n", "aYfjGj/vVEU=\n");

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static final String f1133 = StringFog.decrypt("hprb+3H7MQ==\n", "1duWnhWSUPg=\n");

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static final String f1132 = StringFog.decrypt("HzTPA5BhS4Q/EA==\n", "THWdZuMRJOo=\n");

    /* JADX INFO: renamed from: ᕄ, reason: contains not printable characters */
    public static final String f1131 = StringFog.decrypt("PFoUPIdWUR8OeDg=\n", "bxtdUvMzI3k=\n");

    /* JADX INFO: renamed from: ᕃ, reason: contains not printable characters */
    public static final String f1130 = StringFog.decrypt("1S7B6bgaVYjHCw==\n", "hm+DiNZ0MPo=\n");

    /* JADX INFO: renamed from: ᕂ, reason: contains not printable characters */
    public static final String f1129 = StringFog.decrypt("N5udpyj7ZA==\n", "ZNrY0U2VEA0=\n");

    public C0494(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        try {
            return SAVersion.getSDKVersionNumber();
        } catch (Throwable unused) {
            C0692 c0692 = C0904.m11061().f2481;
            String strDecrypt = StringFog.decrypt("GoG8Tomyobxvgbwx\n", "RN3YFdXWj+E=\n");
            c0692.getClass();
            return C0692.m10983((Object) null, SAVersion.class, strDecrypt);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f1167, new C0503(this));
        map.put(f1166, new C0500(this));
        map.put(f1165, new C0499(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a8  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1959951430:
                b = !str.equals(f1148) ? (byte) -1 : Ascii.DLE;
                break;
            case -1855458488:
                if (str.equals(f1154)) {
                    b = 10;
                    break;
                }
                break;
            case -1788589794:
                if (str.equals(f1143)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case -1718372116:
                if (str.equals(f1129)) {
                    b = 35;
                    break;
                }
                break;
            case -1711491530:
                if (str.equals(f1133)) {
                    b = Ascii.US;
                    break;
                }
                break;
            case -1305374924:
                if (str.equals(f1145)) {
                    b = 19;
                    break;
                }
                break;
            case -1292741795:
                if (str.equals(f1139)) {
                    b = Ascii.EM;
                    break;
                }
                break;
            case -1246480821:
                if (str.equals(f1151)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case -983382056:
                if (str.equals(f1149)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case -926853969:
                if (str.equals(f1132)) {
                    b = 32;
                    break;
                }
                break;
            case -877887884:
                if (str.equals(f1155)) {
                    b = 9;
                    break;
                }
                break;
            case -844831949:
                if (str.equals(f1157)) {
                    b = 8;
                    break;
                }
                break;
            case -499959157:
                if (str.equals(f1131)) {
                    b = 33;
                    break;
                }
                break;
            case -279114759:
                if (str.equals(f1150)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case -258874416:
                if (str.equals(f1162)) {
                    b = 3;
                    break;
                }
                break;
            case 2537233:
                if (str.equals(f1137)) {
                    b = Ascii.ESC;
                    break;
                }
                break;
            case 102107741:
                if (str.equals(f1161)) {
                    b = 4;
                    break;
                }
                break;
            case 347965699:
                if (str.equals(f1152)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case 511814123:
                if (str.equals(f1141)) {
                    b = Ascii.ETB;
                    break;
                }
                break;
            case 562364207:
                if (str.equals(f1153)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case 690451442:
                if (str.equals(f1142)) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case 816054202:
                if (str.equals(f1144)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case 846064660:
                if (str.equals(f1134)) {
                    b = Ascii.RS;
                    break;
                }
                break;
            case 912139882:
                if (str.equals(f1138)) {
                    b = Ascii.SUB;
                    break;
                }
                break;
            case 947295484:
                if (str.equals(f1159)) {
                    b = 6;
                    break;
                }
                break;
            case 1067523235:
                if (str.equals(f1146)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case 1179812605:
                if (str.equals(f1160)) {
                    b = 5;
                    break;
                }
                break;
            case 1233891357:
                if (str.equals(f1136)) {
                    b = Ascii.FS;
                    break;
                }
                break;
            case 1635726011:
                if (str.equals(f1163)) {
                    b = 2;
                    break;
                }
                break;
            case 1852615901:
                if (str.equals(f1130)) {
                    b = 34;
                    break;
                }
                break;
            case 1864912441:
                if (str.equals(f1147)) {
                    b = 17;
                    break;
                }
                break;
            case 1888267954:
                if (str.equals(f1158)) {
                    b = 7;
                    break;
                }
                break;
            case 1968274797:
                if (str.equals(f1164)) {
                    b = 0;
                    break;
                }
                break;
            case 1976248583:
                if (str.equals(f1156)) {
                    b = 1;
                    break;
                }
                break;
            case 2044807796:
                if (str.equals(f1135)) {
                    b = Ascii.GS;
                    break;
                }
                break;
            case 2057982119:
                if (str.equals(f1140)) {
                    b = Ascii.CAN;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                return AwesomeAds.class;
            case 1:
                return IVideoPlayer.Listener.class;
            case 2:
                return SAVideoClick.class;
            case 3:
                return SAVideoAd.class;
            case 4:
            case 5:
                return SAInterstitialAd.class;
            case 6:
            case 7:
                return SAVideoActivity.class;
            case 8:
                return IVideoPlayer.class;
            case 9:
                return IVideoPlayerControllerView.class;
            case 10:
                return IVideoPlayerControllerView.Listener.class;
            case 11:
                return IVideoPlayerController.class;
            case 12:
                return IVideoPlayerController.Listener.class;
            case 13:
            case 14:
                return VideoPlayerActivity.class;
            case 15:
                return VideoPlayerController.class;
            case 16:
                return AdVideoPlayerControllerView.class;
            case 17:
                return SAManagedAdView.class;
            case 18:
            case 19:
                return SAManagedAdActivity.class;
            case 20:
                return SACustomWebView.class;
            case 21:
                return AdViewJavaScriptBridge.class;
            case 22:
                return AdViewJavaScriptBridge.Listener.class;
            case 23:
                return SAWebView.class;
            case 24:
                return SAWebPlayer.class;
            case 25:
                return SAVASTAd.class;
            case 26:
                return SAVASTMedia.class;
            case 27:
                return SAAd.class;
            case 28:
                return SACreative.class;
            case 29:
                return SACreativeFormat.class;
            case 30:
                return SADetails.class;
            case 31:
                return SAMedia.class;
            case 32:
                return SAResponse.class;
            case 33:
                return SAInterface.class;
            case 34:
                return SABannerAd.class;
            case 35:
                return SAEvent.class;
            default:
                return null;
        }
    }
}
