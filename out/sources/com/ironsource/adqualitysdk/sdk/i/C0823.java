package com.ironsource.adqualitysdk.sdk.i;

import com.fyber.FairBid;
import com.fyber.fairbid.ads.ImpressionData;
import com.fyber.fairbid.ads.Interstitial;
import com.fyber.fairbid.ads.PlacementType;
import com.fyber.fairbid.ads.Rewarded;
import com.fyber.fairbid.ads.ShowOptions;
import com.fyber.fairbid.ads.interstitial.InterstitialListener;
import com.fyber.fairbid.ads.rewarded.RewardedListener;
import com.fyber.fairbid.common.lifecycle.EventStream;
import com.fyber.fairbid.internal.Constants;
import com.fyber.fairbid.mediation.MediationManager;
import com.fyber.fairbid.mediation.abstr.CachedAd;
import com.fyber.fairbid.mediation.abstr.NetworkAdapter;
import com.fyber.fairbid.mediation.adapter.AdapterConfiguration;
import com.fyber.fairbid.mediation.adapter.AdapterPool;
import com.fyber.fairbid.mediation.config.MediationConfig;
import com.fyber.fairbid.sdk.placements.Placement;
import com.fyber.fairbid.sdk.placements.PlacementsHandler;
import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᒉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0823 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f2252 = StringFog.decrypt("+zZt2w5CjJXoOnb4JkeLlfs2a98FVZGV8jB8\n", "nFMZlmsm5fQ=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f2251 = StringFog.decrypt("lRN2R3e3rP2XJm5ncIa46JwCVn9jhg==\n", "8nYCBhPj1Y0=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f2250 = StringFog.decrypt("MZ8MZGhRDAQliRFCa2UfFTeqFExmRBMEOI4sVHVE\n", "Vvp4LQUhfmE=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f2249 = StringFog.decrypt("MdRYmuvWdVklwkW86OJmSDfjSb3iw3VVONZ/t+0=\n", "VrEs04amBzw=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f2248 = StringFog.decrypt("T0BpQog48itbVnRkiwzhOkl3eGWBLfInRkJOb44e5TxbTHJl\n", "KCUdC+VIgE4=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f2247 = StringFog.decrypt("JGsp1Rt6pW4wfTTzGE62fyJKOPEXZLNYLHsv/xM=\n", "Qw5dnHYK1ws=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f2246 = StringFog.decrypt("Am3pUsUNV5MWe/R0xjlEggRe/GnBHEuCLGw=\n", "ZQidG6h9JfY=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f2245 = StringFog.decrypt("S5Fh3nK+b+Rfh3z4cYp89U26cONPr2TuWYA=\n", "LPQVlx/OHYE=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f2244 = StringFog.decrypt("VPc3SKrmPPtA4SpuqdIv6lLRMWSm4ifoVtsn\n", "M5JDAceWTp4=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f2243 = StringFog.decrypt("DmpUoVvZxBYafEmHWO3XBwhORJ5T28IaGmpSrFnE1xoH\n", "aQ8g6DaptnM=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f2242 = StringFog.decrypt("VprtvBVDkrlCjPCaFneBqFC8+JgIUom7X7b9\n", "Mf+Z9Xgz4Nw=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f2241 = StringFog.decrypt("adKDSMbuFfM=\n", "Drf3CbaeXJc=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f2240 = StringFog.decrypt("JIHluRUInjI=\n", "Q+SR6mFn7Fc=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f2239 = StringFog.decrypt("tzPhzm/xHtW1JNbgZfYHxqUk9Pti/wDS\n", "0FaVjwuQbqE=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f2238 = StringFog.decrypt("DzMoErcMqMMFMzI2mgmf3xgz\n", "aFZcQttty6Y=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f2237 = StringFog.decrypt("e7Fsj/oUYCxxsXar2BRuLA==\n", "HNQY35Z1A0k=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f2236 = StringFog.decrypt("QYH30BWUDMZLge30Cr0OzUKI5vI=\n", "JuSDgHn1b6M=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f2235 = StringFog.decrypt("LeFdhuRoFS8vwUey7Q==\n", "SoQpx4A8bF8=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f2234 = StringFog.decrypt("cP9/p1IpiEVw7mKaVTyBe2rpf4tSOJ8=\n", "A5oL7jxd7Tc=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f2233 = StringFog.decrypt("T9rfi5cLfyFY2s+Vmw9qNlLa2Q==\n", "PL+r2fJ8HlM=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f2232 = StringFog.decrypt("d4Vi3Z1h38Z3hGXdiw==\n", "FvYRuO8VjLI=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f2231 = StringFog.decrypt("fUouqWvNzw==\n", "OytH2ymkq8I=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f2230 = StringFog.decrypt("BtGLzB8oV78l+Y7LHztbog==\n", "S7TvpX5cPtA=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f2229 = StringFog.decrypt("nZZZzOTB\n", "3PINtZSkDx8=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f2228 = StringFog.decrypt("wlqFgMTKqJrk\n", "gz72w6ukzvM=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f2227 = StringFog.decrypt("UUWgML/k4QFyY6s3uPnv\n", "HCDEWd6QiG4=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f2226 = StringFog.decrypt("uy18JSiogqyfMlUnI6GLp5k=\n", "60EdRk3F58I=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f2225 = StringFog.decrypt("wwJLi6FhgeDn\n", "k24q6MQM5I4=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f2224 = StringFog.decrypt("sSi7tCTzBv2ML669GukB4J0oqqM=\n", "+EbP0VaAcpQ=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f2223 = StringFog.decrypt("gV1JW/KHmTKfUU1O5Y2ZJA==\n", "0zg+OoDj/FY=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f2222 = StringFog.decrypt("esEdV855jwZcwilE32s=\n", "M6xtJasK/G8=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f2221 = StringFog.decrypt("bX1zouIOjNVQemar\n", "JBMHx5B9+Lw=\n");

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f2220 = StringFog.decrypt("gblPmZuFrhKlgVeKmw==\n", "0dUu+v7oy3w=\n");

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f2219 = StringFog.decrypt("LeyOu8oFQNk=\n", "f4n52rhhJb0=\n");

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static final String f2218 = StringFog.decrypt("O7s42PvuPgQHvSQ=\n", "aNNXr7SeSm0=\n");

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static final String f2217 = StringFog.decrypt("o2BCxYAXgi8=\n", "4AEhreVzw0s=\n");

    /* JADX INFO: renamed from: ᕄ, reason: contains not printable characters */
    public static final String f2216 = StringFog.decrypt("dcbumg5DLsVfwuqZBEM=\n", "O6Oa7WExRYQ=\n");

    /* JADX INFO: renamed from: ᕃ, reason: contains not printable characters */
    public static final String f2215 = StringFog.decrypt("BI42z2fZhAcqhTs=\n", "RepXvxO89lc=\n");

    /* JADX INFO: renamed from: ᕂ, reason: contains not printable characters */
    public static final String f2214 = StringFog.decrypt("kGnoj2ApoyG+Y++WczmjA6Vk5pE=\n", "0Q2J/xRM0WI=\n");

    /* JADX INFO: renamed from: ᔽ, reason: contains not printable characters */
    public static final String f2213 = StringFog.decrypt("V5kx9HFQSP53jjk=\n", "Eu9UmgUDPIw=\n");

    public C0823(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        try {
            try {
                return (String) FairBid.class.getDeclaredField(StringFog.decrypt("VFYJ2CJC7pNOXQw=\n", "BxJCh3QHvMA=\n")).get(null);
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            C0692 c0692 = C0904.m11061().f2481;
            String strDecrypt = StringFog.decrypt("Xjxyf7f9HXFdPHJ/t/0dcV08cn+3/WI=\n", "AGcuG+rWRl8=\n");
            c0692.getClass();
            return C0692.m10983((Object) null, FairBid.class, strDecrypt);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f2252, new C0891(this));
        map.put(f2251, new C0886(this));
        map.put(f2250, new C0869(this));
        map.put(f2249, new C0866(this));
        map.put(f2248, new C0864(this));
        map.put(f2247, new C0863(this));
        map.put(f2246, new C0829(this));
        map.put(f2245, new C0826(this));
        map.put(f2244, new C0824(this));
        map.put(f2243, new C0974(this));
        map.put(f2242, new C0970(this));
        map.put(f2241, new C0968(this));
        map.put(f2240, new C0960(this));
        map.put(f2239, new C0912(this));
        map.put(f2238, new C0908(this));
        map.put(f2237, new C0907(this));
        map.put(f2236, new C0905(this));
        map.put(f2235, new C0895(this));
        map.put(f2234, new C0894(this));
        map.put(f2233, new C0890(this));
        map.put(f2232, new C0887(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00dc  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -2041833493:
                b = !str.equals(f2215) ? (byte) -1 : Ascii.DLE;
                break;
            case -1598046662:
                if (str.equals(f2227)) {
                    b = 4;
                    break;
                }
                break;
            case -1115843213:
                if (str.equals(f2222)) {
                    b = 9;
                    break;
                }
                break;
            case -847426041:
                if (str.equals(f2214)) {
                    b = 17;
                    break;
                }
                break;
            case -498060603:
                if (str.equals(f2225)) {
                    b = 6;
                    break;
                }
                break;
            case -368841467:
                if (str.equals(f2217)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case -174936018:
                if (str.equals(f2219)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case 99044255:
                if (str.equals(f2220)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case 438795617:
                if (str.equals(f2216)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case 578208537:
                if (str.equals(f2231)) {
                    b = 0;
                    break;
                }
                break;
            case 769047372:
                if (str.equals(f2221)) {
                    b = 10;
                    break;
                }
                break;
            case 806552769:
                if (str.equals(f2218)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case 1062384924:
                if (str.equals(f2226)) {
                    b = 5;
                    break;
                }
                break;
            case 1212533506:
                if (str.equals(f2223)) {
                    b = 8;
                    break;
                }
                break;
            case 1297340448:
                if (str.equals(f2224)) {
                    b = 7;
                    break;
                }
                break;
            case 1775008410:
                if (str.equals(f2213)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case 1884304309:
                if (str.equals(f2230)) {
                    b = 1;
                    break;
                }
                break;
            case 1955869213:
                if (str.equals(f2229)) {
                    b = 2;
                    break;
                }
                break;
            case 1969669106:
                if (str.equals(f2228)) {
                    b = 3;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                return FairBid.class;
            case 1:
                return MediationManager.class;
            case 2:
                return Constants.AdType.class;
            case 3:
                return FairBid.AdsConfig.class;
            case 4:
                return MediationConfig.class;
            case 5:
                return PlacementsHandler.class;
            case 6:
                return Placement.class;
            case 7:
                return InterstitialListener.class;
            case 8:
                return RewardedListener.class;
            case 9:
                return ImpressionData.class;
            case 10:
                return Interstitial.class;
            case 11:
                return PlacementType.class;
            case 12:
                return Rewarded.class;
            case 13:
                return ShowOptions.class;
            case 14:
                return CachedAd.class;
            case 15:
                return NetworkAdapter.class;
            case 16:
                return AdapterPool.class;
            case 17:
                return AdapterConfiguration.class;
            case 18:
                return EventStream.class;
            default:
                return null;
        }
    }
}
