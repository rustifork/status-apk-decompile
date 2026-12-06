package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class vCE extends tV {
    public vCE(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.IlO.tV
    List<ObjectAnimator> IlO() {
        float f = this.EO.getLayoutParams().width;
        this.EO.setTranslationX(f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.EO, "translationX", f, 0.0f).setDuration((int) (this.MY.NV() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.EO, "alpha", 0.0f, 1.0f).setDuration((int) (this.MY.NV() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(IlO(duration));
        arrayList.add(IlO(duration2));
        return arrayList;
    }
}
