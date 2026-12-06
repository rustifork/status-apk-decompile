package com.ironsource.adqualitysdk.sdk.i;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.טּ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1198 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ C1165 f3583;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C0929 f3584;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C0418 f3585;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0633 f3586;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f3587;

    public C1198(C1165 c1165, JSONObject jSONObject, C0633 c0633, C0418 c0418, C0929 c0929) {
        this.f3583 = c1165;
        this.f3587 = jSONObject;
        this.f3586 = c0633;
        this.f3585 = c0418;
        this.f3584 = c0929;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        String strM11259 = C1165.m11259(this.f3583, this.f3587);
        C1205 c1205 = (C1205) this.f3583.f3433.get(strM11259);
        if (c1205 == null) {
            c1205 = new C1205(this.f3587, this.f3586);
            this.f3583.f3433.put(strM11259, c1205);
        } else {
            c1205.f1240 = this.f3586;
            C1214 c1214 = new C1214(this.f3587);
            c1205.f1239 = c1214;
            c1205.f3680 = c1214;
            AbstractC5073n.m10816(new C1297(c1205));
        }
        c1205.f3423 = this.f3585;
        c1205.f3686 = this.f3584;
    }
}
