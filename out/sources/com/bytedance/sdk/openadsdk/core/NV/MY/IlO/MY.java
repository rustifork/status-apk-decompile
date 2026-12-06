package com.bytedance.sdk.openadsdk.core.NV.MY.IlO;

import android.content.Context;
import com.bytedance.adsdk.MY.vCE;
import com.bytedance.adsdk.ugeno.tV;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends vCE {
    private tV IlO;

    public MY(Context context) {
        super(context);
    }

    public void IlO(tV tVVar) {
        this.IlO = tVVar;
    }

    @Override // com.bytedance.adsdk.MY.vCE, android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        tV tVVar = this.IlO;
        if (tVVar != null) {
            tVVar.Bc();
        }
    }

    @Override // com.bytedance.adsdk.MY.vCE, android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tV tVVar = this.IlO;
        if (tVVar != null) {
            tVVar.lEW();
        }
    }
}
