package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.MY;
import com.bytedance.sdk.openadsdk.component.reward.EV;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.mmj;

/* JADX INFO: loaded from: classes9.dex */
public abstract class vCE {
    public int DmF;
    public boolean EV;
    private final MY IlO;
    public int NV;
    protected com.bytedance.sdk.openadsdk.rp.vCE hp = new com.bytedance.sdk.openadsdk.rp.vCE() { // from class: com.bytedance.sdk.openadsdk.activity.vCE.1
        @Override // com.bytedance.sdk.openadsdk.rp.vCE
        public void IlO() {
            vCE.this.bWL();
        }
    };
    protected final oeT lEW;
    protected IListenerManager rp;

    public void Cc(Activity activity) {
    }

    public void EO(Activity activity) {
    }

    public abstract View IlO();

    public void IlO(Activity activity) {
    }

    public void IlO(Activity activity, Bundle bundle) {
    }

    public void IlO(Activity activity, MY.Cc cc) {
    }

    public void IlO(vCE vce, vCE vce2, MY.Cc cc) {
    }

    public void MY(Activity activity) {
    }

    public abstract void MY(boolean z);

    protected abstract boolean a_();

    public void bWL() {
    }

    public abstract String b_();

    public void cl() {
    }

    public void ea() {
    }

    public abstract boolean es();

    public abstract com.bytedance.sdk.openadsdk.component.reward.IlO.IlO oeT();

    public void tV(Activity activity) {
    }

    protected abstract String xF();

    public boolean kBB() {
        MY my = this.IlO;
        return my != null && my.MY(this.DmF);
    }

    public vCE(MY my, oeT oet, int i, int i2) {
        this.IlO = my;
        this.lEW = oet;
        this.DmF = i;
        this.NV = i2;
    }

    protected void IlO(boolean z, boolean z2, boolean z3, int i) {
        this.IlO.IlO(this, z, z2, z3, i);
    }

    public MY pP() {
        return this.IlO;
    }

    public Activity tl() {
        return this.IlO.Cc();
    }

    protected void OOq() {
        if (this.lEW != null) {
            com.bytedance.sdk.openadsdk.vCE.MY.IlO().IlO("videoForceBreak", this.lEW);
        }
        this.IlO.IlO(this);
    }

    protected void IlO(String str) {
        if (a_()) {
            IlO(str, false, 0, "", 0, "");
        } else {
            MY(str);
        }
    }

    private void IlO(final String str, final boolean z, final int i, final String str2, final int i2, final String str3) {
        mmj.EO(new lEW("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.vCE.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    vCE.this.tV(0).executeRewardVideoCallback(vCE.this.xF(), str, z, i, str2, i2, str3);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.EO("Scene", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    private void MY(final String str) {
        mmj.EO(new lEW("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.vCE.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    vCE.this.tV(1).executeFullVideoCallback(vCE.this.xF(), str);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.EO("Scene", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    protected final IListenerManager tV(int i) {
        if (this.rp == null) {
            this.rp = com.bytedance.sdk.openadsdk.multipro.aidl.IlO.IlO.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.IlO.IlO().IlO(i));
        }
        return this.rp;
    }

    public void wPn() {
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdClose");
        } else {
            this.IlO.hp();
        }
    }

    protected void oc() {
        if (this.IlO.cl()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdShow");
        } else {
            this.IlO.bWL();
        }
        this.IlO.cL();
    }

    protected final void vSq() {
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onAdVideoBarClick");
        } else {
            this.IlO.rp();
        }
    }

    protected final void IlO(boolean z, int i, String str, int i2, String str2, int i3) {
        if (this.IlO.ea()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            IlO("onRewardVerify", z, i, str, i2, str2);
        } else {
            this.IlO.IlO(this, z, i, str, i2, str2);
        }
        EV.IlO(this.lEW, z, i3);
    }
}
