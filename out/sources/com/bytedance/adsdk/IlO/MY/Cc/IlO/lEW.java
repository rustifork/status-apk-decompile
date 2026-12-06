package com.bytedance.adsdk.IlO.MY.Cc.IlO;

/* JADX INFO: loaded from: classes9.dex */
public class lEW {
    private static Object IlO(int i, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Integer.valueOf(i + number.intValue());
        }
        if (number instanceof Long) {
            return Long.valueOf(((long) i) + number.longValue());
        }
        if (number instanceof Float) {
            return Float.valueOf(i + number.floatValue());
        }
        if (number instanceof Double) {
            return Double.valueOf(((double) i) + number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    private static Object IlO(long j, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Long.valueOf(j + ((long) number.intValue()));
        }
        if (number instanceof Long) {
            return Long.valueOf(j + number.longValue());
        }
        if (number instanceof Float) {
            return Float.valueOf(j + number.floatValue());
        }
        if (number instanceof Double) {
            return Double.valueOf(j + number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    private static Object IlO(float f, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Float.valueOf(f + number.intValue());
        }
        if (number instanceof Long) {
            return Float.valueOf(f + number.longValue());
        }
        if (number instanceof Float) {
            return Float.valueOf(f + number.floatValue());
        }
        if (number instanceof Double) {
            return Double.valueOf(((double) f) + number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    private static Object IlO(double d, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Double.valueOf(d + ((double) number.intValue()));
        }
        if (number instanceof Long) {
            return Double.valueOf(d + number.longValue());
        }
        if (number instanceof Float) {
            return Double.valueOf(d + ((double) number.floatValue()));
        }
        if (number instanceof Double) {
            return Double.valueOf(d + number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    public static Object IlO(Number number, Number number2) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return IlO(number.intValue(), number2);
        }
        if (number instanceof Long) {
            return IlO(number.longValue(), number2);
        }
        if (number instanceof Float) {
            return IlO(number.floatValue(), number2);
        }
        if (number instanceof Double) {
            return IlO(number.doubleValue(), number2);
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }
}
