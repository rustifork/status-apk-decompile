package io.bidmachine.rendering.internal.detector.brokencreative.algorithm;

import android.graphics.Bitmap;
import io.bidmachine.rendering.model.BrokenCreativeAlgorithmParams;
import io.bidmachine.util.ColorUtils;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(BrokenCreativeAlgorithmParams algorithmParams) {
        super(algorithmParams);
        Intrinsics.checkNotNullParameter(algorithmParams, "algorithmParams");
    }

    @Override // io.bidmachine.rendering.internal.detector.brokencreative.algorithm.a
    public Boolean a(Bitmap image) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(image, "image");
        Float fA = a(image, a().getThreshold());
        if (fA != null) {
            boolValueOf = Boolean.valueOf(fA.floatValue() <= a().getThreshold());
        } else {
            boolValueOf = null;
        }
        a(fA, boolValueOf);
        return boolValueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Float a(Bitmap bitmap, float f) {
        IntRange intRange;
        float fA;
        int i;
        float fA2;
        int i2 = 1;
        IntRange intRangeUntil = RangesKt.until(1, bitmap.getWidth() - 1);
        IntRange intRangeUntil2 = RangesKt.until(1, bitmap.getHeight() - 1);
        int iCount = CollectionsKt.count(intRangeUntil) * CollectionsKt.count(intRangeUntil2);
        Float f2 = null;
        if (iCount <= 0) {
            return null;
        }
        int[] iArr = new int[bitmap.getWidth()];
        float[] fArr = new float[bitmap.getWidth()];
        float f3 = iCount;
        float f4 = f * f3;
        int first = intRangeUntil2.getFirst();
        int last = intRangeUntil2.getLast();
        int i3 = 0;
        if (first <= last) {
            int i4 = 0;
            int i5 = first;
            while (true) {
                int[] iArr2 = iArr;
                bitmap.getPixels(iArr2, 0, bitmap.getWidth(), 0, i5, bitmap.getWidth(), 1);
                int first2 = intRangeUntil.getFirst();
                int last2 = intRangeUntil.getLast();
                if (first2 <= last2) {
                    Float f5 = f2;
                    while (true) {
                        int iB = b(iArr2[first2]);
                        int iA = a(bitmap, first2, i5 - 1);
                        int iA2 = a(bitmap, first2, i5 + 1);
                        if (i5 == i2) {
                            fA = a(iB, iA);
                        } else {
                            fA = fArr[first2];
                        }
                        fArr[first2] = a(iB, iA2);
                        intRange = intRangeUntil;
                        if (fA + r11 > 0.2d) {
                            i4++;
                            i = i4;
                            if (i <= f4) {
                                if (first2 == last2) {
                                    i4 = i;
                                    break;
                                }
                                first2++;
                                i4 = i;
                                intRangeUntil = intRange;
                                i2 = 1;
                            } else {
                                return Float.valueOf(1.0f);
                            }
                        } else {
                            int iA3 = a(bitmap, first2 - 1, i5);
                            int iA4 = a(bitmap, first2 + 1, i5);
                            if (f5 != null) {
                                fA2 = f5.floatValue();
                            } else {
                                fA2 = a(iB, iA3);
                            }
                            Float fValueOf = Float.valueOf(a(iB, iA4));
                            if (fA2 + r7 > 0.2d) {
                                f5 = fValueOf;
                                i4++;
                                i = i4;
                                if (i <= f4) {
                                }
                            } else {
                                f5 = fValueOf;
                                i = i4;
                                if (i <= f4) {
                                }
                            }
                        }
                    }
                } else {
                    intRange = intRangeUntil;
                }
                if (i5 == last) {
                    i3 = i4;
                    break;
                }
                i5++;
                iArr = iArr2;
                intRangeUntil = intRange;
                i2 = 1;
                f2 = null;
            }
        }
        return Float.valueOf(i3 / f3);
    }

    private final float a(int i, int i2) {
        float fRedToRatio = ColorUtils.redToRatio(i) - ColorUtils.redToRatio(i2);
        float fGreenToRatio = ColorUtils.greenToRatio(i) - ColorUtils.greenToRatio(i2);
        float fBlueToRatio = ColorUtils.blueToRatio(i) - ColorUtils.blueToRatio(i2);
        return (float) Math.sqrt((fRedToRatio * fRedToRatio) + (fGreenToRatio * fGreenToRatio) + (fBlueToRatio * fBlueToRatio));
    }
}
