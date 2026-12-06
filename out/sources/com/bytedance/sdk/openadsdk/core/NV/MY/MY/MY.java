package com.bytedance.sdk.openadsdk.core.NV.MY.MY;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.Bc.EO;
import com.bytedance.adsdk.ugeno.core.NV;
import com.bytedance.adsdk.ugeno.tV;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends com.bytedance.adsdk.ugeno.MY.IlO<IlO> {
    private JSONArray BES;
    private int La;
    private int eeU;

    public MY(Context context) {
        super(context);
        this.eeU = 0;
        this.La = 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T extends android.view.View, android.view.View] */
    @Override // com.bytedance.adsdk.ugeno.MY.EO
    public View IlO() {
        try {
            this.Cc = new IlO(this.MY);
            ((IlO) this.Cc).IlO((tV) this);
        } catch (Throwable unused) {
            this.Cc = new View(this.MY);
        }
        return this.Cc;
    }

    @Override // com.bytedance.adsdk.ugeno.MY.EO
    public void IlO(String str, String str2) {
        super.IlO(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        switch (str) {
            case "driveMode":
                this.La = EO.IlO(str2, 0);
                break;
            case "direction":
                if (TextUtils.equals(str2, "vertical")) {
                    this.eeU = 1;
                    break;
                } else {
                    this.eeU = 0;
                    break;
                }
                break;
            case "dataList":
                this.BES = com.bytedance.adsdk.ugeno.Bc.MY.IlO(str2, (JSONArray) null);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.MY.IlO, com.bytedance.adsdk.ugeno.MY.EO
    public void MY() {
        super.MY();
        if (this.Cc instanceof IlO) {
            ((IlO) this.Cc).setOrientation(this.eeU);
            ((IlO) this.Cc).IlO(this);
            if (this.La == 1) {
                tV();
            } else {
                EO();
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.MY.IlO
    public void IlO(com.bytedance.adsdk.ugeno.MY.EO eo) {
        if (eo == null) {
            return;
        }
        this.IlO.add(eo);
    }

    @Override // com.bytedance.adsdk.ugeno.MY.IlO
    public void IlO(com.bytedance.adsdk.ugeno.MY.EO eo, ViewGroup.LayoutParams layoutParams) {
        if (eo == null) {
            return;
        }
        this.IlO.add(eo);
    }

    private void EO() {
        if (this.IlO == null || this.IlO.isEmpty()) {
            return;
        }
        com.bytedance.adsdk.ugeno.MY.EO<View> eo = this.IlO.get(0);
        if (this.BES == null) {
            return;
        }
        for (int i = 0; i < this.BES.length(); i++) {
            NV nv = new NV(this.MY);
            nv.IlO(this.cJK);
            try {
                JSONObject jSONObjectOptJSONObject = this.BES.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("$chunk")) {
                        this.tV.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        this.tV.put("$item", jSONObjectOptJSONObject);
                    }
                    ((IlO) this.Cc).IlO(nv.IlO(eo.wPn(), this.tV, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void tV() {
        for (int i = 0; i < this.IlO.size(); i++) {
            com.bytedance.adsdk.ugeno.MY.EO<View> eo = this.IlO.get(i);
            if (eo != null) {
                NV nv = new NV(this.MY);
                nv.IlO(this.cJK);
                ((IlO) this.Cc).IlO(nv.IlO(eo.wPn(), this.tV, (JSONObject) null));
            }
        }
    }
}
