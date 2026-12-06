package com.bytedance.adsdk.MY.EO;

import com.bytedance.adsdk.MY.bWL;

/* JADX INFO: loaded from: classes9.dex */
public class Cc {
    private static final Cc IlO = new Cc();
    private final bWL<String, com.bytedance.adsdk.MY.Bc> MY = new bWL<>(20);

    public static Cc IlO() {
        return IlO;
    }

    Cc() {
    }

    public com.bytedance.adsdk.MY.Bc IlO(String str) {
        if (str == null) {
            return null;
        }
        return this.MY.IlO(str);
    }

    public void IlO(String str, com.bytedance.adsdk.MY.Bc bc) {
        if (str == null) {
            return;
        }
        this.MY.IlO(str, bc);
    }
}
