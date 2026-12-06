package com.bytedance.sdk.component.Cc.Cc;

/* JADX INFO: loaded from: classes9.dex */
public class rp extends IlO {
    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        byte[] bArrIlO = eo.cL().MY(eo.es()).IlO(eo.DmF());
        if (bArrIlO == null) {
            eo.IlO(new vCE());
        } else {
            eo.IlO(new MY(bArrIlO, null));
        }
    }

    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public String IlO() {
        return "raw_cache";
    }
}
