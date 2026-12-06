package com.bytedance.adsdk.ugeno.IlO;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

/* JADX INFO: loaded from: classes9.dex */
public class vCE implements Cc {
    private float Cc;
    private float EO;
    private View IlO;
    private float MY;
    private float tV;
    private float vCE;

    public vCE(View view) {
        this.IlO = view;
    }

    public void IlO(float f) {
        View view = this.IlO;
        if (view == null) {
            return;
        }
        this.MY = f;
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(f);
        }
    }

    public float IlO() {
        return this.MY;
    }

    public void MY(float f) {
        View view = this.IlO;
        if (view == null) {
            return;
        }
        this.EO = f;
        view.postInvalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.EO;
    }

    public void EO(float f) {
        View view = this.IlO;
        if (view == null) {
            return;
        }
        this.tV = f;
        view.postInvalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc
    public float getShine() {
        return this.tV;
    }

    public void tV(float f) {
        this.Cc = f;
        this.IlO.postInvalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc
    public float getStretch() {
        return this.Cc;
    }

    public void Cc(float f) {
        this.vCE = f;
        this.IlO.postInvalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc
    public float getRubIn() {
        return this.vCE;
    }

    public void IlO(int i) {
        View view = this.IlO;
        if (view == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i);
        } else if (background instanceof ColorDrawable) {
            ((ColorDrawable) background.mutate()).setColor(i);
        }
    }
}
