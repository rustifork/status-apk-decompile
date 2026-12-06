package com.bykv.vk.openvk.preload.a;

import java.math.BigInteger;

/* JADX INFO: compiled from: JsonPrimitive.java */
/* JADX INFO: loaded from: classes9.dex */
public final class n extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5257a;

    public n(Boolean bool) {
        this.f5257a = com.bykv.vk.openvk.preload.falconx.a.a.a(bool);
    }

    public n(Number number) {
        this.f5257a = com.bykv.vk.openvk.preload.falconx.a.a.a(number);
    }

    public n(String str) {
        this.f5257a = com.bykv.vk.openvk.preload.falconx.a.a.a(str);
    }

    public final boolean d() {
        return this.f5257a instanceof Boolean;
    }

    public final boolean e() {
        return this.f5257a instanceof Number;
    }

    @Override // com.bykv.vk.openvk.preload.a.i
    public final Number a() {
        Object obj = this.f5257a;
        return obj instanceof String ? new com.bykv.vk.openvk.preload.a.b.f((String) this.f5257a) : (Number) obj;
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        if (this.f5257a == null) {
            return 31;
        }
        if (a(this)) {
            jDoubleToLongBits = a().longValue();
        } else {
            Object obj = this.f5257a;
            if (obj instanceof Number) {
                jDoubleToLongBits = Double.doubleToLongBits(a().doubleValue());
            } else {
                return obj.hashCode();
            }
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f5257a == null) {
            return nVar.f5257a == null;
        }
        if (a(this) && a(nVar)) {
            return a().longValue() == nVar.a().longValue();
        }
        Object obj2 = this.f5257a;
        if ((obj2 instanceof Number) && (nVar.f5257a instanceof Number)) {
            double dDoubleValue = a().doubleValue();
            double dDoubleValue2 = nVar.a().doubleValue();
            return dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2));
        }
        return obj2.equals(nVar.f5257a);
    }

    private static boolean a(n nVar) {
        Object obj = nVar.f5257a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // com.bykv.vk.openvk.preload.a.i
    public final boolean c() {
        Object obj = this.f5257a;
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return Boolean.parseBoolean(b());
    }

    @Override // com.bykv.vk.openvk.preload.a.i
    public final String b() {
        Object obj = this.f5257a;
        if (obj instanceof Number) {
            return a().toString();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).toString();
        }
        return (String) obj;
    }
}
