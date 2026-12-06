package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import com.bytedance.sdk.openadsdk.core.Cc.tV;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: classes9.dex */
public class NiceImageView extends tV {
    private final RectF AXM;
    private int Bc;
    private int Cc;
    private int DmF;
    private boolean EO;
    private int EV;
    private final Context IlO;
    private boolean MY;
    private int NV;
    private final Xfermode bWL;
    private final float[] cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private float f5370cl;
    private int ea;
    private final float[] es;
    private int hp;
    private Path kBB;
    private int lEW;
    private final Paint oeT;
    private int rp;
    private int tV;
    private final Path vAh;
    private int vCE;
    private RectF xF;
    private int zPa;

    public NiceImageView(Context context) {
        this(context, null);
    }

    public NiceImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NiceImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Cc = -1;
        this.Bc = -1;
        this.IlO = context;
        this.lEW = BS.MY(context, 10.0f);
        this.cL = new float[8];
        this.es = new float[8];
        this.AXM = new RectF();
        this.xF = new RectF();
        this.oeT = new Paint();
        this.vAh = new Path();
        if (Build.VERSION.SDK_INT <= 27) {
            this.bWL = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        } else {
            this.bWL = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            this.kBB = new Path();
        }
        EO();
        tV();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.ea = i;
        this.zPa = i2;
        IlO();
        MY();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.saveLayer(this.xF, null, 31);
        if (!this.EO) {
            int i = this.ea;
            int i2 = this.tV;
            int i3 = this.vCE;
            int i4 = this.zPa;
            canvas.scale((((i - (i2 * 2)) - (i3 * 2)) * 1.0f) / i, (((i4 - (i2 * 2)) - (i3 * 2)) * 1.0f) / i4, i / 2.0f, i4 / 2.0f);
        }
        super.onDraw(canvas);
        this.oeT.reset();
        this.vAh.reset();
        if (this.MY) {
            this.vAh.addCircle(this.ea / 2.0f, this.zPa / 2.0f, this.f5370cl, Path.Direction.CCW);
        } else {
            this.vAh.addRoundRect(this.xF, this.es, Path.Direction.CCW);
        }
        this.oeT.setAntiAlias(true);
        this.oeT.setStyle(Paint.Style.FILL);
        this.oeT.setXfermode(this.bWL);
        if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.vAh, this.oeT);
        } else {
            this.kBB.addRect(this.xF, Path.Direction.CCW);
            this.kBB.op(this.vAh, Path.Op.DIFFERENCE);
            canvas.drawPath(this.kBB, this.oeT);
        }
        this.oeT.setXfermode(null);
        int i5 = this.hp;
        if (i5 != 0) {
            this.oeT.setColor(i5);
            canvas.drawPath(this.vAh, this.oeT);
        }
        canvas.restore();
        IlO(canvas);
    }

    private void IlO(Canvas canvas) {
        if (this.MY) {
            int i = this.tV;
            if (i > 0) {
                IlO(canvas, i, this.Cc, this.f5370cl - (i / 2.0f));
            }
            int i2 = this.vCE;
            if (i2 > 0) {
                IlO(canvas, i2, this.Bc, (this.f5370cl - this.tV) - (i2 / 2.0f));
                return;
            }
            return;
        }
        int i3 = this.tV;
        if (i3 > 0) {
            IlO(canvas, i3, this.Cc, this.AXM, this.cL);
        }
    }

    private void IlO(Canvas canvas, int i, int i2, float f) {
        IlO(i, i2);
        this.vAh.addCircle(this.ea / 2.0f, this.zPa / 2.0f, f, Path.Direction.CCW);
        canvas.drawPath(this.vAh, this.oeT);
    }

    private void IlO(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        IlO(i, i2);
        this.vAh.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.vAh, this.oeT);
    }

    private void IlO(int i, int i2) {
        this.vAh.reset();
        this.oeT.setStrokeWidth(i);
        this.oeT.setColor(i2);
        this.oeT.setStyle(Paint.Style.STROKE);
    }

    private void IlO() {
        if (this.MY) {
            return;
        }
        RectF rectF = this.AXM;
        int i = this.tV;
        rectF.set(i / 2.0f, i / 2.0f, this.ea - (i / 2.0f), this.zPa - (i / 2.0f));
    }

    private void MY() {
        if (this.MY) {
            float fMin = Math.min(this.ea, this.zPa) / 2.0f;
            this.f5370cl = fMin;
            RectF rectF = this.xF;
            int i = this.ea;
            int i2 = this.zPa;
            rectF.set((i / 2.0f) - fMin, (i2 / 2.0f) - fMin, (i / 2.0f) + fMin, (i2 / 2.0f) + fMin);
            return;
        }
        this.xF.set(0.0f, 0.0f, this.ea, this.zPa);
        if (this.EO) {
            this.xF = this.AXM;
        }
    }

    private void EO() {
        if (this.MY) {
            return;
        }
        int i = 0;
        if (this.lEW <= 0) {
            float[] fArr = this.cL;
            int i2 = this.DmF;
            float f = i2;
            fArr[1] = f;
            fArr[0] = f;
            int i3 = this.NV;
            float f2 = i3;
            fArr[3] = f2;
            fArr[2] = f2;
            int i4 = this.rp;
            float f3 = i4;
            fArr[5] = f3;
            fArr[4] = f3;
            int i5 = this.EV;
            float f4 = i5;
            fArr[7] = f4;
            fArr[6] = f4;
            float[] fArr2 = this.es;
            int i6 = this.tV;
            float f5 = i2 - (i6 / 2.0f);
            fArr2[1] = f5;
            fArr2[0] = f5;
            float f6 = i3 - (i6 / 2.0f);
            fArr2[3] = f6;
            fArr2[2] = f6;
            float f7 = i4 - (i6 / 2.0f);
            fArr2[5] = f7;
            fArr2[4] = f7;
            float f8 = i5 - (i6 / 2.0f);
            fArr2[7] = f8;
            fArr2[6] = f8;
            return;
        }
        while (true) {
            float[] fArr3 = this.cL;
            if (i >= fArr3.length) {
                return;
            }
            int i7 = this.lEW;
            fArr3[i] = i7;
            this.es[i] = i7 - (this.tV / 2.0f);
            i++;
        }
    }

    private void IlO(boolean z) {
        if (z) {
            this.lEW = 0;
        }
        EO();
        IlO();
        invalidate();
    }

    private void tV() {
        if (this.MY) {
            return;
        }
        this.vCE = 0;
    }

    public void isCoverSrc(boolean z) {
        this.EO = z;
        MY();
        invalidate();
    }

    public void isCircle(boolean z) {
        this.MY = z;
        tV();
        MY();
        invalidate();
    }

    public void setBorderWidth(int i) {
        this.tV = BS.MY(this.IlO, i);
        IlO(false);
    }

    public void setBorderColor(int i) {
        this.Cc = i;
        invalidate();
    }

    public void setInnerBorderWidth(int i) {
        this.vCE = BS.MY(this.IlO, i);
        tV();
        invalidate();
    }

    public void setInnerBorderColor(int i) {
        this.Bc = i;
        invalidate();
    }

    public void setCornerRadius(int i) {
        this.lEW = BS.MY(this.IlO, i);
        IlO(false);
    }

    public void setCornerTopLeftRadius(int i) {
        this.DmF = BS.MY(this.IlO, i);
        IlO(true);
    }

    public void setCornerTopRightRadius(int i) {
        this.NV = BS.MY(this.IlO, i);
        IlO(true);
    }

    public void setCornerBottomLeftRadius(int i) {
        this.EV = BS.MY(this.IlO, i);
        IlO(true);
    }

    public void setCornerBottomRightRadius(int i) {
        this.rp = BS.MY(this.IlO, i);
        IlO(true);
    }

    public void setMaskColor(int i) {
        this.hp = i;
        invalidate();
    }
}
