package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class l1 extends C0535 {

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public final String f476;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public final String f477;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public final String f478;

    public l1() {
    }

    public l1(JSONObject jSONObject) {
        this.f477 = jSONObject.optString(StringFog.decrypt("xCkiwvK7kJ/fLTPn1b+KueM+JfLypg==\n", "s0xAlJve59w=\n"));
        this.f478 = jSONObject.optString(StringFog.decrypt("clHljDiXhiJ3duGWHg==\n", "BDiA+3v751E=\n"));
        this.f476 = jSONObject.optString(StringFog.decrypt("xzozpa+9sxLSLBGypK+MAw==\n", "t1tBwMHJ5Xs=\n"));
        this.f1359 = jSONObject.optString(StringFog.decrypt("hm3oNHvmnyuPag==\n", "7B68WzKI9U4=\n"));
        this.f1357 = false;
        this.f1354 = !TextUtils.isEmpty(jSONObject.optString(StringFog.decrypt("xihZXCvq3JrPLw==\n", "rFsNM2KEtv8=\n"))) || jSONObject.optBoolean(StringFog.decrypt("+GAqczp842DoZAxINnvbfQ==\n", "jRNPJF8etQk=\n")) || jSONObject.optBoolean(StringFog.decrypt("H/8rqJ7eJRYY4yOauNAPGwT4\n", "aoxO//u8Zn4=\n"));
        this.f1353 = jSONObject.optBoolean(StringFog.decrypt("zQRmjZQN1P3dAEC2mArs4A==\n", "uHcD2vFvgpQ=\n"));
        this.f1352 = jSONObject.optBoolean(StringFog.decrypt("upxgQx6JTTGFnA==\n", "z+8FBmb9P1A=\n"));
        ArrayList arrayList = null;
        this.f1358 = TextUtils.isEmpty(jSONObject.optString(StringFog.decrypt("AGeYU/qTKBQN\n", "dRX0A4j2Tn0=\n"))) ? null : Arrays.asList(jSONObject.optString(StringFog.decrypt("Pg+agr7d+54z\n", "S3320sy4nfc=\n")).split(StringFog.decrypt("Jw==\n", "C6pwDFt1YQM=\n")));
        this.f1356 = jSONObject.optBoolean(StringFog.decrypt("Az8SiEY7BU4VPh6yUw==\n", "dkx3widNZD0=\n"), true);
        this.f1355 = false;
        this.f1351 = jSONObject.optBoolean(StringFog.decrypt("irQzJwLUe52urywnCsp0nZQ=\n", "58FfU2ukF/g=\n"));
        this.f1350 = jSONObject.optBoolean(StringFog.decrypt("c4+tu1xs4p1u\n", "GuLd9DI8je4=\n"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(StringFog.decrypt("/TtxKcDGb5rsPHss1g==\n", "i1IUXrOSANM=\n"));
        if (jSONArrayOptJSONArray != null) {
            arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                Object objOpt = jSONArrayOptJSONArray.opt(i);
                if (objOpt != null) {
                    arrayList.add(objOpt);
                }
            }
        }
        if (arrayList != null) {
            this.f1349 = arrayList;
        }
    }
}
