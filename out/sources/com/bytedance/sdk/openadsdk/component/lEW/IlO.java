package com.bytedance.sdk.openadsdk.component.lEW;

/* JADX INFO: loaded from: classes9.dex */
public final class IlO {
    private boolean EO;
    private float IlO;
    private long MY;
    private long tV;

    public void IlO(boolean z) {
        this.EO = z;
    }

    public long IlO() {
        return this.tV;
    }

    public void IlO(long j) {
        this.tV = j;
    }

    public float MY() {
        return this.IlO;
    }

    public void IlO(float f) {
        new Object[]{"open_ad", "setTotalTime() called with: time = [" + f + "]"};
        this.IlO = f;
    }

    public long EO() {
        return this.MY;
    }

    public void MY(long j) {
        this.MY = j;
    }
}
