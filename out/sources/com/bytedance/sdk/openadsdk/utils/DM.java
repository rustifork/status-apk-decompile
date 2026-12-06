package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes9.dex */
public class DM {
    public long IlO;
    private long MY;

    public long IlO() {
        return this.MY;
    }

    private DM(boolean z) {
        if (z) {
            Cc();
        }
    }

    public static DM MY() {
        return new DM(true);
    }

    public static DM EO() {
        return new DM(false);
    }

    public long tV() {
        return SystemClock.elapsedRealtime() - this.MY;
    }

    public long IlO(DM dm) {
        return Math.abs(dm.MY - this.MY);
    }

    public void Cc() {
        this.IlO = System.currentTimeMillis();
        this.MY = SystemClock.elapsedRealtime();
    }

    public boolean vCE() {
        return this.MY > 0;
    }

    public String toString() {
        return String.valueOf(this.IlO);
    }
}
