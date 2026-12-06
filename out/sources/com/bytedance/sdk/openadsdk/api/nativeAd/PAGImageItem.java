package com.bytedance.sdk.openadsdk.api.nativeAd;

/* JADX INFO: loaded from: classes9.dex */
public class PAGImageItem {
    private final String EO;
    private final int IlO;
    private final int MY;
    private float tV;

    public PAGImageItem(int i, int i2, String str, float f) {
        this.IlO = i;
        this.MY = i2;
        this.EO = str;
        this.tV = f;
    }

    public PAGImageItem(int i, int i2, String str) {
        this(i, i2, str, 0.0f);
    }

    public int getHeight() {
        return this.IlO;
    }

    public int getWidth() {
        return this.MY;
    }

    public String getImageUrl() {
        return this.EO;
    }

    public float getDuration() {
        return this.tV;
    }
}
