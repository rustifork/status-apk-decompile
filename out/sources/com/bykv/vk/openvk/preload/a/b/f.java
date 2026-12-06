package com.bykv.vk.openvk.preload.a.b;

import java.math.BigDecimal;

/* JADX INFO: compiled from: LazilyParsedNumber.java */
/* JADX INFO: loaded from: classes9.dex */
public final class f extends Number {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5235a;

    public f(String str) {
        this.f5235a = str;
    }

    @Override // java.lang.Number
    public final int intValue() {
        try {
            try {
                return Integer.parseInt(this.f5235a);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f5235a);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(this.f5235a).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        try {
            return Long.parseLong(this.f5235a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f5235a).longValue();
        }
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f5235a);
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f5235a);
    }

    public final String toString() {
        return this.f5235a;
    }

    public final int hashCode() {
        return this.f5235a.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        String str = this.f5235a;
        String str2 = ((f) obj).f5235a;
        return str == str2 || str.equals(str2);
    }
}
