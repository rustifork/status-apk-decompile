package com.facebook.ads.redexgen.core;

import android.os.Parcel;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2871Hy {
    public final int A00;
    public final long A01;

    public C2871Hy(int i, long j) {
        this.A00 = i;
        this.A01 = j;
    }

    public /* synthetic */ C2871Hy(int i, long j, C2870Hx c2870Hx) {
        this(i, j);
    }

    public static C2871Hy A00(Parcel parcel) {
        return new C2871Hy(parcel.readInt(), parcel.readLong());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02(Parcel parcel) {
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A01);
    }
}
