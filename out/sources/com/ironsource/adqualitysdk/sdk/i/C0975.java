package com.ironsource.adqualitysdk.sdk.i;

import com.mintegral.msdk.base.entity.CampaignEx;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴐ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0975 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0881 f2676;

    public C0975(C0881 c0881) {
        this.f2676 = c0881;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0881 c0881 = this.f2676;
        CampaignEx campaignEx = (CampaignEx) arrayList.get(0);
        c0881.getClass();
        return campaignEx.getImageUrl();
    }
}
