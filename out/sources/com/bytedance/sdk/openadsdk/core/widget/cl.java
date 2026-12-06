package com.bytedance.sdk.openadsdk.core.widget;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: classes9.dex */
public class cl {
    private int Bc;
    private float Cc;
    private boolean EV;
    private final IlO IlO;
    private float tV;
    private int vCE;
    private final boolean MY = false;
    private boolean EO = false;
    private boolean lEW = true;
    private boolean DmF = false;
    private final View.OnTouchListener NV = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.cl.1
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (cl.this.IlO.vAh()) {
                return !cl.this.EO;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                cl clVar = cl.this;
                clVar.EV = clVar.IlO(motionEvent);
                cl.this.tV = x;
                cl.this.Cc = y;
                cl.this.vCE = (int) x;
                cl.this.Bc = (int) y;
                cl.this.lEW = true;
                if (cl.this.IlO != null && cl.this.EO) {
                    cl.this.IlO.IlO(view, true);
                }
            } else if (action == 1) {
                if (Math.abs(x - cl.this.vCE) > 20.0f || Math.abs(y - cl.this.Bc) > 20.0f) {
                    cl.this.lEW = false;
                }
                cl.this.lEW = true;
                cl.this.DmF = false;
                cl.this.tV = 0.0f;
                cl.this.Cc = 0.0f;
                cl.this.vCE = 0;
                if (cl.this.IlO != null) {
                    cl.this.IlO.IlO(view, cl.this.lEW);
                }
                cl.this.EV = false;
            } else if (action == 3) {
                cl.this.EV = false;
            }
            return !cl.this.EO;
        }
    };

    public interface IlO {
        void IlO(View view, boolean z);

        boolean vAh();
    }

    public cl(IlO ilO) {
        this.IlO = ilO;
    }

    public void IlO(View view) {
        if (view != null) {
            view.setOnTouchListener(this.NV);
        }
    }

    public void IlO(boolean z) {
        this.EO = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean IlO(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        int iEO = BS.EO(com.bytedance.sdk.openadsdk.core.cl.IlO().getApplicationContext());
        int iCc = BS.Cc(com.bytedance.sdk.openadsdk.core.cl.IlO().getApplicationContext());
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float f = iEO;
        if (rawX <= f * 0.01f || rawX >= f * 0.99f) {
            return true;
        }
        float f2 = iCc;
        return rawY <= 0.01f * f2 || rawY >= f2 * 0.99f;
    }
}
