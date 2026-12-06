package com.bytedance.sdk.openadsdk.core.Cc;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes9.dex */
public class vCE extends FrameLayout {
    private ValueAnimator Bc;
    private Drawable Cc;
    private Drawable EO;
    private int IlO;
    private int MY;
    private boolean lEW;
    private Drawable tV;
    private boolean vCE;

    public void setProgress(int i) {
        this.MY = i;
        Drawable drawable = this.EO;
        if (drawable != null) {
            drawable.setLevel((int) ((i * 10000.0f) / this.IlO));
        }
    }

    public void setMax(int i) {
        this.IlO = i;
    }

    public void setProgressDrawable(Drawable drawable) {
        this.tV = drawable;
        setBackground(drawable);
        Drawable drawable2 = this.tV;
        if (drawable2 instanceof LayerDrawable) {
            int numberOfLayers = ((LayerDrawable) drawable2).getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                Drawable drawable3 = ((LayerDrawable) this.tV).getDrawable(i);
                if ((drawable3 instanceof ScaleDrawable) || (drawable3 instanceof ClipDrawable)) {
                    this.EO = drawable3;
                }
            }
        }
        Drawable drawable4 = this.tV;
        if (drawable4 instanceof RotateDrawable) {
            this.EO = drawable4;
        }
    }

    public void setIndeterminateDrawable(Drawable drawable) {
        this.Cc = drawable;
        setProgressDrawable(drawable);
        if (this.vCE && this.Bc == null) {
            IlO();
        }
    }

    public vCE(Context context) {
        super(context);
        this.IlO = 100;
    }

    public vCE(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.IlO = 100;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(DmF.IlO(this, layoutParams));
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.vCE = true;
        if (this.Cc != null) {
            IlO();
        }
    }

    private void IlO() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 10000);
        this.Bc = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(2000L);
        this.Bc.setRepeatCount(-1);
        this.Bc.setInterpolator(new LinearInterpolator());
        this.Bc.setRepeatMode(1);
        this.Bc.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.Cc.vCE.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                vCE.this.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        this.Bc.start();
        setMax(10000);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.vCE = false;
        ValueAnimator valueAnimator = this.Bc;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Bc.removeAllUpdateListeners();
            this.Bc = null;
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            if (this.lEW) {
                this.lEW = false;
                ValueAnimator valueAnimator = this.Bc;
                if (valueAnimator != null) {
                    valueAnimator.resume();
                    return;
                } else {
                    IlO();
                    return;
                }
            }
            return;
        }
        if (this.Bc == null || this.lEW) {
            return;
        }
        this.lEW = true;
        this.Bc.pause();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }
}
