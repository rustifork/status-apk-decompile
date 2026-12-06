package com.bytedance.adsdk.MY.IlO.IlO;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.bytedance.adsdk.MY.EO.MY.xF;
import com.bytedance.adsdk.MY.IlO.MY.IlO;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public abstract class IlO implements Cc, EV, IlO.InterfaceC0210IlO {
    float EO;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> EV;
    protected final com.bytedance.adsdk.MY.EO.EO.IlO IlO;
    final Paint MY;
    private final float[] NV;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> bWL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private com.bytedance.adsdk.MY.IlO.MY.EO f5329cl;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<ColorFilter, ColorFilter> ea;
    private final List<com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float>> hp;
    private final com.bytedance.adsdk.MY.DmF lEW;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Integer> rp;
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> zPa;
    private final PathMeasure tV = new PathMeasure();
    private final Path Cc = new Path();
    private final Path vCE = new Path();
    private final RectF Bc = new RectF();
    private final List<C0209IlO> DmF = new ArrayList();

    IlO(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.EO.EO.IlO ilO, Paint.Cap cap, Paint.Join join, float f, com.bytedance.adsdk.MY.EO.IlO.tV tVVar, com.bytedance.adsdk.MY.EO.IlO.MY my, List<com.bytedance.adsdk.MY.EO.IlO.MY> list, com.bytedance.adsdk.MY.EO.IlO.MY my2) {
        com.bytedance.adsdk.MY.IlO.IlO ilO2 = new com.bytedance.adsdk.MY.IlO.IlO(1);
        this.MY = ilO2;
        this.EO = 0.0f;
        this.lEW = dmF;
        this.IlO = ilO;
        ilO2.setStyle(Paint.Style.STROKE);
        ilO2.setStrokeCap(cap);
        ilO2.setStrokeJoin(join);
        ilO2.setStrokeMiter(f);
        this.rp = tVVar.IlO();
        this.EV = my.IlO();
        if (my2 == null) {
            this.bWL = null;
        } else {
            this.bWL = my2.IlO();
        }
        this.hp = new ArrayList(list.size());
        this.NV = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.hp.add(list.get(i).IlO());
        }
        ilO.IlO(this.rp);
        ilO.IlO(this.EV);
        for (int i2 = 0; i2 < this.hp.size(); i2++) {
            ilO.IlO(this.hp.get(i2));
        }
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> ilO3 = this.bWL;
        if (ilO3 != null) {
            ilO.IlO(ilO3);
        }
        this.rp.IlO(this);
        this.EV.IlO(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.hp.get(i3).IlO(this);
        }
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> ilO4 = this.bWL;
        if (ilO4 != null) {
            ilO4.IlO(this);
        }
        if (ilO.NV() != null) {
            com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO = ilO.NV().IlO().IlO();
            this.zPa = IlO;
            IlO.IlO(this);
            ilO.IlO(this.zPa);
        }
        if (ilO.EV() != null) {
            this.f5329cl = new com.bytedance.adsdk.MY.IlO.MY.EO(this, ilO, ilO.EV());
        }
    }

    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.InterfaceC0210IlO
    public void IlO() {
        this.lEW.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // com.bytedance.adsdk.MY.IlO.IlO.EO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void IlO(List<EO> list, List<EO> list2) {
        oeT oet = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            EO eo = list.get(size);
            if (eo instanceof oeT) {
                oeT oet2 = (oeT) eo;
                if (oet2.MY() == xF.IlO.INDIVIDUALLY) {
                    oet = oet2;
                }
            }
        }
        if (oet != null) {
            oet.IlO(this);
        }
        C0209IlO c0209IlO = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            EO eo2 = list2.get(size2);
            if (eo2 instanceof oeT) {
                oeT oet3 = (oeT) eo2;
                if (oet3.MY() == xF.IlO.INDIVIDUALLY) {
                    if (c0209IlO != null) {
                        this.DmF.add(c0209IlO);
                    }
                    c0209IlO = new C0209IlO(oet3);
                    oet3.IlO(this);
                } else if (eo2 instanceof hp) {
                    if (c0209IlO == null) {
                        c0209IlO = new C0209IlO(oet);
                    }
                    c0209IlO.IlO.add((hp) eo2);
                }
            }
        }
        if (c0209IlO != null) {
            this.DmF.add(c0209IlO);
        }
    }

    @Override // com.bytedance.adsdk.MY.IlO.IlO.Cc
    public void IlO(Canvas canvas, Matrix matrix, int i) {
        com.bytedance.adsdk.MY.Cc.IlO("StrokeContent#draw");
        if (com.bytedance.adsdk.MY.vCE.vCE.MY(matrix)) {
            com.bytedance.adsdk.MY.Cc.MY("StrokeContent#draw");
            return;
        }
        this.MY.setAlpha(com.bytedance.adsdk.MY.vCE.Cc.IlO((int) ((((i / 255.0f) * ((com.bytedance.adsdk.MY.IlO.MY.vCE) this.rp).DmF()) / 100.0f) * 255.0f), 0, 255));
        this.MY.setStrokeWidth(((com.bytedance.adsdk.MY.IlO.MY.tV) this.EV).DmF() * com.bytedance.adsdk.MY.vCE.vCE.IlO(matrix));
        if (this.MY.getStrokeWidth() <= 0.0f) {
            com.bytedance.adsdk.MY.Cc.MY("StrokeContent#draw");
            return;
        }
        IlO(matrix);
        com.bytedance.adsdk.MY.IlO.MY.IlO<ColorFilter, ColorFilter> ilO = this.ea;
        if (ilO != null) {
            this.MY.setColorFilter(ilO.Bc());
        }
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO2 = this.zPa;
        if (ilO2 != null) {
            float fFloatValue = ilO2.Bc().floatValue();
            if (fFloatValue == 0.0f) {
                this.MY.setMaskFilter(null);
            } else if (fFloatValue != this.EO) {
                this.MY.setMaskFilter(this.IlO.MY(fFloatValue));
            }
            this.EO = fFloatValue;
        }
        com.bytedance.adsdk.MY.IlO.MY.EO eo = this.f5329cl;
        if (eo != null) {
            eo.IlO(this.MY);
        }
        for (int i2 = 0; i2 < this.DmF.size(); i2++) {
            C0209IlO c0209IlO = this.DmF.get(i2);
            if (c0209IlO.MY != null) {
                IlO(canvas, c0209IlO, matrix);
            } else {
                com.bytedance.adsdk.MY.Cc.IlO("StrokeContent#buildPath");
                this.Cc.reset();
                for (int size = c0209IlO.IlO.size() - 1; size >= 0; size--) {
                    this.Cc.addPath(((hp) c0209IlO.IlO.get(size)).tV(), matrix);
                }
                com.bytedance.adsdk.MY.Cc.MY("StrokeContent#buildPath");
                com.bytedance.adsdk.MY.Cc.IlO("StrokeContent#drawPath");
                canvas.drawPath(this.Cc, this.MY);
                com.bytedance.adsdk.MY.Cc.MY("StrokeContent#drawPath");
            }
        }
        com.bytedance.adsdk.MY.Cc.MY("StrokeContent#draw");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void IlO(Canvas canvas, C0209IlO c0209IlO, Matrix matrix) {
        float f;
        float fMin;
        com.bytedance.adsdk.MY.Cc.IlO("StrokeContent#applyTrimPath");
        if (c0209IlO.MY == null) {
            com.bytedance.adsdk.MY.Cc.MY("StrokeContent#applyTrimPath");
            return;
        }
        this.Cc.reset();
        for (int size = c0209IlO.IlO.size() - 1; size >= 0; size--) {
            this.Cc.addPath(((hp) c0209IlO.IlO.get(size)).tV(), matrix);
        }
        float fFloatValue = c0209IlO.MY.EO().Bc().floatValue() / 100.0f;
        float fFloatValue2 = c0209IlO.MY.tV().Bc().floatValue() / 100.0f;
        float fFloatValue3 = c0209IlO.MY.Cc().Bc().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.Cc, this.MY);
            com.bytedance.adsdk.MY.Cc.MY("StrokeContent#applyTrimPath");
            return;
        }
        this.tV.setPath(this.Cc, false);
        float length = this.tV.getLength();
        while (this.tV.nextContour()) {
            length += this.tV.getLength();
        }
        float f2 = fFloatValue3 * length;
        float f3 = (fFloatValue * length) + f2;
        float fMin2 = Math.min((fFloatValue2 * length) + f2, (f3 + length) - 1.0f);
        float f4 = 0.0f;
        for (int size2 = c0209IlO.IlO.size() - 1; size2 >= 0; size2--) {
            this.vCE.set(((hp) c0209IlO.IlO.get(size2)).tV());
            this.vCE.transform(matrix);
            this.tV.setPath(this.vCE, false);
            float length2 = this.tV.getLength();
            if (fMin2 > length) {
                float f5 = fMin2 - length;
                if (f5 >= f4 + length2 || f4 >= f5) {
                    float f6 = f4 + length2;
                    if (f6 >= f3 && f4 <= fMin2) {
                        if (f6 > fMin2 || f3 >= f4) {
                            f = f3 < f4 ? 0.0f : (f3 - f4) / length2;
                            fMin = fMin2 > f6 ? 1.0f : (fMin2 - f4) / length2;
                        } else {
                            canvas.drawPath(this.vCE, this.MY);
                        }
                    }
                } else {
                    f = f3 > length ? (f3 - length) / length2 : 0.0f;
                    fMin = Math.min(f5 / length2, 1.0f);
                }
                com.bytedance.adsdk.MY.vCE.vCE.IlO(this.vCE, f, fMin, 0.0f);
                canvas.drawPath(this.vCE, this.MY);
            }
            f4 += length2;
        }
        com.bytedance.adsdk.MY.Cc.MY("StrokeContent#applyTrimPath");
    }

    @Override // com.bytedance.adsdk.MY.IlO.IlO.Cc
    public void IlO(RectF rectF, Matrix matrix, boolean z) {
        com.bytedance.adsdk.MY.Cc.IlO("StrokeContent#getBounds");
        this.Cc.reset();
        for (int i = 0; i < this.DmF.size(); i++) {
            C0209IlO c0209IlO = this.DmF.get(i);
            for (int i2 = 0; i2 < c0209IlO.IlO.size(); i2++) {
                this.Cc.addPath(((hp) c0209IlO.IlO.get(i2)).tV(), matrix);
            }
        }
        this.Cc.computeBounds(this.Bc, false);
        float fDmF = ((com.bytedance.adsdk.MY.IlO.MY.tV) this.EV).DmF();
        RectF rectF2 = this.Bc;
        float f = fDmF / 2.0f;
        rectF2.set(rectF2.left - f, this.Bc.top - f, this.Bc.right + f, this.Bc.bottom + f);
        rectF.set(this.Bc);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        com.bytedance.adsdk.MY.Cc.MY("StrokeContent#getBounds");
    }

    private void IlO(Matrix matrix) {
        com.bytedance.adsdk.MY.Cc.IlO("StrokeContent#applyDashPattern");
        if (this.hp.isEmpty()) {
            com.bytedance.adsdk.MY.Cc.MY("StrokeContent#applyDashPattern");
            return;
        }
        float fIlO = com.bytedance.adsdk.MY.vCE.vCE.IlO(matrix);
        for (int i = 0; i < this.hp.size(); i++) {
            this.NV[i] = this.hp.get(i).Bc().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.NV;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.NV;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.NV;
            fArr3[i] = fArr3[i] * fIlO;
        }
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> ilO = this.bWL;
        this.MY.setPathEffect(new DashPathEffect(this.NV, ilO == null ? 0.0f : fIlO * ilO.Bc().floatValue()));
        com.bytedance.adsdk.MY.Cc.MY("StrokeContent#applyDashPattern");
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.MY.IlO.IlO.IlO$IlO, reason: collision with other inner class name */
    private static final class C0209IlO {
        private final List<hp> IlO;
        private final oeT MY;

        private C0209IlO(oeT oet) {
            this.IlO = new ArrayList();
            this.MY = oet;
        }
    }
}
