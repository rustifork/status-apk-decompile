package com.bytedance.sdk.component.Cc.Cc;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements DmF {
    private byte[] IlO;
    private com.bytedance.sdk.component.Cc.vCE MY;

    public MY(byte[] bArr, com.bytedance.sdk.component.Cc.vCE vce) {
        this.IlO = bArr;
        this.MY = vce;
    }

    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        DmF lew;
        int iRp = eo.rp();
        eo.IlO(this.IlO.length);
        if (iRp != 2) {
            if (iRp == 3) {
                byte[] bArr = this.IlO;
                lew = new hp(bArr, this.MY, com.bytedance.sdk.component.utils.vCE.MY(bArr));
            } else {
                boolean zMY = com.bytedance.sdk.component.utils.vCE.MY(this.IlO);
                if (!zMY && com.bytedance.sdk.component.utils.vCE.IlO(this.IlO)) {
                    lew = new Cc(this.IlO, this.MY);
                } else {
                    lew = new hp(this.IlO, this.MY, zMY);
                }
            }
        } else if (com.bytedance.sdk.component.utils.vCE.IlO(this.IlO)) {
            lew = new Cc(this.IlO, this.MY);
        } else if (this.MY == null) {
            lew = new EV();
        } else {
            lew = new lEW(1001, "not image format", null);
        }
        eo.IlO(lew);
    }

    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public String IlO() {
        return "image_type";
    }
}
