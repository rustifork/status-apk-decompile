package com.facebook.ads.redexgen.core;

import android.graphics.Rect;
import androidx.core.util.Preconditions;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.io.encoding.Base64;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1H, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1H implements A6 {
    public static byte[] A09;
    public static String[] A0A = {"5g", "bfnfjiUri9kvxuLEKnZU3kJc1ieY23zz", "NIX", "B1MUzprhDDigVQ4p3NlPN3VyWdkPEAJB", "UzK", "rOCmuOM4l5uJjn2akKGm2JxYL79BUlOr", "kAulvLpzcmVynuK8kNGYEaaJbNqcwElD", "7ScKsdjGN77oK2tO1d"};
    public static final String A0B;
    public long A00;
    public InterfaceC4258pr A01;
    public final InterfaceC4257pq A02;
    public final C4250pi A03;
    public final C4250pi A04;
    public final List<Rect> A05;
    public final Map<String, C4249ph> A06;
    public final boolean A07;
    public final boolean A08;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0A;
            if (strArr[3].charAt(2) == strArr[1].charAt(2)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[5] = "GBjOApmdB9meVYu3h8dWYwSrfWPE5QmB";
            strArr2[6] = "rSzbUr5mB5cqWCHa6t40U5C3uIAdU8ry";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 73);
            i4++;
        }
    }

    public static void A03() {
        A09 = new byte[]{Ascii.DC4, 40, 41, 51, 96, 54, 41, 37, 55, 48, 47, 41, 46, 52, 96, 40, 33, 51, 96, 46, 47, 52, 96, 34, 37, 37, 46, 96, 45, 37, 33, 51, 53, 50, 37, 36, 96, 47, 50, 96, 41, 51, 96, 33, 96, 39, 50, 47, 53, 48, 96, 55, 40, 41, 35, 40, 96, 55, 41, 44, 44, 96, 46, 37, 54, 37, 50, 96, 50, 37, 52, 53, 50, 46, 96, 33, 96, 45, 37, 33, 51, 53, 50, 37, 45, 37, 46, 52, 96, 51, 41, 46, 35, 37, 96, 41, 52, 103, 51, 96, 45, 33, 36, 37, 96, 53, 48, 96, 47, 38, 96, 51, 53, 34, 54, 41, 37, 55, 51, 96, 52, 40, 33, 52, 96, 35, 47, 53, 44, 36, 96, 34, 37, 96, 47, 38, 38, 51, 35, 50, 37, 37, 46, Ascii.DLE, Ascii.ESC, 9, 45, Ascii.GS, Ascii.US, Ascii.DLE, Base64.padSymbol, 38, 63, 63, 115, 37, 58, 54, 36, 115, 35, 33, 60, 35, 54, 33, 39, 42, 115, 53, 60, 33, 115, 33, 54, 62, 60, 37, 54, 55, 115, 58, 39, 54, 62, 115, Ascii.RS, 2, Ascii.VT, Ascii.EM, 63, 8, Ascii.GS, 2, Ascii.US, Ascii.EM};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.A6
    public final void A6H(List<C4261pu<?, ?>> list) {
        if (list != null && !list.isEmpty()) {
            A06(list);
        }
        A05(this.A04);
        A04(this.A04);
        A05(this.A03);
        A04(this.A03);
        if (0 != 0) {
            new C4247pf(toString(), this, this.A05, this.A04.A00(), this.A03.A00());
            throw new NullPointerException(A02(143, 7, 55));
        }
    }

    static {
        A03();
        A0B = C1H.class.getSimpleName();
    }

    public C1H(InterfaceC4257pq interfaceC4257pq) {
        this(interfaceC4257pq, false, false);
    }

    public C1H(InterfaceC4257pq interfaceC4257pq, boolean z, boolean z2) {
        this.A06 = new HashMap();
        this.A04 = new C4250pi();
        this.A03 = new C4250pi();
        this.A05 = new ArrayList(1);
        this.A02 = interfaceC4257pq;
        this.A08 = z;
        this.A07 = z2;
    }

    public static Rect A00(C4249ph c4249ph) {
        if (c4249ph == null || c4249ph.A02.top == Integer.MIN_VALUE || c4249ph.A02.left == Integer.MIN_VALUE || c4249ph.A02.right == Integer.MIN_VALUE || c4249ph.A02.bottom == Integer.MIN_VALUE) {
            throw new IllegalStateException(A02(0, 143, 9));
        }
        return c4249ph.A02;
    }

    private C4249ph A01(C4261pu c4261pu, Rect rect, Rect rect2) {
        C4249ph c4249phA03 = this.A06.get(c4261pu.A02);
        if (this.A04.A06(c4261pu)) {
            if (c4249phA03 != null) {
                c4249phA03.A01 = EnumC4253pl.A04;
            } else {
                c4249phA03 = C4249ph.A03(this.A00);
                this.A06.put(c4261pu.A02, c4249phA03);
            }
        }
        C4249ph viewProperties = (C4249ph) Preconditions.checkNotNull(c4249phA03);
        viewProperties.A02.set(rect2);
        c4249phA03.A03.add(new Rect(rect));
        return c4249phA03;
    }

    private void A04(C4250pi c4250pi) {
        for (C4261pu c4261pu : c4250pi.A01()) {
            C4249ph c4249ph = this.A06.get(c4261pu.A02);
            if (c4249ph == null) {
                if (0 != 0) {
                    String str = A02(150, 36, 26) + c4261pu.A02;
                    throw new NullPointerException(A02(186, 10, 36));
                }
            } else {
                c4249ph.A01 = EnumC4253pl.A03;
                c4249ph.A03.clear();
                if (A07(c4261pu)) {
                    c4261pu.A03(this);
                }
                if (this.A08) {
                    this.A06.remove(c4249ph);
                }
            }
        }
    }

    private void A05(C4250pi c4250pi) {
        for (C4261pu visible : c4250pi.A00()) {
            if (A07(visible)) {
                visible.A03(this);
            }
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<?, ?> */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0004 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A06(List<C4261pu<?, ?>> list) {
        for (C4261pu<?, ?> c4261pu : list) {
            if (this.A06.get(c4261pu.A02) != null) {
                boolean z = c4261pu.A04;
                if (A0A[0].length() != 2) {
                    throw new RuntimeException();
                }
                A0A[7] = "nPwsVC";
                if (z) {
                    EnumC4253pl enumC4253pl = c4261pu.A01;
                    String[] strArr = A0A;
                    if (strArr[5].length() != strArr[6].length()) {
                        A0A[0] = "zj";
                        if (enumC4253pl != null) {
                            if (c4261pu.A01 == EnumC4253pl.A03) {
                                c4261pu.A03(this);
                            }
                        }
                    } else {
                        String[] strArr2 = A0A;
                        strArr2[4] = "4Gl";
                        strArr2[2] = "t26";
                        if (enumC4253pl != null) {
                            if (c4261pu.A01 == EnumC4253pl.A03) {
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<?, ?> */
    public static boolean A07(C4261pu<?, ?> c4261pu) {
        if (c4261pu.A04) {
            EnumC4262pv enumC4262pv = c4261pu.A00;
            EnumC4262pv enumC4262pv2 = EnumC4262pv.A04;
            String[] strArr = A0A;
            if (strArr[5].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            A0A[7] = "iICfc1p4CYNR1vFaz";
            if (enumC4262pv == enumC4262pv2) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a1  */
    @Override // com.facebook.ads.redexgen.core.A6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A3y(C4261pu c4261pu, Rect rect, Rect rect2, boolean z) {
        A01(c4261pu, rect, rect2);
        C4261pu c4261pu2 = c4261pu.A05;
        C4261pu parentViewpointData = C4261pu.A0B;
        if (c4261pu2 == parentViewpointData || c4261pu2 == null) {
            return;
        }
        boolean zA06 = this.A03.A06(c4261pu2);
        C4249ph c4249phA03 = this.A06.get(c4261pu2.A02);
        if (zA06) {
            if (c4249phA03 == null) {
                c4249phA03 = C4249ph.A03(this.A00);
                c4249phA03.A02.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
                this.A06.put(c4261pu2.A02, c4249phA03);
            } else {
                c4249phA03.A03.clear();
                if (this.A07) {
                    boolean zA04 = c4261pu2.A04();
                    if (A0A[0].length() != 2) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A0A;
                    strArr[5] = "H54AceamXdthsYm78mtSydojeY2Fx6Sn";
                    strArr[6] = "PVfiJKIqQ6L9JP1UYx1CLIU2NiQOo1Yq";
                    if (zA04) {
                        EnumC4253pl enumC4253pl = EnumC4253pl.A04;
                        if (A0A[7].length() == 26) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0A;
                        strArr2[5] = "tsuWg7tiHeCbTZ79GKvfVJLQxaexBCGH";
                        strArr2[6] = "f1Y9d3aTAam6AIKjxx39fqUFlMtOCeIE";
                        c4249phA03.A01 = enumC4253pl;
                    }
                }
            }
            if (z) {
                c4249phA03.A02.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
            }
        } else if (z && c4249phA03 != null) {
            c4249phA03.A02.set(Math.min(rect2.left, c4249phA03.A02.left), Math.min(rect2.top, c4249phA03.A02.top), Math.max(rect2.right, c4249phA03.A02.right), Math.max(rect2.bottom, c4249phA03.A02.bottom));
        }
        Preconditions.checkNotNull(c4249phA03);
        ((List) Preconditions.checkNotNull(c4249phA03.A03)).add(new Rect(rect));
    }

    @Override // com.facebook.ads.redexgen.core.A6
    public final void A4Z(long j, List<Rect> list) {
        this.A00 = j;
        this.A05.clear();
        Iterator<Rect> it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A0A;
            if (strArr[3].charAt(2) == strArr[1].charAt(2)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[4] = "xWg";
            strArr2[2] = "l5f";
            if (zHasNext) {
                this.A05.add(new Rect(it.next()));
            } else {
                Iterator it2 = this.A04.A01().iterator();
                while (true) {
                    boolean zHasNext2 = it2.hasNext();
                    if (A0A[0].length() == 2) {
                        String[] strArr3 = A0A;
                        strArr3[3] = "KXc0LwnJCEJYYpq44EYPYXvj71LHxLBt";
                        strArr3[1] = "SZ9db6jeJg1WeryC8zmRUBHGUrGxU8hd";
                        if (!zHasNext2) {
                            break;
                        }
                        this.A06.remove(((C4261pu) it2.next()).A02);
                    } else {
                        if (!zHasNext2) {
                            break;
                        }
                        this.A06.remove(((C4261pu) it2.next()).A02);
                    }
                }
                Collection<C4261pu> collectionA01 = this.A03.A01();
                if (A0A[0].length() != 2) {
                    throw new RuntimeException();
                }
                A0A[0] = "Au";
                for (C4261pu viewpointData : collectionA01) {
                    this.A06.remove(viewpointData.A02);
                }
                Iterator<C4249ph> it3 = this.A06.values().iterator();
                while (it3.hasNext()) {
                    it3.next().A03.clear();
                }
                this.A04.A04();
                this.A03.A04();
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4252pk
    public final void A85(C4261pu c4261pu, Rect rect) {
        rect.setEmpty();
        Iterator it = ((C4249ph) Preconditions.checkNotNull(this.A06.get(c4261pu.A02))).A03.iterator();
        while (it.hasNext()) {
            rect.union((Rect) it.next());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4252pk
    public final EnumC4253pl A9M(C4261pu c4261pu) {
        EnumC4253pl enumC4253pl = ((C4249ph) Preconditions.checkNotNull(this.A06.get(c4261pu.A02))).A01;
        if (c4261pu.A04) {
            if (c4261pu.A00 == EnumC4262pv.A04) {
                EnumC4253pl viewState = EnumC4253pl.A03;
                return viewState;
            }
            EnumC4253pl viewState2 = EnumC4253pl.A04;
            if (enumC4253pl == viewState2 && !c4261pu.A04()) {
                EnumC4253pl viewState3 = EnumC4253pl.A02;
                return viewState3;
            }
        }
        return enumC4253pl;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4252pk
    public final void A9O(Rect rect) {
        rect.setEmpty();
        Iterator<Rect> it = this.A05.iterator();
        while (it.hasNext()) {
            rect.union(it.next());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4252pk
    public final float A9P(C4261pu c4261pu) {
        C4249ph c4249ph = this.A06.get(c4261pu.A02);
        if (c4249ph != null) {
            Rect rectA00 = A00(c4249ph);
            int iHeight = rectA00.height() * rectA00.width();
            int totalVisibleArea = 0;
            for (Rect rect : c4249ph.A03) {
                totalVisibleArea += rect.height() * rect.width();
            }
            return totalVisibleArea / iHeight;
        }
        return 0.0f;
    }

    @Override // com.facebook.ads.redexgen.core.A6
    public final void AJA(InterfaceC4258pr interfaceC4258pr) {
        this.A01 = interfaceC4258pr;
    }
}
