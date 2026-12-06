package com.ironsource.adqualitysdk.sdk.i;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ϲ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0550 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0398 f1390;

    public C0550(C0398 c0398) {
        this.f1390 = c0398;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0398 c0398 = this.f1390;
        CampaignEx campaignEx = (CampaignEx) arrayList.get(0);
        c0398.getClass();
        return campaignEx.getNativeVideoTrackingString();
    }
}
