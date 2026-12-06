package com.facebook.ads.redexgen.core;

import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3013Nl {

    @Nullable
    public static HandlerC3012Nk A00;
    public static final AtomicBoolean A01 = new AtomicBoolean();

    public static HandlerC3012Nk A00(C3511cu c3511cu) {
        if (A00 == null) {
            A00 = new HandlerC3012Nk(c3511cu);
        }
        return A00;
    }

    public static void A01(C3511cu c3511cu) {
        if (UA.A0F(c3511cu)) {
            A03(c3511cu);
        }
    }

    public static void A02(C3511cu c3511cu) {
        if (UA.A0E(c3511cu)) {
            A03(c3511cu);
        }
    }

    public static void A03(C3511cu c3511cu) {
        if (A01.compareAndSet(false, true)) {
            XJ.A01.execute(new C3747go(c3511cu));
        }
    }
}
