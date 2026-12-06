package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ҫ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0589 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C0530 f1499;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ EnumC0604 f1500;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f1501;

    public C0589(C0530 c0530, String str, EnumC0604 enumC0604) {
        this.f1499 = c0530;
        this.f1501 = str;
        this.f1500 = enumC0604;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0595 c0595M10925 = this.f1499.m10925(this.f1501);
        if (c0595M10925 != null) {
            EnumC0597 enumC0597 = c0595M10925.f1521;
            if (enumC0597 == EnumC0597.f1535 || enumC0597 == EnumC0597.f1534 || enumC0597 == EnumC0597.f1536) {
                c0595M10925.f1520 = this.f1500;
                c0595M10925.m10941(EnumC0597.f1531);
                C0530.m10923(this.f1499, this.f1501, c0595M10925);
            }
        }
    }
}
