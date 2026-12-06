package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.activity.MY;
import com.bytedance.sdk.openadsdk.component.reward.IlO.Cc;
import com.bytedance.sdk.openadsdk.component.reward.MY.Bc;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.rp.tV.IlO;
import com.bytedance.sdk.openadsdk.tV.MY;
import com.bytedance.sdk.openadsdk.utils.ea;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public abstract class IlO extends vCE implements vSq.IlO, Cc.IlO, com.bytedance.sdk.openadsdk.core.rp.tV.MY {
    private Bundle Bc;
    private final AtomicBoolean Cc;
    protected com.bytedance.sdk.openadsdk.component.reward.IlO.IlO EO;
    protected final vSq IlO;
    protected com.bytedance.sdk.openadsdk.component.reward.MY.MY MY;
    private int bWL;
    private boolean ea;
    protected int tV;
    private int vCE;
    private boolean zPa;

    protected abstract void Bc();

    protected abstract void EO();

    public void IlO(int i) {
    }

    public abstract void IlO(Bundle bundle);

    public void IlO(boolean z) {
    }

    protected abstract void MY();

    @Override // com.bytedance.sdk.openadsdk.activity.vCE, com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void bWL() {
    }

    public void rp() {
    }

    public IlO(MY my, oeT oet, int i, int i2) {
        super(my, oet, i, i2);
        this.IlO = new vSq(Looper.getMainLooper(), this);
        this.Cc = new AtomicBoolean(false);
        this.vCE = 1;
        this.bWL = 0;
        this.ea = false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public final void IlO(Activity activity, Bundle bundle) {
        this.Bc = bundle;
        super.IlO(activity, bundle);
        IlO(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public final View IlO() {
        return this.EO.zLG;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public void IlO(Activity activity, MY.Cc cc) {
        super.IlO(activity, cc);
        this.vCE = this.lEW.BES();
        IlO(this.lEW, this.Bc);
        if (this.EO.BO && this.DmF > 0) {
            this.EO.uvo = cc.tV;
        }
        try {
            vAh();
            dY();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.AdScene", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.ea.EO.MY();
            OOq();
        }
    }

    private void IlO(oeT oet, Bundle bundle) {
        Activity activityTl = tl();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = new com.bytedance.sdk.openadsdk.component.reward.IlO.IlO(activityTl, this.IlO, oet, this, 1);
        this.EO = ilO;
        ilO.BO = pP().EO();
        this.EO.dm = pP().MY();
        this.EO.gm = pP().IlO();
        this.EO.aa = pP().NV();
        this.EO.ED = this;
        this.EO.dY = pP().es();
        Intent intent = activityTl.getIntent();
        com.bytedance.sdk.openadsdk.component.reward.IlO.MY.IlO(this.EO, intent, bundle);
        if (intent != null) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.MY.IlO(intent, this.EO);
            oet.IlO(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.EO.ii) {
            MY();
        }
        com.bytedance.sdk.openadsdk.component.reward.MY.MY myIlO = Bc.IlO(this.EO);
        this.MY = myIlO;
        this.EO.qz = myIlO;
        this.EO.mmj.IlO(this);
        if (this.EO.BO) {
            this.EO.vAh.IlO(new IlO.InterfaceC0293IlO() { // from class: com.bytedance.sdk.openadsdk.activity.IlO.1
                @Override // com.bytedance.sdk.openadsdk.core.rp.tV.IlO.InterfaceC0293IlO
                public void IlO(int i) {
                    MY myPP = IlO.this.pP();
                    if (myPP == null) {
                        return;
                    }
                    myPP.IlO(i);
                }
            });
            pP().NV().setShowSound(oeT.Cc(oet));
        }
        ea.IlO(this.EO);
        new StringBuilder("init: mAdType = ").append(this.MY);
    }

    private void vAh() {
        this.EO.zLG.IlO(this.MY);
        this.MY.IlO(this, this.IlO);
        this.MY.EV();
    }

    private void dY() {
        this.MY.IlO(this.hp);
        this.tV = (int) this.EO.vAh.YA();
        if (this.EO.BO) {
            IlO(this.EO.wPn.Cc());
            IlO(this.EO.wPn.tV());
        }
        EO();
        YA();
        if (this.EO.MY.QfH() == null || this.EO.MY.QfH().IlO() == null) {
            return;
        }
        this.EO.MY.QfH().IlO().IlO(0L);
    }

    private void IlO(com.bytedance.sdk.openadsdk.core.MY.MY my) {
        if (my != null) {
            HashMap map = new HashMap();
            try {
                int i = this.NV + 1;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
            my.IlO(map);
        }
    }

    private boolean lMM() {
        if (this.EO.NV.get() && this.EO.Bc) {
            return false;
        }
        if (this.lEW.vCE()) {
            return this.EO.NV.get();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public void IlO(Activity activity) {
        super.IlO(activity);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.EO;
        if (ilO == null) {
            return;
        }
        ilO.OOq.IlO();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public final void MY(Activity activity) {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my;
        super.MY(activity);
        if (this.EO == null || (my = this.MY) == null) {
            return;
        }
        my.cl();
        this.EO.KC = true;
        this.EO.OOq.MY(this.IlO);
        if (lMM()) {
            this.EO.YA.IlO(this.EO.MY.uF());
        }
        this.EO.DM.ea();
        this.EO.lMM.oeT();
        this.EO.pP.hp();
        if (this.MY.MY()) {
            this.EO.vAh.IlO(this.MY);
            this.EO.vAh.IlO(false, this, this.bWL != 0);
        }
        this.bWL++;
        nvX();
        if (this.EO.tl != null) {
            this.EO.tl.Bc();
        }
        this.EO.OOq.IlO(this.IlO);
        this.MY.es();
    }

    private void nvX() {
        if (this.lEW.vCE() && !this.ea) {
            this.ea = true;
            IlO().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.IlO.2
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.component.reward.IlO.vCE vce = IlO.this.EO.oc;
                    float[] fArrIlO = IlO.this.EO.OOq.IlO(IlO.this.vCE);
                    IlO ilO = IlO.this;
                    vce.IlO(fArrIlO, ilO, ilO.MY);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public void EO(Activity activity) {
        super.EO(activity);
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.MY;
        if (my == null) {
            return;
        }
        my.AXM();
    }

    private void YA() {
        if (this.lEW.vCE()) {
            return;
        }
        if (OOq.cL(this.EO.MY)) {
            IlO(false, MY.C0305MY.EO);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.MY;
        if (my != null) {
            my.IlO(this.EO.DM.vCE());
            this.MY.tl();
        }
    }

    public final void IlO(boolean z, int i) {
        IlO(z, false, i);
    }

    public final void IlO(boolean z, boolean z2, int i) {
        this.EO.mmj.IlO(z, z2, false, this.EO.qz, i);
    }

    @Override // com.bytedance.sdk.component.utils.vSq.IlO
    public final void IlO(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.MY;
        if (my == null) {
            return;
        }
        my.IlO(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public final void tV() {
        vSq();
        this.EO.MY.Ei();
        this.EO.MY.IlO(true);
        if (oeT.Cc(this.EO.MY)) {
            com.bytedance.sdk.openadsdk.tV.EO.MY(this.EO.MY, this.EO.Cc, this.EO.MY.VC());
        }
    }

    public void IlO(String str, JSONObject jSONObject) {
        if (str == null || !"skipToNextAd".equals(str) || pP() == null) {
            return;
        }
        pP().MY(this, MY(7));
    }

    protected final void Cc() {
        Message message = new Message();
        message.what = 400;
        if (this.lEW.EJ()) {
            IlO(10000);
        }
        this.IlO.sendMessageDelayed(message, 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public final void vCE() {
        if (this.Cc.compareAndSet(false, true)) {
            com.bytedance.sdk.component.utils.oeT.IlO("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            Bc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public final void lEW() {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.MY;
        if (my == null) {
            return;
        }
        my.hp();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public final void tV(Activity activity) {
        super.tV(activity);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.EO;
        if (ilO == null) {
            return;
        }
        ilO.lMM.lMM();
        com.bytedance.sdk.openadsdk.utils.tV.IlO(activity, this.EO.MY);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public final void Cc(Activity activity) {
        super.Cc(activity);
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.MY;
        if (my == null) {
            return;
        }
        my.xF();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public final void DmF() {
        this.EO.vAh.mmj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public final View NV() {
        return this.EO.vAh.DM();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public final void EV() {
        if (!this.EO.bWL.getAndSet(true) || OOq.EO(this.EO.MY)) {
            this.EO.wPn.IlO();
        }
    }

    protected final void hp() {
        this.IlO.removeMessages(400);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public void ea() {
        super.ea();
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.MY;
        if (my == null) {
            return;
        }
        my.oeT();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.Cc.IlO
    public void IlO(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.MY.MY my, int i) {
        IlO(z, z2, z3, i);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.Cc.IlO
    public void zPa() {
        EO eoBc;
        MY myPP = pP();
        if (myPP == null || (eoBc = myPP.Bc()) == null) {
            return;
        }
        eoBc.Bc();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public void cl() {
        super.cl();
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.MY;
        if (my != null) {
            my.vAh();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public void IlO(vCE vce, vCE vce2, MY.Cc cc) {
        super.IlO(vce, vce2, cc);
        if (vce == this && (vce2 instanceof EO)) {
            if (cc.MY == 3) {
                this.EO.vAh.IlO(!this.EO.vAh.nvX() ? 1 : 0, 2);
            } else if (cc.MY == 6) {
                this.EO.vAh.IlO(!this.EO.vAh.nvX() ? 1 : 0, !this.EO.vAh.nvX() ? 1 : 0);
            } else if (cc.MY == 5 && !oeT.Cc(this.EO.MY) && cc.Cc) {
                this.EO.vAh.IlO("skip", true);
            }
            this.EO.YA.IlO(false);
            this.EO.YA.tV(false);
        }
        if (vce2.DmF != 0 || this.DmF == 0) {
            return;
        }
        if (!TextUtils.isEmpty(this.lEW.mmj())) {
            this.lEW.DmF("0");
        }
        Map<String, Object> mapTN = this.lEW.tN();
        if (mapTN == null || !mapTN.containsKey("price")) {
            return;
        }
        mapTN.put("price", "0");
    }

    public void IlO(float f) {
        MY myPP = pP();
        if (myPP == null) {
            return;
        }
        myPP.IlO(f);
        if (this.zPa || f < this.lEW.Ipx() / 100.0f) {
            return;
        }
        this.zPa = true;
        IlO ilOLEW = myPP.lEW();
        if (ilOLEW != null) {
            ilOLEW.cL();
        }
    }

    public void cL() {
        com.bytedance.sdk.openadsdk.core.rp.IlO.MY myIlO = oeT.IlO(CacheDirFactory.getICacheDir(this.lEW.hHv()).IlO(), this.lEW);
        myIlO.IlO("material_meta", this.lEW);
        myIlO.IlO("ad_slot", this.lEW.ssS());
        com.bytedance.sdk.openadsdk.core.rp.Cc.IlO.IlO(myIlO, new com.bykv.vk.openvk.IlO.IlO.IlO.Cc.MY() { // from class: com.bytedance.sdk.openadsdk.activity.IlO.3
            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0202IlO
            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, int i) {
            }

            @Override // com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0202IlO
            public void IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo, int i, String str) {
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public boolean es() {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.EO;
        return ilO != null && ilO.vAh.vSq();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    protected String xF() {
        return this.EO.quf;
    }

    protected MY.Cc MY(int i) {
        MY.Cc cc = new MY.Cc(i, this.EO);
        cc.tV = this.EO.uvo;
        return cc;
    }

    public void AXM() {
        pP().IlO(this, MY(MY.C0305MY.MY));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public void MY(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.EO;
        if (ilO != null && ilO.wPn != null) {
            this.EO.wPn.MY(z);
            this.EO.wPn.EO(z);
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.EO;
        if (ilO2 == null || !(ilO2.qz instanceof com.bytedance.sdk.openadsdk.component.reward.MY.vCE)) {
            return;
        }
        ((com.bytedance.sdk.openadsdk.component.reward.MY.vCE) this.EO.qz).MY(z);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.vCE
    public com.bytedance.sdk.openadsdk.component.reward.IlO.IlO oeT() {
        return this.EO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void EO(boolean z) {
        if (pP() != null) {
            pP().IlO(this, z);
        }
    }
}
