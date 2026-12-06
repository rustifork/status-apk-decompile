package com.bytedance.sdk.component.vCE.IlO.tV.MY;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private int IlO;
    private int MY;

    public int IlO() {
        return this.IlO;
    }

    public int MY() {
        return this.MY;
    }

    IlO(int i, int i2, long j) {
        if (i2 < i) {
            throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
        }
        this.IlO = i;
        this.MY = i2;
    }

    public static IlO EO() {
        return new IlO(1, 100, 172800000L);
    }

    public static IlO tV() {
        return new IlO(1, 100, -1L);
    }

    public static IlO Cc() {
        return new IlO(3, 100, 172800000L);
    }
}
