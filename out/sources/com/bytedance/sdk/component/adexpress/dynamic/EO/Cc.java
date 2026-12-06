package com.bytedance.sdk.component.adexpress.dynamic.EO;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes9.dex */
public class Cc extends cl<com.bytedance.sdk.component.adexpress.vCE.Bc> {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO.cl
    protected void tV() {
    }

    public Cc(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        super(context, cc, bc);
        IlO(bc);
    }

    private void IlO(com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        this.IlO = new com.bytedance.sdk.component.adexpress.vCE.lEW(this.MY);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 81;
        this.IlO.setLayoutParams(layoutParams);
        if (this.IlO instanceof com.bytedance.sdk.component.adexpress.vCE.lEW) {
            ((com.bytedance.sdk.component.adexpress.vCE.lEW) this.IlO).setButtonText(this.tV.fdM());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO.cl, com.bytedance.sdk.component.adexpress.dynamic.EO.Bc
    public void IlO() {
        this.IlO.IlO();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO.cl, com.bytedance.sdk.component.adexpress.dynamic.EO.Bc
    public void MY() {
        this.IlO.MY();
    }
}
