package com.bytedance.adsdk.MY.EO.MY;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    private final float[] IlO;
    private final int[] MY;

    public tV(float[] fArr, int[] iArr) {
        this.IlO = fArr;
        this.MY = iArr;
    }

    public float[] IlO() {
        return this.IlO;
    }

    public int[] MY() {
        return this.MY;
    }

    public int EO() {
        return this.MY.length;
    }

    public void IlO(tV tVVar, tV tVVar2, float f) {
        if (tVVar.MY.length != tVVar2.MY.length) {
            throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + tVVar.MY.length + " vs " + tVVar2.MY.length + ")");
        }
        for (int i = 0; i < tVVar.MY.length; i++) {
            this.IlO[i] = com.bytedance.adsdk.MY.vCE.Cc.IlO(tVVar.IlO[i], tVVar2.IlO[i], f);
            this.MY[i] = com.bytedance.adsdk.MY.vCE.MY.IlO(f, tVVar.MY[i], tVVar2.MY[i]);
        }
    }

    public tV IlO(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            iArr[i] = IlO(fArr[i]);
        }
        return new tV(fArr, iArr);
    }

    private int IlO(float f) {
        int iBinarySearch = Arrays.binarySearch(this.IlO, f);
        if (iBinarySearch >= 0) {
            return this.MY[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        if (i == 0) {
            return this.MY[0];
        }
        int[] iArr = this.MY;
        if (i == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.IlO;
        int i2 = i - 1;
        float f2 = fArr[i2];
        return com.bytedance.adsdk.MY.vCE.MY.IlO((f - f2) / (fArr[i] - f2), iArr[i2], iArr[i]);
    }
}
