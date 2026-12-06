package com.ironsource.adqualitysdk.sdk.i;

import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.Tap;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRenderer;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerWithImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveAdViewVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveContentController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerWithImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveMediationName;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.VideoContentListener;
import com.fyber.inneractive.sdk.external.VideoContentListenerAdapter;
import com.fyber.inneractive.sdk.mraid.IAMraidKit;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.ui.IArichMediaVideoView;
import com.fyber.inneractive.sdk.video.IAVideoKit;
import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᖟ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0934 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f2570 = StringFog.decrypt("uJY3yst+VxmxhxP70W9AD6yWJ9vbfVAZrIc=\n", "3/NDib4MJXw=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f2569 = StringFog.decrypt("CpWWfTjWtmAJ\n", "bfDiLki5wik=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f2568 = StringFog.decrypt("WYiDf/hHwFBKiJlK\n", "Pu33PpwErz4=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f2567 = StringFog.decrypt("qb18MQKsuqCyq18qL6Q=\n", "wM46RG7AycM=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f2566 = StringFog.decrypt("bHy9AZawO49h\n", "BQ/raPLVVM4=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f2565 = StringFog.decrypt("3L3rUuE8BhbvsO1++DINKMm0\n", "u9ifEY1VZX0=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f2564 = StringFog.decrypt("I/niwe8ASIsw\n", "RJyWjY55J/4=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f2563 = StringFog.decrypt("ydQscuqZL0fa1Dx04Zw+Z8HfLFPgmSZB3A==\n", "rrFYIY/1SiQ=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f2562 = StringFog.decrypt("3B7jKjLjz4DPHvM6OOHehtUP1BY5+9iM1xfyCw==\n", "u3uXeVePquM=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f2561 = StringFog.decrypt("lg2MbOn65rmCJJFa6/rmqIM=\n", "8Wj4KZ+fiM0=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f2560 = StringFog.decrypt("0LRIRac+KY7QnVVzpT4pn9E=\n", "o9E8ANFbR/o=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f2559 = StringFog.decrypt("ZT0JDRcRw2F2\n", "Alh9THNCsw4=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f2558 = StringFog.decrypt("LEMVWva/2b0iVRFj+a/5gDtDJGHtuw==\n", "SyZhD5jWrfk=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f2557 = StringFog.decrypt("l5INd0jvKj6ylhdUX/wVM5WAMF4=\n", "8Pd5OjqOQ1o=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f2556 = StringFog.decrypt("BVvFLQHtT4gRTdgLAtlcmQN63gkN9FM=\n", "Yj6xZGydPe0=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f2555 = StringFog.decrypt("r4ZyH7e+Z6qPnnkzq6thrIiJcDi3sHOtg5pdGbG2creSkQ==\n", "5ugcesXfBN4=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f2554 = StringFog.decrypt("vW7D/luMhWysL8e+U5CVaL11x6ZY25RttS/Ps0mckWCqaMujE7yJZ7tzz7NJnJFsl2/atU+bhmWc\nc8GnTpCVSL11x6ZUgZ4=\n", "3gGu0D315wk=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f2553 = StringFog.decrypt("KT/6eW3K/r8JJ/FaasfxuAMj8Xlx6vmKAyX9anbf5A==\n", "YFGUHB+rncs=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f2552 = StringFog.decrypt("y9cM5pNMHBDalgimm1AMFMvMCL6QGw0Rw5YAq4FcCBzc0QS723wQG83KAKuBXAgQ7s0NpIZWDBDN\n1iCstFYKHN7RFbE=\n", "qLhhyPU1fnU=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f2551 = StringFog.decrypt("vNGZjeMp8s2cyZK6+Cv59JDbnonHIfXcmu+biegt4/iWy56e+Dzo+prNkg==\n", "9b/36JFIkbk=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f2550 = StringFog.decrypt("/p4wi4vXxrXv3zTLg8vWsf6FNNOIgNe09t88xpnH0rnpmDjWw+fKvviDPMaZx9K1z5g+zaDLwLn8\npzTBiMH0vPyIONeszdC565gp3K7B1rU=\n", "nfFdpe2upNA=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f2549 = StringFog.decrypt("m/AHfzQVuam76AxbIieqsqY=\n", "0p5pGkZ02t0=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f2548 = StringFog.decrypt("qXokfDJj8iaJYi9YJFD0I5VxOW0=\n", "4BRKGUACkVI=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f2547 = StringFog.decrypt("BuBt9DhDs6Um+GbQLnC1vyvrcfQ4\n", "T44DkUoi0NE=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f2546 = StringFog.decrypt("9kJFoBBhP4vWWk6IB2Q1nstFRKssYTGa\n", "vywrxWIAXP8=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f2545 = StringFog.decrypt("6wnxxqyQ79vvKdzIpZP0\n", "okiyqcL2hrw=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f2544 = StringFog.decrypt("YEHPEMoosV1AWcQ21yemTEdb4hrWPaBGRUPEBw==\n", "KS+hdbhJ0ik=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f2543 = StringFog.decrypt("5DhnIbDff0LEIGwRrNdodcI4fTat0nBT3w==\n", "rVYJRMK+HDY=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f2542 = StringFog.decrypt("2cDWlz6AhNb52N2zKLeOx+f71ps4oojM5NzXniCElQ==\n", "kK648kzh56I=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f2541 = StringFog.decrypt("R9cYpKWGVhl+2AiEmJ9A\n", "Erlx0OHvJWk=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f2540 = StringFog.decrypt("TSIIOQTmLCx7IAg5Fec=\n", "CFRtV3CVYEU=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f2539 = StringFog.decrypt("+g==\n", "qI5jr54d31o=\n");

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f2538 = StringFog.decrypt("2S0XpxeUQWH5NRyEEJlOZvMxHKcLo0tx9Sw6rQuBR3vkABasEYdNefwmCw==\n", "kEN5wmX1IhU=\n");

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f2537 = StringFog.decrypt("RaoPqExwZiJlsgSLS31pJW+2BKhQUGETeqEPuU1dbCV4oQ+oTA==\n", "DMRhzT4RBVY=\n");

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static final String f2536 = StringFog.decrypt("iVTM961bP2CrWMbmjnEjerpTzeA=\n", "3z2oksIYUA4=\n");

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static final String f2535 = StringFog.decrypt("Dly2TxEwP/sFQK1dEDss2y5Btk8NOyw=\n", "RzLCKmNeXpc=\n");

    /* JADX INFO: renamed from: ᕄ, reason: contains not printable characters */
    public static final String f2534 = StringFog.decrypt("fMbuQY56L69R8fRBr18iuUrC80Gq\n", "PqedJNgTS8o=\n");

    /* JADX INFO: renamed from: ᕃ, reason: contains not printable characters */
    public static final String f2533 = StringFog.decrypt("9Rii\n", "oXnSATW6joU=\n");

    /* JADX INFO: renamed from: ᕂ, reason: contains not printable characters */
    public static final String f2532 = StringFog.decrypt("DXD0fBKDTJEtaP9fFY5Dlids/3wOo0ugMnv0bROuRpYwe/R8EqNLhDRq/2s=\n", "RB6aGWDiL+U=\n");

    /* JADX INFO: renamed from: ᔽ, reason: contains not printable characters */
    public static final String f2531 = StringFog.decrypt("cmCuhb7kACRSeKWmuekPI1h8pYWi0A05T02vjrj3DDxXa7I=\n", "Ow7A4MyFY1A=\n");

    /* JADX INFO: renamed from: ᔺ, reason: contains not printable characters */
    public static final String f2530 = StringFog.decrypt("ZNncXjKvuvVEwdd6JJiw5Frh218loZruQ8PXVTSNtu9Zxd1XLKur\n", "LbeyO0DO2YE=\n");

    /* JADX INFO: renamed from: ᔹ, reason: contains not printable characters */
    public static final String f2529 = StringFog.decrypt("c1hfyPuwSFZFWl/I6rFFW1deTsP9\n", "Ni46po/DBD8=\n");

    /* JADX INFO: renamed from: ᔲ, reason: contains not printable characters */
    public static final String f2528 = StringFog.decrypt("yAqlA6p8u6/qBq8SiVantfsNpBSEW7Wx6gaz\n", "nmPBZsU/1ME=\n");

    /* JADX INFO: renamed from: ᔱ, reason: contains not printable characters */
    public static final String f2527 = StringFog.decrypt("fDHu6+8cCCtcBA==\n", "NXCjmY51bGA=\n");

    /* JADX INFO: renamed from: ᓮ, reason: contains not printable characters */
    public static final String f2526 = StringFog.decrypt("+0yXJ7fA6NDXb6w8s97P6Nx5iDq6xen1\n", "sg36VdapjIc=\n");

    /* JADX INFO: renamed from: ᐱ, reason: contains not printable characters */
    public static final String f2525 = StringFog.decrypt("ylmj72VuiwXqbA==\n", "gxj1hgEL5E4=\n");

    /* JADX INFO: renamed from: Ꮭ, reason: contains not printable characters */
    public static final String f2524 = StringFog.decrypt("vKw1/9tF9QGarwHsylc=\n", "9cFFjb42hmg=\n");

    /* JADX INFO: renamed from: Ꮧ, reason: contains not printable characters */
    public static final String f2523 = StringFog.decrypt("5Hker9zwoyDJUQ2Q1vyLKvtRCbE=\n", "rThsxr+Y7kU=\n");

    /* JADX INFO: renamed from: პ, reason: contains not printable characters */
    public static final String f2522 = StringFog.decrypt("C6KOkmOOVUAruoWxZINaRyG+hZJ/rlJxNKmOg2KjX0c2qY6SY7hfQCqFjYdjikVHK6OOs3CbVw==\n", "Qszg9xHvNjQ=\n");

    /* JADX INFO: renamed from: ე, reason: contains not printable characters */
    public static final String f2521 = StringFog.decrypt("xwWFWrppEVznHY5+rF4bTfkunVqmfAFk5xifWqZtAH/nH4N2pXgATf0YglCmTBNc7w==\n", "jmvrP8gIcig=\n");

    public C0934(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        return InneractiveAdManager.getVersion();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f2570, new C1034(this));
        map.put(f2569, new C1024(this));
        map.put(f2568, new C1021(this));
        map.put(f2567, new C1004(this));
        map.put(f2566, new C0995(this));
        map.put(f2565, new C0991(this));
        map.put(f2564, new C0986(this));
        map.put(f2563, new C0965(this));
        map.put(f2562, new C0957(this));
        map.put(f2561, new C1150(this));
        map.put(f2560, new C1149(this));
        map.put(f2559, new C1076(this));
        map.put(f2558, new C1075(this));
        map.put(f2557, new C1045(this));
        map.put(f2556, new C1036(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:110:0x019b  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1764994669:
                b = !str.equals(f2525) ? (byte) -1 : Ascii.GS;
                break;
            case -1757761411:
                if (str.equals(f2528)) {
                    b = Ascii.SUB;
                    break;
                }
                break;
            case -1751837367:
                if (str.equals(f2553)) {
                    b = 2;
                    break;
                }
                break;
            case -1661930846:
                if (str.equals(f2550)) {
                    b = 5;
                    break;
                }
                break;
            case -1611796569:
                if (str.equals(f2537)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case -1452673136:
                if (str.equals(f2548)) {
                    b = 7;
                    break;
                }
                break;
            case -1264220508:
                if (str.equals(f2542)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case -1205203919:
                if (str.equals(f2538)) {
                    b = 17;
                    break;
                }
                break;
            case -1190251081:
                if (str.equals(f2531)) {
                    b = Ascii.ETB;
                    break;
                }
                break;
            case -1115843213:
                if (str.equals(f2524)) {
                    b = Ascii.RS;
                    break;
                }
                break;
            case -955341033:
                if (str.equals(f2527)) {
                    b = Ascii.ESC;
                    break;
                }
                break;
            case -758374370:
                if (str.equals(f2530)) {
                    b = Ascii.CAN;
                    break;
                }
                break;
            case -587023626:
                if (str.equals(f2526)) {
                    b = Ascii.FS;
                    break;
                }
                break;
            case -312786562:
                if (str.equals(f2555)) {
                    b = 0;
                    break;
                }
                break;
            case -233888832:
                if (str.equals(f2522)) {
                    b = 33;
                    break;
                }
                break;
            case -50587944:
                if (str.equals(f2541)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case EACTags.HISTORICAL_BYTES /* 82 */:
                if (str.equals(f2539)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case 83843:
                if (str.equals(f2533)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case 114221977:
                if (str.equals(f2544)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case 218220615:
                if (str.equals(f2546)) {
                    b = 9;
                    break;
                }
                break;
            case 294386593:
                if (str.equals(f2549)) {
                    b = 6;
                    break;
                }
                break;
            case 305774826:
                if (str.equals(f2521)) {
                    b = 34;
                    break;
                }
                break;
            case 334157136:
                if (str.equals(f2523)) {
                    b = Ascii.US;
                    break;
                }
                break;
            case 598324252:
                if (str.equals(f2543)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case 652259752:
                if (str.equals(f2532)) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case 778319234:
                if (str.equals(f2529)) {
                    b = Ascii.EM;
                    break;
                }
                break;
            case 809010015:
                if (str.equals(f2535)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case 986039922:
                if (str.equals(f2536)) {
                    b = 19;
                    break;
                }
                break;
            case 996606931:
                if (str.equals(f2545)) {
                    b = 10;
                    break;
                }
                break;
            case 1840053850:
                if (str.equals(f2554)) {
                    b = 1;
                    break;
                }
                break;
            case 1945237502:
                if (str.equals(f2551)) {
                    b = 4;
                    break;
                }
                break;
            case 1956883725:
                if (str.equals(f2540)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case 2019288557:
                if (str.equals(f2552)) {
                    b = 3;
                    break;
                }
                break;
            case 2082429859:
                if (str.equals(f2534)) {
                    b = 32;
                    break;
                }
                break;
            case 2110184418:
                if (str.equals(f2547)) {
                    b = 8;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return InneractiveInternalBrowserActivity.class;
            case 2:
            case 3:
                return InneractiveFullscreenAdActivity.class;
            case 4:
            case 5:
                return InneractiveRichMediaVideoPlayerActivityCore.class;
            case 6:
                return InneractiveAdSpot.class;
            case 7:
                return InneractiveAdRequest.class;
            case 8:
                return InneractiveAdRenderer.class;
            case 9:
                return InneractiveMediationName.class;
            case 10:
                return IAConfigManager.class;
            case 11:
                return InneractiveContentController.class;
            case 12:
                return InneractiveUnitController.class;
            case 13:
                return InneractiveAdViewUnitController.class;
            case 14:
                return UnitDisplayType.class;
            case 15:
                return InneractiveUnitController.EventsListener.class;
            case 16:
                return R.class;
            case 17:
                return InneractiveFullscreenVideoContentController.class;
            case 18:
                return InneractiveFullscreenAdEventsListener.class;
            case 19:
                return VideoContentListener.class;
            case 20:
                return InneractiveInternalBrowserActivity.InternalBrowserListener.class;
            case 21:
                return Tap.class;
            case 22:
                return InneractiveFullscreenAdEventsListenerAdapter.class;
            case 23:
                return InneractiveFullscreenUnitController.class;
            case 24:
                return InneractiveAdViewVideoContentController.class;
            case 25:
                return InneractiveUnitController.EventsListenerAdapter.class;
            case 26:
                return VideoContentListenerAdapter.class;
            case 27:
                return IAMraidKit.class;
            case 28:
                return IAmraidWebViewController.class;
            case 29:
                return IAVideoKit.class;
            case 30:
                return ImpressionData.class;
            case 31:
                return IArichMediaVideoView.class;
            case 32:
                return IArichMediaVideoView.BaseVideoViewListener.class;
            case 33:
                return InneractiveFullscreenAdEventsListenerWithImpressionData.class;
            case 34:
                return InneractiveAdViewEventsListenerWithImpressionData.class;
            default:
                return null;
        }
    }
}
