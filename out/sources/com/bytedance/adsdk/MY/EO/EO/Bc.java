package com.bytedance.adsdk.MY.EO.EO;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.adsdk.MY.EO.MY.zPa;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
public class Bc extends IlO {
    private final com.bytedance.adsdk.MY.IlO.IlO.tV Bc;
    private final MY lEW;

    Bc(com.bytedance.adsdk.MY.DmF dmF, Cc cc, MY my, com.bytedance.adsdk.MY.Bc bc) {
        super(dmF, cc);
        this.lEW = my;
        com.bytedance.adsdk.MY.IlO.IlO.tV tVVar = new com.bytedance.adsdk.MY.IlO.IlO.tV(dmF, this, new zPa("__container", cc.bWL(), false), bc);
        this.Bc = tVVar;
        tVVar.IlO(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.bytedance.adsdk.MY.EO.EO.IlO
    public void MY(Canvas canvas, Matrix matrix, int i) {
        super.MY(canvas, matrix, i);
        this.Bc.IlO(canvas, matrix, i);
    }

    @Override // com.bytedance.adsdk.MY.EO.EO.IlO, com.bytedance.adsdk.MY.IlO.IlO.Cc
    public void IlO(RectF rectF, Matrix matrix, boolean z) {
        super.IlO(rectF, matrix, z);
        this.Bc.IlO(rectF, this.IlO, z);
    }

    @Override // com.bytedance.adsdk.MY.EO.EO.IlO
    public com.bytedance.adsdk.MY.EO.MY.IlO NV() {
        com.bytedance.adsdk.MY.EO.MY.IlO ilONV = super.NV();
        return ilONV != null ? ilONV : this.lEW.NV();
    }

    @Override // com.bytedance.adsdk.MY.EO.EO.IlO
    public com.bytedance.adsdk.MY.Cc.NV EV() {
        com.bytedance.adsdk.MY.Cc.NV nvEV = super.EV();
        return nvEV != null ? nvEV : this.lEW.EV();
    }
}
