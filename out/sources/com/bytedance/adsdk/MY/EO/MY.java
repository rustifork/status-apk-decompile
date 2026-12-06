package com.bytedance.adsdk.MY.EO;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    public float Bc;
    public int Cc;
    public int DmF;
    public float EO;
    public boolean EV;
    public String IlO;
    public String MY;
    public float NV;
    public PointF hp;
    public int lEW;
    public PointF rp;
    public IlO tV;
    public float vCE;

    public enum IlO {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public MY(String str, String str2, float f, IlO ilO, int i, float f2, float f3, int i2, int i3, float f4, boolean z, PointF pointF, PointF pointF2) {
        IlO(str, str2, f, ilO, i, f2, f3, i2, i3, f4, z, pointF, pointF2);
    }

    public MY() {
    }

    public void IlO(String str, String str2, float f, IlO ilO, int i, float f2, float f3, int i2, int i3, float f4, boolean z, PointF pointF, PointF pointF2) {
        this.IlO = str;
        this.MY = str2;
        this.EO = f;
        this.tV = ilO;
        this.Cc = i;
        this.vCE = f2;
        this.Bc = f3;
        this.lEW = i2;
        this.DmF = i3;
        this.NV = f4;
        this.EV = z;
        this.rp = pointF;
        this.hp = pointF2;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.IlO.hashCode() * 31) + this.MY.hashCode()) * 31) + this.EO)) * 31) + this.tV.ordinal()) * 31) + this.Cc;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.vCE);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.lEW;
    }
}
