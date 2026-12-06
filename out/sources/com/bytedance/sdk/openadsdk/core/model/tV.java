package com.bytedance.sdk.openadsdk.core.model;

import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    private int Bc;
    private String IlO = "";
    private String MY = "";
    private String EO = "";
    private String tV = "";
    private double Cc = -1.0d;
    private int vCE = -1;

    public String IlO() {
        return this.IlO;
    }

    public void IlO(String str) {
        this.IlO = str;
    }

    public String MY() {
        return this.MY;
    }

    public void MY(String str) {
        this.MY = str;
    }

    public String EO() {
        return this.EO;
    }

    public void EO(String str) {
        this.EO = str;
    }

    public double tV() {
        return this.Cc;
    }

    public void IlO(double d) {
        if (d < 1.0d || d > 5.0d) {
            this.Cc = -1.0d;
        } else {
            this.Cc = d;
        }
    }

    public int Cc() {
        return this.vCE;
    }

    public void IlO(int i) {
        if (i <= 0) {
            this.vCE = -1;
        } else {
            this.vCE = i;
        }
    }

    public int vCE() {
        return this.Bc;
    }

    public void MY(int i) {
        this.Bc = i;
    }

    public String Bc() {
        return this.tV;
    }

    public void tV(String str) {
        this.tV = str;
    }

    public JSONObject lEW() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, MY());
            jSONObject.put(CampaignEx.JSON_KEY_APP_SIZE, vCE());
            jSONObject.put("comment_num", Cc());
            jSONObject.put(DownloadModel.DOWNLOAD_URL, IlO());
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, EO());
            jSONObject.put("score", tV());
            jSONObject.put("app_category", Bc());
            return jSONObject;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.oeT.EO(e.toString(), new Object[0]);
            return jSONObject;
        }
    }
}
