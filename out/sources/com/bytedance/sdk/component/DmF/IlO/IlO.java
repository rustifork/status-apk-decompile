package com.bytedance.sdk.component.DmF.IlO;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private static volatile IlO MY;
    private volatile MY IlO;

    private IlO() {
    }

    public static IlO IlO() {
        if (MY == null) {
            synchronized (IlO.class) {
                if (MY == null) {
                    MY = new IlO();
                }
            }
        }
        return MY;
    }

    public void IlO(MY my) {
        this.IlO = my;
    }

    public MY MY() {
        return this.IlO;
    }
}
