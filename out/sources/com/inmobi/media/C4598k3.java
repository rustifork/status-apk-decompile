package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.k3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4598k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6522a = -1;
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public String e;

    public final String a() {
        int i = this.f6522a;
        if (i == -1 && this.b == -1) {
            return null;
        }
        return i + "_" + this.b;
    }

    public final String b() {
        int i = this.c;
        if (i == -1 && this.d == -1) {
            return null;
        }
        return i + "_" + this.d;
    }
}
