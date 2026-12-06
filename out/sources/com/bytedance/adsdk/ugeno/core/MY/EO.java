package com.bytedance.adsdk.ugeno.core.MY;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.adsdk.ugeno.core.EV;
import com.bytedance.adsdk.ugeno.core.hp;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends IlO {
    private Context Bc;
    private float Cc;
    private final int DmF;
    private float EO;
    private float MY;
    private boolean lEW;
    private float tV;
    private EV vCE;

    public EO(Context context, EV ev) {
        this.Bc = context;
        this.vCE = ev;
        this.DmF = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public boolean IlO(hp hpVar, com.bytedance.adsdk.ugeno.MY.EO eo, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.MY = motionEvent.getX();
            this.EO = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.MY) >= this.DmF || Math.abs(y - this.EO) >= this.DmF) {
                    this.lEW = true;
                }
            } else if (action == 3) {
                this.lEW = false;
            }
        } else {
            if (this.lEW) {
                this.lEW = false;
                return false;
            }
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (Math.abs(x2 - this.MY) >= this.DmF || Math.abs(y2 - this.EO) >= this.DmF) {
                this.lEW = false;
            } else if (hpVar != null) {
                hpVar.IlO(this.vCE, eo, eo);
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean IlO(hp hpVar, com.bytedance.adsdk.ugeno.MY.EO eo, MotionEvent motionEvent, boolean z) {
        float fAbs;
        float fAbs2;
        if (IlO(motionEvent)) {
            Log.d("GesThrough_OnlyTapEvent", "mockEvent，skip");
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
            this.tV = motionEvent.getX();
            this.Cc = motionEvent.getY();
            fAbs = Math.abs(this.tV - this.MY);
            fAbs2 = Math.abs(this.Cc - this.EO);
            if (((float) Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2))) <= this.DmF) {
                if (z) {
                    Log.d("GesThrough_OnlyTapEvent", "Non-click event, need gesture through");
                    IlO(eo);
                }
                return false;
            }
            Log.d("GesThrough_OnlyTapEvent", "Click event, direct handling");
            if (hpVar != null) {
                hpVar.IlO(this.vCE, eo, eo);
                return true;
            }
        } else if (action == 3) {
            Log.d("GesThrough_OnlyTapEvent", "Sequence CANCEL, processed as UP event");
            this.tV = motionEvent.getX();
            this.Cc = motionEvent.getY();
            fAbs = Math.abs(this.tV - this.MY);
            fAbs2 = Math.abs(this.Cc - this.EO);
            if (((float) Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2))) <= this.DmF) {
            }
        }
        return true;
    }
}
