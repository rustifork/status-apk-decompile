package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: OperatorMath.java */
/* JADX INFO: loaded from: classes13.dex */
public class n {
    private static final List<String> b = Arrays.asList(com.mbridge.msdk.config.component.common.util.c.c("841"), com.mbridge.msdk.config.component.common.util.c.c("842"), com.mbridge.msdk.config.component.common.util.c.c("843"), com.mbridge.msdk.config.component.common.util.c.c("844"), com.mbridge.msdk.config.component.common.util.c.c("845"), com.mbridge.msdk.config.component.common.util.c.c("846"), com.mbridge.msdk.config.component.common.util.c.c("847"), com.mbridge.msdk.config.component.common.util.c.c("848"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f7020a;

    public n(com.mbridge.msdk.config.component.common.express.operator.parts.c cVar) {
        this.f7020a = cVar;
    }

    private Object a(double d) {
        return (Double.isNaN(d) || Double.isInfinite(d)) ? Double.valueOf(d) : d == Math.floor(d) ? Integer.valueOf((int) d) : Double.valueOf(b(d));
    }

    private double b(double d) {
        return new BigDecimal(d).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0089 A[Catch: Exception -> 0x016a, TryCatch #2 {Exception -> 0x016a, blocks: (B:43:0x007d, B:45:0x0089, B:47:0x0096, B:49:0x00a2, B:51:0x00af, B:53:0x00bb, B:55:0x00c8, B:57:0x00d4, B:59:0x00e2, B:62:0x00f0, B:63:0x00fd, B:65:0x0102, B:67:0x010e, B:69:0x011b, B:72:0x0129, B:73:0x0136, B:75:0x013b, B:79:0x014b, B:81:0x0160, B:83:0x0165), top: B:92:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096 A[Catch: Exception -> 0x016a, TryCatch #2 {Exception -> 0x016a, blocks: (B:43:0x007d, B:45:0x0089, B:47:0x0096, B:49:0x00a2, B:51:0x00af, B:53:0x00bb, B:55:0x00c8, B:57:0x00d4, B:59:0x00e2, B:62:0x00f0, B:63:0x00fd, B:65:0x0102, B:67:0x010e, B:69:0x011b, B:72:0x0129, B:73:0x0136, B:75:0x013b, B:79:0x014b, B:81:0x0160, B:83:0x0165), top: B:92:0x007d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(String str, Object obj, List<Object> list) {
        double dDoubleValue;
        double dDoubleValue2;
        Object obj2;
        Object obj3;
        if (obj == null) {
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
        }
        try {
            dDoubleValue = obj instanceof Number ? ((Number) obj).doubleValue() : 0.0d;
            try {
                if ((obj instanceof String) && !TextUtils.isEmpty(obj.toString())) {
                    dDoubleValue = Double.parseDouble(obj.toString());
                }
                if (list == null || list.isEmpty()) {
                    dDoubleValue2 = 0.0d;
                    obj3 = null;
                } else {
                    obj3 = list.get(0);
                    try {
                        dDoubleValue2 = obj3 instanceof Number ? ((Number) obj3).doubleValue() : 0.0d;
                        try {
                            if ((obj3 instanceof String) && !TextUtils.isEmpty(obj3.toString())) {
                                dDoubleValue2 = Double.parseDouble(obj3.toString());
                            }
                        } catch (Exception e) {
                            obj2 = obj3;
                            e = e;
                            q0.b("MathOperator", e.getMessage(), e);
                            obj3 = obj2;
                        }
                    } catch (Exception e2) {
                        obj2 = obj3;
                        e = e2;
                        dDoubleValue2 = 0.0d;
                    }
                }
            } catch (Exception e3) {
                e = e3;
                dDoubleValue2 = 0.0d;
                obj2 = null;
                q0.b("MathOperator", e.getMessage(), e);
                obj3 = obj2;
                if (!str.equals(com.mbridge.msdk.config.component.common.util.c.c("841"))) {
                }
            }
        } catch (Exception e4) {
            e = e4;
            dDoubleValue = 0.0d;
            dDoubleValue2 = 0.0d;
        }
        try {
            if (!str.equals(com.mbridge.msdk.config.component.common.util.c.c("841"))) {
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(Math.abs(dDoubleValue)));
            }
            if (str.equals(com.mbridge.msdk.config.component.common.util.c.c("842"))) {
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(Math.ceil(dDoubleValue)));
            }
            if (str.equals(com.mbridge.msdk.config.component.common.util.c.c("843"))) {
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(Math.floor(dDoubleValue)));
            }
            if (str.equals(com.mbridge.msdk.config.component.common.util.c.c("844"))) {
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(Math.round(dDoubleValue)));
            }
            if (str.equals(com.mbridge.msdk.config.component.common.util.c.c("845"))) {
                return obj3 != null ? com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(Math.pow(dDoubleValue, dDoubleValue2))) : com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
            }
            if (str.equals(com.mbridge.msdk.config.component.common.util.c.c("846"))) {
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(Math.sqrt(dDoubleValue)));
            }
            if (str.equals(com.mbridge.msdk.config.component.common.util.c.c("847"))) {
                return obj3 != null ? com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(Math.atan2(dDoubleValue, dDoubleValue2))) : com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
            }
            if (!str.equals(com.mbridge.msdk.config.component.common.util.c.c("848"))) {
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
            }
            if (dDoubleValue2 > 0.0d) {
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Integer.valueOf((int) (Math.random() * ((double) ((int) Math.floor(dDoubleValue2))))));
            }
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
        } catch (Exception e5) {
            q0.b("MathOperator", e5.getMessage());
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
        }
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String str, Object obj, List<Object> list) {
        if (TextUtils.isEmpty(str)) {
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
        }
        if (a(str)) {
            return b(str, obj, list);
        }
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }

    private boolean a(String str) {
        return str.equals(com.mbridge.msdk.config.component.common.util.c.c("841")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("842")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("843")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("844")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("845")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("846")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("847")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("848"));
    }
}
