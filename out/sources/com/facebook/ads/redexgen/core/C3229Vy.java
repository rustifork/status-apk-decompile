package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3229Vy {
    public static String[] A01 = {"0TBfSTrFZZIPTbjcv3YvZ5KQe5wh6M4Z", "Y", "skEIHJjGP8F0E9LHs3c03M6jOmkdnZrb", "lNiM6G1VkMzjPhI0VWbHd", "xoZoqEy9j11lJxTnOEXOmkmQN9dBXrj3", "0lNV7cA9G3CxYQK", "ZSiJ5Be21P36sCEypxWEkyax05PjjigP", "3dFveWP5h629GmfNhsyVO5v38YfKmNKK"};
    public static final ThreadLocal<C3229Vy> A02 = new ThreadLocal<>();
    public final C3212Vh A00 = new C3212Vh();

    public static C3212Vh A00() {
        return A02().A00;
    }

    public static C3212Vh A01(C3228Vx c3228Vx) {
        C3212Vh currentStackTraces = new C3212Vh(A00());
        currentStackTraces.add(c3228Vx);
        return currentStackTraces;
    }

    public static C3229Vy A02() {
        C3229Vy c3229Vy = A02.get();
        if (c3229Vy == null) {
            C3229Vy c3229Vy2 = new C3229Vy();
            A02.set(c3229Vy2);
            return c3229Vy2;
        }
        return c3229Vy;
    }

    public static void A03(AbstractRunnableC3224Vt abstractRunnableC3224Vt) {
        C3212Vh c3212VhA06 = abstractRunnableC3224Vt.A06();
        if (c3212VhA06 != null) {
            C3212Vh createRunnableAsyncStackTrace = A02().A00;
            createRunnableAsyncStackTrace.addAll(c3212VhA06);
        }
    }

    public static void A04(AbstractRunnableC3224Vt abstractRunnableC3224Vt) {
        C3212Vh c3212VhA06 = abstractRunnableC3224Vt.A06();
        if (c3212VhA06 != null) {
            C3212Vh c3212Vh = A02().A00;
            String[] strArr = A01;
            if (strArr[1].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A01[0] = "6tfOksRsBjIBNQljvPHCCYkD1Hr87lb7";
            c3212Vh.removeAll(c3212VhA06);
        }
    }
}
