package com.bytedance.sdk.component.vCE.IlO;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO Bc;
    private com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO Cc;
    private Cc DmF;
    private com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO EO;
    private int EV;
    private com.bytedance.sdk.component.vCE.IlO.IlO.Cc IlO;
    private com.bytedance.sdk.component.vCE.IlO.MY.EO MY;
    private boolean NV;
    private long hp;
    private boolean lEW;
    private int rp;
    private com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO tV;
    private com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO vCE;

    private IlO() {
        this.EV = 200;
        this.rp = 10;
    }

    public com.bytedance.sdk.component.vCE.IlO.IlO.Cc IlO() {
        return this.IlO;
    }

    public com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO MY() {
        return this.vCE;
    }

    public boolean EO() {
        return this.NV;
    }

    public Cc tV() {
        return this.DmF;
    }

    public long Cc() {
        return this.hp;
    }

    public com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO vCE() {
        return this.Bc;
    }

    public com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO Bc() {
        return this.EO;
    }

    public com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO lEW() {
        return this.tV;
    }

    public com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO DmF() {
        return this.Cc;
    }

    public com.bytedance.sdk.component.vCE.IlO.MY.EO NV() {
        return this.MY;
    }

    public boolean EV() {
        return this.lEW;
    }

    public int rp() {
        return this.EV;
    }

    public int hp() {
        return this.rp;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.vCE.IlO.IlO$IlO, reason: collision with other inner class name */
    public static class C0246IlO {
        private Cc Bc;
        private com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO Cc;
        private boolean DmF;
        private com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO EO;
        private com.bytedance.sdk.component.vCE.IlO.MY.EO IlO;
        private com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO MY;
        private com.bytedance.sdk.component.vCE.IlO.IlO.Cc lEW;
        private long rp;
        private com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO tV;
        private boolean vCE;
        private int NV = 5000;
        private int EV = 10;

        public C0246IlO IlO(long j) {
            this.rp = j;
            return this;
        }

        public C0246IlO IlO(com.bytedance.sdk.component.vCE.IlO.IlO.Cc cc) {
            this.lEW = cc;
            return this;
        }

        public C0246IlO IlO(Cc cc) {
            this.Bc = cc;
            return this;
        }

        public C0246IlO IlO(boolean z) {
            this.vCE = z;
            return this;
        }

        public C0246IlO IlO(com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO) {
            this.MY = ilO;
            return this;
        }

        public C0246IlO MY(com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO) {
            this.EO = ilO;
            return this;
        }

        public C0246IlO EO(com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO) {
            this.tV = ilO;
            return this;
        }

        public C0246IlO IlO(com.bytedance.sdk.component.vCE.IlO.MY.EO eo) {
            this.IlO = eo;
            return this;
        }

        public C0246IlO IlO(int i) {
            this.NV = i;
            return this;
        }

        public C0246IlO MY(int i) {
            this.EV = i;
            return this;
        }

        public IlO IlO() {
            IlO ilO = new IlO();
            ilO.MY = this.IlO;
            ilO.EO = this.MY;
            ilO.tV = this.EO;
            ilO.Cc = this.tV;
            ilO.vCE = this.Cc;
            ilO.lEW = this.vCE;
            ilO.DmF = this.Bc;
            ilO.IlO = this.lEW;
            ilO.NV = this.DmF;
            ilO.rp = this.EV;
            ilO.EV = this.NV;
            ilO.hp = this.rp;
            return ilO;
        }
    }
}
