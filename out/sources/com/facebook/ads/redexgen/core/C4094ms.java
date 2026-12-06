package com.facebook.ads.redexgen.core;

import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ms, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C4094ms implements C9U {
    @Override // com.facebook.ads.redexgen.core.C9U
    public final /* synthetic */ C9T AGJ(C9P c9p, C4214or c4214or) {
        return C9R.A00(this, c9p, c4214or);
    }

    @Override // com.facebook.ads.redexgen.core.C9U
    public final /* synthetic */ void AGK() {
    }

    @Override // com.facebook.ads.redexgen.core.C9U
    public final C9G A34(C9P c9p, C4214or c4214or) {
        if (c4214or.A0O == null) {
            return null;
        }
        final int i = 1;
        return new C4092mq(new C9E(new Exception(i) { // from class: com.facebook.ads.redexgen.X.9z
            public final int A00;

            {
                this.A00 = i;
            }
        }, 6001));
    }

    @Override // com.facebook.ads.redexgen.core.C9U
    public final int A7O(C4214or c4214or) {
        return c4214or.A0O != null ? 1 : 0;
    }

    @Override // com.facebook.ads.redexgen.core.C9U
    public final void AIu(Looper looper, C26167m c26167m) {
    }
}
