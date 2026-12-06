package com.bytedance.sdk.openadsdk.tV.IlO;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class bWL {
    public static bWL IlO = new bWL();
    private final Map<String, IlO> EO = new HashMap();
    private IlO MY;
    private volatile boolean tV;

    private int MY() {
        IlO ilO = this.MY;
        if (ilO != null) {
            return ilO.IlO();
        }
        return 3;
    }

    private int EO() {
        IlO ilO = this.MY;
        if (ilO != null) {
            return ilO.MY();
        }
        return 30;
    }

    public void IlO(IlO ilO) {
        this.MY = ilO;
    }

    public void IlO(String str, IlO ilO) {
        if (TextUtils.isEmpty(str) || ilO == null) {
            return;
        }
        this.EO.put(str, ilO);
    }

    public int IlO(String str) {
        if (!IlO()) {
            return 4;
        }
        IlO ilO = this.EO.get(str);
        if (ilO == null) {
            return MY();
        }
        return ilO.IlO();
    }

    public int MY(String str) {
        IlO ilO = this.EO.get(str);
        if (ilO == null) {
            return EO();
        }
        return ilO.MY();
    }

    public boolean IlO() {
        return this.tV;
    }

    public void IlO(boolean z) {
        this.tV = z;
    }

    public static class IlO {
        private final int IlO;
        private final int MY;

        public IlO(int i, int i2) {
            this.IlO = (i < 0 || i > 5) ? 3 : i;
            this.MY = i2 < 10 ? 30 : i2;
        }

        public int IlO() {
            return this.IlO;
        }

        public int MY() {
            return this.MY;
        }
    }
}
