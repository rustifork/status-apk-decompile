package io.bidmachine.util;

import kotlin.Metadata;

/* JADX INFO: compiled from: ColorUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0007\u001a\u0016\u0010\u0002\u001a\u00020\u0003*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0001H\u0007\u001a\f\u0010\u0006\u001a\u00020\u0003*\u00020\u0001H\u0007\u001a\f\u0010\u0007\u001a\u00020\u0003*\u00020\u0001H\u0007\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0001H\u0007\u001a\f\u0010\t\u001a\u00020\u0003*\u00020\u0001H\u0007\u001a\f\u0010\n\u001a\u00020\u0001*\u00020\u0001H\u0007\u001a\f\u0010\u000b\u001a\u00020\u0003*\u00020\u0001H\u0007\u001a\n\u0010\f\u001a\u00020\u0001*\u00020\u0003¨\u0006\r"}, d2 = {"alpha", "", "alphaToRatio", "", "accuracy", "blue", "blueToRatio", "brightness", "green", "greenToRatio", "red", "redToRatio", "toColorInt", "bidmachine-android-sdk_bd_3_7_1"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ColorUtilsKt {
    public static final int toColorInt(float f) {
        return (int) ((f * 255.0f) + 0.5f);
    }

    public static final float brightness(int i) {
        return Math.max(redToRatio(i), Math.max(greenToRatio(i), blueToRatio(i)));
    }

    public static final int alpha(int i) {
        return ColorUtils.alpha(i);
    }

    public static final float alphaToRatio(int i, float f) {
        return ColorUtils.alphaToRatio(i, f);
    }

    public static /* synthetic */ float alphaToRatio$default(int i, float f, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = 0.0f;
        }
        return alphaToRatio(i, f);
    }

    public static final int red(int i) {
        return ColorUtils.red(i);
    }

    public static final float redToRatio(int i) {
        return ColorUtils.redToRatio(i);
    }

    public static final int green(int i) {
        return ColorUtils.green(i);
    }

    public static final float greenToRatio(int i) {
        return ColorUtils.greenToRatio(i);
    }

    public static final int blue(int i) {
        return ColorUtils.blue(i);
    }

    public static final float blueToRatio(int i) {
        return ColorUtils.blueToRatio(i);
    }
}
