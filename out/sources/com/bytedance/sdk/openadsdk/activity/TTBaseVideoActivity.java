package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.vSq;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.component.reward.IlO.lEW;
import com.bytedance.sdk.openadsdk.component.reward.MY.Bc;
import com.bytedance.sdk.openadsdk.component.reward.hp;
import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oc;
import com.bytedance.sdk.openadsdk.tV.MY;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.dY;
import com.bytedance.sdk.openadsdk.utils.ea;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public abstract class TTBaseVideoActivity extends TTBaseActivity implements vSq.IlO, com.bytedance.sdk.openadsdk.core.rp.tV.MY {
    protected IListenerManager Cc;
    protected dY DmF;
    protected com.bytedance.sdk.openadsdk.component.reward.MY.MY EO;
    protected com.bytedance.sdk.openadsdk.rp.vCE EV;
    public final String IlO;
    com.bytedance.sdk.openadsdk.component.reward.IlO.IlO MY;
    int NV;
    private final AtomicBoolean bWL;
    private int hp;
    boolean lEW;
    private boolean rp;
    final vSq tV;
    int vCE;

    public boolean AXM() {
        return false;
    }

    protected abstract void Cc();

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void EO(boolean z) {
    }

    protected void IlO(Intent intent) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void IlO(Bundle bundle) {
    }

    protected abstract void es();

    protected abstract void hp();

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void rp() {
    }

    public abstract boolean xF();

    protected void zPa() {
    }

    public TTBaseVideoActivity() {
        this.IlO = xF() ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.tV = new vSq(Looper.getMainLooper(), this);
        this.rp = false;
        this.hp = 0;
        this.NV = 1;
        this.bWL = new AtomicBoolean(false);
        this.EV = new com.bytedance.sdk.openadsdk.rp.vCE() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.rp.vCE
            public void IlO() {
                TTBaseVideoActivity.this.bWL();
            }
        };
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO;
        super.onCreate(bundle);
        oeT.IlO("BVA", "onCreate ".concat(String.valueOf(this)));
        cl.MY(getApplicationContext());
        if (!bWL.Cc()) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.oeT oetIlO = com.bytedance.sdk.openadsdk.component.reward.IlO.MY.IlO(getIntent(), bundle, this);
        if (oetIlO == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.utils.MY.IlO(oetIlO);
        this.NV = oetIlO.BES();
        IlO(oetIlO, bundle);
        if (bundle != null) {
            if (oetIlO.fnd()) {
                this.bWL.set(true);
            }
            if (oetIlO.vh() && (ilO = this.MY) != null) {
                ilO.hp.set(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.MY;
            if (ilO2 != null) {
                ilO2.wPn.Bc();
            }
        }
        try {
            IlO();
            vAh();
        } catch (Throwable th) {
            oeT.IlO("TTAD.BVA", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.ea.EO.MY();
            finish();
        }
    }

    private void IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = new com.bytedance.sdk.openadsdk.component.reward.IlO.IlO(this, this.tV, oet, this, 0);
        this.MY = ilO;
        com.bytedance.sdk.openadsdk.component.reward.IlO.MY.IlO(ilO, getIntent(), bundle);
        Intent intent = getIntent();
        if (intent != null) {
            IlO(intent);
            oet.IlO(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.MY.ii) {
            Cc();
        }
        com.bytedance.sdk.openadsdk.component.reward.MY.MY myIlO = Bc.IlO(this.MY);
        this.EO = myIlO;
        this.MY.qz = myIlO;
        ea.IlO(this.MY);
        new StringBuilder("init: mAdType = ").append(this.EO);
    }

    protected void IlO() {
        setContentView(this.MY.zLG);
        this.MY.zLG.IlO(this.EO);
        this.EO.IlO(this, this.tV);
        this.EO.EV();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO == null || ilO.MY == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.oeT oet = this.MY.MY;
        if (this.Bc && !oet.ao() && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.model.oeT.IlO(this, oet))) {
            finish();
        }
        if (oet.ao()) {
            oet.Cc(false);
        }
    }

    private void vAh() {
        this.EO.IlO(this.EV);
        this.vCE = (int) this.MY.vAh.YA();
        es();
        Bc();
        if (this.MY.MY.QfH() == null || this.MY.MY.QfH().IlO() == null) {
            return;
        }
        this.MY.MY.QfH().IlO().IlO(0L);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO != null && ilO.wPn != null) {
            this.MY.wPn.MY(z);
            this.MY.wPn.EO(z);
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.MY;
        if (ilO2 == null || !(ilO2.qz instanceof com.bytedance.sdk.openadsdk.component.reward.MY.vCE)) {
            return;
        }
        ((com.bytedance.sdk.openadsdk.component.reward.MY.vCE) this.MY.qz).MY(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void EV() {
        if (!this.MY.bWL.getAndSet(true) || OOq.EO(this.MY.MY)) {
            this.MY.wPn.IlO();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void lEW() {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.EO;
        if (my == null) {
            return;
        }
        my.hp();
    }

    public void IlO(boolean z, int i) {
        IlO(z, false, i);
    }

    public void IlO(boolean z, boolean z2, int i) {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.EO;
        if (my == null) {
            return;
        }
        my.IlO(z, z2, false, i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public void DmF() {
        this.MY.vAh.mmj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public View NV() {
        return this.MY.vAh.DM();
    }

    protected void Bc() {
        if (OOq.EO(this.MY.MY)) {
            IlO(false, MY.C0305MY.EO);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.EO;
        if (my != null) {
            my.IlO(this.MY.DM.vCE());
            this.EO.tl();
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        oeT.IlO("BVA", "onStart ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO == null) {
            return;
        }
        ilO.lMM.lMM();
        com.bytedance.sdk.openadsdk.utils.tV.IlO(this, this.MY.MY);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my;
        super.onResume();
        oeT.IlO("BVA", "onResume ".concat(String.valueOf(this)));
        if (this.MY == null || (my = this.EO) == null) {
            return;
        }
        my.cl();
        this.MY.KC = true;
        this.MY.OOq.MY(this.tV);
        if (kBB()) {
            this.MY.YA.IlO(this.MY.MY.uF());
        }
        this.MY.DM.ea();
        this.MY.lMM.oeT();
        this.MY.pP.hp();
        if (this.EO.MY()) {
            this.MY.vAh.IlO(this.EO);
            this.MY.vAh.IlO(false, this, this.hp != 0);
        }
        this.hp++;
        ea();
        if (this.MY.tl != null) {
            this.MY.tl.Bc();
        }
        this.MY.OOq.IlO(this.tV);
        this.EO.es();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        oeT.IlO("BVA", "onPause ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.EO;
        if (my == null) {
            return;
        }
        my.xF();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        oeT.IlO("BVA", "onStop ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.EO;
        if (my == null) {
            return;
        }
        my.AXM();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        oeT.IlO("BVA", "onDestroy ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO == null || this.EO == null) {
            return;
        }
        if (ilO.Tx > 0 && this.MY.hp.get()) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(String.valueOf(SystemClock.elapsedRealtime() - this.MY.Tx), this.MY.MY, this.IlO, this.MY.vAh.Cc());
            this.MY.Tx = 0L;
        }
        this.MY.vSq.MY();
        this.tV.removeCallbacksAndMessages(null);
        this.EO.oeT();
        com.bytedance.sdk.openadsdk.kBB.MY.Cc.IlO(this.MY.MY);
        com.bytedance.sdk.openadsdk.kBB.IlO.EO.MY(this.MY.MY);
        AdSlot adSlotSsS = this.MY.MY.ssS();
        if (!this.MY.vAh.vSq() && adSlotSsS != null && TextUtils.isEmpty(adSlotSsS.getBidAdm()) && !this.MY.MY.uAj()) {
            bWL.MY().post(new IlO(xF(), adSlotSsS));
        }
        ea.IlO();
        dY dYVar = this.DmF;
        if (dYVar != null) {
            dYVar.Cc();
            this.DmF = null;
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO == null) {
            super.onSaveInstanceState(bundle);
            return;
        }
        if (ilO.hp.get()) {
            this.MY.MY.lEW(true);
        }
        if (this.bWL.get()) {
            this.MY.MY.qX();
        }
        com.bytedance.sdk.openadsdk.component.reward.IlO.MY.IlO(this.MY, bundle);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my;
        if (this.MY == null || (my = this.EO) == null) {
            super.onBackPressed();
        } else {
            my.vAh();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO == null) {
            return;
        }
        ilO.OOq.IlO();
    }

    @Override // com.bytedance.sdk.component.utils.vSq.IlO
    public void IlO(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.MY.MY my = this.EO;
        if (my == null) {
            return;
        }
        my.IlO(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.MY
    public final void vCE() {
        if (this.bWL.compareAndSet(false, true)) {
            oeT.IlO("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            hp();
        }
    }

    protected IListenerManager MY(int i) {
        if (this.Cc == null) {
            this.Cc = com.bytedance.sdk.openadsdk.multipro.aidl.IlO.IlO.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.IlO.IlO().IlO(i));
        }
        return this.Cc;
    }

    protected void ea() {
        if (AXM() && !this.rp) {
            this.rp = true;
            getWindow().getDecorView().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.2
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
                    com.bytedance.sdk.openadsdk.component.reward.IlO.vCE vce = TTBaseVideoActivity.this.MY.oc;
                    float[] fArrIlO = TTBaseVideoActivity.this.MY.OOq.IlO(TTBaseVideoActivity.this.NV);
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    vce.IlO(fArrIlO, tTBaseVideoActivity, tTBaseVideoActivity.EO);
                    TTBaseVideoActivity.this.zPa();
                }
            });
        }
    }

    protected void cl() {
        Message message = new Message();
        message.what = 400;
        if (xF()) {
            IlO(10000);
        }
        this.tV.sendMessageDelayed(message, 2000L);
    }

    protected void cL() {
        this.tV.removeMessages(400);
    }

    private boolean kBB() {
        if (this.MY.NV.get() && this.MY.Bc) {
            return false;
        }
        if ((this instanceof TTFullScreenExpressVideoActivity) || (this instanceof TTRewardExpressVideoActivity)) {
            return this.MY.NV.get();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.MY == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.utils.OOq.Cc()) {
            BS.MY((Activity) this);
        }
        if (OOq.Bc(this.MY.MY) && !this.MY.NV.get()) {
            ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
        } else {
            if (!OOq.Cc(this.MY.MY) || this.MY.pP.lEW(lEW.MY)) {
                return;
            }
            ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
        }
    }

    protected void oeT() {
        oc ocVarEeU;
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.MY;
        if (ilO == null || ilO.MY == null || (ocVarEeU = this.MY.MY.eeU()) == null) {
            return;
        }
        if (ocVarEeU.MY() == 1 || ocVarEeU.MY() == 2) {
            com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO2 = this.MY;
            this.DmF = new dY(ilO2, ilO2.MY);
            if (this.MY.vAh != null) {
                this.MY.vAh.IlO(this.DmF);
            }
        }
    }

    private static class IlO implements Runnable {
        boolean IlO;
        AdSlot MY;

        IlO(boolean z, AdSlot adSlot) {
            this.IlO = z;
            this.MY = adSlot;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.IlO) {
                hp.IlO(cl.IlO()).IlO(this.MY);
            } else {
                com.bytedance.sdk.openadsdk.component.reward.Cc.IlO(cl.IlO()).IlO(this.MY);
            }
        }
    }
}
