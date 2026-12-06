package com.facebook.ads.redexgen.core;

import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9o, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C26579o extends AbstractC4192oU {
    public final boolean A00;
    public final boolean A01;
    public static final String A04 = AbstractC25264a.A0h(1);
    public static final String A03 = AbstractC25264a.A0h(2);
    public static final C1R<C26579o> A02 = new C1R() { // from class: com.facebook.ads.redexgen.X.oS
        @Override // com.facebook.ads.redexgen.core.C1R
        public final C1S A6X(Bundle bundle) {
            return C26579o.A00(bundle);
        }
    };

    public C26579o() {
        this.A01 = false;
        this.A00 = false;
    }

    public C26579o(boolean z) {
        this.A01 = true;
        this.A00 = z;
    }

    public static C26579o A00(Bundle bundle) {
        boolean rated = bundle.getInt(AbstractC4192oU.A02, -1) == 3;
        C3M.A07(rated);
        boolean rated2 = bundle.getBoolean(A04, false);
        if (rated2) {
            return new C26579o(bundle.getBoolean(A03, false));
        }
        return new C26579o();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C26579o)) {
            return false;
        }
        C26579o c26579o = (C26579o) obj;
        return this.A00 == c26579o.A00 && this.A01 == c26579o.A01;
    }

    public final int hashCode() {
        return BX.A00(Boolean.valueOf(this.A01), Boolean.valueOf(this.A00));
    }
}
