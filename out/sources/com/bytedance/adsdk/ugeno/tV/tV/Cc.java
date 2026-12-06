package com.bytedance.adsdk.ugeno.tV.tV;

import android.content.Context;

/* JADX INFO: loaded from: classes9.dex */
public class Cc extends IlO {
    public Cc(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.tV.tV.IlO
    public boolean IlO(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int iIlO = com.bytedance.adsdk.ugeno.Bc.EO.IlO(String.valueOf(objArr[0]), 0);
            if (this.Cc == null || this.Cc.isEmpty() || iIlO == com.bytedance.adsdk.ugeno.Bc.EO.IlO(this.Cc.get("type"), 0)) {
                this.IlO.IlO(this.MY, this.vCE, this.EO.MY());
            }
        }
        return false;
    }
}
