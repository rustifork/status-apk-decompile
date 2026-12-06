package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᗁ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0950 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final /* synthetic */ C0946 f2616;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ C1070 f2617;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ boolean f2618;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f2619;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f2620;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f2621;

    public C0950(C0946 c0946, String str, JSONObject jSONObject, JSONObject jSONObject2, boolean z, C1070 c1070) {
        this.f2616 = c0946;
        this.f2621 = str;
        this.f2620 = jSONObject;
        this.f2619 = jSONObject2;
        this.f2618 = z;
        this.f2617 = c1070;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() throws JSONException {
        if (this.f2621.equals(StringFog.decrypt("0GfgTMbpQLrXY95N1w==\n", "pBe/P6OaM+U=\n"))) {
            this.f2616.f2606++;
        }
        C0946 c0946 = this.f2616;
        int i = c0946.f2605;
        c0946.f2605 = i + 1;
        JSONObject jSONObjectM11246 = AbstractC1138.m11246(this.f2620, false);
        jSONObjectM11246.put(StringFog.decrypt("xbt64g==\n", "q9oXh4ZOc6w=\n"), this.f2621);
        jSONObjectM11246.put(StringFog.decrypt("MMc=\n", "VamKj9iTEHs=\n"), i);
        String strDecrypt = StringFog.decrypt("ueRIeEpVLnim\n", "zZYpGy83Txs=\n");
        JSONObject jSONObject = this.f2619;
        if (jSONObject != null) {
            strDecrypt = jSONObject.optString(AbstractC1232.f3806);
            String str = AbstractC1232.f3760;
            jSONObjectM11246.put(str, this.f2619.optString(str, null));
        }
        if (TextUtils.isEmpty(strDecrypt)) {
            strDecrypt = StringFog.decrypt("mnStaw==\n", "9BvDDtb9PsM=\n");
        }
        jSONObjectM11246.put(AbstractC1232.f3805, strDecrypt);
        String str2 = AbstractC1232.f3804;
        if (!jSONObjectM11246.has(str2)) {
            jSONObjectM11246.put(str2, strDecrypt);
        }
        AbstractC5073n.m10816(new C0955(this, this.f2616.mo10899(jSONObjectM11246, this.f2618, true, this.f2621.equals(StringFog.decrypt("Arapet2ruw==\n", "dsb2E7PCz04=\n")))));
    }
}
