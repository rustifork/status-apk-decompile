package com.facebook.ads.redexgen.core;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class K8 implements Comparable<K8> {
    public final int A00;
    public final C2924Jz A01;

    public K8(int i, C2924Jz c2924Jz) {
        this.A00 = i;
        this.A01 = c2924Jz;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(K8 k8) {
        return Integer.compare(this.A00, k8.A00);
    }
}
