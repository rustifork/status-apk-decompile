package com.ironsource.adqualitysdk.sdk.i;

import com.amazon.aps.ads.Aps;
import com.amazon.aps.ads.ApsAd;
import com.amazon.aps.ads.ApsAdController;
import com.amazon.aps.ads.ApsAdRequest;
import com.amazon.aps.ads.ApsAdView;
import com.amazon.aps.ads.activity.ApsAdActivity;
import com.amazon.aps.ads.activity.ApsInterstitialActivity;
import com.amazon.aps.ads.listeners.ApsAdListener;
import com.amazon.aps.ads.listeners.ApsAdRequestListener;
import com.amazon.aps.ads.model.ApsAdFormat;
import com.amazon.aps.ads.model.ApsAdType;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.DTBActivity;
import com.amazon.device.ads.DTBAdActivity;
import com.amazon.device.ads.DTBAdBannerListener;
import com.amazon.device.ads.DTBAdBaseBannerListener;
import com.amazon.device.ads.DTBAdBaseInterstitialListener;
import com.amazon.device.ads.DTBAdCallback;
import com.amazon.device.ads.DTBAdExpandedListener;
import com.amazon.device.ads.DTBAdInterstitial;
import com.amazon.device.ads.DTBAdInterstitialListener;
import com.amazon.device.ads.DTBAdListener;
import com.amazon.device.ads.DTBAdLoader;
import com.amazon.device.ads.DTBAdRequest;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.amazon.device.ads.DTBAdView;
import com.amazon.device.ads.DTBAdViewSupportClient;
import com.amazon.device.ads.DTBFetchFactory;
import com.amazon.device.ads.DTBFetchManager;
import com.amazon.device.ads.DTBInterstitialActivity;
import com.amazon.device.ads.DTBRenderer;
import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.宀, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1181 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f3532 = StringFog.decrypt("Jy3RaOI8ljI5\n", "QEilKZJM3Vc=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f3531 = StringFog.decrypt("icem3tXbWamow7Hs391DiIDRpvnezF8=\n", "7qLSmLCvOsE=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f3530 = StringFog.decrypt("ZJbp1ErX5TxznPPmS8fpK0qX\n", "A/OdlS6FgE8=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f3529 = StringFog.decrypt("beEo7Q3w1nd66zLfDOvedHjhL98Azd1ReOg=\n", "CoRcrGmiswQ=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f3528 = StringFog.decrypt("8/0KppdWGXLk9xCUllYZb/D9DI6dYzFg5A==\n", "lJh+5/MEfAE=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f3527 = StringFog.decrypt("1loIj/ekEfbBUBK99qQR69VaDqf9kTbw31sQqw==\n", "sT98zpP2dIU=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f3526 = StringFog.decrypt("/apW7gorYxn2u3TDCyhtLf68cM8eOGcf7oxX2Rsibzz7vUPHHA==\n", "ms8iqm9NAmw=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f3525 = StringFog.decrypt("BdujJ4God3US0bkVgLt2dQ==\n", "Yr7XZuX6EgY=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f3524 = StringFog.decrypt("t1ZvuWJPYb+gXHWLY012pbNWS5dvc3A=\n", "0DMb+AYdBMw=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f3523 = StringFog.decrypt("XlSXZcMSsR9cYo9L0xSNLH0=\n", "OTHjJKdB2GU=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f3522 = StringFog.decrypt("cZoz5rEXeBFzviPzrDR0\n", "Fv9Hp9VEEWs=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f3521 = StringFog.decrypt("J2/A3sTwVUwlWsH988ZIQilk0+w=\n", "QAq0n6CjPDY=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f3520 = StringFog.decrypt("CuLvj+xuo+kq/9qOzXSt5Rf4z4f+Yw==\n", "Y5Gu678H2Yw=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f3519 = StringFog.decrypt("YTUnoWvAxWhEIjajd+PwSXYoMLlSxP9LZSIwjX7V\n", "AkdCwB+lkSo=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f3518 = StringFog.decrypt("K1JKw3LKkY0NWErBc9uqvRtFXdRvzKA=\n", "SCAvogavxc8=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f3517 = StringFog.decrypt("YktDviftdU91QVmMJvxiWWRaXokm9nQ=\n", "BS43/0O/EDw=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f3516 = StringFog.decrypt("rU5boxXmstSeS32vHeE=\n", "7CoJxnKPwaA=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f3515 = StringFog.decrypt("qz5JKnljD16GHnI=\n", "72oLaxoXZig=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f3514 = StringFog.decrypt("l3k/8zSP2MCbeHy5MJTQ2ZE4M7kmzP3utlcxqTyU0M6N\n", "9BZS3VXiubo=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f3513 = StringFog.decrypt("v/B0y2PfdMuI0F/2ZMp9+JjQX/Rk32g=\n", "+6Q2gg2rEbk=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f3512 = StringFog.decrypt("LPGKi7DPlLwg8MnBtNScpSqwhsGijLGSDdeJ0bTQhrIm6o7EveOWsibojtGo\n", "T57npdGi9cY=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f3511 = StringFog.decrypt("KCvkYY1ZGnUFCc9UkA==\n", "bH+mIOkYeQE=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f3510 = StringFog.decrypt("EfA/QORwP3Ud8XwK4Gs3bBexMwr2MxpbMN42L+ZpN3kb6ys=\n", "cp9SboUdXg8=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f3509 = StringFog.decrypt("/jTJpaIKBgnfEviQrzcBHNY=\n", "umCL5MZDaH0=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f3508 = StringFog.decrypt("5PyX/ugGDUjEzac=\n", "oKjVv4xKYik=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f3507 = StringFog.decrypt("Y4kZjMZahpJSuCi5\n", "J91bzaII4+M=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f3506 = StringFog.decrypt("N5+4ZYEhR7ADpJRXgA==\n", "c8v6JOVzIsM=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f3505 = StringFog.decrypt("pVB7aRSzfyOW\n", "4QQ5KHDlFkY=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f3504 = StringFog.decrypt("UxerJtExfaJy\n", "F0PpZ7ViFNg=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f3503 = StringFog.decrypt("10KhGmfV13HbQ+JQY87faNEDrVB1lvJf9myoYm/dwQ==\n", "tC3MNAa4tgs=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f3502 = StringFog.decrypt("YE/aJ9Kbuc9TSO0WxqKi3md38QPYuQ==\n", "JBuYZrbN0Ko=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f3501 = StringFog.decrypt("X98bXlfxn7Rd6jpsXfeF\n", "G4tZGDKF/Nw=\n");

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f3500 = StringFog.decrypt("ec6Qi7/vciVw+7ysvf5j\n", "PZrSzdqbEU0=\n");

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f3499 = StringFog.decrypt("2P4miwx6D37uzxY=\n", "nKpk2WkUaxs=\n");

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static final String f3498 = StringFog.decrypt("FUuv6kBnzV4/ep/nTVbYVT96nw==\n", "UR/tqyQlrDA=\n");

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static final String f3497 = StringFog.decrypt("XVV3vDiw4qV8Q1STMpfxmnByQZgyl/E=\n", "GQE1/Vzyg9Y=\n");

    /* JADX INFO: renamed from: ᕄ, reason: contains not printable characters */
    public static final String f3496 = StringFog.decrypt("3fg7J+1BwcT85RcS7HHTw/DYEAflT8nE7ckXA/s=\n", "max5ZokDoLc=\n");

    /* JADX INFO: renamed from: ᕃ, reason: contains not printable characters */
    public static final String f3495 = StringFog.decrypt("bwXNKRmQR3BHM+4LFg==\n", "K1GPaH3TJhw=\n");

    /* JADX INFO: renamed from: ᕂ, reason: contains not printable characters */
    public static final String f3494 = StringFog.decrypt("/S0qzDx9X+fYFwzoPHRO5M0cBugq\n", "uXlojVg4J5c=\n");

    /* JADX INFO: renamed from: ᔽ, reason: contains not printable characters */
    public static final String f3493 = StringFog.decrypt("kzvlvZkJxSWyHdSIlDTCMLsjzo+JJcU0pQ==\n", "12+n/P1Aq1E=\n");

    /* JADX INFO: renamed from: ᔺ, reason: contains not printable characters */
    public static final String f3492 = StringFog.decrypt("H9N+ctBTdSkv4lJWxg==\n", "W4c8M7QfHFo=\n");

    /* JADX INFO: renamed from: ᔹ, reason: contains not printable characters */
    public static final String f3491 = StringFog.decrypt("IfL+57bPj6QH+NL1sOOJsQ==\n", "dbCzhtiu6ME=\n");

    /* JADX INFO: renamed from: ᔲ, reason: contains not printable characters */
    public static final String f3490 = StringFog.decrypt("RXsO9RvZoZx+SxjoDMy9i3Q=\n", "ETlLjX661Og=\n");

    /* JADX INFO: renamed from: ᔱ, reason: contains not printable characters */
    public static final String f3489 = StringFog.decrypt("g4kIBEjmgKixjRI5T/OJm6GNEjtP5pw=\n", "wvl7TSaS5do=\n");

    /* JADX INFO: renamed from: ᓮ, reason: contains not printable characters */
    public static final String f3488 = StringFog.decrypt("YwbK7utEHI5vB4mh+lpTlWQaiaHpXRSCaR3e7stZDr1uHcKy+V0UgGkIy4HpXRSCaR3e\n", "AGmnwIopffQ=\n");

    /* JADX INFO: renamed from: ᐱ, reason: contains not printable characters */
    public static final String f3487 = StringFog.decrypt("fGMpjfr1ToRUZTO45w==\n", "PRNazJ60LfA=\n");

    /* JADX INFO: renamed from: Ꮭ, reason: contains not printable characters */
    public static final String f3486 = StringFog.decrypt("l0KsUsUBVfqbQ+8d1B8a4ZBe7x3HGF32nVm4UuUcR8GQbKIIzRpd9I0=\n", "9C3BfKRsNIA=\n");

    /* JADX INFO: renamed from: Ꮧ, reason: contains not printable characters */
    public static final String f3485 = StringFog.decrypt("84eTUyCrDyXF\n", "svfgEkT9ZkA=\n");

    /* JADX INFO: renamed from: პ, reason: contains not printable characters */
    public static final String f3484 = StringFog.decrypt("g2eX\n", "whfkF/aeTps=\n");

    /* JADX INFO: renamed from: ე, reason: contains not printable characters */
    public static final String f3483 = StringFog.decrypt("b3qi4S8=\n", "LgrRoEuOVww=\n");

    /* JADX INFO: renamed from: ງ, reason: contains not printable characters */
    public static final String f3482 = StringFog.decrypt("NjFvFSAq82QDM3M4KAzu\n", "d0EcVERpnAo=\n");

    /* JADX INFO: renamed from: อ, reason: contains not printable characters */
    public static final String f3481 = StringFog.decrypt("ZCmXQvzbN7xRPIpm6g==\n", "JVnkA5iXXs8=\n");

    /* JADX INFO: renamed from: ม, reason: contains not printable characters */
    public static final String f3480 = StringFog.decrypt("UBCHdQzfVKZkBYdAJORCo3QOkUY=\n", "EWD0NGiNMdc=\n");

    /* JADX INFO: renamed from: น, reason: contains not printable characters */
    public static final String f3479 = StringFog.decrypt("CNFCFk0mGa0kwEU=\n", "SaExVylgdt8=\n");

    /* JADX INFO: renamed from: ต, reason: contains not printable characters */
    public static final String f3478 = StringFog.decrypt("nt8IWOm/uC66\n", "3697GY3rwV4=\n");

    /* JADX INFO: renamed from: ฑ, reason: contains not printable characters */
    public static final String f3477 = StringFog.decrypt("y+jr4TumZr3//evU\n", "ipiYoF/0A8w=\n");

    /* JADX INFO: renamed from: ঢ়, reason: contains not printable characters */
    public static final String f3476 = StringFog.decrypt("MTE5oktj/6wEMTyWXmPK\n", "VlRN4zsQvsg=\n");

    /* JADX INFO: renamed from: ষ, reason: contains not printable characters */
    public static final String f3475 = StringFog.decrypt("iWnXjk+WqB6IYw==\n", "7gyjzCby4XA=\n");

    /* JADX INFO: renamed from: ঘ, reason: contains not printable characters */
    public static final String f3474 = StringFog.decrypt("OA7BbtH49gAPBNxQ1w==\n", "X2u1PqORlWU=\n");

    /* JADX INFO: renamed from: খ, reason: contains not printable characters */
    public static final String f3473 = StringFog.decrypt("NQzEFmD0DpcnANQ=\n", "UmmwRQybesI=\n");

    /* JADX INFO: renamed from: এ, reason: contains not printable characters */
    public static final String f3472 = StringFog.decrypt("jM2LeQJXjv2tx41VE1A=\n", "66j/OHIkz5k=\n");

    /* JADX INFO: renamed from: ऱ, reason: contains not printable characters */
    public static final String f3471 = StringFog.decrypt("/+efmll5J57855k=\n", "mILr2z01SP8=\n");

    /* JADX INFO: renamed from: ܟ, reason: contains not printable characters */
    public static final String f3470 = StringFog.decrypt("8Miqjj93FPfg\n", "l63ez1shfZI=\n");

    public C1181(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        Matcher matcher = Pattern.compile(StringFog.decrypt("2tbLA8XfuHSp188FtA==\n", "9PzmK56D3Fo=\n")).matcher(AdRegistration.getVersion());
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f3532, new C1322(this));
        map.put(f3531, new C1294(this));
        map.put(f3530, new C1293(this));
        map.put(f3517, new C1284(this));
        map.put(f3529, new C1282(this));
        map.put(f3528, new C1276(this));
        map.put(f3527, new C1219(this));
        map.put(f3526, new C1211(this));
        map.put(f3525, new C1209(this));
        map.put(f3524, new C1358(this));
        map.put(f3523, new C1351(this));
        map.put(f3522, new C1349(this));
        map.put(f3521, new C1346(this));
        map.put(f3520, new C1345(this));
        map.put(f3519, new C1344(this));
        map.put(f3518, new C1342(this));
        map.put(f3476, new C1329(this));
        map.put(f3475, new C1324(this));
        map.put(f3474, new C1323(this));
        map.put(f3473, new C1321(this));
        map.put(f3472, new C1312(this));
        map.put(f3471, new C1311(this));
        map.put(f3470, new C1301(this));
        return map;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    public final String mo10756() {
        return AdRegistration.getVersion();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01d8  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -2137858584:
                b = !str.equals(f3508) ? (byte) -1 : (byte) 8;
                break;
            case -2133119933:
                if (str.equals(f3482)) {
                    b = 34;
                    break;
                }
                break;
            case -1987686071:
                if (str.equals(f3492)) {
                    b = Ascii.CAN;
                    break;
                }
                break;
            case -1885106463:
                if (str.equals(f3515)) {
                    b = 1;
                    break;
                }
                break;
            case -1879113962:
                if (str.equals(f3504)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case -1879025222:
                if (str.equals(f3505)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case -1554728876:
                if (str.equals(f3512)) {
                    b = 4;
                    break;
                }
                break;
            case -1464660218:
                if (str.equals(f3496)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case -1358954558:
                if (str.equals(f3501)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case -1293925587:
                if (str.equals(f3513)) {
                    b = 3;
                    break;
                }
                break;
            case -1291566264:
                if (str.equals(f3477)) {
                    b = 39;
                    break;
                }
                break;
            case -1092884085:
                if (str.equals(f3510)) {
                    b = 6;
                    break;
                }
                break;
            case -1090060454:
                if (str.equals(f3507)) {
                    b = 9;
                    break;
                }
                break;
            case -832298225:
                if (str.equals(f3491)) {
                    b = Ascii.EM;
                    break;
                }
                break;
            case -791598050:
                if (str.equals(f3479)) {
                    b = 37;
                    break;
                }
                break;
            case -723985259:
                if (str.equals(f3499)) {
                    b = 17;
                    break;
                }
                break;
            case -696695160:
                if (str.equals(f3514)) {
                    b = 2;
                    break;
                }
                break;
            case -694845532:
                if (str.equals(f3511)) {
                    b = 5;
                    break;
                }
                break;
            case -466918522:
                if (str.equals(f3497)) {
                    b = 19;
                    break;
                }
                break;
            case -341719851:
                if (str.equals(f3498)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case -300800492:
                if (str.equals(f3490)) {
                    b = Ascii.SUB;
                    break;
                }
                break;
            case -197992833:
                if (str.equals(f3489)) {
                    b = Ascii.ESC;
                    break;
                }
                break;
            case -27446238:
                if (str.equals(f3494)) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case 66052:
                if (str.equals(f3484)) {
                    b = 32;
                    break;
                }
                break;
            case 63478087:
                if (str.equals(f3483)) {
                    b = 33;
                    break;
                }
                break;
            case 355568411:
                if (str.equals(f3481)) {
                    b = 35;
                    break;
                }
                break;
            case 568188517:
                if (str.equals(f3500)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case 620798166:
                if (str.equals(f3506)) {
                    b = 10;
                    break;
                }
                break;
            case 788901082:
                if (str.equals(f3495)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case 1036908700:
                if (str.equals(f3516)) {
                    b = 0;
                    break;
                }
                break;
            case 1251356764:
                if (str.equals(f3486)) {
                    b = Ascii.RS;
                    break;
                }
                break;
            case 1306698049:
                if (str.equals(f3509)) {
                    b = 7;
                    break;
                }
                break;
            case 1328085269:
                if (str.equals(f3493)) {
                    b = Ascii.ETB;
                    break;
                }
                break;
            case 1340383521:
                if (str.equals(f3478)) {
                    b = 38;
                    break;
                }
                break;
            case 1340427404:
                if (str.equals(f3485)) {
                    b = Ascii.US;
                    break;
                }
                break;
            case 1600627740:
                if (str.equals(f3480)) {
                    b = 36;
                    break;
                }
                break;
            case 1648408950:
                if (str.equals(f3487)) {
                    b = Ascii.GS;
                    break;
                }
                break;
            case 1713728997:
                if (str.equals(f3488)) {
                    b = Ascii.FS;
                    break;
                }
                break;
            case 2019413793:
                if (str.equals(f3503)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case 2144664800:
                if (str.equals(f3502)) {
                    b = Ascii.SO;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                return AdRegistration.class;
            case 1:
            case 2:
                return DTBActivity.class;
            case 3:
            case 4:
                return DTBInterstitialActivity.class;
            case 5:
            case 6:
                return DTBAdActivity.class;
            case 7:
                return DTBAdInterstitial.class;
            case 8:
                return DTBAdLoader.class;
            case 9:
                return DTBAdRequest.class;
            case 10:
                return DTBAdResponse.class;
            case 11:
            case 12:
                return DTBAdView.class;
            case 13:
                return DTBAdSize.class;
            case 14:
                return DTBAdViewSupportClient.class;
            case 15:
                return DTBFetchFactory.class;
            case 16:
                return DTBFetchManager.class;
            case 17:
                return DTBRenderer.class;
            case 18:
                return DTBAdBannerListener.class;
            case 19:
                return DTBAdBaseBannerListener.class;
            case 20:
                return DTBAdBaseInterstitialListener.class;
            case 21:
                return DTBAdCallback.class;
            case 22:
                return DTBAdExpandedListener.class;
            case 23:
                return DTBAdInterstitialListener.class;
            case 24:
                return DTBAdListener.class;
            case 25:
                return C1189.class;
            case 26:
                return C1206.class;
            case 27:
            case 28:
                return ApsInterstitialActivity.class;
            case 29:
            case 30:
                return ApsAdActivity.class;
            case 31:
                return ApsAdView.class;
            case 32:
                return Aps.class;
            case 33:
                return ApsAd.class;
            case 34:
                return ApsAdController.class;
            case 35:
                return ApsAdListener.class;
            case 36:
                return ApsAdRequestListener.class;
            case 37:
                return ApsAdFormat.class;
            case 38:
                return ApsAdType.class;
            case 39:
                return ApsAdRequest.class;
            default:
                return null;
        }
    }
}
