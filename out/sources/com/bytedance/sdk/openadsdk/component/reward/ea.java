package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: loaded from: classes9.dex */
class ea implements TTClientBidding {
    private final lEW IlO;

    ea(Context context, com.bytedance.sdk.openadsdk.core.model.IlO ilO, AdSlot adSlot) {
        this.IlO = new lEW(context, ilO, adSlot);
    }

    public lEW IlO() {
        return this.IlO;
    }

    public void MY() {
        this.IlO.IlO();
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double d) {
        this.IlO.win(d);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double d, String str, String str2) {
        this.IlO.loss(d, str, str2);
    }
}
