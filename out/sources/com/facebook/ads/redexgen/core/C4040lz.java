package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4040lz extends E5<C4040lz> implements Comparable<C4040lz> {
    public static String[] A0I = {"kuPF6Ds61I7lkNvdz9bcVPsTInik8V3M", "Qk0zKRkYsaxRz9XBLHG1rmY7ne3qL", "U5xl3sY91uvZaW", "4oEkNGaUX02G9U6MTdWApFSB5pjWlUNx", "CFtCC3eFdvC", "EnNVjubCw6rdwWEp5vRTdV2Ipxq1ST06", "834ujo2VifTXBI2K", "5tr2zEJniV6LNy5ijK5ku"};
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final AnonymousClass93 A0A;
    public final String A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public C4040lz(int i, C4180oH c4180oH, int i2, AnonymousClass93 anonymousClass93, int i3, boolean z, InterfaceC3880jB<C4214or> interfaceC3880jB) {
        super(i, c4180oH, i2);
        this.A0A = anonymousClass93;
        this.A0B = AnonymousClass92.A0K(super.A02.A0V);
        this.A0F = AnonymousClass92.A0S(i3, false);
        int i4 = 0;
        int i5 = Integer.MAX_VALUE;
        int i6 = 0;
        while (true) {
            if (i6 >= anonymousClass93.A0I.size()) {
                break;
            }
            int iA02 = AnonymousClass92.A02(super.A02, anonymousClass93.A0I.get(i6), false);
            if (iA02 > 0) {
                i5 = i6;
                i4 = iA02;
                break;
            }
            i6++;
        }
        this.A04 = i5;
        this.A05 = i4;
        this.A07 = AnonymousClass92.A00(super.A02.A0E, ((C4173oA) anonymousClass93).A0B);
        this.A0C = super.A02.A0E == 0 || (super.A02.A0E & 1) != 0;
        this.A0D = (super.A02.A0H & 1) != 0;
        this.A01 = super.A02.A06;
        this.A08 = super.A02.A0G;
        this.A00 = super.A02.A05;
        this.A0E = (super.A02.A05 == -1 || super.A02.A05 <= ((C4173oA) anonymousClass93).A01) && (super.A02.A06 == -1 || super.A02.A06 <= ((C4173oA) anonymousClass93).A02) && interfaceC3880jB.A44(super.A02);
        String[] strArrA1L = AbstractC25264a.A1L();
        int i7 = Integer.MAX_VALUE;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (i9 >= strArrA1L.length) {
                break;
            }
            int iA022 = AnonymousClass92.A02(super.A02, strArrA1L[i9], false);
            if (iA022 > 0) {
                i7 = i9;
                i8 = iA022;
                break;
            }
            i9++;
        }
        this.A02 = i7;
        this.A03 = i8;
        int i10 = Integer.MAX_VALUE;
        int i11 = 0;
        while (true) {
            if (i11 < anonymousClass93.A0J.size()) {
                if (super.A02.A0W != null && super.A02.A0W.equals(anonymousClass93.A0J.get(i11))) {
                    i10 = i11;
                    break;
                }
                i11++;
            } else {
                break;
            }
        }
        this.A06 = i10;
        this.A0H = AnonymousClass76.A02(i3) == 128;
        this.A0G = AnonymousClass76.A04(i3) == 64;
        this.A09 = A00(i3, z);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A02(List<C4040lz> list, List<C4040lz> list2) {
        return ((C4040lz) Collections.max(list)).compareTo((C4040lz) Collections.max(list2));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static AbstractC2681Am<C4040lz> A03(int i, C4180oH c4180oH, AnonymousClass93 anonymousClass93, int[] iArr, boolean z, InterfaceC3880jB<C4214or> interfaceC3880jB) {
        C24571h c24571hA01 = AbstractC2681Am.A01();
        for (int i2 = 0; i2 < c4180oH.A01; i2++) {
            c24571hA01.A04(new C4040lz(i, c4180oH, i2, anonymousClass93, iArr[i2], z, interfaceC3880jB));
        }
        return c24571hA01.A05();
    }

    private int A00(int i, boolean z) {
        if (!AnonymousClass92.A0S(i, this.A0A.A0B)) {
            return 0;
        }
        if (!this.A0E && !this.A0A.A09) {
            return 0;
        }
        if (AnonymousClass92.A0S(i, false) && this.A0E && super.A02.A05 != -1 && !this.A0A.A0N && !this.A0A.A0O && (this.A0A.A04 || !z)) {
            return 2;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.oV != com.google.common.collect.Ordering<java.lang.Integer> */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C4040lz c4040lz) {
        AbstractC4193oV abstractC4193oVA06;
        AbstractC4193oV abstractC4193oVA062 = (this.A0E && this.A0F) ? AnonymousClass92.A09 : AnonymousClass92.A09.A06();
        AbstractC4045m4 abstractC4045m4A08 = AbstractC4045m4.A01().A09(this.A0F, c4040lz.A0F).A08(Integer.valueOf(this.A04), Integer.valueOf(c4040lz.A04), AbstractC4193oV.A03().A06()).A06(this.A05, c4040lz.A05).A06(this.A07, c4040lz.A07).A09(this.A0D, c4040lz.A0D).A09(this.A0C, c4040lz.A0C).A08(Integer.valueOf(this.A02), Integer.valueOf(c4040lz.A02), AbstractC4193oV.A03().A06()).A06(this.A03, c4040lz.A03).A09(this.A0E, c4040lz.A0E).A08(Integer.valueOf(this.A06), Integer.valueOf(c4040lz.A06), AbstractC4193oV.A03().A06());
        Integer numValueOf = Integer.valueOf(this.A00);
        Integer numValueOf2 = Integer.valueOf(c4040lz.A00);
        if (this.A0A.A0O) {
            abstractC4193oVA06 = AnonymousClass92.A09.A06();
        } else {
            abstractC4193oVA06 = AnonymousClass92.A0A;
        }
        AbstractC4045m4 abstractC4045m4A082 = abstractC4045m4A08.A08(numValueOf, numValueOf2, abstractC4193oVA06).A09(this.A0H, c4040lz.A0H).A09(this.A0G, c4040lz.A0G).A08(Integer.valueOf(this.A01), Integer.valueOf(c4040lz.A01), abstractC4193oVA062).A08(Integer.valueOf(this.A08), Integer.valueOf(c4040lz.A08), abstractC4193oVA062);
        Integer numValueOf3 = Integer.valueOf(this.A00);
        Integer numValueOf4 = Integer.valueOf(c4040lz.A00);
        if (!AbstractC25264a.A1E(this.A0B, c4040lz.A0B)) {
            abstractC4193oVA062 = AnonymousClass92.A0A;
        }
        return abstractC4045m4A082.A08(numValueOf3, numValueOf4, abstractC4193oVA062).A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    @Override // com.facebook.ads.redexgen.core.E5
    /* JADX INFO: renamed from: A04, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A09(C4040lz c4040lz) {
        if (this.A0A.A00) {
            if ((this.A0A.A02 || (super.A02.A0W != null && TextUtils.equals(super.A02.A0W, ((E5) c4040lz).A02.A0W))) && ((this.A0A.A03 || (super.A02.A0G != -1 && super.A02.A0G == ((E5) c4040lz).A02.A0G)) && (this.A0A.A01 || (this.A0H == c4040lz.A0H && this.A0G == c4040lz.A0G)))) {
                return true;
            }
        } else if (super.A02.A06 != -1) {
            int i = super.A02.A06;
            String[] strArr = A0I;
            if (strArr[5].charAt(5) == strArr[0].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0I;
            strArr2[5] = "4j0Ebeo7wJOJZxGoc5hIgJQJaA3nIP6d";
            strArr2[0] = "7JU6hRyIHJ6Xx4Pnq3EsCWmSiYve8JpD";
            if (i == ((E5) c4040lz).A02.A06) {
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.E5
    public final int A08() {
        return this.A09;
    }
}
