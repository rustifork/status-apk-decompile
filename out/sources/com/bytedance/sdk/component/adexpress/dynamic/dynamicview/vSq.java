package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes9.dex */
public class vSq extends vCE implements com.bytedance.sdk.component.adexpress.dynamic.EO {
    private boolean IlO;

    public vSq(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        this.Bc = this.lEW;
        this.ea = new ImageView(context);
        this.ea.setTag(Integer.valueOf(getClickArea()));
        addView(this.ea, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null) {
            if (!dynamicRootView.getRenderRequest().pP()) {
                this.ea.setVisibility(8);
                setVisibility(8);
            }
            this.IlO = dynamicRootView.getRenderRequest().hp();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vCE, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        Drawable drawableEO;
        super.DmF();
        if (this.ea != null) {
            ((ImageView) this.ea).setScaleType(ImageView.ScaleType.CENTER_CROP);
            Drawable drawableIlO = com.bytedance.sdk.component.adexpress.tV.EO.IlO(getContext(), this.rp);
            if (drawableIlO != null) {
                ((ImageView) this.ea).setBackground(drawableIlO);
            }
            if (this.IlO) {
                drawableEO = com.bytedance.sdk.component.utils.pP.EO(getContext(), "tt_close_btn");
            } else {
                drawableEO = com.bytedance.sdk.component.utils.pP.EO(getContext(), "tt_skip_btn");
            }
            if (drawableEO != null) {
                drawableEO.setAutoMirrored(true);
                ((ImageView) this.ea).setImageDrawable(drawableEO);
            }
            int iIlO = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(this.EV, this.rp.MY());
            this.ea.setPadding(iIlO, iIlO, iIlO, iIlO);
        }
        setVisibility(8);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO
    public void IlO(CharSequence charSequence, boolean z, int i, boolean z2) {
        int i2 = 0;
        if (!z && !z2) {
            i2 = 8;
        }
        setVisibility(i2);
    }
}
