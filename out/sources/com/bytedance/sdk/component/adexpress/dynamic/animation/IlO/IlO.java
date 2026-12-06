package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends tV {
    public IlO(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.IlO.tV
    List<ObjectAnimator> IlO() {
        float fCL = this.MY.cL() / 100.0f;
        float fEs = this.MY.es() / 100.0f;
        if ("reverse".equals(this.MY.zPa()) && this.MY.bWL() <= 0.0d) {
            fEs = fCL;
            fCL = fEs;
        }
        this.EO.setAlpha(fCL);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.EO, "alpha", fCL, fEs).setDuration((int) (this.MY.NV() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(IlO(duration));
        return arrayList;
    }
}
