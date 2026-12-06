package com.bytedance.adsdk.ugeno.vCE.MY;

import android.view.View;
import com.bytedance.adsdk.ugeno.lEW.EO;

/* JADX INFO: loaded from: classes9.dex */
public class IlO implements EO.Cc {
    @Override // com.bytedance.adsdk.ugeno.lEW.EO.Cc
    public void IlO(View view, float f) {
        view.setPivotX(f < 0.0f ? view.getWidth() : 0.0f);
        view.setPivotY(view.getHeight() * 0.5f);
        view.setRotationY(f * 90.0f);
    }
}
