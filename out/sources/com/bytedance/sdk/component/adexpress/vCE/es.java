package com.bytedance.sdk.component.adexpress.vCE;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes9.dex */
public class es extends View {
    private float Bc;
    private Paint Cc;
    private Animator.AnimatorListener DmF;
    private ValueAnimator EO;
    private float IlO;
    private float MY;
    private int NV;
    private float lEW;
    private ValueAnimator tV;
    private long vCE;

    public es(Context context, int i) {
        super(context);
        this.vCE = 300L;
        this.Bc = 0.0f;
        this.NV = i;
        IlO();
    }

    public void IlO() {
        Paint paint = new Paint(1);
        this.Cc = paint;
        paint.setStyle(Paint.Style.FILL);
        this.Cc.setColor(this.NV);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.IlO = i / 2.0f;
        this.MY = i2 / 2.0f;
        this.lEW = (float) (Math.hypot(i, i2) / 2.0d);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.IlO, this.MY, this.Bc, this.Cc);
    }

    public void MY() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, this.lEW);
        this.EO = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.vCE);
        this.EO.setInterpolator(new LinearInterpolator());
        this.EO.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.vCE.es.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                es.this.Bc = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                es.this.invalidate();
            }
        });
        this.EO.start();
    }

    public void EO() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.lEW, 0.0f);
        this.tV = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.vCE);
        this.tV.setInterpolator(new LinearInterpolator());
        this.tV.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.vCE.es.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                es.this.Bc = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                es.this.invalidate();
            }
        });
        Animator.AnimatorListener animatorListener = this.DmF;
        if (animatorListener != null) {
            this.tV.addListener(animatorListener);
        }
        this.tV.start();
    }

    public void setAnimationListener(Animator.AnimatorListener animatorListener) {
        this.DmF = animatorListener;
    }
}
