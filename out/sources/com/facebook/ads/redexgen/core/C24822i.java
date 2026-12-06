package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C24822i extends IOException {
    public int A00;
    public boolean A01;

    @Deprecated
    public C24822i() {
    }

    @Deprecated
    public C24822i(String str) {
        super(str);
    }

    public C24822i(String str, Throwable th, boolean z, int i) {
        super(str, th);
        this.A01 = z;
        this.A00 = i;
    }

    public static C24822i A00(String str) {
        return new C24822i(str, null, false, 1);
    }

    public static C24822i A01(String str, Throwable th) {
        return new C24822i(str, th, true, 1);
    }

    public static C24822i A02(String str, Throwable th) {
        return new C24822i(str, th, true, 0);
    }
}
