package com.bytedance.sdk.component.adexpress.dynamic.tV;

import com.facebook.react.uimanager.ViewProps;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.io.encoding.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class vCE {
    private int AK;
    private String AXM;
    private int Aw;
    private int BC;
    private JSONObject BES;
    private String BK;
    private int BO;
    private int BS;
    private float Bc;
    private boolean CQo;
    private boolean Cc;
    private int DM;
    private float DmF;
    private String Dxv;
    private int ED;
    private float EO;
    private double EV;
    private int Ea;
    private int Fv;
    private double HSR;
    private int HTA;
    private int Hg;
    private int IRy;
    private float IlO;
    private boolean Jz;
    private boolean KC;
    private String KS;
    private int KT;
    private JSONObject La;
    private float MY;
    private String NI;
    private JSONObject NST;
    private float NV;
    private int OOq;
    private boolean OW;
    private boolean Os;
    private int PTq;
    private int QfH;
    private long TU = -1;
    private boolean Tx;
    private int VH;
    private String XfO;
    private int XvI;
    private String YA;
    private int aP;
    private boolean aa;
    private int ao;
    private String bWL;
    private int cJK;
    private String cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private String f5356cl;
    private int ct;
    private String dM;
    private String dY;
    private String dm;
    private boolean eDn;
    private String ea;
    private double eeU;
    private String es;
    private boolean fdM;
    private int gQ;
    private String gm;
    private boolean hL;
    private String hp;
    private JSONObject ii;
    private boolean jM;
    private String kBB;
    private float lEW;
    private String lMM;
    private boolean mmj;
    private String nm;
    private String nvX;
    private double oc;
    private String oeT;
    private int pFe;
    private boolean pP;
    private boolean quf;
    private int qvT;
    private int qyG;
    private int qz;
    private double rp;
    private int ssS;
    private boolean tN;
    private int tU;
    private float tV;
    private boolean tf;
    private int tl;
    private int ts;
    private String uF;
    private int uI;
    private int uvo;
    private String vAh;
    private float vCE;
    private String vSq;
    private int vZk;
    private boolean wD;
    private double wPn;
    private String xF;
    private String xJ;
    private int zLG;
    private String zPa;
    private List<IlO> zTS;

    public static vCE IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        vCE vce = new vCE();
        vce.MY(jSONObject.optString("adType", "embeded"));
        vce.ea(jSONObject.optString("clickArea", "creative"));
        vce.zPa(jSONObject.optString("clickTigger", CampaignEx.JSON_NATIVE_VIDEO_CLICK));
        vce.EO(jSONObject.optString("fontFamily", "PingFangSC"));
        vce.tV(jSONObject.optString("textAlign", "left"));
        vce.Cc(jSONObject.optString("color", "#999999"));
        vce.vCE(jSONObject.optString("bgColor", "transparent"));
        vce.Bc(jSONObject.optString("bgImgUrl", ""));
        vce.OOq(jSONObject.optString("bgImgData", ""));
        vce.lEW(jSONObject.optString(ViewProps.BORDER_COLOR, "#000000"));
        vce.DmF(jSONObject.optString("borderStyle", "solid"));
        vce.NV(jSONObject.optString("heightMode", "auto"));
        vce.EV(jSONObject.optString("widthMode", "fixed"));
        vce.rp(jSONObject.optString("interactText", ""));
        vce.EO(jSONObject.optBoolean("isShowBgControl", false));
        vce.hp(jSONObject.optString("interactBgColor", ""));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("interactPosition");
        if (jSONObjectOptJSONObject != null) {
            vce.Bc(jSONObjectOptJSONObject.optInt(ViewProps.TRANSLATE_Y, 0));
            vce.lEW(jSONObjectOptJSONObject.optInt(ViewProps.TRANSLATE_X, 0));
            vce.tV(jSONObjectOptJSONObject.optDouble("scaleX", 0.0d));
            vce.Cc(jSONObjectOptJSONObject.optDouble("scaleY", 0.0d));
        }
        vce.bWL(jSONObject.optString("interactType", ""));
        vce.Cc(jSONObject.optInt("interactSlideDirection", -1));
        vce.cl(jSONObject.optString("justifyHorizontal", "space-around"));
        vce.cL(jSONObject.optString("justifyVertical", "flex-start"));
        vce.MY(jSONObject.optDouble("timingStart"));
        vce.EO(jSONObject.optDouble("timingEnd"));
        vce.tV((float) jSONObject.optDouble("width", 0.0d));
        vce.EO((float) jSONObject.optDouble("height", 0.0d));
        vce.IlO((float) jSONObject.optDouble(ViewProps.BORDER_RADIUS, 0.0d));
        vce.MY((float) jSONObject.optDouble("borderSize", 0.0d));
        vce.MY(jSONObject.optBoolean("interactValidate", false));
        vce.DmF((float) jSONObject.optDouble("fontSize", 0.0d));
        vce.Cc((float) jSONObject.optDouble(ViewProps.PADDING_BOTTOM, 0.0d));
        vce.vCE((float) jSONObject.optDouble(ViewProps.PADDING_LEFT, 0.0d));
        vce.Bc((float) jSONObject.optDouble(ViewProps.PADDING_RIGHT, 0.0d));
        vce.lEW((float) jSONObject.optDouble(ViewProps.PADDING_TOP, 0.0d));
        vce.tV(jSONObject.optBoolean("lineFeed", false));
        vce.DmF(jSONObject.optInt("lineCount", 0));
        vce.vCE(jSONObject.optDouble(ViewProps.LINE_HEIGHT, 1.2d));
        vce.bWL(jSONObject.optInt(ViewProps.LETTER_SPACING, 0));
        vce.Cc(jSONObject.optBoolean("isDataFixed", false));
        vce.ea(jSONObject.optInt("fontWeight"));
        vce.vCE(jSONObject.optBoolean("lineLimit"));
        vce.zPa(jSONObject.optInt(ViewProps.POSITION));
        vce.es(jSONObject.optString("align"));
        vce.Bc(jSONObject.optBoolean("useLeft"));
        vce.lEW(jSONObject.optBoolean("useRight"));
        vce.DmF(jSONObject.optBoolean("useTop"));
        vce.NV(jSONObject.optBoolean("useBottom"));
        vce.xF(jSONObject.optString("data"));
        vce.MY(jSONObject.optJSONObject("i18n"));
        vce.rp(jSONObject.optInt(ViewProps.MARGIN_LEFT));
        vce.hp(jSONObject.optInt(ViewProps.MARGIN_RIGHT));
        vce.NV(jSONObject.optInt(ViewProps.MARGIN_TOP));
        vce.EV(jSONObject.optInt(ViewProps.MARGIN_BOTTOM));
        vce.cl(jSONObject.optInt("tagMaxCount"));
        vce.EV(jSONObject.optBoolean("allowTextFlow"));
        vce.cL(jSONObject.optInt("textFlowType"));
        vce.es(jSONObject.optInt("textFlowDuration"));
        vce.xF(jSONObject.optInt("left"));
        vce.AXM(jSONObject.optInt("right"));
        vce.oeT(jSONObject.optInt("top"));
        vce.vAh(jSONObject.optInt(ViewProps.BOTTOM));
        vce.AXM(jSONObject.optString(ViewProps.ALIGN_ITEMS, "flex-start"));
        vce.oeT(jSONObject.optString("direction", ""));
        vce.IlO(jSONObject.optBoolean("loop", false));
        vce.kBB(jSONObject.optInt(ViewProps.Z_INDEX));
        vce.oc(jSONObject.optInt("interactVisibleTime"));
        vce.pP(jSONObject.optInt("interactHiddenTime"));
        vce.hp(jSONObject.optBoolean("interactEnableMask"));
        vce.bWL(jSONObject.optBoolean("interactWontHide"));
        vce.IlO(jSONObject.optString("bgGradient"));
        vce.dY(jSONObject.optInt("areaType"));
        vce.lMM(jSONObject.optInt("interactSlideThreshold", 0));
        vce.mmj(jSONObject.optInt("interactBottomDistance", com.bytedance.sdk.component.adexpress.tV.MY() ? 0 : 120));
        vce.cL(jSONObject.optBoolean("openPlayableLandingPage", false));
        vce.EO(jSONObject.optJSONObject("video"));
        vce.tV(jSONObject.optJSONObject("image"));
        vce.nvX(jSONObject.optInt("borderShadowExtent"));
        vce.ea(jSONObject.optBoolean("bgGauseBlur"));
        vce.YA(jSONObject.optInt("bgGauseBlurRadius"));
        vce.zPa(jSONObject.optBoolean("showTimeProgress", false));
        vce.cl(jSONObject.optBoolean("showPlayButton", false));
        vce.IlO(jSONObject.optDouble("bgColorCg", 0.0d));
        vce.vCE(jSONObject.optInt("bgMaterialCenterCalcColor", 0));
        vce.MY(jSONObject.optInt(ViewProps.BORDER_TOP_LEFT_RADIUS, 0));
        vce.IlO(jSONObject.optInt(ViewProps.BORDER_TOP_RIGHT_RADIUS, 0));
        vce.tV(jSONObject.optInt(ViewProps.BORDER_BOTTOM_LEFT_RADIUS, 0));
        vce.EO(jSONObject.optInt(ViewProps.BORDER_BOTTOM_RIGHT_RADIUS, 0));
        vce.Cc(jSONObject.optJSONObject("interactI18n"));
        vce.kBB(jSONObject.optString("imageObjectFit"));
        vce.pP(jSONObject.optString("interactTitle"));
        vce.vSq(jSONObject.optInt("interactTextPositionTop"));
        vce.vAh(jSONObject.optString("imageLottieTosPath"));
        vce.rp(jSONObject.optBoolean("animationsLoop"));
        vce.tl(jSONObject.optInt("lottieAppNameMaxLength"));
        vce.wPn(jSONObject.optInt("lottieAdDescMaxLength"));
        vce.OOq(jSONObject.optInt("lottieAdTitleMaxLength"));
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("animations");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    IlO ilO = new IlO();
                    ilO.EO(jSONObject2.optString("animationType"));
                    ilO.IlO(jSONObject2.optDouble("animationDuration"));
                    ilO.MY(jSONObject2.optDouble("animationScaleX"));
                    ilO.EO(jSONObject2.optDouble("animationScaleY"));
                    ilO.tV(jSONObject2.optString("animationTimeFunction"));
                    ilO.tV(jSONObject2.optDouble("animationDelay"));
                    ilO.vCE(jSONObject2.optInt("animationIterationCount"));
                    ilO.Cc(jSONObject2.optString("animationDirection"));
                    ilO.Cc(jSONObject2.optDouble("animationInterval"));
                    ilO.IlO(jSONObject2.optInt("animationBorderWidth"));
                    ilO.IlO(jSONObject2.optLong("key"));
                    ilO.MY(jSONObject2.optInt("animationEffectWidth"));
                    ilO.EO(jSONObject2.optInt("animationSwing", 1));
                    ilO.tV(jSONObject2.optInt("animationTranslateX"));
                    ilO.Cc(jSONObject2.optInt("animationTranslateY"));
                    ilO.MY(jSONObject2.optString("animationRippleBackgroundColor"));
                    ilO.IlO(jSONObject2.optString("animationScaleDirection"));
                    ilO.Bc(jSONObject2.optInt("animationFadeStart"));
                    ilO.lEW(jSONObject2.optInt("animationFadeEnd"));
                    ilO.vCE(jSONObject2.optString("animationFillMode"));
                    ilO.DmF(jSONObject2.optInt("animationBounceHeight"));
                    if (vce.es() > 0.0d) {
                        ilO.tV(ilO.bWL() + vce.es());
                    }
                    arrayList.add(ilO);
                }
                vce.IlO(arrayList);
            }
            if (jSONObject.has("triggerSlideMinDistance")) {
                vce.tl(jSONObject.optString("triggerSlideDirection", "0"));
                vce.IlO(jSONObject.optLong("triggerSlideMinDistance", 0L));
            }
        } catch (Exception unused) {
        }
        return vce;
    }

    public boolean IlO() {
        return this.aa;
    }

    public void IlO(boolean z) {
        this.aa = z;
    }

    public int MY() {
        return this.ao;
    }

    public void IlO(int i) {
        this.ao = i;
    }

    public int EO() {
        return this.XvI;
    }

    public void MY(int i) {
        this.XvI = i;
    }

    public int tV() {
        return this.IRy;
    }

    public void EO(int i) {
        this.IRy = i;
    }

    public int Cc() {
        return this.BC;
    }

    public void tV(int i) {
        this.BC = i;
    }

    public JSONObject vCE() {
        return this.NST;
    }

    public int Bc() {
        return this.Aw;
    }

    public void Cc(int i) {
        this.Aw = i;
    }

    public double lEW() {
        return this.eeU;
    }

    public void IlO(double d) {
        this.eeU = d;
    }

    public int DmF() {
        return this.aP;
    }

    public void vCE(int i) {
        this.aP = i;
    }

    public String NV() {
        return this.XfO;
    }

    public void IlO(String str) {
        this.XfO = str;
    }

    public float EV() {
        return this.IlO;
    }

    public void IlO(float f) {
        this.IlO = f;
    }

    public float rp() {
        return this.MY;
    }

    public void MY(float f) {
        this.MY = f;
    }

    public void EO(float f) {
        this.EO = f;
    }

    public void tV(float f) {
        this.tV = f;
    }

    public boolean hp() {
        return this.Cc;
    }

    public void MY(boolean z) {
        this.Cc = z;
    }

    public float bWL() {
        return this.vCE;
    }

    public void Cc(float f) {
        this.vCE = f;
    }

    public float ea() {
        return this.Bc;
    }

    public void vCE(float f) {
        this.Bc = f;
    }

    public float zPa() {
        return this.lEW;
    }

    public void Bc(float f) {
        this.lEW = f;
    }

    public float cl() {
        return this.DmF;
    }

    public void lEW(float f) {
        this.DmF = f;
    }

    public float cL() {
        return this.NV;
    }

    public void DmF(float f) {
        this.NV = f;
    }

    public double es() {
        return this.EV;
    }

    public void MY(double d) {
        this.EV = d;
    }

    public double xF() {
        return this.rp;
    }

    public void EO(double d) {
        this.rp = d;
    }

    public void MY(String str) {
        this.hp = str;
    }

    public void EO(String str) {
        this.bWL = str;
    }

    public String AXM() {
        return this.ea;
    }

    public void tV(String str) {
        this.ea = str;
    }

    public String oeT() {
        return this.zPa;
    }

    public void Cc(String str) {
        this.zPa = str;
    }

    public String vAh() {
        return this.f5356cl;
    }

    public void vCE(String str) {
        this.f5356cl = str;
    }

    public void Bc(String str) {
        this.cL = str;
    }

    public String kBB() {
        return this.cL;
    }

    private void OOq(String str) {
        this.BK = str;
    }

    public String pP() {
        return this.BK;
    }

    public String tl() {
        return this.es;
    }

    public void lEW(String str) {
        this.es = str;
    }

    public void DmF(String str) {
        this.xF = str;
    }

    public String OOq() {
        return this.AXM;
    }

    public void NV(String str) {
        this.AXM = str;
    }

    public String wPn() {
        return this.oeT;
    }

    public void EV(String str) {
        this.oeT = str;
    }

    public String oc() {
        return this.vAh;
    }

    public void rp(String str) {
        this.vAh = str;
    }

    public String vSq() {
        return this.kBB;
    }

    public void hp(String str) {
        this.kBB = str;
    }

    public boolean dY() {
        return this.pP;
    }

    public void EO(boolean z) {
        this.pP = z;
    }

    public int lMM() {
        return this.tl;
    }

    public void Bc(int i) {
        this.tl = i;
    }

    public int nvX() {
        return this.OOq;
    }

    public void lEW(int i) {
        this.OOq = i;
    }

    public double YA() {
        return this.wPn;
    }

    public void tV(double d) {
        this.wPn = d;
    }

    public double mmj() {
        return this.oc;
    }

    public void Cc(double d) {
        this.oc = d;
    }

    public String DM() {
        return this.vSq;
    }

    public void bWL(String str) {
        this.vSq = str;
    }

    public String zLG() {
        return this.dY;
    }

    public void ea(String str) {
        this.dY = str;
    }

    public String BS() {
        return this.lMM;
    }

    public void zPa(String str) {
        this.lMM = str;
    }

    public String ssS() {
        return this.nvX;
    }

    public void cl(String str) {
        this.nvX = str;
    }

    public String gQ() {
        return this.YA;
    }

    public void cL(String str) {
        this.YA = str;
    }

    public boolean HSR() {
        return this.mmj;
    }

    public void tV(boolean z) {
        this.mmj = z;
    }

    public void DmF(int i) {
        this.DM = i;
    }

    public int AK() {
        return this.DM;
    }

    public int quf() {
        return this.zLG;
    }

    public void NV(int i) {
        this.zLG = i;
    }

    public int uvo() {
        return this.BS;
    }

    public void EV(int i) {
        this.BS = i;
    }

    public int KC() {
        return this.ssS;
    }

    public void rp(int i) {
        this.ssS = i;
    }

    public int Ea() {
        return this.gQ;
    }

    public void hp(int i) {
        this.gQ = i;
    }

    public double Dxv() {
        return this.HSR;
    }

    public void vCE(double d) {
        this.HSR = d;
    }

    public int fdM() {
        return this.AK;
    }

    public void bWL(int i) {
        this.AK = i;
    }

    public boolean hL() {
        return this.quf;
    }

    public void Cc(boolean z) {
        this.quf = z;
    }

    public int Jz() {
        return this.uvo;
    }

    public void ea(int i) {
        this.uvo = i;
    }

    public boolean wD() {
        return this.KC;
    }

    public void vCE(boolean z) {
        this.KC = z;
    }

    public int nm() {
        return this.Ea;
    }

    public void zPa(int i) {
        this.Ea = i;
    }

    public String ii() {
        return this.Dxv;
    }

    public void es(String str) {
        this.Dxv = str;
    }

    public boolean HTA() {
        return this.fdM;
    }

    public void Bc(boolean z) {
        this.fdM = z;
    }

    public boolean Tx() {
        return this.hL;
    }

    public void lEW(boolean z) {
        this.hL = z;
    }

    public boolean pFe() {
        return this.Jz;
    }

    public void DmF(boolean z) {
        this.Jz = z;
    }

    public boolean Hg() {
        return this.wD;
    }

    public void NV(boolean z) {
        this.wD = z;
    }

    public String qz() {
        return this.nm;
    }

    public void xF(String str) {
        this.nm = str;
    }

    public void MY(JSONObject jSONObject) {
        this.ii = jSONObject;
    }

    public JSONObject qvT() {
        return this.ii;
    }

    public int ts() {
        return this.HTA;
    }

    public void cl(int i) {
        this.HTA = i;
    }

    public boolean BO() {
        return this.Tx;
    }

    public void EV(boolean z) {
        this.Tx = z;
    }

    public int dm() {
        return this.pFe;
    }

    public void cL(int i) {
        this.pFe = i;
    }

    public int gm() {
        return this.Hg;
    }

    public void es(int i) {
        this.Hg = i;
    }

    public int aa() {
        return this.qz;
    }

    public void xF(int i) {
        this.qz = i;
    }

    public int ED() {
        return this.qvT;
    }

    public void AXM(int i) {
        this.qvT = i;
    }

    public int PTq() {
        return this.ts;
    }

    public void oeT(int i) {
        this.ts = i;
    }

    public int VH() {
        return this.BO;
    }

    public void vAh(int i) {
        this.BO = i;
    }

    public String zTS() {
        return this.dm;
    }

    public void AXM(String str) {
        this.dm = str;
    }

    public String KT() {
        return this.gm;
    }

    public void oeT(String str) {
        this.gm = str;
    }

    public int uI() {
        return this.ED;
    }

    public void kBB(int i) {
        this.ED = i;
    }

    public int cJK() {
        return this.PTq;
    }

    public void pP(int i) {
        this.PTq = i;
    }

    public String tU() {
        return this.KS;
    }

    public void vAh(String str) {
        this.KS = str;
    }

    public boolean OW() {
        return this.CQo;
    }

    public void rp(boolean z) {
        this.CQo = z;
    }

    public int tf() {
        return this.qyG;
    }

    public void tl(int i) {
        this.qyG = i;
    }

    public int tN() {
        return this.Fv;
    }

    public void OOq(int i) {
        this.Fv = i;
    }

    public int vZk() {
        return this.ct;
    }

    public void wPn(int i) {
        this.ct = i;
    }

    public boolean jM() {
        return this.Os;
    }

    public void hp(boolean z) {
        this.Os = z;
    }

    public int eeU() {
        return this.VH;
    }

    public void oc(int i) {
        this.VH = i;
    }

    public void bWL(boolean z) {
        this.eDn = z;
    }

    public boolean BES() {
        return this.eDn;
    }

    public void kBB(String str) {
        this.xJ = str;
    }

    public String La() {
        return this.xJ;
    }

    public void vSq(int i) {
        this.QfH = i;
    }

    public int Aw() {
        return this.QfH;
    }

    public List<IlO> uF() {
        return this.zTS;
    }

    public int eDn() {
        List<IlO> list = this.zTS;
        if (list == null) {
            return 0;
        }
        for (IlO ilO : list) {
            if ("translate".equals(ilO.DmF()) && ilO.Bc() < 0) {
                return -ilO.Bc();
            }
        }
        return 0;
    }

    public void IlO(List<IlO> list) {
        this.zTS = list;
    }

    public int NST() {
        return this.KT;
    }

    public void dY(int i) {
        this.KT = i;
    }

    public int aP() {
        return this.uI;
    }

    public void lMM(int i) {
        this.uI = i;
    }

    public int ao() {
        return this.cJK;
    }

    public void nvX(int i) {
        this.cJK = i;
    }

    public boolean XvI() {
        return this.OW;
    }

    public void ea(boolean z) {
        this.OW = z;
    }

    public int IRy() {
        return this.tU;
    }

    public void YA(int i) {
        this.tU = i;
    }

    public boolean BC() {
        return this.tf;
    }

    public void zPa(boolean z) {
        this.tf = z;
    }

    public boolean xJ() {
        return this.tN;
    }

    public void cl(boolean z) {
        this.tN = z;
    }

    public int QfH() {
        return this.vZk;
    }

    public void mmj(int i) {
        this.vZk = i;
    }

    public String Os() {
        return this.uF;
    }

    public boolean KS() {
        return this.jM;
    }

    public void cL(boolean z) {
        this.jM = z;
    }

    public void EO(JSONObject jSONObject) {
        this.BES = jSONObject;
    }

    public JSONObject CQo() {
        return this.La;
    }

    public void tV(JSONObject jSONObject) {
        this.La = jSONObject;
    }

    public void Cc(JSONObject jSONObject) {
        this.NST = jSONObject;
    }

    public String qyG() {
        return this.NI;
    }

    public void pP(String str) {
        this.NI = str;
    }

    public void Fv() {
        IlO(this, this.BES);
    }

    public void ct() {
        IlO(this, this.La);
    }

    public String NI() {
        return this.dM;
    }

    public void tl(String str) {
        this.dM = str;
    }

    public long dM() {
        return this.TU;
    }

    public void IlO(long j) {
        this.TU = j;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void IlO(vCE vce, JSONObject jSONObject) {
        if (vce == null || jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            next.hashCode();
            byte b = -1;
            switch (next.hashCode()) {
                case -2067713583:
                    if (next.equals("isShowBgControl")) {
                        b = 0;
                    }
                    break;
                case -1965619659:
                    if (next.equals("clickArea")) {
                        b = 1;
                    }
                    break;
                case -1912831834:
                    if (next.equals("triggerSlideDirection")) {
                        b = 2;
                    }
                    break;
                case -1885934767:
                    if (next.equals("bgImgUrl")) {
                        b = 3;
                    }
                    break;
                case -1822062213:
                    if (next.equals("lineCount")) {
                        b = 4;
                    }
                    break;
                case -1821293778:
                    if (next.equals("openPlayableLandingPage")) {
                        b = 5;
                    }
                    break;
                case -1813937113:
                    if (next.equals("lineLimit")) {
                        b = 6;
                    }
                    break;
                case -1578250488:
                    if (next.equals("interactBgColor")) {
                        b = 7;
                    }
                    break;
                case -1501175880:
                    if (next.equals(ViewProps.PADDING_LEFT)) {
                        b = 8;
                    }
                    break;
                case -1422965251:
                    if (next.equals("adType")) {
                        b = 9;
                    }
                    break;
                case -1383228885:
                    if (next.equals(ViewProps.BOTTOM)) {
                        b = 10;
                    }
                    break;
                case -1224696685:
                    if (next.equals("fontFamily")) {
                        b = Ascii.VT;
                    }
                    break;
                case -1221029593:
                    if (next.equals("height")) {
                        b = Ascii.FF;
                    }
                    break;
                case -1065511464:
                    if (next.equals("textAlign")) {
                        b = Ascii.CR;
                    }
                    break;
                case -1063257157:
                    if (next.equals(ViewProps.ALIGN_ITEMS)) {
                        b = Ascii.SO;
                    }
                    break;
                case -1046708884:
                    if (next.equals("interactValidate")) {
                        b = Ascii.SI;
                    }
                    break;
                case -1044792121:
                    if (next.equals(ViewProps.MARGIN_TOP)) {
                        b = Ascii.DLE;
                    }
                    break;
                case -1019884910:
                    if (next.equals("useBottom")) {
                        b = 17;
                    }
                    break;
                case -1005195314:
                    if (next.equals("triggerSlideMinDistance")) {
                        b = Ascii.DC2;
                    }
                    break;
                case -962590849:
                    if (next.equals("direction")) {
                        b = 19;
                    }
                    break;
                case -912366651:
                    if (next.equals("tagMaxCount")) {
                        b = Ascii.DC4;
                    }
                    break;
                case -848877971:
                    if (next.equals("interactHiddenTime")) {
                        b = Ascii.NAK;
                    }
                    break;
                case -836058546:
                    if (next.equals("useTop")) {
                        b = Ascii.SYN;
                    }
                    break;
                case -734428249:
                    if (next.equals("fontWeight")) {
                        b = Ascii.ETB;
                    }
                    break;
                case -731417480:
                    if (next.equals(ViewProps.Z_INDEX)) {
                        b = Ascii.CAN;
                    }
                    break;
                case -709393864:
                    if (next.equals("timingStart")) {
                        b = Ascii.EM;
                    }
                    break;
                case -515807685:
                    if (next.equals(ViewProps.LINE_HEIGHT)) {
                        b = Ascii.SUB;
                    }
                    break;
                case -321658193:
                    if (next.equals("textFlowDuration")) {
                        b = Ascii.ESC;
                    }
                    break;
                case -295409451:
                    if (next.equals("useRight")) {
                        b = Ascii.FS;
                    }
                    break;
                case -289173127:
                    if (next.equals(ViewProps.MARGIN_BOTTOM)) {
                        b = Ascii.GS;
                    }
                    break;
                case -204859874:
                    if (next.equals("bgColor")) {
                        b = Ascii.RS;
                    }
                    break;
                case -148259282:
                    if (next.equals("useLeft")) {
                        b = Ascii.US;
                    }
                    break;
                case -51738487:
                    if (next.equals("widthMode")) {
                        b = 32;
                    }
                    break;
                case 115029:
                    if (next.equals("top")) {
                        b = 33;
                    }
                    break;
                case 3076010:
                    if (next.equals("data")) {
                        b = 34;
                    }
                    break;
                case 3317767:
                    if (next.equals("left")) {
                        b = 35;
                    }
                    break;
                case 3327652:
                    if (next.equals("loop")) {
                        b = 36;
                    }
                    break;
                case 90130308:
                    if (next.equals(ViewProps.PADDING_TOP)) {
                        b = 37;
                    }
                    break;
                case 92903173:
                    if (next.equals("align")) {
                        b = 38;
                    }
                    break;
                case 94842723:
                    if (next.equals("color")) {
                        b = 39;
                    }
                    break;
                case 108511772:
                    if (next.equals("right")) {
                        b = 40;
                    }
                    break;
                case 113126854:
                    if (next.equals("width")) {
                        b = 41;
                    }
                    break;
                case 164611121:
                    if (next.equals("timingEnd")) {
                        b = 42;
                    }
                    break;
                case 202355100:
                    if (next.equals(ViewProps.PADDING_BOTTOM)) {
                        b = 43;
                    }
                    break;
                case 247204452:
                    if (next.equals("allowTextFlow")) {
                        b = 44;
                    }
                    break;
                case 302841174:
                    if (next.equals("interactWontHide")) {
                        b = 45;
                    }
                    break;
                case 365601008:
                    if (next.equals("fontSize")) {
                        b = 46;
                    }
                    break;
                case 428975654:
                    if (next.equals("justifyVertical")) {
                        b = 47;
                    }
                    break;
                case 439444041:
                    if (next.equals("interactVisibleTime")) {
                        b = 48;
                    }
                    break;
                case 713848971:
                    if (next.equals(ViewProps.PADDING_RIGHT)) {
                        b = 49;
                    }
                    break;
                case 722830999:
                    if (next.equals(ViewProps.BORDER_COLOR)) {
                        b = 50;
                    }
                    break;
                case 737768677:
                    if (next.equals("borderStyle")) {
                        b = 51;
                    }
                    break;
                case 747804969:
                    if (next.equals(ViewProps.POSITION)) {
                        b = 52;
                    }
                    break;
                case 791643104:
                    if (next.equals("isDataFixed")) {
                        b = 53;
                    }
                    break;
                case 975087886:
                    if (next.equals(ViewProps.MARGIN_RIGHT)) {
                        b = 54;
                    }
                    break;
                case 1110826708:
                    if (next.equals("justifyHorizontal")) {
                        b = 55;
                    }
                    break;
                case 1122368895:
                    if (next.equals("interactPosition")) {
                        b = 56;
                    }
                    break;
                case 1188229042:
                    if (next.equals("lineFeed")) {
                        b = 57;
                    }
                    break;
                case 1332036739:
                    if (next.equals("interactText")) {
                        b = 58;
                    }
                    break;
                case 1332055696:
                    if (next.equals("interactType")) {
                        b = 59;
                    }
                    break;
                case 1349188574:
                    if (next.equals(ViewProps.BORDER_RADIUS)) {
                        b = 60;
                    }
                    break;
                case 1360828714:
                    if (next.equals("clickTigger")) {
                        b = Base64.padSymbol;
                    }
                    break;
                case 1490178922:
                    if (next.equals("heightMode")) {
                        b = 62;
                    }
                    break;
                case 1761274325:
                    if (next.equals("textFlowType")) {
                        b = 63;
                    }
                    break;
                case 1824903757:
                    if (next.equals("borderSize")) {
                        b = SignedBytes.MAX_POWER_OF_TWO;
                    }
                    break;
                case 1970934485:
                    if (next.equals(ViewProps.MARGIN_LEFT)) {
                        b = 65;
                    }
                    break;
                case 2111078717:
                    if (next.equals(ViewProps.LETTER_SPACING)) {
                        b = 66;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    vce.EO(jSONObject.optBoolean(next, false));
                    break;
                case 1:
                    vce.ea(jSONObject.optString(next));
                    break;
                case 2:
                    vce.tl(jSONObject.optString(next));
                    break;
                case 3:
                    vce.Bc(jSONObject.optString(next));
                    break;
                case 4:
                    vce.DmF(jSONObject.optInt(next));
                    break;
                case 5:
                    vce.cL(jSONObject.optBoolean(next));
                    break;
                case 6:
                    vce.vCE(jSONObject.optBoolean(next));
                    break;
                case 7:
                    vce.hp(jSONObject.optString(next));
                    break;
                case 8:
                    vce.vCE((float) jSONObject.optDouble(next));
                    break;
                case 9:
                    vce.MY(jSONObject.optString(next));
                    break;
                case 10:
                    vce.vAh(jSONObject.optInt(next));
                    break;
                case 11:
                    vce.EO(jSONObject.optString(next));
                    break;
                case 12:
                    vce.EO((float) jSONObject.optDouble(next));
                    break;
                case 13:
                    vce.tV(jSONObject.optString(next));
                    break;
                case 14:
                    vce.AXM(jSONObject.optString(next));
                    break;
                case 15:
                    vce.MY(jSONObject.optBoolean(next));
                    break;
                case 16:
                    vce.NV(jSONObject.optInt(next));
                    break;
                case 17:
                    vce.NV(jSONObject.optBoolean(next));
                    break;
                case 18:
                    vce.IlO(jSONObject.optLong(next));
                    break;
                case 19:
                    vce.oeT(jSONObject.optString(next));
                    break;
                case 20:
                    vce.cl(jSONObject.optInt(next));
                    break;
                case 21:
                    vce.pP(jSONObject.optInt(next));
                    break;
                case 22:
                    vce.DmF(jSONObject.optBoolean(next));
                    break;
                case 23:
                    vce.ea(jSONObject.optInt(next));
                    break;
                case 24:
                    vce.kBB(jSONObject.optInt(next));
                    break;
                case 25:
                    vce.MY(jSONObject.optDouble(next));
                    break;
                case 26:
                    vce.vCE(jSONObject.optDouble(next));
                    break;
                case 27:
                    vce.es(jSONObject.optInt(next));
                    break;
                case 28:
                    vce.lEW(jSONObject.optBoolean(next));
                    break;
                case 29:
                    vce.EV(jSONObject.optInt(next));
                    break;
                case 30:
                    vce.vCE(jSONObject.optString(next));
                    break;
                case 31:
                    vce.Bc(jSONObject.optBoolean(next));
                    break;
                case 32:
                    vce.EV(jSONObject.optString(next));
                    break;
                case 33:
                    vce.oeT(jSONObject.optInt(next));
                    break;
                case 34:
                    vce.xF(jSONObject.optString(next));
                    break;
                case 35:
                    vce.xF(jSONObject.optInt(next));
                    break;
                case 36:
                    vce.IlO(jSONObject.optBoolean(next));
                    break;
                case 37:
                    vce.lEW((float) jSONObject.optDouble(next));
                    break;
                case 38:
                    vce.es(jSONObject.optString(next));
                    break;
                case 39:
                    vce.Cc(jSONObject.optString(next));
                    break;
                case 40:
                    vce.AXM(jSONObject.optInt(next));
                    break;
                case 41:
                    vce.tV((float) jSONObject.optDouble(next));
                    break;
                case 42:
                    vce.EO(jSONObject.optDouble(next));
                    break;
                case 43:
                    vce.Cc((float) jSONObject.optDouble(next));
                    break;
                case 44:
                    vce.EV(jSONObject.optBoolean(next));
                    break;
                case 45:
                    vce.bWL(jSONObject.optBoolean(next));
                    break;
                case 46:
                    vce.DmF((float) jSONObject.optDouble(next));
                    break;
                case 47:
                    vce.cL(jSONObject.optString(next));
                    break;
                case 48:
                    vce.oc(jSONObject.optInt(next));
                    break;
                case 49:
                    vce.Bc((float) jSONObject.optDouble(next));
                    break;
                case 50:
                    vce.lEW(jSONObject.optString(next));
                    break;
                case 51:
                    vce.DmF(jSONObject.optString(next));
                    break;
                case 52:
                    vce.zPa(jSONObject.optInt(next));
                    break;
                case 53:
                    vce.Cc(jSONObject.optBoolean(next));
                    break;
                case 54:
                    vce.hp(jSONObject.optInt(next));
                    break;
                case 55:
                    vce.cl(jSONObject.optString(next));
                    break;
                case 56:
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                    if (jSONObjectOptJSONObject != null) {
                        vce.Bc(jSONObjectOptJSONObject.optInt(ViewProps.TRANSLATE_Y, 0));
                        vce.lEW(jSONObjectOptJSONObject.optInt(ViewProps.TRANSLATE_X, 0));
                        vce.tV(jSONObjectOptJSONObject.optDouble("scaleX", 0.0d));
                        vce.Cc(jSONObjectOptJSONObject.optDouble("scaleY", 0.0d));
                    }
                    break;
                case 57:
                    vce.tV(jSONObject.optBoolean(next));
                    break;
                case 58:
                    vce.rp(jSONObject.optString(next));
                    break;
                case 59:
                    vce.bWL(jSONObject.optString(next));
                    break;
                case 60:
                    vce.IlO((float) jSONObject.optDouble(next));
                    break;
                case 61:
                    vce.zPa(jSONObject.optString(next));
                    break;
                case 62:
                    vce.NV(jSONObject.optString(next));
                    break;
                case 63:
                    vce.cL(jSONObject.optInt(next));
                    break;
                case 64:
                    vce.MY((float) jSONObject.optDouble(next));
                    break;
                case 65:
                    vce.rp(jSONObject.optInt(next));
                    break;
                case 66:
                    vce.bWL(jSONObject.optInt(next));
                    break;
            }
        }
    }
}
