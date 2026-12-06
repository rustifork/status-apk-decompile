package com.bytedance.sdk.component.adexpress.dynamic.EO;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes9.dex */
public class rp implements Bc {
    private com.bytedance.sdk.component.adexpress.vCE.bWL IlO;

    public rp(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc cc, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        this.IlO = new com.bytedance.sdk.component.adexpress.vCE.bWL(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, 180.0f), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, 180.0f));
        layoutParams.gravity = 17;
        this.IlO.setLayoutParams(layoutParams);
        this.IlO.setGuideText(bc.fdM());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO.Bc
    public void IlO() {
        this.IlO.IlO();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO.Bc
    public void MY() {
        this.IlO.MY();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO.Bc
    public ViewGroup EO() {
        return this.IlO;
    }
}
