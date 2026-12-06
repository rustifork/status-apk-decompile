package com.bytedance.adsdk.MY.IlO.IlO;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.MY.EO.MY.NV;
import com.bytedance.adsdk.MY.EO.MY.xF;
import com.bytedance.adsdk.MY.IlO.MY.IlO;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class bWL implements EV, hp, IlO.InterfaceC0210IlO {
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> Bc;
    private final boolean Cc;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> DmF;
    private final com.bytedance.adsdk.MY.DmF EO;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> EV;
    private final String MY;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> NV;
    private boolean ea;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> hp;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, PointF> lEW;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> rp;
    private final NV.IlO tV;
    private final boolean vCE;
    private final Path IlO = new Path();
    private final MY bWL = new MY();

    public bWL(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.EO.EO.IlO ilO, com.bytedance.adsdk.MY.EO.MY.NV nv) {
        this.EO = dmF;
        this.MY = nv.IlO();
        NV.IlO ilOMY = nv.MY();
        this.tV = ilOMY;
        this.Cc = nv.NV();
        this.vCE = nv.EV();
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO = nv.EO().IlO();
        this.Bc = IlO;
        com.bytedance.adsdk.MY.IlO.MY.IlO<PointF, PointF> IlO2 = nv.tV().IlO();
        this.lEW = IlO2;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO3 = nv.Cc().IlO();
        this.DmF = IlO3;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO4 = nv.Bc().IlO();
        this.EV = IlO4;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO5 = nv.DmF().IlO();
        this.hp = IlO5;
        if (ilOMY == NV.IlO.STAR) {
            this.NV = nv.vCE().IlO();
            this.rp = nv.lEW().IlO();
        } else {
            this.NV = null;
            this.rp = null;
        }
        ilO.IlO(IlO);
        ilO.IlO(IlO2);
        ilO.IlO(IlO3);
        ilO.IlO(IlO4);
        ilO.IlO(IlO5);
        if (ilOMY == NV.IlO.STAR) {
            ilO.IlO(this.NV);
            ilO.IlO(this.rp);
        }
        IlO.IlO(this);
        IlO2.IlO(this);
        IlO3.IlO(this);
        IlO4.IlO(this);
        IlO5.IlO(this);
        if (ilOMY == NV.IlO.STAR) {
            this.NV.IlO(this);
            this.rp.IlO(this);
        }
    }

    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.InterfaceC0210IlO
    public void IlO() {
        MY();
    }

    private void MY() {
        this.ea = false;
        this.EO.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.MY.IlO.IlO.EO
    public void IlO(List<EO> list, List<EO> list2) {
        for (int i = 0; i < list.size(); i++) {
            EO eo = list.get(i);
            if (eo instanceof oeT) {
                oeT oet = (oeT) eo;
                if (oet.MY() == xF.IlO.SIMULTANEOUSLY) {
                    this.bWL.IlO(oet);
                    oet.IlO(this);
                }
            }
        }
    }

    @Override // com.bytedance.adsdk.MY.IlO.IlO.hp
    public Path tV() {
        if (this.ea) {
            return this.IlO;
        }
        this.IlO.reset();
        if (this.Cc) {
            this.ea = true;
            return this.IlO;
        }
        int i = AnonymousClass1.IlO[this.tV.ordinal()];
        if (i == 1) {
            EO();
        } else if (i == 2) {
            Cc();
        }
        this.IlO.close();
        this.bWL.IlO(this.IlO);
        this.ea = true;
        return this.IlO;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.MY.IlO.IlO.bWL$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[NV.IlO.values().length];
            IlO = iArr;
            try {
                iArr[NV.IlO.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[NV.IlO.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void EO() {
        float f;
        float f2;
        int i;
        float fCos;
        float fSin;
        float f3;
        float f4;
        double d;
        float f5;
        int i2;
        float f6;
        double d2;
        float f7;
        float f8;
        double d3;
        float f9;
        float f10;
        float fFloatValue = this.Bc.Bc().floatValue();
        double radians = Math.toRadians((this.DmF == null ? 0.0d : r2.Bc().floatValue()) - 90.0d);
        double d4 = fFloatValue;
        float f11 = (float) (6.283185307179586d / d4);
        if (this.vCE) {
            f11 *= -1.0f;
        }
        float f12 = f11 / 2.0f;
        float f13 = fFloatValue - ((int) fFloatValue);
        int i3 = (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1));
        if (i3 != 0) {
            radians += (double) ((1.0f - f13) * f12);
        }
        float fFloatValue2 = this.EV.Bc().floatValue();
        float fFloatValue3 = this.NV.Bc().floatValue();
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> ilO = this.rp;
        float fFloatValue4 = ilO != null ? ilO.Bc().floatValue() / 100.0f : 0.0f;
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> ilO2 = this.hp;
        float fFloatValue5 = ilO2 != null ? ilO2.Bc().floatValue() / 100.0f : 0.0f;
        if (i3 != 0) {
            f5 = ((fFloatValue2 - fFloatValue3) * f13) + fFloatValue3;
            f2 = 0.0f;
            i = i3;
            double d5 = f5;
            f = 2.0f;
            float fCos2 = (float) (d5 * Math.cos(radians));
            fSin = (float) (d5 * Math.sin(radians));
            this.IlO.moveTo(fCos2, fSin);
            d = radians + ((double) ((f11 * f13) / 2.0f));
            f3 = f13;
            fCos = fCos2;
            f4 = f12;
        } else {
            f = 2.0f;
            f2 = 0.0f;
            i = i3;
            double d6 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d6);
            fSin = (float) (d6 * Math.sin(radians));
            this.IlO.moveTo(fCos, fSin);
            f3 = f13;
            f4 = f12;
            d = radians + ((double) f4);
            f5 = 0.0f;
        }
        double dCeil = Math.ceil(d4) * 2.0d;
        int i4 = 0;
        boolean z = false;
        double d7 = d;
        float f14 = fSin;
        float f15 = fCos;
        double d8 = d7;
        while (true) {
            double d9 = i4;
            if (d9 < dCeil) {
                float f16 = z ? fFloatValue2 : fFloatValue3;
                if (f5 == f2 || d9 != dCeil - 2.0d) {
                    i2 = i4;
                    f6 = f4;
                } else {
                    i2 = i4;
                    f6 = (f11 * f3) / f;
                }
                if (f5 == f2 || d9 != dCeil - 1.0d) {
                    d2 = d9;
                    f7 = f16;
                } else {
                    d2 = d9;
                    f7 = f5;
                }
                double d10 = f7;
                float fCos3 = (float) (d10 * Math.cos(d8));
                float f17 = f11;
                float fSin2 = (float) (d10 * Math.sin(d8));
                if (fFloatValue4 == f2 && fFloatValue5 == f2) {
                    this.IlO.lineTo(fCos3, fSin2);
                    f10 = fCos3;
                    f9 = fSin2;
                    f8 = f4;
                    d3 = d8;
                } else {
                    f8 = f4;
                    d3 = d8;
                    double dAtan2 = (float) (Math.atan2(f14, f15) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan2);
                    float fSin3 = (float) Math.sin(dAtan2);
                    float f18 = f15;
                    float f19 = f14;
                    f9 = fSin2;
                    double dAtan22 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                    float fCos5 = (float) Math.cos(dAtan22);
                    float fSin4 = (float) Math.sin(dAtan22);
                    float f20 = z ? fFloatValue4 : fFloatValue5;
                    float f21 = z ? fFloatValue5 : fFloatValue4;
                    float f22 = (z ? fFloatValue3 : fFloatValue2) * f20 * 0.47829f;
                    float f23 = fCos4 * f22;
                    float f24 = f22 * fSin3;
                    float f25 = (z ? fFloatValue2 : fFloatValue3) * f21 * 0.47829f;
                    float f26 = fCos5 * f25;
                    float f27 = f25 * fSin4;
                    if (i != 0) {
                        if (i2 == 0) {
                            f23 *= f3;
                            f24 *= f3;
                        } else if (d2 == dCeil - 1.0d) {
                            f26 *= f3;
                            f27 *= f3;
                        }
                    }
                    f10 = fCos3;
                    this.IlO.cubicTo(f18 - f23, f19 - f24, fCos3 + f26, f9 + f27, f10, f9);
                }
                d8 = d3 + ((double) f6);
                z = !z;
                i4 = i2 + 1;
                f4 = f8;
                f15 = f10;
                f14 = f9;
                f11 = f17;
            } else {
                PointF pointFBc = this.lEW.Bc();
                this.IlO.offset(pointFBc.x, pointFBc.y);
                this.IlO.close();
                return;
            }
        }
    }

    private void Cc() {
        double d;
        int iFloor = (int) Math.floor(this.Bc.Bc().floatValue());
        double radians = Math.toRadians((this.DmF == null ? 0.0d : r2.Bc().floatValue()) - 90.0d);
        double d2 = iFloor;
        float fFloatValue = this.hp.Bc().floatValue() / 100.0f;
        float fFloatValue2 = this.EV.Bc().floatValue();
        double d3 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d3);
        float fSin = (float) (Math.sin(radians) * d3);
        this.IlO.moveTo(fCos, fSin);
        double d4 = (float) (6.283185307179586d / d2);
        double d5 = radians + d4;
        double dCeil = Math.ceil(d2);
        int i = 0;
        while (i < dCeil) {
            float fCos2 = (float) (Math.cos(d5) * d3);
            int i2 = i;
            double d6 = d5;
            float fSin2 = (float) (d3 * Math.sin(d5));
            if (fFloatValue != 0.0f) {
                d = dCeil;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f = fFloatValue2 * fFloatValue * 0.25f;
                this.IlO.cubicTo(fCos - (f * fCos3), fSin - (f * fSin3), fCos2 + (((float) Math.cos(dAtan22)) * f), fSin2 + (f * ((float) Math.sin(dAtan22))), fCos2, fSin2);
                fCos = fCos2;
                fSin = fSin2;
            } else {
                fSin = fSin2;
                d = dCeil;
                fCos = fCos2;
                this.IlO.lineTo(fCos, fSin);
            }
            d5 = d6 + d4;
            i = i2 + 1;
            dCeil = d;
        }
        PointF pointFBc = this.lEW.Bc();
        this.IlO.offset(pointFBc.x, pointFBc.y);
        this.IlO.close();
    }
}
