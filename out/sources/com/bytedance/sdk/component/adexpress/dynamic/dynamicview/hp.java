package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes9.dex */
public class hp extends vCE {
    public hp(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        this.ea = new TextView(context);
        this.ea.setTag(Integer.valueOf(getClickArea()));
        addView(this.ea, getWidgetLayoutParams());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0082  */
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vCE, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean DmF() {
        com.bytedance.sdk.component.adexpress.MY.hp renderRequest;
        super.DmF();
        this.ea.setTextAlignment(this.rp.lEW());
        ((TextView) this.ea).setTextColor(this.rp.Bc());
        ((TextView) this.ea).setTextSize(this.rp.Cc());
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            int i = 0;
            ((TextView) this.ea).setIncludeFontPadding(false);
            ((TextView) this.ea).setTextSize(Math.min(((com.bytedance.sdk.component.adexpress.tV.Bc.MY(com.bytedance.sdk.component.adexpress.tV.IlO(), this.lEW) - this.rp.MY()) - this.rp.IlO()) - 0.5f, this.rp.Cc()));
            if (this.bWL == null || (renderRequest = this.bWL.getRenderRequest()) == null) {
                i = 8;
            } else {
                String strOOq = renderRequest.OOq();
                if (!TextUtils.isEmpty(strOOq)) {
                    ((TextView) this.ea).setText(strOOq);
                }
            }
            ((TextView) this.ea).setVisibility(i);
            return true;
        }
        if (IlO()) {
            if (com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.MY()) {
                ((TextView) this.ea).setText(com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.IlO());
                return true;
            }
            ((TextView) this.ea).setText(com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.IlO(this.rp.MY));
            return true;
        }
        ((TextView) this.ea).setText(com.bytedance.sdk.component.utils.pP.MY(getContext(), "tt_logo_cn"));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc
    public void vCE() {
        com.bytedance.sdk.component.adexpress.MY.hp renderRequest = this.bWL.getRenderRequest();
        if (renderRequest != null && TextUtils.isEmpty(renderRequest.tl())) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.Bc, this.lEW);
            layoutParams.gravity = 17;
            setLayoutParams(layoutParams);
            return;
        }
        super.vCE();
    }

    private boolean IlO() {
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.rp.MY) && this.rp.MY.contains("adx:")) || com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.MY();
    }
}
