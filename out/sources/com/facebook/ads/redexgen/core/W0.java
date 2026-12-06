package com.facebook.ads.redexgen.core;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class W0 {
    public static final AtomicReference<InterfaceC3230Vz> A00 = new AtomicReference<>(null);

    public static InterfaceC3230Vz A00() {
        InterfaceC3230Vz errorLogger = A00.get();
        if (errorLogger == null) {
            return new PR();
        }
        return errorLogger;
    }

    public static void A01(InterfaceC3230Vz interfaceC3230Vz) {
        A00.set(interfaceC3230Vz);
    }
}
