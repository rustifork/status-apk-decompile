package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ix, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3867ix implements InterfaceC25484w {
    public static String[] A08 = {"FmqEYLEjOBovlIuvu7xTusZ6GIuR3pge", "QeU0DUuOAkxor0HSqOzEAO6P6r4bp110", "WNDsEfwHyCZVTn6rYNycLV5FNYvDeUGR", "", "9kl6sBOZXnbWpCxdvxnR8wYz13jzyZGc", "QdIGCZBZzwjOBdbigrYBFiKU6cV", "ZYM92CzuhlmQLmzBChoRToTytAMTrYW0", "W1yocJmlBB3ILJesLtmFt5l7ilHzoTT3"};
    public int A00;
    public int A01;
    public InterfaceC25454t A02;
    public InterfaceC25484w A04;
    public InterfaceC2964Ln A05;
    public boolean A07;
    public InterfaceC25484w A03 = new C4145nh();
    public InterfaceC2973Lw A06 = InterfaceC2973Lw.A00;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC25484w
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C7S A5A() {
        return A01(this.A04 != null ? this.A04.A5A() : null, this.A00, this.A01);
    }

    private C7S A01(InterfaceC4149nl interfaceC4149nl, int i, int i2) {
        C3868iy c3868iyA59;
        InterfaceC2964Ln interfaceC2964Ln = (InterfaceC2964Ln) C3M.A01(this.A05);
        if (this.A07 || interfaceC4149nl == null) {
            c3868iyA59 = null;
        } else if (this.A02 != null) {
            InterfaceC25454t interfaceC25454t = this.A02;
            String[] strArr = A08;
            if (strArr[6].charAt(29) == strArr[7].charAt(29)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[0] = "BsDku37cs2h0edzjFuAGMntAOCTwp5qB";
            strArr2[1] = "0s0KxP1bBIf3QxkhX8XEl0TpXhOFUtvY";
            c3868iyA59 = interfaceC25454t.A59();
        } else {
            c3868iyA59 = new C3869iz().A00(interfaceC2964Ln).A59();
        }
        return new C7S(interfaceC2964Ln, interfaceC4149nl, this.A03.A5A(), c3868iyA59, this.A06, i, null, i2, null);
    }

    public final AnonymousClass31 A02() {
        return null;
    }

    public final C3867ix A03(int i) {
        this.A00 = i;
        return this;
    }

    public final C3867ix A04(InterfaceC25484w interfaceC25484w) {
        this.A03 = interfaceC25484w;
        return this;
    }

    public final C3867ix A05(InterfaceC25484w interfaceC25484w) {
        this.A04 = interfaceC25484w;
        return this;
    }

    public final C3867ix A06(InterfaceC2964Ln interfaceC2964Ln) {
        this.A05 = interfaceC2964Ln;
        return this;
    }

    public final C7S A07() {
        return A01(this.A04 != null ? this.A04.A5A() : null, this.A00 | 1, -1000);
    }
}
