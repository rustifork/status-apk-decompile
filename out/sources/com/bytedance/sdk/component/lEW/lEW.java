package com.bytedance.sdk.component.lEW;

/* JADX INFO: loaded from: classes9.dex */
public abstract class lEW implements Comparable<lEW>, Runnable {
    private int IlO;
    private String MY;

    public lEW(String str, int i) {
        this.IlO = 0;
        this.IlO = i == 0 ? 5 : i;
        this.MY = str;
    }

    public lEW(String str) {
        this.IlO = 5;
        this.MY = str;
    }

    public void setPriority(int i) {
        this.IlO = i;
    }

    public int getPriority() {
        return this.IlO;
    }

    @Override // java.lang.Comparable
    public int compareTo(lEW lew) {
        if (getPriority() < lew.getPriority()) {
            return 1;
        }
        return getPriority() >= lew.getPriority() ? -1 : 0;
    }

    public String getName() {
        return this.MY;
    }
}
