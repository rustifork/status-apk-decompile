package com.bytedance.sdk.openadsdk.core.rp.MY;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.MY.IlO;
import com.bytedance.sdk.openadsdk.core.MY.MY;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.rp.MY.vCE;
import com.bytedance.sdk.openadsdk.core.settings.hp;
import com.bytedance.sdk.openadsdk.core.widget.cl;
import com.bytedance.sdk.openadsdk.core.widget.es;
import com.bytedance.sdk.openadsdk.es.IlO.IlO.Bc;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.EV;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.bytedance.sdk.openadsdk.utils.zPa;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class Cc implements com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY<oeT>, com.bykv.vk.openvk.IlO.IlO.IlO.vCE.IlO, vSq.IlO, IlO.InterfaceC0272IlO, cl.IlO, es.MY {
    boolean AXM;
    View Bc;
    ImageView Cc;
    private long DM;
    View DmF;
    ViewGroup EO;
    ImageView EV;
    protected final int IlO;
    protected final int MY;
    View NV;
    es OOq;
    boolean YA;
    TextView bWL;
    int cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    int f5402cl;
    com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO dY;
    TextView ea;
    int es;
    com.bytedance.sdk.openadsdk.core.widget.IlO hp;
    int kBB;
    ImageView lEW;
    com.bytedance.sdk.openadsdk.core.MY.IlO lMM;
    private vCE.IlO mmj;
    com.bytedance.sdk.openadsdk.core.MY.IlO nvX;
    boolean oc;
    boolean oeT;
    oeT pP;
    View rp;
    com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY tV;
    Context tl;
    int vAh;
    View vCE;
    com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE vSq;
    IlO wPn;
    int xF;
    private final String zLG;
    TextView zPa;

    public void Cc() {
    }

    public void EO(boolean z) {
    }

    public void IlO(int i) {
    }

    public void IlO(long j) {
    }

    public void IlO(long j, long j2) {
    }

    @Override // com.bytedance.sdk.component.utils.vSq.IlO
    public void IlO(Message message) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.cl.IlO
    public void IlO(View view, boolean z) {
    }

    public void IlO(ViewGroup viewGroup) {
    }

    public void IlO(String str) {
    }

    public void MY(ViewGroup viewGroup) {
    }

    public void MY(boolean z) {
    }

    public boolean MY(int i) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.es.MY
    public boolean NV() {
        return false;
    }

    public void vCE() {
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY
    public /* bridge */ /* synthetic */ void IlO(oeT oet, WeakReference weakReference, boolean z) {
        IlO2(oet, (WeakReference<Context>) weakReference, z);
    }

    public Cc(Context context, ViewGroup viewGroup, boolean z, int i, oeT oet, com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo, boolean z2) {
        this.IlO = 228;
        this.MY = 160;
        this.AXM = true;
        this.oc = true;
        this.YA = true;
        this.zLG = Build.MODEL;
        if (this instanceof tV) {
            return;
        }
        this.tl = com.bytedance.sdk.openadsdk.core.cl.IlO().getApplicationContext();
        tV(z2);
        this.EO = viewGroup;
        this.AXM = z;
        this.kBB = i;
        this.dY = eo;
        this.pP = oet;
        tV(8);
        IlO(context, this.EO);
        tV();
        rp();
    }

    public Cc(Context context, ViewGroup viewGroup, boolean z, int i, oeT oet, com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo) {
        this(context, viewGroup, z, i, oet, eo, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void rp() {
        String str;
        int i;
        String str2;
        int i2;
        com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE vce;
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO;
        String str3 = this.oc ? "embeded_ad" : "embeded_ad_landingpage";
        if (this.pP.EJ()) {
            str2 = "rewarded_video";
            i2 = 7;
        } else if (this.pP.hS()) {
            str2 = "fullscreen_interstitial_ad";
            i2 = 5;
        } else if (this.pP.Tgn()) {
            str2 = "banner_ad";
            i2 = 2;
        } else {
            str = str3;
            i = 1;
            if (this.pP.Jz() == 4) {
                this.vSq = Bc.IlO(this.tl, this.pP, str);
            }
            com.bytedance.sdk.openadsdk.core.MY.IlO ilO2 = new com.bytedance.sdk.openadsdk.core.MY.IlO(this.tl, this.pP, str, i);
            this.lMM = ilO2;
            ilO2.IlO(this);
            this.lMM.MY(true);
            if (!this.oc) {
                this.lMM.IlO(true);
            } else {
                this.lMM.IlO(false);
                this.lMM.EO(true);
            }
            this.lMM.IlO(this.dY);
            this.lMM.Cc(true);
            this.lMM.IlO(new MY.IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.1
                @Override // com.bytedance.sdk.openadsdk.core.MY.MY.IlO
                public void IlO(View view, int i3) {
                    if (Cc.this.mmj != null) {
                        Cc.this.mmj.IlO(view, i3);
                    }
                }
            });
            vce = this.vSq;
            if (vce != null && (ilO = this.lMM) != null) {
                ilO.IlO(vce);
            }
            if (pP()) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.MY.IlO ilO3 = new com.bytedance.sdk.openadsdk.core.MY.IlO(this.tl, this.pP, str, i) { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.2
                @Override // com.bytedance.sdk.openadsdk.core.MY.IlO
                public boolean MY() {
                    boolean zIlO = Cc.this.OOq != null ? Cc.this.OOq.IlO() : false;
                    Cc.this.Cc.getVisibility();
                    return zIlO || Cc.this.Cc.getVisibility() == 0;
                }

                @Override // com.bytedance.sdk.openadsdk.core.MY.IlO
                public boolean EO() {
                    if (Cc.this.NV != null && Cc.this.NV.getVisibility() == 0) {
                        return true;
                    }
                    if (Cc.this.rp != null && Cc.this.rp.getVisibility() == 0) {
                        return true;
                    }
                    if (Cc.this.hp == null || Cc.this.hp.getVisibility() != 0) {
                        return Cc.this.bWL != null && Cc.this.bWL.getVisibility() == 0;
                    }
                    return true;
                }
            };
            this.nvX = ilO3;
            ilO3.IlO(new MY.IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.3
                @Override // com.bytedance.sdk.openadsdk.core.MY.MY.IlO
                public void IlO(View view, int i3) {
                    if (Cc.this.mmj != null) {
                        Cc.this.mmj.IlO(view, i3);
                    }
                }
            });
            this.nvX.MY(true);
            this.nvX.IlO(this.oc);
            this.nvX.IlO(this.dY);
            this.nvX.Cc(true);
            com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE vce2 = this.vSq;
            if (vce2 != null) {
                this.nvX.IlO(vce2);
            }
            this.nvX.IlO(this);
            return;
        }
        str = str2;
        i = i2;
        if (this.pP.Jz() == 4) {
        }
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO22 = new com.bytedance.sdk.openadsdk.core.MY.IlO(this.tl, this.pP, str, i);
        this.lMM = ilO22;
        ilO22.IlO(this);
        this.lMM.MY(true);
        if (!this.oc) {
        }
        this.lMM.IlO(this.dY);
        this.lMM.Cc(true);
        this.lMM.IlO(new MY.IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.1
            @Override // com.bytedance.sdk.openadsdk.core.MY.MY.IlO
            public void IlO(View view, int i3) {
                if (Cc.this.mmj != null) {
                    Cc.this.mmj.IlO(view, i3);
                }
            }
        });
        vce = this.vSq;
        if (vce != null) {
            ilO.IlO(vce);
        }
        if (pP()) {
        }
    }

    private boolean pP() {
        return oeT.Cc(this.pP) && (!com.bytedance.sdk.openadsdk.core.NV.tV.IlO(this.pP.nvX()) ? this.pP.uvo() == null : this.pP.Ea() == null) && this.pP.lMM() == 1;
    }

    public void IlO(vCE.IlO ilO) {
        this.mmj = ilO;
    }

    public void IlO(PAGNativeAd pAGNativeAd) {
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO = this.lMM;
        if (ilO != null) {
            ilO.IlO(pAGNativeAd);
        }
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO2 = this.nvX;
        if (ilO2 != null) {
            ilO2.IlO(pAGNativeAd);
        }
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY hp() {
        return this.tV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void IlO(Context context, View view) {
        View eo;
        System.currentTimeMillis();
        oeT oet = this.pP;
        if ((oet == null || ((!oet.fo() && !this.pP.Tgn()) || hp.aP().jM())) && view != null) {
            view.setKeepScreenOn(true);
        }
        com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo2 = this.dY;
        if (eo2 != null && eo2.bWL()) {
            eo = new com.bykv.vk.openvk.IlO.IlO.IlO.vCE.tV(this.tl);
        } else {
            eo = new com.bykv.vk.openvk.IlO.IlO.IlO.vCE.EO(this.tl);
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(eo, 0, layoutParams);
        }
        BS.IlO(eo, 8);
        this.tV = (com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY) eo;
        this.Cc = (ImageView) view.findViewById(zPa.xJ);
        this.vCE = view.findViewById(zPa.XvI);
        this.Bc = view.findViewById(zPa.BC);
        this.lEW = (ImageView) view.findViewById(zPa.IRy);
        this.DmF = view.findViewById(zPa.NST);
        System.currentTimeMillis();
    }

    void IlO(View view, Context context) {
        View view2;
        if (view == null || context == null || (view2 = this.DmF) == null || view2.getParent() == null || this.NV != null) {
            return;
        }
        this.NV = this.DmF;
        this.EV = (ImageView) view.findViewById(zPa.ao);
        this.rp = view.findViewById(zPa.aP);
        this.hp = (com.bytedance.sdk.openadsdk.core.widget.IlO) view.findViewById(zPa.ssS);
        this.bWL = (TextView) view.findViewById(zPa.gQ);
        this.ea = (TextView) view.findViewById(zPa.HSR);
        this.zPa = (TextView) view.findViewById(zPa.AK);
    }

    void bWL() {
        if (this.wPn == null || this.OOq != null) {
            return;
        }
        System.currentTimeMillis();
        es esVar = new es();
        this.OOq = esVar;
        esVar.IlO(this.tl, this.EO);
        this.OOq.IlO(this.wPn, this);
        System.currentTimeMillis();
    }

    public boolean IlO(int i, com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY my, boolean z) {
        es esVar = this.OOq;
        return esVar == null || esVar.IlO(i, my, z);
    }

    public void ea() {
        es esVar = this.OOq;
        if (esVar != null) {
            esVar.IlO(false);
        }
    }

    public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.tV.IlO ilO) {
        if (ilO instanceof IlO) {
            this.wPn = (IlO) ilO;
            bWL();
        }
    }

    boolean zPa() {
        return this.wPn != null;
    }

    void tV() {
        this.tV.IlO(this);
        this.Cc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (Cc.this.zPa()) {
                    if (Cc.this.zPa == null || Cc.this.zPa.getVisibility() != 0) {
                        Cc.this.wPn.IlO(Cc.this, view);
                    }
                }
            }
        });
    }

    public void EO(int i) {
        BS.IlO((View) this.EO, 0);
        com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY my = this.tV;
        if (my != null) {
            my.setVisibility(i);
        }
    }

    public void tV(boolean z) {
        this.oc = z;
        if (z) {
            com.bytedance.sdk.openadsdk.core.MY.IlO ilO = this.lMM;
            if (ilO != null) {
                ilO.IlO(true);
            }
            com.bytedance.sdk.openadsdk.core.MY.IlO ilO2 = this.nvX;
            if (ilO2 != null) {
                ilO2.IlO(true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO3 = this.lMM;
        if (ilO3 != null) {
            ilO3.IlO(false);
        }
        com.bytedance.sdk.openadsdk.core.MY.IlO ilO4 = this.nvX;
        if (ilO4 != null) {
            ilO4.IlO(false);
        }
    }

    public void IlO(int i, int i2) {
        if (i == -1) {
            i = BS.EO(this.tl);
        }
        if (i <= 0) {
            return;
        }
        this.f5402cl = i;
        if (AXM() || NV() || (this.kBB & 8) == 8) {
            this.cL = i2;
        } else {
            this.cL = Cc(i);
        }
        MY(this.f5402cl, this.cL);
    }

    public void MY(boolean z, boolean z2) {
        ImageView imageView = this.Cc;
        if (imageView != null) {
            if (z) {
                imageView.setImageDrawable(EV.IlO(this.tl, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageDrawable(EV.IlO(this.tl, "tt_stop_movebar_textpage"));
            }
        }
    }

    public void MY(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.EO.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (i == -1 || i == -2 || i > 0) {
            layoutParams.width = i;
        }
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.height = i2;
        }
        this.EO.setLayoutParams(layoutParams);
    }

    private int Cc(int i) {
        if (this.es <= 0 || this.xF <= 0) {
            return 0;
        }
        int iMY = BS.MY(this.tl, 228.0f);
        int iMY2 = BS.MY(this.tl, 160.0f);
        int i2 = (int) (this.xF * ((i * 1.0f) / this.es));
        return i2 > iMY ? iMY : i2 < iMY2 ? iMY2 : i2;
    }

    public void EO(int i, int i2) {
        this.es = i;
        this.xF = i2;
    }

    public void EO(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.EO.getParent() == null) {
            viewGroup.addView(this.EO);
        }
        tV(0);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY
    public View EO() {
        return this.EO;
    }

    public void Bc() {
        oeT oet;
        BS.vCE(this.vCE);
        BS.vCE(this.Bc);
        if (this.lEW != null && (oet = this.pP) != null && oet.fdM() != null && this.pP.fdM().NV() != null) {
            BS.vCE(this.lEW);
            com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(this.pP.fdM().NV(), this.pP.fdM().EO(), this.pP.fdM().MY(), this.lEW, this.pP);
        }
        if (this.Cc.getVisibility() == 0) {
            BS.IlO((View) this.Cc, 8);
        }
    }

    public void cl() {
        BS.vCE(this.vCE);
        BS.vCE(this.Bc);
        if (this.Cc.getVisibility() == 0) {
            BS.IlO((View) this.Cc, 8);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY
    public void IlO() {
        IlO(false, this.AXM);
        es();
    }

    public void cL() {
        BS.IlO((View) this.EO, 0);
        com.bykv.vk.openvk.IlO.IlO.IlO.vCE.MY my = this.tV;
        if (my != null) {
            BS.IlO(my.getView(), 0);
        }
    }

    void es() {
        try {
            BS.IlO(this.NV, 8);
            BS.IlO((View) this.EV, 8);
            BS.IlO(this.rp, 8);
            BS.IlO((View) this.hp, 8);
            BS.IlO((View) this.bWL, 8);
            BS.IlO((View) this.ea, 8);
            BS.IlO((View) this.zPa, 8);
        } catch (Exception unused) {
        }
    }

    public void xF() {
        ImageView imageView = this.EV;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        com.bytedance.sdk.openadsdk.core.widget.IlO ilO = this.hp;
        if (ilO != null) {
            ilO.setImageBitmap(null);
        }
    }

    private void vCE(int i) {
        BS.IlO(this.rp, i);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY
    public void IlO(boolean z) {
        this.YA = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x021b  */
    /* JADX INFO: renamed from: IlO, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void IlO2(oeT oet, WeakReference<Context> weakReference, boolean z) {
        final oeT oet2;
        String strGm;
        oeT oet3;
        oeT oet4;
        if (oet == null) {
            return;
        }
        IlO(false, this.AXM);
        IlO(this.EO, com.bytedance.sdk.openadsdk.core.cl.IlO());
        View view = this.NV;
        if (view != null) {
            BS.IlO(view, 0);
        }
        ImageView imageView = this.EV;
        if (imageView != null) {
            BS.IlO((View) imageView, 0);
        }
        BS.IlO(this.rp, 0);
        if (this.EV == null || (oet4 = this.pP) == null || oet4.fdM() == null || this.pP.fdM().NV() == null) {
            oet2 = oet;
        } else {
            oet2 = oet;
            com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(this.pP.fdM().NV(), this.pP.fdM().EO(), this.pP.fdM().MY(), this.EV, oet2);
        }
        if (!TextUtils.isEmpty(oet2.hL())) {
            strGm = oet2.hL();
        } else if (!TextUtils.isEmpty(oet2.dm())) {
            strGm = oet2.dm();
        } else if (TextUtils.isEmpty(oet2.gm())) {
            strGm = "";
        } else {
            strGm = oet2.gm();
        }
        if (this.hp != null && (oet3 = this.pP) != null && oet3.HTA() != null && this.pP.HTA().IlO() != null) {
            BS.IlO((View) this.hp, 0);
            BS.IlO((View) this.bWL, 4);
            oeT oet5 = this.pP;
            if (oet5 != null && oet5.xJ()) {
                com.bytedance.sdk.openadsdk.DmF.tV.IlO(this.pP.HTA()).EO(1).IlO(new com.bytedance.sdk.openadsdk.DmF.MY(oet2, this.pP.HTA().IlO(), new com.bytedance.sdk.component.Cc.zPa() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.5
                    @Override // com.bytedance.sdk.component.Cc.zPa
                    public void IlO(com.bytedance.sdk.component.Cc.EV ev) {
                        Object objMY = ev.MY();
                        if (objMY != null) {
                            if (objMY instanceof Bitmap) {
                                if (Cc.this.hp != null) {
                                    Cc.this.hp.setImageBitmap((Bitmap) objMY);
                                }
                            } else if ((objMY instanceof Drawable) && Cc.this.hp != null) {
                                if (Build.VERSION.SDK_INT >= 28 && (objMY instanceof AnimatedImageDrawable)) {
                                    ((AnimatedImageDrawable) objMY).start();
                                }
                                Cc.this.hp.setImageDrawable((Drawable) objMY);
                            }
                            com.bytedance.sdk.openadsdk.tV.EO.MY(Cc.this.pP, Cc.this.pP != null ? zLG.EO(oet2.OyN()) : null, "load_vast_icon_success", (JSONObject) null);
                        }
                    }

                    @Override // com.bytedance.sdk.component.Cc.zPa
                    public void IlO(int i, String str, Throwable th) {
                        Cc.this.IlO(i, str, oet2);
                    }
                }));
                if (this.pP.QfH() != null && this.pP.QfH().MY() != null) {
                    this.pP.QfH().MY().MY(0L);
                }
            } else {
                com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO(this.pP.HTA(), this.hp, oet2);
            }
            oeT oet6 = this.pP;
            if (oet6 != null && oet6.xJ()) {
                try {
                    this.hp.setTag(570425345, "VAST_ICON");
                } catch (Throwable unused) {
                }
            }
            oeT oet7 = this.pP;
            if (oet7 != null && oet7.QfH() != null && this.pP.QfH().MY() != null) {
                final com.bytedance.sdk.openadsdk.core.EV.MY MY = this.pP.QfH().MY();
                com.bytedance.sdk.openadsdk.core.widget.IlO ilO = this.hp;
                if (ilO != null) {
                    ilO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.6
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.openadsdk.core.EV.MY my;
                            if (Cc.this.hp == null || !Cc.this.hp.isShown() || (my = MY) == null) {
                                return;
                            }
                            my.MY(Cc.this.getVideoProgress());
                        }
                    });
                }
            }
            if (pP()) {
                this.hp.setOnClickListener(this.nvX);
                this.hp.setOnTouchListener(this.nvX);
            } else {
                this.hp.setOnClickListener(this.lMM);
                this.hp.setOnTouchListener(this.lMM);
            }
        } else if (!TextUtils.isEmpty(strGm)) {
            BS.IlO((View) this.hp, 4);
            BS.IlO((View) this.bWL, 0);
            TextView textView = this.bWL;
            if (textView != null) {
                textView.setText(strGm.substring(0, 1));
                if (pP()) {
                    this.bWL.setOnClickListener(this.nvX);
                    this.bWL.setOnTouchListener(this.nvX);
                } else {
                    this.bWL.setOnClickListener(this.lMM);
                    this.bWL.setOnTouchListener(this.lMM);
                }
            }
        }
        if (this.ea != null && !TextUtils.isEmpty(strGm)) {
            this.ea.setText(strGm);
            this.ea.setTag(570425345, "VAST_TITLE");
        }
        BS.IlO((View) this.ea, 0);
        BS.IlO((View) this.zPa, 0);
        String strAa = oet2.aa();
        if (TextUtils.isEmpty(strAa)) {
            int iJz = oet2.Jz();
            if (iJz == 2 || iJz == 3) {
                strAa = pP.IlO(this.tl, "tt_video_mobile_go_detail");
            } else if (iJz == 4) {
                strAa = pP.IlO(this.tl, "tt_video_download_apk");
            } else if (iJz == 5) {
                strAa = pP.IlO(this.tl, "tt_video_dial_phone");
            } else if (iJz != 8) {
                strAa = pP.IlO(this.tl, "tt_video_mobile_go_detail");
            }
        }
        TextView textView2 = this.zPa;
        if (textView2 != null) {
            textView2.setText(strAa);
            this.zPa.setOnClickListener(this.lMM);
            this.zPa.setOnTouchListener(this.lMM);
        }
        if (this.YA) {
            return;
        }
        vCE(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(final int i, final String str, final oeT oet) {
        com.bytedance.sdk.openadsdk.tV.EO.IlO(new lEW("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.core.rp.MY.Cc.7
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i);
                    jSONObject.put("description", i + ":" + str);
                    jSONObject.put("url", Cc.this.pP.HTA().IlO());
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.tV.EO.MY(Cc.this.pP, Cc.this.pP != null ? zLG.EO(oet.OyN()) : null, "load_vast_icon_fail", jSONObject);
            }
        });
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY
    public void MY() {
        BS.Cc(this.vCE);
        BS.Cc(this.Bc);
        ImageView imageView = this.lEW;
        if (imageView != null) {
            BS.Cc(imageView);
        }
    }

    public void lEW() {
        BS.Cc(this.vCE);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.vCE.IlO
    public void IlO(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.tV.getHolder()) {
            return;
        }
        this.oeT = true;
        if (zPa()) {
            this.wPn.IlO(this, surfaceHolder);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.vCE.IlO
    public void IlO(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder != this.tV.getHolder()) {
            return;
        }
        zPa();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.vCE.IlO
    public void MY(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.tV.getHolder()) {
            return;
        }
        this.oeT = false;
        if (zPa()) {
            this.wPn.MY(this, surfaceHolder);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.vCE.IlO
    public void IlO(SurfaceTexture surfaceTexture, int i, int i2) {
        this.oeT = true;
        if (zPa()) {
            this.wPn.IlO(this, surfaceTexture);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.vCE.IlO
    public boolean IlO(SurfaceTexture surfaceTexture) {
        this.oeT = false;
        if (!zPa()) {
            return true;
        }
        this.wPn.MY(this, surfaceTexture);
        return true;
    }

    public void DmF() {
        tV(8);
        if (kBB()) {
            this.tV.setVisibility(8);
        }
        ImageView imageView = this.lEW;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        tV(8);
        BS.IlO(this.NV, 8);
        BS.IlO((View) this.EV, 8);
        BS.IlO(this.rp, 8);
        BS.IlO((View) this.hp, 8);
        BS.IlO((View) this.bWL, 8);
        BS.IlO((View) this.ea, 8);
        es esVar = this.OOq;
        if (esVar != null) {
            esVar.IlO(true);
        }
    }

    public boolean AXM() {
        return this.AXM;
    }

    public void IlO(boolean z, boolean z2, boolean z3) {
        BS.IlO((View) this.Cc, (!z || this.vCE.getVisibility() == 0) ? 8 : 0);
    }

    public void IlO(boolean z, boolean z2) {
        BS.IlO((View) this.Cc, 8);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.es.MY
    public void EV() {
        IlO(true, false);
    }

    public boolean oeT() {
        return this.oeT;
    }

    public void tV(int i) {
        this.vAh = i;
        BS.IlO((View) this.EO, i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.cl.IlO
    public boolean vAh() {
        es esVar = this.OOq;
        return esVar != null && esVar.IlO();
    }

    boolean kBB() {
        return (this.kBB & 4) != 4 || this.AXM;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY
    public void IlO(Drawable drawable) {
        ViewGroup viewGroup = this.EO;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.MY.IlO.InterfaceC0272IlO
    public long getVideoProgress() {
        if (this.DM <= 0) {
            oeT oet = this.pP;
            if (oet != null && oet.fdM() != null) {
                this.DM = (long) (this.pP.fdM().vCE() * 1000.0d);
            }
            com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO eo = this.dY;
            if (eo != null) {
                this.DM = eo.lEW();
            }
        }
        return this.DM;
    }
}
