package com.facebook.ads.redexgen.core;

import android.media.metrics.LogSessionId;
import java.util.Objects;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C26167m {
    public static final C26167m A03;
    public final String A00;
    public final C26157l A01;
    public final Object A02;

    static {
        C26167m c26167m;
        if (AbstractC25264a.A02 < 31) {
            c26167m = new C26167m("");
        } else {
            c26167m = new C26167m(C26157l.A01, "");
        }
        A03 = c26167m;
    }

    public C26167m(C26157l c26157l, String str) {
        this.A01 = c26157l;
        this.A00 = str;
        this.A02 = new Object();
    }

    public C26167m(String str) {
        C3M.A08(AbstractC25264a.A02 < 31);
        this.A00 = str;
        this.A01 = null;
        this.A02 = new Object();
    }

    public final LogSessionId A00() {
        return ((C26157l) C3M.A01(this.A01)).A00;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C26167m)) {
            return false;
        }
        C26167m c26167m = (C26167m) obj;
        if (Objects.equals(this.A00, c26167m.A00) && Objects.equals(this.A01, c26167m.A01) && Objects.equals(this.A02, c26167m.A02)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.A00, this.A01, this.A02);
    }
}
