package com.bytedance.adsdk.ugeno.DmF.Cc;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import com.bytedance.adsdk.ugeno.Bc.lEW;
import com.bytedance.adsdk.ugeno.tV;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends FrameLayout {
    private Context Bc;
    private LinearLayout Cc;
    private double EO;
    private float IlO;
    private float MY;
    private tV lEW;
    private float tV;
    private LinearLayout vCE;

    public IlO(Context context) {
        super(context);
        this.Bc = context;
        this.Cc = new LinearLayout(context);
        this.vCE = new LinearLayout(context);
        this.Cc.setOrientation(0);
        this.Cc.setGravity(GravityCompat.START);
        this.vCE.setOrientation(0);
        this.vCE.setGravity(GravityCompat.START);
    }

    public void IlO(double d, int i, int i2, float f, int i3) {
        removeAllViews();
        this.Cc.removeAllViews();
        this.vCE.removeAllViews();
        this.IlO = (int) lEW.IlO(this.Bc, f);
        this.MY = (int) lEW.IlO(this.Bc, f);
        this.EO = d;
        this.tV = i3;
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setImageResource(com.bytedance.adsdk.ugeno.Bc.tV.IlO(this.Bc, "tt_ugen_rating_star"));
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            this.vCE.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageResource(com.bytedance.adsdk.ugeno.Bc.tV.IlO(this.Bc, "tt_ugen_rating_star"));
            starImageView2.setColorFilter(i2);
            this.Cc.addView(starImageView2);
        }
        addView(this.Cc);
        addView(this.vCE);
        requestLayout();
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.IlO, (int) this.MY);
        layoutParams.leftMargin = (int) this.tV;
        layoutParams.topMargin = 0;
        layoutParams.rightMargin = (int) this.tV;
        layoutParams.bottomMargin = 1;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        tV tVVar = this.lEW;
        if (tVVar != null) {
            tVVar.IlO(i, i2);
        }
        super.onMeasure(i, i2);
        this.Cc.measure(i, i2);
        double dFloor = Math.floor(this.EO);
        float f = this.tV;
        float f2 = this.IlO;
        this.vCE.measure(View.MeasureSpec.makeMeasureSpec((int) ((((double) (f + f + f2)) * dFloor) + ((double) f) + ((this.EO - dFloor) * ((double) f2))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.Cc.getMeasuredHeight(), 1073741824));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tV tVVar = this.lEW;
        if (tVVar != null) {
            tVVar.IlO(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        tV tVVar = this.lEW;
        if (tVVar != null) {
            tVVar.Bc();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tV tVVar = this.lEW;
        if (tVVar != null) {
            tVVar.lEW();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        tV tVVar = this.lEW;
        if (tVVar != null) {
            tVVar.MY(i, i2, i3, i4);
        }
    }

    public void IlO(tV tVVar) {
        this.lEW = tVVar;
    }
}
