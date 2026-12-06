package com.bytedance.sdk.component.adexpress.vCE;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes9.dex */
public class hp extends ImageView {
    private float Bc;
    private boolean Cc;
    private float DmF;
    private int EO;
    private int EV;
    private Movie IlO;
    private long MY;
    private int NV;
    private boolean bWL;
    private boolean hp;
    private float lEW;
    private volatile boolean rp;
    private AnimatedImageDrawable tV;
    private boolean vCE;

    public hp(Context context) {
        super(context);
        this.Cc = Build.VERSION.SDK_INT >= 28;
        this.vCE = false;
        this.hp = true;
        this.bWL = true;
        IlO();
    }

    void IlO() {
        if (this.Cc) {
            return;
        }
        setLayerType(1, null);
    }

    private void setDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        setImageDrawable(drawable);
        if (Build.VERSION.SDK_INT >= 28 && (drawable instanceof AnimatedImageDrawable)) {
            AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) drawable;
            this.tV = animatedImageDrawable;
            if (!this.rp) {
                animatedImageDrawable.start();
            }
            if (!this.bWL) {
                animatedImageDrawable.setRepeatCount(0);
            }
        }
        MY();
    }

    public void setRepeatConfig(boolean z) {
        AnimatedImageDrawable animatedImageDrawable;
        this.bWL = z;
        if (z) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 28 || (animatedImageDrawable = this.tV) == null) {
                return;
            }
            animatedImageDrawable.setRepeatCount(0);
        } catch (Exception unused) {
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        Movie movie;
        int size;
        int size2;
        super.onMeasure(i, i2);
        if (this.Cc || (movie = this.IlO) == null) {
            return;
        }
        int iWidth = movie.width();
        int iHeight = this.IlO.height();
        float fMax = 1.0f / Math.max((View.MeasureSpec.getMode(i) == 0 || iWidth <= (size2 = View.MeasureSpec.getSize(i))) ? 1.0f : iWidth / size2, (View.MeasureSpec.getMode(i2) == 0 || iHeight <= (size = View.MeasureSpec.getSize(i2))) ? 1.0f : iHeight / size);
        this.DmF = fMax;
        int i3 = (int) (iWidth * fMax);
        this.NV = i3;
        int i4 = (int) (iHeight * fMax);
        this.EV = i4;
        setMeasuredDimension(i3, i4);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.IlO != null && !this.Cc) {
            this.Bc = (getWidth() - this.NV) / 2.0f;
            this.lEW = (getHeight() - this.EV) / 2.0f;
        }
        this.hp = getVisibility() == 0;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.IlO != null && !this.Cc) {
            try {
                if (!this.rp) {
                    EO();
                    IlO(canvas);
                    MY();
                    return;
                }
                IlO(canvas);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        super.onDraw(canvas);
    }

    private void MY() {
        if (this.IlO == null || this.Cc || !this.hp) {
            return;
        }
        postInvalidateOnAnimation();
    }

    private void EO() {
        if (this.IlO == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.MY == 0) {
            this.MY = jUptimeMillis;
        }
        int iDuration = this.IlO.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        if (!this.bWL && Math.abs(iDuration - this.EO) < 60) {
            this.EO = iDuration;
            this.rp = true;
        } else {
            this.EO = (int) ((jUptimeMillis - this.MY) % ((long) iDuration));
        }
    }

    private void IlO(Canvas canvas) {
        Movie movie = this.IlO;
        if (movie == null) {
            return;
        }
        movie.setTime(this.EO);
        float f = this.DmF;
        if (f == 0.0f) {
            canvas.scale(1.0f, 1.0f);
            this.IlO.draw(canvas, 0.0f, 0.0f);
        } else {
            canvas.scale(f, f);
            Movie movie2 = this.IlO;
            float f2 = this.Bc;
            float f3 = this.DmF;
            movie2.draw(canvas, f2 / f3, this.lEW / f3);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (this.IlO != null) {
            this.hp = i == 1;
            MY();
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (this.IlO != null) {
            this.hp = i == 0;
            MY();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.IlO != null) {
            this.hp = i == 0;
            MY();
        }
    }
}
