package com.bytedance.adsdk.MY.vCE;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.MY.EO.MY.bWL;

/* JADX INFO: loaded from: classes9.dex */
public class Cc {
    private static final PointF IlO = new PointF();

    public static boolean EO(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static float IlO(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    public static int IlO(int i, int i2, float f) {
        return (int) (i + (f * (i2 - i)));
    }

    public static PointF IlO(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static void IlO(bWL bwl, Path path) {
        Path path2;
        path.reset();
        PointF pointFIlO = bwl.IlO();
        path.moveTo(pointFIlO.x, pointFIlO.y);
        IlO.set(pointFIlO.x, pointFIlO.y);
        int i = 0;
        while (i < bwl.EO().size()) {
            com.bytedance.adsdk.MY.EO.IlO ilO = bwl.EO().get(i);
            PointF pointFIlO2 = ilO.IlO();
            PointF pointFMY = ilO.MY();
            PointF pointFEO = ilO.EO();
            PointF pointF = IlO;
            if (pointFIlO2.equals(pointF) && pointFMY.equals(pointFEO)) {
                path.lineTo(pointFEO.x, pointFEO.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointFIlO2.x, pointFIlO2.y, pointFMY.x, pointFMY.y, pointFEO.x, pointFEO.y);
            }
            pointF.set(pointFEO.x, pointFEO.y);
            i++;
            path = path2;
        }
        Path path3 = path;
        if (bwl.MY()) {
            path3.close();
        }
    }

    static int IlO(float f, float f2) {
        return IlO((int) f, (int) f2);
    }

    private static int IlO(int i, int i2) {
        return i - (i2 * MY(i, i2));
    }

    private static int MY(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    public static int IlO(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    public static float MY(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }
}
