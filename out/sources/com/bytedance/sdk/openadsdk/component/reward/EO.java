package com.bytedance.sdk.openadsdk.component.reward;

import android.os.CountDownTimer;
import com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.rp.tV.IlO;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.ea;

/* JADX INFO: loaded from: classes9.dex */
public class EO implements com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO {
    private final oeT Bc;
    private boolean Cc;
    private IlO.InterfaceC0293IlO DmF;
    private final IlO IlO;
    private final com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO lEW;
    private long vCE;
    private boolean MY = true;
    private long EO = 0;
    private boolean tV = false;

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public int Bc() {
        return 0;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public com.bykv.vk.openvk.IlO.IlO.IlO.tV.MY EV() {
        return null;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public boolean IlO(float f) {
        return false;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public boolean bWL() {
        return false;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public boolean hp() {
        return false;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public long vCE() {
        return 0L;
    }

    public long ea() {
        return this.vCE;
    }

    public EO(oeT oet, com.bytedance.sdk.openadsdk.tV.Bc bc) {
        com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO ilO = new com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO() { // from class: com.bytedance.sdk.openadsdk.component.reward.EO.1
        };
        this.lEW = ilO;
        this.Bc = oet;
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myFdM = oet.fdM();
        long j = 10;
        long jVCE = myFdM != null ? (long) myFdM.vCE() : 10L;
        if (jVCE <= 0) {
            myFdM.IlO(10.0d);
        } else {
            j = jVCE;
        }
        this.IlO = new IlO(j * 1000, ilO, bc);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void IlO(long j) {
        this.vCE = j;
        IlO ilO = this.IlO;
        if (ilO != null) {
            ilO.IlO(j);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void IlO() {
        this.IlO.EV();
        ea.IlO ilO = new ea.IlO();
        ilO.MY(Cc());
        ilO.tV(lEW());
        ilO.EO(vCE());
        ilO.IlO(ea());
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(this.lEW, ilO);
        IlO.InterfaceC0293IlO interfaceC0293IlO = this.DmF;
        if (interfaceC0293IlO != null) {
            interfaceC0293IlO.IlO(2);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void MY() {
        this.IlO.NV();
        ea.IlO ilO = new ea.IlO();
        ilO.MY(Cc());
        ilO.tV(lEW());
        ilO.EO(vCE());
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.MY(this.lEW, ilO);
        IlO.InterfaceC0293IlO interfaceC0293IlO = this.DmF;
        if (interfaceC0293IlO != null) {
            interfaceC0293IlO.IlO(1);
        }
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void EO() {
        this.IlO.rp();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void IlO(boolean z, int i) {
        EO();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void tV() {
        EO();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public boolean IlO(com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO eo) {
        this.tV = eo.EV();
        if (eo.NV() > 0) {
            this.IlO.MY(eo.NV());
        }
        eo.MY(com.bytedance.sdk.openadsdk.AXM.IlO.IlO("player_force_raw_url", 0) == 1);
        com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(this.Bc, this.lEW, eo);
        this.IlO.NV();
        return true;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public long Cc() {
        return this.IlO.zPa();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public long lEW() {
        return this.IlO.ea();
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public int DmF() {
        return com.bykv.vk.openvk.IlO.IlO.MY.tV.IlO.IlO(this.IlO.vCE, this.IlO.IlO);
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public com.bykv.vk.openvk.IlO.IlO.IlO.IlO NV() {
        return this.IlO;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void IlO(boolean z, String str) {
        this.tV = z;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public boolean rp() {
        return this.Cc;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.tV.EO
    public void IlO(EO.IlO ilO) {
        this.IlO.IlO(ilO);
    }

    public com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO zPa() {
        return this.lEW;
    }

    private static class IlO implements com.bykv.vk.openvk.IlO.IlO.IlO.IlO {
        private final com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO Bc;
        private EO.IlO Cc;
        private long DmF;
        private int EO = 0;
        private final long IlO;
        private long MY;
        private final com.bytedance.sdk.openadsdk.tV.Bc lEW;
        private CountDownTimer tV;
        private long vCE;

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO
        public int Cc() {
            return 0;
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO
        public boolean EO() {
            return false;
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO
        public boolean IlO() {
            return false;
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO
        public boolean MY() {
            return false;
        }

        public int bWL() {
            return 0;
        }

        public long hp() {
            return 0L;
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO
        public int tV() {
            return 0;
        }

        public long DmF() {
            return this.DmF;
        }

        public void IlO(long j) {
            this.DmF = j;
        }

        public IlO(long j, com.bykv.vk.openvk.IlO.IlO.IlO.MY.IlO ilO, com.bytedance.sdk.openadsdk.tV.Bc bc) {
            this.IlO = j;
            this.Bc = ilO;
            this.lEW = bc;
        }

        public void NV() {
            if (this.EO == 1) {
                return;
            }
            this.EO = 1;
            final long jEa = ea();
            final long j = jEa - this.MY;
            CountDownTimer countDownTimer = new CountDownTimer(j, 200L) { // from class: com.bytedance.sdk.openadsdk.component.reward.EO.IlO.1
                @Override // android.os.CountDownTimer
                public void onTick(long j2) {
                    long j3 = (j - j2) + IlO.this.MY;
                    IlO.this.vCE = j3;
                    if (IlO.this.Cc != null) {
                        IlO.this.Cc.IlO(j3, jEa);
                    }
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    IlO.this.EO = 4;
                    IlO.this.vCE = jEa;
                    if (IlO.this.Cc != null) {
                        IlO.this.Cc.IlO(IlO.this.zPa(), 100);
                    }
                    ea.IlO ilO = new ea.IlO();
                    ilO.MY(jEa);
                    ilO.tV(jEa);
                    ilO.EO(IlO.this.hp());
                    ilO.tV(IlO.this.bWL());
                    ilO.IlO(IlO.this.DmF());
                    com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.MY(IlO.this.Bc, ilO, IlO.this.lEW);
                }
            };
            this.tV = countDownTimer;
            countDownTimer.start();
        }

        public void EV() {
            this.EO = 2;
            this.MY = this.vCE;
            CountDownTimer countDownTimer = this.tV;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.tV = null;
            }
        }

        public void rp() {
            this.EO = 0;
            CountDownTimer countDownTimer = this.tV;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.tV = null;
            }
            if (this.Cc != null) {
                this.Cc = null;
            }
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO
        public boolean vCE() {
            return this.EO == 1;
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO
        public boolean Bc() {
            return this.EO == 2;
        }

        @Override // com.bykv.vk.openvk.IlO.IlO.IlO.IlO
        public boolean lEW() {
            return this.EO == 0;
        }

        public long ea() {
            return this.IlO;
        }

        public long zPa() {
            return this.vCE;
        }

        public void MY(long j) {
            this.MY = j;
        }

        public void IlO(EO.IlO ilO) {
            this.Cc = ilO;
        }
    }

    public void IlO(IlO.InterfaceC0293IlO interfaceC0293IlO) {
        this.DmF = interfaceC0293IlO;
    }
}
