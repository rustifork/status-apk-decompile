package com.bytedance.sdk.openadsdk.IlO.MY.IlO;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.lEW.xF;
import com.bytedance.sdk.openadsdk.core.model.bWL;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends com.bytedance.sdk.openadsdk.core.lEW.IlO {
    private xF IlO;
    private com.bytedance.sdk.openadsdk.IlO.MY.IlO hp;

    public IlO(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.IlO
    protected void IlO(View view, int i, bWL bwl) {
        xF xFVar = this.IlO;
        if (xFVar != null) {
            xFVar.IlO(view, i, bwl);
        }
    }

    public void IlO(xF xFVar) {
        this.IlO = xFVar;
        xFVar.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }

    public void setExtraFuncationHelper(com.bytedance.sdk.openadsdk.IlO.MY.IlO ilO) {
        this.hp = ilO;
    }
}
