package com.facebook.ads.redexgen.core;

import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RunnableC3077Pz implements Runnable {
    public static Comparator<C3076Py> A04;
    public static byte[] A05;
    public static String[] A06 = {"ZWObiMwNkhaZGfEgqHenCxQvRQCezgXM", "iKaB5ntiNbaiz6tgW", "JplxjEE1IYbCInXXNCkbxZV0", "UEoPOy6vCmPnpiXEMXmcZKvRtDoHf0nN", "JvUlYJe7lgtJoJN1gtwvhyIs", "RcG3r4ysor4dcgCWVGn8CFYsdgQ7jZkt", "cxmAjzJ", "EyohaYHYoMvb6y9gFGiucolIeU60NsdM"};
    public static final ThreadLocal<RunnableC3077Pz> A07;
    public long A00;
    public long A01;
    public ArrayList<C25846g> A02 = new ArrayList<>();
    public ArrayList<C3076Py> A03 = new ArrayList<>();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 104);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{105, 109, Ascii.ESC, 117, 94, 72, 79, 94, 95, Ascii.ESC, 107, 73, 94, 93, 94, 79, 88, 83, 100, 96, Ascii.SYN, 102, 68, 83, 80, 83, 66, 85, 94};
    }

    static {
        A03();
        A07 = new ThreadLocal<>();
        A04 = new C3075Px();
    }

    private AbstractC3084Qg A00(C25846g c25846g, int i, long j) {
        if (A08(c25846g, i)) {
            return null;
        }
        QW qw = c25846g.A0r;
        try {
            c25846g.A1M();
            AbstractC3084Qg abstractC3084QgA0I = qw.A0I(i, false, j);
            if (abstractC3084QgA0I != null) {
                if (abstractC3084QgA0I.A0e() && !abstractC3084QgA0I.A0f()) {
                    qw.A0T(abstractC3084QgA0I.A0H);
                } else {
                    qw.A0Z(abstractC3084QgA0I, false);
                }
            }
            return abstractC3084QgA0I;
        } finally {
            c25846g.A1o(false);
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:16:0x0054 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A02() {
        C3076Py c3076Py;
        int size = this.A02.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            C25846g c25846g = this.A02.get(i2);
            int viewCount = c25846g.getWindowVisibility();
            if (viewCount == 0) {
                c25846g.A02.A04(c25846g, false);
                int viewCount2 = c25846g.A02.A00;
                i += viewCount2;
            }
        }
        this.A03.ensureCapacity(i);
        int j = 0;
        for (int i3 = 0; i3 < size; i3++) {
            C25846g c25846g2 = this.A02.get(i3);
            int viewCount3 = c25846g2.getWindowVisibility();
            if (viewCount3 == 0) {
                C3718gJ c3718gJ = c25846g2.A02;
                int viewCount4 = c3718gJ.A01;
                int i4 = Math.abs(viewCount4);
                int viewCount5 = c3718gJ.A02;
                int i5 = i4 + Math.abs(viewCount5);
                for (int i6 = 0; i6 < viewCount * 2; i6 += 2) {
                    int viewCount6 = this.A03.size();
                    if (j >= viewCount6) {
                        c3076Py = new C3076Py();
                        this.A03.add(c3076Py);
                    } else {
                        c3076Py = this.A03.get(j);
                    }
                    int totalTaskCount = i6 + 1;
                    int totalTaskIndex = c3718gJ.A03[totalTaskCount];
                    c3076Py.A04 = totalTaskIndex <= i5;
                    c3076Py.A02 = i5;
                    c3076Py.A00 = totalTaskIndex;
                    c3076Py.A03 = c25846g2;
                    int totalTaskCount2 = c3718gJ.A03[i6];
                    c3076Py.A01 = totalTaskCount2;
                    j++;
                }
            }
        }
        Collections.sort(this.A03, A04);
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x0007 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A04(long j) {
        for (int i = 0; i < i; i++) {
            C3076Py c3076Py = this.A03.get(i);
            if (A06[7].charAt(15) != 'g') {
                throw new RuntimeException();
            }
            A06[6] = "gpZ2KV2";
            C3076Py c3076Py2 = c3076Py;
            if (c3076Py2.A03 == null) {
                return;
            }
            A06(c3076Py2, j);
            c3076Py2.A00();
        }
    }

    private final void A05(long j) {
        A02();
        A04(j);
    }

    private void A06(C3076Py c3076Py, long j) {
        AbstractC3084Qg abstractC3084QgA00 = A00(c3076Py.A03, c3076Py.A01, c3076Py.A04 ? Long.MAX_VALUE : j);
        if (abstractC3084QgA00 != null && abstractC3084QgA00.A09 != null && abstractC3084QgA00.A0e() && !abstractC3084QgA00.A0f()) {
            C25846g c25846g = abstractC3084QgA00.A09.get();
            if (A06[3].charAt(4) != 'O') {
                throw new RuntimeException();
            }
            String[] strArr = A06;
            strArr[0] = "y01bdO2VJYUoPT1JEr7HCeGbjhjinZRt";
            strArr[5] = "ogbTL45N3M3fzw26YptkCantwmvhDLLM";
            A07(c25846g, j);
        }
    }

    private void A07(C25846g c25846g, long j) {
        if (c25846g == null) {
            return;
        }
        if (c25846g.A0C && c25846g.A01.A06() != 0) {
            c25846g.A1P();
        }
        C3718gJ c3718gJ = c25846g.A02;
        c3718gJ.A04(c25846g, true);
        if (c3718gJ.A00 != 0) {
            try {
                OQ.A01(A01(0, 18, 83));
                c25846g.A0s.A05(c25846g.A04);
                for (int i = 0; i < c3718gJ.A00 * 2; i += 2) {
                    A00(c25846g, c3718gJ.A03[i], j);
                }
            } finally {
                OQ.A00();
            }
        }
    }

    public static boolean A08(C25846g c25846g, int i) {
        int iA06 = c25846g.A01.A06();
        for (int i2 = 0; i2 < iA06; i2++) {
            AbstractC3084Qg abstractC3084QgA0F = C25846g.A0F(c25846g.A01.A0A(i2));
            int childCount = abstractC3084QgA0F.A03;
            if (childCount == i && !abstractC3084QgA0F.A0f()) {
                return true;
            }
        }
        return false;
    }

    public final void A09(C25846g c25846g) {
        this.A02.add(c25846g);
    }

    public final void A0A(C25846g c25846g) {
        this.A02.remove(c25846g);
    }

    public final void A0B(C25846g c25846g, int i, int i2) {
        if (c25846g.isAttachedToWindow()) {
            long j = this.A01;
            String[] strArr = A06;
            if (strArr[0].charAt(20) != strArr[5].charAt(20)) {
                throw new RuntimeException();
            }
            A06[6] = "T8Y6UBY";
            if (j == 0) {
                this.A01 = c25846g.getNanoTime();
                c25846g.post(this);
            }
        }
        c25846g.A02.A03(i, i2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            OQ.A01(A01(18, 11, 94));
            if (this.A02.isEmpty()) {
                this.A01 = 0L;
                if (A06[6].length() != 7) {
                    throw new RuntimeException();
                }
                A06[7] = "jOxF3Mzmcdx8L8GgZmI4I6pGAsyGGZV3";
                OQ.A00();
                return;
            }
            int size = this.A02.size();
            long jMax = 0;
            for (int i = 0; i < size; i++) {
                C25846g c25846g = this.A02.get(i);
                if (c25846g.getWindowVisibility() == 0) {
                    jMax = Math.max(c25846g.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                return;
            }
            A05(TimeUnit.MILLISECONDS.toNanos(jMax) + this.A00);
        } finally {
            this.A01 = 0L;
            OQ.A00();
        }
    }
}
