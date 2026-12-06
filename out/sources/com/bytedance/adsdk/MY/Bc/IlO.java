package com.bytedance.adsdk.MY.Bc;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.bytedance.adsdk.MY.Bc;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes9.dex */
public class IlO<T> {
    public Float Bc;
    public final Interpolator Cc;
    public PointF DmF;
    public final Interpolator EO;
    private float EV;
    public final T IlO;
    public T MY;
    private final Bc NV;
    private int bWL;
    private float ea;
    private int hp;
    public PointF lEW;
    private float rp;
    public final Interpolator tV;
    public final float vCE;
    private float zPa;

    public IlO(Bc bc, T t, T t2, Interpolator interpolator, float f, Float f2) {
        this.EV = -3987645.8f;
        this.rp = -3987645.8f;
        this.hp = 784923401;
        this.bWL = 784923401;
        this.ea = Float.MIN_VALUE;
        this.zPa = Float.MIN_VALUE;
        this.lEW = null;
        this.DmF = null;
        this.NV = bc;
        this.IlO = t;
        this.MY = t2;
        this.EO = interpolator;
        this.tV = null;
        this.Cc = null;
        this.vCE = f;
        this.Bc = f2;
    }

    public IlO(Bc bc, T t, T t2, Interpolator interpolator, Interpolator interpolator2, float f, Float f2) {
        this.EV = -3987645.8f;
        this.rp = -3987645.8f;
        this.hp = 784923401;
        this.bWL = 784923401;
        this.ea = Float.MIN_VALUE;
        this.zPa = Float.MIN_VALUE;
        this.lEW = null;
        this.DmF = null;
        this.NV = bc;
        this.IlO = t;
        this.MY = t2;
        this.EO = null;
        this.tV = interpolator;
        this.Cc = interpolator2;
        this.vCE = f;
        this.Bc = f2;
    }

    protected IlO(Bc bc, T t, T t2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f, Float f2) {
        this.EV = -3987645.8f;
        this.rp = -3987645.8f;
        this.hp = 784923401;
        this.bWL = 784923401;
        this.ea = Float.MIN_VALUE;
        this.zPa = Float.MIN_VALUE;
        this.lEW = null;
        this.DmF = null;
        this.NV = bc;
        this.IlO = t;
        this.MY = t2;
        this.EO = interpolator;
        this.tV = interpolator2;
        this.Cc = interpolator3;
        this.vCE = f;
        this.Bc = f2;
    }

    public IlO(T t) {
        this.EV = -3987645.8f;
        this.rp = -3987645.8f;
        this.hp = 784923401;
        this.bWL = 784923401;
        this.ea = Float.MIN_VALUE;
        this.zPa = Float.MIN_VALUE;
        this.lEW = null;
        this.DmF = null;
        this.NV = null;
        this.IlO = t;
        this.MY = t;
        this.EO = null;
        this.tV = null;
        this.Cc = null;
        this.vCE = Float.MIN_VALUE;
        this.Bc = Float.valueOf(Float.MAX_VALUE);
    }

    private IlO(T t, T t2) {
        this.EV = -3987645.8f;
        this.rp = -3987645.8f;
        this.hp = 784923401;
        this.bWL = 784923401;
        this.ea = Float.MIN_VALUE;
        this.zPa = Float.MIN_VALUE;
        this.lEW = null;
        this.DmF = null;
        this.NV = null;
        this.IlO = t;
        this.MY = t2;
        this.EO = null;
        this.tV = null;
        this.Cc = null;
        this.vCE = Float.MIN_VALUE;
        this.Bc = Float.valueOf(Float.MAX_VALUE);
    }

    public IlO<T> IlO(T t, T t2) {
        return new IlO<>(t, t2);
    }

    public float EO() {
        Bc bc = this.NV;
        if (bc == null) {
            return 0.0f;
        }
        if (this.ea == Float.MIN_VALUE) {
            this.ea = (this.vCE - bc.vCE()) / this.NV.cl();
        }
        return this.ea;
    }

    public float tV() {
        if (this.NV == null) {
            return 1.0f;
        }
        if (this.zPa == Float.MIN_VALUE) {
            if (this.Bc == null) {
                this.zPa = 1.0f;
            } else {
                this.zPa = EO() + ((this.Bc.floatValue() - this.vCE) / this.NV.cl());
            }
        }
        return this.zPa;
    }

    public boolean Cc() {
        return this.EO == null && this.tV == null && this.Cc == null;
    }

    public boolean IlO(float f) {
        return f >= EO() && f < tV();
    }

    public float vCE() {
        if (this.EV == -3987645.8f) {
            this.EV = ((Float) this.IlO).floatValue();
        }
        return this.EV;
    }

    public float Bc() {
        if (this.rp == -3987645.8f) {
            this.rp = ((Float) this.MY).floatValue();
        }
        return this.rp;
    }

    public int lEW() {
        if (this.hp == 784923401) {
            this.hp = ((Integer) this.IlO).intValue();
        }
        return this.hp;
    }

    public int DmF() {
        if (this.bWL == 784923401) {
            this.bWL = ((Integer) this.MY).intValue();
        }
        return this.bWL;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.IlO + ", endValue=" + this.MY + ", startFrame=" + this.vCE + ", endFrame=" + this.Bc + ", interpolator=" + this.EO + AbstractJsonLexerKt.END_OBJ;
    }
}
