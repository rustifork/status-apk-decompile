package com.bytedance.adsdk.ugeno.core.MY;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    public String IlO = "GesThrough_";
    private List<MotionEvent> MY = new ArrayList();
    private Set<String> EO = Collections.synchronizedSet(new HashSet());

    protected void IlO(com.bytedance.adsdk.ugeno.MY.EO eo, MotionEvent motionEvent) {
        if (eo == null || motionEvent == null) {
            return;
        }
        this.IlO = "GesThrough_" + eo.dY();
        int[] iArr = new int[2];
        eo.EV().getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        if (motionEvent.getAction() == 0) {
            this.MY.clear();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(i, i2);
        this.MY.add(motionEventObtain);
    }

    protected boolean IlO(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        String str = motionEvent.getDownTime() + "_" + motionEvent.getPointerId(motionEvent.getActionIndex());
        Log.d(this.IlO, "mock event uniqueId: ".concat(String.valueOf(str)));
        return this.EO.contains(str);
    }

    protected void IlO(com.bytedance.adsdk.ugeno.MY.EO eo) {
        if (this.MY.isEmpty() || eo == null || eo.EV() == null || eo.EV().getRootView() == null) {
            return;
        }
        final View rootView = eo.EV().getRootView();
        Log.d(this.IlO, "Re-dispatch motionEvents.size(): " + this.MY.size());
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.MY.IlO.1
            @Override // java.lang.Runnable
            public void run() {
                for (MotionEvent motionEvent : IlO.this.MY) {
                    if (motionEvent != null) {
                        IlO.this.EO.add(motionEvent.getDownTime() + "_" + motionEvent.getPointerId(motionEvent.getActionIndex()));
                        rootView.dispatchTouchEvent(motionEvent);
                        motionEvent.recycle();
                    }
                }
                IlO.this.MY.clear();
            }
        }, 300L);
    }
}
