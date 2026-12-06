package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0971 implements InterfaceC1278 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0962 f2669;

    public C0971(C0962 c0962) {
        this.f2669 = c0962;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1278
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10832() {
        C0962 c0962 = this.f2669;
        synchronized (c0962) {
            c0962.f2659 = true;
            c0962.m11144(true);
        }
    }
}
