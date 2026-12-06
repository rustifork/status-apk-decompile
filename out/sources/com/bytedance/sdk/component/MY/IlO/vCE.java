package com.bytedance.sdk.component.MY.IlO;

/* JADX INFO: loaded from: classes9.dex */
public final class vCE {
    private final String[] IlO;

    public vCE(String[] strArr) {
        this.IlO = strArr;
    }

    public int IlO() {
        return this.IlO.length / 2;
    }

    public String IlO(int i) {
        return this.IlO[i * 2];
    }

    public String MY(int i) {
        return this.IlO[(i * 2) + 1];
    }
}
