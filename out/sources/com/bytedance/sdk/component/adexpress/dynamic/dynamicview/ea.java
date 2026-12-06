package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes9.dex */
public class ea extends vCE {
    String IlO;
    com.bytedance.sdk.component.adexpress.dynamic.tV.lEW MY;

    public ea(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, String str) {
        super(context, dynamicRootView, lew);
        this.IlO = str;
        this.MY = lew;
        com.bytedance.sdk.component.adexpress.vCE.NV lottieView = getLottieView();
        if (lottieView != null) {
            addView(lottieView, getWidgetLayoutParams());
        }
    }

    private com.bytedance.sdk.component.adexpress.vCE.NV getLottieView() {
        String strQz;
        if (this.hp == null || this.hp.NV() == null || this.EV == null || TextUtils.isEmpty(this.IlO)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc = this.hp.NV().Cc();
        if (vceCc == null) {
            strQz = "";
        } else {
            strQz = vceCc.qz();
        }
        if (TextUtils.isEmpty(strQz)) {
            return null;
        }
        String str = this.IlO + "static/lotties/" + strQz + ".json";
        com.bytedance.sdk.component.adexpress.vCE.NV nv = new com.bytedance.sdk.component.adexpress.vCE.NV(this.EV);
        nv.setImageLottieTosPath(str);
        nv.lEW();
        return nv;
    }
}
