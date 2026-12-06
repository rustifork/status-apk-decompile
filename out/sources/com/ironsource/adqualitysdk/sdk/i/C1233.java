package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﮇ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1233 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1095 f3807;

    public C1233(C1095 c1095) {
        this.f3807 = c1095;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C1064 c1064;
        C1095 c1095 = this.f3807;
        synchronized (c1095) {
            c1064 = c1095.f3223;
        }
        if (!c1064.f3131.m11166()) {
            C1163 c1163 = this.f3807.f3214.f1822.f1233.f4042;
            c1163.m11258(c1163.f3430, ISAdQualityInitError.NO_NETWORK_CONNECTION, StringFog.decrypt("L5z329OSUxETmPfW2YhKGwKHvtrY\n", "YfPXtbbmJH4=\n"));
            return;
        }
        if (this.f3807.mo11191()) {
            return;
        }
        C1163 c11632 = this.f3807.f3214.f1822.f1233.f4042;
        c11632.m11258(c11632.f3430, ISAdQualityInitError.CONFIG_LOAD_TIMEOUT, StringFog.decrypt("S4ZcAKsVhkVroWREqSSsCWG6cwKTB8dFbbR5RI4JikxtoGk=\n", "AtUdZPpg5yk=\n"));
    }
}
