package com.bytedance.sdk.openadsdk.core.NV.MY;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;

/* JADX INFO: loaded from: classes9.dex */
public class tV extends com.bytedance.adsdk.ugeno.MY.EO<FrameLayout> {
    public tV(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.MY.EO
    /* JADX INFO: renamed from: EO, reason: merged with bridge method [inline-methods] */
    public FrameLayout IlO() {
        FrameLayout frameLayout = new FrameLayout(this.MY);
        com.bytedance.sdk.openadsdk.core.model.MY my = new com.bytedance.sdk.openadsdk.core.model.MY();
        my.IlO(true);
        PAGLogoView pAGLogoView = new PAGLogoView(this.MY);
        pAGLogoView.initData(my);
        frameLayout.addView(pAGLogoView);
        return frameLayout;
    }

    @Override // com.bytedance.adsdk.ugeno.MY.EO
    public void MY() {
        super.MY();
    }
}
