package com.bytedance.adsdk.ugeno.vCE.MY;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.lEW.EO;

/* JADX INFO: loaded from: classes9.dex */
public class EO implements EO.Cc {
    private String IlO;

    public void IlO(String str) {
        this.IlO = str;
    }

    @Override // com.bytedance.adsdk.ugeno.lEW.EO.Cc
    public void IlO(View view, float f) {
        if (f >= -1.0f && f <= 1.0f) {
            view.setAlpha(1.0f);
            view.setTranslationX(view.getWidth() * (-f));
            view.setTranslationY(view.getHeight() * f);
        } else {
            view.setAlpha(0.0f);
        }
        if (TextUtils.equals(this.IlO, "cube")) {
            float height = f < 0.0f ? view.getHeight() : 0.0f;
            view.setPivotX(view.getWidth() * 0.5f);
            view.setPivotY(height);
            view.setRotationX(f * (-90.0f));
        }
    }
}
