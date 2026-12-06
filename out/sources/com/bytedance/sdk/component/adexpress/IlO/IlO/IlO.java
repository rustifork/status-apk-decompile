package com.bytedance.sdk.component.adexpress.IlO.IlO;

import com.bytedance.sdk.component.Cc.ea;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private static IlO Cc = new IlO();
    private volatile EO EO;
    private volatile MY IlO;
    private volatile tV MY;
    private volatile ea tV;
    private volatile Cc vCE;

    private IlO() {
    }

    public static IlO IlO() {
        return Cc;
    }

    public void IlO(MY my) {
        this.IlO = my;
    }

    public MY MY() {
        return this.IlO;
    }

    public void IlO(EO eo) {
        this.EO = eo;
    }

    public EO EO() {
        return this.EO;
    }

    public void IlO(tV tVVar) {
        this.MY = tVVar;
    }

    public tV tV() {
        return this.MY;
    }

    public void IlO(ea eaVar) {
        this.tV = eaVar;
    }

    public ea Cc() {
        return this.tV;
    }

    public Cc vCE() {
        return this.vCE;
    }
}
