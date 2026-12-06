package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import com.bytedance.adsdk.ugeno.core.NV;
import com.bytedance.adsdk.ugeno.tV.vCE;
import com.google.common.base.Ascii;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends com.bytedance.adsdk.ugeno.MY.IlO<com.bytedance.adsdk.ugeno.vCE.MY> implements com.bytedance.adsdk.ugeno.vCE.EO {
    private float Aw;
    private boolean BC;
    private boolean BES;
    private boolean BK;
    private JSONArray CQo;
    private int Ct;
    private float Fv;
    private boolean IK;
    private float IRy;
    private float KS;
    private boolean La;
    private int NI;
    private String NST;
    private String Os;
    private int QfH;
    private boolean TU;
    private boolean XfO;
    private float XvI;
    private float aP;
    private float ao;
    private float ct;
    private int dM;
    private String eDn;
    private int eeU;
    private float qyG;
    private float uF;
    private int xJ;

    public MY(Context context) {
        super(context);
        this.eeU = 0;
        this.BES = true;
        this.La = true;
        this.Aw = 500.0f;
        this.uF = 2000.0f;
        this.eDn = "slide";
        this.NST = "dot";
        this.aP = 8.0f;
        this.ao = 8.0f;
        this.XvI = 50.0f;
        this.IRy = 90.0f;
        this.BC = false;
        this.xJ = Color.parseColor("#666666");
        this.QfH = Color.parseColor("#ffffff");
        this.Os = "row";
        this.KS = 1.0f;
        this.qyG = 0.0f;
        this.Fv = 0.0f;
        this.ct = 0.0f;
        this.NI = 0;
        this.dM = 0;
        this.TU = true;
        this.BK = false;
        this.XfO = true;
        float fIlO = lEW.IlO(this.MY, 8.0f);
        this.aP = fIlO;
        this.ao = fIlO;
    }

    @Override // com.bytedance.adsdk.ugeno.MY.EO
    public View IlO() {
        this.Cc = new com.bytedance.adsdk.ugeno.vCE.MY(this.MY);
        ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).IlO((tV) this);
        return this.Cc;
    }

    @Override // com.bytedance.adsdk.ugeno.MY.IlO, com.bytedance.adsdk.ugeno.MY.EO
    public void MY() {
        super.MY();
        ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).EO((int) this.Aw).Cc(this.BK).IlO(this.NST).IlO(this.aP).MY(this.ao).EO(this.XvI).tV(this.IRy).MY(this.Os).IlO(this.eeU).MY().tV(this.BES).IlO(this.La).MY((int) this.Aw).tV((int) this.uF).MY(this.TU).EO(this.BC).vCE(this.xJ).Cc(this.QfH).lEW((int) this.Fv).DmF((int) this.ct).Bc((int) this.qyG).Cc(this.KS).EO(this.eDn).hp(this.dM);
        ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).setOnPageChangeListener(this);
        if (this.NI == 1) {
            Dxv();
        } else {
            Ea();
        }
        ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).EO();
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
            case -1593646704:
                if (str.equals("startIndex")) {
                    b = 0;
                }
                break;
            case -1575751020:
                if (str.equals("indicatorColor")) {
                    b = 1;
                }
                break;
            case -1560813342:
                if (str.equals("indicatorStyle")) {
                    b = 2;
                }
                break;
            case -1557466889:
                if (str.equals("indicatorWidth")) {
                    b = 3;
                }
                break;
            case -1469828074:
                if (str.equals("indicatorHeight")) {
                    b = 4;
                }
                break;
            case -1453344127:
                if (str.equals("nextMargin")) {
                    b = 5;
                }
                break;
            case -1367379379:
                if (str.equals("driveMode")) {
                    b = 6;
                }
                break;
            case -1306084975:
                if (str.equals("effect")) {
                    b = 7;
                }
                break;
            case -962590849:
                if (str.equals("direction")) {
                    b = 8;
                }
                break;
            case -855614293:
                if (str.equals("disableOnInteraction")) {
                    b = 9;
                }
                break;
            case -711999985:
                if (str.equals("indicator")) {
                    b = 10;
                }
                break;
            case -597162967:
                if (str.equals("indicatorX")) {
                    b = Ascii.VT;
                }
                break;
            case -597162966:
                if (str.equals("indicatorY")) {
                    b = Ascii.FF;
                }
                break;
            case -202057851:
                if (str.equals("previousMargin")) {
                    b = Ascii.CR;
                }
                break;
            case 3327652:
                if (str.equals("loop")) {
                    b = Ascii.SO;
                }
                break;
            case 95467907:
                if (str.equals("delay")) {
                    b = Ascii.SI;
                }
                break;
            case 109641799:
                if (str.equals("speed")) {
                    b = Ascii.DLE;
                }
                break;
            case 195414576:
                if (str.equals("indicatorDirection")) {
                    b = 17;
                }
                break;
            case 497874535:
                if (str.equals("allowTouchMove")) {
                    b = Ascii.DC2;
                }
                break;
            case 857882560:
                if (str.equals("pageCount")) {
                    b = 19;
                }
                break;
            case 1097821469:
                if (str.equals("pageMargin")) {
                    b = Ascii.DC4;
                }
                break;
            case 1196931001:
                if (str.equals("indicatorSelectedColor")) {
                    b = Ascii.NAK;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    b = Ascii.SYN;
                }
                break;
            case 1788817256:
                if (str.equals("dataList")) {
                    b = Ascii.ETB;
                }
                break;
        }
        switch (b) {
            case 0:
                this.dM = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0);
                break;
            case 1:
                this.xJ = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2, this.xJ);
                break;
            case 2:
                this.NST = str2;
                break;
            case 3:
                this.aP = lEW.IlO(this.MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 8.0f));
                break;
            case 4:
                this.ao = lEW.IlO(this.MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 8.0f));
                break;
            case 5:
                this.ct = lEW.IlO(this.MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case 6:
                this.NI = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0);
                break;
            case 7:
                this.eDn = str2;
                break;
            case 8:
                if (TextUtils.equals(str2, "vertical")) {
                    this.eeU = 1;
                } else {
                    this.eeU = 0;
                }
                break;
            case 9:
                this.BK = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, false);
                break;
            case 10:
                this.BC = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, false);
                break;
            case 11:
                this.XvI = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 50.0f);
                break;
            case 12:
                this.IRy = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 90.0f);
                break;
            case 13:
                this.Fv = lEW.IlO(this.MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case 14:
                this.BES = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, true);
                break;
            case 15:
                this.uF = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 2000.0f);
                break;
            case 16:
                this.Aw = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 500.0f);
                break;
            case 17:
                this.Os = str2;
                break;
            case 18:
                this.TU = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, true);
                break;
            case 19:
                this.KS = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 1.0f);
                break;
            case 20:
                this.qyG = lEW.IlO(this.MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case 21:
                this.QfH = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2, this.QfH);
                break;
            case 22:
                this.La = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, true);
                break;
            case 23:
                this.CQo = com.bytedance.adsdk.ugeno.Bc.MY.IlO(str2, (JSONArray) null);
                break;
        }
    }

    private void Ea() {
        if (this.IlO == null || this.IlO.isEmpty()) {
            return;
        }
        com.bytedance.adsdk.ugeno.MY.EO<View> eo = this.IlO.get(0);
        if (this.CQo == null) {
            return;
        }
        for (int i = 0; i < this.CQo.length(); i++) {
            NV nv = new NV(this.MY);
            IlO(nv);
            nv.IlO(this.cJK);
            try {
                JSONObject jSONObjectOptJSONObject = this.CQo.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("$chunk")) {
                        this.tV.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        this.tV.put("$item", jSONObjectOptJSONObject);
                    }
                    ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).IlO(nv.IlO(eo.wPn(), this.tV, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void Dxv() {
        for (int i = 0; i < this.IlO.size(); i++) {
            com.bytedance.adsdk.ugeno.MY.EO<View> eo = this.IlO.get(i);
            if (eo != null) {
                NV nv = new NV(this.MY);
                IlO(nv);
                nv.IlO(this.cJK);
                ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).IlO(nv.IlO(eo.wPn(), this.tV, (JSONObject) null));
            }
        }
    }

    private int fdM() {
        if (this.NI == 1) {
            if (this.IlO != null) {
                return this.IlO.size();
            }
            return 0;
        }
        JSONArray jSONArray = this.CQo;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    public void EO() {
        ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).hp(((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).getCurrentItem() + 1);
    }

    public void tV() {
        ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).hp(((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).getCurrentItem() - 1);
    }

    public void IlO(int i) {
        if (((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).getCurrentItem() != i) {
            ((com.bytedance.adsdk.ugeno.vCE.MY) this.Cc).hp(i);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.vCE.EO
    public void IlO(boolean z, int i, float f, int i2) {
        Log.d("BaseSwiper", "onPageScrolled: loop=" + z + "; position=" + i + "; positionOffset=" + f + "; positionOffsetPixels=" + i2);
        IlO(z, i, f);
    }

    @Override // com.bytedance.adsdk.ugeno.vCE.EO
    public void IlO(boolean z, int i, int i2, boolean z2, boolean z3) {
        if (this.Ct != i) {
            Bc(i);
            lEW(i);
            this.Ct = i;
        }
        Log.d("BaseSwiper", "onPageSelected: loop=" + z + "; position=" + i + "; loopPosition=" + i2 + "; isFirst=" + z2 + "; isLast=" + z3);
    }

    @Override // com.bytedance.adsdk.ugeno.vCE.EO
    public void IlO(boolean z, int i) {
        if (i == 0) {
            if (!z) {
                this.XfO = true;
            }
            this.IK = false;
        } else if (i == 1) {
            this.IK = true;
        }
        Log.d("BaseSwiper", "onPageScrollStateChanged: loop=" + z + "; state=" + i);
    }

    private void Bc(int i) {
        if (this.vZk == null) {
            return;
        }
        if (this.Ct == 0 && i == fdM() - 1) {
            this.vZk.IlO("SwiperView://reloop", 1);
            Log.d("BaseSwiper", "onPageSelected: reloop monitor FIRST_TO_LAST");
        }
        if (this.Ct == fdM() - 1 && i == 0) {
            this.vZk.IlO("SwiperView://reloop", 0);
            Log.d("BaseSwiper", "onPageSelected: reloop monitor LAST_TO_FIRST");
        }
    }

    private void lEW(int i) {
        if (this.vZk == null) {
            return;
        }
        this.vZk.IlO("SwiperView://slide", Integer.valueOf(this.Ct), Integer.valueOf(i), Integer.valueOf(!this.IK ? 1 : 0));
    }

    private void IlO(boolean z, int i, float f) {
        if (this.vZk != null && !z && i == fdM() - 1 && f == 0.0f && this.XfO) {
            this.vZk.IlO("SwiperView://finish", new Object[0]);
            Log.d("BaseSwiper", "onPageScrolled: finish monitor");
            this.XfO = false;
        }
    }

    private void IlO(NV nv) {
        if (this.BK) {
            nv.IlO(new com.bytedance.adsdk.ugeno.core.Cc() { // from class: com.bytedance.adsdk.ugeno.MY.1
                @Override // com.bytedance.adsdk.ugeno.core.Cc
                public void IlO(com.bytedance.adsdk.ugeno.MY.EO eo, String str, List<vCE.IlO> list) {
                    if ((TextUtils.equals(str, "tap") || TextUtils.equals(str, "slide") || TextUtils.equals(str, "touchStart") || TextUtils.equals(str, "touchEnd")) && MY.this.Cc != null) {
                        ((com.bytedance.adsdk.ugeno.vCE.MY) MY.this.Cc).vCE();
                    }
                }
            });
        }
    }
}
