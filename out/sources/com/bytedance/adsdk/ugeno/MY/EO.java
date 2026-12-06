package com.bytedance.adsdk.ugeno.MY;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.Bc.IlO;
import com.bytedance.adsdk.ugeno.IlO;
import com.bytedance.adsdk.ugeno.MY.IlO;
import com.bytedance.adsdk.ugeno.core.Bc;
import com.bytedance.adsdk.ugeno.core.DmF;
import com.bytedance.adsdk.ugeno.core.EV;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.core.MY.Cc;
import com.bytedance.adsdk.ugeno.core.MY.tV;
import com.bytedance.adsdk.ugeno.core.bWL;
import com.bytedance.adsdk.ugeno.core.hp;
import com.bytedance.adsdk.ugeno.core.lEW;
import com.bytedance.adsdk.ugeno.core.rp;
import com.bytedance.adsdk.ugeno.core.vCE;
import com.bytedance.adsdk.ugeno.core.zPa;
import com.bytedance.adsdk.ugeno.tV;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.ViewProps;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.io.encoding.Base64;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public abstract class EO<T extends View> implements View.OnTouchListener, hp.IlO, hp.MY, tV {
    protected float AK;
    protected float AXM;
    private boolean Aw;
    private com.bytedance.adsdk.ugeno.core.IlO BC;
    private boolean BES;
    private boolean BK;
    protected float BO;
    protected ImageView.ScaleType BS;
    protected IlO<ViewGroup> Bc;

    @Deprecated
    private tV.IlO CQo;
    protected T Cc;
    private boolean Ct;
    protected int DM;
    protected DmF DmF;
    protected boolean Dxv;
    protected float ED;
    protected JSONObject EO;
    protected String EV;
    protected float Ea;
    private String Fv;
    protected boolean HSR;
    protected int HTA;
    protected ViewGroup.LayoutParams Hg;
    private boolean IK;
    private String IRy;
    private boolean IlO;
    protected boolean Jz;
    protected float KC;

    @Deprecated
    private Cc KS;
    protected float KT;
    private boolean LT;
    private boolean La;
    protected Context MY;
    private boolean NI;
    private boolean NST;
    protected boolean NV;
    protected float OOq;
    protected Map<Integer, EV> OW;

    @Deprecated
    private com.bytedance.adsdk.ugeno.core.MY.EO Os;
    protected float PTq;
    private com.bytedance.adsdk.ugeno.tV.IlO.IlO Pbh;
    private boolean QLG;

    @Deprecated
    private com.bytedance.adsdk.ugeno.core.MY.MY QfH;
    private boolean TU;
    protected float Tx;
    protected float VH;
    private boolean XfO;
    private GradientDrawable XvI;
    protected boolean YA;
    private boolean aP;
    protected float aa;
    private boolean ao;
    protected float bWL;
    protected hp cJK;
    protected float cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    protected float f5338cl;
    private boolean ct;
    private zPa dM;
    protected boolean dY;
    protected float dm;
    private boolean eDn;
    protected float ea;
    private boolean eeU;
    protected float es;
    protected boolean fdM;
    protected boolean gQ;
    protected float gm;
    private JSONObject hHv;
    protected boolean hL;
    protected float hp;
    protected String ii;
    protected boolean jM;
    protected boolean kBB;
    protected vCE.IlO lEW;
    protected boolean lMM;
    protected boolean mmj;
    protected int nm;
    protected boolean nvX;
    protected float oc;
    protected boolean oeT;
    protected boolean pFe;
    protected boolean pP;
    private float qIK;
    protected float quf;
    protected float qvT;
    private lEW qyG;
    protected com.bytedance.adsdk.ugeno.IlO.IlO qz;
    protected String rp;
    protected float ssS;
    protected IlO.C0211IlO tN;
    protected bWL tU;
    protected JSONObject tV;
    protected boolean tf;
    protected float tl;
    protected float ts;
    private boolean uF;
    protected Bc uI;
    protected float uvo;
    protected boolean vAh;
    protected IlO<ViewGroup> vCE;
    protected float vSq;
    protected com.bytedance.adsdk.ugeno.tV.DmF vZk;
    protected float wD;
    protected float wPn;
    protected float xF;

    @Deprecated
    private com.bytedance.adsdk.ugeno.core.MY.vCE xJ;
    protected String zLG;
    protected float zPa;
    protected float zTS;

    protected void BS() {
    }

    public T IlO() {
        return null;
    }

    protected void ssS() {
    }

    public EO(Context context) {
        this(context, null);
    }

    public EO(Context context, IlO<ViewGroup> ilO) {
        this.hp = -2.0f;
        this.bWL = -2.0f;
        this.ii = "solid";
        this.HTA = 0;
        this.pFe = true;
        this.qvT = 0.0f;
        this.ts = 0.0f;
        this.BO = 0.0f;
        this.dm = 1.0f;
        this.gm = 1.0f;
        this.aa = 1.0f;
        this.ED = 0.0f;
        this.PTq = 0.0f;
        this.VH = 0.0f;
        this.zTS = 0.0f;
        this.KT = 1.0f;
        this.aP = true;
        this.Ct = true;
        this.LT = false;
        this.QLG = false;
        this.jM = false;
        this.qIK = 12.0f;
        this.MY = context;
        this.vCE = ilO;
        this.OW = new HashMap();
        this.XvI = new GradientDrawable();
        this.Cc = (T) IlO();
    }

    public T EV() {
        return this.Cc;
    }

    public void MY(JSONObject jSONObject) {
        this.tV = jSONObject;
    }

    public void IlO(JSONObject jSONObject) {
        this.tV = jSONObject;
        JSONObject jSONObject2 = this.EO;
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        IlO<ViewGroup> ilO = this.vCE;
        IlO.C0217IlO c0217IlONV = ilO instanceof IlO ? ilO.NV() : null;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strIlO = com.bytedance.adsdk.ugeno.EO.MY.IlO(this.EO.optString(next), jSONObject);
            IlO(next, strIlO);
            if (c0217IlONV != null) {
                c0217IlONV.IlO(this.MY, next, strIlO);
            }
        }
        if (c0217IlONV != null) {
            IlO(c0217IlONV.IlO());
        }
        if (this.hHv == null || this.tV == null) {
            return;
        }
        try {
            if (oc()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("i18n", this.hHv);
                this.tV.put("xNode", jSONObject3);
                return;
            }
            this.tV.put("i18n", this.hHv);
        } catch (JSONException unused) {
        }
    }

    public JSONObject rp() {
        return this.tV;
    }

    public void MY() {
        pP();
        hp();
        EO(this.HTA);
        EO();
        tV();
        com.bytedance.adsdk.ugeno.tV.DmF dmF = this.vZk;
        if (dmF != null) {
            dmF.IlO();
            this.vZk.MY();
            this.vZk.EO();
        }
        this.Cc.setOnTouchListener(this);
        NV();
        ViewGroup viewGroup = (ViewGroup) this.Cc.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(!this.aP);
        }
        com.bytedance.adsdk.ugeno.IlO.IlO ilO = this.qz;
        if (ilO != null) {
            ilO.EO();
        }
        if (this.cJK == null || !MY(22)) {
            return;
        }
        this.cJK.IlO(this.OW.get(22), this, this);
    }

    protected void hp() {
        this.Cc.setPadding((int) (this.lMM ? this.OOq : this.tl), (int) (this.YA ? this.oc : this.tl), (int) (this.nvX ? this.wPn : this.tl), (int) (this.mmj ? this.vSq : this.tl));
    }

    private void EO() {
        if (this.IlO) {
            this.Cc.setTranslationX(this.ts);
        }
        if (this.eeU) {
            this.Cc.setTranslationY(this.BO);
        }
        if (this.BES) {
            this.Cc.setScaleX(this.gm);
        }
        if (this.La) {
            this.Cc.setScaleY(this.aa);
        }
        if (this.Aw) {
            this.Cc.setRotation(this.ED);
        }
        if (this.uF) {
            this.Cc.setRotationX(this.PTq);
        }
        if (this.eDn) {
            this.Cc.setRotationY(-this.VH);
        }
        if (this.NST) {
            this.Cc.setAlpha(this.KT);
        }
        float f = this.zTS;
        if (f != 0.0f) {
            this.Cc.setRotation(f);
        }
        if (this.Aw || this.uF || this.eDn) {
            this.Cc.setCameraDistance(10000.0f);
        }
    }

    public float bWL() {
        return this.ts;
    }

    public float ea() {
        return this.BO;
    }

    public float zPa() {
        return this.gm;
    }

    public float cl() {
        return this.aa;
    }

    public float cL() {
        return this.PTq;
    }

    public float es() {
        return this.VH;
    }

    public float xF() {
        return this.zTS;
    }

    public float AXM() {
        return this.KT;
    }

    public float oeT() {
        return this.AK;
    }

    @Deprecated
    private void tV() {
        com.bytedance.adsdk.ugeno.core.MY.tV tVVarTV;
        this.Cc.setVisibility(this.HTA);
        float f = this.zTS;
        if (f != 0.0f) {
            this.Cc.setRotation(f);
        }
        this.jM = this.tV.optBoolean("gesture_through_enable", false);
        Log.d("GesThrough_UGenWidget", "mGestureThroughEnabled: " + this.jM);
        vCE.IlO ilO = this.lEW;
        if (ilO != null && TextUtils.isEmpty(ilO.MY())) {
            this.Cc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.MY.EO.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (EO.this.uI != null) {
                        boolean unused = EO.this.Ct;
                    }
                }
            });
        } else if (MY(1) && !this.ct && !this.jM) {
            this.Cc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.MY.EO.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Log.d("GesThrough_UGenWidget", "UGenWidget onClick handling");
                    if (EO.this.cJK == null || !EO.this.Ct) {
                        return;
                    }
                    hp hpVar = EO.this.cJK;
                    EV ev = EO.this.OW.get(1);
                    EO eo = EO.this;
                    hpVar.IlO(ev, eo, eo);
                }
            });
        }
        if (this.cJK != null && MY(4)) {
            if (MY(1)) {
                Log.d("GesThrough_UGenWidget", "onSlide & onTap, view.id: " + dY());
                this.NI = true;
                this.KS = new Cc(this.MY, this.OW.get(4), this.OW.get(1), this.NI);
            } else {
                Log.d("GesThrough_UGenWidget", "onSlide only, view.id: " + dY());
                this.KS = new Cc(this.MY, this.OW.get(4), this.NI);
            }
        }
        if (this.cJK != null && MY(1) && (this.ct || this.jM)) {
            Log.d("GesThrough_UGenWidget", "onTap only, mOnlyTap: " + this.ct + ", view.id: " + dY());
            this.Os = new com.bytedance.adsdk.ugeno.core.MY.EO(this.MY, this.OW.get(1));
        }
        DmF();
        if (this.cJK != null && MY(3) && (tVVarTV = com.bytedance.adsdk.ugeno.Cc.IlO().tV()) != null) {
            this.CQo = tVVarTV.IlO(this.MY, this);
            new Object() { // from class: com.bytedance.adsdk.ugeno.MY.EO.3
            };
        }
        if (this.cJK != null && MY(9)) {
            com.bytedance.adsdk.ugeno.core.MY.vCE vce = new com.bytedance.adsdk.ugeno.core.MY.vCE(this.MY, this.OW.get(9), this);
            this.xJ = vce;
            vce.IlO(this.cJK);
        }
        if (MY(10)) {
            com.bytedance.adsdk.ugeno.core.MY.MY my = new com.bytedance.adsdk.ugeno.core.MY.MY(this.MY, this.OW.get(10), this);
            this.QfH = my;
            my.IlO(this.cJK);
        }
    }

    private void DmF() {
        EV ev;
        if (this.cJK == null || !MY(18) || (ev = this.OW.get(18)) == null) {
            return;
        }
        JSONObject jSONObjectEO = ev.EO();
        if (jSONObjectEO != null) {
            try {
                jSONObjectEO.put("rotateZ", com.bytedance.adsdk.ugeno.EO.MY.IlO(jSONObjectEO.optString("rotateZ"), this.tV));
            } catch (JSONException unused) {
            }
        }
        this.cJK.IlO(ev, this, this);
    }

    private void NV() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.EV);
        this.Cc.setContentDescription(sb);
    }

    public void IlO(zPa zpa) {
        this.dM = zpa;
    }

    public void Bc() {
        if (this.BC != null) {
            lEW lew = new lEW(this.Cc, this.BC);
            this.qyG = lew;
            lew.IlO();
        }
        com.bytedance.adsdk.ugeno.IlO.IlO ilO = this.qz;
        if (ilO != null) {
            ilO.IlO();
        }
        com.bytedance.adsdk.ugeno.tV.DmF dmF = this.vZk;
        if (dmF != null) {
            dmF.tV();
        }
        if (this.QfH != null && MY(10)) {
            this.QfH.IlO();
        }
        if (this.xJ == null || !MY(9)) {
            return;
        }
        this.xJ.IlO();
    }

    public void lEW() {
        lEW lew = this.qyG;
        if (lew != null) {
            lew.MY();
        }
        com.bytedance.adsdk.ugeno.IlO.IlO ilO = this.qz;
        if (ilO != null) {
            ilO.MY();
        }
    }

    public hp vAh() {
        return this.cJK;
    }

    public boolean MY(int i) {
        Map<Integer, EV> map = this.OW;
        return map != null && map.containsKey(Integer.valueOf(i));
    }

    public void EO(int i) {
        ViewParent viewParent = (ViewGroup) this.Cc.getParent();
        if (viewParent instanceof MY) {
            ((MY) viewParent).EO(this.Cc, i);
        } else {
            this.Cc.setVisibility(i);
        }
    }

    public void IlO(bWL bwl) {
        this.tU = bwl;
    }

    public void IlO(hp hpVar) {
        this.cJK = hpVar;
    }

    public void EO(JSONObject jSONObject) {
        this.EO = jSONObject;
    }

    public JSONObject kBB() {
        return this.EO;
    }

    protected void pP() {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmapIlO;
        if (TextUtils.isEmpty(this.zLG)) {
            if (this.tf) {
                IlO(this.tN);
                return;
            } else {
                this.XvI.setColor(this.DM);
                tV(this.DM);
                return;
            }
        }
        if (this.zLG.startsWith("local://")) {
            String strReplace = this.zLG.replace("local://", "");
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = this.gQ ? Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565;
                options.inPurgeable = true;
                options.inInputShareable = true;
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.MY.getResources().openRawResource(com.bytedance.adsdk.ugeno.Bc.tV.IlO(this.MY, strReplace)), null, options);
                if (this.gQ && (bitmapIlO = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, bitmapDecodeStream, (int) this.ssS)) != null) {
                    bitmapDrawable = new BitmapDrawable(this.MY.getResources(), bitmapIlO);
                    IlO(bitmapDrawable);
                    return;
                } else {
                    BitmapDrawable bitmapDrawable2 = new BitmapDrawable(this.MY.getResources(), bitmapDecodeStream);
                    bitmapDrawable = bitmapDrawable2;
                    IlO(bitmapDrawable);
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        tl();
    }

    protected void tl() {
        com.bytedance.adsdk.ugeno.Cc.IlO().MY().IlO(this.DmF, this.zLG, new IlO.InterfaceC0215IlO() { // from class: com.bytedance.adsdk.ugeno.MY.EO.4
            @Override // com.bytedance.adsdk.ugeno.IlO.InterfaceC0215IlO
            public void IlO(final Bitmap bitmap) {
                if (bitmap != null) {
                    if (EO.this.gQ) {
                        final Bitmap bitmapIlO = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(EO.this.MY, bitmap, (int) EO.this.ssS);
                        if (bitmapIlO != null) {
                            com.bytedance.adsdk.ugeno.Bc.lEW.IlO(new Runnable() { // from class: com.bytedance.adsdk.ugeno.MY.EO.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    EO.this.IlO(new BitmapDrawable(bitmapIlO));
                                }
                            });
                            return;
                        }
                        return;
                    }
                    com.bytedance.adsdk.ugeno.Bc.lEW.IlO(new Runnable() { // from class: com.bytedance.adsdk.ugeno.MY.EO.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            EO.this.IlO(new BitmapDrawable(bitmap));
                        }
                    });
                }
            }
        });
    }

    protected void IlO(IlO.C0211IlO c0211IlO) {
        if (c0211IlO == null) {
            return;
        }
        this.XvI.setShape(0);
        if (c0211IlO != null) {
            this.XvI.setOrientation(c0211IlO.IlO);
            if (Build.VERSION.SDK_INT >= 29) {
                this.XvI.setColors(c0211IlO.MY, c0211IlO.EO);
            } else {
                this.XvI.setColors(c0211IlO.MY);
            }
        }
        Dxv();
        Ea();
        this.Cc.setBackground(this.XvI);
    }

    protected void tV(int i) {
        this.XvI.setShape(0);
        this.XvI.setColor(i);
        Dxv();
        Ea();
        this.Cc.setBackground(this.XvI);
    }

    private void Ea() {
        if (TextUtils.equals("dashed", this.ii)) {
            GradientDrawable gradientDrawable = this.XvI;
            float f = this.wD;
            gradientDrawable.setStroke((int) f, this.nm, 3.0f * f, f);
        } else {
            if (TextUtils.equals("dotted", this.ii)) {
                GradientDrawable gradientDrawable2 = this.XvI;
                float f2 = this.wD;
                gradientDrawable2.setStroke((int) f2, this.nm, f2 / 2.0f, f2);
                return;
            }
            this.XvI.setStroke((int) this.wD, this.nm);
        }
    }

    private void Dxv() {
        float f = this.Dxv ? this.quf : this.AK;
        float f2 = this.fdM ? this.KC : this.AK;
        float f3 = this.hL ? this.uvo : this.AK;
        float f4 = this.Jz ? this.Ea : this.AK;
        this.XvI.setCornerRadii(new float[]{f, f, f2, f2, f4, f4, f3, f3});
    }

    protected void IlO(Drawable drawable) {
        this.Cc.setBackground(drawable);
    }

    public void IlO(ViewGroup.LayoutParams layoutParams) {
        T t = this.Cc;
        if (t != null) {
            t.setLayoutParams(layoutParams);
        }
        this.Hg = layoutParams;
    }

    public ViewGroup.LayoutParams OOq() {
        return this.Hg;
    }

    public void IlO(boolean z, boolean z2) {
        if (this.Cc != null) {
            IlO(this.Hg);
            if (z) {
                Cc((int) this.hp);
            }
            if (z2) {
                vCE((int) this.bWL);
            }
        }
    }

    public void IlO(vCE.IlO ilO) {
        this.lEW = ilO;
    }

    public vCE.IlO wPn() {
        return this.lEW;
    }

    public EO<T> EO(String str) {
        return IlO(str);
    }

    protected EO<T> IlO(String str) {
        if (TextUtils.isEmpty(this.EV) || !TextUtils.equals(this.EV, str)) {
            return null;
        }
        return this;
    }

    public EO<T> tV(String str) {
        return MY(str);
    }

    protected EO<T> MY(String str) {
        if (TextUtils.isEmpty(this.rp) || !TextUtils.equals(this.rp, str)) {
            return null;
        }
        return this;
    }

    public void IlO(boolean z) {
        this.NV = z;
    }

    public boolean oc() {
        return this.NV;
    }

    public IlO vSq() {
        return this.vCE;
    }

    public void IlO(IlO ilO) {
        this.vCE = ilO;
    }

    public void Cc(String str) {
        this.EV = str;
    }

    public String dY() {
        return this.EV;
    }

    public void vCE(String str) {
        this.rp = str;
    }

    public String lMM() {
        return this.rp;
    }

    public int nvX() {
        return (int) this.hp;
    }

    public int YA() {
        return (int) this.bWL;
    }

    public void IlO(DmF dmF) {
        this.DmF = dmF;
    }

    public boolean mmj() {
        return this.pFe;
    }

    public void IlO(Bc bc) {
        this.uI = bc;
    }

    public int DM() {
        return this.DM;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void IlO(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1964681502:
                if (str.equals("clickable")) {
                    b = 0;
                }
                break;
            case -1901681170:
                if (str.equals("onRenderSuccess")) {
                    b = 1;
                }
                break;
            case -1721943862:
                if (str.equals(ViewProps.TRANSLATE_X)) {
                    b = 2;
                }
                break;
            case -1721943861:
                if (str.equals(ViewProps.TRANSLATE_Y)) {
                    b = 3;
                }
                break;
            case -1501175880:
                if (str.equals(ViewProps.PADDING_LEFT)) {
                    b = 4;
                }
                break;
            case -1375815020:
                if (str.equals(ViewProps.MIN_WIDTH)) {
                    b = 5;
                }
                break;
            case -1351184668:
                if (str.equals("onDelay")) {
                    b = 6;
                }
                break;
            case -1337252761:
                if (str.equals("onShake")) {
                    b = 7;
                }
                break;
            case -1337126126:
                if (str.equals("onSlide")) {
                    b = 8;
                }
                break;
            case -1336288090:
                if (str.equals("onTimer")) {
                    b = 9;
                }
                break;
            case -1335874424:
                if (str.equals("onTwist")) {
                    b = 10;
                }
                break;
            case -1332194002:
                if (str.equals(AppStateModule.APP_STATE_BACKGROUND)) {
                    b = Ascii.VT;
                }
                break;
            case -1291329255:
                if (str.equals("events")) {
                    b = Ascii.FF;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = Ascii.CR;
                }
                break;
            case -1228066334:
                if (str.equals(ViewProps.BORDER_TOP_LEFT_RADIUS)) {
                    b = Ascii.SO;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    b = Ascii.SI;
                }
                break;
            case -1081309778:
                if (str.equals("margin")) {
                    b = Ascii.DLE;
                }
                break;
            case -1044792121:
                if (str.equals(ViewProps.MARGIN_TOP)) {
                    b = 17;
                }
                break;
            case -1013407967:
                if (str.equals("onDown")) {
                    b = Ascii.DC2;
                }
                break;
            case -933876756:
                if (str.equals("backgroundDrawable")) {
                    b = 19;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    b = Ascii.DC4;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b = Ascii.NAK;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b = Ascii.SYN;
                }
                break;
            case -806339567:
                if (str.equals("padding")) {
                    b = Ascii.ETB;
                }
                break;
            case -681357156:
                if (str.equals("triggerFunc")) {
                    b = Ascii.CAN;
                }
                break;
            case -289173127:
                if (str.equals(ViewProps.MARGIN_BOTTOM)) {
                    b = Ascii.EM;
                }
                break;
            case -133587431:
                if (str.equals(ViewProps.MIN_HEIGHT)) {
                    b = Ascii.SUB;
                }
                break;
            case 3355:
                if (str.equals("id")) {
                    b = Ascii.ESC;
                }
                break;
            case 3176990:
                if (str.equals("i18n")) {
                    b = Ascii.FS;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = Ascii.GS;
                }
                break;
            case 87811796:
                if (str.equals("backgroundImageBlur")) {
                    b = Ascii.RS;
                }
                break;
            case 90130308:
                if (str.equals(ViewProps.PADDING_TOP)) {
                    b = Ascii.US;
                }
                break;
            case 94750088:
                if (str.equals(CampaignEx.JSON_NATIVE_VIDEO_CLICK)) {
                    b = 32;
                }
                break;
            case 105871684:
                if (str.equals("onTap")) {
                    b = 33;
                }
                break;
            case 108285963:
                if (str.equals("ratio")) {
                    b = 34;
                }
                break;
            case 109250890:
                if (str.equals("scale")) {
                    b = 35;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    b = 36;
                }
                break;
            case 202355100:
                if (str.equals(ViewProps.PADDING_BOTTOM)) {
                    b = 37;
                }
                break;
            case 320386138:
                if (str.equals("onLoadMore")) {
                    b = 38;
                }
                break;
            case 333432965:
                if (str.equals(ViewProps.BORDER_TOP_RIGHT_RADIUS)) {
                    b = 39;
                }
                break;
            case 529642498:
                if (str.equals(ViewProps.OVERFLOW)) {
                    b = 40;
                }
                break;
            case 581268560:
                if (str.equals(ViewProps.BORDER_BOTTOM_LEFT_RADIUS)) {
                    b = 41;
                }
                break;
            case 588239831:
                if (str.equals(ViewProps.BORDER_BOTTOM_RIGHT_RADIUS)) {
                    b = 42;
                }
                break;
            case 713848971:
                if (str.equals(ViewProps.PADDING_RIGHT)) {
                    b = 43;
                }
                break;
            case 722830999:
                if (str.equals(ViewProps.BORDER_COLOR)) {
                    b = 44;
                }
                break;
            case 737768677:
                if (str.equals("borderStyle")) {
                    b = 45;
                }
                break;
            case 741115130:
                if (str.equals(ViewProps.BORDER_WIDTH)) {
                    b = 46;
                }
                break;
            case 843948038:
                if (str.equals("onExposure")) {
                    b = 47;
                }
                break;
            case 975087886:
                if (str.equals(ViewProps.MARGIN_RIGHT)) {
                    b = 48;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    b = 49;
                }
                break;
            case 1087723621:
                if (str.equals("onAnimation")) {
                    b = 50;
                }
                break;
            case 1118509956:
                if (str.equals("animation")) {
                    b = 51;
                }
                break;
            case 1151851515:
                if (str.equals("animatorSet")) {
                    b = 52;
                }
                break;
            case 1158381436:
                if (str.equals("onPullToRefresh")) {
                    b = 53;
                }
                break;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    b = 54;
                }
                break;
            case 1292595405:
                if (str.equals("backgroundImage")) {
                    b = 55;
                }
                break;
            case 1301532860:
                if (str.equals("backgroundScale")) {
                    b = 56;
                }
                break;
            case 1349188574:
                if (str.equals(ViewProps.BORDER_RADIUS)) {
                    b = 57;
                }
                break;
            case 1384173149:
                if (str.equals("rotateX")) {
                    b = 58;
                }
                break;
            case 1384173150:
                if (str.equals("rotateY")) {
                    b = 59;
                }
                break;
            case 1384173151:
                if (str.equals("rotateZ")) {
                    b = 60;
                }
                break;
            case 1490730380:
                if (str.equals("onScroll")) {
                    b = Base64.padSymbol;
                }
                break;
            case 1671308008:
                if (str.equals("disable")) {
                    b = 62;
                }
                break;
            case 1685004456:
                if (str.equals("onLongTap")) {
                    b = 63;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    b = SignedBytes.MAX_POWER_OF_TWO;
                }
                break;
            case 1970934485:
                if (str.equals(ViewProps.MARGIN_LEFT)) {
                    b = 65;
                }
                break;
            case 1997542747:
                if (str.equals("availability")) {
                    b = 66;
                }
                break;
        }
        switch (b) {
            case 0:
                this.Ct = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, true);
                break;
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 18:
            case 33:
            case 38:
            case 47:
            case 50:
            case 53:
            case 61:
            case 63:
                MY(str, str2);
                break;
            case 2:
                this.IlO = true;
                this.ts = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case 3:
                this.eeU = true;
                this.BO = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f));
                break;
            case 4:
                this.OOq = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                this.lMM = true;
                break;
            case 5:
                this.xF = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case 11:
            case 54:
                if (com.bytedance.adsdk.ugeno.Bc.IlO.EO(str2)) {
                    this.tf = true;
                    this.tN = com.bytedance.adsdk.ugeno.Bc.IlO.MY(str2);
                } else {
                    this.DM = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2, 0);
                    this.tf = false;
                }
                break;
            case 12:
                this.vZk = com.bytedance.adsdk.ugeno.tV.DmF.IlO(this, str2);
                break;
            case 13:
                this.NST = true;
                this.KT = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 1.0f);
                break;
            case 14:
                this.quf = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                this.Dxv = true;
                break;
            case 15:
                if (TextUtils.equals(str2, "match_parent")) {
                    this.bWL = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.bWL = -2.0f;
                } else {
                    this.bWL = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                }
                this.QLG = true;
                break;
            case 16:
                this.ea = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                break;
            case 17:
                this.cL = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                this.kBB = true;
                break;
            case 19:
            case 55:
                this.zLG = str2;
                break;
            case 20:
                this.Aw = true;
                this.ED = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case 21:
                this.BES = true;
                this.gm = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case 22:
                this.La = true;
                this.aa = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case 23:
                this.tl = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                this.dY = true;
                break;
            case 24:
                this.Fv = str2;
                break;
            case 25:
                this.es = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                this.pP = true;
                break;
            case 26:
                this.AXM = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case 27:
                this.EV = str2;
                break;
            case 28:
                this.hHv = com.bytedance.adsdk.ugeno.Bc.MY.IlO(str2, (JSONObject) null);
                break;
            case 29:
                this.rp = str2;
                break;
            case 30:
                float fIlO = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                this.ssS = fIlO;
                if (fIlO > 0.0f) {
                    this.gQ = true;
                }
                break;
            case 31:
                this.oc = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                this.YA = true;
                break;
            case 32:
                this.IRy = str2;
                break;
            case 34:
                this.Tx = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case 35:
                this.BES = true;
                this.La = true;
                float[] fArrEO = com.bytedance.adsdk.ugeno.IlO.EO.EO(str2);
                this.gm = fArrEO[0];
                this.aa = fArrEO[1];
                break;
            case 36:
                if (TextUtils.equals(str2, "match_parent")) {
                    this.hp = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.hp = -2.0f;
                } else {
                    this.hp = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                }
                this.LT = true;
                break;
            case 37:
                this.vSq = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                this.mmj = true;
                break;
            case 39:
                this.KC = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                this.fdM = true;
                break;
            case 40:
                this.aP = lEW(str2);
                break;
            case 41:
                this.uvo = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                this.hL = true;
                break;
            case 42:
                this.Ea = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                this.Jz = true;
                break;
            case 43:
                this.wPn = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                this.nvX = true;
                break;
            case 44:
                this.nm = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(str2);
                break;
            case 45:
                this.ii = str2;
                break;
            case 46:
                this.wD = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                break;
            case 48:
                this.f5338cl = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                this.vAh = true;
                break;
            case 49:
                this.IlO = true;
                this.eeU = true;
                float[] fArrEO2 = com.bytedance.adsdk.ugeno.IlO.EO.EO(str2);
                this.ts = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, fArrEO2[0]);
                this.BO = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, fArrEO2[1]);
                break;
            case 51:
                try {
                    this.qz = new com.bytedance.adsdk.ugeno.IlO.IlO(this.MY, this, com.bytedance.adsdk.ugeno.IlO.EO.IlO(new JSONObject(str2)));
                } catch (JSONException unused) {
                    return;
                }
                break;
            case 52:
                this.BC = com.bytedance.adsdk.ugeno.core.IlO.IlO(str2, this);
                break;
            case 56:
                this.HSR = true;
                this.BS = Bc(str2);
                break;
            case 57:
                this.AK = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                break;
            case 58:
                this.uF = true;
                this.PTq = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case 59:
                this.eDn = true;
                this.VH = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case 60:
                this.zTS = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, 0.0f);
                break;
            case 62:
                this.ao = com.bytedance.adsdk.ugeno.Bc.EO.IlO(str2, false);
                break;
            case 64:
                if (TextUtils.equals("visible", str2)) {
                    this.HTA = 0;
                } else if (TextUtils.equals("invisible", str2)) {
                    this.HTA = 4;
                } else if (TextUtils.equals("gone", str2) || TextUtils.equals(ViewProps.HIDDEN, str2)) {
                    this.HTA = 8;
                }
                this.Cc.setVisibility(this.HTA);
                break;
            case 65:
                this.zPa = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(this.MY, str2);
                this.oeT = true;
                break;
            case 66:
                this.pFe = !TextUtils.equals(str2, "unavailable");
                break;
        }
    }

    private ImageView.ScaleType Bc(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                this.BS = ImageView.ScaleType.CENTER;
                break;
            case "fit":
                this.BS = ImageView.ScaleType.FIT_CENTER;
                break;
            case "crop":
                this.BS = ImageView.ScaleType.CENTER_CROP;
                break;
            default:
                this.BS = ImageView.ScaleType.FIT_XY;
                break;
        }
        return this.BS;
    }

    private boolean lEW(String str) {
        return TextUtils.isEmpty(str) || !TextUtils.equals(str, ViewProps.HIDDEN);
    }

    protected void MY(String str, String str2) {
        if (TextUtils.isEmpty(str2) || this.OW == null) {
            return;
        }
        try {
            int iIlO = rp.IlO(str).IlO();
            EV ev = new EV();
            ev.IlO(iIlO);
            ev.IlO(this);
            JSONObject jSONObject = new JSONObject(str2);
            if (iIlO == 3) {
                try {
                    this.qIK = Float.parseFloat(com.bytedance.adsdk.ugeno.EO.MY.IlO(jSONObject.optString("shakeAmplitude"), this.tV));
                } catch (NumberFormatException unused) {
                    this.qIK = 12.0f;
                }
            }
            if (!(this.cJK instanceof com.bytedance.adsdk.ugeno.core.IlO.MY)) {
                IlO(iIlO, jSONObject, ev);
                return;
            }
            throw null;
        } catch (JSONException unused2) {
        }
    }

    @Deprecated
    protected void IlO(int i, JSONObject jSONObject, EV ev) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("success");
        if (jSONObjectOptJSONObject != null) {
            EV ev2 = new EV();
            ev2.IlO(jSONObjectOptJSONObject);
            ev2.IlO(this);
            ev.IlO(ev2);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("fail");
        if (jSONObjectOptJSONObject2 != null) {
            EV ev3 = new EV();
            ev3.IlO(jSONObjectOptJSONObject2);
            ev3.IlO(this);
            ev.MY(ev3);
        }
        ev.IlO(jSONObject);
        this.OW.put(Integer.valueOf(i), ev);
    }

    @Override // com.bytedance.adsdk.ugeno.tV
    public void Cc() {
        if (this.dM == null || this.TU) {
            return;
        }
        this.TU = true;
    }

    @Override // com.bytedance.adsdk.ugeno.tV
    public void vCE() {
        if (this.dM == null || this.XfO) {
            return;
        }
        this.XfO = true;
    }

    @Override // com.bytedance.adsdk.ugeno.tV
    public int[] IlO(int i, int i2) {
        if (this.Tx > 0.0f) {
            if (this.LT) {
                int size = View.MeasureSpec.getSize(i);
                float f = this.Tx;
                if (f != 0.0f) {
                    i2 = View.MeasureSpec.makeMeasureSpec((int) (size / f), 1073741824);
                }
            } else if (this.QLG) {
                int size2 = View.MeasureSpec.getSize(i2);
                float f2 = this.Tx;
                if (f2 != 0.0f) {
                    i = View.MeasureSpec.makeMeasureSpec((int) (size2 * f2), 1073741824);
                }
            }
        }
        if (this.dM != null && !this.BK) {
            this.BK = true;
        }
        return new int[]{i, i2};
    }

    @Override // com.bytedance.adsdk.ugeno.tV
    public void IlO(int i, int i2, int i3, int i4) {
        if (this.dM == null || this.IK) {
            return;
        }
        this.IK = true;
    }

    @Override // com.bytedance.adsdk.ugeno.tV
    public void IlO(Canvas canvas, IAnimation iAnimation) {
        lEW lew = this.qyG;
        if (lew != null) {
            lew.IlO(canvas, iAnimation);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tV
    public void IlO(Canvas canvas) {
        com.bytedance.adsdk.ugeno.IlO.IlO ilO;
        if ((this instanceof IlO) || (ilO = this.qz) == null) {
            return;
        }
        ilO.IlO(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.tV
    public void MY(Canvas canvas) {
        com.bytedance.adsdk.ugeno.IlO.IlO ilO;
        if (!(this instanceof IlO) || (ilO = this.qz) == null) {
            return;
        }
        ilO.MY(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.tV
    public void MY(int i, int i2, int i3, int i4) {
        lEW lew = this.qyG;
        if (lew != null) {
            lew.IlO(i, i2);
        }
        com.bytedance.adsdk.ugeno.IlO.IlO ilO = this.qz;
        if (ilO != null) {
            ilO.IlO(i, i2);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.hp.MY
    public void IlO(EV ev) {
        IlO<ViewGroup> ilO;
        EO<T> EO;
        if (ev == null || ev.EO() == null || !TextUtils.equals(ev.EO().optString("type"), "onDismiss")) {
            return;
        }
        String strOptString = ev.EO().optString("nodeId");
        EO(8);
        this.Bc = (IlO) MY(this);
        if (TextUtils.isEmpty(strOptString) || (ilO = this.Bc) == null || (EO = ilO.EO(strOptString)) == null) {
            return;
        }
        EO.EO(8);
    }

    public void IlO(com.bytedance.adsdk.ugeno.tV.IlO.IlO ilO) {
        this.Pbh = ilO;
    }

    public com.bytedance.adsdk.ugeno.tV.IlO.IlO zLG() {
        return this.Pbh;
    }

    public EO MY(EO eo) {
        return (eo.vSq() == null && (eo instanceof IlO)) ? eo : MY(eo.vSq());
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        hp hpVar;
        com.bytedance.adsdk.ugeno.core.MY.EO eo;
        Cc cc;
        hp hpVar2;
        com.bytedance.adsdk.ugeno.core.MY.EO eo2;
        Log.d("GesThrough_UGenWidget", "UGenWidget onTouch event: " + motionEvent.toString());
        int action = motionEvent.getAction();
        if (action == 0) {
            BS();
        } else if (action == 1 || action == 3) {
            ssS();
        }
        bWL bwl = this.tU;
        if (bwl != null) {
            bwl.IlO(this, motionEvent);
        }
        if (MY(17) && motionEvent.getAction() == 0) {
            this.cJK.IlO(this.OW.get(17), this, this);
        }
        if (MY(1) && this.ct && (hpVar2 = this.cJK) != null && (eo2 = this.Os) != null) {
            return eo2.IlO(hpVar2, this, motionEvent);
        }
        hp hpVar3 = this.cJK;
        if (hpVar3 != null && (cc = this.KS) != null) {
            return cc.IlO(hpVar3, this, motionEvent, this.jM);
        }
        com.bytedance.adsdk.ugeno.tV.DmF dmF = this.vZk;
        if (dmF != null) {
            return dmF.IlO(motionEvent);
        }
        if (!MY(1) || !(z = this.jM) || this.ct || (hpVar = this.cJK) == null || !this.Ct || (eo = this.Os) == null) {
            return false;
        }
        return eo.IlO(hpVar, this, motionEvent, z);
    }

    public boolean gQ() {
        return this.Tx > 0.0f;
    }

    public float HSR() {
        T t = this.Cc;
        if (t instanceof com.bytedance.adsdk.ugeno.IlO.Cc) {
            return ((com.bytedance.adsdk.ugeno.IlO.Cc) t).getRipple();
        }
        return 0.0f;
    }

    public float AK() {
        T t = this.Cc;
        if (t instanceof com.bytedance.adsdk.ugeno.IlO.Cc) {
            return ((com.bytedance.adsdk.ugeno.IlO.Cc) t).getShine();
        }
        return 0.0f;
    }

    public float quf() {
        T t = this.Cc;
        if (t instanceof com.bytedance.adsdk.ugeno.IlO.Cc) {
            return ((com.bytedance.adsdk.ugeno.IlO.Cc) t).getStretch();
        }
        return 0.0f;
    }

    public float uvo() {
        T t = this.Cc;
        if (t instanceof com.bytedance.adsdk.ugeno.IlO.Cc) {
            return ((com.bytedance.adsdk.ugeno.IlO.Cc) t).getRubIn();
        }
        return 0.0f;
    }

    public void Cc(int i) {
        if (oc()) {
            T t = this.Cc;
            if (t instanceof MY) {
                ((MY) t).IlO(i);
                return;
            }
            ViewParent viewParent = (ViewGroup) t.getParent();
            if (viewParent instanceof MY) {
                ((MY) viewParent).IlO(this.Cc, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.Cc.getLayoutParams();
        layoutParams.width = i;
        this.Cc.setLayoutParams(layoutParams);
    }

    public void vCE(int i) {
        if (oc()) {
            T t = this.Cc;
            if (t instanceof MY) {
                ((MY) t).MY(i);
                return;
            }
            ViewParent viewParent = (ViewGroup) t.getParent();
            if (viewParent instanceof MY) {
                ((MY) viewParent).MY(this.Cc, i);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.Cc.getLayoutParams();
        layoutParams.height = i;
        this.Cc.setLayoutParams(layoutParams);
    }

    public boolean KC() {
        return this.ao;
    }

    public void IlO(com.bytedance.adsdk.ugeno.core.Cc cc) {
        com.bytedance.adsdk.ugeno.tV.DmF dmF = this.vZk;
        if (dmF != null) {
            dmF.IlO(cc);
        }
    }
}
