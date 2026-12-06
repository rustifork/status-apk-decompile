package com.ironsource.adqualitysdk.sdk.i;

import com.google.common.base.Ascii;
import com.inmobi.ads.AdContainer;
import com.inmobi.ads.AdUnit;
import com.inmobi.ads.InMobiAdRequest;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.NativeRecyclerViewAdapter;
import com.inmobi.ads.NativeVideoView;
import com.inmobi.ads.ViewableAd;
import com.inmobi.ads.listeners.BannerAdEventListener;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.inmobi.ads.listeners.VideoEventListener;
import com.inmobi.media.ads.network.common.model.Ad;
import com.inmobi.media.ads.network.common.model.AdResponse;
import com.inmobi.media.ads.network.common.model.AdSet;
import com.inmobi.media.ads.network.common.model.ContextData;
import com.inmobi.rendering.InMobiAdActivity;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﻠ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1299 extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f3971 = StringFog.decrypt("oc1OiNi5jRurzVSs4KGeG4PGT7U=\n", "xqg62LTY7n4=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f3970 = StringFog.decrypt("WLMS16wC/B9UoxbCsT/4KFGjCw==\n", "P9ZmlshPnW0=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f3969 = StringFog.decrypt("Hp+991ItGN8Wnqzf\n", "efrJszNZeZI=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f3968 = StringFog.decrypt("c/KXE0YdmJV144okRwqTgHE=\n", "FJfjUiJe6vA=\n");

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f3967 = StringFog.decrypt("Rm+oOe/R40pOYpE/+9HWVw==\n", "DwHlVo24oi4=\n");

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f3966 = StringFog.decrypt("XRIq6J72/sFcFGm0kvb3y0wUKaHZ0f3jUR8uh5PZ8NpXCy6yjg==\n", "Pn1HxveYk64=\n");

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f3965 = StringFog.decrypt("MUaS33Q5SQM5S6vZYDl8Hi4Q\n", "eCjfsBZQCGc=\n");

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f3964 = StringFog.decrypt("k6DbDKn0EQqSpphDpOlSF5Wh0key8xIC3obYb6/4FSSUjtVWqewVEYk=\n", "8M+2IsCafGU=\n");

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    public static final String f3963 = StringFog.decrypt("G/xIPp5hpt8x+FMBgWGH\n", "VZ08V+gE8LY=\n");

    /* JADX INFO: renamed from: ト, reason: contains not printable characters */
    public static final String f3962 = StringFog.decrypt("62Z+dnE65S/+e0Ny\n", "qgIzFwNRkF8=\n");

    /* JADX INFO: renamed from: ゥ, reason: contains not printable characters */
    public static final String f3961 = StringFog.decrypt("sdYPehG39wqe1z4=\n", "8LJMFX/DlmM=\n");

    /* JADX INFO: renamed from: へ, reason: contains not printable characters */
    public static final String f3960 = StringFog.decrypt("yNSUN090Qj/94Yg8WmNZJfPUiQ==\n", "mrH6UyoGK1E=\n");

    /* JADX INFO: renamed from: っ, reason: contains not printable characters */
    public static final String f3959 = StringFog.decrypt("+v1y5U9cvmjexWr2Tw==\n", "qpEThiox2wY=\n");

    /* JADX INFO: renamed from: く, reason: contains not printable characters */
    public static final String f3958 = StringFog.decrypt("BDZeaenpyywk\n", "QUA7B529slw=\n");

    /* JADX INFO: renamed from: Ↄ, reason: contains not printable characters */
    public static final String f3957 = StringFog.decrypt("O0NR8GupiBgcQ3nt\n", "ci0cnwnAynk=\n");

    /* JADX INFO: renamed from: Ⅽ, reason: contains not printable characters */
    public static final String f3956 = StringFog.decrypt("zswesLB7BMPJ2xWwoUUs1PjIHrun\n", "jK1w3tUJRac=\n");

    /* JADX INFO: renamed from: K, reason: contains not printable characters */
    public static final String f3955 = StringFog.decrypt("XkoOn55vpbljQTGDiG+YvnZI\n", "FyRD8PwG7Nc=\n");

    /* JADX INFO: renamed from: Ύ, reason: contains not printable characters */
    public static final String f3954 = StringFog.decrypt("9BsVCffpgObJHAAAxP6x+dgbFSDs6YDq0xAT\n", "vXVhbIWa9I8=\n");

    /* JADX INFO: renamed from: Ὺ, reason: contains not printable characters */
    public static final String f3953 = StringFog.decrypt("Kx+F6nbdVXQgCJTtdPR9YxEbn+Zy\n", "ZX7xgwC4FBA=\n");

    /* JADX INFO: renamed from: Ῡ, reason: contains not printable characters */
    public static final String f3952 = StringFog.decrypt("buUrWYomKgdW+ANVlhc5DF3+\n", "OIxPPOVjXGI=\n");

    /* JADX INFO: renamed from: Ῠ, reason: contains not printable characters */
    public static final String f3951 = StringFog.decrypt("3zJjADjhwkD9\n", "llwub1qIkSQ=\n");

    /* JADX INFO: renamed from: Ὑ, reason: contains not printable characters */
    public static final String f3950 = StringFog.decrypt("2Gb7rrNh/d7Dbce0tHvI\n", "kQi2wdEIvLo=\n");

    /* JADX INFO: renamed from: Ṿ, reason: contains not printable characters */
    public static final String f3949 = StringFog.decrypt("zm6zf+cYFKnZYw==\n", "mAfWCIZ6eMw=\n");

    /* JADX INFO: renamed from: Ḽ, reason: contains not printable characters */
    public static final String f3948 = StringFog.decrypt("vd4HXH0z\n", "/LpSMhRH9Bc=\n");

    /* JADX INFO: renamed from: Ḹ, reason: contains not printable characters */
    public static final String f3947 = StringFog.decrypt("ENrb0r6ID3Q9wszXrZ8LeDvM7t+pnSl0LA==\n", "Xruvu8jtXRE=\n");

    /* JADX INFO: renamed from: Ḟ, reason: contains not printable characters */
    public static final String f3946 = StringFog.decrypt("qv8dBCe2ysCg/wcgArM=\n", "zZppVEvXqaU=\n");

    /* JADX INFO: renamed from: ᵆ, reason: contains not printable characters */
    public static final String f3945 = StringFog.decrypt("Qx6i6QVnwXtX\n", "JHvWqGE0pA8=\n");

    /* JADX INFO: renamed from: ᘥ, reason: contains not printable characters */
    public static final String f3944 = StringFog.decrypt("/yE4tLzBun7zNg==\n", "llJq0cugyBo=\n");

    /* JADX INFO: renamed from: ᗀ, reason: contains not printable characters */
    public static final String f3943 = StringFog.decrypt("F5Ou3Z+C\n", "cPbanPvxSL4=\n");

    /* JADX INFO: renamed from: ᖺ, reason: contains not printable characters */
    public static final String f3942 = StringFog.decrypt("4mO1FpzMSdf9coU0h8M=\n", "hQbBVfOiPbI=\n");

    /* JADX INFO: renamed from: ᖸ, reason: contains not printable characters */
    public static final String f3941 = StringFog.decrypt("lCYpwcgUtiWXMA==\n", "80Ndk61j11c=\n");

    /* JADX INFO: renamed from: ᖭ, reason: contains not printable characters */
    public static final String f3940 = StringFog.decrypt("A4SGaZ3KP1oXlQ==\n", "ZOHyPvioaTs=\n");

    /* JADX INFO: renamed from: ᖫ, reason: contains not printable characters */
    public static final String f3939 = StringFog.decrypt("QAFEITFd2F1OElUrJw==\n", "J2QwYkM4uSk=\n");

    /* JADX INFO: renamed from: ᖩ, reason: contains not printable characters */
    public static final String f3938 = StringFog.decrypt("34CMI6Q0eMbMjIsHpAFy2syAlhY=\n", "uOX4YsBCHbQ=\n");

    /* JADX INFO: renamed from: ᖅ, reason: contains not printable characters */
    public static final String f3937 = StringFog.decrypt("hohHzsoJCR20iQ==\n", "x+wVq7l5ZnM=\n");

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static final String f3936 = StringFog.decrypt("kLetj4k=\n", "0dP+6v3WGVc=\n");

    /* JADX INFO: renamed from: ᕄ, reason: contains not printable characters */
    public static final String f3935 = StringFog.decrypt("7H4=\n", "rRoQmU+bep8=\n");

    /* JADX INFO: renamed from: ᕃ, reason: contains not printable characters */
    public static final String f3934 = StringFog.decrypt("YWqlsmlQnslDcao=\n", "IgXLxgwo6o0=\n");

    public C1299(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        return InMobiSdk.getVersion();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        HashMap map = new HashMap();
        map.put(f3971, new C0392(this));
        map.put(f3970, new C0391(this));
        map.put(f3969, new C1371(this));
        map.put(f3968, new C1354(this));
        map.put(f3946, new C1352(this));
        map.put(f3945, new C1333(this));
        map.put(f3944, new C1332(this));
        map.put(f3943, new C1316(this));
        map.put(f3942, new C1307(this));
        map.put(f3941, new C0406(this));
        map.put(f3940, new C0399(this));
        map.put(f3939, new C0395(this));
        map.put(f3938, new C0393(this));
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0123  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        switch (str.hashCode()) {
            case -2044438337:
                b = !str.equals(f3960) ? (byte) -1 : (byte) 7;
                break;
            case -1769689844:
                if (str.equals(f3951)) {
                    b = Ascii.FF;
                    break;
                }
                break;
            case -1716191362:
                if (str.equals(f3961)) {
                    b = 6;
                    break;
                }
                break;
            case -1405271692:
                if (str.equals(f3947)) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case -1401317165:
                if (str.equals(f3952)) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case -1304544044:
                if (str.equals(f3953)) {
                    b = 19;
                    break;
                }
                break;
            case -1062227179:
                if (str.equals(f3966)) {
                    b = 1;
                    break;
                }
                break;
            case -808014786:
                if (str.equals(f3950)) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case -595852006:
                if (str.equals(f3957)) {
                    b = 10;
                    break;
                }
                break;
            case -560158238:
                if (str.equals(f3965)) {
                    b = 2;
                    break;
                }
                break;
            case -541364416:
                if (str.equals(f3967)) {
                    b = 0;
                    break;
                }
                break;
            case -520974940:
                if (str.equals(f3937)) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case -235933147:
                if (str.equals(f3962)) {
                    b = 5;
                    break;
                }
                break;
            case -204096109:
                if (str.equals(f3964)) {
                    b = 3;
                    break;
                }
                break;
            case -93733047:
                if (str.equals(f3963)) {
                    b = 4;
                    break;
                }
                break;
            case -32161126:
                if (str.equals(f3955)) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case 2115:
                if (str.equals(f3935)) {
                    b = Ascii.ETB;
                    break;
                }
                break;
            case 63090975:
                if (str.equals(f3936)) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case 99044255:
                if (str.equals(f3959)) {
                    b = 8;
                    break;
                }
                break;
            case 515339810:
                if (str.equals(f3949)) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case 957243679:
                if (str.equals(f3956)) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case 1228411167:
                if (str.equals(f3954)) {
                    b = 17;
                    break;
                }
                break;
            case 1564529113:
                if (str.equals(f3934)) {
                    b = Ascii.CAN;
                    break;
                }
                break;
            case 1955888231:
                if (str.equals(f3948)) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case 2035398868:
                if (str.equals(f3958)) {
                    b = 9;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return InMobiAdActivity.class;
            case 2:
            case 3:
                return com.inmobi.ads.rendering.InMobiAdActivity.class;
            case 4:
                return NativeVideoView.class;
            case 5:
                return AdUnit.AdMarkupType.class;
            case 6:
                return AdContainer.class;
            case 7:
                return AdContainer.RenderingProperties.class;
            case 8:
                return AdContainer.RenderingProperties.PlacementType.class;
            case 9:
                return AdContainer.EventType.class;
            case 10:
                return InMobiBanner.class;
            case 11:
                return InMobiInterstitial.class;
            case 12:
                return InMobiSdk.class;
            case 13:
                return InMobiAdRequest.class;
            case 14:
                return ViewableAd.class;
            case 15:
                return AdUnit.class;
            case 16:
                return NativeRecyclerViewAdapter.class;
            case 17:
                return InterstitialAdEventListener.class;
            case 18:
                return BannerAdEventListener.class;
            case 19:
                return NativeAdEventListener.class;
            case 20:
                return VideoEventListener.class;
            case 21:
                return AdResponse.class;
            case 22:
                return AdSet.class;
            case 23:
                return Ad.class;
            case 24:
                return ContextData.class;
            default:
                return null;
        }
    }
}
