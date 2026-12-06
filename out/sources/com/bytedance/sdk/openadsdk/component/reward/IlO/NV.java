package com.bytedance.sdk.openadsdk.component.reward.IlO;

import android.app.Activity;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class NV {
    protected volatile boolean Bc;
    protected final oeT DmF;
    protected final IlO EV;
    protected final String NV;
    protected boolean bWL;
    protected AtomicBoolean cL = new AtomicBoolean(false);

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    protected com.bytedance.sdk.openadsdk.xF.IlO.IlO f5376cl;
    protected boolean ea;
    protected boolean hp;
    protected final Activity lEW;
    protected boolean rp;
    protected FrameLayout zPa;

    public boolean DmF() {
        return false;
    }

    public void IlO(int i) {
    }

    public void IlO(long j) {
    }

    public void lEW() {
    }

    public NV(IlO ilO) {
        this.EV = ilO;
        this.lEW = ilO.BS;
        this.NV = ilO.Cc;
        oeT oet = ilO.MY;
        this.DmF = oet;
        this.hp = OOq.Cc(oet);
    }

    public void IlO() {
        if (this.hp && !this.rp) {
            this.rp = true;
        }
    }

    public void MY(boolean z) {
        if (this.hp && this.EV.AK) {
            this.zPa = (FrameLayout) this.EV.zLG.findViewById(com.bytedance.sdk.openadsdk.utils.zPa.bYL);
            IlO(z);
        }
    }

    protected void IlO(boolean z) {
        if (this.zPa != null) {
            com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO = new com.bytedance.sdk.openadsdk.xF.IlO.IlO(this.EV.gQ, this.DmF, this.EV.fdM, z, this.zPa);
            this.f5376cl = ilO;
            ilO.IlO(this.EV.ssS);
            this.f5376cl.IlO(true, MY());
        }
    }

    protected com.bytedance.sdk.openadsdk.rp.vCE MY() {
        return new com.bytedance.sdk.openadsdk.rp.vCE() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.NV.1
            @Override // com.bytedance.sdk.openadsdk.rp.vCE
            public void IlO() {
                NV.this.EV.ssS.IlO(false);
            }
        };
    }

    public void EO() {
        if (this.hp) {
            this.Bc = true;
            EO(this.EV.uvo);
            this.f5376cl.IlO();
            Bc();
            if (OOq.NV(this.DmF)) {
                this.EV.lMM.vCE();
            }
        }
    }

    private void Bc() {
        int iIRy = this.DmF.IRy();
        if (iIRy == -1) {
            if (OOq.DmF(this.DmF)) {
                com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO = this.f5376cl;
                if (ilO != null && ilO.Cc()) {
                    this.EV.es.set(true);
                    this.EV.qz.ea();
                } else {
                    this.EV.qz.kBB();
                    return;
                }
            } else {
                this.EV.es.set(true);
                this.EV.qz.ea();
            }
        } else {
            if (iIRy < 0) {
                return;
            }
            this.EV.YA.tV(false);
            if (OOq.DmF(this.DmF)) {
                com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO2 = this.f5376cl;
                if (ilO2 != null && ilO2.Cc()) {
                    this.EV.HSR.sendEmptyMessageDelayed(600, iIRy);
                } else {
                    this.EV.HSR.sendEmptyMessageDelayed(1, iIRy);
                    return;
                }
            } else {
                this.EV.HSR.sendEmptyMessageDelayed(600, iIRy);
            }
        }
        if (this.EV.ts != null) {
            this.EV.ts.IlO(iIRy);
        }
    }

    public void tV() {
        com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO;
        if (!this.hp || this.cL.get() || (ilO = this.f5376cl) == null) {
            return;
        }
        ilO.MY();
    }

    public void Cc() {
        com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO;
        if (!this.hp || this.cL.get() || (ilO = this.f5376cl) == null) {
            return;
        }
        ilO.EO();
    }

    public void vCE() {
        if (this.hp && !this.ea) {
            this.ea = true;
            com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO = this.f5376cl;
            if (ilO != null) {
                ilO.tV();
            }
            FrameLayout frameLayout = this.zPa;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.MY.Cc cc) {
        com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO;
        if (this.hp && (ilO = this.f5376cl) != null) {
            ilO.IlO(cc);
        }
    }

    public void EO(boolean z) {
        if (this.hp && this.f5376cl != null && this.Bc) {
            this.f5376cl.IlO(z);
        }
    }

    public boolean NV() {
        return this.Bc;
    }

    public void EV() {
        if (this.cL.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.xF.IlO.IlO ilO = this.f5376cl;
            if (ilO != null) {
                ilO.IlO(true);
            }
            this.EV.lMM.Bc(true);
            this.EV.mmj.IlO(true, this.EV.qz);
            if (this.EV.mmj.Bc()) {
                this.EV.ts.IlO(this.EV.lEW);
                return;
            }
            this.EV.lMM.IlO(this.EV.uvo, true);
            this.EV.lMM.EO(true);
            this.EV.lMM.MY(true);
            this.EV.HSR.removeMessages(600);
            return;
        }
        this.EV.lMM.DmF();
    }
}
