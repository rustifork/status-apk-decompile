package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ь, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0575 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C0530 f1456;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ EnumC0597 f1457;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f1458;

    public C0575(C0530 c0530, String str, EnumC0597 enumC0597) {
        this.f1456 = c0530;
        this.f1458 = str;
        this.f1457 = enumC0597;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0595 c0595M10925 = this.f1456.m10925(this.f1458);
        if (c0595M10925 != null) {
            c0595M10925.m10941(this.f1457);
            C0530.m10923(this.f1456, this.f1458, c0595M10925);
        }
    }
}
