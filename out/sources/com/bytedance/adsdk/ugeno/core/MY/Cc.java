package com.bytedance.adsdk.ugeno.core.MY;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import com.bytedance.adsdk.ugeno.core.EV;
import com.bytedance.adsdk.ugeno.core.hp;

/* JADX INFO: loaded from: classes9.dex */
public class Cc extends IlO {
    private String Bc;
    private EV Cc;
    private boolean DmF;
    private Context lEW;
    private EV vCE;
    private float MY = Float.MIN_VALUE;
    private float EO = Float.MIN_VALUE;
    private int tV = 0;

    public Cc(Context context, EV ev, boolean z) {
        this.lEW = context;
        this.Cc = ev;
        this.DmF = z;
        MY();
    }

    public Cc(Context context, EV ev, EV ev2, boolean z) {
        this.lEW = context;
        this.Cc = ev;
        this.vCE = ev2;
        this.DmF = z;
        MY();
    }

    private void MY() {
        EV ev = this.Cc;
        if (ev == null) {
            return;
        }
        this.tV = ev.EO().optInt("slideThreshold");
        this.Bc = this.Cc.EO().optString("slideDirection");
    }

    public void IlO() {
        this.MY = Float.MIN_VALUE;
        this.EO = Float.MIN_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean IlO(hp hpVar, com.bytedance.adsdk.ugeno.MY.EO eo, MotionEvent motionEvent, boolean z) {
        float x;
        float y;
        int iMY;
        if (IlO(motionEvent)) {
            Log.d("GesThrough_UGSREvent", "mockEvent，skip");
            return false;
        }
        if (z) {
            IlO(eo, motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.MY = motionEvent.getX();
            this.EO = motionEvent.getY();
        } else if (action == 1) {
            x = motionEvent.getX();
            y = motionEvent.getY();
            if (!this.DmF && Math.abs(x - this.MY) <= 10.0f && Math.abs(y - this.EO) <= 10.0f && hpVar != null) {
                IlO();
                hpVar.IlO(this.vCE, eo, eo);
                return true;
            }
            if (this.tV != 0 && hpVar != null) {
                IlO();
                hpVar.IlO(this.Cc, eo, eo);
                return true;
            }
            iMY = lEW.MY(this.lEW, x - this.MY);
            int iMY2 = lEW.MY(this.lEW, y - this.EO);
            if (!TextUtils.equals(this.Bc, "up")) {
                iMY = -iMY2;
            } else if (TextUtils.equals(this.Bc, "down")) {
                iMY = iMY2;
            } else if (TextUtils.equals(this.Bc, "left")) {
                iMY = -iMY;
            } else if (!TextUtils.equals(this.Bc, "right")) {
                iMY = (int) Math.abs(Math.sqrt(Math.pow(iMY, 2.0d) + Math.pow(iMY2, 2.0d)));
            }
            if (iMY < this.tV) {
                Log.d("GesThrough_UGSREvent", "Right-slide event, direct handling");
                if (hpVar != null) {
                    IlO();
                    hpVar.IlO(this.Cc, eo, eo);
                    return true;
                }
                IlO();
            } else {
                IlO();
                if (z) {
                    Log.d("GesThrough_UGSREvent", "Non-right-slide event, need gesture through");
                    IlO(eo);
                }
                return false;
            }
        } else if (action == 3) {
            if (this.MY == Float.MIN_VALUE || this.EO == Float.MIN_VALUE) {
                Log.d("GesThrough_UGSREvent", "Sequence CANCEL, don't handle");
                return false;
            }
            Log.d("GesThrough_UGSREvent", "Sequence CANCEL, processed as UP event");
            x = motionEvent.getX();
            y = motionEvent.getY();
            if (!this.DmF) {
            }
            if (this.tV != 0) {
            }
            iMY = lEW.MY(this.lEW, x - this.MY);
            int iMY22 = lEW.MY(this.lEW, y - this.EO);
            if (!TextUtils.equals(this.Bc, "up")) {
            }
            if (iMY < this.tV) {
            }
        }
        return true;
    }
}
