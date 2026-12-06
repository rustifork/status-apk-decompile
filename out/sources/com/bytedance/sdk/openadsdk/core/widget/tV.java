package com.bytedance.sdk.openadsdk.core.widget;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    public static Drawable IlO() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke(BS.MY(com.bytedance.sdk.openadsdk.core.cl.IlO(), 1.0f), Color.parseColor("#33FFFFFF"));
        gradientDrawable.setColor(Color.parseColor("#99333333"));
        return gradientDrawable;
    }

    public static Drawable MY() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(BS.MY(com.bytedance.sdk.openadsdk.core.cl.IlO(), 44.0f));
        gradientDrawable.setStroke(BS.MY(com.bytedance.sdk.openadsdk.core.cl.IlO(), 1.0f), Color.parseColor("#33FFFFFF"));
        gradientDrawable.setColor(Color.parseColor("#99333333"));
        return gradientDrawable;
    }
}
