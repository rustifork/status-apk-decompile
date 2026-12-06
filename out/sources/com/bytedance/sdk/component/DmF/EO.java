package com.bytedance.sdk.component.DmF;

import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes9.dex */
public abstract class EO implements View.OnTouchListener {
    private ViewConfiguration IlO;
    private int MY = -1;

    abstract void IlO(View.OnTouchListener onTouchListener);

    boolean IlO(float f, float f2, float f3, float f4, Context context) {
        if (this.IlO == null) {
            this.IlO = ViewConfiguration.get(context);
        }
        if (this.MY == -1) {
            this.MY = this.IlO.getScaledTouchSlop();
        }
        new Object[]{"mTouchSlop is: ", Integer.valueOf(this.MY)};
        if (Math.abs(f - f3) <= this.MY && Math.abs(f2 - f4) <= this.MY) {
            new Object[]{"isClick", "upX: ", Float.valueOf(f), " ,downX: ", Float.valueOf(f3), " ,upY: ", Float.valueOf(f2), "downY: ", Float.valueOf(f4)};
            return true;
        }
        new Object[]{"notClick", "upX: ", Float.valueOf(f), " ,downX: ", Float.valueOf(f3), " ,upY: ", Float.valueOf(f2), "downY: ", Float.valueOf(f4)};
        return false;
    }
}
