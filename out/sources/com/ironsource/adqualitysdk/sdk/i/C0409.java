package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue;
import com.ironsource.adqualitysdk.sdk.ISAdQualityMediationNetwork;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ť, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0409 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f918 = StringFog.decrypt("2Akz1WI9BofyHh/OQiYcmNweONJQJhqa/yk5zVQ8BpA=\n", "kXtcuzFSc/U=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0617 f919;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public boolean f920;

    static {
        StringFog.decrypt("uAq+oS3QJai7QbWmD9E/s7oCiK06\n", "1W/ayEykTMc=\n");
        StringFog.decrypt("z9/6CDmHQJDMlPEPFJZfms7q8gAhoUyJ\n", "orqeYVjzKf8=\n");
        StringFog.decrypt("RgsIZ6Rkk0hFQA9ioHGUZF4dGGGoQp9R\n", "K25sDsUQ+ic=\n");
    }

    public C0409(C0617 c0617) {
        this.f919 = c0617;
        C0424 c0424 = new C0424(this);
        AbstractC1240 abstractC1240M11298 = AbstractC1240.m11298();
        synchronized (abstractC1240M11298) {
            abstractC1240M11298.f3821.add(c0424);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static JSONObject m10874(C0409 c0409, ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        c0409.getClass();
        C1145 c1145 = new C1145();
        c1145.f3400 = true;
        c1145.f3403 = iSAdQualityCustomMediationRevenue.getRevenue();
        c1145.f3405 = m10873(iSAdQualityCustomMediationRevenue.getMediationNetwork());
        c1145.f3401 = iSAdQualityCustomMediationRevenue.getPlacement();
        c1145.f3399 = iSAdQualityCustomMediationRevenue.getCustomData();
        return c1145.m11253();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m10873(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.ADMOB) {
            return StringFog.decrypt("fHjd0DY=\n", "HRywv1QKRH0=\n");
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.DT_FAIR_BID) {
            return StringFog.decrypt("1qyetFDJgA==\n", "sM33xjKg5Fc=\n");
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.HELIUM) {
            return StringFog.decrypt("HEgxY+Su\n", "dC1dCpHDKig=\n");
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.LEVEL_PLAY) {
            return StringFog.decrypt("ovuCzZTrx6S47Q==\n", "0Y7yqOaYqMo=\n");
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.MAX) {
            return StringFog.decrypt("32Kt2FQ3qQ8=\n", "vhLdtDtBwGE=\n");
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.UNITY) {
            return StringFog.decrypt("9Ujv9/FSBXA=\n", "gCaGg4gzYQM=\n");
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.SELF_MEDIATED) {
            return StringFog.decrypt("X3/i3jJoitdNbuvc\n", "LBqOuF8N7r4=\n");
        }
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.OTHER) {
            return StringFog.decrypt("S/ndNdQ=\n", "JI21UKbs1DU=\n");
        }
        return "";
    }
}
