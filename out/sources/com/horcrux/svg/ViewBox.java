package com.horcrux.svg;

import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes13.dex */
class ViewBox {
    private static final int MOS_MEET = 0;
    private static final int MOS_NONE = 2;
    private static final int MOS_SLICE = 1;

    ViewBox() {
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Matrix getTransform(RectF rectF, RectF rectF2, String str, int i) {
        double d;
        double d2;
        double d3;
        double d4 = rectF.left;
        double d5 = rectF.top;
        double dWidth = rectF.width();
        double dHeight = rectF.height();
        double d6 = rectF2.left;
        double d7 = rectF2.top;
        double dWidth2 = rectF2.width();
        double dHeight2 = rectF2.height();
        double dMax = dWidth2 / dWidth;
        double d8 = dHeight2 / dHeight;
        double d9 = d6 - (d4 * dMax);
        double d10 = d7 - (d5 * d8);
        if (i == 2) {
            dMax = Math.min(dMax, d8);
            if (dMax > 1.0d) {
                d = d9 - (((dWidth2 / dMax) - dWidth) / 2.0d);
                d3 = (dHeight2 / dMax) - dHeight;
            } else {
                d = d9 - ((dWidth2 - (dWidth * dMax)) / 2.0d);
                d3 = dHeight2 - (dHeight * dMax);
            }
            d2 = d10 - (d3 / 2.0d);
            d8 = dMax;
        } else {
            if (!str.equals("none") && i == 0) {
                dMax = Math.min(dMax, d8);
            } else {
                if (!str.equals("none") && i == 1) {
                    dMax = Math.max(dMax, d8);
                }
                double d11 = d6 - (d4 * dMax);
                double d12 = d7 - (d5 * d8);
                if (str.contains("xMid")) {
                    d11 += (dWidth2 - (dWidth * dMax)) / 2.0d;
                }
                if (str.contains("xMax")) {
                    d11 += dWidth2 - (dWidth * dMax);
                }
                d = d11;
                if (str.contains("YMid")) {
                    d12 += (dHeight2 - (dHeight * d8)) / 2.0d;
                }
                d2 = d12;
                if (str.contains("YMax")) {
                    d2 += dHeight2 - (dHeight * d8);
                }
            }
            d8 = dMax;
            double d112 = d6 - (d4 * dMax);
            double d122 = d7 - (d5 * d8);
            if (str.contains("xMid")) {
            }
            if (str.contains("xMax")) {
            }
            d = d112;
            if (str.contains("YMid")) {
            }
            d2 = d122;
            if (str.contains("YMax")) {
            }
        }
        double d13 = d;
        double d14 = d2;
        Matrix matrix = new Matrix();
        matrix.postTranslate((float) d13, (float) d14);
        matrix.preScale((float) dMax, (float) d8);
        return matrix;
    }
}
