package com.bykv.vk.openvk.IlO.IlO.MY.EO;

import com.bykv.vk.openvk.IlO.IlO.MY.EO.EO;

/* JADX INFO: loaded from: classes9.dex */
public abstract class IlO implements EO {
    private EO.InterfaceC0205EO Bc;
    private EO.vCE Cc;
    private EO.MY EO;
    protected boolean IlO = false;
    private EO.Cc MY;
    private EO.tV lEW;
    private EO.IlO tV;
    private EO.Bc vCE;

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public final void IlO(EO.Cc cc) {
        this.MY = cc;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public final void IlO(EO.MY my) {
        this.EO = my;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public final void IlO(EO.IlO ilO) {
        this.tV = ilO;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public final void IlO(EO.vCE vce) {
        this.Cc = vce;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public final void IlO(EO.InterfaceC0205EO interfaceC0205EO) {
        this.Bc = interfaceC0205EO;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public final void IlO(EO.tV tVVar) {
        this.lEW = tVVar;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public final void IlO(EO.Bc bc) {
        this.vCE = bc;
    }

    public void IlO() {
        this.MY = null;
        this.tV = null;
        this.EO = null;
        this.Cc = null;
        this.vCE = null;
        this.Bc = null;
        this.lEW = null;
    }

    protected final void MY() {
        try {
            EO.Cc cc = this.MY;
            if (cc != null) {
                cc.MY(this);
            }
        } catch (Throwable unused) {
        }
    }

    protected final void EO() {
        try {
            EO.MY my = this.EO;
            if (my != null) {
                my.IlO(this);
            }
        } catch (Throwable unused) {
        }
    }

    protected final void IlO(int i) {
        try {
            EO.IlO ilO = this.tV;
            if (ilO != null) {
                ilO.IlO(this, i);
            }
        } catch (Throwable unused) {
        }
    }

    protected final void tV() {
        try {
            EO.vCE vce = this.Cc;
            if (vce != null) {
                vce.EO(this);
            }
        } catch (Throwable unused) {
        }
    }

    protected final void IlO(int i, int i2, int i3, int i4) {
        try {
            EO.Bc bc = this.vCE;
            if (bc != null) {
                bc.IlO(this, i, i2, i3, i4);
            }
        } catch (Throwable unused) {
        }
    }

    protected final boolean IlO(int i, int i2) {
        try {
            EO.InterfaceC0205EO interfaceC0205EO = this.Bc;
            if (interfaceC0205EO != null) {
                if (interfaceC0205EO.IlO(this, i, i2)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    protected final boolean MY(int i, int i2) {
        try {
            EO.tV tVVar = this.lEW;
            if (tVVar != null) {
                if (tVVar.MY(this, i, i2)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bykv.vk.openvk.IlO.IlO.MY.EO.EO
    public void IlO(boolean z) {
        this.IlO = z;
    }
}
