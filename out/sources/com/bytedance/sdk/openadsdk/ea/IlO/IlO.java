package com.bytedance.sdk.openadsdk.ea.IlO;

import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    float Bc;
    float Cc;
    float DmF;
    float EO;
    float EV;
    String IlO;
    int MY;
    int NV;
    int bWL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    int f5409cl;
    String ea;
    float hp;
    float lEW;
    float rp;
    float tV;
    int vCE;
    float zPa;
    int cL = -1;
    String es = "";

    public int IlO() {
        return this.cL;
    }

    public void IlO(int i) {
        this.cL = i;
    }

    public String MY() {
        return this.es;
    }

    public void IlO(String str) {
        this.es = str;
    }

    public String EO() {
        return this.IlO;
    }

    public void MY(String str) {
        this.IlO = str;
    }

    public int tV() {
        return this.MY;
    }

    public void MY(int i) {
        this.MY = i;
    }

    public float Cc() {
        return this.EO;
    }

    public void IlO(float f) {
        this.EO = f;
    }

    public float vCE() {
        return this.tV;
    }

    public void MY(float f) {
        this.tV = f;
    }

    public float Bc() {
        return this.Cc;
    }

    public void EO(float f) {
        this.Cc = f;
    }

    public int lEW() {
        return this.vCE;
    }

    public void EO(int i) {
        this.vCE = i;
    }

    public float DmF() {
        return this.Bc;
    }

    public void tV(float f) {
        this.Bc = f;
    }

    public float NV() {
        return this.lEW;
    }

    public void Cc(float f) {
        this.lEW = f;
    }

    public float EV() {
        return this.DmF;
    }

    public void vCE(float f) {
        this.DmF = f;
    }

    public int rp() {
        return this.NV;
    }

    public void tV(int i) {
        this.NV = i;
    }

    public float hp() {
        return this.EV;
    }

    public void Bc(float f) {
        this.EV = f;
    }

    public float bWL() {
        return this.rp;
    }

    public void lEW(float f) {
        this.rp = f;
    }

    public BigDecimal ea() {
        return new BigDecimal(this.hp).setScale(3, RoundingMode.HALF_UP);
    }

    public void DmF(float f) {
        this.hp = f;
    }

    public int zPa() {
        return this.bWL;
    }

    public void Cc(int i) {
        this.bWL = i;
    }

    public String cl() {
        return this.ea;
    }

    public void EO(String str) {
        this.ea = str;
    }

    public float cL() {
        return this.zPa;
    }

    public void NV(float f) {
        this.zPa = f;
    }

    public int es() {
        return this.f5409cl;
    }

    public void vCE(int i) {
        this.f5409cl = i;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.ea.IlO.IlO$IlO, reason: collision with other inner class name */
    public static class C0297IlO {
        IlO IlO = new IlO();

        public C0297IlO IlO(String str) {
            this.IlO.MY(str);
            return this;
        }

        public C0297IlO IlO(int i) {
            this.IlO.MY(i);
            return this;
        }

        public C0297IlO IlO(float f) {
            this.IlO.IlO(f);
            return this;
        }

        public C0297IlO MY(float f) {
            this.IlO.MY(f);
            return this;
        }

        public C0297IlO EO(float f) {
            this.IlO.EO(f);
            return this;
        }

        public C0297IlO tV(float f) {
            this.IlO.tV(f);
            return this;
        }

        public C0297IlO Cc(float f) {
            this.IlO.Cc(f);
            return this;
        }

        public C0297IlO vCE(float f) {
            this.IlO.vCE(f);
            return this;
        }

        public C0297IlO Bc(float f) {
            this.IlO.Bc(f);
            return this;
        }

        public C0297IlO lEW(float f) {
            this.IlO.lEW(f);
            return this;
        }

        public C0297IlO DmF(float f) {
            this.IlO.DmF(f);
            return this;
        }

        public C0297IlO MY(int i) {
            this.IlO.Cc(i);
            return this;
        }

        public C0297IlO MY(String str) {
            this.IlO.EO(str);
            return this;
        }

        public C0297IlO NV(float f) {
            this.IlO.NV(f);
            return this;
        }

        public C0297IlO EO(int i) {
            this.IlO.vCE(i);
            return this;
        }

        public IlO IlO() {
            return this.IlO;
        }
    }
}
