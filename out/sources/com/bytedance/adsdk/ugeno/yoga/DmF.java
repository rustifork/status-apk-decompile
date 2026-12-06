package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes9.dex */
public class DmF {
    public static long IlO(float f, float f2) {
        return ((long) Float.floatToRawIntBits(f2)) | (((long) Float.floatToRawIntBits(f)) << 32);
    }

    public static long IlO(int i, int i2) {
        return IlO(i, i2);
    }
}
