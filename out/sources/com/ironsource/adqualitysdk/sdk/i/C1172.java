package com.ironsource.adqualitysdk.sdk.i;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.丫, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1172 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C1165 f3454;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C1355 f3455;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0632 f3456;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f3457;

    public C1172(C1165 c1165, JSONObject jSONObject, C0632 c0632, C1355 c1355) {
        this.f3454 = c1165;
        this.f3457 = jSONObject;
        this.f3456 = c0632;
        this.f3455 = c1355;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        String strM11259 = C1165.m11259(this.f3454, this.f3457);
        C5074n0 c5074n0 = (C5074n0) this.f3454.f3431.get(strM11259);
        if (c5074n0 == null) {
            c5074n0 = new C5074n0(this.f3457, this.f3456);
            this.f3454.f3431.put(strM11259, c5074n0);
        } else {
            JSONObject jSONObject = this.f3457;
            C0632 c0632 = this.f3456;
            c5074n0.f503 = new C5072m0(jSONObject);
            c5074n0.f509 = c0632;
        }
        c5074n0.f3423 = this.f3455;
    }
}
