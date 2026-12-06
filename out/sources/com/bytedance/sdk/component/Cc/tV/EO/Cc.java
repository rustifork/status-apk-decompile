package com.bytedance.sdk.component.Cc.tV.EO;

import android.content.Context;
import com.bytedance.sdk.component.Cc.AXM;
import com.bytedance.sdk.component.Cc.cl;
import com.bytedance.sdk.component.Cc.es;
import com.bytedance.sdk.component.Cc.hp;
import com.bytedance.sdk.component.Cc.oeT;
import com.bytedance.sdk.component.Cc.rp;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes9.dex */
public class Cc implements hp {
    private com.bytedance.sdk.component.Cc.MY Bc;
    private es Cc;
    private oeT DmF;
    private com.bytedance.sdk.component.Cc.tV EO;
    private rp IlO;
    private ExecutorService MY;
    private boolean NV;
    private AXM lEW;
    private cl tV;
    private com.bytedance.sdk.component.Cc.EO vCE;

    private Cc(IlO ilO) {
        this.IlO = ilO.IlO;
        this.MY = ilO.MY;
        this.EO = ilO.EO;
        this.tV = ilO.tV;
        this.Cc = ilO.Cc;
        this.vCE = ilO.vCE;
        this.Bc = ilO.Bc;
        this.lEW = ilO.lEW;
        this.DmF = ilO.DmF;
        this.NV = ilO.NV;
    }

    @Override // com.bytedance.sdk.component.Cc.hp
    public rp IlO() {
        return this.IlO;
    }

    @Override // com.bytedance.sdk.component.Cc.hp
    public ExecutorService MY() {
        return this.MY;
    }

    @Override // com.bytedance.sdk.component.Cc.hp
    public com.bytedance.sdk.component.Cc.tV tV() {
        return this.EO;
    }

    @Override // com.bytedance.sdk.component.Cc.hp
    public cl Cc() {
        return this.tV;
    }

    @Override // com.bytedance.sdk.component.Cc.hp
    public es vCE() {
        return this.Cc;
    }

    @Override // com.bytedance.sdk.component.Cc.hp
    public com.bytedance.sdk.component.Cc.EO Bc() {
        return this.vCE;
    }

    @Override // com.bytedance.sdk.component.Cc.hp
    public AXM EO() {
        return this.lEW;
    }

    @Override // com.bytedance.sdk.component.Cc.hp
    public com.bytedance.sdk.component.Cc.MY lEW() {
        return this.Bc;
    }

    @Override // com.bytedance.sdk.component.Cc.hp
    public oeT DmF() {
        return this.DmF;
    }

    @Override // com.bytedance.sdk.component.Cc.hp
    public boolean NV() {
        return this.NV;
    }

    public static Cc IlO(Context context) {
        return new IlO().IlO();
    }

    public static class IlO {
        private com.bytedance.sdk.component.Cc.MY Bc;
        private es Cc;
        private oeT DmF;
        private com.bytedance.sdk.component.Cc.tV EO;
        private rp IlO;
        private ExecutorService MY;
        private boolean NV;
        private AXM lEW;
        private cl tV;
        private com.bytedance.sdk.component.Cc.EO vCE;

        public IlO IlO(com.bytedance.sdk.component.Cc.MY my) {
            this.Bc = my;
            return this;
        }

        public IlO IlO(oeT oet) {
            this.DmF = oet;
            return this;
        }

        public IlO IlO(AXM axm) {
            this.lEW = axm;
            return this;
        }

        public IlO IlO(com.bytedance.sdk.component.Cc.tV tVVar) {
            this.EO = tVVar;
            return this;
        }

        public IlO IlO(boolean z) {
            this.NV = z;
            return this;
        }

        public Cc IlO() {
            return new Cc(this);
        }
    }
}
