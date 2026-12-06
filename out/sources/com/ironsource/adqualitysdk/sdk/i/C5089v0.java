package com.ironsource.adqualitysdk.sdk.i;

import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.vungle.warren.AdActivity;
import com.vungle.warren.AdvertisementPresentationFactory;
import com.vungle.warren.PlayAdCallback;
import com.vungle.warren.Vungle;
import com.vungle.warren.VungleApiClient;
import com.vungle.warren.VungleBanner;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Placement;
import com.vungle.warren.model.Report;
import com.vungle.warren.persistence.Repository;
import com.vungle.warren.ui.VungleActivity;
import com.vungle.warren.ui.VungleWebViewActivity;
import com.vungle.warren.ui.contract.AdContract;
import com.vungle.warren.ui.contract.LocalAdContract;
import com.vungle.warren.ui.contract.WebAdContract;
import com.vungle.warren.ui.presenter.LocalAdPresenter;
import com.vungle.warren.ui.presenter.MRAIDAdPresenter;
import com.vungle.warren.ui.view.LocalAdView;
import com.vungle.warren.ui.view.MRAIDAdView;
import com.vungle.warren.ui.view.VungleBannerView;
import com.vungle.warren.ui.view.VungleNativeView;
import com.vungle.warren.ui.view.VungleWebClient;
import com.vungle.warren.ui.view.WebViewAPI;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5089v0 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public String f604;

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f603 = StringFog.decrypt("XgAxw5Xk/D1eBRHXk+U=\n", "N3N4rfaBkkk=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f602 = StringFog.decrypt("txwCmqMzGx+7HAKSow==\n", "0Hl228d+em0=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f601 = StringFog.decrypt("YhZ+WSy+gWlsFGQ=\n", "BXMKGk3T8Qg=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f600 = StringFog.decrypt("zpKsXqdr+ZXGlrx7qnDyrNubqw==\n", "qffYGsgcl/k=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f599 = StringFog.decrypt("TCCfpbvAGulGIIWB\n", "K0Xr9deheYw=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f598 = StringFog.decrypt("UTV0WQ5okxJx\n", "BlAWGGo++nc=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f597 = StringFog.decrypt("jzsI5IHpS/OrOwTRgMs=\n", "2F5qpeW5OZY=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f596 = StringFog.decrypt("n/KlTBYYz1eY3g==\n", "yJfHGn99uBY=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f595 = StringFog.decrypt("fwPfmMdVcpdLNd2Wzl5R\n", "KXax/6swJfI=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f594 = StringFog.decrypt("/qihpzKHjI3an5c=\n", "s/rg7nbG6Ns=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f593 = StringFog.decrypt("Jn8fnvQP7X4OSj+j1Q==\n", "ay1e17BLiBI=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f592 = StringFog.decrypt("Ai6Uv9m9GB8mJ4e035kDCTAvjK7Ouy4pNS+MruegAhgmJIeo\n", "Q0ri2qvJcWw=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f591 = StringFog.decrypt("SnNyJ1OjfI5/bg==\n", "CxczRCfKCuc=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f590 = StringFog.decrypt("x2w/xlnB\n", "kRlRoTWkdVc=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f589 = StringFog.decrypt("iQQMbY32YASrGBRjleo=\n", "33FiCuGTIWc=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f588 = StringFog.decrypt("ymM3Hj2XW4/FaXRHKpBHjcciL1lltECGzmA/cSiWXJ7AeCM=\n", "qQxaMEviNeg=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f587 = StringFog.decrypt("ZJ/27MDAjCRAluXnxg==\n", "JfuAibK05Vc=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f586 = StringFog.decrypt("/vH3YAChUgza\n", "rp2WA2XMN2I=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f585 = StringFog.decrypt("WXH6T5bWOTJtUv1NjfINI2Zy/VyD\n", "DwSUKPqzblc=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f584 = StringFog.decrypt("AkizM2dPLMcNQvBqcEgwxQ8Jq3Q/bDfOBku7SnRYFMkEUJ9+ZVM0yRVe\n", "YSfeHRE6QqA=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f583 = StringFog.decrypt("4bMfL71hGxDdsxw3n24=\n", "sd9+VvwFWHE=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f582 = StringFog.decrypt("Z//xpSeV\n", "NZqBylXhS+w=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f581 = StringFog.decrypt("GGUzZZZwVyg4eQ==\n", "SgBDCuUZI0c=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f580 = StringFog.decrypt("kZEXr3qH4gGzgQ==\n", "0PVUwBTzkGA=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f579 = StringFog.decrypt("Ff3AKOuJsWU2/Nc75quh\n", "WZKjSYfI1SY=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f578 = StringFog.decrypt("Kia36mGCb30PLKM=\n", "ZknUiw3DCys=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f577 = StringFog.decrypt("1qFYlcwsGW3t\n", "ms479KB6cAg=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f576 = StringFog.decrypt("iEHUpK8+Xo23S9mxphw=\n", "xC63xcNuLOg=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f575 = StringFog.decrypt("ljVSZRxWSXm0JU5LFlReaqM4Ym8fR1VshyN0eRdMT32l\n", "11ERCnIiOxg=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f574 = StringFog.decrypt("1vrGpg+RaITy89WtCbVzkuT73rcckWiY+djRoAmKc44=\n", "l56ww33lAfc=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f573 = StringFog.decrypt("DAyJYUIYv4oyBpllQC2+qA==\n", "QGPqAC5Z29o=\n");

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f572 = StringFog.decrypt("g1jDUWm2fPi8b/F9Q4N92g==\n", "zgqCGC33GKg=\n");

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f571 = StringFog.decrypt("OT4LOs+JdRoBJQAv\n", "b0tlXaPsN3s=\n");

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static final String f570 = StringFog.decrypt("QFWea8CD/25PX90y14TjbE0UpTDYkf1sYVudK9OE\n", "IzrzRbb2kQk=\n");

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static final String f569 = StringFog.decrypt("rz0WAQ3TNAyNIQ4DN98fGg==\n", "+Uh4ZmG2em0=\n");

    /* JADX INFO: renamed from: ᕄ, reason: contains not printable characters */
    public static final String f568 = StringFog.decrypt("EwVogGUcSD4cDyvZchtUPB5EcMc9H088B0RT230OSjw+C3HHZQxwMBUd\n", "cGoFrhNpJlk=\n");

    /* JADX INFO: renamed from: ᕃ, reason: contains not printable characters */
    public static final String f567 = StringFog.decrypt("6vpzNDWfPy7S4XghD5MYOA==\n", "vI8dU1n6fU8=\n");

    /* JADX INFO: renamed from: ᕂ, reason: contains not printable characters */
    public static final String f566 = StringFog.decrypt("bi5SPRwvyz9hJBFkCyjXPWNvSnpELMw9em9pZgQ9yT1PIFF9DyjzMWg2\n", "DUE/E2papVg=\n");

    public C5089v0(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        String strMo10756 = mo10756();
        if (strMo10756 != null) {
            return strMo10756.split(StringFog.decrypt("ag==\n", "Rbeg1O1rkZE=\n"))[1];
        }
        return null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f599, new C5080q0(this));
        map.put(f603, new C5081r0(this));
        map.put(f602, new C5083s0(this));
        map.put(f601, new C5085t0(this));
        map.put(f600, new C5087u0(this));
        return map;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    public final String mo10756() {
        if (this.f604 == null) {
            C0757 c0757 = C0904.m11061().f2482;
            C0774 c0774 = new C0811().f2188;
            c0774.f2102 = String.class;
            c0774.f4105 |= 8;
            c0774.f4104 |= 16;
            C0757 c07572 = C0904.m11061().f2482;
            ArrayList arrayList = new ArrayList();
            c07572.m11010(VungleApiClient.class, c0774, arrayList);
            String str = null;
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) ((Field) it.next()).get(null);
                    if (str2.startsWith(StringFog.decrypt("7gtE8KwKv2/ZBEX5\n", "uH4ql8Bv/gI=\n")) || str2.startsWith(StringFog.decrypt("5+jQqLRKVVre9No=\n", "sZ2+z9gvESg=\n"))) {
                        str = str2.split(StringFog.decrypt("bA==\n", "V8JXZYKGkfI=\n"))[0];
                        break;
                    }
                }
            } catch (Exception unused) {
            }
            this.f604 = str;
            this.f1387 = str;
        }
        return this.f604;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0184  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -2075872274:
                b = !str.equals(f572) ? (byte) -1 : (byte) 17;
                break;
            case -2012803321:
                if (str.equals(f568)) {
                    b = 32;
                    break;
                }
                break;
            case -1853707364:
                if (str.equals(f566)) {
                    b = Ascii.RS;
                    break;
                }
                break;
            case -1850654380:
                if (str.equals(f582)) {
                    b = 8;
                    break;
                }
                break;
            case -1836618638:
                if (str.equals(f591)) {
                    b = Ascii.SUB;
                    break;
                }
                break;
            case -1740904301:
                if (str.equals(f578)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case -1721428911:
                if (str.equals(f590)) {
                    b = 0;
                    break;
                }
                break;
            case -1057659822:
                if (str.equals(f592)) {
                    b = Ascii.EM;
                    break;
                }
                break;
            case -965507231:
                if (str.equals(f596)) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case -899612152:
                if (str.equals(f584)) {
                    b = 4;
                    break;
                }
                break;
            case -828205665:
                if (str.equals(f594)) {
                    b = Ascii.ETB;
                    break;
                }
                break;
            case -747599243:
                if (str.equals(f580)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case -498060603:
                if (str.equals(f586)) {
                    b = 6;
                    break;
                }
                break;
            case -350701718:
                if (str.equals(f581)) {
                    b = 10;
                    break;
                }
                break;
            case -92732536:
                if (str.equals(f570)) {
                    b = Ascii.FS;
                    break;
                }
                break;
            case 156342925:
                if (str.equals(f569)) {
                    b = Ascii.US;
                    break;
                }
                break;
            case 315438882:
                if (str.equals(f567)) {
                    b = Ascii.GS;
                    break;
                }
                break;
            case 332396988:
                if (str.equals(f598)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case 505165239:
                if (str.equals(f585)) {
                    b = 3;
                    break;
                }
                break;
            case 670892517:
                if (str.equals(f587)) {
                    b = 5;
                    break;
                }
                break;
            case 746354589:
                if (str.equals(f576)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case 798818448:
                if (str.equals(f577)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case 1033471823:
                if (str.equals(f588)) {
                    b = 2;
                    break;
                }
                break;
            case 1110462460:
                if (str.equals(f593)) {
                    b = Ascii.CAN;
                    break;
                }
                break;
            case 1205766784:
                if (str.equals(f589)) {
                    b = 1;
                    break;
                }
                break;
            case 1208038126:
                if (str.equals(f595)) {
                    b = 7;
                    break;
                }
                break;
            case 1230133745:
                if (str.equals(f597)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case 1461477995:
                if (str.equals(f574)) {
                    b = 19;
                    break;
                }
                break;
            case 1611471226:
                if (str.equals(f573)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case 1731532800:
                if (str.equals(f579)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case 1766407901:
                if (str.equals(f571)) {
                    b = Ascii.ESC;
                    break;
                }
                break;
            case 1777696764:
                if (str.equals(f583)) {
                    b = 9;
                    break;
                }
                break;
            case 1861686093:
                if (str.equals(f575)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                return Vungle.class;
            case 1:
            case 2:
                return VungleActivity.class;
            case 3:
            case 4:
                return VungleWebViewActivity.class;
            case 5:
                return Advertisement.class;
            case 6:
                return Placement.class;
            case 7:
                return VungleWebClient.class;
            case 8:
                return Report.class;
            case 9:
                return PlayAdCallback.class;
            case 10:
                return Repository.class;
            case 11:
                return AdContract.class;
            case 12:
                return LocalAdContract.class;
            case 13:
                return LocalAdView.class;
            case 14:
                return LocalAdContract.LocalView.class;
            case 15:
                return LocalAdContract.LocalPresenter.class;
            case 16:
                return LocalAdPresenter.class;
            case 17:
                return MRAIDAdPresenter.class;
            case 18:
                return AdContract.AdvertisementPresenter.class;
            case 19:
                return AdvertisementPresentationFactory.class;
            case 20:
                return WebAdContract.WebAdView.class;
            case 21:
                return WebAdContract.WebAdPresenter.class;
            case 22:
                return WebViewAPI.class;
            case 23:
                return MRAIDAdView.class;
            case 24:
                return WebViewAPI.MRAIDDelegate.class;
            case 25:
                return AdContract.AdvertisementPresenter.EventListener.class;
            case 26:
                return AdActivity.class;
            case 27:
            case 28:
                return VungleBanner.class;
            case 29:
            case 30:
                return VungleBannerView.class;
            case 31:
            case 32:
                return VungleNativeView.class;
            default:
                return null;
        }
    }
}
