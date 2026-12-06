package com.bytedance.sdk.openadsdk;

/* JADX INFO: loaded from: classes9.dex */
public class TTImage {
    private final String EO;
    private final int IlO;
    private final int MY;
    private double tV;

    public TTImage(int i, int i2, String str, double d) {
        this.IlO = i;
        this.MY = i2;
        this.EO = str;
        this.tV = d;
    }

    public TTImage(int i, int i2, String str) {
        this(i, i2, str, 0.0d);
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

    public double getDuration() {
        return this.tV;
    }

    public boolean isValid() {
        String str;
        return this.IlO > 0 && this.MY > 0 && (str = this.EO) != null && str.length() > 0;
    }
}
