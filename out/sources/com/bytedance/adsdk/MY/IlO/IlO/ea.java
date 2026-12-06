package com.bytedance.adsdk.MY.IlO.IlO;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.adsdk.MY.EO.MY.xF;
import com.bytedance.adsdk.MY.IlO.MY.IlO;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class ea implements EV, hp, IlO.InterfaceC0210IlO {
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, PointF> Bc;
    private final com.bytedance.adsdk.MY.DmF Cc;
    private final String EO;
    private boolean EV;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> lEW;
    private final boolean tV;
    private final com.bytedance.adsdk.MY.IlO.MY.IlO<?, PointF> vCE;
    private final Path IlO = new Path();
    private final RectF MY = new RectF();
    private final MY DmF = new MY();
    private com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> NV = null;

    public ea(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.EO.EO.IlO ilO, com.bytedance.adsdk.MY.EO.MY.EV ev) {
        this.EO = ev.IlO();
        this.tV = ev.Cc();
        this.Cc = dmF;
        com.bytedance.adsdk.MY.IlO.MY.IlO<PointF, PointF> IlO = ev.tV().IlO();
        this.vCE = IlO;
        com.bytedance.adsdk.MY.IlO.MY.IlO<PointF, PointF> IlO2 = ev.EO().IlO();
        this.Bc = IlO2;
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> IlO3 = ev.MY().IlO();
        this.lEW = IlO3;
        ilO.IlO(IlO);
        ilO.IlO(IlO2);
        ilO.IlO(IlO3);
        IlO.IlO(this);
        IlO2.IlO(this);
        IlO3.IlO(this);
    }

    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO.InterfaceC0210IlO
    public void IlO() {
        MY();
    }

    private void MY() {
        this.EV = false;
        this.Cc.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // com.bytedance.adsdk.MY.IlO.IlO.EO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void IlO(List<EO> list, List<EO> list2) {
        for (int i = 0; i < list.size(); i++) {
            EO eo = list.get(i);
            if (eo instanceof oeT) {
                oeT oet = (oeT) eo;
                if (oet.MY() == xF.IlO.SIMULTANEOUSLY) {
                    this.DmF.IlO(oet);
                    oet.IlO(this);
                } else if (eo instanceof cl) {
                    this.NV = ((cl) eo).MY();
                }
            }
        }
    }

    @Override // com.bytedance.adsdk.MY.IlO.IlO.hp
    public Path tV() {
        com.bytedance.adsdk.MY.IlO.MY.IlO<Float, Float> ilO;
        if (this.EV) {
            return this.IlO;
        }
        this.IlO.reset();
        if (this.tV) {
            this.EV = true;
            return this.IlO;
        }
        PointF pointFBc = this.Bc.Bc();
        float f = pointFBc.x / 2.0f;
        float f2 = pointFBc.y / 2.0f;
        com.bytedance.adsdk.MY.IlO.MY.IlO<?, Float> ilO2 = this.lEW;
        float fDmF = ilO2 == null ? 0.0f : ((com.bytedance.adsdk.MY.IlO.MY.tV) ilO2).DmF();
        if (fDmF == 0.0f && (ilO = this.NV) != null) {
            fDmF = Math.min(ilO.Bc().floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fDmF > fMin) {
            fDmF = fMin;
        }
        PointF pointFBc2 = this.vCE.Bc();
        this.IlO.moveTo(pointFBc2.x + f, (pointFBc2.y - f2) + fDmF);
        this.IlO.lineTo(pointFBc2.x + f, (pointFBc2.y + f2) - fDmF);
        if (fDmF > 0.0f) {
            float f3 = fDmF * 2.0f;
            this.MY.set((pointFBc2.x + f) - f3, (pointFBc2.y + f2) - f3, pointFBc2.x + f, pointFBc2.y + f2);
            this.IlO.arcTo(this.MY, 0.0f, 90.0f, false);
        }
        this.IlO.lineTo((pointFBc2.x - f) + fDmF, pointFBc2.y + f2);
        if (fDmF > 0.0f) {
            float f4 = fDmF * 2.0f;
            this.MY.set(pointFBc2.x - f, (pointFBc2.y + f2) - f4, (pointFBc2.x - f) + f4, pointFBc2.y + f2);
            this.IlO.arcTo(this.MY, 90.0f, 90.0f, false);
        }
        this.IlO.lineTo(pointFBc2.x - f, (pointFBc2.y - f2) + fDmF);
        if (fDmF > 0.0f) {
            float f5 = fDmF * 2.0f;
            this.MY.set(pointFBc2.x - f, pointFBc2.y - f2, (pointFBc2.x - f) + f5, (pointFBc2.y - f2) + f5);
            this.IlO.arcTo(this.MY, 180.0f, 90.0f, false);
        }
        this.IlO.lineTo((pointFBc2.x + f) - fDmF, pointFBc2.y - f2);
        if (fDmF > 0.0f) {
            float f6 = fDmF * 2.0f;
            this.MY.set((pointFBc2.x + f) - f6, pointFBc2.y - f2, pointFBc2.x + f, (pointFBc2.y - f2) + f6);
            this.IlO.arcTo(this.MY, 270.0f, 90.0f, false);
        }
        this.IlO.close();
        this.DmF.IlO(this.IlO);
        this.EV = true;
        return this.IlO;
    }
}
