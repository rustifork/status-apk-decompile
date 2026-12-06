package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᔄ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0896 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static C0896 f2459;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final ArrayList f2462 = new ArrayList();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final ArrayList f2461 = new ArrayList();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final C0933 f2460 = new C0933(this);

    static {
        StringFog.decrypt("nsdB28NKqna62krRyU+1ervYRtzJ\n", "ya4vv6w95h8=\n");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static synchronized C0896 m11050() {
        if (f2459 == null) {
            f2459 = new C0896();
        }
        return f2459;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m11051(k1 k1Var) {
        synchronized (this) {
            this.f2461.remove(k1Var);
            if (this.f2461.size() == 0) {
                C1338 c1338M11356 = C1338.m11356();
                C0933 c0933 = this.f2460;
                c1338M11356.getClass();
                AbstractC5073n.m10816(new C1366(c1338M11356, c0933));
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11052(k1 k1Var) {
        synchronized (this) {
            this.f2461.add(k1Var);
        }
        C1338 c1338M11356 = C1338.m11356();
        C0933 c0933 = this.f2460;
        c1338M11356.getClass();
        AbstractC5073n.m10816(new C0376(c1338M11356, c0933));
        AbstractC5073n.m10816(new C0906(this, k1Var));
    }
}
