package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Collections;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ÿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0412 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0409 f923;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ ISAdQualityCustomMediationRevenue f924;

    public C0412(C0409 c0409, ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        this.f923 = c0409;
        this.f924 = iSAdQualityCustomMediationRevenue;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        this.f923.f919.m10963(StringFog.decrypt("C7E3ycfOCmUI+jzO6t8VbwqEP8Hf6AZ8\n", "ZtRToKa6Ywo=\n"), Collections.singletonList(C0409.m10874(this.f923, this.f924)));
    }
}
