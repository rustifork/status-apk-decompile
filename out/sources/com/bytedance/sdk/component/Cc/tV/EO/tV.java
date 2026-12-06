package com.bytedance.sdk.component.Cc.tV.EO;

import com.bytedance.sdk.component.Cc.EV;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class tV<T> implements EV {
    private Map<String, String> Bc;
    private int Cc;
    private boolean DmF;
    private T EO;
    private int EV;
    private String IlO;
    private String MY;
    private com.bytedance.sdk.component.Cc.Bc NV;
    private boolean lEW;
    private T tV;
    private int vCE;

    public tV IlO(EO eo, T t) {
        this.EO = t;
        this.IlO = eo.NV();
        this.MY = eo.IlO();
        this.Cc = eo.MY();
        this.vCE = eo.EO();
        this.DmF = eo.hp();
        this.NV = eo.ea();
        this.EV = eo.zPa();
        return this;
    }

    public tV IlO(EO eo, T t, Map<String, String> map, boolean z) {
        this.Bc = map;
        this.lEW = z;
        return IlO(eo, t);
    }

    @Override // com.bytedance.sdk.component.Cc.EV
    public String IlO() {
        return this.MY;
    }

    @Override // com.bytedance.sdk.component.Cc.EV
    public T MY() {
        return this.EO;
    }

    @Override // com.bytedance.sdk.component.Cc.EV
    public T EO() {
        return this.tV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.Cc.EV
    public void IlO(Object obj) {
        this.tV = this.EO;
        this.EO = obj;
    }

    @Override // com.bytedance.sdk.component.Cc.EV
    public Map<String, String> tV() {
        return this.Bc;
    }

    @Override // com.bytedance.sdk.component.Cc.EV
    public boolean Cc() {
        return this.lEW;
    }

    @Override // com.bytedance.sdk.component.Cc.EV
    public boolean vCE() {
        return this.DmF;
    }

    @Override // com.bytedance.sdk.component.Cc.EV
    public int Bc() {
        return this.EV;
    }
}
