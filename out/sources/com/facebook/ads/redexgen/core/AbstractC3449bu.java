package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3449bu {
    public static String[] A00 = {"M7M7680JiQXMJzeuHBUdBK3CqcsunIE3", "7YJQc0MEUr6fNb1HoLhvfznehf2fNPi1", "fqXve0BGHc", "EJDyhBK8ScH8NN0H4G45MCvGKFSIU6i3", "lE5hsHUrpnTpaSUAUiDOdKdDJm2EXpBt", "fXhWa5fzMs", "jGMjXmbPjJmsUXbAj46daPhZmilD9JtA", "gy7nSuWAyo"};
    public static final Map<String, WeakReference<C3448bt>> A01 = new HashMap();

    public static int A00() {
        Map<String, WeakReference<C3448bt>> map = A01;
        if (A00[4].charAt(3) != 'h') {
            throw new RuntimeException();
        }
        String[] strArr = A00;
        strArr[3] = "KcOG1rzwVGm5OqslsWQoAqhkYEC7FRij";
        strArr[1] = "Dhj4Lprngz6YVn4AutwbBiUWJOZdaDii";
        return map.size();
    }

    public static C3448bt A01(C3537dL c3537dL, AbstractC3812hy abstractC3812hy, int i, InterfaceC3446br interfaceC3446br) {
        C3448bt c3448bt = new C3448bt(c3537dL, abstractC3812hy, c3537dL.A02().A0A(), i);
        c3448bt.A0b(interfaceC3446br);
        c3448bt.A0X();
        A01.put(abstractC3812hy.A17(), new WeakReference<>(c3448bt));
        return c3448bt;
    }

    public static C3448bt A02(String str) {
        WeakReference<C3448bt> weakReference = A01.get(str);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static void A03(AbstractC3812hy abstractC3812hy, C3448bt c3448bt) {
        A01.put(abstractC3812hy.A17(), new WeakReference<>(c3448bt));
    }

    public static void A04(String str) {
        A01.remove(str);
    }
}
