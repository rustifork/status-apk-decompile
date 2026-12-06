package com.bytedance.adsdk.MY.Bc;

import io.bidmachine.iab.vast.tags.VastAttributes;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    private float IlO;
    private float MY;

    public EO(float f, float f2) {
        this.IlO = f;
        this.MY = f2;
    }

    public EO() {
        this(1.0f, 1.0f);
    }

    public float IlO() {
        return this.IlO;
    }

    public float MY() {
        return this.MY;
    }

    public void IlO(float f, float f2) {
        this.IlO = f;
        this.MY = f2;
    }

    public boolean MY(float f, float f2) {
        return this.IlO == f && this.MY == f2;
    }

    public String toString() {
        return IlO() + VastAttributes.HORIZONTAL_POSITION + MY();
    }
}
