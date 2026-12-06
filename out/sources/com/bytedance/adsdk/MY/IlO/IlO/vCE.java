package com.bytedance.adsdk.MY.IlO.IlO;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.MY.EO.MY.xF;
import com.bytedance.adsdk.MY.IlO.MY.IlO;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class vCE implements EV, hp, IlO.InterfaceC0210IlO {
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, PointF> Cc;
    private final com.bytedance.adsdk.MY.DmF EO;
    private final String MY;
    private boolean lEW;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, PointF> tV;
    private final com.bytedance.adsdk.MY.EO.MY.MY vCE;
    private final Path IlO = new Path();
    private final MY Bc = new MY();

    public vCE(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.EO.EO.IlO ilO, com.bytedance.adsdk.MY.EO.MY.MY my) {
        this.MY = my.IlO();
        this.EO = dmF;
        com.bytedance.adsdk.MY.IlO.MY.IlO<PointF, PointF> IlO = my.EO().IlO();
        this.tV = IlO;
        com.bytedance.adsdk.MY.IlO.MY.IlO<PointF, PointF> IlO2 = my.MY().IlO();
        this.Cc = IlO2;
        this.vCE = my;
        ilO.IlO(IlO);
        ilO.IlO(IlO2);
        IlO.IlO(this);
        IlO2.IlO(this);
    }

    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.InterfaceC0210IlO
    public void IlO() {
        MY();
    }

    private void MY() {
        this.lEW = false;
        this.EO.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.MY.IlO.IlO.EO
    public void IlO(List<EO> list, List<EO> list2) {
        for (int i = 0; i < list.size(); i++) {
            EO eo = list.get(i);
            if (eo instanceof oeT) {
                oeT oet = (oeT) eo;
                if (oet.MY() == xF.IlO.SIMULTANEOUSLY) {
                    this.Bc.IlO(oet);
                    oet.IlO(this);
                }
            }
        }
    }

    @Override // com.bytedance.adsdk.MY.IlO.IlO.hp
    public Path tV() {
        if (this.lEW) {
            return this.IlO;
        }
        this.IlO.reset();
        if (this.vCE.Cc()) {
            this.lEW = true;
            return this.IlO;
        }
        PointF pointFBc = this.tV.Bc();
        float f = pointFBc.x / 2.0f;
        float f2 = pointFBc.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.IlO.reset();
        if (this.vCE.tV()) {
            float f5 = -f2;
            this.IlO.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.IlO.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.IlO.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.IlO.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.IlO.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.IlO.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.IlO.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.IlO.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.IlO.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.IlO.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointFBc2 = this.Cc.Bc();
        this.IlO.offset(pointFBc2.x, pointFBc2.y);
        this.IlO.close();
        this.Bc.IlO(this.IlO);
        this.lEW = true;
        return this.IlO;
    }
}
