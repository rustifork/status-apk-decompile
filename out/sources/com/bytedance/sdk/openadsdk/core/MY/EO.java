package com.bytedance.sdk.openadsdk.core.MY;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.settings.DmF;

/* JADX INFO: loaded from: classes9.dex */
public abstract class EO implements View.OnClickListener, View.OnTouchListener {
    private static long Cc = 0;
    private static float EO = 0.0f;
    private static float IlO = 0.0f;
    private static float MY = 0.0f;
    private static float tV = 0.0f;
    protected static int vSq = 8;
    protected View lMM;
    protected float AXM = -1.0f;
    protected float oeT = -1.0f;
    protected float vAh = -1.0f;
    protected float kBB = -1.0f;
    protected long pP = -1;
    protected long tl = -1;
    protected int OOq = -1;
    protected int wPn = -1024;
    protected int oc = -1;
    protected boolean dY = true;
    public SparseArray<IlO> nvX = new SparseArray<>();
    private int vCE = 0;
    private int Bc = 0;

    protected abstract void IlO(View view, float f, float f2, float f3, float f4, SparseArray<IlO> sparseArray, boolean z);

    static {
        if (cl.IlO() != null) {
            vSq = cl.MY();
        }
        IlO = 0.0f;
        MY = 0.0f;
        EO = 0.0f;
        tV = 0.0f;
        Cc = 0L;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (DmF.IlO()) {
            IlO(view, this.AXM, this.oeT, this.vAh, this.kBB, this.nvX, this.dY);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        this.wPn = motionEvent.getDeviceId();
        this.OOq = motionEvent.getToolType(0);
        this.oc = motionEvent.getSource();
        int actionMasked = motionEvent.getActionMasked();
        int i2 = 1;
        if (actionMasked != 0) {
            int i3 = 3;
            if (actionMasked == 1) {
                this.vAh = motionEvent.getRawX();
                this.kBB = motionEvent.getRawY();
                this.tl = System.currentTimeMillis();
                if (Math.abs(this.vAh - this.vCE) >= vSq || Math.abs(this.kBB - this.Bc) >= vSq) {
                    this.dY = false;
                }
                Point point = new Point((int) this.vAh, (int) this.kBB);
                if (view != null && !MY.EO(view) && IlO((View) view.getParent(), point)) {
                    return true;
                }
            } else if (actionMasked != 2) {
                i3 = actionMasked != 3 ? -1 : 4;
            } else {
                EO += Math.abs(motionEvent.getX() - IlO);
                tV += Math.abs(motionEvent.getY() - MY);
                IlO = motionEvent.getX();
                MY = motionEvent.getY();
                if (System.currentTimeMillis() - Cc > 200) {
                    float f = EO;
                    int i4 = vSq;
                    if (f <= i4 && tV <= i4) {
                        i2 = 2;
                    }
                    this.vAh = motionEvent.getRawX();
                    this.kBB = motionEvent.getRawY();
                    if (Math.abs(this.vAh - this.vCE) >= vSq || Math.abs(this.kBB - this.Bc) >= vSq) {
                        this.dY = false;
                    }
                    i = i2;
                }
            }
            i = i3;
        } else {
            this.vCE = (int) motionEvent.getRawX();
            this.Bc = (int) motionEvent.getRawY();
            this.AXM = motionEvent.getRawX();
            this.oeT = motionEvent.getRawY();
            this.pP = System.currentTimeMillis();
            this.OOq = motionEvent.getToolType(0);
            this.wPn = motionEvent.getDeviceId();
            this.oc = motionEvent.getSource();
            Cc = System.currentTimeMillis();
            this.dY = true;
            this.lMM = view;
            com.bytedance.sdk.openadsdk.core.DmF.EO.IlO(motionEvent);
            i = 0;
        }
        this.nvX.put(motionEvent.getActionMasked(), new IlO(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
        return false;
    }

    private boolean IlO(View view, Point point) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (MY.EO(childAt)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    return view.isShown() && point.x >= iArr[0] && point.x <= iArr[0] + childAt.getWidth() && point.y >= iArr[1] && point.y <= iArr[1] + childAt.getHeight();
                }
                if (IlO(childAt, point)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static class IlO {
        public double EO;
        public int IlO;
        public double MY;
        public long tV;

        public IlO(int i, double d, double d2, long j) {
            this.IlO = i;
            this.MY = d;
            this.EO = d2;
            this.tV = j;
        }
    }

    public boolean Bc() {
        return this.dY;
    }
}
