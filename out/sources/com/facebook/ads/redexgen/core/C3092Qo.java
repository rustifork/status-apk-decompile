package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3092Qo {
    public static byte[] A02;
    public static String[] A03 = {"TTkBeT", "dgqPpyxawDBTokVKz6usds7DGGljbLlG", "Om", "1", "lOfLhIubd0jJyTpTkNltmpZf14oHCLV9", "yX0qRkYxaN2cv8t3SuJSwpxSeia", "n9D4XHOOTGgVdLWa6Wuko3wZCERnKgc", "NKR9b6EIrIhl49GaATLNKeLdYiLud"};
    public final C3734gb<AbstractC3084Qg, C3090Qm> A00 = new C3734gb<>();
    public final OS<AbstractC3084Qg> A01 = new OS<>();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 13);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        byte[] bArr = {78, 118, 112, 119, 35, 115, 113, 108, 117, 106, 103, 102, 35, 101, 111, 98, 100, 35, 83, 81, 70, 35, 108, 113, 35, 83, 76, 80, 87};
        if (A03[1].charAt(27) != 'j') {
            throw new RuntimeException();
        }
        A03[0] = "DMTuNl";
        A02 = bArr;
    }

    static {
        A02();
    }

    private QJ A00(AbstractC3084Qg abstractC3084Qg, int i) {
        C3090Qm c3090QmA0B;
        QJ info;
        int iA08 = this.A00.A08(abstractC3084Qg);
        if (iA08 >= 0 && (c3090QmA0B = this.A00.A0B(iA08)) != null) {
            int i2 = c3090QmA0B.A00;
            if (A03[2].length() != 2) {
                throw new RuntimeException();
            }
            A03[2] = "6x";
            if ((i2 & i) != 0) {
                int i3 = c3090QmA0B.A00;
                int index = ~i;
                c3090QmA0B.A00 = i3 & index;
                if (i == 4) {
                    info = c3090QmA0B.A02;
                } else if (i == 8) {
                    info = c3090QmA0B.A01;
                } else {
                    throw new IllegalArgumentException(A01(0, 29, 14));
                }
                int index2 = c3090QmA0B.A00;
                if ((index2 & 12) == 0) {
                    this.A00.A0A(iA08);
                    C3090Qm.A02(c3090QmA0B);
                }
                return info;
            }
        }
        return null;
    }

    public final QJ A03(AbstractC3084Qg abstractC3084Qg) {
        return A00(abstractC3084Qg, 8);
    }

    public final QJ A04(AbstractC3084Qg abstractC3084Qg) {
        return A00(abstractC3084Qg, 4);
    }

    public final AbstractC3084Qg A05(long j) {
        return this.A01.A08(j);
    }

    public final void A06() {
        this.A00.clear();
        this.A01.A09();
    }

    public final void A07() {
        C3090Qm.A01();
    }

    public final void A08(long j, AbstractC3084Qg abstractC3084Qg) {
        this.A01.A0B(j, abstractC3084Qg);
    }

    public final void A09(AbstractC3084Qg abstractC3084Qg) {
        C3090Qm c3090QmA00 = this.A00.get(abstractC3084Qg);
        if (c3090QmA00 == null) {
            c3090QmA00 = C3090Qm.A00();
            this.A00.put(abstractC3084Qg, c3090QmA00);
        }
        c3090QmA00.A00 |= 1;
    }

    public final void A0A(AbstractC3084Qg abstractC3084Qg) {
        C3090Qm c3090Qm = this.A00.get(abstractC3084Qg);
        if (c3090Qm == null) {
            return;
        }
        c3090Qm.A00 &= -2;
    }

    public final void A0B(AbstractC3084Qg abstractC3084Qg) {
        int iA06 = this.A01.A06() - 1;
        while (true) {
            if (iA06 < 0) {
                break;
            }
            if (abstractC3084Qg == this.A01.A07(iA06)) {
                this.A01.A0A(iA06);
                break;
            }
            iA06--;
        }
        C3090Qm info = this.A00.remove(abstractC3084Qg);
        if (info != null) {
            C3090Qm.A02(info);
        }
    }

    public final void A0C(AbstractC3084Qg abstractC3084Qg) {
        A0A(abstractC3084Qg);
    }

    public final void A0D(AbstractC3084Qg abstractC3084Qg, QJ qj) {
        C3090Qm c3090QmA00 = this.A00.get(abstractC3084Qg);
        if (c3090QmA00 == null) {
            c3090QmA00 = C3090Qm.A00();
            this.A00.put(abstractC3084Qg, c3090QmA00);
        }
        c3090QmA00.A00 |= 2;
        c3090QmA00.A02 = qj;
    }

    public final void A0E(AbstractC3084Qg abstractC3084Qg, QJ qj) {
        C3090Qm c3090QmA00 = this.A00.get(abstractC3084Qg);
        if (c3090QmA00 == null) {
            c3090QmA00 = C3090Qm.A00();
            this.A00.put(abstractC3084Qg, c3090QmA00);
        }
        c3090QmA00.A01 = qj;
        c3090QmA00.A00 |= 8;
    }

    public final void A0F(AbstractC3084Qg abstractC3084Qg, QJ qj) {
        C3090Qm c3090QmA00 = this.A00.get(abstractC3084Qg);
        if (c3090QmA00 == null) {
            c3090QmA00 = C3090Qm.A00();
            this.A00.put(abstractC3084Qg, c3090QmA00);
        }
        c3090QmA00.A02 = qj;
        c3090QmA00.A00 |= 4;
    }

    public final void A0G(InterfaceC3091Qn interfaceC3091Qn) {
        for (int size = this.A00.size() - 1; size >= 0; size--) {
            AbstractC3084Qg abstractC3084QgA09 = this.A00.A09(size);
            C3090Qm c3090QmA0A = this.A00.A0A(size);
            if ((c3090QmA0A.A00 & 3) == 3) {
                interfaceC3091Qn.AJo(abstractC3084QgA09);
            } else {
                int index = c3090QmA0A.A00;
                if ((index & 1) != 0) {
                    if (c3090QmA0A.A02 == null) {
                        interfaceC3091Qn.AJo(abstractC3084QgA09);
                    } else {
                        interfaceC3091Qn.AGR(abstractC3084QgA09, c3090QmA0A.A02, c3090QmA0A.A01);
                    }
                } else if ((c3090QmA0A.A00 & 14) == 14) {
                    interfaceC3091Qn.AGP(abstractC3084QgA09, c3090QmA0A.A02, c3090QmA0A.A01);
                } else if ((c3090QmA0A.A00 & 12) == 12) {
                    interfaceC3091Qn.AGT(abstractC3084QgA09, c3090QmA0A.A02, c3090QmA0A.A01);
                } else {
                    int index2 = c3090QmA0A.A00;
                    if ((index2 & 4) != 0) {
                        interfaceC3091Qn.AGR(abstractC3084QgA09, c3090QmA0A.A02, null);
                    } else {
                        int index3 = c3090QmA0A.A00;
                        if ((index3 & 8) != 0) {
                            QJ qj = c3090QmA0A.A02;
                            if (A03[4].charAt(6) == 'y') {
                                throw new RuntimeException();
                            }
                            A03[7] = "pRTOxDzzIVV0VuKMKqyuKOShfW9n8";
                            interfaceC3091Qn.AGP(abstractC3084QgA09, qj, c3090QmA0A.A01);
                        } else {
                            continue;
                        }
                    }
                }
            }
            C3090Qm.A02(c3090QmA0A);
        }
    }

    public final boolean A0H(AbstractC3084Qg abstractC3084Qg) {
        C3090Qm record = this.A00.get(abstractC3084Qg);
        return (record == null || (record.A00 & 1) == 0) ? false : true;
    }

    public final boolean A0I(AbstractC3084Qg abstractC3084Qg) {
        C3090Qm record = this.A00.get(abstractC3084Qg);
        return (record == null || (record.A00 & 4) == 0) ? false : true;
    }
}
