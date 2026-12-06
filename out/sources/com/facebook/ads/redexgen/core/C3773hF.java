package com.facebook.ads.redexgen.core;

import android.os.Message;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3773hF extends AbstractRunnableC3211Vg {
    public final /* synthetic */ Message A00;
    public final /* synthetic */ AbstractC3771hD A01;

    public C3773hF(AbstractC3771hD abstractC3771hD, Message message) {
        this.A01 = abstractC3771hD;
        this.A00 = message;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3211Vg
    public final void A01() {
        this.A01.A05.A9b(this.A00);
    }
}
