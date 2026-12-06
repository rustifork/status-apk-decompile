package io.bidmachine.util;

import com.applovin.sdk.AppLovinMediationProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: MathUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0007J \u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0007J#\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\u000eJ#\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010\u000fJ#\u0010\u000b\u001a\u0004\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0011J#\u0010\u000b\u001a\u0004\u0018\u00010\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0002\u0010\u0013J#\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\u000eJ#\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010\u000fJ#\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0011J#\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0002\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0007J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0007J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0007J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lio/bidmachine/util/MathUtils;", "", "()V", "SIN_PI_4", "", "SIN_PI_6", "lerp", "", "start", "end", "fraction", AppLovinMediationProvider.MAX, "first", "second", "(Ljava/lang/Double;Ljava/lang/Double;)Ljava/lang/Double;", "(Ljava/lang/Float;Ljava/lang/Float;)Ljava/lang/Float;", "", "(Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer;", "", "(Ljava/lang/Long;Ljava/lang/Long;)Ljava/lang/Long;", "min", "nonNegative", "value", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MathUtils {
    public static final MathUtils INSTANCE = new MathUtils();
    public static final float SIN_PI_4 = 0.70710677f;
    public static final float SIN_PI_6 = 0.5f;

    @JvmStatic
    public static final double lerp(double start, double end, double fraction) {
        return start + (fraction * (end - start));
    }

    @JvmStatic
    public static final float lerp(float start, float end, float fraction) {
        return start + (fraction * (end - start));
    }

    private MathUtils() {
    }

    @JvmStatic
    public static final Integer min(Integer first, Integer second) {
        if (first == null) {
            return second;
        }
        first.intValue();
        if (second == null) {
            return first;
        }
        second.intValue();
        return Integer.valueOf(Math.min(first.intValue(), second.intValue()));
    }

    @JvmStatic
    public static final Long min(Long first, Long second) {
        if (first == null) {
            return second;
        }
        first.longValue();
        if (second == null) {
            return first;
        }
        second.longValue();
        return Long.valueOf(Math.min(first.longValue(), second.longValue()));
    }

    @JvmStatic
    public static final Float min(Float first, Float second) {
        if (first == null) {
            return second;
        }
        first.floatValue();
        if (second == null) {
            return first;
        }
        second.floatValue();
        return Float.valueOf(Math.min(first.floatValue(), second.floatValue()));
    }

    @JvmStatic
    public static final Double min(Double first, Double second) {
        if (first == null) {
            return second;
        }
        first.doubleValue();
        if (second == null) {
            return first;
        }
        second.doubleValue();
        return Double.valueOf(Math.min(first.doubleValue(), second.doubleValue()));
    }

    @JvmStatic
    public static final Integer max(Integer first, Integer second) {
        if (first == null) {
            return second;
        }
        first.intValue();
        if (second == null) {
            return first;
        }
        second.intValue();
        return Integer.valueOf(Math.max(first.intValue(), second.intValue()));
    }

    @JvmStatic
    public static final Long max(Long first, Long second) {
        if (first == null) {
            return second;
        }
        first.longValue();
        if (second == null) {
            return first;
        }
        second.longValue();
        return Long.valueOf(Math.max(first.longValue(), second.longValue()));
    }

    @JvmStatic
    public static final Float max(Float first, Float second) {
        if (first == null) {
            return second;
        }
        first.floatValue();
        if (second == null) {
            return first;
        }
        second.floatValue();
        return Float.valueOf(Math.max(first.floatValue(), second.floatValue()));
    }

    @JvmStatic
    public static final Double max(Double first, Double second) {
        if (first == null) {
            return second;
        }
        first.doubleValue();
        if (second == null) {
            return first;
        }
        second.doubleValue();
        return Double.valueOf(Math.max(first.doubleValue(), second.doubleValue()));
    }

    @JvmStatic
    public static final int nonNegative(int value) {
        return MathUtilsKt.nonNegative(value);
    }

    @JvmStatic
    public static final long nonNegative(long value) {
        return MathUtilsKt.nonNegative(value);
    }

    @JvmStatic
    public static final float nonNegative(float value) {
        return MathUtilsKt.nonNegative(value);
    }

    @JvmStatic
    public static final double nonNegative(double value) {
        return MathUtilsKt.nonNegative(value);
    }
}
