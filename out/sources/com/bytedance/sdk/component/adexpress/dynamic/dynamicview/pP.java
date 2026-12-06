package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes9.dex */
public class pP extends vCE {
    private int IlO;

    public pP(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        this.IlO = 0;
        this.ea = new com.bytedance.sdk.component.adexpress.vCE.pP(context, null);
        this.ea.setTag(Integer.valueOf(getClickArea()));
        addView(this.ea, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vCE
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        int iIlO = (int) ((com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), this.rp.Cc()) * 5.0f) + com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), this.rp.EO() + com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), this.rp.tV())));
        if (this.Bc > iIlO && 4 == this.rp.lEW()) {
            this.IlO = (this.Bc - iIlO) / 2;
        }
        this.Bc = iIlO;
        return new FrameLayout.LayoutParams(this.Bc, this.lEW);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc
    public void vCE() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.Bc, this.lEW);
        layoutParams.topMargin = this.NV;
        layoutParams.leftMargin = this.DmF + this.IlO;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vCE, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        super.DmF();
        double dHp = this.rp.hp();
        if (com.bytedance.sdk.component.adexpress.tV.MY() && (dHp < 0.0d || dHp > 5.0d || (this.bWL != null && this.bWL.getRenderRequest() != null && this.bWL.getRenderRequest().NV() != 4))) {
            this.ea.setVisibility(8);
            return true;
        }
        double d = (dHp < 0.0d || dHp > 5.0d) ? 5.0d : dHp;
        this.ea.setVisibility(0);
        ((com.bytedance.sdk.component.adexpress.vCE.pP) this.ea).IlO(d, this.rp.Bc(), (int) this.rp.Cc(), ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(this.EV, this.rp.MY())) + ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(this.EV, this.rp.IlO())) + ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(this.EV, this.rp.Cc())));
        return true;
    }
}
