package com.bytedance.adsdk.MY.vCE;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    private static float IlO(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    private static float MY(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static int IlO(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        float f2 = ((i >> 24) & 255) / 255.0f;
        float fMY = MY(((i >> 16) & 255) / 255.0f);
        float fMY2 = MY(((i >> 8) & 255) / 255.0f);
        float fMY3 = MY((i & 255) / 255.0f);
        float fMY4 = MY(((i2 >> 16) & 255) / 255.0f);
        float f3 = f2 + (((((i2 >> 24) & 255) / 255.0f) - f2) * f);
        float fMY5 = fMY2 + ((MY(((i2 >> 8) & 255) / 255.0f) - fMY2) * f);
        float fMY6 = fMY3 + (f * (MY((i2 & 255) / 255.0f) - fMY3));
        return (Math.round(IlO(fMY + ((fMY4 - fMY) * f)) * 255.0f) << 16) | (Math.round(f3 * 255.0f) << 24) | (Math.round(IlO(fMY5) * 255.0f) << 8) | Math.round(IlO(fMY6) * 255.0f);
    }
}
