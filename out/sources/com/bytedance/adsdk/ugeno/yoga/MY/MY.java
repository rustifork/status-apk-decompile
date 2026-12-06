package com.bytedance.adsdk.ugeno.yoga.MY;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.yoga.Bc;
import com.bytedance.adsdk.ugeno.yoga.EV;
import com.bytedance.adsdk.ugeno.yoga.MY.EO;
import com.bytedance.adsdk.ugeno.yoga.NV;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends ViewGroup {
    public NV getYogaNode() {
        throw null;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof MY) {
            throw null;
        }
        NV nvIlO = EV.IlO();
        EO.IlO(new EO.IlO(layoutParams), nvIlO, view);
        nvIlO.IlO(view);
        nvIlO.IlO((Bc) new EO.MY());
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        throw new RuntimeException("Attempting to layout a VirtualYogaLayout");
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new EO.IlO(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new EO.IlO(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof EO.IlO;
    }
}
