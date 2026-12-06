package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.content.Context;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᔫ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0909 extends AbstractC1111 {
    static {
        StringFog.decrypt("6YJ1dZcHQnjfkX5/qQ==\n", "mucbEd10LRY=\n");
        StringFog.decrypt("uRaABoVIqNidCpQinUmj3g==\n", "2HLkQ/Mtxqw=\n");
        StringFog.decrypt("MQZ6hRTCidg1F2G0\n", "VmMOxnus570=\n");
        StringFog.decrypt("Cu9xvZwivp4V/g==\n", "bYoF/vNMyvs=\n");
        StringFog.decrypt("hK22ZuYPvw==\n", "48jCMo9i2uI=\n");
        StringFog.decrypt("uWk5NiWDdU2xeS4S\n", "3gxNekTwARk=\n");
        StringFog.decrypt("bquzuGRdiiVmu6ScUUeTFA==\n", "Cc7H9AUu/nE=\n");
        StringFog.decrypt("Vwqskm9Hij9eG5myblyOM0QW\n", "MG/Y0Ro1+Fo=\n");
        StringFog.decrypt("yzsI4TPtYkzNKBnpMe1oUM4m\n", "qEltgEeIIT4=\n");
        StringFog.decrypt("9MhtDIsrnrnh33oZlj26r97UbgI=\n", "l7oIbf9O390=\n");
        StringFog.decrypt("XdiNMAIUlidby5w4ABScMU0=\n", "PqroUXZx1VU=\n");
        StringFog.decrypt("qM+49y9G7VOv1LziMkzOcqrJvA==\n", "y73dllsjoDY=\n");
        StringFog.decrypt("Yhkk7UsUMU53DznRQQ==\n", "BXxQvi9/Zys=\n");
        StringFog.decrypt("xZCl3PjlNKzGnof///oxkMw=\n", "ovXRmo2JWP8=\n");
        StringFog.decrypt("IpY56nBUTD4koCnSSV5TISycIw==\n", "RfNNuR87IVI=\n");
        StringFog.decrypt("x5L9kudRRbTRpeSW7UY=\n", "peCS84MyJMc=\n");
        StringFog.decrypt("S5QczKR2xuR+lAXit3br/0KXAeo=\n", "LPFojcMTqJA=\n");
        StringFog.decrypt("nLVaNx5j8SiZpko6HkPDKJGzdSUFaA==\n", "/8c/VmoGtU0=\n");
        StringFog.decrypt("EIQUbIvIWbUUlQ9dssNFox6ODg==\n", "d+FgL+SmN9A=\n");
        StringFog.decrypt("B5xyKgkpq0E=\n", "a/MVb39MxTU=\n");
        StringFog.decrypt("ryOBCKWO7rKjI6YhoaPl\n", "xlDSbM7HgOY=\n");
        StringFog.decrypt("w8zvz+uS8+zB7f797LTj7NDA9OA=\n", "pKmbjo/Gipw=\n");
        StringFog.decrypt("ALP0DuW2oycJosMi/qq0IRO58gPxqbQ=\n", "Z9aATZDE0UI=\n");
        StringFog.decrypt("w8yi024PBO/K3Zr5aAkT5MHbmPF2GA==\n", "pKnWkBt9doo=\n");
        StringFog.decrypt("IE9I6DrJ6KcPU3nkMfzkri15ZeY2w+Sk\n", "STwLh1SvgcA=\n");
        StringFog.decrypt("qoYrsWzlHvmqrTC7bvs96LmRPrd17hbknYYtkWblDA==\n", "zeNf8gOLeJA=\n");
        StringFog.decrypt("+pA6yqurcaP0mCvhp5h7v/ucKQ==\n", "nfVOj9PbFNE=\n");
        StringFog.decrypt("c+laOcdnGqR94UsSy0IMs2bYQRfaeQ==\n", "FIwufL8Xf9Y=\n");
        StringFog.decrypt("w9/vxi3+5srN1/7tIdrx2c3O6A==\n", "pLqbg1WOg7g=\n");
        StringFog.decrypt("QCQGVGIIeS5OLBd/bixuPU41\n", "J0FyERp4HFw=\n");
        StringFog.decrypt("pyFvpI/2p9GvKk+YgeC6\n", "wEQb9+qF1Lg=\n");
        StringFog.decrypt("3f//l414AFDb7uo=\n", "upqL2ugMYRQ=\n");
        StringFog.decrypt("p3KKOVHobCKqUrwvQfRxKQ==\n", "zgHZXDKdHkc=\n");
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static boolean m11062() {
        if (!AbstractC1094.m11178().mo11186()) {
            return true;
        }
        C0725 c0725 = C0725.f1882;
        if (c0725.f1884 || c0725.f1885 == null) {
            return false;
        }
        try {
            C0746 c0746 = c0725.f1885;
            C5094y c5094y = C0856.f2326.f2329;
            C0746 c0746M10862 = c5094y == null ? null : c5094y.m10862();
            boolean zEquals = (c0746 == null || c0746M10862 == null) ? false : c0746M10862.m11005().equals(c0746.m11005());
            if (!zEquals) {
                c0725.f1884 = true;
            }
            return zEquals;
        } catch (Exception e) {
            String str = C0725.f1883;
            AbstractC0522.m10910(str, str, StringFog.decrypt("WDiDt5PGEiF8Pom6ic0VN3Ijju6ZgwI6cDKMuobCCD5wNQ==\n", "FVHnmuCjYVI=\n"), e, null, false);
            c0725.f1884 = true;
            return false;
        }
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static boolean m11063() {
        return ((C1095) AbstractC1094.m11178()).f3211;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static long m11064() {
        String str = AbstractC0401.f905;
        return Calendar.getInstance().getTimeInMillis();
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static String m11065() {
        return IronSourceAdQuality.getSDKVersion();
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static String m11066() {
        JSONObject jSONObject;
        C5052d0 c5052d0;
        C1095 c1095 = (C1095) AbstractC1094.m11178();
        synchronized (c1095) {
            jSONObject = c1095.f2635;
        }
        if (!jSONObject.optBoolean(c1095.f3234) || (c5052d0 = c1095.f3206) == null) {
            return null;
        }
        return c5052d0.f400;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static long m11067() {
        C5090w c5090w;
        C1005 c1005M11156 = C1005.m11156();
        synchronized (c1005M11156) {
            c5090w = c1005M11156.f2919;
        }
        return c5090w.f607;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static JSONObject m11068() {
        C5090w c5090w;
        C1005 c1005M11156 = C1005.m11156();
        synchronized (c1005M11156) {
            c5090w = c1005M11156.f2919;
        }
        return AbstractC1138.m11245(c5090w.f609, c5090w.f608, c5090w.f607, c5090w.f606);
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static JSONObject m11069() {
        JSONObject jSONObject;
        C1327 c1327 = ((C1095) AbstractC1094.m11178()).f3218;
        synchronized (c1327) {
            jSONObject = c1327.f2635;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static Activity m11070() {
        return AbstractC1240.m11298().mo11301();
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static String m11072(C1212 c1212) {
        return c1212.f3714.f3324.m10930();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static String m11073(C1212 c1212) {
        return c1212.f3714.f3324.mo10756();
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static C1145 m11075() {
        return new C1145();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static C0476 m11078() {
        return new C0476();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static C0477 m11080() {
        return new C0477();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11086(C1212 c1212, ArrayList arrayList) {
        c1212.m11297((String) AbstractC1111.m11219(arrayList, 0, String.class), (JSONObject) AbstractC1111.m11219(arrayList, 1, JSONObject.class));
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static String m11076(C1212 c1212) {
        return c1212.f3714.f3327.f2352;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Context m11077(C1212 c1212) {
        return c1212.f3714.f3323;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static String m11081(C1212 c1212) {
        return c1212.f3714.f3327.f2350;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static double m11071() {
        JSONObject jSONObject;
        C1095 c1095 = (C1095) AbstractC1094.m11178();
        synchronized (c1095) {
            jSONObject = c1095.f2635;
        }
        return jSONObject.optDouble(c1095.f3247, 1.0d);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static JSONObject m11074() {
        JSONObject jSONObject;
        AbstractC1094 abstractC1094M11178 = AbstractC1094.m11178();
        synchronized (abstractC1094M11178) {
            jSONObject = abstractC1094M11178.f2635;
        }
        return AbstractC1138.m11246(jSONObject, false);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m11079(ArrayList arrayList) {
        String strDecrypt = StringFog.decrypt("NUdt0NuBGTwNcHju\n", "dCM8pbrtcEg=\n");
        AbstractC0522.m10911(strDecrypt, strDecrypt, (String) AbstractC1111.m11219(arrayList, 0, String.class), true);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11085(C1212 c1212, C0903 c0903, ArrayList arrayList) {
        C1143 c1143 = (C1143) AbstractC1111.m11219(arrayList, 0, C1143.class);
        if (c1143 != null) {
            c1212.f3714.f3326.f3349.add(new C0953(c1143, c0903, c1212));
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static String m11082(ArrayList arrayList) {
        return ISAdQualityAdType.fromInt(((Integer) AbstractC1111.m11219(arrayList, 0, Integer.class)).intValue()).name().toLowerCase();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static C1365 m11084() {
        return new C1365();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static C1128 m11083(C1212 c1212) {
        return c1212.f3714;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11087(ArrayList arrayList) {
        C0617 c0617;
        String str = (String) AbstractC1111.m11219(arrayList, 0, String.class);
        List listM11220 = AbstractC1111.m11220(arrayList, 1);
        C1341 c1341M11361 = C1341.m11361();
        synchronized (c1341M11361) {
            c0617 = c1341M11361.f4048;
        }
        if (c0617 != null) {
            c0617.m10963(str, listM11220);
        }
    }
}
