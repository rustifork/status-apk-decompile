package com.bytedance.sdk.openadsdk.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.rp.tV.IlO;

/* JADX INFO: loaded from: classes9.dex */
public class dY implements Handler.Callback, IlO.InterfaceC0293IlO {
    private boolean Bc;
    private final com.bytedance.sdk.openadsdk.component.reward.IlO.IlO Cc;
    private boolean DmF;
    private int NV;
    private boolean lEW;
    private int rp;
    private final com.bytedance.sdk.openadsdk.core.model.oeT tV;
    private boolean vCE;
    private float IlO = 1.0f;
    private int MY = 1000;
    private final Handler EO = new Handler(Looper.getMainLooper(), this);
    private int EV = 0;

    public boolean IlO() {
        return this.vCE;
    }

    public void IlO(long j) {
        int iCeil = (int) Math.ceil(j / 1000.0d);
        if (this.Bc && !this.lEW) {
            this.EV = iCeil;
            EO();
        } else {
            if (this.vCE || this.lEW) {
                return;
            }
            this.EV = iCeil;
            this.vCE = true;
            MY();
        }
    }

    public dY(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO, com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        this.NV = 0;
        this.rp = 0;
        this.Cc = ilO;
        this.tV = oet;
        if (oet.EJ()) {
            if (oet.MY() >= 0) {
                this.rp = oet.MY();
            } else {
                this.rp = com.bytedance.sdk.openadsdk.core.cl.tV().DmF(String.valueOf(oet.hFV()));
            }
        } else if (oet.hS()) {
            if (oet.IlO() >= 0) {
                this.rp = oet.IlO();
            } else {
                this.rp = com.bytedance.sdk.openadsdk.core.cl.tV().cL(String.valueOf(oet.hFV()));
            }
        }
        this.NV = (int) ilO.vAh.YA();
        com.bytedance.sdk.component.utils.oeT.IlO("TTAD.TopLayoutHelper", "totalTime: " + this.NV + ", skipTime=" + this.rp);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 1024) {
            int i = this.NV - this.EV;
            this.Cc.vAh.IlO(((long) this.EV) * 1000);
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.TopLayoutHelper", "handleMessage: currentTime= " + this.EV + ", mRemainTimeInSeconds=" + i);
            if (i > 0) {
                if (this.Cc.BS instanceof TTRewardVideoActivity) {
                    ((TTRewardVideoActivity) this.Cc.BS).MY(((long) this.EV) * 1000, this.NV);
                }
                boolean z = false;
                if (this.Cc.tl != null && this.Cc.tl.IlO() != null) {
                    this.Cc.tl.IlO().setTime(String.valueOf(i), this.EV, 0, false);
                }
                if (this.tV.EJ()) {
                    if (this.Cc.tl != null) {
                        if (this.Cc.tl.lEW() && this.rp > 0) {
                            z = true;
                        }
                        this.DmF = z;
                    }
                    if (this.DmF && this.EV >= this.rp && this.Cc.MY.vAh() != 5 && this.Cc.MY.vAh() != 33) {
                        this.Cc.IlO(true);
                        this.Cc.YA.IlO(String.valueOf(i), TTAdDislikeToast.getSkipText());
                        this.Cc.YA.Cc(true);
                    } else {
                        this.Cc.YA.IlO(String.valueOf(i), null);
                    }
                } else if (this.tV.hS() && (this.Cc.tl.lEW() || this.Cc.MY.pS())) {
                    if (this.Cc.BS instanceof TTFullScreenVideoActivity) {
                        ((TTFullScreenVideoActivity) this.Cc.BS).EO(this.EV);
                    }
                    this.Cc.YA.tV(true);
                    this.Cc.YA.IlO(String.valueOf(i), null);
                }
                this.EV++;
                if (this.Cc.vAh.EO()) {
                    com.bytedance.sdk.openadsdk.core.model.oc ocVarEeU = this.Cc.MY.eeU();
                    if (ocVarEeU != null) {
                        float fIlO = ocVarEeU.IlO();
                        this.IlO = fIlO;
                        if (fIlO <= 0.0f) {
                            this.IlO = 1.0f;
                        }
                    }
                } else {
                    this.IlO = 1.0f;
                }
                int i2 = (int) (1000.0f / this.IlO);
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.TopLayoutHelper", "handleMessage: next msg intervalInMillis = ".concat(String.valueOf(i2)));
                this.EO.sendEmptyMessageDelayed(message.what, i2);
            }
        }
        return true;
    }

    public void MY() {
        this.EO.sendEmptyMessage(1024);
        this.Bc = false;
    }

    public void EO() {
        if (this.vCE) {
            this.EO.removeMessages(1024);
            this.EO.sendEmptyMessage(1024);
            this.Bc = false;
        }
    }

    public void tV() {
        if (!this.vCE || this.Bc) {
            return;
        }
        this.EO.removeMessages(1024);
        this.Bc = true;
    }

    public void Cc() {
        this.EO.removeMessages(1024);
        this.vCE = false;
        this.lEW = true;
        com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO = this.Cc;
        if (ilO != null) {
            ilO.vAh.oc();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.rp.tV.IlO.InterfaceC0293IlO
    public void IlO(int i) {
        com.bytedance.sdk.component.utils.oeT.IlO("TTAD.TopLayoutHelper", "onPlayerStateChanged: ".concat(String.valueOf(i)));
        if (i == 1) {
            EO();
            return;
        }
        if (i == 2) {
            tV();
        } else if (i == 3 || i == 4) {
            Cc();
        }
    }
}
