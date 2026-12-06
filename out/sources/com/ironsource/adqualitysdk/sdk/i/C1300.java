package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﻡ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1300 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1271 f3972;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0963 f3973;

    public C1300(C1271 c1271, C0963 c0963) {
        this.f3972 = c1271;
        this.f3973 = c0963;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        int iM10918;
        C1271 c1271 = this.f3972;
        C0982 c0982 = c1271.f3898;
        String str = c1271.f3899 + StringFog.decrypt("Zw==\n", "TUvKCfHyNaY=\n");
        C0584 c0584 = c0982.f2683;
        c0584.getClass();
        try {
            iM10918 = c0584.f1492.m10918(str);
        } catch (Throwable unused) {
            iM10918 = 0;
        }
        AbstractC5073n.m10816(new C1326(this, iM10918));
    }
}
