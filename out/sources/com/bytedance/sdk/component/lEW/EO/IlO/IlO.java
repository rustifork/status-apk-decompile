package com.bytedance.sdk.component.lEW.EO.IlO;

import android.text.TextUtils;
import com.bytedance.sdk.component.lEW.EO.MY;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private long Cc;
    private long EO;
    private String IlO;
    private int MY = 0;
    private long tV;
    private long vCE;

    public String IlO() {
        return this.IlO;
    }

    public int MY() {
        return this.MY;
    }

    public long EO() {
        return this.EO;
    }

    public long tV() {
        return this.tV;
    }

    public long Cc() {
        return this.Cc;
    }

    public long vCE() {
        return this.vCE;
    }

    public void IlO(MY my) {
        synchronized (this) {
            if (TextUtils.isEmpty(this.IlO)) {
                this.IlO = my.MY();
            }
            this.EO += my.vCE();
            this.tV += my.Bc();
            this.Cc = Math.max(this.Cc, my.vCE());
            this.vCE = Math.max(this.vCE, my.Bc());
            this.MY++;
        }
        new Object[]{"recordTask: task wait=", Long.valueOf(my.vCE()), "  run=", Long.valueOf(my.Bc()), toString()};
    }

    public String toString() {
        return this.IlO + " times=" + this.MY + ",waitMaxTime=" + this.Cc + ",runMaxTime=" + this.vCE + ",runTotalTime=" + this.tV + ",waitTotalTime=" + this.EO;
    }
}
