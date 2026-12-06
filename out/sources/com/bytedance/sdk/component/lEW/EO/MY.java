package com.bytedance.sdk.component.lEW.EO;

/* JADX INFO: loaded from: classes9.dex */
public abstract class MY implements Comparable<MY>, Runnable {
    private long Cc;
    private Runnable EO;
    private int IlO;
    private String MY;
    private long tV;
    private long vCE;

    public MY(String str) {
        this.IlO = 5;
        this.MY = str;
    }

    public MY(int i, String str) {
        this.IlO = i;
        this.MY = str;
    }

    public MY(String str, Runnable runnable) {
        this.IlO = 5;
        this.MY = str;
        this.EO = runnable;
    }

    public void IlO(int i) {
        this.IlO = i;
    }

    public int IlO() {
        return this.IlO;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public int compareTo(MY my) {
        if (IlO() < my.IlO()) {
            return 1;
        }
        return IlO() >= my.IlO() ? -1 : 0;
    }

    public String MY() {
        return this.MY;
    }

    public long EO() {
        return this.tV;
    }

    public void IlO(long j) {
        this.tV = j;
    }

    public long tV() {
        return this.Cc;
    }

    public void MY(long j) {
        this.Cc = j;
    }

    public long Cc() {
        return this.vCE;
    }

    public void EO(long j) {
        this.vCE = j;
    }

    public long vCE() {
        return this.Cc - this.tV;
    }

    public long Bc() {
        return this.vCE - this.Cc;
    }

    public Runnable lEW() {
        return this.EO;
    }
}
