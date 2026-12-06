package com.bytedance.adsdk.MY.IlO.MY;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
public class bWL extends IlO<PointF, PointF> {
    private final PointF Bc;
    protected com.bytedance.adsdk.MY.Bc.MY<Float> Cc;
    private final IlO<Float, Float> DmF;
    private final IlO<Float, Float> lEW;
    protected com.bytedance.adsdk.MY.Bc.MY<Float> tV;
    private final PointF vCE;

    public bWL(IlO<Float, Float> ilO, IlO<Float, Float> ilO2) {
        super(Collections.emptyList());
        this.vCE = new PointF();
        this.Bc = new PointF();
        this.lEW = ilO;
        this.DmF = ilO2;
        IlO(lEW());
    }

    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO
    public void IlO(float f) {
        this.lEW.IlO(f);
        this.DmF.IlO(f);
        this.vCE.set(this.lEW.Bc().floatValue(), this.DmF.Bc().floatValue());
        for (int i = 0; i < this.IlO.size(); i++) {
            this.IlO.get(i).IlO();
        }
    }

    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO
    /* JADX INFO: renamed from: DmF, reason: merged with bridge method [inline-methods] */
    public PointF Bc() {
        return IlO(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO
    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public PointF IlO(com.bytedance.adsdk.MY.Bc.IlO<PointF> ilO, float f) {
        com.bytedance.adsdk.MY.Bc.IlO<Float> ilOEO;
        com.bytedance.adsdk.MY.Bc.IlO<Float> ilOEO2;
        if (this.tV != null && (ilOEO2 = this.lEW.EO()) != null) {
            this.lEW.Cc();
            Float f2 = ilOEO2.Bc;
            if (f2 == null) {
                throw null;
            }
            f2.floatValue();
            throw null;
        }
        if (this.Cc != null && (ilOEO = this.DmF.EO()) != null) {
            this.DmF.Cc();
            Float f3 = ilOEO.Bc;
            if (f3 == null) {
                throw null;
            }
            f3.floatValue();
            throw null;
        }
        this.Bc.set(this.vCE.x, 0.0f);
        PointF pointF = this.Bc;
        pointF.set(pointF.x, this.vCE.y);
        return this.Bc;
    }
}
