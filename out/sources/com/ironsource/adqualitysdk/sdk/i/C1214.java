package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﭖ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1214 extends C0535 {

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public final boolean f3722;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public final boolean f3723;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public final int f3724;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public final String f3725;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public final String f3726;

    public C1214(JSONObject jSONObject) {
        this.f3722 = false;
        this.f3726 = jSONObject.optString(StringFog.decrypt("8KB7QTIs5THlvXRDKyA=\n", "kcQ6IkZFk1g=\n"));
        this.f3725 = jSONObject.optString(StringFog.decrypt("j43j0D+5DjeUifL1GL0UEaia5OA/pA==\n", "+OiBhlbceXQ=\n"));
        this.f3724 = jSONObject.optInt(StringFog.decrypt("ql96cLIhg3a5\n", "3ToYJttE9D8=\n"), -1);
        this.f3723 = jSONObject.optBoolean(StringFog.decrypt("y8FrKrWo6UfHz2M9uL3zQ8s=\n", "rrkKScHpijM=\n"));
        this.f3722 = jSONObject.optBoolean(StringFog.decrypt("hGp+rzuIERaEamGfFIs5EYlocw==\n", "5QkK7FrkfXQ=\n"));
        this.f1359 = jSONObject.optString(StringFog.decrypt("pgGuYg7A+XuvBg==\n", "zHL6DUeukx4=\n"));
        ArrayList arrayList = null;
        this.f1358 = TextUtils.isEmpty(jSONObject.optString(StringFog.decrypt("muhZAZygXSaX\n", "75o1Ue7FO08=\n"))) ? null : Arrays.asList(jSONObject.optString(StringFog.decrypt("eXW89zDuPkd0\n", "DAfQp0KLWC4=\n")).split(StringFog.decrypt("0w==\n", "/yHQ1nIKMFA=\n")));
        this.f1357 = jSONObject.optBoolean(StringFog.decrypt("7q5/kXrhyxT+qlKnbOs=\n", "m90axh+DnX0=\n"));
        boolean z = true;
        this.f1356 = jSONObject.optBoolean(StringFog.decrypt("eTWcDMq8LEtvNJA23w==\n", "DEb5RqvKTTg=\n"), true);
        if (TextUtils.isEmpty(jSONObject.optString(StringFog.decrypt("rck5rZsQwZ2kzg==\n", "x7ptwtJ+q/g=\n"))) && !jSONObject.optBoolean(StringFog.decrypt("nAy+PBQVb7KMCJgHGBJXrw==\n", "6X/ba3F3Ods=\n")) && !jSONObject.optBoolean(StringFog.decrypt("ULnQI/R+o4RXpdgR0nCJiUu+\n", "Jcq1dJEc4Ow=\n"))) {
            z = false;
        }
        this.f1354 = z;
        this.f1353 = jSONObject.optBoolean(StringFog.decrypt("vc+zMHvROnCty5ULd9YCbQ==\n", "yLzWZx6zbBk=\n"));
        this.f1352 = jSONObject.optBoolean(StringFog.decrypt("Bb7ABLYP7zo6vg==\n", "cM2lQc57nVs=\n"));
        this.f1355 = jSONObject.optBoolean(StringFog.decrypt("jHbjOl0a9FaJaeMgTRTWVpxy9Q==\n", "+QWGdyh2gD8=\n"));
        this.f1351 = jSONObject.optBoolean(StringFog.decrypt("HGtY5zk0MrA4cEfnMSo9sAI=\n", "cR40k1BEXtU=\n"));
        this.f1350 = jSONObject.optBoolean(StringFog.decrypt("AM36JkF9RrId\n", "aaCKaS8tKcE=\n"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(StringFog.decrypt("E/NJvcfW/M4C9EO40Q==\n", "ZZosyrSCk4c=\n"));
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
