package com.bytedance.adsdk.ugeno.yoga.MY;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.IlO.Cc;
import com.bytedance.adsdk.ugeno.IlO.vCE;
import com.bytedance.adsdk.ugeno.tV;
import com.bytedance.adsdk.ugeno.yoga.Bc;
import com.bytedance.adsdk.ugeno.yoga.DmF;
import com.bytedance.adsdk.ugeno.yoga.EV;
import com.bytedance.adsdk.ugeno.yoga.NV;
import com.bytedance.adsdk.ugeno.yoga.bWL;
import com.bytedance.adsdk.ugeno.yoga.hp;
import com.bytedance.adsdk.ugeno.yoga.lEW;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends ViewGroup implements Cc, com.bytedance.adsdk.ugeno.MY.MY {
    private tV EO;
    private final Map<View, NV> IlO;
    private final NV MY;
    private vCE tV;

    public EO(Context context) {
        this(context, null, 0);
    }

    public EO(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.tV = new vCE(this);
        NV nvIlO = EV.IlO();
        this.MY = nvIlO;
        this.IlO = new HashMap();
        nvIlO.IlO(this);
        nvIlO.IlO((Bc) new MY());
        IlO((IlO) generateDefaultLayoutParams(), nvIlO, this);
    }

    public NV getYogaNode() {
        return this.MY;
    }

    public NV IlO(View view) {
        return this.IlO.get(view);
    }

    @Override // com.bytedance.adsdk.ugeno.MY.MY
    public void IlO(int i) {
        NV nv = this.MY;
        if (nv != null) {
            IlO(nv, i);
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.MY.MY
    public void MY(int i) {
        NV nv = this.MY;
        if (nv != null) {
            MY(nv, i);
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.MY.MY
    public void IlO(View view, int i) {
        NV nvIlO;
        if (view == null || (nvIlO = IlO(view)) == null) {
            return;
        }
        IlO(nvIlO, i);
        view.requestLayout();
    }

    @Override // com.bytedance.adsdk.ugeno.MY.MY
    public void MY(View view, int i) {
        NV nvIlO;
        if (view == null || (nvIlO = IlO(view)) == null) {
            return;
        }
        MY(nvIlO, i);
        view.requestLayout();
    }

    private void IlO(NV nv, int i) {
        if (i == -1) {
            nv.Cc(100.0f);
        } else if (i == -2) {
            nv.tV();
        } else {
            nv.tV(i);
        }
    }

    private void MY(NV nv, int i) {
        if (i == -1) {
            nv.Bc(100.0f);
        } else if (i == -2) {
            nv.Cc();
        } else {
            nv.vCE(i);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.MY.MY
    public void EO(View view, int i) {
        tV(view, i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        NV nvIlO;
        this.MY.IlO((Bc) null);
        if (view instanceof com.bytedance.adsdk.ugeno.yoga.MY.MY) {
            throw null;
        }
        super.addView(view, i, layoutParams);
        if (this.IlO.containsKey(view)) {
            return;
        }
        if (view instanceof EO) {
            nvIlO = ((EO) view).getYogaNode();
        } else {
            if (this.IlO.containsKey(view)) {
                nvIlO = this.IlO.get(view);
            } else {
                nvIlO = EV.IlO();
            }
            nvIlO.IlO(view);
            nvIlO.IlO((Bc) new MY());
        }
        IlO((IlO) view.getLayoutParams(), nvIlO, view);
        this.IlO.put(view, nvIlO);
        if (view.getVisibility() == 8) {
            view.setTag(151060224, Integer.valueOf(this.MY.IlO()));
        } else {
            NV nv = this.MY;
            nv.IlO(nvIlO, nv.IlO());
        }
    }

    public void tV(View view, int i) {
        int iIlO;
        view.setVisibility(i);
        try {
            NV nv = this.IlO.get(view);
            Object tag = view.getTag(151060224);
            if (i != 0) {
                if (i != 8 || (iIlO = this.MY.IlO(nv)) == -1) {
                    return;
                }
                this.MY.MY(iIlO);
                view.setTag(151060224, Integer.valueOf(iIlO));
                IlO(this.MY);
                return;
            }
            if (tag == null || this.MY.IlO(nv) != -1) {
                return;
            }
            int iIntValue = ((Integer) tag).intValue();
            if (iIntValue < this.MY.IlO()) {
                this.MY.IlO(this.IlO.get(view), iIntValue);
            } else {
                this.MY.IlO(this.IlO.get(view), this.MY.IlO());
            }
            IlO(this.MY);
        } catch (Throwable unused) {
        }
    }

    private void IlO(NV nv) {
        if (nv.MY() != null) {
            IlO(nv.MY());
        } else {
            nv.IlO(Float.NaN, Float.NaN);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        IlO(view, false);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        IlO(getChildAt(i), false);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        IlO(view, true);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            IlO(getChildAt(i3), false);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            IlO(getChildAt(i3), true);
        }
        super.removeViewsInLayout(i, i2);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            IlO(getChildAt(i), false);
        }
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            IlO(getChildAt(i), true);
        }
        super.removeAllViewsInLayout();
    }

    private void IlO(View view, boolean z) {
        NV nv = this.IlO.get(view);
        if (nv == null) {
            return;
        }
        NV nvMY = nv.MY();
        int i = 0;
        while (true) {
            if (i >= nvMY.IlO()) {
                break;
            }
            if (nvMY.IlO(i).equals(nv)) {
                nvMY.MY(i);
                break;
            }
            i++;
        }
        nv.IlO((Object) null);
        this.IlO.remove(view);
        if (z) {
            this.MY.IlO(Float.NaN, Float.NaN);
        }
    }

    private void IlO(NV nv, float f, float f2) {
        View view = (View) nv.NV();
        if (view != null && view != this) {
            if (view.getVisibility() == 8) {
                return;
            }
            int iRound = Math.round(nv.vCE() + f);
            int iRound2 = Math.round(nv.Bc() + f2);
            view.measure(View.MeasureSpec.makeMeasureSpec(Math.round(nv.lEW()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(nv.DmF()), 1073741824));
            view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
        }
        int iIlO = nv.IlO();
        for (int i = 0; i < iIlO; i++) {
            if (equals(view)) {
                IlO(nv.IlO(i), f, f2);
            } else if (!(view instanceof EO)) {
                IlO(nv.IlO(i), nv.vCE() + f, nv.Bc() + f2);
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        tV tVVar = this.EO;
        if (tVVar != null) {
            tVVar.IlO(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        tV tVVar = this.EO;
        if (tVVar != null) {
            tVVar.MY(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tV tVVar = this.EO;
        if (tVVar != null) {
            tVVar.vCE();
        }
        if (!(getParent() instanceof EO)) {
            IlO(View.MeasureSpec.makeMeasureSpec(i3 - i, 1073741824), View.MeasureSpec.makeMeasureSpec(i4 - i2, 1073741824));
        }
        IlO(this.MY, 0.0f, 0.0f);
        tV tVVar2 = this.EO;
        if (tVVar2 != null) {
            tVVar2.IlO(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (!(getParent() instanceof EO)) {
            IlO(i, i2);
        }
        tV tVVar = this.EO;
        if (tVVar != null) {
            int[] iArrIlO = tVVar.IlO(i, i2);
            setMeasuredDimension(iArrIlO[0], iArrIlO[1]);
        } else {
            setMeasuredDimension(Math.round(this.MY.lEW()), Math.round(this.MY.DmF()));
        }
        tV tVVar2 = this.EO;
        if (tVVar2 != null) {
            tVVar2.Cc();
        }
    }

    private void IlO(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == 1073741824) {
            this.MY.vCE(size2);
        }
        if (mode == 1073741824) {
            this.MY.tV(size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            this.MY.EV(size2);
        }
        if (mode == Integer.MIN_VALUE) {
            this.MY.NV(size);
        }
        this.MY.IlO(Float.NaN, Float.NaN);
    }

    protected static void IlO(IlO ilO, NV nv, View view) {
        if (view.getResources().getConfiguration().getLayoutDirection() == 1) {
            nv.IlO(com.bytedance.adsdk.ugeno.yoga.EO.RTL);
        }
        Drawable background = view.getBackground();
        if (background != null) {
            if (background.getPadding(new Rect())) {
                nv.MY(com.bytedance.adsdk.ugeno.yoga.tV.LEFT, r0.left);
                nv.MY(com.bytedance.adsdk.ugeno.yoga.tV.TOP, r0.top);
                nv.MY(com.bytedance.adsdk.ugeno.yoga.tV.RIGHT, r0.right);
                nv.MY(com.bytedance.adsdk.ugeno.yoga.tV.BOTTOM, r0.bottom);
            }
        }
        for (int i = 0; i < ilO.IlO.size(); i++) {
            int iKeyAt = ilO.IlO.keyAt(i);
            float fFloatValue = ilO.IlO.valueAt(i).floatValue();
            if (iKeyAt == 4) {
                nv.EO(com.bytedance.adsdk.ugeno.yoga.IlO.IlO(Math.round(fFloatValue)));
            } else if (iKeyAt == 0) {
                nv.IlO(com.bytedance.adsdk.ugeno.yoga.IlO.IlO(Math.round(fFloatValue)));
            } else if (iKeyAt == 9) {
                nv.MY(com.bytedance.adsdk.ugeno.yoga.IlO.IlO(Math.round(fFloatValue)));
            } else if (iKeyAt == 25) {
                nv.rp(fFloatValue);
            } else if (iKeyAt == 8) {
                if (fFloatValue < 0.0f) {
                    nv.EO();
                } else {
                    nv.EO(fFloatValue);
                }
            } else if (iKeyAt == 1) {
                nv.IlO(com.bytedance.adsdk.ugeno.yoga.Cc.IlO(Math.round(fFloatValue)));
            } else if (iKeyAt == 6) {
                nv.IlO(fFloatValue);
            } else if (iKeyAt == 7) {
                nv.MY(fFloatValue);
            } else if (iKeyAt == 16) {
                if (fFloatValue == -1.0f) {
                    nv.Bc(100.0f);
                } else if (fFloatValue == -2.0f) {
                    nv.Cc();
                } else {
                    nv.vCE(fFloatValue);
                }
            } else if (iKeyAt == 18) {
                nv.IlO(com.bytedance.adsdk.ugeno.yoga.tV.LEFT, fFloatValue);
            } else if (iKeyAt == 3) {
                nv.IlO(com.bytedance.adsdk.ugeno.yoga.vCE.IlO(Math.round(fFloatValue)));
            } else if (iKeyAt == 17) {
                nv.IlO(com.bytedance.adsdk.ugeno.yoga.tV.TOP, fFloatValue);
            } else if (iKeyAt == 20) {
                nv.IlO(com.bytedance.adsdk.ugeno.yoga.tV.RIGHT, fFloatValue);
            } else if (iKeyAt == 19) {
                nv.IlO(com.bytedance.adsdk.ugeno.yoga.tV.BOTTOM, fFloatValue);
            } else if (iKeyAt == 28) {
                nv.DmF(fFloatValue);
            } else if (iKeyAt == 27) {
                nv.lEW(fFloatValue);
            } else if (iKeyAt == 22) {
                nv.MY(com.bytedance.adsdk.ugeno.yoga.tV.LEFT, fFloatValue);
            } else if (iKeyAt == 21) {
                nv.MY(com.bytedance.adsdk.ugeno.yoga.tV.TOP, fFloatValue);
            } else if (iKeyAt == 24) {
                nv.MY(com.bytedance.adsdk.ugeno.yoga.tV.RIGHT, fFloatValue);
            } else if (iKeyAt == 23) {
                nv.MY(com.bytedance.adsdk.ugeno.yoga.tV.BOTTOM, fFloatValue);
            } else if (iKeyAt == 11) {
                nv.EO(com.bytedance.adsdk.ugeno.yoga.tV.LEFT, fFloatValue);
            } else if (iKeyAt == 10) {
                nv.EO(com.bytedance.adsdk.ugeno.yoga.tV.TOP, fFloatValue);
            } else if (iKeyAt == 13) {
                nv.EO(com.bytedance.adsdk.ugeno.yoga.tV.RIGHT, fFloatValue);
            } else if (iKeyAt == 12) {
                nv.EO(com.bytedance.adsdk.ugeno.yoga.tV.BOTTOM, fFloatValue);
            } else if (iKeyAt == 14) {
                nv.IlO(hp.IlO(Math.round(fFloatValue)));
            } else if (iKeyAt == 15) {
                if (fFloatValue == -1.0f) {
                    nv.Cc(100.0f);
                } else if (fFloatValue == -2.0f) {
                    nv.tV();
                } else {
                    nv.tV(fFloatValue);
                }
            } else if (iKeyAt == 2) {
                nv.IlO(bWL.IlO(Math.round(fFloatValue)));
            }
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new IlO(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new IlO(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof IlO;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        tV tVVar = this.EO;
        if (tVVar != null) {
            tVVar.Bc();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tV tVVar = this.EO;
        if (tVVar != null) {
            tVVar.lEW();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        tV tVVar = this.EO;
        if (tVVar != null) {
            tVVar.MY(i, i2, i3, i4);
        }
    }

    public void IlO(com.bytedance.adsdk.ugeno.MY.EO eo) {
        this.EO = eo;
    }

    public void setBorderRadius(float f) {
        this.tV.IlO(f);
    }

    public float getBorderRadius() {
        return this.tV.IlO();
    }

    public void setRipple(float f) {
        vCE vce = this.tV;
        if (vce != null) {
            vce.MY(f);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.tV.getRipple();
    }

    public void setShine(float f) {
        vCE vce = this.tV;
        if (vce != null) {
            vce.EO(f);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc
    public float getShine() {
        return this.tV.getShine();
    }

    public void setStretch(float f) {
        vCE vce = this.tV;
        if (vce != null) {
            vce.tV(f);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc
    public float getStretch() {
        return this.tV.getStretch();
    }

    public void setRubIn(float f) {
        vCE vce = this.tV;
        if (vce != null) {
            vce.Cc(f);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc
    public float getRubIn() {
        return this.tV.getRubIn();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.tV.IlO(i);
    }

    public static class IlO extends ViewGroup.LayoutParams {
        private float Bc;
        private float Cc;
        private float DmF;
        private float EO;
        private float EV;
        SparseArray<Float> IlO;
        SparseArray<String> MY;
        private float NV;
        private float bWL;
        private float cL;

        /* JADX INFO: renamed from: cl, reason: collision with root package name */
        private float f5343cl;
        private float ea;
        private float es;
        private float hp;
        private float lEW;
        private float rp;
        private float tV;
        private float vCE;
        private float zPa;

        public IlO(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (layoutParams instanceof IlO) {
                IlO ilO = (IlO) layoutParams;
                this.IlO = ilO.IlO.clone();
                this.MY = ilO.MY.clone();
                return;
            }
            this.IlO = new SparseArray<>();
            this.MY = new SparseArray<>();
            if (layoutParams.width >= 0) {
                this.IlO.put(15, Float.valueOf(this.width));
            }
            if (layoutParams.height >= 0) {
                this.IlO.put(16, Float.valueOf(this.height));
            }
        }

        public IlO(int i, int i2) {
            super(i, i2);
            this.IlO = new SparseArray<>();
            this.MY = new SparseArray<>();
            if (i == -2 || i == -1 || i >= 0) {
                this.IlO.put(15, Float.valueOf(i));
            }
            if (i2 == -2 || i2 == -1 || i2 >= 0) {
                this.IlO.put(16, Float.valueOf(i2));
            }
        }

        public void IlO(float f) {
            this.Bc = f;
            this.IlO.put(5, Float.valueOf(f));
        }

        public void MY(float f) {
            this.lEW = f;
            this.IlO.put(6, Float.valueOf(f));
        }

        public void EO(float f) {
            this.DmF = f;
            this.IlO.put(7, Float.valueOf(f));
        }

        public void tV(float f) {
            this.NV = f;
            this.IlO.put(8, Float.valueOf(f));
        }

        public void Cc(float f) {
            this.EV = f;
            this.IlO.put(9, Float.valueOf(f));
        }

        public void vCE(float f) {
            this.rp = f;
            this.IlO.put(14, Float.valueOf(f));
        }

        public void Bc(float f) {
            this.hp = f;
            this.IlO.put(10, Float.valueOf(f));
        }

        public void lEW(float f) {
            this.bWL = f;
            this.IlO.put(11, Float.valueOf(f));
        }

        public void DmF(float f) {
            this.ea = f;
            this.IlO.put(12, Float.valueOf(f));
        }

        public void NV(float f) {
            this.zPa = f;
            this.IlO.put(13, Float.valueOf(f));
        }

        public void EV(float f) {
            this.EO = f;
            this.IlO.put(17, Float.valueOf(f));
        }

        public void rp(float f) {
            this.tV = f;
            this.IlO.put(18, Float.valueOf(f));
        }

        public void hp(float f) {
            this.Cc = f;
            this.IlO.put(19, Float.valueOf(f));
        }

        public void bWL(float f) {
            this.vCE = f;
            this.IlO.put(20, Float.valueOf(f));
        }

        public void ea(float f) {
            this.f5343cl = f;
            this.IlO.put(25, Float.valueOf(f));
        }

        public void zPa(float f) {
            this.cL = f;
            this.IlO.put(27, Float.valueOf(f));
        }

        public void cl(float f) {
            this.es = f;
            this.IlO.put(28, Float.valueOf(f));
        }
    }

    public static class MY implements Bc {
        @Override // com.bytedance.adsdk.ugeno.yoga.Bc
        public long IlO(NV nv, float f, lEW lew, float f2, lEW lew2) {
            View view = (View) nv.NV();
            if (view == null || (view instanceof EO)) {
                return DmF.IlO(0, 0);
            }
            view.measure(View.MeasureSpec.makeMeasureSpec((int) f, IlO(lew)), View.MeasureSpec.makeMeasureSpec((int) f2, IlO(lew2)));
            return DmF.IlO(view.getMeasuredWidth(), view.getMeasuredHeight());
        }

        private int IlO(lEW lew) {
            if (lew == lEW.AT_MOST) {
                return Integer.MIN_VALUE;
            }
            return lew == lEW.EXACTLY ? 1073741824 : 0;
        }
    }
}
