package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import com.bytedance.adsdk.ugeno.core.NV;
import com.google.common.base.Ascii;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class EO extends com.bytedance.adsdk.ugeno.MY.IlO<com.bytedance.adsdk.ugeno.vCE.MY> {
    private float Aw;
    private com.bytedance.adsdk.ugeno.MY.EO BC;
    private boolean BES;
    private JSONArray IRy;
    private boolean La;
    private boolean NST;
    private float Os;
    private float QfH;
    private float XvI;
    private int aP;
    private int ao;
    private String eDn;
    private String eeU;
    private float uF;
    private float xJ;

    @Override // com.bytedance.adsdk.ugeno.MY.EO
    public void IlO(JSONObject jSONObject) {
    }

    public EO(Context context) {
        super(context);
        this.BES = true;
        this.La = true;
        this.Aw = 0.0f;
        this.uF = 2000.0f;
        this.eDn = "normal";
        this.NST = true;
        this.aP = Color.parseColor("#666666");
        this.ao = Color.parseColor("#ffffff");
    }

    @Override // com.bytedance.adsdk.ugeno.MY.EO
    public View IlO() {
        this.Cc = new com.bytedance.adsdk.ugeno.vCE.MY(this.MY);
        ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).IlO((tV) this);
        return this.Cc;
    }

    public void IlO(com.bytedance.adsdk.ugeno.vCE.EO eo) {
        if (this.Cc != 0) {
            ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).setOnPageChangeListener(eo);
        }
    }

    public void IlO(int i) {
        if (this.Cc != 0) {
            ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).hp(i);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.MY.IlO, com.bytedance.adsdk.ugeno.MY.EO
    public void MY() {
        super.MY();
        JSONArray jSONArray = this.IRy;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).Bc((int) this.xJ).lEW((int) this.QfH).DmF((int) this.Os).EO(this.NST).Cc(this.ao).vCE(this.aP).EO(this.eDn).tV(this.BES).Cc(this.XvI).IlO(this.La).tV((int) this.uF).EO(this.NST);
        for (int i = 0; i < this.IRy.length(); i++) {
            NV nv = new NV(this.MY);
            nv.IlO(this.cJK);
            com.bytedance.adsdk.ugeno.MY.EO<View> eoMY = nv.MY(this.BC.wPn(), null);
            nv.MY(this.IRy.optJSONObject(i));
            ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).IlO(eoMY);
        }
        if (this.La) {
            ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).EO();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.MY.IlO
    public void IlO(com.bytedance.adsdk.ugeno.MY.EO eo) {
        this.BC = eo;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.adsdk.ugeno.MY.EO
    public void IlO(String str, String str2) {
        super.IlO(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1657957217:
                if (str.equals("delayStart")) {
                    b = 0;
                }
                break;
            case -1575751020:
                if (str.equals("indicatorColor")) {
                    b = 1;
                }
                break;
            case -1453344127:
                if (str.equals("nextMargin")) {
                    b = 2;
                }
                break;
            case -1306084975:
                if (str.equals("effect")) {
                    b = 3;
                }
                break;
            case -962590849:
                if (str.equals("direction")) {
                    b = 4;
                }
                break;
            case -711999985:
                if (str.equals("indicator")) {
                    b = 5;
                }
                break;
            case -202057851:
                if (str.equals("previousMargin")) {
                    b = 6;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    b = 7;
                }
                break;
            case 109641799:
                if (str.equals("speed")) {
                    b = 8;
                }
                break;
            case 857882560:
                if (str.equals("pageCount")) {
                    b = 9;
                }
                break;
            case 1097821469:
                if (str.equals("pageMargin")) {
                    b = 10;
                }
                break;
            case 1196931001:
                if (str.equals("indicatorSelectedColor")) {
                    b = Ascii.VT;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    b = Ascii.FF;
                }
                break;
            case 1788817256:
                if (str.equals("dataList")) {
                    b = Ascii.CR;
                }
                break;
        }
        switch (b) {
            case 0:
                this.Aw = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case 1:
                this.aP = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2);
                break;
            case 2:
                this.Os = lEW.IlO(this.MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case 3:
                this.eDn = str2;
                break;
            case 4:
                this.eeU = str2;
                break;
            case 5:
                this.NST = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, true);
                break;
            case 6:
                this.QfH = lEW.IlO(this.MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case 7:
                this.BES = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, true);
                break;
            case 8:
                this.uF = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 500.0f);
                break;
            case 9:
                this.XvI = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 1.0f);
                break;
            case 10:
                this.xJ = lEW.IlO(this.MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case 11:
                this.ao = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2);
                break;
            case 12:
                this.La = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, true);
                break;
            case 13:
                this.IRy = com.bytedance.adsdk.ugeno.Bc.MY.IlO(str2, (JSONArray) null);
                break;
        }
    }
}
