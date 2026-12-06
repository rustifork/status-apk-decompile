package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᖾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0947 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C0946 f2609;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C1104 f2610;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ JSONArray f2611;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ boolean f2612;

    public C0947(C0946 c0946, boolean z, JSONArray jSONArray, C1104 c1104) {
        this.f2609 = c0946;
        this.f2612 = z;
        this.f2611 = jSONArray;
        this.f2610 = c1104;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() throws JSONException {
        JSONObject jSONObjectMo10899 = this.f2609.mo10899(null, this.f2612, false, false);
        try {
            jSONObjectMo10899.put(StringFog.decrypt("vFeWBQjq\n", "2SHza3yZhRA=\n"), this.f2611);
        } catch (JSONException e) {
            String strDecrypt = StringFog.decrypt("srdYFMwWzDiAnE8d2xbiPp28SxnBDdc=\n", "89k5eLVipVs=\n");
            AbstractC0522.m10910(strDecrypt, strDecrypt, StringFog.decrypt("tBmjaEwr8MuUCqVuUGyz3IcOv3NzbufY\n", "8WvRBz4Lk7k=\n"), e, null, false);
        }
        AbstractC5073n.m10816(new C0948(this, jSONObjectMo10899));
    }
}
