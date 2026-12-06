package com.bytedance.sdk.openadsdk.zPa;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    public static int Cc = 3;
    public static int EO = 1;
    public static int IlO = -1;
    public static int MY = 0;
    public static int tV = 2;
    private int vCE = IlO;
    private long Bc = 0;
    private long lEW = 0;
    private final List<EO> DmF = new ArrayList();
    private long NV = 0;

    public void IlO(long j) {
        this.vCE = MY;
        this.Bc = j;
    }

    public void MY(long j) {
        int i;
        int i2 = this.vCE;
        if (i2 == IlO || i2 == (i = Cc)) {
            return;
        }
        this.vCE = i;
        this.lEW = j;
    }

    public void EO(long j) {
        int i;
        int i2 = this.vCE;
        if (i2 == IlO || i2 == (i = tV) || i2 == Cc) {
            return;
        }
        this.vCE = i;
        this.NV = j;
    }

    public void tV(long j) {
        int i = this.vCE;
        if (i == IlO || i != tV) {
            return;
        }
        this.vCE = EO;
        this.DmF.add(new EO(this.NV, j));
        this.NV = 0L;
    }

    public long IlO(long j, long j2) {
        long j3;
        long j4;
        long jMY;
        long j5 = this.lEW;
        if (j5 != 0 && j > j5) {
            return 0L;
        }
        int i = 0;
        for (EO eo : this.DmF) {
            if (eo.MY() > j) {
                if (j < eo.IlO()) {
                    j4 = i;
                    jMY = eo.MY() - eo.IlO();
                } else {
                    j4 = i;
                    jMY = eo.MY() - j;
                }
                i = (int) (j4 + jMY);
            }
        }
        long j6 = this.Bc;
        if (j6 < j) {
            long j7 = this.NV;
            if (j7 == 0) {
                j7 = this.lEW;
                if (j7 == 0) {
                    j3 = j2 - j;
                }
            } else if (j7 <= j) {
                return 0L;
            }
            return (j7 - j) - ((long) i);
        }
        long j8 = this.NV;
        if (j8 == 0) {
            j8 = this.lEW;
            if (j8 == 0) {
                j3 = j2 - j6;
            }
        } else if (j8 <= j6) {
            return 0L;
        }
        return (j8 - j6) - ((long) i);
        return j3 - ((long) i);
    }

    public int IlO() {
        return this.vCE;
    }
}
