package com.ironsource.adqualitysdk.sdk.i;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.爫, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1185 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C1165 f3559;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0388 f3560;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f3561;

    public C1185(C1165 c1165, JSONObject jSONObject, C0388 c0388) {
        this.f3559 = c1165;
        this.f3561 = jSONObject;
        this.f3560 = c0388;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        String strM11259 = C1165.m11259(this.f3559, this.f3561);
        m1 m1Var = (m1) this.f3559.f3432.get(strM11259);
        if (m1Var == null) {
            m1Var = new m1(this.f3561);
            this.f3559.f3432.put(strM11259, m1Var);
        } else {
            m1Var.m10814(this.f3561);
        }
        m1Var.f3423 = this.f3560;
    }
}
