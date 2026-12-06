package com.bytedance.adsdk.ugeno.tV.MY;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.tV.vCE;

/* JADX INFO: loaded from: classes9.dex */
public class tV extends IlO {
    public tV(com.bytedance.adsdk.ugeno.MY.EO eo, String str, vCE.IlO ilO) {
        super(eo, str, ilO);
    }

    @Override // com.bytedance.adsdk.ugeno.tV.MY.IlO
    public void IlO() {
        if (this.vCE == null || this.vCE.size() <= 0) {
            return;
        }
        String str = this.vCE.get("id");
        if (TextUtils.isEmpty(str)) {
            IlO(this.EO);
            return;
        }
        com.bytedance.adsdk.ugeno.MY.EO eoMY = this.EO.MY(this.EO);
        if (eoMY == null) {
            return;
        }
        IlO(eoMY.EO(str));
    }

    private void IlO(com.bytedance.adsdk.ugeno.MY.EO eo) {
        if (eo == null) {
            return;
        }
        for (String str : this.vCE.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "id")) {
                eo.IlO(str, this.vCE.get(str));
            }
        }
        eo.IlO(this.vCE.containsKey("width"), this.vCE.containsKey("height"));
        eo.MY();
    }
}
