package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes9.dex */
public class bWL extends com.bytedance.sdk.openadsdk.core.Cc.lEW {
    private int EO;
    private Paint IlO;
    private RectF MY;

    public bWL(Context context) {
        this(context, null);
    }

    public bWL(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public bWL(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.EO = 0;
        IlO();
    }

    private void IlO() {
        setTextColor(-1);
        Paint paint = new Paint();
        this.IlO = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.IlO.setColor(Color.parseColor("#99333333"));
        this.IlO.setAntiAlias(true);
        this.IlO.setStrokeWidth(0.0f);
        this.MY = new RectF();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Cc.lEW, android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth > 0 && measuredHeight > 0) {
            int iMeasureText = (int) getPaint().measureText("00");
            this.EO = iMeasureText;
            if (measuredWidth < iMeasureText) {
                measuredWidth = iMeasureText;
            }
            int i3 = measuredWidth + ((measuredHeight / 2) * 2);
            setMeasuredDimension(i3, measuredHeight);
            this.MY.set(0.0f, 0.0f, i3, measuredHeight);
            return;
        }
        this.MY.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.MY;
        canvas.drawRoundRect(rectF, rectF.bottom / 2.0f, this.MY.bottom / 2.0f, this.IlO);
        canvas.translate((this.MY.right / 2.0f) - (getPaint().measureText(getText().toString()) / 2.0f), 0.0f);
        super.onDraw(canvas);
    }
}
