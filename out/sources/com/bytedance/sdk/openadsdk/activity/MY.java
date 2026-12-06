package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.component.reward.EV;
import com.bytedance.sdk.openadsdk.core.Cc.lEW;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.vAh;
import com.bytedance.sdk.openadsdk.core.settings.hp;
import com.bytedance.sdk.openadsdk.rp.NV;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.DmF;
import com.bytedance.sdk.openadsdk.utils.bWL;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    private static com.bytedance.sdk.openadsdk.IlO.Cc.IlO EO;
    private static com.bytedance.sdk.openadsdk.IlO.EO.MY tV;
    private Bundle AXM;
    private com.bytedance.sdk.openadsdk.IlO.EO.MY DmF;
    private boolean EV;
    public bWL IlO;
    public EV MY;
    private boolean NV;
    private int OOq;
    private vCE bWL;
    private com.bytedance.sdk.openadsdk.core.Cc.EO cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.activity.EO f5364cl;
    private int ea;
    private lEW es;
    private Activity hp;
    private AbstractC0257MY kBB;
    private com.bytedance.sdk.openadsdk.IlO.Cc.IlO lEW;
    private final NV oc;
    private com.bytedance.sdk.openadsdk.bWL.EV oeT;
    private boolean pP;
    private boolean rp;
    private boolean tl;
    private com.bytedance.sdk.openadsdk.component.reward.top.EO vAh;
    private final oeT vCE;
    private boolean vSq;
    private Runnable wPn;
    private int xF;
    private com.bytedance.sdk.openadsdk.core.Cc.EO zPa;
    private final List<vCE> Cc = new ArrayList();
    private final Bundle Bc = new Bundle();

    public boolean IlO() {
        return this.rp;
    }

    public MY(Activity activity, oeT oet) {
        this.vCE = oet;
        this.hp = activity;
        this.oc = new NV(activity.getApplicationContext());
        xF();
    }

    private void xF() {
        boolean zHp = hp.aP().hp(String.valueOf(this.vCE.hFV()));
        int iMY = oeT() ? MY(0, zHp) : 0;
        if (this.Cc.isEmpty() && !OOq.EO(this.vCE)) {
            int i = iMY + 1;
            this.Cc.add(IlO(this, this.vCE, iMY, i));
            iMY = i;
        }
        IlO(iMY, zHp);
        if (this.vCE.EJ()) {
            this.MY = new EV(new EV.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.MY.1
                @Override // com.bytedance.sdk.openadsdk.component.reward.EV.IlO
                public void IlO() {
                    if (MY.this.EV().getBoolean("reward_verify", false) || MY.this.ea() || MY.this.EV().getBoolean("user_has_give_up_reward", false)) {
                        return;
                    }
                    for (vCE vce : MY.this.Cc) {
                        if (vce instanceof com.bytedance.sdk.openadsdk.activity.Cc) {
                            ((com.bytedance.sdk.openadsdk.activity.Cc) vce).EO(1);
                            return;
                        } else if (vce instanceof com.bytedance.sdk.openadsdk.activity.EO) {
                            ((com.bytedance.sdk.openadsdk.activity.EO) vce).MY(1);
                            return;
                        }
                    }
                }
            });
        }
    }

    private void IlO(int i, boolean z) {
        if ((IlO() || MY()) && Bc() != null) {
            return;
        }
        if (z || OOq.EO(this.vCE)) {
            this.Cc.add(new com.bytedance.sdk.openadsdk.activity.EO(this, this.vCE, i, i));
        } else if (EO()) {
            AXM();
        }
    }

    private void AXM() {
        this.IlO = DmF.IlO(this.hp, new DmF.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.MY.2
            @Override // com.bytedance.sdk.openadsdk.utils.DmF.IlO
            public View IlO() {
                if (MY.this.vAh != null) {
                    return MY.this.vAh.getCloseButton();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.utils.DmF.IlO
            public void MY() {
                if (MY.this.vAh != null) {
                    MY.this.vAh.setSkipInvisiable();
                }
            }
        });
    }

    private boolean oeT() {
        com.bytedance.sdk.openadsdk.core.model.IlO ilOIuH;
        oeT oet = this.vCE;
        boolean z = false;
        if (!(oet instanceof vAh) || (ilOIuH = ((vAh) oet).iuH()) == null) {
            return false;
        }
        boolean z2 = ilOIuH.hp() && hp.aP().tU();
        this.NV = z2;
        this.EV = z2 && 39 == this.vCE.vAh();
        if (this.NV && 40 == this.vCE.vAh()) {
            z = true;
        }
        this.rp = z;
        return this.NV;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0079 A[PHI: r6
      0x0079: PHI (r6v3 int) = (r6v0 int), (r6v2 int), (r6v2 int), (r6v0 int) binds: [B:14:0x003c, B:21:0x0059, B:23:0x0063, B:9:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int MY(int i, boolean z) {
        com.bytedance.sdk.openadsdk.core.model.IlO ilOIuH;
        List<oeT> listTV = ((vAh) this.vCE).iuH().tV();
        if (listTV != null) {
            int size = listTV.size();
            this.OOq = size;
            int i2 = 0;
            while (i2 < size) {
                oeT oet = listTV.get(i2);
                int i3 = i + 1;
                this.Cc.add(IlO(this, oet, i, i2));
                if (MY() || IlO()) {
                    boolean z2 = i2 == size + (-1);
                    if (z) {
                        if ((!z2 || IlO()) && IlO(oet)) {
                            this.Cc.add(new com.bytedance.sdk.openadsdk.activity.EO(this, oet, i3, i2));
                            i3 = i + 2;
                        }
                        if (z2 && (ilOIuH = ((vAh) this.vCE).iuH()) != null) {
                            vAh vah = new vAh(ilOIuH, oet);
                            i = i3 + 1;
                            com.bytedance.sdk.openadsdk.activity.EO eo = new com.bytedance.sdk.openadsdk.activity.EO(this, vah, i3, i2);
                            this.f5364cl = eo;
                            this.Cc.add(eo);
                        }
                    } else {
                        i = i3;
                    }
                }
                i2++;
            }
        }
        return i;
    }

    public boolean MY() {
        return this.EV;
    }

    public boolean IlO(oeT oet) {
        return (oet == null || oet.ie() == null || oet.ie().MY() <= 0) ? false : true;
    }

    private static vCE IlO(MY my, oeT oet, int i, int i2) {
        boolean zEJ = oet.EJ();
        AdSlot adSlotSsS = oet.ssS();
        if (adSlotSsS != null) {
            zEJ = adSlotSsS.getDurationSlotType() == 7;
        }
        if (zEJ) {
            return new com.bytedance.sdk.openadsdk.activity.Cc(my, oet, i, i2);
        }
        return new com.bytedance.sdk.openadsdk.activity.tV(my, oet, i, i2);
    }

    public boolean EO() {
        return this.NV;
    }

    public void IlO(TTAdActivity tTAdActivity, Bundle bundle, com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO, com.bytedance.sdk.openadsdk.IlO.EO.MY my) {
        this.AXM = bundle;
        this.xF = 1;
        this.zPa = new com.bytedance.sdk.openadsdk.core.Cc.EO(tTAdActivity);
        if (Build.VERSION.SDK_INT >= 35) {
            this.zPa.setFitsSystemWindows(true);
        }
        com.bytedance.sdk.openadsdk.core.Cc.EO eo = new com.bytedance.sdk.openadsdk.core.Cc.EO(tTAdActivity);
        this.cL = eo;
        this.zPa.addView(eo, new FrameLayout.LayoutParams(-1, -1));
        if (this.NV) {
            this.oeT = new com.bytedance.sdk.openadsdk.bWL.EV(tTAdActivity);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, BS.MY(tTAdActivity, 2.0f));
            layoutParams.gravity = 80;
            this.zPa.addView(this.oeT, layoutParams);
            lEW lew = new lEW(tTAdActivity);
            this.es = lew;
            lew.setTextColor(-1);
            this.es.setTextSize(15.0f);
            this.es.setShadowLayer(1.0f, 0.0f, 1.0f, ViewCompat.MEASURED_STATE_MASK);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.topMargin = BS.MY(tTAdActivity, 60.0f);
            layoutParams2.rightMargin = BS.MY(tTAdActivity, 16.0f);
            layoutParams2.gravity = 8388661;
            this.zPa.addView(this.es, layoutParams2);
            com.bytedance.sdk.openadsdk.component.reward.top.EO eo2 = new com.bytedance.sdk.openadsdk.component.reward.top.EO(tTAdActivity);
            this.vAh = eo2;
            this.zPa.addView(eo2, new FrameLayout.LayoutParams(-1, -2));
            this.vAh.IlO(this.vCE);
            this.vAh.setShowDislike(true);
        }
        this.lEW = ilO;
        this.DmF = my;
        if (ilO == null && bundle != null) {
            this.lEW = EO;
            EO = null;
        }
        if (my == null && bundle != null) {
            this.DmF = tV;
            tV = null;
        }
        EO(null, new Cc(1, null));
    }

    private void EO(vCE vce, Cc cc) {
        if (this.hp == null) {
            return;
        }
        tV();
        if (vce == null) {
            vCE vce2 = this.bWL;
            int i = vce2 != null ? vce2.DmF + 1 : 0;
            if (i < this.Cc.size()) {
                vce = this.Cc.get(i);
            }
            if (vce == null) {
                IlO(this.bWL);
                return;
            }
        }
        vCE vce3 = this.bWL;
        if (vce3 != null) {
            if (vce3 == vce) {
                return;
            }
            vce3.Cc(this.hp);
            this.bWL.EO(this.hp);
            View viewIlO = this.bWL.IlO();
            if (viewIlO != null) {
                this.cL.removeView(viewIlO);
            }
            this.bWL.ea();
            this.bWL.EV = false;
            if (MY() || IlO()) {
                vCE vce4 = this.bWL;
                if (vce4 instanceof com.bytedance.sdk.openadsdk.activity.IlO) {
                    int i2 = vce4.DmF + 1;
                    vCE vce5 = i2 < this.Cc.size() ? this.Cc.get(i2) : null;
                    if ((vce5 instanceof com.bytedance.sdk.openadsdk.activity.EO) && vce5 != vce) {
                        View viewIlO2 = vce5.IlO();
                        if (viewIlO2 != null && viewIlO2.getParent() != null && (viewIlO2.getParent() instanceof ViewGroup)) {
                            ((ViewGroup) viewIlO2.getParent()).removeView(viewIlO2);
                        }
                        vce5.ea();
                    }
                }
            }
        }
        vce.EV = true;
        vce.IlO(this.hp, cc);
        View viewIlO3 = vce.IlO();
        if (viewIlO3 != null) {
            ViewParent parent = viewIlO3.getParent();
            if (parent != null) {
                if (parent == this.cL) {
                    viewIlO3.setVisibility(0);
                } else if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(viewIlO3);
                }
            }
            if (viewIlO3.getParent() == null) {
                this.cL.addView(viewIlO3, new ViewGroup.LayoutParams(-1, -1));
            }
            if (!this.vSq) {
                ViewParent parent2 = this.zPa.getParent();
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(this.zPa);
                }
                this.hp.setContentView(this.zPa);
                this.vSq = true;
            }
        }
        vCE vce6 = this.bWL;
        this.bWL = vce;
        IlO(vce6, vce, cc);
    }

    private void IlO(vCE vce, vCE vce2, Cc cc) {
        if (this.NV) {
            if (MY() || IlO()) {
                if (this.kBB == null) {
                    if (vce2 instanceof com.bytedance.sdk.openadsdk.activity.tV) {
                        this.kBB = new IlO(this, this.vCE, this.vAh);
                    } else {
                        this.kBB = new tV(this, this.vCE, this.vAh);
                    }
                }
                int iMY = 0;
                for (int i = vce2.DmF; i < this.Cc.size(); i++) {
                    vCE vce3 = this.Cc.get(i);
                    if (vce3.kBB()) {
                        break;
                    }
                    if (vce3 instanceof com.bytedance.sdk.openadsdk.activity.IlO) {
                        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myFdM = vce3.lEW.fdM();
                        iMY = myFdM != null ? (int) (((double) iMY) + myFdM.vCE()) : (int) (((long) iMY) + 10);
                    } else if (vce3 instanceof com.bytedance.sdk.openadsdk.activity.EO) {
                        iMY += vce3.lEW.ie().MY();
                    }
                }
                this.kBB.IlO(iMY, vce2.lEW);
                if (vce2 instanceof com.bytedance.sdk.openadsdk.activity.EO) {
                    if (!vce2.kBB()) {
                        this.kBB.IlO(vce2.lEW.ie().MY());
                    } else {
                        MY(vce);
                    }
                }
                bWL bwl = this.IlO;
                if (bwl != null && vce == null) {
                    bwl.IlO(iMY * 1000);
                }
                if (vce2 instanceof com.bytedance.sdk.openadsdk.activity.IlO) {
                    this.ea++;
                    IlO(0.0f);
                    this.es.setText(this.hp.getString(pP.MY(cl.IlO(), "tt_multiple_ad_indicator"), new Object[]{Integer.valueOf(vce2.NV + 1), Integer.valueOf(this.OOq)}));
                    this.es.setVisibility(0);
                } else {
                    this.es.setVisibility(8);
                }
            } else {
                boolean z = vce2 instanceof com.bytedance.sdk.openadsdk.activity.IlO;
                if (z) {
                    this.ea++;
                    IlO(0.0f);
                    if (this.kBB == null) {
                        if (vce2 instanceof com.bytedance.sdk.openadsdk.activity.tV) {
                            this.kBB = new IlO(this, this.vCE, this.vAh);
                        } else {
                            this.kBB = new tV(this, this.vCE, this.vAh);
                        }
                    }
                    int iVCE = 0;
                    for (int i2 = vce2.DmF; i2 < this.Cc.size(); i2++) {
                        vCE vce4 = this.Cc.get(i2);
                        if (vce4 instanceof com.bytedance.sdk.openadsdk.activity.EO) {
                            break;
                        }
                        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myFdM2 = vce4.lEW.fdM();
                        iVCE = myFdM2 != null ? (int) (((double) iVCE) + myFdM2.vCE()) : (int) (((long) iVCE) + 10);
                    }
                    this.kBB.IlO(iVCE, vce2.lEW);
                    bWL bwl2 = this.IlO;
                    if (bwl2 != null && vce == null) {
                        bwl2.IlO(iVCE * 1000);
                    }
                } else if (vce2 instanceof com.bytedance.sdk.openadsdk.activity.EO) {
                    MY(vce);
                }
                if (z) {
                    this.es.setText(this.hp.getString(pP.MY(cl.IlO(), "tt_multiple_ad_indicator"), new Object[]{Integer.valueOf(vce2.DmF + 1), Integer.valueOf(this.OOq)}));
                } else {
                    this.es.setVisibility(8);
                }
            }
        }
        for (int i3 = vce != null ? vce.DmF : 0; i3 < this.Cc.size(); i3++) {
            this.Cc.get(i3).IlO(vce, vce2, cc);
        }
        vce2.IlO(this.hp, this.AXM);
        int i4 = this.xF;
        if (i4 == 2) {
            vce2.tV(this.hp);
            return;
        }
        if (i4 == 3) {
            vce2.tV(this.hp);
            vce2.MY(this.hp);
            vce2.MY(true);
        } else if (i4 == 4) {
            vce2.MY(false);
            vce2.Cc(this.hp);
        } else {
            if (i4 != 5) {
                return;
            }
            vce2.EO(this.hp);
        }
    }

    private void MY(vCE vce) {
        com.bytedance.sdk.openadsdk.bWL.EV ev = this.oeT;
        if (ev != null) {
            BS.Bc(ev);
            this.oeT = null;
        }
        com.bytedance.sdk.openadsdk.component.reward.top.EO eo = this.vAh;
        if (eo != null) {
            BS.Bc(eo);
            BS.Bc(this.vAh.getITopLayout());
            this.vAh = null;
        }
        AbstractC0257MY abstractC0257MY = this.kBB;
        if (abstractC0257MY != null) {
            abstractC0257MY.EO();
        }
        if (vce instanceof com.bytedance.sdk.openadsdk.activity.Cc) {
            ((com.bytedance.sdk.openadsdk.activity.Cc) vce).vAh();
        }
        bWL bwl = this.IlO;
        if (bwl != null) {
            bwl.EO();
        }
    }

    public void IlO(TTAdActivity tTAdActivity) {
        this.xF = 2;
        vCE vce = this.bWL;
        if (vce != null) {
            vce.tV(tTAdActivity);
        }
    }

    public void MY(TTAdActivity tTAdActivity) {
        this.xF = 3;
        vCE vce = this.bWL;
        if (vce != null) {
            vce.MY(tTAdActivity);
        }
        AbstractC0257MY abstractC0257MY = this.kBB;
        if (abstractC0257MY != null) {
            abstractC0257MY.MY();
        }
        bWL bwl = this.IlO;
        if (bwl != null) {
            bwl.IlO();
        }
        EV ev = this.MY;
        if (ev != null) {
            ev.MY();
        }
    }

    public void IlO(boolean z) {
        vCE vce = this.bWL;
        if (vce != null) {
            vce.MY(z);
        }
    }

    public void EO(TTAdActivity tTAdActivity) {
        this.xF = 4;
        vCE vce = this.bWL;
        if (vce != null) {
            vce.Cc(tTAdActivity);
        }
        AbstractC0257MY abstractC0257MY = this.kBB;
        if (abstractC0257MY != null) {
            abstractC0257MY.IlO();
        }
        bWL bwl = this.IlO;
        if (bwl != null) {
            bwl.MY();
        }
        EV ev = this.MY;
        if (ev != null) {
            ev.IlO();
        }
    }

    public void tV(TTAdActivity tTAdActivity) {
        this.xF = 5;
        vCE vce = this.bWL;
        if (vce != null) {
            vce.EO(tTAdActivity);
        }
    }

    public void IlO(TTAdActivity tTAdActivity, Bundle bundle) {
        com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO = this.lEW;
        if (ilO != null) {
            EO = ilO;
            return;
        }
        com.bytedance.sdk.openadsdk.IlO.EO.MY my = this.DmF;
        if (my != null) {
            tV = my;
        }
    }

    public void Cc(TTAdActivity tTAdActivity) {
        this.xF = 6;
        int iTV = tV();
        for (vCE vce : this.Cc) {
            if (vce.DmF >= iTV) {
                vce.ea();
            }
        }
        vCE vce2 = this.bWL;
        if (vce2 != null) {
            vce2.wPn();
        }
        vCE vce3 = this.bWL;
        if (vce3 != null && !vce3.es() && !this.vCE.uAj()) {
            com.bytedance.sdk.openadsdk.core.bWL.MY().post(new EO(this.vCE));
        }
        AbstractC0257MY abstractC0257MY = this.kBB;
        if (abstractC0257MY != null) {
            abstractC0257MY.EO();
        }
        bWL bwl = this.IlO;
        if (bwl != null) {
            bwl.EO();
        }
        this.bWL = null;
        this.hp = null;
    }

    public int tV() {
        vCE vce = this.bWL;
        if (vce != null) {
            return vce.DmF;
        }
        return -1;
    }

    public void IlO(vCE vce, Cc cc) {
        vCE vce2 = this.bWL;
        if (vce2 == null || vce2 == vce) {
            EO(null, cc);
        }
    }

    public void MY(vCE vce, Cc cc) {
        vCE vce2 = this.bWL;
        if (vce2 == null || vce2 == vce) {
            if (vce2 != null && (vce2 instanceof com.bytedance.sdk.openadsdk.activity.IlO)) {
                final long jRp = (vce2.oeT() == null || this.bWL.oeT().vAh == null) ? 0L : this.bWL.oeT().vAh.rp();
                final int i = this.bWL.NV + 1;
                com.bytedance.sdk.openadsdk.tV.EO.IlO(System.currentTimeMillis(), this.bWL.lEW, this.bWL.b_(), "dislike_skip", new com.bytedance.sdk.openadsdk.ea.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.activity.MY.3
                    @Override // com.bytedance.sdk.openadsdk.ea.EO.IlO
                    public JSONObject IlO() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put(TypedValues.TransitionType.S_DURATION, jRp);
                            com.bytedance.sdk.openadsdk.tV.EO.IlO(i, jSONObject);
                            return jSONObject;
                        } catch (Throwable th) {
                            th.getMessage();
                            return jSONObject;
                        }
                    }
                });
            }
            vCE vceLEW = lEW();
            if (vceLEW == null) {
                vceLEW = Bc();
            }
            EO(vceLEW, cc);
        }
    }

    public void IlO(vCE vce) {
        Activity activity = this.hp;
        if (activity != null) {
            activity.finish();
        }
    }

    public Activity Cc() {
        return this.hp;
    }

    public void IlO(vCE vce, boolean z, boolean z2, boolean z3, int i) {
        com.bytedance.sdk.openadsdk.activity.EO eoBc;
        vCE vce2 = this.bWL;
        if ((vce2 == null || vce2 == vce) && (eoBc = Bc()) != null) {
            Cc cc = new Cc(i, vce != null ? vce.oeT() : null);
            cc.IlO.putBoolean("isSkip", z);
            cc.IlO.putBoolean("force", z2);
            cc.IlO.putBoolean("isFromLandingPage", z3);
            EO(eoBc, cc);
        }
    }

    public void IlO(Activity activity) {
        vCE vce = this.bWL;
        if (vce != null) {
            vce.IlO(activity);
        }
    }

    public void vCE() {
        vCE vce = this.bWL;
        if (vce != null) {
            vce.cl();
        }
    }

    public com.bytedance.sdk.openadsdk.activity.EO Bc() {
        com.bytedance.sdk.openadsdk.activity.EO eo = this.f5364cl;
        if (eo != null) {
            return eo;
        }
        vCE vce = this.bWL;
        int i = vce != null ? vce.DmF : -1;
        int size = this.Cc.size() - 1;
        while (true) {
            if (size <= i) {
                break;
            }
            vCE vce2 = this.Cc.get(size);
            if (vce2 instanceof com.bytedance.sdk.openadsdk.activity.EO) {
                this.f5364cl = (com.bytedance.sdk.openadsdk.activity.EO) vce2;
                break;
            }
            size--;
        }
        return this.f5364cl;
    }

    public com.bytedance.sdk.openadsdk.activity.IlO lEW() {
        vCE vce;
        vCE vce2 = this.bWL;
        if (vce2 == null) {
            return null;
        }
        int i = vce2.DmF;
        do {
            i++;
            if (i >= this.Cc.size()) {
                return null;
            }
            vce = this.Cc.get(i);
        } while (!(vce instanceof com.bytedance.sdk.openadsdk.activity.IlO));
        return (com.bytedance.sdk.openadsdk.activity.IlO) vce;
    }

    public void IlO(float f) {
        com.bytedance.sdk.openadsdk.bWL.EV ev = this.oeT;
        if (ev == null) {
            return;
        }
        ev.setProgress(f);
        if (f == 0.0f && this.oeT.getVisibility() == 0) {
            this.oeT.setVisibility(4);
        } else {
            if (f <= 0.0f || this.oeT.getVisibility() == 0) {
                return;
            }
            this.oeT.setVisibility(0);
        }
    }

    public int DmF() {
        return this.ea;
    }

    public com.bytedance.sdk.openadsdk.component.reward.top.EO NV() {
        return this.vAh;
    }

    public void IlO(int i) {
        AbstractC0257MY abstractC0257MY = this.kBB;
        if (abstractC0257MY == null) {
            return;
        }
        if (i == 2) {
            abstractC0257MY.IlO();
            bWL bwl = this.IlO;
            if (bwl != null) {
                bwl.MY();
                return;
            }
            return;
        }
        if (i == 1) {
            abstractC0257MY.MY();
            bWL bwl2 = this.IlO;
            if (bwl2 != null) {
                bwl2.IlO();
                return;
            }
            return;
        }
        if (i == 3 || i == 4) {
            try {
                this.bWL.oeT().vAh.oc();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.EO("TTAD.AdSceneManager", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public vCE vAh() {
        return this.bWL;
    }

    public Bundle EV() {
        return this.Bc;
    }

    public void rp() {
        com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO = this.lEW;
        if (ilO != null) {
            ilO.onAdClicked();
            return;
        }
        com.bytedance.sdk.openadsdk.IlO.EO.MY my = this.DmF;
        if (my != null) {
            my.onAdClicked();
        }
    }

    public void hp() {
        com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO = this.lEW;
        if (ilO != null) {
            ilO.MY();
            return;
        }
        com.bytedance.sdk.openadsdk.IlO.EO.MY my = this.DmF;
        if (my != null) {
            my.MY();
        }
    }

    public void bWL() {
        if (cl()) {
            return;
        }
        cL();
        com.bytedance.sdk.openadsdk.IlO.Cc.IlO ilO = this.lEW;
        if (ilO != null) {
            ilO.IlO();
        } else {
            com.bytedance.sdk.openadsdk.IlO.EO.MY my = this.DmF;
            if (my != null) {
                my.IlO();
            }
        }
        Runnable runnable = this.wPn;
        if (runnable != null) {
            runnable.run();
            this.wPn = null;
        }
    }

    public boolean ea() {
        return this.tl;
    }

    public void zPa() {
        this.tl = true;
        EV ev = this.MY;
        if (ev != null) {
            ev.EO();
        }
    }

    public void IlO(final vCE vce, final boolean z, final int i, final String str, final int i2, final String str2) {
        Activity activity;
        if (!this.pP) {
            this.wPn = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.MY.4
                @Override // java.lang.Runnable
                public void run() {
                    MY.this.IlO(vce, z, i, str, i2, str2);
                }
            };
            return;
        }
        if (ea()) {
            return;
        }
        zPa();
        if (this.lEW == null || (activity = this.hp) == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.MY.5
            @Override // java.lang.Runnable
            public void run() {
                MY.this.lEW.IlO(z, i, str, i2, str2);
            }
        });
        if (EO()) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(System.currentTimeMillis(), vce.lEW, vce.b_(), z ? "reward_success" : "reward_fail");
        }
    }

    public boolean cl() {
        return this.pP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean kBB() {
        if (this.Cc.isEmpty()) {
            return false;
        }
        return this.Cc.get(r0.size() - 1) instanceof com.bytedance.sdk.openadsdk.activity.EO;
    }

    public void cL() {
        this.pP = true;
    }

    public void IlO(com.bytedance.sdk.openadsdk.activity.IlO ilO, boolean z) {
        AbstractC0257MY abstractC0257MY;
        if (ilO == null || ilO != this.bWL || (abstractC0257MY = this.kBB) == null) {
            return;
        }
        abstractC0257MY.IlO(z);
    }

    public static class Cc {
        public boolean Cc;
        public final com.bytedance.sdk.openadsdk.component.reward.IlO.IlO EO;
        public final Bundle IlO = new Bundle();
        public final int MY;
        public boolean tV;

        public Cc(int i, com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
            this.MY = i;
            this.EO = ilO;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.MY$MY, reason: collision with other inner class name */
    static abstract class AbstractC0257MY implements Handler.Callback {
        protected int Cc;
        private final Context DmF;
        protected float EO;
        private boolean EV;
        protected final MY IlO;
        protected final oeT MY;
        private boolean NV;
        private float hp;
        private final com.bytedance.sdk.openadsdk.component.reward.top.EO lEW;
        private boolean rp;
        protected int tV;
        private final Handler Bc = new Handler(Looper.getMainLooper(), this);
        protected int vCE = -1;
        private final int bWL = 1000;
        private int ea = 1000;

        protected abstract int IlO(oeT oet);

        public AbstractC0257MY(MY my, oeT oet, com.bytedance.sdk.openadsdk.component.reward.top.EO eo) {
            this.IlO = my;
            this.MY = oet;
            this.lEW = eo;
            this.DmF = eo.getContext();
            this.tV = IlO(oet);
        }

        public void IlO() {
            this.Bc.removeMessages(this.Cc);
        }

        public void MY() {
            if (this.tV < 0 || this.NV || this.EV) {
                return;
            }
            this.Bc.removeMessages(this.Cc);
            this.Bc.sendEmptyMessage(this.Cc);
        }

        public void IlO(boolean z) {
            if (z) {
                this.ea = (int) (1000.0f / this.hp);
            } else {
                this.ea = 1000;
            }
        }

        public void EO() {
            this.Bc.removeMessages(this.Cc);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                if (this.tV > 0) {
                    com.bytedance.sdk.openadsdk.component.reward.top.EO eo = this.lEW;
                    StringBuilder sb = new StringBuilder();
                    int i = this.tV;
                    this.tV = i - 1;
                    eo.setSkipText(sb.append(i).append("s").toString());
                    tV();
                    if (this.tV >= 0) {
                        this.Bc.removeMessages(message.what);
                        this.Bc.sendEmptyMessageDelayed(message.what, this.ea);
                    }
                } else {
                    MY(3);
                    Cc();
                }
            } else if (message.what == 2) {
                if (this.tV > 0) {
                    com.bytedance.sdk.openadsdk.component.reward.top.EO eo2 = this.lEW;
                    StringBuilder sb2 = new StringBuilder();
                    int i2 = this.tV;
                    this.tV = i2 - 1;
                    eo2.setSkipText(sb2.append(i2).append("s").toString());
                    tV();
                    if (this.tV >= 0) {
                        this.Bc.removeMessages(message.what);
                        this.Bc.sendEmptyMessageDelayed(message.what, this.ea);
                    }
                } else {
                    MY(3);
                    Cc();
                }
            } else if (message.what == 3 && this.vCE > 0) {
                tV();
                if (this.vCE >= 0) {
                    this.Bc.removeMessages(message.what);
                    this.Bc.sendEmptyMessageDelayed(message.what, 1000L);
                }
            }
            return true;
        }

        private void tV() {
            int i = this.vCE;
            if (i > 0) {
                this.vCE = i - 1;
            }
            if (this.vCE == 0 && this.rp) {
                this.rp = false;
                MY my = this.IlO;
                if (my == null || my.vAh() == null) {
                    return;
                }
                vCE vceVAh = this.IlO.vAh();
                if (vceVAh instanceof com.bytedance.sdk.openadsdk.activity.EO) {
                    ((com.bytedance.sdk.openadsdk.activity.EO) vceVAh).cL();
                }
            }
        }

        private void MY(int i) {
            if (this.vCE > 0 && this.rp && i == 3) {
                this.Bc.removeMessages(i);
                this.Bc.sendEmptyMessageDelayed(i, 1000L);
            }
        }

        private void Cc() {
            if (this.IlO.kBB()) {
                this.lEW.showSkipButton();
                this.NV = true;
            } else {
                this.EV = true;
                this.lEW.showCloseButton();
            }
        }

        public void IlO(int i) {
            this.vCE = i;
            if (i > 0) {
                this.rp = true;
                if (this.tV <= 0 || this.NV) {
                    MY(3);
                }
            }
        }

        public void IlO(int i, oeT oet) {
            if (oet != null && oet.eeU() != null) {
                this.hp = oet.eeU().IlO();
            }
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.AdSceneManager", "onSceneChanged: newTotalVideoDuration=" + i + ", countDownSeconds=" + this.tV + ", hasShowSkip=" + this.NV + ", hasShowClose=" + this.EV + ", msgType=" + this.Cc);
            if (this.NV || this.EV) {
                return;
            }
            float f = i;
            this.EO = f;
            int i2 = this.Cc;
            if (f <= this.tV) {
                this.Cc = 2;
                this.tV = (int) f;
            } else if (i2 == 0) {
                this.Cc = 1;
            }
            int i3 = this.Cc;
            if (i2 == i3 && this.Bc.hasMessages(i3)) {
                return;
            }
            this.Bc.removeCallbacksAndMessages(null);
            this.Bc.sendEmptyMessage(this.Cc);
        }
    }

    static class tV extends AbstractC0257MY {
        private final int Bc;
        private boolean DmF;
        private int lEW;

        public tV(MY my, oeT oet, com.bytedance.sdk.openadsdk.component.reward.top.EO eo) {
            super(my, oet, eo);
            if (oet != null) {
                if (oet.vSq() >= 0) {
                    this.Bc = Math.min(100, oet.vSq());
                    return;
                } else {
                    this.Bc = cl.tV().tl(String.valueOf(oet.hFV())).vCE;
                    return;
                }
            }
            this.Bc = 100;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.MY.AbstractC0257MY
        protected int IlO(oeT oet) {
            if (oet != null) {
                return oet.drv();
            }
            return 30;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.MY.AbstractC0257MY
        public void IlO(int i, oeT oet) {
            boolean z = this.Cc == 0;
            int i2 = this.tV;
            super.IlO(i, oet);
            if (!z) {
                if (this.EO < i2) {
                    this.lEW = (int) ((1.0f - (this.Bc / 100.0f)) * this.tV);
                }
            } else {
                if (this.Cc == 1) {
                    this.lEW = 3;
                } else {
                    this.lEW = (int) ((1.0f - (this.Bc / 100.0f)) * this.EO);
                }
                if (this.IlO.MY != null) {
                    this.IlO.MY.IlO(this.tV);
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.activity.MY.AbstractC0257MY, android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (!this.DmF && this.tV <= this.lEW) {
                this.DmF = true;
                vCE vceVAh = this.IlO.vAh();
                if (vceVAh instanceof com.bytedance.sdk.openadsdk.activity.Cc) {
                    ((com.bytedance.sdk.openadsdk.activity.Cc) vceVAh).vAh();
                } else if ((this.IlO.MY() || this.IlO.IlO()) && !vceVAh.kBB() && (vceVAh instanceof com.bytedance.sdk.openadsdk.activity.EO)) {
                    ((com.bytedance.sdk.openadsdk.activity.EO) vceVAh).Cc();
                }
            }
            super.handleMessage(message);
            return true;
        }
    }

    static class IlO extends AbstractC0257MY {
        public IlO(MY my, oeT oet, com.bytedance.sdk.openadsdk.component.reward.top.EO eo) {
            super(my, oet, eo);
        }

        @Override // com.bytedance.sdk.openadsdk.activity.MY.AbstractC0257MY
        protected int IlO(oeT oet) {
            if (oet != null) {
                return oet.IlO();
            }
            return 5;
        }
    }

    public NV es() {
        return this.oc;
    }

    public void IlO(View view) {
        if (view.getParent() != null) {
            return;
        }
        view.setVisibility(4);
        this.cL.addView(view, 0);
    }

    public void IlO(View view, boolean z) {
        if (view.getParent() == null && this.cL != null) {
            view.setVisibility(4);
            int childCount = this.cL.getChildCount();
            if (z) {
                this.cL.addView(view, 0);
            } else {
                this.cL.addView(view, childCount - 1);
            }
        }
    }

    public boolean MY(int i) {
        return i == this.Cc.size() - 1 && this.Cc.get(i) != null && (this.Cc.get(i) instanceof com.bytedance.sdk.openadsdk.activity.EO);
    }

    private static class EO implements Runnable {
        private final oeT IlO;

        public EO(oeT oet) {
            this.IlO = oet;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.IlO.uAj()) {
                return;
            }
            if (this.IlO.EJ()) {
                com.bytedance.sdk.openadsdk.component.reward.hp.IlO(cl.IlO()).IlO(this.IlO.ssS());
            } else {
                com.bytedance.sdk.openadsdk.component.reward.Cc.IlO(cl.IlO()).IlO(this.IlO.ssS());
            }
        }
    }
}
