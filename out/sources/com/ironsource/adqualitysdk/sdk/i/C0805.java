package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᐧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0805 extends AbstractC1111 {
    static {
        StringFog.decrypt("93HGWopNMbLuecRIkUc=\n", "gRS0KeMiX/E=\n");
        StringFog.decrypt("LTkC31L25pw4NRj5TQ==\n", "Slx2nj6ateg=\n");
        StringFog.decrypt("yaX03/PGjP3JpfjT/t698Muz\n", "rsCAnp+q3pg=\n");
        StringFog.decrypt("ya+Imdfl5Xv8r5u6xtr3e82i\n", "rsr8376Xlg8=\n");
        StringFog.decrypt("aNPEYFbGTXJs0PFfTMVreVLU8VNR0Q==\n", "AaCDOj+2Dh0=\n");
        StringFog.decrypt("0+oiWG4Kr3PE/AZtagqOYsXmL1A=\n", "t49BNwN63RY=\n");
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static int m11013(ArrayList arrayList) {
        return AbstractC0806.m11022((String) AbstractC1111.m11219(arrayList, 0, String.class), (String) AbstractC1111.m11219(arrayList, 1, String.class));
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static boolean m11014(ArrayList arrayList) {
        return AbstractC0806.m11021((String) AbstractC1111.m11219(arrayList, 0, String.class));
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static String m11015(ArrayList arrayList) {
        String str = (String) AbstractC1111.m11219(arrayList, 0, String.class);
        boolean zBooleanValue = arrayList.size() > 2 ? ((Boolean) AbstractC1111.m11219(arrayList, 2, Boolean.class)).booleanValue() : true;
        if (arrayList.get(1) instanceof String) {
            return AbstractC0806.m11024(str, (String) AbstractC1111.m11219(arrayList, 1, String.class), zBooleanValue);
        }
        JSONArray jSONArray = new JSONArray((Collection) AbstractC1111.m11219(arrayList, 1, List.class));
        for (int i = 0; i < jSONArray.length(); i++) {
            String strM11024 = AbstractC0806.m11024(str, jSONArray.optString(i), zBooleanValue);
            if (strM11024 != null) {
                return strM11024;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static ArrayList m11016(ArrayList arrayList) {
        Object objM11219 = AbstractC1111.m11219(arrayList, 0, Object.class);
        List list = (List) AbstractC1111.m11219(arrayList, 1, List.class);
        int iIntValue = ((Integer) AbstractC1111.m11219(arrayList, 2, Integer.class)).intValue();
        C0692 c0692 = C0904.m11061().f2481;
        c0692.getClass();
        C0740 c0740 = new C0740();
        C0771 c0771 = new C0771();
        C0796 c0796 = c0771.f2097;
        c0796.f2152 = -1;
        c0796.f2151 = -1;
        c0796.f2150 = -1;
        c0796.f2154 = -1;
        c0771.f2096 = c0740;
        c0771.f2095 = null;
        C0796 c07962 = c0771.f2097;
        c07962.f2158 = list;
        c07962.f2157 = iIntValue;
        c07962.f2160 = c0740.getClass();
        c0771.f2097.f2159 = null;
        C0763 c0763 = new C0763(c0771);
        c0763.f2078 = true;
        c0692.m10987(objM11219, c0763, 0, (C0873) null);
        return new ArrayList(c0763.f2077);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static ArrayList m11017(ArrayList arrayList) {
        String str = (String) AbstractC1111.m11219(arrayList, 0, String.class);
        if (arrayList.get(1) instanceof String) {
            return AbstractC0806.m11020(str, (String) AbstractC1111.m11219(arrayList, 1, String.class), false);
        }
        JSONArray jSONArray = new JSONArray((Collection) AbstractC1111.m11219(arrayList, 1, List.class));
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList2.addAll(AbstractC0806.m11020(str, jSONArray.optString(i), false));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m11018(ArrayList arrayList) {
        return AbstractC0806.m11023((String) AbstractC1111.m11219(arrayList, 0, String.class));
    }
}
