package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public class lEW extends View {
    private static final int[] IlO = {Color.parseColor("#1AFFFFFF"), Color.parseColor("#4DFFFFFF"), Color.parseColor("#99FFFFFF")};
    private int Bc;
    private final Paint Cc;
    private int DmF;
    private final RectF EO;
    private final RectF MY;
    private int lEW;
    private final ArrayList<IlO> tV;
    private final Paint vCE;

    public lEW(Context context) {
        super(context);
        this.MY = new RectF();
        this.EO = new RectF();
        this.tV = new ArrayList<>();
        this.vCE = new Paint();
        Paint paint = new Paint();
        this.Cc = paint;
        paint.setColor(Color.parseColor("#D9D9D9"));
    }

    public void setProgress(int i) {
        int i2 = this.lEW;
        if (i2 == i) {
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        if (i2 == i) {
            return;
        }
        this.lEW = i;
        IlO();
    }

    private void IlO() {
        if (this.Bc <= 0) {
            return;
        }
        int width = (int) (((this.lEW * 1.0f) / 100.0f) * getWidth());
        this.EO.right = Math.max(this.DmF, width);
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i2 / 2;
        this.Bc = i5;
        this.DmF = i5 * 5;
        float f = i;
        float f2 = i2;
        this.MY.set(0.0f, 0.0f, f, f2);
        this.EO.set(0.0f, 0.0f, 0.0f, f2);
        this.vCE.setShader(new LinearGradient(0.0f, 0.0f, f, f2, new int[]{Color.parseColor("#90C0FF"), Color.parseColor("#196BE4")}, (float[]) null, Shader.TileMode.CLAMP));
        this.tV.clear();
        float f3 = this.Bc / 4.0f;
        for (int i6 : IlO) {
            Paint paint = new Paint();
            paint.setColor(i6);
            this.tV.add(new IlO(paint, this.Bc / 2.0f, f3, f2 / 2.0f));
            f3 += (this.Bc / 2.0f) * 3.0f;
        }
        IlO();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.MY;
        int i = this.Bc;
        canvas.drawRoundRect(rectF, i, i, this.Cc);
        RectF rectF2 = this.EO;
        int i2 = this.Bc;
        canvas.drawRoundRect(rectF2, i2, i2, this.vCE);
        int iSave = canvas.save();
        canvas.translate(this.EO.right - this.DmF, 0.0f);
        for (IlO ilO : this.tV) {
            canvas.drawCircle(ilO.EO, ilO.tV, ilO.MY, ilO.IlO);
        }
        canvas.restoreToCount(iSave);
    }

    private static final class IlO {
        float EO;
        public Paint IlO;
        public float MY;
        float tV;

        public IlO(Paint paint, float f, float f2, float f3) {
            this.IlO = paint;
            this.MY = f;
            this.EO = f2;
            this.tV = f3;
        }
    }
}
