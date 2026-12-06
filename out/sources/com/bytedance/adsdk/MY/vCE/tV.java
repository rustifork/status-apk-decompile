package com.bytedance.adsdk.MY.vCE;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    private float IlO;
    private int MY;

    public void IlO(float f) {
        float f2 = this.IlO + f;
        this.IlO = f2;
        int i = this.MY + 1;
        this.MY = i;
        if (i == Integer.MAX_VALUE) {
            this.IlO = f2 / 2.0f;
            this.MY = i / 2;
        }
    }
}
