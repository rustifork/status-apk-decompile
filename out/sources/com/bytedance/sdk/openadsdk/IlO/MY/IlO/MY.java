package com.bytedance.sdk.openadsdk.IlO.MY.IlO;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.lEW.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends EO {
    public MY(Context context, oeT oet, AdSlot adSlot) {
        super(context, oet, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.IlO.MY.IlO.EO
    protected void IlO() {
        this.NV = new es(this.lEW, this.MY, this.DmF, this.EV, false);
        this.IlO.IlO(((es) this.NV).getVideoController());
        EO();
    }

    public com.bytedance.sdk.openadsdk.multipro.MY.IlO MY() {
        if (this.NV != null) {
            return ((es) this.NV).getVideoModel();
        }
        return null;
    }
}
