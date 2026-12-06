package com.bytedance.adsdk.MY.tV;

/* JADX INFO: loaded from: classes9.dex */
public enum EO {
    JSON(".json"),
    ZIP(".zip");

    public final String EO;

    EO(String str) {
        this.EO = str;
    }

    public String IlO() {
        return ".temp" + this.EO;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.EO;
    }
}
