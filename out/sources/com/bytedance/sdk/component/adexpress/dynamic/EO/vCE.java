package com.bytedance.sdk.component.adexpress.dynamic.EO;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.vCE.AXM;
import com.bytedance.sdk.component.adexpress.vCE.xF;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class vCE extends cl<com.bytedance.sdk.component.adexpress.vCE.vCE> {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO.cl
    protected void tV() {
    }

    public vCE(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc, int i, int i2, int i3, JSONObject jSONObject) {
        super(context, cc, bc);
        this.MY = context;
        this.tV = bc;
        this.EO = cc;
        IlO(i, i2, i3, jSONObject, bc);
    }

    private void IlO(int i, int i2, int i3, JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        int iUvo;
        this.IlO = new com.bytedance.sdk.component.adexpress.vCE.vCE(this.MY, i, i2, i3, jSONObject);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(this.MY, 300.0f));
        layoutParams.gravity = 81;
        Context context = this.MY;
        if (bc.uvo() > 0) {
            iUvo = bc.uvo();
        } else {
            iUvo = com.bytedance.sdk.component.adexpress.tV.MY() ? 0 : 120;
        }
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, iUvo);
        this.IlO.setLayoutParams(layoutParams);
        this.IlO.setClipChildren(false);
        this.IlO.setSlideText(this.tV.fdM());
        if (this.IlO instanceof com.bytedance.sdk.component.adexpress.vCE.vCE) {
            ((com.bytedance.sdk.component.adexpress.vCE.vCE) this.IlO).setShakeText(this.tV.Jz());
            final AXM shakeView = ((com.bytedance.sdk.component.adexpress.vCE.vCE) this.IlO).getShakeView();
            if (shakeView != null) {
                shakeView.setOnShakeViewListener(new xF.IlO() { // from class: com.bytedance.sdk.component.adexpress.dynamic.EO.vCE.1
                });
                shakeView.setOnClickListener((View.OnClickListener) this.EO.getDynamicClickListener());
            }
        }
    }
}
