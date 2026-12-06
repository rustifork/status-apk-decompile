package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes9.dex */
public class es extends vCE {
    public MY IlO;

    public es(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vCE, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        return super.DmF();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc
    protected MY IlO(Bitmap bitmap) {
        IlO ilO = new IlO(bitmap, this.IlO);
        this.IlO = ilO;
        return ilO;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc
    protected GradientDrawable getDrawable() {
        MY my = new MY();
        this.IlO = my;
        return my;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc
    protected GradientDrawable IlO(GradientDrawable.Orientation orientation, int[] iArr) {
        MY my = new MY(orientation, iArr);
        this.IlO = my;
        return my;
    }
}
