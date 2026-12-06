package com.bytedance.sdk.openadsdk.core.MY;

import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.MY.EO;
import com.bytedance.sdk.openadsdk.utils.zPa;

/* JADX INFO: loaded from: classes9.dex */
public abstract class Bc extends EO {
    private EO EO;
    private final String IlO;
    private final com.bytedance.sdk.openadsdk.core.EV.IlO MY;

    public Bc(String str, com.bytedance.sdk.openadsdk.core.EV.IlO ilO) {
        this(str, ilO, null);
    }

    public Bc(String str, com.bytedance.sdk.openadsdk.core.EV.IlO ilO, EO eo) {
        this.IlO = str;
        this.MY = ilO;
        this.EO = eo;
    }

    public void IlO(EO eo) {
        this.EO = eo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.MY.EO
    protected void IlO(View view, float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, boolean z) {
        com.bytedance.sdk.openadsdk.core.EV.IlO ilO = this.MY;
        if (ilO != null) {
            ilO.Cc(this.IlO);
        }
        if (view != null) {
            if (view.getId() == zPa.EO) {
                view.setTag(570425345, "VAST_TITLE");
            } else if (view.getId() == zPa.Bc) {
                view.setTag(570425345, "VAST_DESCRIPTION");
            } else {
                view.setTag(570425345, this.IlO);
            }
        }
        EO eo = this.EO;
        if (eo != null) {
            eo.pP = this.pP;
            this.EO.tl = this.tl;
            this.EO.OOq = this.OOq;
            this.EO.wPn = this.OOq;
            this.EO.oc = this.OOq;
            this.EO.IlO(view, f, f2, f3, f4, sparseArray, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.MY.EO, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }
}
