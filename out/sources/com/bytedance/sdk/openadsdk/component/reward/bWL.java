package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: loaded from: classes9.dex */
class bWL implements TTClientBidding {
    private final vCE IlO;

    bWL(Context context, com.bytedance.sdk.openadsdk.core.model.IlO ilO) {
        this.IlO = new vCE(context, ilO);
    }

    public vCE IlO() {
        return this.IlO;
    }

    public void IlO(boolean z) {
        this.IlO.IlO(z);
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
