package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﭔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1212 {

    /* JADX INFO: renamed from: ヮ, reason: contains not printable characters */
    public static final String f3698;

    /* JADX INFO: renamed from: ヶ, reason: contains not printable characters */
    public static final String f3699;

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    public static final String f3700;

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    public static final String f3701;

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f3702;

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f3703;

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f3704;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f3705;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public static final String f3706;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final C1165 f3712;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public JSONObject f3713;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final C1128 f3714;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public C0854 f3715;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public C0621 f3716 = null;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public C0765 f3717;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final AbstractC0548 f3718;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final C0628 f3719;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0903 f3720;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0833 f3721;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static final String f3711 = StringFog.decrypt("U4h0eoAIzCRNhGphkQPoMg==\n", "Ae0ZFfRtjUA=\n");

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static final String f3710 = StringFog.decrypt("epF3msb6gf4=\n", "G/ID87CT9Yc=\n");

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static final String f3709 = StringFog.decrypt("3rXDuQ==\n", "qNymzkwvFKs=\n");

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static final String f3708 = StringFog.decrypt("EvX+g2eZ\n", "ZZyQ5wju70M=\n");

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static final String f3707 = StringFog.decrypt("CWTxfrTqfRUkbuNyofpqAA0=\n", "aAeFF8KDCWw=\n");

    static {
        StringFog.decrypt("xONxcutNihja729p+kauDrg=\n", "loYcHZ8oy3w=\n");
        f3706 = StringFog.decrypt("php0hy3KXrOaFH+JINho7w==\n", "9XUb6kGrHME=\n");
        StringFog.decrypt("ZJIVBVu2/mZklS0FXqvvcUCDTw==\n", "JfFhbC3fih8=\n");
        StringFog.decrypt("gn5ugiStOY+nY26bALtb\n", "1BcL9WXJdeY=\n");
        StringFog.decrypt("r3QOepj25aO0dBNqku/BtdY=\n", "+B1gHveBpMc=\n");
        StringFog.decrypt("FTqXhMv/HJAYMIWI3u8LhTF3\n", "VFnj7b2WaOk=\n");
        StringFog.decrypt("gIxpN3QN00qThw==\n", "6eIAQx1svyM=\n");
        StringFog.decrypt("1A6IY38wc5/MD6g=\n", "tWrMCgxAH/4=\n");
        StringFog.decrypt("2tZgOVuGoZzC10AVUIK/nA==\n", "u7IkUCj2zf0=\n");
        StringFog.decrypt("XuFvn3ALRZlb\n", "P4Us8xloLvw=\n");
        StringFog.decrypt("UZpOcBXYI+xUuH9zEfE7\n", "MP4NHHy7SIk=\n");
        StringFog.decrypt("rZVXTV6nthw=\n", "zPEUITHU03g=\n");
        StringFog.decrypt("NhBpkKYkzyojEWmD\n", "QHkM5+dQu0s=\n");
        StringFog.decrypt("WywKc4HMYElJCgRZjNB7YVosBkQ=\n", "LEloMOm+DyQ=\n");
        StringFog.decrypt("NVFZYxmatqAzSl4=\n", "ViQqF3b389Y=\n");
        StringFog.decrypt("h5rgH+4ejnucoM4t/y6Acpqb1AH6\n", "6PShb55N6xU=\n");
        StringFog.decrypt("fMRr2WwEvktm2ETMeAK0eXzYT85uOa5Rdw==\n", "E6oqqRxW2z8=\n");
        StringFog.decrypt("3yKYenaQR9vENZprZ5hF19Q=\n", "sEzZGQL5MbI=\n");
        StringFog.decrypt("k62sES/RcdmIur4GOspz1Zg=\n", "/MPtclu4B7A=\n");
        StringFog.decrypt("rMU1lw7Y7Wy30iaRCcT2YKc=\n", "w6t09HqxmwU=\n");
        StringFog.decrypt("fMzAoPsdmUxn29Gi+geKQQ==\n", "E6KBw4907yU=\n");
        StringFog.decrypt("Bdtrqo5y2RYezHm9lWvfGg4=\n", "arUqyfobr38=\n");
        StringFog.decrypt("6T+AaxCBPHbyKJJpEo0DcfUloGYHjRlr5yWk\n", "hlHBCGToSh8=\n");
        StringFog.decrypt("u+fFvVNxhUSg8MC7VGyBQq3s4A==\n", "1ImE3icY8y0=\n");
        f3705 = StringFog.decrypt("/HwOsEJdxG4=\n", "lRJk1SEpjh0=\n");
        f3704 = StringFog.decrypt("H6YQxjKde/YWoQ==\n", "ddVEqXvzEZM=\n");
        f3703 = StringFog.decrypt("zxnl5vlbqhE=\n", "pWq1lJw9w2k=\n");
        f3702 = StringFog.decrypt("Lc7jYc9TcZsSzg==\n", "WL2GJLcnA/o=\n");
        f3701 = StringFog.decrypt("GnyCmCScTwk=\n", "ewzy3kv/Ono=\n");
        StringFog.decrypt("49webx9dI+vuxR1dFVAz6ow=\n", "oqxuKXA+Vpg=\n");
        StringFog.decrypt("2CeQK6yxw+rYOqI=\n", "t0nWRM/EsKY=\n");
        StringFog.decrypt("w+bNR4GfSQbJ+/9HkI9e\n", "rIiLKOLqOlQ=\n");
        f3700 = StringFog.decrypt("zbvPLTZW6IjYpsAvL1o=\n", "rN+OTkI/nuE=\n");
        f3699 = StringFog.decrypt("kDJyk9I+7FiQJVe01iTK\n", "8VYk+rdJrzQ=\n");
        f3698 = StringFog.decrypt("32R5QOUQCuLaQ31aww==\n", "qQ0cN6Z8a5E=\n");
    }

    public C1212(C1128 c1128, C0628 c0628, AbstractC0548 abstractC0548, C0833 c0833, C0903 c0903) {
        this.f3721 = c0833;
        C0903 c09032 = new C0903(new HashMap(), c0903, null, null, true);
        c09032.f2474 = this;
        this.f3720 = c09032;
        Iterator it = c0833.m11033().iterator();
        while (it.hasNext()) {
            c09032.f2479.put((String) it.next(), null);
        }
        c0903.m11059(c0833.f2268.f2140, this);
        this.f3719 = c0628;
        this.f3718 = abstractC0548;
        this.f3717 = new C0765(this);
        this.f3714 = c1128;
        this.f3712 = new C1165();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m11289() {
        JSONObject jSONObject;
        ArrayList arrayList;
        for (C0779 c0779 : this.f3721.m11035()) {
            C1095 c1095 = (C1095) AbstractC1094.m11178();
            if (c1095.f3209 == null) {
                synchronized (c1095) {
                    jSONObject = c1095.f2635;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(c1095.f3246);
                if (jSONArrayOptJSONArray != null) {
                    arrayList = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        ISAdQualityAdType iSAdQualityAdTypeFromInt = ISAdQualityAdType.fromInt(jSONArrayOptJSONArray.optInt(i));
                        if (iSAdQualityAdTypeFromInt != null) {
                            arrayList.add(iSAdQualityAdTypeFromInt);
                        }
                    }
                } else {
                    arrayList = null;
                }
                c1095.f3209 = arrayList;
            }
            ArrayList arrayList2 = c1095.f3209;
            ISAdQualityAdType iSAdQualityAdType = c0779.f2112;
            boolean zContains = true;
            if (arrayList2 != null && iSAdQualityAdType != ISAdQualityAdType.UNKNOWN) {
                zContains = true ^ arrayList2.contains(iSAdQualityAdType);
            }
            if (zContains) {
                m11295(c0779);
            }
        }
        String strDecrypt = StringFog.decrypt("W6W6dH0R5S5FqaRvbBrBOCepuXJ9HcUmYLqy\n", "CcDXGwl0pEo=\n");
        ArrayList arrayList3 = new ArrayList();
        AbstractC5073n.m10816(new C0706(this, strDecrypt, arrayList3));
        AbstractC5073n.m10815(new C0690(this, strDecrypt, arrayList3));
        try {
            AbstractC5073n.m10817(new C0641(new C0651(this, strDecrypt, arrayList3)));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m11290() {
        return this.f3714.f3327.f2351 + StringFog.decrypt("2g==\n", "9WokTh+p7VQ=\n") + this.f3721.f2268.f2140;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m11295(C0779 c0779) {
        byte b;
        String str = c0779.f2113;
        switch (str.hashCode()) {
            case -1825565413:
                b = !str.equals(f3707) ? (byte) -1 : (byte) 3;
                break;
            case -1655966961:
                if (str.equals(f3710)) {
                    b = 0;
                    break;
                }
                break;
            case -787751952:
                if (str.equals(f3708)) {
                    b = 2;
                    break;
                }
                break;
            case 3619493:
                if (str.equals(f3709)) {
                    b = 1;
                    break;
                }
                break;
            case 1144592183:
                if (str.equals(f3701)) {
                    b = 4;
                    break;
                }
                break;
        }
        C0633 c0633 = null;
        if (b == 0) {
            JSONObject jSONObjectM11294 = m11294(c0779.f2111);
            if (jSONObjectM11294 != null) {
                String str2 = c0779.f2108;
                if (!TextUtils.isEmpty(str2)) {
                    C1143 c1143M11032 = str2 != null ? this.f3721.m11032(str2) : null;
                    if (c1143M11032 != null) {
                        c0633 = new C0633(this, c1143M11032, str2);
                    } else {
                        AbstractC0927.m11093(m11290(), AbstractC1169.m11281("YiycZiJO3PUsJg==\n", "QkLzEgIos4A=\n", AbstractC0701.m10990("KBl1jgsGzVIAGmiIDRaEWQtcZ4kWQg==\n", "ZXwB5mRi7TY=\n", new StringBuilder(), str2)), null, null);
                    }
                }
                C0633 c06332 = c0633;
                C0539 c0539 = new C0539(this, false);
                C0539 c05392 = new C0539(this, true);
                C1165 c1165 = this.f3712;
                C0418 c0418 = new C0418(this, c05392, c0539);
                C0929 c0929 = new C0929(this);
                c1165.getClass();
                AbstractC5073n.m10815(new C1198(c1165, jSONObjectM11294, c06332, c0418, c0929));
            }
            m11296(f3710, c0779);
            return;
        }
        if (b == 1) {
            JSONObject jSONObjectM112942 = m11294(c0779.f2111);
            if (jSONObjectM112942 != null) {
                String str3 = c0779.f2109;
                C0485 c0485 = new C0485(this, true);
                C0485 c04852 = new C0485(this, false);
                if (TextUtils.isEmpty(str3)) {
                    C1165 c11652 = this.f3712;
                    C1355 c1355 = new C1355(this, c0485, c04852);
                    c11652.getClass();
                    AbstractC5073n.m10815(new C1172(c11652, jSONObjectM112942, null, c1355));
                } else {
                    C1143 c1143M110322 = str3 != null ? this.f3721.m11032(str3) : null;
                    if (c1143M110322 != null) {
                        C0632 c0632 = new C0632(this, c1143M110322);
                        C1165 c11653 = this.f3712;
                        C1355 c13552 = new C1355(this, c0485, c04852);
                        c11653.getClass();
                        AbstractC5073n.m10815(new C1172(c11653, jSONObjectM112942, c0632, c13552));
                    } else {
                        AbstractC0927.m11093(m11290(), AbstractC1169.m11281("8jb5jpKeQCO8PA==\n", "0liW+rL4L1Y=\n", AbstractC0701.m10990("/zP+0MPPMUnXMOPWxd94Qtx27Nfeiw==\n", "slaKuKyrES0=\n", new StringBuilder(), str3)), null, null);
                    }
                }
            }
            m11296(f3709, c0779);
            return;
        }
        if (b == 2) {
            JSONObject jSONObjectM112943 = m11294(c0779.f2111);
            if (jSONObjectM112943 != null) {
                C0454 c0454 = new C0454(this, false);
                C0454 c04542 = new C0454(this, true);
                C1165 c11654 = this.f3712;
                C0388 c0388 = new C0388(this, c04542, c0454);
                c11654.getClass();
                AbstractC5073n.m10815(new C1185(c11654, jSONObjectM112943, c0388));
            }
            m11296(f3708, c0779);
            return;
        }
        if (b != 3) {
            if (b != 4) {
                return;
            }
            this.f3715 = new C0854(new C0821(this, m11292(c0779.f2110)));
        } else if (this.f3716 == null) {
            this.f3716 = new C0621(this, m11292(c0779.f2110));
            AbstractC1240 abstractC1240M11298 = AbstractC1240.m11298();
            C0621 c0621 = this.f3716;
            synchronized (abstractC1240M11298) {
                abstractC1240M11298.f3821.add(c0621);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m11296(String str, C0779 c0779) {
        byte b;
        JSONObject jSONObjectM11294 = m11294(c0779.f2111);
        if (jSONObjectM11294 == null || !jSONObjectM11294.has(StringFog.decrypt("roKF7ITDI7S/joTmg+kSuaqI\n", "2u3wj+yHRsA=\n"))) {
            return;
        }
        String strOptString = null;
        EnumC5086u enumC5086uM10855 = EnumC5086u.m10855(jSONObjectM11294.optString(StringFog.decrypt("WsQ4aG6gxOVLyDliaYr16F7O\n", "LqtNCwbkoZE=\n"), null));
        int iHashCode = str.hashCode();
        if (iHashCode != -1655966961) {
            if (iHashCode != -787751952) {
                b = (iHashCode == 3619493 && str.equals(f3709)) ? (byte) 1 : (byte) -1;
            } else if (str.equals(f3708)) {
                b = 2;
            }
        } else if (str.equals(f3710)) {
            b = 0;
        }
        if (b == 0) {
            strOptString = jSONObjectM11294.optString(f3700, null);
        } else if (b == 1) {
            strOptString = jSONObjectM11294.optString(f3699, null);
        } else if (b == 2) {
            strOptString = jSONObjectM11294.optString(f3698, null);
        }
        if (enumC5086uM10855 != null) {
            C5088v c5088vM10856 = C5088v.m10856();
            synchronized (c5088vM10856) {
                c5088vM10856.f563.post(new C5084t(c5088vM10856, strOptString, enumC5086uM10855));
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static boolean m11288(C1212 c1212, Activity activity, ArrayList arrayList) {
        c1212.getClass();
        return arrayList.isEmpty() || arrayList.contains(activity.getClass().getName());
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static JSONObject m11286(C1212 c1212, Activity activity) {
        c1212.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AbstractC1232.f3806, c1212.f3714.f3327.f2352);
            jSONObject.put(AbstractC1232.f3760, c1212.f3714.f3327.f2350);
            jSONObject.put(AbstractC1232.f3759, c1212.f3714.f3324.mo10756());
            jSONObject.put(StringFog.decrypt("U1zdj88FRw==\n", "Mj+pwa5oIvk=\n"), activity.getClass().getName());
            return jSONObject;
        } catch (JSONException unused) {
            AbstractC0522.m10901(f3711, StringFog.decrypt("NmSnigb6+7AWd6GMGr24oxBi9Y8HtfbiHHS/gBeu\n", "cxbV5XTamMI=\n"));
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11287(C1212 c1212, String str, boolean z, boolean z2, List list) {
        boolean z3;
        c1212.getClass();
        try {
            C1234 c1234M11034 = c1212.f3721.m11034(str);
            if (c1234M11034 != null) {
                String str2 = c1234M11034.f3808;
                C1143 c1143M11032 = c1212.f3721.m11032(str2);
                if (c1143M11032 != null) {
                    if (z == c1234M11034.f3810 && z2 == c1234M11034.f3809) {
                        C1341 c1341M11361 = C1341.m11361();
                        synchronized (c1341M11361) {
                            z3 = c1341M11361.f4052;
                        }
                        if (z3) {
                            String strM11290 = c1212.m11290();
                            int i = AbstractC0927.f2510;
                            String str3 = StringFog.decrypt("a/AiTg==\n", "OKJubkAABDM=\n") + strM11290;
                            AbstractC0522.m10911(str3, str3, str, false);
                        }
                        C0903 c0903 = c1212.f3720;
                        c1143M11032.m11251(c0903, c0903.f2477, c1212, list);
                        return;
                    }
                    return;
                }
                new C5096z(c1212, null, str2, StringFog.decrypt("iPpUPg4TW5Kj7Eo4ElQTlrvtSCVc\n", "zYgmUXwzM/M=\n") + str).m11027(c1212.m11290());
            }
        } catch (Throwable th) {
            AbstractC0927.m11093(c1212.m11290(), AbstractC0542.m10928("ajkCa+k/4nZBLxxt9XiqclkuHnC7\n", "L0twBJsfihc=\n", new StringBuilder(), str), th, null);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m11291(String str) {
        Class clsMo10750;
        AbstractC0548 abstractC0548 = this.f3718;
        String strSubstring = str.substring(0, str.length() - StringFog.decrypt("ez0Jqnxd\n", "VV5lyw8uiuM=\n").length());
        abstractC0548.getClass();
        try {
            if (Prode.class.getName().equals("com.ironsource.adqualitysdk.sdk.i.Prode")) {
                clsMo10750 = abstractC0548.m10931(strSubstring, false);
            } else {
                clsMo10750 = abstractC0548.mo10750(strSubstring);
            }
        } catch (Throwable unused) {
            clsMo10750 = null;
        }
        if (clsMo10750 != null) {
            return clsMo10750.getName();
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final JSONObject m11293() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AbstractC1232.f3806, this.f3714.f3327.f2352);
            jSONObject.put(AbstractC1232.f3759, this.f3714.f3324.mo10756());
            jSONObject.put(AbstractC1232.f3760, this.f3714.f3327.f2350);
            return jSONObject;
        } catch (JSONException e) {
            AbstractC0522.m10901(f3711, StringFog.decrypt("NKO9ySNJzDUUsLvPPw6PIge0odJxA9woH+vv\n", "cdHPplFpr0c=\n") + e.getLocalizedMessage());
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final JSONObject m11294(JSONObject jSONObject) {
        S0 s0;
        String str = f3703;
        String strOptString = jSONObject.optString(str);
        jSONObject.remove(str);
        String str2 = f3705;
        if (jSONObject.optBoolean(str2)) {
            C1128 c1128 = this.f3714;
            synchronized (c1128) {
                s0 = c1128.f3321;
            }
            if (s0 != null) {
                if (!TextUtils.isEmpty(s0.f294)) {
                    jSONObject.remove(str2);
                    try {
                        jSONObject.put(f3704, strOptString + s0.f294);
                    } catch (JSONException unused) {
                    }
                }
                if (s0.f293) {
                    try {
                        jSONObject.put(f3702, true);
                    } catch (JSONException unused2) {
                    }
                }
            }
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof String) {
                String str3 = (String) objOpt;
                if (str3.endsWith(StringFog.decrypt("VfjAXhU3\n", "e5usP2ZESL0=\n"))) {
                    String strM11291 = m11291(str3);
                    if (strM11291 != null) {
                        try {
                            jSONObject.put(next, strM11291);
                        } catch (JSONException unused3) {
                        }
                    } else {
                        String strM11290 = m11290();
                        String strM11281 = AbstractC1169.m11281("xZ//e2z1IgeLlbAibPIvHZeF+WErsyEbloX1YSnhbQGAheV/\n", "5fGQD0yTTXI=\n", AbstractC0701.m10990("mVDfEEli\n", "2jy+YzpCVxE=\n", new StringBuilder(), str3));
                        int i = AbstractC0927.f2510;
                        String strM10928 = AbstractC0542.m10928("a/AiTg==\n", "OKJubkAABDM=\n", new StringBuilder(), strM11290);
                        AbstractC0522.m10911(strM10928, strM10928, strM11281, false);
                        return null;
                    }
                } else {
                    continue;
                }
            } else if (objOpt instanceof JSONArray) {
                jSONObject.put(next, new JSONArray((Collection) m11292(AbstractC1138.m11244((JSONArray) objOpt))));
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final ArrayList m11292(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.endsWith(StringFog.decrypt("VfjAXhU3\n", "e5usP2ZESL0=\n"))) {
                String strM11291 = m11291(str);
                if (strM11291 != null) {
                    arrayList.add(strM11291);
                }
            } else {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11297(String str, JSONObject jSONObject) {
        C0536 c0536;
        if (str.equals(StringFog.decrypt("lfJQrYEbDgaV72qt\n", "9JYPyehofmo=\n"))) {
            C1134 c1134 = this.f3714.f3326;
            c1134.getClass();
            int iOptInt = jSONObject.optInt(AbstractC1232.f3803);
            C0536 c05362 = c1134.f3352;
            if (c05362 != null) {
                c05362.adDisplayed(jSONObject.optString(AbstractC1232.f3806), ISAdQualityAdType.fromInt(iOptInt));
            }
        } else if (str.equals(StringFog.decrypt("SsS0fef6v7lP\n", "K6DrHouVzNw=\n")) && (c0536 = this.f3714.f3326.f3352) != null) {
            c0536.adClosed(jSONObject.optString(AbstractC1232.f3806), ISAdQualityAdType.fromInt(jSONObject.optInt(AbstractC1232.f3803)));
        }
        JSONObject jSONObjectM11293 = m11293();
        AbstractC1138.m11248(jSONObjectM11293, jSONObject, false);
        JSONObject jSONObjectM11246 = AbstractC1138.m11246(jSONObjectM11293, false);
        if (str.equals(AbstractC1232.f3766)) {
            C1134 c11342 = this.f3714.f3326;
            c11342.f3351.post(new C1210(c11342, C1134.f3344, jSONObjectM11246));
            return;
        }
        if (str.equals(AbstractC1232.f3765)) {
            C1134 c11343 = this.f3714.f3326;
            c11343.f3351.post(new C1210(c11343, C1134.f3343, jSONObjectM11246));
            return;
        }
        if (str.equals(AbstractC1232.f3767)) {
            C1134 c11344 = this.f3714.f3326;
            c11344.f3351.post(new C1210(c11344, C1134.f3345, jSONObjectM11246));
            return;
        }
        if (str.equals(AbstractC1232.f3768)) {
            C1134 c11345 = this.f3714.f3326;
            c11345.f3351.post(new C1210(c11345, C1134.f3346, jSONObjectM11246));
            return;
        }
        if (str.equals(AbstractC1232.f3764)) {
            C1134 c11346 = this.f3714.f3326;
            c11346.f3351.post(new C1210(c11346, C1134.f3342, jSONObjectM11246));
        } else if (str.equals(AbstractC1232.f3762)) {
            C1134 c11347 = this.f3714.f3326;
            c11347.f3351.post(new C1210(c11347, C1134.f3340, jSONObjectM11246));
        } else if (str.equals(AbstractC1232.f3763)) {
            C1134 c11348 = this.f3714.f3326;
            c11348.f3351.post(new C1210(c11348, C1134.f3341, jSONObjectM11246));
        } else {
            C1134 c11349 = this.f3714.f3326;
            c11349.f3351.post(new C1210(c11349, str, jSONObject));
        }
    }
}
