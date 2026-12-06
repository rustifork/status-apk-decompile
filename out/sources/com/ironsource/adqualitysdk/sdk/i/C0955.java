package com.ironsource.adqualitysdk.sdk.i;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᘅ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0955 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0950 f2629;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f2630;

    public C0955(C0950 c0950, JSONObject jSONObject) {
        this.f2629 = c0950;
        this.f2630 = jSONObject;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C1070 c1070 = this.f2629.f2617;
        JSONObject jSONObject = this.f2630;
        c1070.f3167.f2648.m10842(jSONObject);
        C0962 c0962 = c1070.f3167;
        C1072 c1072 = new C1072(c1070);
        synchronized (c0962.f2657) {
        }
        c0962.m11143(jSONObject);
        c0962.f2657.getClass();
        C1340 c1340 = new C1340(jSONObject);
        C0959 c0959 = new C0959(c1340);
        C0941 c0941M11138 = c0962.m11138();
        c0959.m11124(c0941M11138.m11110(), c0941M11138.m11112());
        c0962.f2657.m11312(c1340, c1072);
        c0962.m11136(c0959.m11122());
    }
}
