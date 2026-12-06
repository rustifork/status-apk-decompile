package com.ironsource.adqualitysdk.sdk.i;

import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.tapjoy.TJActionRequest;
import com.tapjoy.TJAdUnit;
import com.tapjoy.TJAdUnitActivity;
import com.tapjoy.TJAdUnitJSBridge;
import com.tapjoy.TJAwardCurrencyListener;
import com.tapjoy.TJContentActivity;
import com.tapjoy.TJCurrency;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementData;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementVideoListener;
import com.tapjoy.TJSplitWebView;
import com.tapjoy.TJVideoListener;
import com.tapjoy.TJWebView;
import com.tapjoy.Tapjoy;
import com.tapjoy.mraid.view.ActionHandler;
import com.tapjoy.mraid.view.Browser;
import com.tapjoy.mraid.view.MraidView;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0501 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f1207 = StringFog.decrypt("FwUXw/tEu80dBQ3n2US1zQ==\n", "cGBjk5cl2Kg=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f1206 = StringFog.decrypt("m+ZDc5vu\n", "/IM3JumCPX0=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f1205 = StringFog.decrypt("MKvyvQh3EFsyvfaaEnAF\n", "V86G9XwDYAk=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f1204 = StringFog.decrypt("/Q4pLjU8Sg==\n", "mmtdYFRRL6o=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f1203 = StringFog.decrypt("5L2794oOt1Xtvb0=\n", "g9jPu+N9wzA=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f1202 = StringFog.decrypt("Lp4dp1JkthEFkhqFXm62DA==\n", "Sftp8TsA034=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f1201 = StringFog.decrypt("E2l+Z+znRsQGYA==\n", "dAwKK42UMpE=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f1200 = StringFog.decrypt("m+40UvK3hMak4jNw/r2E2w==\n", "6ItABJvT4ak=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f1199 = StringFog.decrypt("AwnfCEZSW1QWIOoFZVVGWQ==\n", "V0OebBM8MiA=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f1198 = StringFog.decrypt("UcxclTdJs6Rd2h/vCWmnm1zKRfogXKq4W9dI\n", "MqMxu0Mow84=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f1197 = StringFog.decrypt("jvPAzn8oE/au+ODVeCof7KM=\n", "2rmDoRFcdpg=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f1196 = StringFog.decrypt("ZBTU57OlvoFoApedjYehhXMe172Gp7qCcRLNsA==\n", "B3u5ycfEzus=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f1195 = StringFog.decrypt("cjIXE8KCqOxDFjM7wpWs\n", "JnhHf6PhzYE=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f1194 = StringFog.decrypt("iyl8howVz/qo\n", "32Mr4+5Dpp8=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f1193 = StringFog.decrypt("+Mr5qBukhJb03LrSJZKRns3M8fE=\n", "m6WUhm/F9Pw=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f1192 = StringFog.decrypt("s5jB3faSgnmtgcLLypiMaA==\n", "59KAuaP86w0=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f1191 = StringFog.decrypt("Q2c1FbO6rMZ0VA==\n", "Fy12YMHIyag=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f1190 = StringFog.decrypt("B6xivXY//O82iEY=\n", "U+Yy0RdcmYI=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f1189 = StringFog.decrypt("oNW34Y56Gv6m+of3n2AB\n", "9J/2gvoTdZA=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f1188 = StringFog.decrypt("DtkG7c9erC0v4TX/wE+xIjPgM//ASbo=\n", "WpNHmq4syG4=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f1187 = StringFog.decrypt("ogIYObBFvAo=\n", "9khZXeUr1X4=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f1186 = StringFog.decrypt("G6lq/z2Ub9gqjU7fNYR+0CGGSA==\n", "T+M6k1z3CrU=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f1185 = StringFog.decrypt("t7tBL78DGHKKgmMjtQMF\n", "4/EXRttmdz4=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f1184 = StringFog.decrypt("CQWkULEOOGsKKodijQUmUzQ8kVGKBSM=\n", "XU/lNORgUR8=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f1183 = StringFog.decrypt("+IzjLrL8Xc/6r8YviN5dyNijzC+V\n", "rMaiSueSNLs=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f1182 = StringFog.decrypt("prqunMiUZZeXnoqmwJNllb6ZjYTMmWWI\n", "8vD+8Kn3APo=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f1181 = StringFog.decrypt("RrRnfUZ1c+B8\n", "C8YGFCIjGoU=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f1180 = StringFog.decrypt("DrSaIx7Kj+wCotlgGMqW4kOtnmgdhbL0DLKTWwPOiA==\n", "bdv3DWqr/4Y=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f1179 = StringFog.decrypt("JDHS4luSWwkLNsruRg==\n", "ZVKmizT8E2g=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f1178 = StringFog.decrypt("hMXzyQG0yBeI07CKB7TRGcnc94IC+/kek8PxiT201hmLz+w=\n", "56qe53XVuH0=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f1177 = StringFog.decrypt("lQevQ1s8rQ==\n", "13XANChZ3+0=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f1176 = StringFog.decrypt("3xyn1zSiwDvTCuSUMqLZNZIFo5w37fIj0wS5nDI=\n", "vHPK+UDDsFE=\n");

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f1175 = StringFog.decrypt("mhLdg3lZK5arOtiacEc=\n", "zliO8xUwX8E=\n");

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f1174 = StringFog.decrypt("ysEYYnJyzB7G11sYTEDMGMDaIilkRdUR3g==\n", "qa51TAYTvHQ=\n");

    public C0501(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        return Tapjoy.getVersion();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f1207, new C0515(this));
        map.put(f1206, new C0492(this));
        map.put(f1205, new C0491(this));
        map.put(f1204, new C0490(this));
        map.put(f1203, new C0795(this));
        map.put(f1202, new C0506(this));
        map.put(f1200, new C0505(this));
        map.put(f1201, new C0502(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012f  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1983375197:
                b = !str.equals(f1189) ? (byte) -1 : Ascii.SYN;
                break;
            case -1687314074:
                if (str.equals(f1176)) {
                    b = 8;
                    break;
                }
                break;
            case -1640254126:
                if (str.equals(f1197)) {
                    b = 2;
                    break;
                }
                break;
            case -1628534628:
                if (str.equals(f1181)) {
                    b = 9;
                    break;
                }
                break;
            case -1429063965:
                if (str.equals(f1186)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case -1414965228:
                if (str.equals(f1179)) {
                    b = 5;
                    break;
                }
                break;
            case -1147119309:
                if (str.equals(f1193)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case -872754855:
                if (str.equals(f1195)) {
                    b = 4;
                    break;
                }
                break;
            case -721136035:
                if (str.equals(f1187)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case -668579974:
                if (str.equals(f1180)) {
                    b = 10;
                    break;
                }
                break;
            case -593336436:
                if (str.equals(f1188)) {
                    b = Ascii.ETB;
                    break;
                }
                break;
            case -217417742:
                if (str.equals(f1178)) {
                    b = 6;
                    break;
                }
                break;
            case 178410181:
                if (str.equals(f1174)) {
                    b = Ascii.EM;
                    break;
                }
                break;
            case 206635148:
                if (str.equals(f1199)) {
                    b = 0;
                    break;
                }
                break;
            case 268330895:
                if (str.equals(f1192)) {
                    b = 19;
                    break;
                }
                break;
            case 327820672:
                if (str.equals(f1182)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case 705136807:
                if (str.equals(f1191)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case 741045788:
                if (str.equals(f1198)) {
                    b = 1;
                    break;
                }
                break;
            case 832039888:
                if (str.equals(f1184)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case 906946425:
                if (str.equals(f1185)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case 1317517621:
                if (str.equals(f1175)) {
                    b = Ascii.CAN;
                    break;
                }
                break;
            case 1504750787:
                if (str.equals(f1194)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case 1519750415:
                if (str.equals(f1190)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case 1815593736:
                if (str.equals(f1177)) {
                    b = 7;
                    break;
                }
                break;
            case 1891461874:
                if (str.equals(f1183)) {
                    b = 17;
                    break;
                }
                break;
            case 2041573826:
                if (str.equals(f1196)) {
                    b = 3;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return TJAdUnitActivity.class;
            case 2:
            case 3:
                return TJContentActivity.class;
            case 4:
                return TJPlacementData.class;
            case 5:
            case 6:
                return ActionHandler.class;
            case 7:
            case 8:
                return Browser.class;
            case 9:
            case 10:
                return MraidView.class;
            case 11:
            case 12:
                return TJWebView.class;
            case 13:
                return TJAdUnit.class;
            case 14:
                return TJPlacementListener.class;
            case 15:
                return TJVideoListener.class;
            case 16:
                return TJAdUnit.TJAdUnitWebViewListener.class;
            case 17:
                return TJAdUnit.TJAdUnitVideoListener.class;
            case 18:
                return TJPlacementVideoListener.class;
            case 19:
                return TJAdUnitJSBridge.class;
            case 20:
                return TJCurrency.class;
            case 21:
                return TJPlacement.class;
            case 22:
                return TJActionRequest.class;
            case 23:
                return TJAwardCurrencyListener.class;
            case 24:
            case 25:
                return TJSplitWebView.class;
            default:
                return null;
        }
    }
}
