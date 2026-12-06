package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.qi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4785qi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6662a = 0;
    public int b = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4785qi)) {
            return false;
        }
        C4785qi c4785qi = (C4785qi) obj;
        return this.f6662a == c4785qi.f6662a && this.b == c4785qi.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f6662a) * 31);
    }

    public final String toString() {
        return "PurchaseData(noOfInAppPurchases=" + this.f6662a + ", noOfSubscriptions=" + this.b + ")";
    }
}
