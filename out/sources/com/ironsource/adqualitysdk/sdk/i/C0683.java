package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ږ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0683 implements InterfaceC1278 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0523 f1820;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ String f1821;

    public C0683(C0523 c0523, String str) {
        this.f1820 = c0523;
        this.f1821 = str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1278
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10832() {
        C0852 c0852;
        AbstractC1094 abstractC1094M11178 = AbstractC1094.m11178();
        String strDecrypt = StringFog.decrypt("AmFMFrKh\n", "cQ4je97AdAA=\n");
        String str = this.f1821;
        C1095 c1095 = (C1095) abstractC1094M11178;
        if (strDecrypt != null) {
            c0852 = (C0852) c1095.mo11194().get(strDecrypt);
        } else {
            c1095.getClass();
            c0852 = null;
        }
        if (c0852 == null || !c0852.m11039(str)) {
            return;
        }
        C1341 c1341 = this.f1820.f1233;
        String str2 = C1341.f4039;
        c1341.m11377(true);
    }
}
