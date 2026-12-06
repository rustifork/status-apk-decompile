package com.bytedance.sdk.openadsdk.component.reward.IlO;

import android.os.Handler;
import android.os.Message;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: classes9.dex */
public class Bc extends NV implements Handler.Callback {
    int Cc;
    int EO;
    boolean IlO;
    long MY;
    private final Handler es;
    int tV;
    boolean vCE;

    public Bc(IlO ilO) {
        super(ilO);
        this.es = new Handler(this);
        this.IlO = false;
        this.MY = 0L;
        this.EO = 0;
        this.tV = 0;
        this.Cc = 0;
        this.vCE = false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.NV
    public void IlO() {
        if (this.hp && !this.rp) {
            super.IlO();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.NV
    protected void IlO(boolean z) {
        if (this.zPa != null) {
            try {
                this.f5376cl = com.bytedance.sdk.openadsdk.xF.IlO.tV.IlO().IlO(this.DmF, this.zPa, MY());
                this.f5376cl.IlO(this.EV.ssS);
            } catch (Throwable unused) {
                oeT.EO("RVIVPlayableNewManager", "PreRender injection exception");
            }
            if (this.f5376cl == null) {
                super.IlO(z);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.NV
    protected com.bytedance.sdk.openadsdk.rp.vCE MY() {
        return new com.bytedance.sdk.openadsdk.rp.vCE() { // from class: com.bytedance.sdk.openadsdk.component.reward.IlO.Bc.1
            @Override // com.bytedance.sdk.openadsdk.rp.vCE
            public void IlO() {
                Bc.this.rp();
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.NV
    public void EO() {
        if (this.hp) {
            this.Bc = true;
            this.f5376cl.IlO();
            if (OOq.NV(this.DmF)) {
                this.EV.lMM.vCE();
            }
            this.tV = this.DmF.XvI();
            this.Cc = com.bytedance.sdk.openadsdk.core.cl.tV().IlO(String.valueOf(this.EV.vCE), this.DmF.EJ());
            this.MY = System.currentTimeMillis();
            Handler handler = this.es;
            handler.sendMessage(handler.obtainMessage(900, this.tV, 0));
            this.EV.ssS.EV();
            if (this.EV.PTq != null) {
                this.EV.PTq.IlO(this.tV);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.NV
    public void tV() {
        if (this.hp) {
            super.tV();
            if (DeviceUtils.Bc() == 0) {
                this.EV.uvo = true;
            }
            if (this.EV.uvo) {
                this.EV.YA.MY(true);
                EO(true);
            }
            if ((this.EV.qz == null || this.EV.qz.hp == null || !this.EV.qz.hp.isShowing()) && Bc() > 0) {
                IlO(0L);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.NV
    public void Cc() {
        if (this.hp) {
            super.Cc();
            if (OOq.EO(this.EV.MY)) {
                this.EV.HSR.removeMessages(600);
            }
            this.es.removeMessages(900);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.NV
    public void vCE() {
        if (this.hp && !this.ea) {
            super.vCE();
            this.es.removeCallbacksAndMessages(null);
        }
    }

    public int Bc() {
        return this.EO;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.NV
    public void IlO(int i) {
        this.EO = i;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.NV
    public void lEW() {
        if (this.hp) {
            this.es.removeMessages(900);
            this.es.removeMessages(600);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.NV
    public void IlO(long j) {
        if (this.hp && this.Bc) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 900;
            messageObtain.arg1 = Bc();
            this.es.sendMessageDelayed(messageObtain, j);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 900 && this.Bc && OOq.EO(this.EV.MY) && !this.cL.get()) {
            int i = message.arg1;
            if (i > 0) {
                this.EV.YA.tV(true);
                int i2 = this.Cc - (this.tV - i);
                if (i2 == i) {
                    this.EV.YA.IlO(String.valueOf(i), null);
                } else if (i2 > 0) {
                    this.EV.YA.IlO(String.valueOf(i), String.format(pP.IlO(this.EV.BS.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(i2)));
                } else {
                    this.vCE = true;
                    if (OOq.NV(this.EV.MY)) {
                        this.EV.YA.EO();
                        this.EV.YA.Cc(true);
                    } else {
                        this.EV.es.set(true);
                        this.EV.qz.ea();
                    }
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 900;
                int i3 = i - 1;
                messageObtain.arg1 = i3;
                this.es.sendMessageDelayed(messageObtain, 1000L);
                this.EO = i3;
            } else {
                this.vCE = true;
                if (OOq.NV(this.DmF) && (!OOq.vAh(this.DmF) || !this.f5376cl.Cc())) {
                    this.EV.YA.EO();
                    this.EV.YA.Cc(true);
                } else {
                    this.EV.YA.tV(false);
                    this.EV.es.set(true);
                    this.EV.qz.ea();
                }
                if (this.f5376cl == null || this.f5376cl.Cc()) {
                    this.bWL = true;
                }
            }
            rp();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.IlO.NV
    public boolean DmF() {
        return this.vCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rp() {
        boolean z = false;
        boolean z2 = (1.0f - (((float) this.EO) / ((float) this.tV))) * 100.0f >= ((float) com.bytedance.sdk.openadsdk.core.cl.tV().tl(String.valueOf(this.EV.vCE)).vCE);
        int iIlO = com.bytedance.sdk.openadsdk.core.cl.tV().IlO(String.valueOf(this.EV.vCE));
        if (iIlO == 0) {
            boolean zVCE = this.f5376cl != null ? this.f5376cl.vCE() : false;
            if (this.bWL) {
                zVCE = true;
            }
            if (z2 && zVCE) {
                z = true;
            }
        } else if (iIlO == 1) {
            z = z2;
        }
        if (z) {
            this.EV.ssS.IlO(true);
        }
    }
}
