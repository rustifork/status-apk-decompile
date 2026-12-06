package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ɽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0458 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0381 f992;

    public C0458(C0381 c0381) {
        this.f992 = c0381;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0982 c0982 = this.f992.f798.f790.f4044;
        String strDecrypt = StringFog.decrypt("g7K+YR41jD2WqoxjVT0=\n", "5d7fBjBT5U8=\n");
        C0461 c0461 = new C0461(this);
        c0982.getClass();
        C0982.m11152().post(new C1039(c0982, strDecrypt, c0461));
    }
}
