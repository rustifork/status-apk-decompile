package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᵒ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1026 implements InterfaceC0623 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0928 f3075;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC1222 f3076;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ AbstractC0819 f3077;

    public C1026(C0928 c0928, AbstractC0819 abstractC0819, InterfaceC1222 interfaceC1222) {
        this.f3075 = c0928;
        this.f3077 = abstractC0819;
        this.f3076 = interfaceC1222;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0623
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10969() {
        C1007 c1007 = this.f3075.f2511.f2500.f3131;
        synchronized (c1007) {
            c1007.f2924.remove(this);
        }
        this.f3075.f2511.m11090(this.f3077, this.f3076);
    }
}
