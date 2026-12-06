package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes9.dex */
public enum hp {
    STATIC(0),
    RELATIVE(1),
    ABSOLUTE(2);

    private final int tV;

    hp(int i) {
        this.tV = i;
    }

    public int IlO() {
        return this.tV;
    }

    public static hp IlO(int i) {
        if (i == 0) {
            return STATIC;
        }
        if (i == 1) {
            return RELATIVE;
        }
        if (i == 2) {
            return ABSOLUTE;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i)));
    }

    public static hp IlO(String str) {
        str.hashCode();
        switch (str) {
            case "static":
                return STATIC;
            case "relative":
                return RELATIVE;
            case "absolute":
                return ABSOLUTE;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(str)));
        }
    }
}
