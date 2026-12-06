package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ү, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0593 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C0530 f1510;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ EnumC0604 f1511;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f1512;

    public C0593(C0530 c0530, String str, EnumC0604 enumC0604) {
        this.f1510 = c0530;
        this.f1512 = str;
        this.f1511 = enumC0604;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0595 c0595M10925 = this.f1510.m10925(this.f1512);
        if (c0595M10925 != null) {
            c0595M10925.f1520 = this.f1511;
            c0595M10925.m10941(EnumC0597.f1531);
            C0530.m10923(this.f1510, this.f1512, c0595M10925);
        }
    }
}
