package com.bytedance.sdk.openadsdk.bWL;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: loaded from: classes9.dex */
public class EV extends View {
    private float EO;
    private final Paint IlO;
    private float MY;

    public EV(Context context) {
        super(context);
        setBackgroundColor(Color.parseColor("#8A8A8A"));
        Paint paint = new Paint();
        this.IlO = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public void setProgress(float f) {
        this.EO = getWidth() * f;
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i2;
        this.MY = (1.0f * f) / 2.0f;
        this.IlO.setStrokeWidth(f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.EO;
        if (f > 0.0f) {
            float f2 = this.MY;
            canvas.drawLine(0.0f, f2, f, f2, this.IlO);
        }
    }
}
