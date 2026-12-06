package com.bytedance.sdk.openadsdk.component.reward.IlO;

import android.webkit.DownloadListener;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class lEW {
    public static int EO = 2;
    public static int IlO = 0;
    public static int MY = 1;
    private NV Cc;
    private final boolean tV;
    private DmF vCE;

    public lEW(IlO ilO, oeT oet) {
        boolean zNt = oet.nt();
        this.tV = zNt;
        if (zNt) {
            this.Cc = OOq.vCE(oet) ? new Bc(ilO) : new NV(ilO);
        } else {
            this.vCE = new DmF(ilO);
        }
    }

    public boolean IlO() {
        DmF dmF = this.vCE;
        return dmF != null && dmF.cl();
    }

    public void IlO(int i) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(i);
        }
    }

    public float MY() {
        if (this.vCE != null) {
            return r0.NV();
        }
        return 0.0f;
    }

    public boolean EO() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            return dmF.zPa();
        }
        return true;
    }

    public void IlO(boolean z) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.MY(z);
        }
    }

    public com.bytedance.sdk.openadsdk.xF.lEW tV() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            return dmF.cL();
        }
        return null;
    }

    public void Cc() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.vCE();
        }
    }

    public void vCE() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.Bc();
        }
    }

    public boolean Bc() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            return dmF.ea();
        }
        return false;
    }

    public int MY(int i) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            return dmF.EO(i);
        }
        return 0;
    }

    public void lEW() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.MY();
        }
    }

    public void IlO(JSONObject jSONObject) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(jSONObject);
        }
    }

    public void MY(boolean z) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.vCE(z);
        }
    }

    public void IlO(int i, oeT oet, boolean z) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(i, oet, z);
        }
    }

    public long DmF() {
        if (this.vCE != null) {
            return r0.DmF();
        }
        return 0L;
    }

    public void NV() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.Cc();
        }
    }

    public void EO(int i) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.MY(i);
        }
    }

    public void IlO(DownloadListener downloadListener) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(downloadListener);
        }
    }

    public void EO(boolean z) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(z);
        }
    }

    public com.bytedance.sdk.openadsdk.rp.Cc EV() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            return dmF.bWL();
        }
        return null;
    }

    public void IlO(String str) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.EO(str);
        }
    }

    public void IlO(int i, String str, String str2) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(i, str, str2);
        }
    }

    public void IlO(boolean z, String str, int i) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(z, str, i);
        }
    }

    public void tV(boolean z) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.tV(z);
        }
    }

    public void Cc(boolean z) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.Cc(z);
        }
    }

    public void MY(String str) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.MY(str);
        }
    }

    public void rp() {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.tV();
        }
    }

    public void EO(String str) {
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(str);
        }
    }

    public boolean tV(int i) {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                return nv.DmF();
            }
        } else {
            DmF dmF = this.vCE;
            if (dmF != null && dmF.DmF() - this.vCE.NV() >= i) {
                return true;
            }
        }
        return false;
    }

    public void hp() {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.tV();
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.EV();
        }
    }

    public void bWL() {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.lEW();
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.hp();
        }
    }

    public void Cc(int i) {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.IlO(i);
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(i);
        }
    }

    public void vCE(int i) {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.IlO(i);
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.Cc(i);
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.MY.Cc cc) {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.IlO(cc);
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(cc);
        }
    }

    public void ea() {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.IlO();
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO();
        }
    }

    public void zPa() {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.Cc();
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.rp();
        }
    }

    public void Bc(int i) {
        NV nv;
        if (this.tV && i != EO && (nv = this.Cc) != null) {
            nv.vCE();
            return;
        }
        DmF dmF = this.vCE;
        if (dmF == null || i == MY) {
            return;
        }
        dmF.EO();
    }

    public void IlO(com.bytedance.sdk.openadsdk.rp.vCE vce, boolean z) {
        if (this.tV) {
            NV nv = this.Cc;
            if (nv != null) {
                nv.MY(z);
                return;
            }
            return;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            dmF.IlO(vce, z);
        }
    }

    public boolean lEW(int i) {
        if (this.tV && i == MY) {
            NV nv = this.Cc;
            if (nv != null) {
                return nv.NV();
            }
            return false;
        }
        DmF dmF = this.vCE;
        if (dmF != null) {
            return dmF.lEW();
        }
        return false;
    }

    public void cl() {
        NV nv = this.Cc;
        if (nv != null) {
            nv.EV();
        }
    }

    public void vCE(boolean z) {
        NV nv = this.Cc;
        if (nv != null) {
            nv.EO(z);
        }
    }

    public void cL() {
        NV nv = this.Cc;
        if (nv != null) {
            nv.EO();
        }
    }
}
