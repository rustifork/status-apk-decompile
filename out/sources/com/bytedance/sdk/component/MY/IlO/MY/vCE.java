package com.bytedance.sdk.component.MY.IlO.MY;

/* JADX INFO: loaded from: classes9.dex */
final class vCE {
    static Cc IlO;
    static long MY;

    private vCE() {
    }

    static Cc IlO() {
        synchronized (vCE.class) {
            Cc cc = IlO;
            if (cc != null) {
                IlO = cc.vCE;
                cc.vCE = null;
                MY -= 8192;
                return cc;
            }
            return new Cc();
        }
    }

    static void IlO(Cc cc) {
        if (cc.vCE != null || cc.Bc != null) {
            throw new IllegalArgumentException();
        }
        if (cc.tV) {
            return;
        }
        synchronized (vCE.class) {
            long j = MY;
            if (j + 8192 > 65536) {
                return;
            }
            MY = j + 8192;
            cc.vCE = IlO;
            cc.EO = 0;
            cc.MY = 0;
            IlO = cc;
        }
    }
}
