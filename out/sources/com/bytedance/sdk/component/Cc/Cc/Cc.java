package com.bytedance.sdk.component.Cc.Cc;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes9.dex */
public class Cc extends IlO {
    private byte[] IlO;
    private com.bytedance.sdk.component.Cc.vCE MY;

    public Cc(byte[] bArr, com.bytedance.sdk.component.Cc.vCE vce) {
        this.IlO = bArr;
        this.MY = vce;
    }

    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public void IlO(com.bytedance.sdk.component.Cc.EO.EO eo) {
        com.bytedance.sdk.component.Cc.EO.vCE vceCL = eo.cL();
        com.bytedance.sdk.component.Cc.EO.MY.IlO IlO = vceCL.IlO(eo);
        try {
            eo.AXM();
            Bitmap bitmapIlO = IlO.IlO(this.IlO);
            if (bitmapIlO != null) {
                eo.IlO(new hp(bitmapIlO, this.MY, false));
                vceCL.IlO(eo.es()).IlO(eo.NV(), bitmapIlO);
                return;
            }
            IlO(1002, "decode failed bitmap null", null, eo);
        } catch (Throwable th) {
            IlO(1002, "decode failed:" + th.getMessage(), th, eo);
        }
    }

    private void IlO(int i, String str, Throwable th, com.bytedance.sdk.component.Cc.EO.EO eo) {
        if (this.MY == null) {
            eo.IlO(new EV());
        } else {
            eo.IlO(new lEW(i, str, th));
        }
    }

    @Override // com.bytedance.sdk.component.Cc.Cc.DmF
    public String IlO() {
        return "decode";
    }
}
