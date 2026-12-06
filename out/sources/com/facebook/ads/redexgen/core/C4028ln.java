package com.facebook.ads.redexgen.core;

import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ln, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4028ln extends E5<C4028ln> implements Comparable<C4028ln> {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A01(List<C4028ln> list, List<C4028ln> list2) {
        return list.get(0).compareTo(list2.get(0));
    }

    public C4028ln(int i, C4180oH c4180oH, int i2, AnonymousClass93 anonymousClass93, int i3, String str) {
        List<String> listA03;
        super(i, c4180oH, i2);
        int i4 = 0;
        this.A08 = AnonymousClass92.A0S(i3, false);
        int i5 = super.A02.A0H & (~((C4173oA) anonymousClass93).A00);
        this.A06 = (i5 & 1) != 0;
        this.A07 = (i5 & 2) != 0;
        int i6 = Integer.MAX_VALUE;
        int bestLanguageScore = 0;
        if (anonymousClass93.A0K.isEmpty()) {
            listA03 = MetaExoPlayerCustomizedCollections.A03("");
        } else {
            listA03 = anonymousClass93.A0K;
        }
        int bestLanguageIndex = 0;
        while (true) {
            if (bestLanguageIndex >= listA03.size()) {
                break;
            }
            int iA02 = AnonymousClass92.A02(super.A02, listA03.get(bestLanguageIndex), anonymousClass93.A0P);
            if (iA02 > 0) {
                i6 = bestLanguageIndex;
                bestLanguageScore = iA02;
                break;
            }
            bestLanguageIndex++;
        }
        this.A00 = i6;
        this.A01 = bestLanguageScore;
        this.A02 = AnonymousClass92.A00(super.A02.A0E, ((C4173oA) anonymousClass93).A0C);
        this.A05 = (super.A02.A0E & 1088) != 0;
        this.A03 = AnonymousClass92.A02(super.A02, str, AnonymousClass92.A0K(str) == null);
        boolean z = this.A01 > 0 || (anonymousClass93.A0K.isEmpty() && this.A02 > 0) || this.A06 || (this.A07 && this.A03 > 0);
        if (AnonymousClass92.A0S(i3, anonymousClass93.A0B) && z) {
            i4 = 1;
        }
        this.A04 = i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C4028ln c4028ln) {
        AbstractC4045m4 abstractC4045m4A06 = AbstractC4045m4.A01().A09(this.A08, c4028ln.A08).A08(Integer.valueOf(this.A00), Integer.valueOf(c4028ln.A00), AbstractC4193oV.A03().A06()).A06(this.A01, c4028ln.A01).A06(this.A02, c4028ln.A02).A09(this.A06, c4028ln.A06).A08(Boolean.valueOf(this.A07), Boolean.valueOf(c4028ln.A07), this.A01 == 0 ? AbstractC4193oV.A03() : AbstractC4193oV.A03().A06()).A06(this.A03, c4028ln.A03);
        if (this.A02 == 0) {
            abstractC4045m4A06 = abstractC4045m4A06.A0A(this.A05, c4028ln.A05);
        }
        return abstractC4045m4A06.A05();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.1h != com.google.common.collect.ImmutableList$Builder<com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$TextTrackInfo> */
    public static AbstractC2681Am<C4028ln> A02(int i, C4180oH c4180oH, AnonymousClass93 anonymousClass93, int[] iArr, String str) {
        C24571h c24571hA01 = AbstractC2681Am.A01();
        for (int i2 = 0; i2 < c4180oH.A01; i2++) {
            c24571hA01.A04(new C4028ln(i, c4180oH, i2, anonymousClass93, iArr[i2], str));
        }
        return c24571hA01.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.E5
    /* JADX INFO: renamed from: A03, reason: merged with bridge method [inline-methods] */
    public final boolean A09(C4028ln c4028ln) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.E5
    public final int A08() {
        return this.A04;
    }
}
