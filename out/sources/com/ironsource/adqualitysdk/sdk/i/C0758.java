package com.ironsource.adqualitysdk.sdk.i;

import com.google.common.base.Ascii;
import com.hyprmx.android.BuildConfig;
import com.hyprmx.android.sdk.activity.HyprMXBaseViewController;
import com.hyprmx.android.sdk.activity.HyprMXMraidViewController;
import com.hyprmx.android.sdk.activity.HyprMXNoOffersActivity;
import com.hyprmx.android.sdk.activity.HyprMXOfferViewerActivity;
import com.hyprmx.android.sdk.activity.HyprMXOfferWebViewController;
import com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity;
import com.hyprmx.android.sdk.activity.HyprMXVastViewController;
import com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController;
import com.hyprmx.android.sdk.activity.HyprMXWebView;
import com.hyprmx.android.sdk.activity.HyprMXWebViewClient;
import com.hyprmx.android.sdk.activity.OfferViewerHandler;
import com.hyprmx.android.sdk.api.data.Ad;
import com.hyprmx.android.sdk.api.data.OfferCacheEntity;
import com.hyprmx.android.sdk.api.data.WebTrafficObject;
import com.hyprmx.android.sdk.core.DependencyHolder;
import com.hyprmx.android.sdk.core.HyprMX;
import com.hyprmx.android.sdk.core.HyprMXController;
import com.hyprmx.android.sdk.graphics.HyprMXLearnMoreController;
import com.hyprmx.android.sdk.graphics.HyprMXSkipController;
import com.hyprmx.android.sdk.graphics.HyprMXWebViewWithClosableNavBar;
import com.hyprmx.android.sdk.model.PreloadedVastData;
import com.hyprmx.android.sdk.overlay.HyprMXBrowserActivity;
import com.hyprmx.android.sdk.placement.PlacementType;
import com.hyprmx.android.sdk.utility.HyprMXProperties;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ร, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0758 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f2071 = StringFog.decrypt("6oDaOvyL1XDsg8gE+qbjaOiG2jjrhfI=\n", "jeWubZnpgQI=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f2070 = StringFog.decrypt("AlsAvTXXutYmXxeaNvKzzQZVIJoh3qrDDWsGng==\n", "ZT508lOx36Q=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f2069 = StringFog.decrypt("4i2SprK+\n", "qlTi1P/moUw=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f2068 = StringFog.decrypt("pDWwbqy7p8WCOLJzjY+B2A==\n", "7EzAHOHj5Ko=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f2067 = StringFog.decrypt("cLJMaxP0sHVUilR4Ew==\n", "IN4tCHaZ1Rs=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f2066 = StringFog.decrypt("nXM=\n", "3BfUJqqAVB0=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f2065 = StringFog.decrypt("cJwMMha0QtVXgDQ4FLRCyQ==\n", "NPl8V3jQJ7s=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f2064 = StringFog.decrypt("EHbtmalQ1wAkUumGsnXSESE=\n", "QASI9cYxs2U=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f2063 = StringFog.decrypt("2NyCbsbc+Yf/1Zdu/+3Mhg==\n", "kKXyHIuEqfU=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f2062 = StringFog.decrypt("vEq2EpcpH3uWZa8FrSYhapxwqg+pECpykX2nFpgQOg==\n", "9DPGYNpxSB4=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f2061 = StringFog.decrypt("xGNYnxjKIVfKdBvQHtcjSs5oG8IU2H9C1W1F2RnQIgvvdUXDPesGQMVaXNQH5DhRz09Z3gPSM0nC\nQlTHMtIj\n", "pww1sXCzUSU=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f2060 = StringFog.decrypt("VKqj55dK2ldTtbXwqGHVW2i6pfyuaw==\n", "HNPTldoSlDg=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f2059 = StringFog.decrypt("pqjU5UdeCEeov5eqQUMKWqyjl7hLTFZUprPQvUZTARuNvsm5Yn82Woqh365dVDlWsa7Polte\n", "xce5yy8neDU=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f2058 = StringFog.decrypt("MzFiFRiUP48dLWAxPKkHjAkJcRM8uhmdAg==\n", "e0gSZ1XMcOk=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f2057 = StringFog.decrypt("TUazo9PWr6JDUfDs1cutv0dN8P7fxPGxTV23+9Lbpv5mUK7/9veQtkhMrNvSyqi1XGi9+dLZtqRX\n", "Linejbuv39A=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f2056 = StringFog.decrypt("Jktf65tAG3AfR0brs3wAewhdXfS3bCB6AHNM7b9uIGEX\n", "bjIvmdYYSRU=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f2055 = StringFog.decrypt("2LRRVK7RqpTWoxIbqMyoidK/Egmiw/SH2K9VDK/co8jzokwIi/CIg8quVQijzJOI3bROF6fcs4nV\nml8Or96zksI=\n", "u9s8esao2uY=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f2054 = StringFog.decrypt("C8KfIWeSIakw3rk6T70gpy3PnTxGpga6\n", "Q7vvUyrKY8g=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f2053 = StringFog.decrypt("41K/ULqKx8nYX5lLkqXSx8VfvU2bvvTa\n", "qyvPIvfSkag=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f2052 = StringFog.decrypt("MviWVbPaaHwY1ZRGmORWeizog1C97VFtCO6KS5vw\n", "eoHmJ/6CPxk=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f2051 = StringFog.decrypt("PcB87itAC1gaw1/lLWoeQg==\n", "cqYai1kDajs=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f2050 = StringFog.decrypt("RBmi+cdgvHt6H4/P32S5aQ==\n", "E3zArbUB2h0=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f2049 = StringFog.decrypt("0m8if3RroSvsaRV5Sg==\n", "hQpAKwYKx00=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f2048 = StringFog.decrypt("KM5CgAN3EJoBxVy/IV05vA/ZRoAhQzCaEg==\n", "YLcy8k4vXP8=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f2047 = StringFog.decrypt("t0pi0tymihaeWnb2+JuwJ5BdZtL+kqsBjQ==\n", "/zMSoJH+x2Q=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f2046 = StringFog.decrypt("TwAMq4lPJP1hHA6OoXU98mIOP7aqYxn0axUZqw==\n", "B3l82cQXa5s=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f2045 = StringFog.decrypt("vRHH/eOgGTKXPt7q2Q==\n", "9Wi3j674Tlc=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f2044 = StringFog.decrypt("+hmMqGyuXw7QNpW/VrVkAtcOiA==\n", "smD82iH2CGs=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f2043 = StringFog.decrypt("yPr3Uv5jvKjm5vV22l6Eq/LL5k7XV5a8\n", "gIOHILM7884=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f2042 = StringFog.decrypt("u9wzxYCC2YGD3yfok7rUiJHIGcmBoNWKkcg=\n", "9LpVoPLUsOQ=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f2041 = StringFog.decrypt("CjZZONIasqsrP2ol8TaTry4jTDg=\n", "Qk8pSp9C4cA=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f2040 = StringFog.decrypt("tt/LWPx/QLuX1vhF31Nhv5LK3lj9TmCkm8jeWA==\n", "/qa7KrEnE9A=\n");

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f2039 = StringFog.decrypt("8f7fTigVyM7z\n", "lpurD0xBsb4=\n");

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f2038 = StringFog.decrypt("O4Kn/9S+s6wxgr3b7KagrBmJpsI=\n", "XOfTr7jf0Mk=\n");

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static final String f2037 = StringFog.decrypt("sGEsdITL5fezYTZTmPPv9bNhKnmPyPT4uWc9\n", "1wRYMOG7gJk=\n");

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static final String f2036 = StringFog.decrypt("ZYhq8bcFpSBrj2vBsQSYNg==\n", "Au0etd520VI=\n");

    /* JADX INFO: renamed from: ᕄ, reason: contains not printable characters */
    public static final String f2035 = StringFog.decrypt("GV+DFee2DUYTX5kxyLgAVwxVmynupQ==\n", "fjr3RYvXbiM=\n");

    /* JADX INFO: renamed from: ᕃ, reason: contains not printable characters */
    public static final String f2034 = StringFog.decrypt("zspGg1cVmd/Iy1e3YRGB0Q==\n", "qa8y0yVw9bA=\n");

    /* JADX INFO: renamed from: ᕂ, reason: contains not printable characters */
    public static final String f2033 = StringFog.decrypt("nrbO+I8mS96cp9/anQ==\n", "+dO6qO5UKrM=\n");

    /* JADX INFO: renamed from: ᔽ, reason: contains not printable characters */
    public static final String f2032 = StringFog.decrypt("2lfHbK6oCNP9WcR7kbEp1ftY3mqa\n", "ki63HuPwSqE=\n");

    /* JADX INFO: renamed from: ᔺ, reason: contains not printable characters */
    public static final String f2031 = StringFog.decrypt("Wow4REUKxjJUm3sLQxfEL1CHexlJGJgvT4YnBkwKmAhAkycndTHEL06QMBhsEMIpT4ohEw==\n", "OeNVai1ztkA=\n");

    public C0758(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        try {
            try {
                return (String) BuildConfig.class.getDeclaredField(StringFog.decrypt("UFe47bOPvrlIU6f7\n", "BhLqvvrA8OY=\n")).get(null);
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            C0692 c0692 = C0904.m11061().f2481;
            String strDecrypt = StringFog.decrypt("+A6FTnAEmACNDoUx\n", "plLhFSxgtl0=\n");
            c0692.getClass();
            return C0692.m10983((Object) null, BuildConfig.class, strDecrypt);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f2071, new C0884(this));
        map.put(f2070, new C0883(this));
        map.put(f2039, new C0882(this));
        map.put(f2038, new C0838(this));
        map.put(f2037, new C0794(this));
        map.put(f2036, new C0789(this));
        map.put(f2035, new C0785(this));
        map.put(f2034, new C0783(this));
        map.put(f2033, new C0769(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0177  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -2118473762:
                b = !str.equals(f2069) ? (byte) -1 : (byte) 0;
                break;
            case -2115661176:
                if (str.equals(f2052)) {
                    b = 17;
                    break;
                }
                break;
            case -2082076211:
                if (str.equals(f2040)) {
                    b = Ascii.GS;
                    break;
                }
                break;
            case -2060981001:
                if (str.equals(f2065)) {
                    b = 4;
                    break;
                }
                break;
            case -1783324338:
                if (str.equals(f2059)) {
                    b = 10;
                    break;
                }
                break;
            case -1711062568:
                if (str.equals(f2062)) {
                    b = 7;
                    break;
                }
                break;
            case -1632261541:
                if (str.equals(f2045)) {
                    b = Ascii.CAN;
                    break;
                }
                break;
            case -1625751435:
                if (str.equals(f2055)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case -1429076201:
                if (str.equals(f2046)) {
                    b = Ascii.ETB;
                    break;
                }
                break;
            case -1345825871:
                if (str.equals(f2063)) {
                    b = 6;
                    break;
                }
                break;
            case -1289932600:
                if (str.equals(f2050)) {
                    b = 19;
                    break;
                }
                break;
            case -1102538544:
                if (str.equals(f2042)) {
                    b = Ascii.ESC;
                    break;
                }
                break;
            case -1056910325:
                if (str.equals(f2061)) {
                    b = 8;
                    break;
                }
                break;
            case -793729563:
                if (str.equals(f2060)) {
                    b = 9;
                    break;
                }
                break;
            case -684201479:
                if (str.equals(f2041)) {
                    b = Ascii.FS;
                    break;
                }
                break;
            case -411143178:
                if (str.equals(f2057)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case -352824194:
                if (str.equals(f2064)) {
                    b = 5;
                    break;
                }
                break;
            case -58290677:
                if (str.equals(f2053)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case -52302939:
                if (str.equals(f2031)) {
                    b = Ascii.US;
                    break;
                }
                break;
            case -48720897:
                if (str.equals(f2058)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case 2115:
                if (str.equals(f2066)) {
                    b = 3;
                    break;
                }
                break;
            case 5206681:
                if (str.equals(f2032)) {
                    b = Ascii.RS;
                    break;
                }
                break;
            case 99044255:
                if (str.equals(f2067)) {
                    b = 2;
                    break;
                }
                break;
            case 217655834:
                if (str.equals(f2068)) {
                    b = 1;
                    break;
                }
                break;
            case 748493318:
                if (str.equals(f2044)) {
                    b = Ascii.EM;
                    break;
                }
                break;
            case 902272186:
                if (str.equals(f2047)) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case 1056638846:
                if (str.equals(f2056)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case 1527993897:
                if (str.equals(f2051)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case 1564846544:
                if (str.equals(f2054)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case 1575934042:
                if (str.equals(f2043)) {
                    b = Ascii.SUB;
                    break;
                }
                break;
            case 1775126662:
                if (str.equals(f2049)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case 1872662391:
                if (str.equals(f2048)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                return HyprMX.class;
            case 1:
                return HyprMXController.class;
            case 2:
                return PlacementType.class;
            case 3:
                return Ad.class;
            case 4:
                return DependencyHolder.class;
            case 5:
                return PreloadedVastData.class;
            case 6:
                return HyprMXProperties.class;
            case 7:
            case 8:
                return HyprMXWebViewWithClosableNavBar.class;
            case 9:
            case 10:
                return HyprMXNoOffersActivity.class;
            case 11:
            case 12:
                return HyprMXOfferViewerActivity.class;
            case 13:
            case 14:
                return HyprMXRequiredInformationActivity.class;
            case 15:
                return HyprMXBaseViewController.class;
            case 16:
                return HyprMXVastViewController.class;
            case 17:
                return HyprMXWebTrafficViewController.class;
            case 18:
                return OfferCacheEntity.class;
            case 19:
                return WebTrafficObject.class;
            case 20:
                return WebTrafficObject.WebTrafficURL.class;
            case 21:
                return HyprMXLearnMoreController.class;
            case 22:
                return HyprMXMraidViewController.class;
            case 23:
                return HyprMXOfferWebViewController.class;
            case 24:
                return HyprMXWebView.class;
            case 25:
                return HyprMXWebViewClient.class;
            case 26:
                return OfferViewerHandler.class;
            case 27:
                return OfferViewerHandler.OfferViewerHandlerListener.class;
            case 28:
                return HyprMXSkipController.class;
            case 29:
                return HyprMXSkipController.Listener.class;
            case 30:
            case 31:
                return HyprMXBrowserActivity.class;
            default:
                return null;
        }
    }
}
