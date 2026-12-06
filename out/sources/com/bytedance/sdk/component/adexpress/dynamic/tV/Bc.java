package com.bytedance.sdk.component.adexpress.dynamic.tV;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.amazon.a.a.o.b.f;
import com.bytedance.sdk.component.adexpress.dynamic.Cc.EV;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class Bc {
    private Cc Cc;
    public JSONObject EO;
    public int IlO;
    public String MY;
    private vCE tV;
    private String vCE;

    public Bc(Cc cc) {
        this.Cc = cc;
        this.IlO = cc.IlO();
        this.MY = cc.EO();
        this.EO = cc.Cc().qvT();
        this.vCE = cc.tV();
        if (com.bytedance.sdk.component.adexpress.tV.EO() == 1) {
            this.tV = cc.Bc();
        } else {
            this.tV = cc.Cc();
        }
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            this.tV = cc.Cc();
        }
    }

    public int IlO() {
        return (int) this.tV.bWL();
    }

    public int MY() {
        return (int) this.tV.cl();
    }

    public int EO() {
        return (int) this.tV.ea();
    }

    public int tV() {
        return (int) this.tV.zPa();
    }

    public float Cc() {
        return this.tV.cL();
    }

    public String vCE() {
        if (this.IlO == 0) {
            if (!TextUtils.isEmpty(this.MY)) {
                return this.MY;
            }
            return this.EO.optString(com.bytedance.sdk.component.adexpress.tV.Bc.EO(com.bytedance.sdk.component.adexpress.tV.IlO()));
        }
        return "";
    }

    public int Bc() {
        return IlO(this.tV.oeT());
    }

    public int lEW() {
        String strAXM = this.tV.AXM();
        if ("left".equals(strAXM)) {
            return 17;
        }
        if ("center".equals(strAXM)) {
            return 4;
        }
        return "right".equals(strAXM) ? 3 : 2;
    }

    public int DmF() {
        int iLEW = lEW();
        if (iLEW == 4) {
            return 17;
        }
        return iLEW == 3 ? GravityCompat.END : GravityCompat.START;
    }

    public String NV() {
        int i = this.IlO;
        if (i == 2 || i == 13) {
            return this.MY;
        }
        return "";
    }

    public String EV() {
        if (this.IlO == 1) {
            return this.MY;
        }
        return "";
    }

    public String rp() {
        return this.vCE;
    }

    public double hp() {
        if (this.IlO == 11) {
            try {
                return !com.bytedance.sdk.component.adexpress.tV.MY() ? (int) r0 : Double.parseDouble(this.MY);
            } catch (NumberFormatException unused) {
            }
        }
        return -1.0d;
    }

    public double bWL() {
        return this.tV.es();
    }

    public float ea() {
        return this.tV.EV();
    }

    public int zPa() {
        return IlO(this.tV.tl());
    }

    public float cl() {
        return this.tV.rp();
    }

    public int cL() {
        return this.tV.ao();
    }

    public int es() {
        return this.tV.IRy();
    }

    public boolean xF() {
        return this.tV.XvI();
    }

    public String AXM() {
        return this.tV.kBB();
    }

    public void IlO(float f) {
        this.tV.IlO(f);
    }

    public boolean oeT() {
        return this.tV.HSR();
    }

    public int vAh() {
        return this.tV.AK();
    }

    public String kBB() {
        return this.tV.zLG();
    }

    public String pP() {
        return this.tV.NI();
    }

    public long tl() {
        return this.tV.dM();
    }

    public int OOq() {
        String strZLG = this.tV.zLG();
        if ("skip-with-time-skip-btn".equals(this.Cc.MY()) || "skip".equals(this.Cc.MY()) || TextUtils.equals("skip-with-countdowns-skip-btn", this.Cc.MY())) {
            return 6;
        }
        if (!"skip-with-time-countdown".equals(this.Cc.MY()) && !"skip-with-time".equals(this.Cc.MY())) {
            if (this.IlO == 10 && TextUtils.equals(this.tV.BS(), CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
                return 5;
            }
            if (VH() && zTS()) {
                return 0;
            }
            if (VH()) {
                return 7;
            }
            if ("feedback-dislike".equals(this.Cc.MY())) {
                return 3;
            }
            if (!TextUtils.isEmpty(strZLG) && !strZLG.equals("none")) {
                if (strZLG.equals("video") || (this.Cc.IlO() == 7 && TextUtils.equals(strZLG, "normal"))) {
                    return (com.bytedance.sdk.component.adexpress.tV.MY() && this.Cc.Cc() != null && this.Cc.Cc().xJ()) ? 11 : 4;
                }
                if (strZLG.equals("normal")) {
                    return 1;
                }
                return (strZLG.equals("creative") || "slide".equals(this.tV.BS())) ? 2 : 0;
            }
        }
        return 0;
    }

    private boolean VH() {
        return (com.bytedance.sdk.component.adexpress.tV.MY() && (this.Cc.MY().contains("logo-union") || this.Cc.MY().contains("logounion") || this.Cc.MY().contains("logoad"))) || "logo-union".equals(this.Cc.MY()) || "logounion".equals(this.Cc.MY()) || "logoad".equals(this.Cc.MY());
    }

    public int wPn() {
        return IlO(this.tV.vAh());
    }

    public double oc() {
        return this.tV.lEW();
    }

    public int vSq() {
        return this.tV.EO();
    }

    public int dY() {
        return this.tV.MY();
    }

    public int lMM() {
        return this.tV.Cc();
    }

    public int nvX() {
        return this.tV.tV();
    }

    public int YA() {
        return this.tV.DmF();
    }

    public String mmj() {
        return this.tV.NV();
    }

    public String DM() {
        return this.tV.BS();
    }

    private boolean zTS() {
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.MY) && this.MY.contains("adx:")) || EV.MY();
    }

    public static int IlO(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str)) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        if (str.equals("transparent")) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        if (str.startsWith("rgba") && (strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(f.f4369a)) != null) {
            try {
                if (strArrSplit.length == 4) {
                    return (((int) ((Float.parseFloat(strArrSplit[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(strArrSplit[0])) << 16) | (((int) Float.parseFloat(strArrSplit[1])) << 8) | ((int) Float.parseFloat(strArrSplit[2]));
                }
            } catch (NumberFormatException unused) {
                return 0;
            }
        }
        return ViewCompat.MEASURED_STATE_MASK;
    }

    public static float[] MY(String str) {
        String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(f.f4369a);
        if (strArrSplit != null && strArrSplit.length == 4) {
            return new float[]{Float.parseFloat(strArrSplit[0]), Float.parseFloat(strArrSplit[1]), Float.parseFloat(strArrSplit[2]), Float.parseFloat(strArrSplit[3])};
        }
        return new float[]{0.0f, 0.0f, 0.0f, 0.0f};
    }

    public boolean IlO(int i) {
        Cc cc = this.Cc;
        if (cc == null) {
            return false;
        }
        if (i == 1) {
            this.tV = cc.Bc();
        } else {
            this.tV = cc.Cc();
        }
        return this.tV != null;
    }

    public boolean zLG() {
        return this.tV.BO();
    }

    public int BS() {
        return this.tV.gm();
    }

    public int ssS() {
        return this.tV.dm();
    }

    public String gQ() {
        return this.tV.DM();
    }

    public boolean HSR() {
        return this.tV.jM();
    }

    public int AK() {
        return this.tV.Bc();
    }

    public int quf() {
        return this.tV.aP();
    }

    public int uvo() {
        return this.tV.QfH();
    }

    public int KC() {
        return this.tV.eeU();
    }

    public int Ea() {
        return this.tV.cJK();
    }

    public boolean Dxv() {
        return this.tV.BES();
    }

    public String fdM() {
        return this.tV.oc();
    }

    public String hL() {
        return this.tV.La();
    }

    public String Jz() {
        return this.tV.Os();
    }

    public boolean wD() {
        return this.tV.hp();
    }

    public boolean nm() {
        return this.tV.dY();
    }

    public String ii() {
        return this.tV.vSq();
    }

    public int HTA() {
        return this.tV.lMM();
    }

    public int Tx() {
        return this.tV.nvX();
    }

    public double pFe() {
        return this.tV.YA();
    }

    public double Hg() {
        return this.tV.mmj();
    }

    public int qz() {
        return this.tV.Aw();
    }

    public String qvT() {
        return this.tV.qyG();
    }

    public String ts() {
        return this.tV.tU();
    }

    public boolean BO() {
        return this.tV.OW();
    }

    public int dm() {
        return this.tV.vZk();
    }

    public int gm() {
        return this.tV.tN();
    }

    public int aa() {
        return this.tV.tf();
    }

    public boolean ED() {
        return this.tV.BES();
    }

    public String PTq() {
        return this.tV.pP();
    }
}
