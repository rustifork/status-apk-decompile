package com.bytedance.sdk.component.Cc.Cc;

/* JADX INFO: loaded from: classes9.dex */
public class tV extends IlO {
    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        com.bytedance.sdk.component.Cc.MY myEs = eo.es();
        if (myEs != null) {
            if (myEs.Cc()) {
                eo.IlO(new NV());
                return;
            } else if (myEs.Bc()) {
                eo.IlO(new vCE());
                return;
            }
        }
        eo.IlO(new EV());
    }

    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public String IlO() {
        return "cache_policy";
    }
}
