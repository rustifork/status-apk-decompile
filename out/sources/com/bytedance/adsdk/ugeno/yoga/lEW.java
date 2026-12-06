package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes9.dex */
public enum lEW {
    UNDEFINED(0),
    EXACTLY(1),
    AT_MOST(2);

    private final int tV;

    lEW(int i) {
        this.tV = i;
    }

    public static lEW IlO(int i) {
        if (i == 0) {
            return UNDEFINED;
        }
        if (i == 1) {
            return EXACTLY;
        }
        if (i == 2) {
            return AT_MOST;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i)));
    }
}
