package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class lEW extends tV {
    public lEW(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.IlO.tV
    List<ObjectAnimator> IlO() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.EO, "rippleValue", 0.0f, 1.0f).setDuration((int) (this.MY.NV() * 1000.0d));
        ((ViewGroup) this.EO.getParent()).setClipChildren(false);
        ((ViewGroup) this.EO.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) this.EO.getParent().getParent().getParent()).setClipChildren(false);
        this.EO.setTag(2097610712, this.MY.lEW());
        ArrayList arrayList = new ArrayList();
        arrayList.add(IlO(duration));
        return arrayList;
    }
}
