package com.bytedance.sdk.openadsdk.core.NV.MY;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends com.bytedance.adsdk.ugeno.DmF.vCE.MY {
    private String BES;
    private String La;

    public MY(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.DmF.vCE.MY, com.bytedance.adsdk.ugeno.MY.EO
    public void MY() {
        super.MY();
        if (TextUtils.isEmpty(this.La) || TextUtils.equals(this.La, "null")) {
            this.La = "";
        }
        if (TextUtils.isEmpty(this.BES) || TextUtils.equals(this.BES, "null")) {
            this.BES = "";
        }
        this.IlO = this.BES + this.La;
        ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) this.Cc).setText(this.IlO);
        ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) this.Cc).setGravity(17);
    }

    @Override // com.bytedance.adsdk.ugeno.DmF.vCE.MY
    public void Bc(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "null")) {
            str = "";
        }
        if (TextUtils.isEmpty(this.La) || TextUtils.equals(this.La, "null")) {
            this.La = "";
        }
        if (TextUtils.isEmpty(this.BES) || TextUtils.equals(this.BES, "null")) {
            this.BES = "";
        }
        this.IlO = this.BES + str + this.La;
        ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) this.Cc).setText(this.IlO);
        try {
            float f = this.lMM ? this.OOq : this.tl;
            float f2 = this.nvX ? this.wPn : this.tl;
            float fMeasureText = ((com.bytedance.adsdk.ugeno.DmF.vCE.IlO) this.Cc).getPaint().measureText(this.IlO);
            if (fMeasureText >= 0.0f) {
                Cc((int) (f + fMeasureText + f2));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.DmF.vCE.MY, com.bytedance.adsdk.ugeno.MY.EO
    public void IlO(String str, String str2) {
        super.IlO(str, str2);
        str.hashCode();
        if (str.equals("before")) {
            this.BES = str2;
        } else if (str.equals("after")) {
            this.La = str2;
        }
    }
}
