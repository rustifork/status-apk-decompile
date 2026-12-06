package com.bytedance.sdk.component.adexpress.dynamic.tV;

import android.text.TextUtils;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class lEW {
    private float Bc;
    private float Cc;
    private Cc DmF;
    private float EO;
    private lEW EV;
    private String IlO;
    private float MY;
    private List<lEW> NV;
    private boolean bWL;
    private String hp;
    private float lEW;
    private List<List<lEW>> rp;
    private float tV;
    private float vCE;
    private Map<String, String> ea = new HashMap();
    private Map<Integer, String> zPa = new HashMap();

    public String IlO() {
        return this.hp;
    }

    public void IlO(String str) {
        this.hp = str;
    }

    public Map<Integer, String> MY() {
        return this.zPa;
    }

    public void IlO(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    this.zPa.put(Integer.valueOf(jSONObjectOptJSONObject.optInt("id")), jSONObjectOptJSONObject.optString("value"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public String EO() {
        return this.IlO;
    }

    public void MY(String str) {
        this.IlO = str;
    }

    public float tV() {
        return this.tV;
    }

    public void IlO(float f) {
        this.tV = f;
    }

    public float Cc() {
        return this.Cc;
    }

    public void MY(float f) {
        this.Cc = f;
    }

    public float vCE() {
        return this.MY;
    }

    public void EO(float f) {
        this.MY = f;
    }

    public float Bc() {
        return this.EO;
    }

    public void tV(float f) {
        this.EO = f;
    }

    public float lEW() {
        return this.vCE;
    }

    public void Cc(float f) {
        this.vCE = f;
    }

    public float DmF() {
        return this.Bc;
    }

    public void vCE(float f) {
        this.Bc = f;
    }

    public void Bc(float f) {
        this.lEW = f;
    }

    public Cc NV() {
        return this.DmF;
    }

    public void IlO(Cc cc) {
        this.DmF = cc;
    }

    public List<lEW> EV() {
        return this.NV;
    }

    public void IlO(List<lEW> list) {
        this.NV = list;
    }

    public void IlO(lEW lew) {
        this.EV = lew;
    }

    public lEW rp() {
        return this.EV;
    }

    public int hp() {
        vCE vceCc = this.DmF.Cc();
        return vceCc.KC() + vceCc.Ea();
    }

    public int bWL() {
        vCE vceCc = this.DmF.Cc();
        return vceCc.quf() + vceCc.uvo();
    }

    public float ea() {
        vCE vceCc = this.DmF.Cc();
        return hp() + vceCc.ea() + vceCc.zPa() + (vceCc.rp() * 2.0f);
    }

    public float zPa() {
        vCE vceCc = this.DmF.Cc();
        return bWL() + vceCc.cl() + vceCc.bWL() + (vceCc.rp() * 2.0f);
    }

    public void MY(List<List<lEW>> list) {
        this.rp = list;
    }

    public List<List<lEW>> cl() {
        return this.rp;
    }

    public boolean cL() {
        List<lEW> list = this.NV;
        return list == null || list.size() <= 0;
    }

    public boolean es() {
        return this.bWL;
    }

    public void IlO(boolean z) {
        this.bWL = z;
    }

    public Map<String, String> xF() {
        return this.ea;
    }

    public void IlO(String str, String str2) {
        this.ea.put(str, str2);
    }

    public void AXM() {
        List<List<lEW>> list = this.rp;
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (List<lEW> list2 : this.rp) {
            if (list2 != null && list2.size() > 0) {
                arrayList.add(list2);
            }
        }
        this.rp = arrayList;
    }

    public boolean oeT() {
        return TextUtils.equals(this.DmF.Cc().wPn(), ViewProps.FLEX);
    }

    public String vAh() {
        return this.DmF.Cc().vAh();
    }

    public void EO(String str) {
        this.DmF.Cc().vCE(str);
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.IlO + "', x=" + this.MY + ", y=" + this.EO + ", width=" + this.vCE + ", height=" + this.Bc + ", remainWidth=" + this.lEW + ", rootBrick=" + this.DmF + ", childrenBrickUnits=" + this.NV + AbstractJsonLexerKt.END_OBJ;
    }

    public boolean kBB() {
        return this.DmF.Cc().PTq() < 0 || this.DmF.Cc().VH() < 0 || this.DmF.Cc().aa() < 0 || this.DmF.Cc().ED() < 0;
    }

    public String IlO(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.DmF.MY());
        sb.append(":");
        sb.append(this.IlO);
        if (this.DmF.Cc() != null) {
            sb.append(":");
            sb.append(this.DmF.Cc().NST());
        }
        sb.append(":");
        sb.append(i);
        return sb.toString();
    }
}
