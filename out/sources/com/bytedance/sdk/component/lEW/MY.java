package com.bytedance.sdk.component.lEW;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.ea;

/* JADX INFO: loaded from: classes9.dex */
class MY implements Comparable, Runnable {
    private long EO;
    private lEW IlO;
    private IlO MY;
    private Thread tV = null;

    private void IlO(String str, String str2, long j) {
    }

    public MY(lEW lew, IlO ilO) {
        this.EO = 0L;
        this.IlO = lew;
        this.MY = ilO;
        this.EO = SystemClock.uptimeMillis();
    }

    @Override // java.lang.Runnable
    public void run() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - this.EO;
        this.tV = Thread.currentThread();
        lEW lew = this.IlO;
        if (lew != null) {
            lew.run();
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        if (this.MY != null) {
            tV.IlO();
        }
        if (ea.IlO()) {
            IlO ilO = this.MY;
            String strIlO = ilO != null ? ilO.IlO() : "null";
            Long lValueOf = Long.valueOf(j);
            Long lValueOf2 = Long.valueOf(jUptimeMillis2);
            lEW lew2 = this.IlO;
            new Object[]{"run: pool  = ", strIlO, " waitTime =", lValueOf, " taskCost = ", lValueOf2, " name=", lew2 != null ? lew2.getName() : "null"};
            String strIlO2 = this.MY.IlO();
            strIlO2.hashCode();
            switch (strIlO2) {
                case "ad":
                case "init":
                    if (jUptimeMillis2 > 2000) {
                        IlO ilO2 = this.MY;
                        String strIlO3 = ilO2 != null ? ilO2.IlO() : "null";
                        lEW lew3 = this.IlO;
                        IlO(strIlO3, lew3 != null ? lew3.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
                case "io":
                    if (jUptimeMillis2 > 5000) {
                        IlO ilO3 = this.MY;
                        String strIlO4 = ilO3 != null ? ilO3.IlO() : "null";
                        lEW lew4 = this.IlO;
                        IlO(strIlO4, lew4 != null ? lew4.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
                case "log":
                    if (jUptimeMillis2 > 3000) {
                        IlO ilO4 = this.MY;
                        String strIlO5 = ilO4 != null ? ilO4.IlO() : "null";
                        lEW lew5 = this.IlO;
                        IlO(strIlO5, lew5 != null ? lew5.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
                case "computation":
                    if (jUptimeMillis2 > 1000) {
                        IlO ilO5 = this.MY;
                        String strIlO6 = ilO5 != null ? ilO5.IlO() : "null";
                        lEW lew6 = this.IlO;
                        IlO(strIlO6, lew6 != null ? lew6.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
            }
        }
    }

    public lEW IlO() {
        return this.IlO;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof MY) {
            return this.IlO.compareTo(((MY) obj).IlO());
        }
        return 0;
    }

    public int hashCode() {
        return this.IlO.hashCode();
    }

    public boolean equals(Object obj) {
        lEW lew;
        return (obj instanceof MY) && (lew = this.IlO) != null && lew.equals(((MY) obj).IlO());
    }
}
