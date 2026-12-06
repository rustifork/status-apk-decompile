package com.facebook.ads.redexgen.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.94, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AnonymousClass94 implements InterfaceC4024lj {
    public int A00;

    @MetaExoPlayerCustomization(type = {"MERGED"}, value = "https://github.com/androidx/media/pull/1742")
    public boolean A01;
    public final int A02;
    public final long[] A03;
    public final C4214or[] A04;
    public final int A05;
    public final C4180oH A06;
    public final int[] A07;

    /* JADX WARN: Incorrect condition in loop: B:12:0x0044 */
    /* JADX WARN: Incorrect condition in loop: B:7:0x0020 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AnonymousClass94(C4180oH c4180oH, int[] iArr, int i) {
        C3M.A08(iArr.length > 0);
        this.A02 = i;
        this.A06 = (C4180oH) C3M.A01(c4180oH);
        this.A05 = iArr.length;
        this.A04 = new C4214or[this.A05];
        for (int i2 = 0; i2 < i; i2++) {
            C4214or[] c4214orArr = this.A04;
            int i3 = iArr[i2];
            c4214orArr[i2] = c4180oH.A08(i3);
        }
        Arrays.sort(this.A04, new Comparator() { // from class: com.facebook.ads.redexgen.X.Dt
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AnonymousClass94.A07((C4214or) obj, (C4214or) obj2);
            }
        });
        this.A07 = new int[this.A05];
        for (int i4 = 0; i4 < i; i4++) {
            int[] iArr2 = this.A07;
            int i5 = c4180oH.A07(this.A04[i4]);
            iArr2[i4] = i5;
        }
        int i6 = this.A05;
        this.A03 = new long[i6];
        this.A01 = false;
    }

    public static /* synthetic */ int A07(C4214or c4214or, C4214or c4214or2) {
        return c4214or2.A05 - c4214or.A05;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4024lj
    public void A5p() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4024lj
    public void A6C() {
    }

    @Override // com.facebook.ads.redexgen.core.EE
    public final C4214or A83(int i) {
        return this.A04[i];
    }

    @Override // com.facebook.ads.redexgen.core.EE
    public final int A89(int i) {
        return this.A07[i];
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4024lj
    public final C4214or A8u() {
        return this.A04[A8v()];
    }

    @Override // com.facebook.ads.redexgen.core.EE
    public final C4180oH A9D() {
        return this.A06;
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x0003 */
    @Override // com.facebook.ads.redexgen.core.EE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A9y(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.A07[i2];
            if (i3 == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4024lj
    public void AEc(float f) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AnonymousClass94 anonymousClass94 = (AnonymousClass94) obj;
        return this.A06 == anonymousClass94.A06 && Arrays.equals(this.A07, anonymousClass94.A07);
    }

    public final int hashCode() {
        if (this.A00 == 0) {
            this.A00 = (System.identityHashCode(this.A06) * 31) + Arrays.hashCode(this.A07);
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.EE
    public final int length() {
        return this.A07.length;
    }
}
