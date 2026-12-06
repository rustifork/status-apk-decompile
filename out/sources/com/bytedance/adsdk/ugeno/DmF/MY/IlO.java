package com.bytedance.adsdk.ugeno.DmF.MY;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.core.EV;
import com.bytedance.adsdk.ugeno.tV;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends FrameLayout {
    private tV IlO;
    private Map<Integer, EV> MY;

    public IlO(Context context) {
        super(context);
    }

    public void setEventMap(Map<Integer, EV> map) {
        this.MY = map;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        tV tVVar = this.IlO;
        if (tVVar != null) {
            int[] iArrIlO = tVVar.IlO(i, i2);
            super.onMeasure(iArrIlO[0], iArrIlO[1]);
        } else {
            super.onMeasure(i, i2);
        }
        tV tVVar2 = this.IlO;
        if (tVVar2 != null) {
            tVVar2.Cc();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tV tVVar = this.IlO;
        if (tVVar != null) {
            tVVar.vCE();
        }
        super.onLayout(z, i, i2, i3, i4);
        tV tVVar2 = this.IlO;
        if (tVVar2 != null) {
            tVVar2.IlO(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Map<Integer, EV> map = this.MY;
        if (map == null || !map.containsKey(4)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    public void IlO(tV tVVar) {
        this.IlO = tVVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        tV tVVar = this.IlO;
        if (tVVar != null) {
            tVVar.Bc();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tV tVVar = this.IlO;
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
        tV tVVar = this.IlO;
        if (tVVar != null) {
            tVVar.MY(i, i2, i3, i4);
        }
    }
}
