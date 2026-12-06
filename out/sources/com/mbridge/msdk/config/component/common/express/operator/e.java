package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.slf4j.Marker;

/* JADX INFO: compiled from: OperatorBasicArithmetic.java */
/* JADX INFO: loaded from: classes13.dex */
public class e {
    private static final List<String> b = Arrays.asList(Marker.ANY_NON_NULL_MARKER, "-", "*", DomExceptionUtils.SEPARATOR, "%");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f7011a;

    public e(com.mbridge.msdk.config.component.common.express.operator.parts.c cVar) {
        this.f7011a = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8 A[Catch: Exception -> 0x00f6, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f6, blocks: (B:12:0x001e, B:46:0x007b, B:48:0x0083, B:49:0x0091, B:50:0x0098, B:51:0x0099, B:53:0x00a1, B:54:0x00c4, B:55:0x00cb, B:56:0x00cc, B:57:0x00da, B:58:0x00e8, B:23:0x003b, B:26:0x0044, B:29:0x004e, B:32:0x0058, B:35:0x0062), top: B:75:0x001e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(String str, Object obj, List<Object> list) {
        Double dValueOf;
        int iHashCode;
        byte b2 = 0;
        Object obj2 = (list == null || list.isEmpty()) ? null : list.get(0);
        Double dA = a(obj);
        Double dA2 = a(obj2);
        if (dA == null || dA2 == null) {
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
        }
        try {
            iHashCode = str.hashCode();
        } catch (Exception e) {
            q0.b("BasicArithmeticOperator", e.getMessage());
        }
        if (iHashCode == 37) {
            if (str.equals("%")) {
                b2 = 4;
            }
            if (b2 == 0) {
            }
        } else if (iHashCode == 45) {
            if (str.equals("-")) {
                b2 = 1;
            }
            if (b2 == 0) {
            }
        } else if (iHashCode == 47) {
            if (str.equals(DomExceptionUtils.SEPARATOR)) {
                b2 = 3;
            }
            if (b2 == 0) {
            }
        } else if (iHashCode != 42) {
            if (iHashCode != 43 || !str.equals(Marker.ANY_NON_NULL_MARKER)) {
                b2 = -1;
            }
            if (b2 == 0) {
                dValueOf = Double.valueOf(dA.doubleValue() + dA2.doubleValue());
            } else if (b2 == 1) {
                dValueOf = Double.valueOf(dA.doubleValue() - dA2.doubleValue());
            } else if (b2 == 2) {
                dValueOf = Double.valueOf(dA.doubleValue() * dA2.doubleValue());
            } else if (b2 != 3) {
                if (b2 != 4) {
                    dValueOf = null;
                } else {
                    if (dA2.doubleValue() == 0.0d) {
                        throw new ArithmeticException("Modulo by zero");
                    }
                    dValueOf = Double.valueOf(dA.doubleValue() % dA2.doubleValue());
                }
            } else {
                if (dA2.doubleValue() == 0.0d) {
                    throw new ArithmeticException("Division by zero");
                }
                dValueOf = Double.valueOf(new BigDecimal(dA.doubleValue()).divide(new BigDecimal(dA2.doubleValue()), 10, RoundingMode.HALF_UP).doubleValue());
            }
        } else {
            if (str.equals("*")) {
                b2 = 2;
            }
            if (b2 == 0) {
            }
        }
        if (!(dValueOf instanceof Double)) {
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
        }
        double dDoubleValue = dValueOf.doubleValue();
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(dDoubleValue) ? Integer.valueOf(dValueOf.intValue()) : Double.valueOf(b(dDoubleValue)));
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String str, Object obj, List<Object> list) {
        if (TextUtils.isEmpty(str)) {
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
        }
        Iterator<String> it = b.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return b(str, obj, list);
            }
        }
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }

    private Double a(Object obj) {
        if (obj == null) {
            return Double.valueOf(0.0d);
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        try {
            return Double.valueOf(Double.parseDouble(String.valueOf(obj)));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private boolean a(double d) {
        return (Double.isNaN(d) || Double.isInfinite(d) || d != Math.floor(d)) ? false : true;
    }

    private double b(double d) {
        return new BigDecimal(d).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
