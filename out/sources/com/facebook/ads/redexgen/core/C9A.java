package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.os.Handler;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9A, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9A implements InterfaceC4062mM, GY, InterfaceC2776Eg<C4060mK>, InterfaceC2780Ek, InterfaceC2731Cn {
    public static byte[] A0e;
    public static String[] A0f = {"o2fAJH6DTExx5HfWJCXs", "", "TsjJo55j6Kq128TfeQrvBtnORCvXohBg", "QpymssT", "p1Azi7mByqrjPk9ZTQVOCdIp8WANOiZ", "P8K3es9juVbjT7QsA9zjw4fZ7CWDxkC3", "f2TCNbDOQ", "8xae32DDfRwM"};
    public static final C4214or A0g;
    public static final Map<String, String> A0h;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public InterfaceC4063mN A06;
    public C2726Ci A07;
    public InterfaceC2844Gw A08;
    public IcyHeaders A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public C2725Ch[] A0K;
    public C4054mE[] A0L;
    public final long A0M;
    public final Uri A0N;
    public final Handler A0O;
    public final C3W A0P;
    public final InterfaceC4149nl A0Q;
    public final C9P A0R;
    public final C9U A0S;
    public final CW A0T;
    public final InterfaceC2719Cb A0U;
    public final InterfaceC2724Cg A0V;
    public final EO A0W;
    public final InterfaceC2773Ed A0X;
    public final C4017lc A0Y;
    public final Runnable A0Z;
    public final Runnable A0a;
    public final String A0b;
    public final boolean A0c;

    @MetaExoPlayerCustomization(type = {"NEW_CLASS_ARG"})
    public final boolean A0d;

    public static String A0B(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0e, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 68);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0I() {
        A0e = new byte[]{-76, -81, -55, -33, -109, -77, -53, -38, -57, -86, -57, -38, -57, -29, 6, -8, -5, -4, 9, -47, -25, 9, 6, -2, 9, -4, 10, 10, 0, Ascii.CR, -4, -28, -4, -5, 0, -8, -25, -4, 9, 0, 6, -5, -62, -27, -41, -38, -33, -28, -35, -106, -36, -33, -28, -33, -23, -34, -37, -38, -106, -40, -37, -36, -27, -24, -37, -106, -26, -24, -37, -26, -41, -24, -41, -22, -33, -27, -28, -106, -33, -23, -106, -39, -27, -29, -26, -30, -37, -22, -37, -92, -49, -14, -28, -25, -20, -15, -22, -93, -23, -20, -15, -20, -10, -21, -24, -25, -93, -27, -24, -23, -14, -11, -24, -93, -13, -11, -24, -13, -28, -11, -28, -9, -20, -14, -15, -93, -20, -10, -93, -26, -14, -16, -13, -17, -24, -9, -24, -79, -93, -40, -43, -52, -67, -93, -12, 3, 3, -1, -4, -10, -12, 7, -4, 2, 1, -62, Ascii.VT, -64, -4, -10, Ascii.FF, -6, -12, 10, 47, 54, 45, 45};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long AIP(InterfaceC4024lj[] interfaceC4024ljArr, boolean[] zArr, InterfaceC2735Cr[] interfaceC2735CrArr, boolean[] zArr2, long j) {
        long jAIO = j;
        A0E();
        C4051mA c4051mA = this.A07.A00;
        boolean[] zArr3 = this.A07.A01;
        int i = this.A01;
        int i2 = 0;
        while (true) {
            int i3 = 0;
            if (i2 >= interfaceC4024ljArr.length) {
                boolean z = !this.A0J ? jAIO == 0 : i != 0;
                for (int i4 = 0; i4 < interfaceC4024ljArr.length; i4++) {
                    InterfaceC2735Cr interfaceC2735Cr = interfaceC2735CrArr[i4];
                    if (A0f[0].length() == 20) {
                        String[] strArr = A0f;
                        strArr[6] = "NEStfGRt7";
                        strArr[7] = "7J9sRP18njyY";
                        if (interfaceC2735Cr == null && interfaceC4024ljArr[i4] != null) {
                            InterfaceC4024lj interfaceC4024lj = interfaceC4024ljArr[i4];
                            C3M.A08(interfaceC4024lj.length() == 1);
                            C3M.A08(interfaceC4024lj.A89(0) == 0);
                            int iA04 = c4051mA.A04(interfaceC4024lj.A9D());
                            C3M.A08(!zArr3[iA04]);
                            this.A01++;
                            zArr3[iA04] = true;
                            interfaceC2735CrArr[i4] = new C4059mJ(this, iA04);
                            zArr2[i4] = true;
                            if (!z) {
                                C4054mE c4054mE = this.A0L[iA04];
                                z = (c4054mE.A0f(jAIO, true) || c4054mE.A0O() == 0) ? false : true;
                            }
                        }
                    }
                }
                if (this.A01 == 0) {
                    this.A0F = false;
                    this.A0E = false;
                    if (this.A0Y.A0E()) {
                        C4054mE[] c4054mEArr = this.A0L;
                        int length = c4054mEArr.length;
                        while (i3 < length) {
                            c4054mEArr[i3].A0V();
                            i3++;
                        }
                        this.A0Y.A09();
                    } else {
                        C4054mE[] c4054mEArr2 = this.A0L;
                        int length2 = c4054mEArr2.length;
                        while (i3 < length2) {
                            c4054mEArr2[i3].A0Z();
                            i3++;
                        }
                    }
                } else if (z) {
                    jAIO = AIO(jAIO, false);
                    for (int i5 = 0; i5 < interfaceC2735CrArr.length; i5++) {
                        if (interfaceC2735CrArr[i5] != null) {
                            zArr2[i5] = true;
                        }
                    }
                }
                this.A0J = true;
                return jAIO;
            }
            if (interfaceC2735CrArr[i2] != null) {
                if (interfaceC4024ljArr[i2] != null) {
                    boolean z2 = zArr[i2];
                    String[] strArr2 = A0f;
                    if (strArr2[2].charAt(7) != strArr2[5].charAt(7)) {
                        break;
                    }
                    A0f[0] = "eW7kSByjGiBvUls6sdXN";
                    if (!z2) {
                        int i6 = ((C4059mJ) interfaceC2735CrArr[i2]).A00;
                        C3M.A08(zArr3[i6]);
                        this.A01--;
                        zArr3[i6] = false;
                        interfaceC2735CrArr[i2] = null;
                    }
                }
            }
            i2++;
        }
        throw new RuntimeException();
    }

    static {
        A0I();
        A0h = A0D();
        A0g = new C2D().A0y(A0B(161, 3, 77)).A11(A0B(144, 17, 79)).A14();
    }

    public C9A(Uri uri, InterfaceC4149nl interfaceC4149nl, InterfaceC2719Cb interfaceC2719Cb, C9U c9u, C9P c9p, InterfaceC2773Ed interfaceC2773Ed, CW cw, InterfaceC2724Cg interfaceC2724Cg, EO eo, String str, int i, InterfaceExecutorC2795Ez interfaceExecutorC2795Ez) {
        C4017lc c4017lc;
        this.A0N = uri;
        this.A0Q = interfaceC4149nl;
        this.A0S = c9u;
        this.A0R = c9p;
        this.A0X = interfaceC2773Ed;
        this.A0T = cw;
        this.A0V = interfaceC2724Cg;
        this.A0W = eo;
        this.A0b = str;
        this.A0M = i;
        if (interfaceExecutorC2795Ez != null) {
            c4017lc = new C4017lc(interfaceExecutorC2795Ez);
        } else {
            c4017lc = new C4017lc(A0B(13, 29, 83));
        }
        this.A0Y = c4017lc;
        this.A0U = interfaceC2719Cb;
        this.A0P = new C3W();
        this.A0Z = new Runnable() { // from class: com.facebook.ads.redexgen.X.Ce
            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0F();
            }
        };
        this.A0a = new Runnable() { // from class: com.facebook.ads.redexgen.X.Cf
            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0b();
            }
        };
        this.A0O = AbstractC25264a.A0Y();
        this.A0K = new C2725Ch[0];
        this.A0L = new C4054mE[0];
        this.A05 = -9223372036854775807L;
        this.A03 = -9223372036854775807L;
        this.A00 = 1;
        this.A0d = MetaExoPlayerUpgradeConfig.A03(EnumC3813i2.A0d) || MetaExoPlayerUpgradeConfig.A03(EnumC3813i2.A0e) || MetaExoPlayerUpgradeConfig.A03(EnumC3813i2.A1f);
        this.A0c = MetaExoPlayerUpgradeConfig.A03(EnumC3813i2.A0g);
    }

    private int A00() {
        int i = 0;
        for (C4054mE c4054mE : this.A0L) {
            int extractedSamplesCount = c4054mE.A0P();
            i += extractedSamplesCount;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A03(boolean z) {
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.A0L.length; i++) {
            if (!z) {
                Object objA01 = C3M.A01(this.A07);
                String[] strArr = A0f;
                if (strArr[6].length() == strArr[7].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0f;
                strArr2[6] = "FDopTuaFs";
                strArr2[7] = "ze95XzERDUjm";
                if (((C2726Ci) objA01).A01[i]) {
                    jMax = Math.max(jMax, this.A0L[i].A0T());
                }
            }
        }
        return jMax;
    }

    private C4054mE A06(C2725Ch c2725Ch) {
        int length = this.A0L.length;
        for (int i = 0; i < length; i++) {
            if (c2725Ch.equals(this.A0K[i])) {
                return this.A0L[i];
            }
        }
        C4054mE c4054mEA0B = C4054mE.A0B(this.A0W, this.A0S, this.A0R);
        c4054mEA0B.A0d(this);
        int trackCount = length + 1;
        C2725Ch[] c2725ChArr = (C2725Ch[]) Arrays.copyOf(this.A0K, trackCount);
        c2725ChArr[length] = c2725Ch;
        this.A0K = (C2725Ch[]) AbstractC25264a.A1H(c2725ChArr);
        int trackCount2 = length + 1;
        C4054mE[] c4054mEArr = (C4054mE[]) Arrays.copyOf(this.A0L, trackCount2);
        c4054mEArr[length] = c4054mEA0B;
        this.A0L = (C4054mE[]) AbstractC25264a.A1H(c4054mEArr);
        return c4054mEA0B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC2776Eg
    /* JADX INFO: renamed from: A07, reason: merged with bridge method [inline-methods] */
    public final C2777Eh AE0(C4060mK c4060mK, long j, long j2, IOException iOException, int i) {
        C2777Eh c2777EhA01;
        C26449b c26449b = c4060mK.A08;
        CE ce = new CE(c4060mK.A05, c4060mK.A01, c26449b.A01(), c26449b.A02(), j, j2, c26449b.A00());
        long jA8m = this.A0X.A8m(new C2772Ec(ce, new CG(1, -1, null, 0, null, AbstractC25264a.A0P(c4060mK.A00), AbstractC25264a.A0P(this.A03)), iOException, i));
        if (jA8m == -9223372036854775807L) {
            c2777EhA01 = C4017lc.A06;
        } else {
            int iA00 = A00();
            boolean z = iA00 > this.A02;
            if (A0U(c4060mK, iA00)) {
                c2777EhA01 = C4017lc.A01(z, jA8m);
            } else {
                c2777EhA01 = C4017lc.A05;
            }
        }
        this.A0T.A07(ce, 1, -1, null, 0, null, c4060mK.A00, this.A03, iOException, !c2777EhA01.A02());
        return c2777EhA01;
    }

    public static Map<String, String> A0D() {
        HashMap map = new HashMap();
        map.put(A0B(1, 12, 34), A0B(0, 1, 63));
        Map<String, String> headers = Collections.unmodifiableMap(map);
        return headers;
    }

    @EnsuresNonNull({"trackState", "seekMap"})
    private void A0E() {
        C3M.A08(this.A0G);
        C3M.A01(this.A07);
        C3M.A01(this.A08);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0F() {
        Metadata metadataA05;
        if (this.A0H || this.A0G) {
            return;
        }
        boolean z = this.A0I;
        String[] strArr = A0f;
        if (strArr[1].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0f;
        strArr2[2] = "grMxxjGjFdBhxw9MDZtvFg4OZy35nlzN";
        strArr2[5] = "E38rNlujzeckGRbn7d7aukKxtTtuF9Uw";
        if (!z || this.A08 == null) {
            return;
        }
        for (C4054mE c4054mE : this.A0L) {
            if (c4054mE.A0U() == null) {
                return;
            }
        }
        this.A0P.A02();
        int length = this.A0L.length;
        C4180oH[] c4180oHArr = new C4180oH[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            C4214or c4214orA14 = (C4214or) C3M.A01(this.A0L[i].A0U());
            String str = c4214orA14.A0W;
            boolean zA0C = AbstractC24812h.A0C(str);
            boolean z2 = zA0C || AbstractC24812h.A0F(str);
            zArr[i] = z2;
            this.A0A |= z2;
            IcyHeaders icyHeaders = this.A09;
            if (icyHeaders != null) {
                if (zA0C || this.A0K[i].A01) {
                    Metadata metadata = c4214orA14.A0P;
                    if (metadata == null) {
                        metadataA05 = new Metadata(icyHeaders);
                    } else {
                        metadataA05 = metadata.A05(icyHeaders);
                    }
                    C2D c2dA0v = c4214orA14.A07().A0v(metadataA05);
                    if (A0f[0].length() != 20) {
                        throw new RuntimeException();
                    }
                    String[] strArr3 = A0f;
                    strArr3[2] = "WsODqr3j7Qd6qKAaI5Z8JETVOkriGcMH";
                    strArr3[5] = "rCf1buyjz0YjJBdswvkAeWhqIr4TjJn3";
                    c4214orA14 = c2dA0v.A14();
                }
                if (zA0C) {
                    int trackCount = c4214orA14.A04;
                    if (trackCount == -1) {
                        int trackCount2 = c4214orA14.A0D;
                        if (trackCount2 == -1) {
                            int trackCount3 = icyHeaders.A00;
                            if (trackCount3 != -1) {
                                C2D c2dA07 = c4214orA14.A07();
                                int trackCount4 = icyHeaders.A00;
                                c4214orA14 = c2dA07.A0a(trackCount4).A14();
                            }
                        }
                    }
                }
            }
            c4180oHArr[i] = new C4180oH(c4214orA14);
        }
        this.A07 = new C2726Ci(new C4051mA(c4180oHArr), zArr);
        this.A0G = true;
        ((InterfaceC4063mN) C3M.A01(this.A06)).AEk(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G() {
        this.A0O.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Cd
            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0c();
            }
        });
    }

    private void A0H() {
        C4060mK c4060mK = new C4060mK(this, this.A0N, this.A0Q, this.A0U, this, this.A0P);
        if (this.A0G) {
            C3M.A08(A0S());
            if (this.A03 != -9223372036854775807L && this.A05 >= this.A03) {
                this.A0D = true;
                this.A05 = -9223372036854775807L;
                return;
            }
            c4060mK.A04(((InterfaceC2844Gw) C3M.A01(this.A08)).A8t(this.A05).A00.A00, this.A05);
            for (C4054mE c4054mE : this.A0L) {
                c4054mE.A0b(this.A05);
            }
            this.A05 = -9223372036854775807L;
        }
        this.A02 = A00();
        this.A0T.A06(new CE(c4060mK.A05, c4060mK.A01, this.A0Y.A08(c4060mK, this, this.A0X.A8R(this.A00))), 1, -1, null, 0, null, c4060mK.A00, this.A03, 0);
    }

    private final void A0J() throws IOException {
        this.A0Y.A0B(this.A0X.A8R(this.A00));
    }

    private void A0K(int i) {
        A0E();
        boolean[] zArr = this.A07.A03;
        if (!zArr[i]) {
            C4214or c4214orA08 = this.A07.A00.A05(i).A08(0);
            this.A0T.A03(AbstractC24812h.A01(c4214orA08.A0W), c4214orA08, 0, null, this.A04);
            zArr[i] = true;
        }
    }

    private void A0L(int i) {
        A0E();
        boolean[] zArr = this.A07.A02;
        if (this.A0F && zArr[i]) {
            if (this.A0L[i].A0g(false)) {
                return;
            }
            this.A05 = 0L;
            this.A0F = false;
            this.A0E = true;
            this.A04 = 0L;
            this.A02 = 0;
            for (C4054mE c4054mE : this.A0L) {
                c4054mE.A0Z();
            }
            ((InterfaceC4063mN) C3M.A01(this.A06)).ACs(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC2776Eg
    /* JADX INFO: renamed from: A0M, reason: merged with bridge method [inline-methods] */
    public final void ADz(C4060mK c4060mK, long j, long j2) {
        long largestQueuedTimestampUs;
        if (this.A03 == -9223372036854775807L && this.A08 != null) {
            boolean zAAa = this.A08.AAa();
            long jA03 = A03(true);
            String[] strArr = A0f;
            if (strArr[1].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0f;
            strArr2[6] = "VBgm4XD5c";
            strArr2[7] = "eM9hzsMViOdm";
            if (jA03 == Long.MIN_VALUE) {
                largestQueuedTimestampUs = 0;
            } else {
                largestQueuedTimestampUs = 10000 + jA03;
            }
            this.A03 = largestQueuedTimestampUs;
            this.A0V.AFH(this.A03, zAAa, this.A0C);
        }
        C26449b c26449b = c4060mK.A08;
        this.A0T.A08(new CE(c4060mK.A05, c4060mK.A01, c26449b.A01(), c26449b.A02(), j, j2, c26449b.A00()), 1, -1, null, 0, null, c4060mK.A00, this.A03, c4060mK, null);
        this.A0D = true;
        ((InterfaceC4063mN) C3M.A01(this.A06)).ACs(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC2776Eg
    /* JADX INFO: renamed from: A0N, reason: merged with bridge method [inline-methods] */
    public final void AE3(C4060mK c4060mK, long j, long j2, int i) {
        CE ce;
        C26449b dataSource = c4060mK.A08;
        if (i == 0) {
            ce = new CE(c4060mK.A05, c4060mK.A01, j);
        } else {
            ce = new CE(c4060mK.A05, c4060mK.A01, dataSource.A01(), dataSource.A02(), j, j2, dataSource.A00());
        }
        this.A0T.A06(ce, 1, -1, null, 0, null, c4060mK.A00, this.A03, i);
        String[] strArr = A0f;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0f;
        strArr2[6] = "RSQzFltms";
        strArr2[7] = "MablvJN0SXK9";
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC2776Eg
    /* JADX INFO: renamed from: A0O, reason: merged with bridge method [inline-methods] */
    public final void ADx(C4060mK c4060mK, long j, long j2, boolean z) {
        C26449b dataSource = c4060mK.A08;
        this.A0T.A05(new CE(c4060mK.A05, c4060mK.A01, dataSource.A01(), dataSource.A02(), j, j2, dataSource.A00()), 1, -1, null, 0, null, c4060mK.A00, this.A03);
        if (!z) {
            for (C4054mE c4054mE : this.A0L) {
                c4054mE.A0Z();
            }
            if (this.A01 > 0) {
                ((InterfaceC4063mN) C3M.A01(this.A06)).ACs(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0R, reason: merged with bridge method [inline-methods] */
    public void A0e(InterfaceC2844Gw interfaceC2844Gw) {
        this.A08 = interfaceC2844Gw;
        this.A03 = interfaceC2844Gw.A7l();
        this.A0C = !this.A0B && interfaceC2844Gw.A7l() == -9223372036854775807L;
        this.A00 = this.A0C ? 7 : 1;
        this.A0V.AFH(this.A03, interfaceC2844Gw.AAa(), this.A0C);
        if (!this.A0G) {
            A0F();
        }
    }

    private boolean A0S() {
        return this.A05 != -9223372036854775807L;
    }

    private boolean A0T() {
        return this.A0E || A0S();
    }

    private boolean A0U(C4060mK c4060mK, int i) {
        if (this.A0B || (this.A08 != null && this.A08.A7l() != -9223372036854775807L)) {
            this.A02 = i;
            return true;
        }
        if (this.A0G && !A0T()) {
            this.A0F = true;
            return false;
        }
        this.A0E = this.A0G;
        this.A04 = 0L;
        this.A02 = 0;
        for (C4054mE c4054mE : this.A0L) {
            c4054mE.A0Z();
        }
        c4060mK.A04(0L, 0L);
        return true;
    }

    private boolean A0V(boolean[] zArr, long j) {
        int length = this.A0L.length;
        for (int i = 0; i < length; i++) {
            if (!this.A0L[i].A0f(j, false) && (zArr[i] || !this.A0A)) {
                return false;
            }
        }
        return true;
    }

    public final int A0X(int i, long j) {
        if (A0T()) {
            return 0;
        }
        A0K(i);
        C4054mE c4054mE = this.A0L[i];
        int iA0Q = c4054mE.A0Q(j, this.A0D);
        c4054mE.A0a(iA0Q);
        if (iA0Q == 0) {
            A0L(i);
        }
        return iA0Q;
    }

    public final int A0Y(int i, C6N c6n, C4136nY c4136nY, int i2) {
        if (A0T()) {
            return -3;
        }
        A0K(i);
        int result = this.A0L[i].A0R(c6n, c4136nY, i2, this.A0D);
        if (result == -3) {
            A0L(i);
        }
        return result;
    }

    public final H1 A0Z() {
        return A06(new C2725Ch(0, true));
    }

    public final void A0a() {
        if (this.A0G) {
            for (C4054mE c4054mE : this.A0L) {
                c4054mE.A0X();
            }
        }
        this.A0Y.A0C(this);
        this.A0O.removeCallbacksAndMessages(null);
        this.A06 = null;
        this.A0H = true;
    }

    public final /* synthetic */ void A0b() {
        if (!this.A0H) {
            ((InterfaceC4063mN) C3M.A01(this.A06)).ACs(this);
        }
    }

    public final /* synthetic */ void A0c() {
        this.A0B = true;
    }

    public final void A0d(int i) throws IOException {
        this.A0L[i].A0W();
        A0J();
    }

    public final boolean A0f(int i) {
        return !A0T() && this.A0L[i].A0g(this.A0D);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2739Cv
    @MetaExoPlayerCustomization("Added in D19760981 for cancel request")
    public final void A4k(long j) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final boolean A54(long j) {
        if (this.A0D || this.A0Y.A0D() || this.A0F) {
            return false;
        }
        if (this.A0G && this.A01 == 0) {
            return false;
        }
        boolean zA04 = this.A0P.A04();
        boolean continuedLoading = this.A0Y.A0E();
        if (!continuedLoading) {
            A0H();
            return true;
        }
        return zA04;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final void A5s(long j, boolean z) {
        A0E();
        if (A0S()) {
            return;
        }
        boolean[] zArr = this.A07.A01;
        int length = this.A0L.length;
        for (int i = 0; i < length; i++) {
            C4054mE[] c4054mEArr = this.A0L;
            String[] strArr = A0f;
            String str = strArr[6];
            String str2 = strArr[7];
            int trackCount = str.length();
            if (trackCount == str2.length()) {
                throw new RuntimeException();
            }
            A0f[0] = "xFMIvf7swbs88yH1ASsn";
            c4054mEArr[i].A0c(j, z, zArr[i]);
        }
    }

    @Override // com.facebook.ads.redexgen.core.GY
    public final void A6G() {
        this.A0I = true;
        this.A0O.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final long A6j(long j, C7I c7i) {
        A0E();
        if (!this.A08.AAa()) {
            return 0L;
        }
        C2843Gv c2843GvA8t = this.A08.A8t(j);
        long j2 = c2843GvA8t.A00.A01;
        String[] strArr = A0f;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0f;
        strArr2[2] = "A6SKS5Ejxr3dBguC5asmpR7Eo1U8ekaX";
        strArr2[5] = "H67kjT3j1V6FB1MougrbLEHHMAKkStlF";
        return c7i.A00(j, j2, c2843GvA8t.A01.A01);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2739Cv
    @MetaExoPlayerCustomization(type = {"NEW_METHOD"}, value = "Added in D9949576 for unstall buffer")
    public final long A6y(long j) {
        if (this.A0d && !this.A0G) {
            return 0L;
        }
        if (this.A0D) {
            return this.A03 - j;
        }
        return A70() - j;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long A70() {
        A0E();
        if (this.A0D || this.A01 == 0) {
            return Long.MIN_VALUE;
        }
        boolean zA0S = A0S();
        String[] strArr = A0f;
        if (strArr[1].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        A0f[0] = "YocKG9EsUqAPXBELOuFE";
        if (zA0S) {
            return this.A05;
        }
        long jA03 = Long.MAX_VALUE;
        if (this.A0A) {
            int length = this.A0L.length;
            for (int i = 0; i < length; i++) {
                if (this.A07.A02[i]) {
                    C2726Ci c2726Ci = this.A07;
                    if (A0f[3].length() == 29) {
                        throw new RuntimeException();
                    }
                    A0f[0] = "CWn0xvSWDOv6yRiyH00v";
                    if (c2726Ci.A01[i]) {
                        C4054mE[] c4054mEArr = this.A0L;
                        String[] strArr2 = A0f;
                        String str = strArr2[2];
                        String str2 = strArr2[5];
                        int iCharAt = str.charAt(7);
                        int trackCount = str2.charAt(7);
                        if (iCharAt != trackCount) {
                            if (!c4054mEArr[i].A0e()) {
                                C4054mE[] c4054mEArr2 = this.A0L;
                                String[] strArr3 = A0f;
                                String str3 = strArr3[6];
                                String str4 = strArr3[7];
                                int length2 = str3.length();
                                int trackCount2 = str4.length();
                                if (length2 != trackCount2) {
                                    String[] strArr4 = A0f;
                                    strArr4[2] = "XlyJfiuja8URoHVDmmAk9tswNdXWeReZ";
                                    strArr4[5] = "M3k0l25jfFhaASrq1DtlqcrTUVRM508s";
                                    jA03 = Math.min(jA03, c4054mEArr2[i].A0T());
                                } else {
                                    jA03 = Math.min(jA03, c4054mEArr2[i].A0T());
                                }
                            }
                        } else {
                            String[] strArr5 = A0f;
                            strArr5[6] = "r97slta5r";
                            strArr5[7] = "NJT5wUbHJHvk";
                            if (!c4054mEArr[i].A0e()) {
                            }
                        }
                    }
                }
            }
        }
        if (jA03 == Long.MAX_VALUE) {
            jA03 = A03(false);
        }
        if (jA03 == Long.MIN_VALUE) {
            return this.A04;
        }
        return jA03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final long A8T() {
        return A70();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final C4051mA A9E() {
        A0E();
        return this.A07.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final void ABt() throws IOException {
        A0J();
        if (this.A0D && !this.A0G) {
            if (this.A0c) {
                throw C24822i.A01(A0B(90, 54, 63) + (this.A0N != null ? this.A0N.toString() : A0B(164, 4, 125)), null);
            }
            throw C24822i.A01(A0B(42, 48, 50), null);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2780Ek
    public final void AE4() {
        for (C4054mE c4054mE : this.A0L) {
            c4054mE.A0Y();
        }
        this.A0U.AGr();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2731Cn
    public final void AFb(C4214or c4214or) {
        this.A0O.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final void AGL(InterfaceC4063mN interfaceC4063mN, long j) {
        this.A06 = interfaceC4063mN;
        this.A0P.A04();
        A0H();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final long AGg() {
        if (!this.A0E) {
            return -9223372036854775807L;
        }
        boolean z = this.A0D;
        if (A0f[0].length() == 20) {
            String[] strArr = A0f;
            strArr[1] = "";
            strArr[4] = "OLDtf0M6xpFiQAaUF2mFzXoKXa03XjZ";
            if (z || A00() > this.A02) {
                this.A0E = false;
                long j = this.A04;
                if (A0f[0].length() == 20) {
                    String[] strArr2 = A0f;
                    strArr2[6] = "30bUCuPdV";
                    strArr2[7] = "qvk1tPvPLdJz";
                    return j;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final void AGm(long j) {
    }

    @Override // com.facebook.ads.redexgen.core.GY
    public final void AIN(final InterfaceC2844Gw interfaceC2844Gw) {
        this.A0O.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Cc
            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0e(interfaceC2844Gw);
            }
        });
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final long AIO(@MetaExoPlayerCustomization long j, boolean z) {
        A0E();
        boolean[] zArr = this.A07.A02;
        if (!this.A08.AAa()) {
            j = 0;
        }
        int i = 0;
        this.A0E = false;
        this.A04 = j;
        if (A0S()) {
            this.A05 = j;
            return j;
        }
        if (this.A00 != 7 && A0V(zArr, j)) {
            return j;
        }
        this.A0F = false;
        this.A05 = j;
        this.A0D = false;
        if (this.A0Y.A0E()) {
            C4054mE[] c4054mEArr = this.A0L;
            int length = c4054mEArr.length;
            while (i < length) {
                c4054mEArr[i].A0V();
                String[] strArr = A0f;
                if (strArr[6].length() == strArr[7].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0f;
                strArr2[2] = "OrOS7Vhjp4VBbz175mMxq2SuFvjpl5bQ";
                strArr2[5] = "EAKZg7yj0ctHJiN4FHg90oFZJxg2ecfG";
                i++;
            }
            this.A0Y.A09();
            return j;
        }
        this.A0Y.A0A();
        C4054mE[] c4054mEArr2 = this.A0L;
        int length2 = c4054mEArr2.length;
        while (i < length2) {
            c4054mEArr2[i].A0Z();
            String[] strArr3 = A0f;
            if (strArr3[2].charAt(7) != strArr3[5].charAt(7)) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0f;
            strArr4[6] = "p5drqiHAR";
            strArr4[7] = "h8TdfbRbJweW";
            i++;
        }
        return j;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2739Cv
    @MetaExoPlayerCustomization("Added in D19875605 for error load during pause")
    public final void AIs(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.core.GY
    public final H1 AJh(int i, int i2) {
        return A06(new C2725Ch(i, false));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2739Cv
    @MetaExoPlayerCustomization("Added in D13267633 for lower priority during pause")
    public final void AJq(byte b) {
    }
}
