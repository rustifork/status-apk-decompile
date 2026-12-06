package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes9.dex */
public class OOq extends Bc implements com.bytedance.sdk.component.adexpress.dynamic.EO {
    private boolean IlO;
    private boolean MY;
    private boolean xF;

    public OOq(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(lew.NV().MY())) {
            dynamicRootView.setTimedown(this.lEW);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Bc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vCE, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        super.DmF();
        if (com.bytedance.sdk.component.adexpress.tV.vCE.MY(this.bWL.getRenderRequest().tV())) {
            setVisibility(8);
        }
        if ("timedown".equals(this.hp.NV().MY())) {
            ((TextView) this.ea).setText(String.valueOf((int) Double.parseDouble(this.rp.NV())));
            return true;
        }
        ((TextView) this.ea).setText(((int) Double.parseDouble(this.rp.NV())) + "s");
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc
    public void vCE() {
        if (TextUtils.equals("skip-with-countdowns-video-countdown", this.hp.NV().MY()) || TextUtils.equals("skip-with-time-countdown", this.hp.NV().MY())) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.Bc, this.lEW);
            layoutParams.gravity = 8388627;
            if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                layoutParams.leftMargin = this.DmF;
            }
            layoutParams.setMarginStart(layoutParams.leftMargin);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
            setLayoutParams(layoutParams);
            return;
        }
        super.vCE();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.ea).getText())) {
            setMeasuredDimension(0, this.lEW);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO
    public void IlO(CharSequence charSequence, boolean z, int i, boolean z2) {
        String string = "";
        if (z2 || this.xF) {
            ((TextView) this.ea).setText("");
            setVisibility(8);
            return;
        }
        try {
            if (Integer.parseInt((String) charSequence) <= 0) {
                setVisibility(8);
                return;
            }
        } catch (Exception unused) {
        }
        setVisibility(0);
        if (!z && this.bWL.getRenderRequest().IlO() && com.bytedance.sdk.component.adexpress.tV.vCE.MY(this.bWL.getRenderRequest().tV())) {
            if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                ((TextView) this.ea).setText(i + "s");
            } else {
                ((TextView) this.ea).setText(String.format(com.bytedance.sdk.component.utils.pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_full_skip"), Integer.valueOf(i)));
            }
            this.IlO = true;
            return;
        }
        if (com.bytedance.sdk.component.adexpress.tV.MY() && !"open_ad".equals(this.bWL.getRenderRequest().tV()) && this.bWL.getRenderRequest().IlO()) {
            this.xF = true;
            setVisibility(8);
            return;
        }
        if (!"timedown".equals(this.hp.NV().MY())) {
            ((TextView) this.ea).setText(((Object) charSequence) + "s");
            this.MY = true;
            if (this.IlO) {
                CharSequence text = ((TextView) this.ea).getText();
                if (text != null) {
                    string = text.toString();
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.MY(string, this.rp.Cc(), true)[0] + com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), this.rp.EO() + this.rp.tV())), this.lEW);
                layoutParams.gravity = 8388629;
                this.ea.setLayoutParams(layoutParams);
                this.IlO = false;
                requestLayout();
                return;
            }
            return;
        }
        ((TextView) this.ea).setText(charSequence);
    }
}
