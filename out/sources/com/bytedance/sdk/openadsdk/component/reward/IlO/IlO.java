package com.bytedance.sdk.openadsdk.component.reward.IlO;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.DmF;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    public final boolean AK;
    public boolean BO;
    public final Activity BS;
    public final boolean Bc;
    public final String Cc;
    public final com.bytedance.sdk.openadsdk.component.reward.view.NV DM;
    public boolean Dxv;
    public com.bytedance.sdk.openadsdk.activity.vCE ED;
    public final boolean EO;
    public int Ea;
    public final vSq HSR;
    public boolean HTA;
    public boolean Hg;
    public final int IlO;
    public int Jz;
    public final oeT MY;
    public final rp OOq;
    public com.bytedance.sdk.openadsdk.component.reward.EV PTq;
    private long VH;
    public final bWL YA;
    public com.bytedance.sdk.openadsdk.component.reward.top.EO aa;
    public com.bytedance.sdk.openadsdk.rp.NV dY;
    public boolean dm;
    public final Context gQ;
    public boolean gm;
    public float hL;
    public boolean ii;
    public final tV kBB;
    public final es lMM;
    public final Cc mmj;
    public boolean nm;
    public final ea nvX;
    public final vCE oc;
    public com.bytedance.sdk.openadsdk.common.hp pFe;
    public final lEW pP;
    public String quf;
    public boolean qvT;
    public com.bytedance.sdk.openadsdk.component.reward.MY.MY qz;
    public final com.bytedance.sdk.openadsdk.core.rp.tV.MY ssS;
    public final boolean tV;
    public final com.bytedance.sdk.openadsdk.component.reward.view.lEW tl;
    public com.bytedance.sdk.openadsdk.utils.bWL ts;
    public boolean uvo;
    public final cl vAh;
    public final int vCE;
    public final EO vSq;
    public int wD;
    public final EV wPn;
    public final com.bytedance.sdk.openadsdk.component.reward.view.Bc zLG;
    private long zTS;
    public int lEW = 0;
    public int DmF = 0;
    public final AtomicBoolean NV = new AtomicBoolean(false);
    public final AtomicBoolean EV = new AtomicBoolean(false);
    public final AtomicBoolean rp = new AtomicBoolean(false);
    public final AtomicBoolean hp = new AtomicBoolean(false);
    public final AtomicBoolean bWL = new AtomicBoolean(false);
    public final AtomicBoolean ea = new AtomicBoolean(false);
    public final AtomicBoolean zPa = new AtomicBoolean(false);

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    public final AtomicBoolean f5375cl = new AtomicBoolean(false);
    public final AtomicBoolean cL = new AtomicBoolean(false);
    public final AtomicBoolean es = new AtomicBoolean(false);
    public final AtomicBoolean xF = new AtomicBoolean(false);
    public final AtomicBoolean AXM = new AtomicBoolean(false);
    public final AtomicBoolean oeT = new AtomicBoolean(false);
    public boolean KC = false;
    public int fdM = 1;
    public long Tx = 0;

    public IlO(Activity activity, vSq vsq, oeT oet, com.bytedance.sdk.openadsdk.core.rp.tV.MY my, int i) {
        com.bytedance.sdk.openadsdk.component.reward.view.NV nv;
        this.BS = activity;
        this.ssS = my;
        Context contextIlO = com.bytedance.sdk.openadsdk.core.cl.IlO();
        this.gQ = contextIlO;
        this.MY = oet;
        this.IlO = i;
        this.AK = i == 0 || i == 2;
        this.qvT = i == 0 || i == 1;
        this.HSR = vsq;
        boolean z = oet.ssS().getDurationSlotType() == 7;
        this.tV = z;
        this.Cc = z ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.Hg = oet.vCE();
        this.Bc = com.bytedance.sdk.openadsdk.core.model.es.NV(oet);
        int iHFV = oet.hFV();
        this.vCE = iHFV;
        this.uvo = com.bytedance.sdk.openadsdk.core.cl.tV().zPa(String.valueOf(iHFV));
        this.EO = com.bytedance.sdk.openadsdk.core.settings.hp.aP().hp(String.valueOf(iHFV));
        this.OOq = i == 2 ? new hp(this) : new rp(this);
        if (i == 2) {
            nv = new com.bytedance.sdk.openadsdk.component.reward.view.EV(this);
        } else {
            nv = oet.vCE() ? new com.bytedance.sdk.openadsdk.component.reward.view.NV(this) : new com.bytedance.sdk.openadsdk.component.reward.view.DmF(this);
        }
        this.DM = nv;
        this.zLG = new com.bytedance.sdk.openadsdk.component.reward.view.Bc(this);
        this.vAh = new cl(this);
        this.kBB = new tV(this);
        this.pP = new lEW(this, oet);
        this.tl = new com.bytedance.sdk.openadsdk.component.reward.view.lEW(this);
        this.lMM = new es(this);
        this.nvX = new ea(this);
        this.YA = new bWL(this);
        this.mmj = new Cc(this);
        this.wPn = new EV(this);
        this.oc = new vCE(this);
        this.vSq = new EO(this);
        this.dY = new com.bytedance.sdk.openadsdk.rp.NV(contextIlO);
        this.ts = com.bytedance.sdk.openadsdk.utils.DmF.IlO(activity, new DmF.IlO() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.IlO.1
            @Override // com.bytedance.sdk.openadsdk.utils.DmF.IlO
            public View IlO() {
                if (IlO.this.DM != null) {
                    return IlO.this.DM.NV();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.utils.DmF.IlO
            public void MY() {
                if (IlO.this.YA != null) {
                    IlO.this.YA.Cc();
                }
            }
        });
    }

    public void IlO(boolean z) {
        this.ii = z;
        this.YA.tV(z);
    }

    public void IlO() {
        this.VH = SystemClock.elapsedRealtime();
    }

    public void MY() {
        if (this.VH <= 0) {
            this.VH = SystemClock.elapsedRealtime();
        }
        this.zTS += SystemClock.elapsedRealtime() - this.VH;
    }

    public long EO() {
        return this.zTS + (SystemClock.elapsedRealtime() - this.VH);
    }

    public boolean tV() {
        if (this.BO) {
            return this.gm || this.dm;
        }
        return false;
    }
}
