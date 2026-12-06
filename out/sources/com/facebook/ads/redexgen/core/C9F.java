package com.facebook.ads.redexgen.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9F, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9F implements InterfaceC4062mM, InterfaceC4063mN {
    public static String[] A06 = {"JXRw8dEnvO1Lr4g7cFUS0dvQrSj2gCrD", "hvHNuBxl", "xmWilmV3z2eIIj1", "UUtHfwhImwRJiupXWlBcpFq10hKf2hZ3", "Gjwbiw3zcCnfnivX0C6Z4KLegMayRhyW", "PFLAFIzQgEofbdrT2htWxpP7W2gVOOgi", "405rypbMY6P", "HWuA8Rz9jBHRgd5bymvhijPSyV36G6mN"};
    public long A00;
    public long A01;
    public long A02;
    public InterfaceC4063mN A03;
    public C4066mQ[] A04 = new C4066mQ[0];
    public final InterfaceC4062mM A05;

    public C9F(InterfaceC4062mM interfaceC4062mM, boolean z, long j, long j2) {
        this.A05 = interfaceC4062mM;
        this.A02 = z ? j : -9223372036854775807L;
        this.A01 = j;
        this.A00 = j2;
    }

    private C7I A00(long j, C7I c7i) {
        long toleranceBeforeUs = AbstractC25264a.A0T(c7i.A01, 0L, j - this.A01);
        long jA0T = AbstractC25264a.A0T(c7i.A00, 0L, this.A00 == Long.MIN_VALUE ? Long.MAX_VALUE : this.A00 - j);
        if (toleranceBeforeUs == c7i.A01) {
            long j2 = c7i.A00;
            if (A06[6].length() != 11) {
                throw new RuntimeException();
            }
            A06[0] = "SySHx2FlEzism2SEaRZKk1Ki9OIwKCgL";
            if (jA0T == j2) {
                return c7i;
            }
        }
        return new C7I(toleranceBeforeUs, jA0T);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC2738Cu
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final void ACs(InterfaceC4062mM interfaceC4062mM) {
        ((InterfaceC4063mN) C3M.A01(this.A03)).ACs(this);
    }

    public static boolean A02(long j, InterfaceC4024lj[] interfaceC4024ljArr) {
        if (j != 0) {
            for (InterfaceC4024lj interfaceC4024lj : interfaceC4024ljArr) {
                if (interfaceC4024lj != null) {
                    C4214or c4214orA8u = interfaceC4024lj.A8u();
                    if (!AbstractC24812h.A0G(c4214orA8u.A0W, c4214orA8u.A0R)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean A03() {
        return this.A02 != -9223372036854775807L;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2739Cv
    @MetaExoPlayerCustomization("Added in D19760981 for cancel request")
    public final void A4k(long j) {
        this.A05.A4k(j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final boolean A54(long j) {
        return this.A05.A54(j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final void A5s(long j, boolean z) {
        this.A05.A5s(j, z);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final long A6j(long j, C7I c7i) {
        if (j == this.A01) {
            return this.A01;
        }
        return this.A05.A6j(j, A00(j, c7i));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2739Cv
    @MetaExoPlayerCustomization("Added in D9949576 for unstall buffer")
    public final long A6y(long j) {
        return this.A05.A6y(j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final long A70() {
        long jA70 = this.A05.A70();
        if (jA70 == Long.MIN_VALUE || (this.A00 != Long.MIN_VALUE && jA70 >= this.A00)) {
            return Long.MIN_VALUE;
        }
        return jA70;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final long A8T() {
        long jA8T = this.A05.A8T();
        if (jA8T != Long.MIN_VALUE) {
            long nextLoadPositionUs = this.A00;
            if (A06[0].charAt(29) != 'C') {
                throw new RuntimeException();
            }
            A06[0] = "QBPPyRyowan8CCGBQiXIHMf03VOUOCSC";
            if (nextLoadPositionUs == Long.MIN_VALUE || jA8T < this.A00) {
                return jA8T;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final C4051mA A9E() {
        return this.A05.A9E();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final void ABt() throws IOException {
        if (0 == 0) {
            this.A05.ABt();
            return;
        }
        throw null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4063mN
    public final void AEk(InterfaceC4062mM interfaceC4062mM) {
        if (0 != 0) {
            return;
        }
        ((InterfaceC4063mN) C3M.A01(this.A03)).AEk(this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final void AGL(InterfaceC4063mN interfaceC4063mN, long j) {
        this.A03 = interfaceC4063mN;
        this.A05.AGL(this, j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final long AGg() {
        if (A03()) {
            long childDiscontinuityUs = this.A02;
            this.A02 = -9223372036854775807L;
            long jAGg = AGg();
            return jAGg != -9223372036854775807L ? jAGg : childDiscontinuityUs;
        }
        InterfaceC4062mM interfaceC4062mM = this.A05;
        if (A06[2].length() == 0) {
            throw new RuntimeException();
        }
        A06[6] = "ABWUoGiNBoa";
        long jAGg2 = interfaceC4062mM.AGg();
        if (jAGg2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long discontinuityUs = this.A01;
        boolean z = true;
        C3M.A08(jAGg2 >= discontinuityUs);
        if (this.A00 != Long.MIN_VALUE) {
            long discontinuityUs2 = this.A00;
            if (jAGg2 > discontinuityUs2) {
                z = false;
            }
        }
        C3M.A08(z);
        return jAGg2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final void AGm(long j) {
        this.A05.AGm(j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    public final long AIO(@MetaExoPlayerCustomization long j, boolean z) {
        this.A02 = -9223372036854775807L;
        boolean z2 = false;
        for (C4066mQ c4066mQ : this.A04) {
            if (c4066mQ != null) {
                c4066mQ.A00();
            }
        }
        long jAIO = this.A05.AIO(j, z);
        if (jAIO == j || (jAIO >= this.A01 && (this.A00 == Long.MIN_VALUE || jAIO <= this.A00))) {
            z2 = true;
        }
        C3M.A08(z2);
        return jAIO;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0117  */
    @Override // com.facebook.ads.redexgen.core.InterfaceC4062mM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long AIP(InterfaceC4024lj[] interfaceC4024ljArr, boolean[] zArr, InterfaceC2735Cr[] interfaceC2735CrArr, boolean[] zArr2, long j) {
        long j2;
        int i;
        this.A04 = new C4066mQ[interfaceC2735CrArr.length];
        InterfaceC2735Cr[] interfaceC2735CrArr2 = new InterfaceC2735Cr[interfaceC2735CrArr.length];
        int i2 = 0;
        while (true) {
            InterfaceC2735Cr interfaceC2735Cr = null;
            if (i2 >= interfaceC2735CrArr.length) {
                break;
            }
            this.A04[i2] = (C4066mQ) interfaceC2735CrArr[i2];
            InterfaceC2735Cr[] childStreams = this.A04;
            if (childStreams[i2] != null) {
                interfaceC2735Cr = this.A04[i2].A01;
            }
            interfaceC2735CrArr2[i2] = interfaceC2735Cr;
            i2++;
        }
        long jAIP = this.A05.AIP(interfaceC4024ljArr, zArr, interfaceC2735CrArr2, zArr2, j);
        if (!A03() || j != this.A01) {
            j2 = -9223372036854775807L;
            this.A02 = j2;
            C3M.A08(jAIP != j || (jAIP >= this.A01 && (this.A00 == Long.MIN_VALUE || jAIP <= this.A00)));
            i = 0;
            while (true) {
                int length = interfaceC2735CrArr.length;
                if (A06[1].length() == 30) {
                    String[] strArr = A06;
                    strArr[7] = "DNi9UWzwfCWyYPkB4uGGg0YkPCShAQe6";
                    strArr[5] = "fAixbEz1F3G47KA6JLUGcT01MO1ZofiJ";
                    if (i >= length) {
                        break;
                    }
                    if (interfaceC2735CrArr2[i] != null) {
                        C4066mQ[] c4066mQArr = this.A04;
                        String[] strArr2 = A06;
                        if (strArr2[4].charAt(5) != strArr2[3].charAt(5)) {
                            break;
                        }
                        A06[6] = "ocXNdzhjsFv";
                        c4066mQArr[i] = null;
                    } else {
                        InterfaceC2735Cr[] childStreams2 = this.A04;
                        if (childStreams2[i] != null) {
                            InterfaceC2735Cr interfaceC2735Cr2 = this.A04[i].A01;
                            InterfaceC2735Cr interfaceC2735Cr3 = interfaceC2735CrArr2[i];
                            if (A06[1].length() != 30) {
                                String[] strArr3 = A06;
                                strArr3[4] = "cYzDBwspbZ8a8DM9Dz10VjvDatAoG4Oi";
                                strArr3[3] = "WIkG6wjldaaFwlHYCP34A8xHiCA5NCte";
                                if (interfaceC2735Cr2 != interfaceC2735Cr3) {
                                    this.A04[i] = new C4066mQ(this, interfaceC2735CrArr2[i]);
                                }
                            } else if (interfaceC2735Cr2 != interfaceC2735Cr3) {
                            }
                        }
                    }
                    InterfaceC2735Cr[] childStreams3 = this.A04;
                    interfaceC2735CrArr[i] = childStreams3[i];
                    i++;
                } else {
                    if (i >= length) {
                        break;
                    }
                    if (interfaceC2735CrArr2[i] != null) {
                    }
                    InterfaceC2735Cr[] childStreams32 = this.A04;
                    interfaceC2735CrArr[i] = childStreams32[i];
                    i++;
                }
            }
            return jAIP;
        }
        long j3 = this.A01;
        String[] strArr4 = A06;
        if (strArr4[4].charAt(5) == strArr4[3].charAt(5)) {
            String[] strArr5 = A06;
            strArr5[7] = "en1LL2zHQFU7eKPWWtw7tqDicZnmZ9l5";
            strArr5[5] = "t66o2OzEfyctLQHjRBlZ897u0IFgDWGZ";
            if (A02(j3, interfaceC4024ljArr)) {
                j2 = jAIP;
            }
            this.A02 = j2;
            if (jAIP != j) {
                C3M.A08(jAIP != j || (jAIP >= this.A01 && (this.A00 == Long.MIN_VALUE || jAIP <= this.A00)));
                i = 0;
                while (true) {
                    int length2 = interfaceC2735CrArr.length;
                    if (A06[1].length() == 30) {
                    }
                    InterfaceC2735Cr[] childStreams322 = this.A04;
                    interfaceC2735CrArr[i] = childStreams322[i];
                    i++;
                }
                return jAIP;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2739Cv
    @MetaExoPlayerCustomization("Added in D19875605 for error load during pause")
    public final void AIs(boolean z) {
        this.A05.AIs(z);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2739Cv
    @MetaExoPlayerCustomization("Added in D13267633 for lower priority during pause")
    public final void AJq(byte b) {
        this.A05.AJq(b);
    }
}
