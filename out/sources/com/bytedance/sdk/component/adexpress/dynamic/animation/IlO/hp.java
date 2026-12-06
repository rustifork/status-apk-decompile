package com.bytedance.sdk.component.adexpress.dynamic.animation.IlO;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class hp extends tV {
    public hp(View view, com.bytedance.sdk.component.adexpress.dynamic.tV.IlO ilO) {
        super(view, ilO);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.IlO.tV
    List<ObjectAnimator> IlO() {
        if ((this.EO instanceof ImageView) && (this.EO.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.EV)) {
            this.EO = (View) this.EO.getParent();
            ((ViewGroup) this.EO).setClipChildren(true);
            ((ViewGroup) this.EO.getParent()).setClipChildren(true);
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.EO, "stretchValue", 0.0f, 1.0f).setDuration((int) (this.MY.NV() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(IlO(duration));
        return arrayList;
    }
}
