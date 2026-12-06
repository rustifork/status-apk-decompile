package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends com.bytedance.sdk.openadsdk.core.Cc.tV {
    public EO(Context context) {
        super(context);
        IlO();
    }

    private void IlO() {
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.zPa.fHv);
    }

    public void IlO(int i, oeT oet) {
        if (oet.xJ() || (oet.Os() && oet.bWL())) {
            BS.IlO((View) this, 0);
            com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO((int) BS.IlO(getContext(), i, true), this, oet);
        }
    }
}
