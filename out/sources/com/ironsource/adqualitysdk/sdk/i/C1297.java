package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﻛ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1297 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1205 f3933;

    public C1297(C1205 c1205) {
        this.f3933 = c1205;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        try {
            C1205 c1205 = this.f3933;
            c1205.f3685 = Class.forName(c1205.f3680.f3726);
            AbstractC5073n.m10815(new C1364(this));
        } catch (ClassNotFoundException e) {
            AbstractC0522.m10901(StringFog.decrypt("FqdpgbEYSB8WoFWJqRVQAyU=\n", "V8Qd6MdxPGY=\n"), StringFog.decrypt("BYENzkGwuJIzhxrPWv6z2zScX8RF9bqPM9MQxxM=\n", "QPN/oTOQ1Ps=\n") + this.f3933.f3680.f3726 + StringFog.decrypt("/L8=\n", "xp/iVYSYSCc=\n") + e.getLocalizedMessage());
        }
    }
}
