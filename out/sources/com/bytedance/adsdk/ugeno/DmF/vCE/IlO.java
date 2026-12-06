package com.bytedance.adsdk.ugeno.DmF.vCE;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.IlO.Cc;
import com.bytedance.adsdk.ugeno.IlO.vCE;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.tV;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends TextView implements Cc, IAnimation {
    private vCE EO;
    private tV IlO;
    private float MY;

    public IlO(Context context) {
        super(context);
        this.EO = new vCE(this);
    }

    public void IlO(tV tVVar) {
        this.IlO = tVVar;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        tV tVVar = this.IlO;
        if (tVVar != null) {
            int[] iArrIlO = tVVar.IlO(i, i2);
            super.onMeasure(iArrIlO[0], iArrIlO[1]);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tV tVVar = this.IlO;
        if (tVVar != null) {
            tVVar.IlO(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.MY;
    }

    public void setShine(float f) {
        vCE vce = this.EO;
        if (vce != null) {
            vce.EO(f);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc
    public float getShine() {
        return this.EO.getShine();
    }

    public void setStretch(float f) {
        vCE vce = this.EO;
        if (vce != null) {
            vce.tV(f);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc
    public float getStretch() {
        return this.EO.getStretch();
    }

    public void setRubIn(float f) {
        vCE vce = this.EO;
        if (vce != null) {
            vce.Cc(f);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc
    public float getRubIn() {
        return this.EO.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float f) {
        this.MY = f;
        vCE vce = this.EO;
        if (vce != null) {
            vce.MY(f);
        }
        postInvalidate();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        tV tVVar = this.IlO;
        if (tVVar != null) {
            tVVar.IlO(canvas, this);
            this.IlO.IlO(canvas);
        }
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        tV tVVar = this.IlO;
        if (tVVar != null) {
            tVVar.MY(canvas);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        tV tVVar = this.IlO;
        if (tVVar != null) {
            tVVar.MY(i, i2, i3, i3);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        tV tVVar = this.IlO;
        if (tVVar != null) {
            tVVar.Bc();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tV tVVar = this.IlO;
        if (tVVar != null) {
            tVVar.lEW();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void setBorderRadius(float f) {
        vCE vce = this.EO;
        if (vce != null) {
            vce.IlO(f);
        }
    }

    public float getBorderRadius() {
        return this.EO.IlO();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.EO.IlO(i);
    }
}
