package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Collections;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ƒ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0417 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0409 f927;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ ISAdQualityCustomMediationRevenue f928;

    public C0417(C0409 c0409, ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        this.f927 = c0409;
        this.f928 = iSAdQualityCustomMediationRevenue;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        this.f927.f919.m10963(StringFog.decrypt("GnFno28Ch88ZOmykTQOd1Bh5Ua94\n", "dxQDyg527qA=\n"), Collections.singletonList(C0409.m10874(this.f927, this.f928)));
        this.f927.f920 = true;
    }
}
