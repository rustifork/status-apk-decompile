package com.bytedance.adsdk.ugeno.vCE.IlO;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends IlO {
    public MY(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.vCE.IlO.IlO
    public Drawable MY(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }
}
