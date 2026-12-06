package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᒣ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0833 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0833 f2267;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0787 f2268;

    public C0833(C0787 c0787, C0833 c0833) {
        this.f2268 = c0787;
        this.f2267 = c0833;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final ArrayList m11033() {
        ArrayList arrayList = new ArrayList(this.f2268.f2136);
        C0833 c0833 = this.f2267;
        if (c0833 != null) {
            arrayList.addAll(c0833.m11033());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final ArrayList m11035() {
        ArrayList arrayList = new ArrayList(this.f2268.f2135);
        C0833 c0833 = this.f2267;
        if (c0833 != null) {
            arrayList.addAll(c0833.m11035());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C1143 m11032(String str) {
        C0833 c0833;
        C1143 c1143 = (C1143) this.f2268.f2133.get(str);
        return (c1143 != null || (c0833 = this.f2267) == null) ? c1143 : c0833.m11032(str);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C1234 m11034(String str) {
        C0833 c0833;
        C1234 c1234 = (C1234) this.f2268.f2134.get(str);
        return (c1234 != null || (c0833 = this.f2267) == null) ? c1234 : c0833.m11034(str);
    }
}
