package com.bytedance.adsdk.MY.vCE;

import android.view.Choreographer;
import com.bytedance.adsdk.MY.Bc;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends IlO implements Choreographer.FrameCallback {
    private Bc NV;
    private float MY = 1.0f;
    private boolean EO = false;
    private long tV = 0;
    private float Cc = 0.0f;
    private float vCE = 0.0f;
    private int Bc = 0;
    private float lEW = -2.1474836E9f;
    private float DmF = 2.1474836E9f;
    protected boolean IlO = false;
    private boolean EV = false;

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(vCE());
    }

    public float vCE() {
        Bc bc = this.NV;
        if (bc == null) {
            return 0.0f;
        }
        return (this.vCE - bc.vCE()) / (this.NV.Bc() - this.NV.vCE());
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fEa;
        float fZPa;
        float fEa2;
        if (this.NV == null) {
            return 0.0f;
        }
        if (xF()) {
            fEa = zPa() - this.vCE;
            fZPa = zPa();
            fEa2 = ea();
        } else {
            fEa = this.vCE - ea();
            fZPa = zPa();
            fEa2 = ea();
        }
        return fEa / (fZPa - fEa2);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        Bc bc = this.NV;
        if (bc == null) {
            return 0L;
        }
        return (long) bc.Cc();
    }

    public float Bc() {
        return this.vCE;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.IlO;
    }

    public void EO(boolean z) {
        this.EV = z;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        cl();
        if (this.NV == null || !isRunning()) {
            return;
        }
        com.bytedance.adsdk.MY.Cc.IlO("LottieValueAnimator#doFrame");
        float fEs = (this.tV != 0 ? j - r1 : 0L) / es();
        float f = this.Cc;
        if (xF()) {
            fEs = -fEs;
        }
        float f2 = f + fEs;
        boolean zEO = Cc.EO(f2, ea(), zPa());
        float f3 = this.Cc;
        float fMY = Cc.MY(f2, ea(), zPa());
        this.Cc = fMY;
        if (this.EV) {
            fMY = (float) Math.floor(fMY);
        }
        this.vCE = fMY;
        this.tV = j;
        if (!this.EV || this.Cc != f3) {
            EO();
        }
        if (!zEO) {
            if (getRepeatCount() != -1 && this.Bc >= getRepeatCount()) {
                float fEa = this.MY < 0.0f ? ea() : zPa();
                this.Cc = fEa;
                this.vCE = fEa;
                cL();
                MY(xF());
            } else {
                IlO();
                this.Bc++;
                if (getRepeatMode() == 2) {
                    this.EO = !this.EO;
                    DmF();
                } else {
                    float fZPa = xF() ? zPa() : ea();
                    this.Cc = fZPa;
                    this.vCE = fZPa;
                }
                this.tV = j;
            }
        }
        AXM();
        com.bytedance.adsdk.MY.Cc.MY("LottieValueAnimator#doFrame");
    }

    private float es() {
        Bc bc = this.NV;
        if (bc == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / bc.rp()) / Math.abs(this.MY);
    }

    public void lEW() {
        this.NV = null;
        this.lEW = -2.1474836E9f;
        this.DmF = 2.1474836E9f;
    }

    public void IlO(Bc bc) {
        boolean z = this.NV == null;
        this.NV = bc;
        if (z) {
            IlO(Math.max(this.lEW, bc.vCE()), Math.min(this.DmF, bc.Bc()));
        } else {
            IlO((int) bc.vCE(), (int) bc.Bc());
        }
        float f = this.vCE;
        this.vCE = 0.0f;
        this.Cc = 0.0f;
        IlO((int) f);
        EO();
    }

    public void IlO(float f) {
        if (this.Cc == f) {
            return;
        }
        float fMY = Cc.MY(f, ea(), zPa());
        this.Cc = fMY;
        if (this.EV) {
            fMY = (float) Math.floor(fMY);
        }
        this.vCE = fMY;
        this.tV = 0L;
        EO();
    }

    public void IlO(int i) {
        IlO(i, (int) this.DmF);
    }

    public void MY(float f) {
        IlO(this.lEW, f);
    }

    public void IlO(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
        }
        Bc bc = this.NV;
        float fVCE = bc == null ? -3.4028235E38f : bc.vCE();
        Bc bc2 = this.NV;
        float fBc = bc2 == null ? Float.MAX_VALUE : bc2.Bc();
        float fMY = Cc.MY(f, fVCE, fBc);
        float fMY2 = Cc.MY(f2, fVCE, fBc);
        if (fMY == this.lEW && fMY2 == this.DmF) {
            return;
        }
        this.lEW = fMY;
        this.DmF = fMY2;
        IlO((int) Cc.MY(this.vCE, fMY, fMY2));
    }

    public void DmF() {
        EO(-NV());
    }

    public void EO(float f) {
        this.MY = f;
    }

    public float NV() {
        return this.MY;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.EO) {
            return;
        }
        this.EO = false;
        DmF();
    }

    public void EV() {
        this.IlO = true;
        IlO(xF());
        IlO((int) (xF() ? zPa() : ea()));
        this.tV = 0L;
        this.Bc = 0;
        cl();
    }

    public void rp() {
        cL();
        MY(xF());
    }

    public void hp() {
        cL();
        tV();
    }

    public void bWL() {
        this.IlO = true;
        cl();
        this.tV = 0L;
        if (xF() && Bc() == ea()) {
            IlO(zPa());
        } else if (!xF() && Bc() == zPa()) {
            IlO(ea());
        }
        Cc();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        MY();
        cL();
    }

    private boolean xF() {
        return NV() < 0.0f;
    }

    public float ea() {
        Bc bc = this.NV;
        if (bc == null) {
            return 0.0f;
        }
        float f = this.lEW;
        return f == -2.1474836E9f ? bc.vCE() : f;
    }

    public float zPa() {
        Bc bc = this.NV;
        if (bc == null) {
            return 0.0f;
        }
        float f = this.DmF;
        return f == 2.1474836E9f ? bc.Bc() : f;
    }

    @Override // com.bytedance.adsdk.MY.vCE.IlO
    void MY() {
        super.MY();
        MY(xF());
    }

    protected void cl() {
        if (isRunning()) {
            tV(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    protected void cL() {
        tV(true);
    }

    protected void tV(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.IlO = false;
        }
    }

    private void AXM() {
        if (this.NV == null) {
            return;
        }
        float f = this.vCE;
        if (f < this.lEW || f > this.DmF) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.lEW), Float.valueOf(this.DmF), Float.valueOf(this.vCE)));
        }
    }
}
