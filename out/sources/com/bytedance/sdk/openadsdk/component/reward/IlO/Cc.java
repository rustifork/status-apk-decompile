package com.bytedance.sdk.openadsdk.component.reward.IlO;

import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.vSq;
import com.bytedance.sdk.openadsdk.tV.MY;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.vAh;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class Cc {
    private IlO EO;
    private final com.bytedance.sdk.openadsdk.component.reward.IlO.IlO IlO;
    private final com.bytedance.sdk.openadsdk.component.reward.view.vCE MY;

    public interface IlO {
        void IlO(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.MY.MY my, int i);

        void zPa();
    }

    public Cc(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        this.IlO = ilO;
        this.MY = new com.bytedance.sdk.openadsdk.component.reward.view.vCE(ilO);
    }

    public void IlO() {
        this.MY.IlO();
    }

    public void MY() {
        this.MY.EO();
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.MY.Cc cc) {
        this.MY.IlO(cc);
    }

    public void IlO(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.MY.MY my, int i) {
        int i2;
        if (this.IlO != null) {
            com.bytedance.sdk.openadsdk.vCE.MY.IlO().IlO("videoForceBreak", this.IlO.MY);
            com.bytedance.sdk.openadsdk.kBB.IlO.EO.MY(this.IlO.MY);
        }
        new StringBuilder("showEndCard() called with: isSkip = [").append(z).append("], force = [").append(z2).append("], isFromLandingPage = [").append(z3).append("], mAdType = [").append(my);
        if (this.IlO.BS.isFinishing() || my == null) {
            return;
        }
        this.IlO.DM.rp();
        if (z2) {
            this.IlO.ea.set(true);
        }
        boolean z4 = false;
        if (this.IlO.qvT && !this.IlO.zPa.get() && !com.bytedance.sdk.openadsdk.core.model.es.DmF(this.IlO.MY) && (!com.bytedance.sdk.openadsdk.core.model.es.MY(this.IlO.MY) || !this.IlO.ea.get() || !this.IlO.f5375cl.get())) {
            if ((com.bytedance.sdk.openadsdk.core.model.es.MY(this.IlO.MY) && z3) || !MY(z2)) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.core.model.es.MY(this.IlO.MY) || com.bytedance.sdk.openadsdk.core.model.es.tV(this.IlO.MY) || com.bytedance.sdk.openadsdk.core.model.es.Cc(this.IlO.MY)) {
                this.IlO.YA.EO(false);
                my.ea();
                return;
            }
        }
        if (this.IlO.BS.isDestroyed() || this.IlO.BS.isFinishing()) {
            return;
        }
        if (this.IlO.MY.pS()) {
            com.bytedance.sdk.openadsdk.component.reward.view.lEW lew = this.IlO.tl;
            com.bytedance.sdk.openadsdk.core.lEW.EO brandBannerController = (lew == null || lew.IlO() == null) ? null : lew.IlO().getBrandBannerController();
            if (brandBannerController != null) {
                brandBannerController.MY();
            }
            this.IlO.BS.finish();
            return;
        }
        IlO ilO = this.EO;
        if (ilO != null) {
            ilO.IlO(z, z2, z3, my, i);
            return;
        }
        this.IlO.vAh.cL();
        this.IlO.lMM.wPn();
        this.IlO.EV.set(false);
        if (!this.IlO.tV() || !(this.IlO.ED instanceof com.bytedance.sdk.openadsdk.activity.EO) || this.IlO.ED.kBB()) {
            this.IlO.rp.set(false);
        }
        this.IlO.vSq.IlO();
        bWL bwl = this.IlO.YA;
        if (!this.IlO.Bc && this.IlO.MY.uF()) {
            z4 = true;
        }
        bwl.IlO(z4);
        if (this.IlO.NV.getAndSet(true)) {
            return;
        }
        if (OOq.MY(this.IlO.MY)) {
            HashMap map = new HashMap();
            if (this.IlO.lMM.DM()) {
                i2 = 1;
            } else {
                i2 = !this.IlO.lMM.es() ? -1 : 2;
            }
            map.put("webview_state", Integer.valueOf(i2));
            com.bytedance.sdk.openadsdk.tV.EO.IlO(this.IlO.MY, this.IlO.Cc, z, z2, z3, this.IlO.BS.isFinishing(), i, map);
        }
        if (this.IlO.MY.vCE() && OOq.Bc(this.IlO.MY) && z) {
            this.IlO.YA.tV(true);
        }
        if (OOq.Bc(this.IlO.MY)) {
            this.IlO.YA.EO(true);
        }
        DmF();
        if (OOq.Cc(this.IlO.MY)) {
            this.IlO.DM.EO(8);
            this.IlO.YA.EO(true);
            this.IlO.DM.EO();
            if (this.IlO.tl != null) {
                this.IlO.tl.vCE();
            }
            this.IlO.pP.cL();
            return;
        }
        IlO(z, my);
    }

    public void IlO(boolean z, com.bytedance.sdk.openadsdk.component.reward.MY.MY my) {
        if (OOq.cL(this.IlO.MY)) {
            return;
        }
        this.IlO.cL.set(z);
        my.bWL();
        if (this.IlO.MY.xJ()) {
            this.IlO.YA.tV(false);
        } else {
            this.IlO.YA.tV(OOq.cL(this.IlO.MY));
        }
        this.IlO.YA.EO(OOq.Bc(this.IlO.MY));
        if (this.IlO.MY.vCE() && OOq.Bc(this.IlO.MY) && z) {
            this.IlO.YA.tV(true);
        }
        this.IlO.lMM.oc();
        if (this.IlO.DM.ea != null) {
            this.IlO.DM.ea.Cc();
        }
        this.IlO.DM.EO();
        if (this.IlO.tl != null) {
            this.IlO.tl.vCE();
        }
        if (this.IlO.pP != null) {
            this.IlO.pP.Bc(lEW.MY);
        }
        if (!TextUtils.isEmpty(oeT.IlO(this.IlO.gQ, this.IlO.MY))) {
            vAh.IlO(this.IlO.BS, OOq.hp(this.IlO.MY), this.IlO.MY, MY.IlO.EO);
            return;
        }
        if (oeT.EO(this.IlO.MY) && this.IlO.nvX != null) {
            this.IlO.nvX.vCE();
        }
        if (oeT.IlO(this.IlO.MY) || ((!oeT.EO(this.IlO.MY) && this.IlO.lMM.BS()) || (!oeT.IlO(this.IlO.MY, this.IlO.lMM.cL(), this.IlO.lMM.HSR(), this.IlO.nvX.rp(), this.IlO.lMM.vSq()) && !OOq.Bc(this.IlO.MY)))) {
            tV();
            return;
        }
        if (!oeT.tV(this.IlO.MY) && !OOq.Bc(this.IlO.MY) && !oeT.EO(this.IlO.MY)) {
            this.IlO.lMM.IlO(true, 0, (String) null);
        }
        if (OOq.Bc(this.IlO.MY)) {
            if (OOq.vAh(this.IlO.MY) && !this.IlO.lMM.DM()) {
                if (!this.IlO.lMM.cL()) {
                    if (this.IlO.pP.tV() != null) {
                        this.IlO.pP.tV().IlO(2);
                    }
                    this.IlO.pP.Cc();
                    return;
                } else {
                    if (this.IlO.pP.tV() != null) {
                        this.IlO.pP.tV().IlO(-1);
                    }
                    this.IlO.pP.vCE();
                    this.IlO.YA.tV(false);
                    this.IlO.pP.IlO(this.IlO.wPn.Cc());
                    return;
                }
            }
            if (this.IlO.lMM.DM() && this.IlO.pP.tV() != null) {
                this.IlO.pP.tV().IlO(1);
            }
            MY(my);
        } else {
            EO(my);
        }
        IlO(my);
    }

    void IlO(com.bytedance.sdk.openadsdk.component.reward.MY.MY my) {
        this.IlO.lMM.IlO(0.0f);
        this.IlO.DM.IlO(0.0f);
        if (!oeT.EO(this.IlO.MY)) {
            this.IlO.nvX.IlO(8);
            this.IlO.lMM.IlO(0);
            this.IlO.lMM.ssS();
        } else {
            this.IlO.lMM.IlO(8);
            this.IlO.nvX.IlO(0);
            this.IlO.nvX.Bc();
        }
        if (this.IlO.Bc) {
            BS.IlO((View) my.bWL, 0);
            this.IlO.DM.Cc(8);
        }
        this.IlO.DM.EO(8);
        this.IlO.DM.Bc();
        if (oeT.EO(this.IlO.MY)) {
            this.IlO.HSR.sendEmptyMessageDelayed(800, 100L);
            return;
        }
        this.IlO.HSR.sendEmptyMessageDelayed(500, 100L);
        this.IlO.lMM.IlO(this.IlO.uvo, true);
        this.IlO.lMM.EO(true);
        this.IlO.lMM.MY(true);
        vSq vsqRp = this.IlO.lMM.rp();
        if (vsqRp != null) {
            vsqRp.IlO("prerender_page_show", (JSONObject) null);
        }
    }

    public void MY(com.bytedance.sdk.openadsdk.component.reward.MY.MY my) {
        int iIRy = this.IlO.MY.IRy();
        if (OOq.cL(this.IlO.MY)) {
            iIRy = (this.IlO.MY.XvI() + 1) * 1000;
        }
        if (iIRy == -1) {
            if (OOq.lEW(this.IlO.MY)) {
                if (OOq.vAh(this.IlO.MY) && this.IlO.pP.Bc()) {
                    my.ea();
                    return;
                } else {
                    my.kBB();
                    return;
                }
            }
            my.ea();
        } else {
            if (iIRy < 0) {
                return;
            }
            this.IlO.YA.tV(false);
            if (OOq.lEW(this.IlO.MY)) {
                if (OOq.vAh(this.IlO.MY) && this.IlO.pP.Bc()) {
                    this.IlO.HSR.sendEmptyMessageDelayed(600, iIRy);
                } else {
                    this.IlO.HSR.sendEmptyMessageDelayed(1, iIRy);
                    return;
                }
            } else {
                this.IlO.HSR.sendEmptyMessageDelayed(600, iIRy);
            }
        }
        if (this.IlO.ts != null) {
            this.IlO.ts.IlO(iIRy);
        }
    }

    public boolean EO(com.bytedance.sdk.openadsdk.component.reward.MY.MY my) {
        boolean z;
        this.IlO.lEW = lEW();
        int i = this.IlO.lEW;
        if (this.IlO.MY.EV()) {
            return false;
        }
        if (this.IlO.lEW == -1) {
            if (OOq.lEW(this.IlO.MY) && this.IlO.lMM.cL()) {
                my.kBB();
            } else if (OOq.NV(this.IlO.MY) && this.IlO.lMM.cL()) {
                my.kBB();
            } else {
                my.ea();
                z = true;
            }
            z = false;
        } else {
            if (this.IlO.lEW >= 0) {
                this.IlO.AXM.set(false);
                Message messageObtain = Message.obtain();
                messageObtain.what = 700;
                messageObtain.arg1 = this.IlO.lEW;
                this.IlO.HSR.sendMessage(messageObtain);
                if (!OOq.DmF(this.IlO.MY)) {
                    z = true;
                }
            }
            z = false;
        }
        if (!(this.IlO.lMM.tl() ? false : z) || this.IlO.ts == null || (this.IlO.tV() && this.IlO.ED != null && !this.IlO.ED.kBB())) {
            return true;
        }
        this.IlO.ts.IlO(this.IlO.lEW);
        return true;
    }

    private int lEW() {
        int iBC = this.IlO.MY.BC();
        if (iBC <= 5000 && iBC >= 0) {
            if (iBC < 1000) {
                iBC += 1000;
            }
            int iIlO = com.bytedance.sdk.openadsdk.core.cl.tV().IlO(this.IlO.MY.hFV());
            if (iIlO <= 5000 && iIlO >= 0) {
                if (iIlO < 1000) {
                    iIlO += 1000;
                }
                return Math.min(iBC, iIlO);
            }
        }
        return -1;
    }

    private void DmF() {
        if (OOq.es(this.IlO.MY) && this.IlO.uvo) {
            this.IlO.YA.MY(true);
            this.IlO.pP.Cc(true);
        }
    }

    public void EO() {
        this.MY.tV();
    }

    public void tV() {
        IlO(true);
    }

    public void IlO(boolean z) {
        if (!oeT.tV(this.IlO.MY)) {
            this.IlO.lMM.IlO(false, TTAdConstant.DOWNLOAD_URL_CODE, "end_card_timeout");
        }
        this.IlO.lMM.dY();
        this.IlO.lMM.IlO(8);
        this.IlO.nvX.IlO(8);
        if (this.IlO.Bc) {
            BS.IlO((View) this.IlO.qz.bWL, 8);
            this.IlO.DM.Cc(0);
        }
        this.IlO.DM.EO(8);
        if (this.IlO.MY.xJ()) {
            if (!this.MY.IlO(this.IlO.vAh)) {
                this.IlO.BS.finish();
            }
        } else {
            com.bytedance.sdk.openadsdk.activity.vCE vce = this.IlO.ED;
            if (vce != null) {
                this.MY.IlO(vce.pP().DmF());
            }
            this.MY.MY();
        }
        this.IlO.DM.Bc();
        if (z) {
            EO(this.IlO.qz);
        }
        this.IlO.YA.EO(false);
        this.IlO.wPn.IlO(this.IlO.MY.EJ());
    }

    public boolean Cc() {
        com.bytedance.sdk.openadsdk.component.reward.view.vCE vce = this.MY;
        if (vce != null) {
            return vce.Cc();
        }
        return false;
    }

    public void IlO(IlO ilO) {
        this.EO = ilO;
    }

    public IlO vCE() {
        return this.EO;
    }

    public boolean Bc() {
        return this.MY.vCE();
    }

    private boolean MY(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.view.MY myIlO;
        if (!com.bytedance.sdk.openadsdk.core.model.es.EO(this.IlO.MY) || (myIlO = this.IlO.tl.IlO()) == null || myIlO.tV != 0 || z) {
            return true;
        }
        this.IlO.YA.EO(false);
        return false;
    }
}
