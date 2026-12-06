package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3090Qm {
    public int A00;
    public QJ A01;
    public QJ A02;
    public static String[] A04 = {"3L5xTrYaZHGbjsCndSxeOQfzJoqaksAO", "yNuit7zcaXLgcR4Esus3jmJQTJqqE", "DjfkS9z5OPUyV9QdiCBZ1KUSwMFmGRPN", "lc54RdKLiwdhlc59ssIRjbGGERTX6o9W", "6o2d", "DSh0O66K0UoAsbtG5khJTMnGYv0IzoNn", "Wt9X6yajIBXU34hiGluB33HbNXSszdRF", "6wPar1yvZmOBSMEilq5oC74eJWuAafP4"};
    public static OZ<C3090Qm> A03 = new C3733ga(20);

    public static C3090Qm A00() {
        C3090Qm c3090QmA33 = A03.A33();
        if (A04[5].charAt(2) == 'q') {
            throw new RuntimeException();
        }
        A04[5] = "RnCaU2E938mENSzRzPrAuXo67ZnkzA8g";
        C3090Qm record = c3090QmA33;
        return record == null ? new C3090Qm() : record;
    }

    public static void A01() {
        while (A03.A33() != null) {
        }
    }

    public static void A02(C3090Qm c3090Qm) {
        c3090Qm.A00 = 0;
        c3090Qm.A02 = null;
        c3090Qm.A01 = null;
        A03.AGv(c3090Qm);
    }
}
