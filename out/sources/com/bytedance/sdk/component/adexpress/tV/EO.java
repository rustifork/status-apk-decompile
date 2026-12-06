package com.bytedance.sdk.component.adexpress.tV;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    public static Drawable IlO(Context context, com.bytedance.sdk.component.adexpress.dynamic.tV.Bc bc) {
        if (context == null || bc == null) {
            return null;
        }
        return IlO(context, (int) Bc.IlO(context, bc.cl()), bc.zPa(), bc.wPn());
    }

    public static Drawable IlO(Context context, int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        if (context != null) {
            gradientDrawable.setStroke(i, i2);
        }
        gradientDrawable.setColor(i3);
        return gradientDrawable;
    }
}
