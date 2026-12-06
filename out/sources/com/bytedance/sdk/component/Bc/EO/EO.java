package com.bytedance.sdk.component.Bc.EO;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    private IlO IlO;
    private MY MY;

    public enum IlO {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    public interface MY {
    }

    private EO() {
        this.IlO = IlO.OFF;
        this.MY = new com.bytedance.sdk.component.Bc.EO.MY();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Bc.EO.EO$EO, reason: collision with other inner class name */
    private static class C0225EO {
        private static final EO IlO = new EO();
    }

    public static void IlO(IlO ilO) {
        synchronized (EO.class) {
            C0225EO.IlO.IlO = ilO;
        }
    }
}
