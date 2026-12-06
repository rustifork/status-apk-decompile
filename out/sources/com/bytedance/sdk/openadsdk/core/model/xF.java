package com.bytedance.sdk.openadsdk.core.model;

/* JADX INFO: loaded from: classes9.dex */
public class xF {
    private long IlO = 10000;
    private long MY = 10000;
    private long EO = 10;
    private long tV = 20;
    private String Cc = "";

    public long IlO() {
        return this.IlO;
    }

    public void IlO(long j) {
        if (j <= 0) {
            this.IlO = 10L;
        } else {
            this.IlO = j;
        }
    }

    public long MY() {
        return this.MY;
    }

    public void MY(long j) {
        if (j < 0) {
            this.MY = 20L;
        } else {
            this.MY = j;
        }
    }

    public long EO() {
        return this.EO;
    }

    public void EO(long j) {
        if (j <= 0) {
            this.EO = 10L;
        } else {
            this.EO = j;
        }
    }

    public long tV() {
        return this.tV;
    }

    public void tV(long j) {
        if (j < 0) {
            this.tV = 20L;
        } else {
            this.tV = j;
        }
    }

    public String Cc() {
        return this.Cc;
    }

    public void IlO(String str) {
        this.Cc = str;
    }
}
