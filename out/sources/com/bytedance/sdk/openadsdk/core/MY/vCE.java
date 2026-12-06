package com.bytedance.sdk.openadsdk.core.MY;

import android.util.SparseArray;
import android.view.MotionEvent;
import com.bytedance.sdk.openadsdk.core.MY.EO;
import com.bytedance.sdk.openadsdk.core.cl;

/* JADX INFO: loaded from: classes9.dex */
public class vCE {
    public static int NV = 8;
    private static float bWL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private static long f5388cl;
    private static float ea;
    private static float hp;
    private static float zPa;
    public float IlO = -1.0f;
    public float MY = -1.0f;
    public float EO = -1.0f;
    public float tV = -1.0f;
    public long Cc = -1;
    public long vCE = -1;
    public int Bc = -1;
    public int lEW = -1024;
    public int DmF = -1;
    public boolean EV = true;
    public SparseArray<EO.IlO> rp = new SparseArray<>();
    private int cL = 0;
    private int es = 0;

    static {
        if (cl.IlO() != null) {
            NV = cl.MY();
        }
        hp = 0.0f;
        bWL = 0.0f;
        ea = 0.0f;
        zPa = 0.0f;
        f5388cl = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void IlO(MotionEvent motionEvent) {
        int i;
        this.lEW = motionEvent.getDeviceId();
        int i2 = 0;
        this.Bc = motionEvent.getToolType(0);
        this.DmF = motionEvent.getSource();
        int actionMasked = motionEvent.getActionMasked();
        int i3 = 1;
        if (actionMasked == 0) {
            this.cL = (int) motionEvent.getRawX();
            this.es = (int) motionEvent.getRawY();
            this.IlO = motionEvent.getRawX();
            this.MY = motionEvent.getRawY();
            this.Cc = System.currentTimeMillis();
            this.Bc = motionEvent.getToolType(0);
            this.lEW = motionEvent.getDeviceId();
            this.DmF = motionEvent.getSource();
            f5388cl = System.currentTimeMillis();
            this.EV = true;
        } else {
            if (actionMasked == 1) {
                this.EO = motionEvent.getRawX();
                this.tV = motionEvent.getRawY();
                this.vCE = System.currentTimeMillis();
                if (Math.abs(this.EO - this.cL) >= NV || Math.abs(this.tV - this.es) >= NV) {
                    this.EV = false;
                }
                i = 3;
            } else if (actionMasked != 2) {
                i2 = actionMasked != 3 ? -1 : 4;
            } else {
                ea += Math.abs(motionEvent.getX() - hp);
                zPa += Math.abs(motionEvent.getY() - bWL);
                hp = motionEvent.getX();
                bWL = motionEvent.getY();
                if (System.currentTimeMillis() - f5388cl > 200) {
                    float f = ea;
                    int i4 = NV;
                    if (f <= i4 && zPa <= i4) {
                        i3 = 2;
                    }
                    this.EO = motionEvent.getRawX();
                    this.tV = motionEvent.getRawY();
                    if (Math.abs(this.EO - this.cL) >= NV || Math.abs(this.tV - this.es) >= NV) {
                        this.EV = false;
                    }
                    i = i3;
                }
            }
            this.rp.put(motionEvent.getActionMasked(), new EO.IlO(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
        }
        i = i2;
        this.rp.put(motionEvent.getActionMasked(), new EO.IlO(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
    }
}
