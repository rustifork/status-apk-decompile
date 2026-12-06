package com.bytedance.sdk.openadsdk.component.reward.view;

import android.graphics.Color;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zPa;

/* JADX INFO: loaded from: classes9.dex */
public class DmF extends NV {
    @Override // com.bytedance.sdk.openadsdk.component.reward.view.NV
    protected boolean IlO() {
        return false;
    }

    public DmF(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        super(ilO);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.NV
    public void IlO(int i, int i2) {
        super.IlO(i, i2);
        if (oeT.Cc(this.tV) && this.tV.DM() == 3 && this.tV.zLG() == 0) {
            try {
                FrameLayout frameLayout = (FrameLayout) this.EO.zLG.findViewById(zPa.NV);
                frameLayout.setBackgroundColor(Color.parseColor("#000000"));
                if (this.tV.BES() == 1) {
                    int iMY = BS.MY(cl.IlO(), 90.0f);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams.bottomMargin = iMY;
                    frameLayout.setLayoutParams(layoutParams);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
