package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ი, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0779 {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final String f2108;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String f2109;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final List f2110;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final JSONObject f2111;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final ISAdQualityAdType f2112;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f2113;

    static {
        StringFog.decrypt("r5YwbA==\n", "2+9ACbvY6Nk=\n");
        StringFog.decrypt("Lp5d9Iuf\n", "T/oJjfv6/RA=\n");
        StringFog.decrypt("0XyzlkhW\n", "oR3B9yUlnIs=\n");
        StringFog.decrypt("IrGTWnQvT0QmoQ==\n", "Q9LnMwJGOy0=\n");
        StringFog.decrypt("pAWi9MaWKva3Hg==\n", "0mzHg4D/RoI=\n");
        StringFog.decrypt("rFx3zbLuoc2cXGHvvvk=\n", "2zkVm9uL1r4=\n");
    }

    public C0779(JSONObject jSONObject) {
        this.f2112 = ISAdQualityAdType.UNKNOWN;
        this.f2113 = AbstractC0488.m10898(jSONObject.optString(StringFog.decrypt("wiLZ8g==\n", "tlupl7I/VDo=\n")));
        String strM10898 = AbstractC0488.m10898(jSONObject.optString(StringFog.decrypt("X/h0i9zk\n", "Ppwg8qyBs5w=\n")));
        if (!TextUtils.isEmpty(strM10898)) {
            this.f2112 = ISAdQualityAdType.fromInt(Integer.parseInt(strM10898));
        }
        this.f2111 = jSONObject.optJSONObject(StringFog.decrypt("otc5XlWI\n", "0rZLPzj7LpY=\n"));
        String strDecrypt = StringFog.decrypt("hbvyBIR3MJiBqw==\n", "5NiGbfIeRPE=\n");
        List arrayList = new ArrayList();
        String str = AbstractC1138.f3356;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(strDecrypt);
        this.f2110 = jSONArrayOptJSONArray != null ? AbstractC1138.m11244(jSONArrayOptJSONArray) : arrayList;
        this.f2109 = AbstractC0488.m10898(jSONObject.optString(StringFog.decrypt("VJbBWPWs+3ZHjQ==\n", "Iv+kL7PFlwI=\n")));
        this.f2108 = AbstractC0488.m10898(jSONObject.optString(StringFog.decrypt("+BAzg2813RrIECWhYyI=\n", "j3VR1QZQqmk=\n")));
    }
}
