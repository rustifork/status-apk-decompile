package com.facebook.ads.redexgen.core;

import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4205oi implements C1S {
    public final C4209om A00;

    @Deprecated
    public final C26609r A01;
    public final C4207ok A02;
    public final C2Q A03;

    @Deprecated
    public final C4206oj A04;
    public final C4203og A05;
    public final String A06;
    public static String[] A07 = {"wAM8vtdO0lmHfSdh0aX8JSKdnwpCp9D2", "", "J6SB4ddL0FfEeVIHYuGnUGetWM2QRdUO", "0HTq7SjPEUFdYYph8tikUta3pLjb69Rn", "wGA6vSFg01QHk42FD2L8p637KRkqAXcn", "9eG6h6QaFREs2gWO0", "Z5vutuZNVsi2rK7c87KXUNl8wBJYnGEL", "V2BGt2aUfGoyLxnwwGFsOMeTNor3H3xe"};
    public static final C4205oi A09 = new C2I().A05();
    public static final C1R<C4205oi> A08 = new C1R() { // from class: com.facebook.ads.redexgen.X.oo
        @Override // com.facebook.ads.redexgen.core.C1R
        public final C1S A6X(Bundle bundle) {
            return C4205oi.A00(bundle);
        }
    };

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C4205oi A00(Bundle bundle) {
        String str = (String) C3M.A01(bundle.getString(A02(0), ""));
        Bundle bundle2 = bundle.getBundle(A02(1));
        C4207ok c4207ok = bundle2 == null ? C4207ok.A07 : (C4207ok) C4207ok.A06.A6X(bundle2);
        Bundle bundle3 = bundle.getBundle(A02(2));
        C4203og c4203og = bundle3 == null ? C4203og.A0Z : (C4203og) C4203og.A0Y.A6X(bundle3);
        Bundle bundle4 = bundle.getBundle(A02(3));
        return new C4205oi(str, bundle4 == null ? C26609r.A00 : (C26609r) C4209om.A05.A6X(bundle4), null, c4207ok, c4203og);
    }

    public C4205oi(String str, C26609r c26609r, C4206oj c4206oj, C4207ok c4207ok, C4203og c4203og) {
        this.A06 = str;
        this.A03 = c4206oj;
        this.A04 = c4206oj;
        this.A02 = c4207ok;
        this.A05 = c4203og;
        this.A00 = c26609r;
        this.A01 = c26609r;
    }

    public static String A02(int i) {
        return Integer.toString(i, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4205oi)) {
            return false;
        }
        C4205oi c4205oi = (C4205oi) obj;
        if (AbstractC25264a.A1E(this.A06, c4205oi.A06)) {
            C4209om c4209om = this.A00;
            C4209om c4209om2 = c4205oi.A00;
            String[] strArr = A07;
            if (strArr[7].charAt(22) != strArr[2].charAt(22)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[7] = "WE1TlvFnuMEFfhCqOSZQGPel0cAOxnij";
            strArr2[2] = "QIjSvgjDyRqWUwkha5pDZVewjWBdao8T";
            if (c4209om.equals(c4209om2) && AbstractC25264a.A1E(this.A03, c4205oi.A03) && AbstractC25264a.A1E(this.A02, c4205oi.A02) && AbstractC25264a.A1E(this.A05, c4205oi.A05)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int result = this.A06.hashCode();
        int i = result * 31;
        int result2 = this.A03 != null ? this.A03.hashCode() : 0;
        int iHashCode = (((i + result2) * 31) + this.A02.hashCode()) * 31;
        C4209om c4209om = this.A00;
        String[] strArr = A07;
        String str = strArr[4];
        String str2 = strArr[3];
        int iCharAt = str.charAt(31);
        int result3 = str2.charAt(31);
        if (iCharAt != result3) {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[7] = "oKnJE1KY80M0C2djBAWfSHeSjkObNKTB";
        strArr2[2] = "bdrBBUaZbF1SVnsIGw0ZL6eMFfyDgZAn";
        int result4 = c4209om.hashCode();
        return ((iHashCode + result4) * 31) + this.A05.hashCode();
    }
}
