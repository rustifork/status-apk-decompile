package com.bytedance.sdk.component.adexpress.vCE;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: classes9.dex */
public class cl extends View {
    private boolean Bc;
    private ValueAnimator Cc;
    private RectF EO;
    private Context IlO;
    private Paint MY;
    private float tV;
    private int vCE;

    public cl(Context context) {
        super(context);
        this.vCE = 1500;
        this.IlO = context;
        Paint paint = new Paint();
        this.MY = paint;
        paint.setAntiAlias(true);
        this.MY.setStyle(Paint.Style.STROKE);
        this.MY.setStrokeWidth(10.0f);
        this.MY.setColor(Color.parseColor("#80FFFFFF"));
        this.EO = new RectF();
    }

    public void IlO() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.Cc = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.vCE);
        this.Cc.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.vCE.cl.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                cl.this.tV = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cl.this.requestLayout();
            }
        });
        this.Cc.start();
    }

    public void MY() {
        ValueAnimator valueAnimator = this.Cc;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void EO() {
        this.Bc = true;
        invalidate();
    }

    public void setDuration(int i) {
        this.vCE = i;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.Bc) {
            return;
        }
        canvas.drawArc(this.EO, 270.0f, this.tV, false, this.MY);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.EO.set(5.0f, 5.0f, i - 5, i2 - 5);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }
}
