package com.bytedance.adsdk.MY.IlO.MY;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class EV extends Bc<PointF> {
    private final PointF tV;

    public EV(List<com.bytedance.adsdk.MY.Bc.IlO<PointF>> list) {
        super(list);
        this.tV = new PointF();
    }

    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO
    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public PointF IlO(com.bytedance.adsdk.MY.Bc.IlO<PointF> ilO, float f) {
        return IlO(ilO, f, f, f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.adsdk.MY.IlO.MY.IlO
    /* JADX INFO: renamed from: MY, reason: merged with bridge method [inline-methods] */
    public PointF IlO(com.bytedance.adsdk.MY.Bc.IlO<PointF> ilO, float f, float f2, float f3) {
        if (ilO.IlO == null || ilO.MY == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = ilO.IlO;
        PointF pointF2 = ilO.MY;
        if (this.EO != null) {
            ilO.Bc.floatValue();
            tV();
            lEW();
            throw null;
        }
        this.tV.set(pointF.x + (f2 * (pointF2.x - pointF.x)), pointF.y + (f3 * (pointF2.y - pointF.y)));
        return this.tV;
    }
}
