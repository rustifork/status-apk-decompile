package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class vAh extends vCE implements com.bytedance.sdk.component.adexpress.dynamic.EO {
    private int IlO;
    private int MY;
    private int xF;

    public vAh(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        setTag(Integer.valueOf(getClickArea()));
        dynamicRootView.setTimeOutListener(this);
        IlO();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vCE
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vCE, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        setBackground(getBackgroundDrawable());
        setPadding((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), this.rp.EO()), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), this.rp.MY()), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), this.rp.tV()), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), this.rp.IlO()));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc
    public void vCE() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = this.DmF;
        layoutParams.topMargin = this.NV;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.xF == 0) {
            setMeasuredDimension(this.MY, this.lEW);
        } else {
            setMeasuredDimension(this.IlO, this.lEW);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO
    public void IlO(CharSequence charSequence, boolean z, int i, boolean z2) {
        this.xF = i;
    }

    private void IlO() {
        List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> listEV = this.hp.EV();
        if (listEV == null || listEV.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew : listEV) {
            if (lew.NV().IlO() == 21) {
                this.IlO = (int) (this.Bc - com.bytedance.sdk.component.adexpress.tV.Bc.IlO(this.EV, lew.lEW()));
            }
            if (lew.NV().IlO() == 20) {
                this.MY = (int) (this.Bc - com.bytedance.sdk.component.adexpress.tV.Bc.IlO(this.EV, lew.lEW()));
            }
        }
    }
}
