package com.bytedance.adsdk.ugeno.DmF.tV;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.IlO.Cc;
import com.bytedance.adsdk.ugeno.IlO.vCE;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.tV;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends ImageView implements Cc, IAnimation {
    static final /* synthetic */ boolean MY = true;
    private vCE AXM;
    private ColorStateList Bc;
    private final float[] Cc;
    private ColorFilter DmF;
    private float EO;
    private Drawable EV;
    private boolean NV;
    private boolean bWL;
    private Shader.TileMode cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private ImageView.ScaleType f5334cl;
    private int ea;
    private Shader.TileMode es;
    private boolean hp;
    private float lEW;
    private boolean rp;
    private Drawable vCE;
    private tV xF;
    private int zPa;
    public static final Shader.TileMode IlO = Shader.TileMode.CLAMP;
    private static final ImageView.ScaleType[] tV = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    public IlO(Context context) {
        super(context);
        this.Cc = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.Bc = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.lEW = 0.0f;
        this.DmF = null;
        this.NV = false;
        this.rp = false;
        this.hp = false;
        this.bWL = false;
        Shader.TileMode tileMode = IlO;
        this.cL = tileMode;
        this.es = tileMode;
        this.AXM = new vCE(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f5334cl;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!MY && scaleType == null) {
            throw new AssertionError();
        }
        if (this.f5334cl != scaleType) {
            this.f5334cl = scaleType;
            int i = AnonymousClass1.IlO[scaleType.ordinal()];
            if (i == 1 || i == 2 || i == 3 || i == 4) {
                super.setScaleType(scaleType);
            } else {
                super.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            EO();
            IlO(false);
            invalidate();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.DmF.tV.IlO$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            IlO = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IlO[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IlO[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                IlO[ImageView.ScaleType.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                IlO[ImageView.ScaleType.CENTER_CROP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                IlO[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.ea = 0;
        this.EV = MY.IlO(drawable);
        EO();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.ea = 0;
        this.EV = MY.IlO(bitmap);
        EO();
        super.setImageDrawable(this.EV);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        if (this.ea != i) {
            this.ea = i;
            this.EV = IlO();
            EO();
            super.setImageDrawable(this.EV);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    private Drawable IlO() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.ea;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.ea, e);
                this.ea = 0;
            }
        }
        return MY.IlO(drawable);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        if (this.zPa != i) {
            this.zPa = i;
            Drawable drawableMY = MY();
            this.vCE = drawableMY;
            setBackgroundDrawable(drawableMY);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        ColorDrawable colorDrawable = new ColorDrawable(i);
        this.vCE = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    private Drawable MY() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.zPa;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.zPa, e);
                this.zPa = 0;
            }
        }
        return MY.IlO(drawable);
    }

    private void EO() {
        IlO(this.EV, this.f5334cl);
    }

    private void IlO(boolean z) {
        if (this.bWL) {
            if (z) {
                this.vCE = MY.IlO(this.vCE);
            }
            IlO(this.vCE, ImageView.ScaleType.FIT_XY);
        }
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.DmF != colorFilter) {
            this.DmF = colorFilter;
            this.rp = true;
            this.NV = true;
            tV();
            invalidate();
        }
    }

    private void tV() {
        Drawable drawable = this.EV;
        if (drawable == null || !this.NV) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.EV = drawableMutate;
        if (this.rp) {
            drawableMutate.setColorFilter(this.DmF);
        }
    }

    private void IlO(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof MY) {
            MY my = (MY) drawable;
            my.IlO(scaleType).IlO(this.lEW).IlO(this.Bc).IlO(this.hp).IlO(this.cL).MY(this.es);
            float[] fArr = this.Cc;
            if (fArr != null) {
                my.IlO(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            tV();
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                IlO(layerDrawable.getDrawable(i), scaleType);
            }
        }
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.vCE = drawable;
        IlO(true);
        super.setBackgroundDrawable(this.vCE);
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float fMax = 0.0f;
        for (float f : this.Cc) {
            fMax = Math.max(f, fMax);
        }
        return fMax;
    }

    public void setCornerRadiusDimen(int i) {
        float dimension = getResources().getDimension(i);
        IlO(dimension, dimension, dimension, dimension);
    }

    public void setCornerRadius(float f) {
        IlO(f, f, f, f);
    }

    public void IlO(float f, float f2, float f3, float f4) {
        float[] fArr = this.Cc;
        if (fArr[0] == f && fArr[1] == f2 && fArr[2] == f4 && fArr[3] == f3) {
            return;
        }
        fArr[0] = f;
        fArr[1] = f2;
        fArr[3] = f3;
        fArr[2] = f4;
        EO();
        IlO(false);
        invalidate();
    }

    public float getBorderWidth() {
        return this.lEW;
    }

    public void setBorderWidth(int i) {
        setBorderWidth(getResources().getDimension(i));
    }

    public void setBorderWidth(float f) {
        if (this.lEW == f) {
            return;
        }
        this.lEW = f;
        EO();
        IlO(false);
        invalidate();
    }

    public int getBorderColor() {
        return this.Bc.getDefaultColor();
    }

    public void setBorderColor(int i) {
        setBorderColor(ColorStateList.valueOf(i));
    }

    public ColorStateList getBorderColors() {
        return this.Bc;
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.Bc.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        }
        this.Bc = colorStateList;
        EO();
        IlO(false);
        if (this.lEW > 0.0f) {
            invalidate();
        }
    }

    public void setOval(boolean z) {
        this.hp = z;
        EO();
        IlO(false);
        invalidate();
    }

    public Shader.TileMode getTileModeX() {
        return this.cL;
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.cL == tileMode) {
            return;
        }
        this.cL = tileMode;
        EO();
        IlO(false);
        invalidate();
    }

    public Shader.TileMode getTileModeY() {
        return this.es;
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.es == tileMode) {
            return;
        }
        this.es = tileMode;
        EO();
        IlO(false);
        invalidate();
    }

    public void IlO(tV tVVar) {
        this.xF = tVVar;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        tV tVVar = this.xF;
        if (tVVar != null) {
            int[] iArrIlO = tVVar.IlO(i, i2);
            super.onMeasure(iArrIlO[0], iArrIlO[1]);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tV tVVar = this.xF;
        if (tVVar != null) {
            tVVar.IlO(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        tV tVVar = this.xF;
        if (tVVar != null) {
            tVVar.IlO(canvas, this);
            this.xF.IlO(canvas);
        }
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        tV tVVar = this.xF;
        if (tVVar != null) {
            tVVar.MY(canvas);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        tV tVVar = this.xF;
        if (tVVar != null) {
            tVVar.MY(i, i2, i3, i3);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        tV tVVar = this.xF;
        if (tVVar != null) {
            tVVar.Bc();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tV tVVar = this.xF;
        if (tVVar != null) {
            tVVar.lEW();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.EO;
    }

    public void setShine(float f) {
        vCE vce = this.AXM;
        if (vce != null) {
            vce.EO(f);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc
    public float getShine() {
        return this.AXM.getShine();
    }

    public void setStretch(float f) {
        vCE vce = this.AXM;
        if (vce != null) {
            vce.tV(f);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc
    public float getStretch() {
        return this.AXM.getStretch();
    }

    public void setRubIn(float f) {
        vCE vce = this.AXM;
        if (vce != null) {
            vce.Cc(f);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.IlO.Cc
    public float getRubIn() {
        return this.AXM.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float f) {
        this.EO = f;
        vCE vce = this.AXM;
        if (vce != null) {
            vce.MY(f);
        }
        postInvalidate();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void setBorderRadius(float f) {
        vCE vce = this.AXM;
        if (vce != null) {
            vce.IlO(f);
        }
    }

    public float getBorderRadius() {
        return this.AXM.IlO();
    }
}
