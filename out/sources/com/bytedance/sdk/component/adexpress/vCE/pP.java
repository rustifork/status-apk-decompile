package com.bytedance.sdk.component.adexpress.vCE;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;

/* JADX INFO: loaded from: classes9.dex */
public class pP extends FrameLayout {
    private static final int DmF = (com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.MY("", 0.0f, true)[1] / 2) + 1;
    private static final int NV = (com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.MY("", 0.0f, true)[1] / 2) + 3;
    private double Bc;
    private Drawable Cc;
    private float EO;
    LinearLayout IlO;
    LinearLayout MY;
    private float lEW;
    private float tV;
    private Drawable vCE;

    public pP(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IlO = new LinearLayout(getContext());
        this.MY = new LinearLayout(getContext());
        this.IlO.setOrientation(0);
        this.IlO.setGravity(GravityCompat.START);
        this.MY.setOrientation(0);
        this.MY.setGravity(GravityCompat.START);
        this.Cc = com.bytedance.sdk.component.utils.pP.EO(context, "tt_star_thick");
        this.vCE = com.bytedance.sdk.component.utils.pP.EO(context, "tt_star");
    }

    public Drawable getStarEmptyDrawable() {
        return this.Cc;
    }

    public Drawable getStarFillDrawable() {
        return this.vCE;
    }

    public void IlO(double d, int i, int i2, int i3) {
        float f = i2;
        this.EO = (int) com.bytedance.sdk.component.adexpress.tV.Bc.EO(getContext(), f);
        this.tV = (int) com.bytedance.sdk.component.adexpress.tV.Bc.EO(getContext(), f);
        this.Bc = d;
        this.lEW = i3;
        removeAllViews();
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            starImageView.setImageDrawable(getStarFillDrawable());
            this.MY.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageDrawable(getStarEmptyDrawable());
            this.IlO.addView(starImageView2);
        }
        addView(this.IlO);
        addView(this.MY);
        requestLayout();
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int) this.EO, (int) this.tV));
        imageView.setPadding(1, DmF, 1, NV);
        return imageView;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.IlO.measure(i, i2);
        double d = this.Bc;
        float f = this.EO;
        this.MY.measure(View.MeasureSpec.makeMeasureSpec((int) (((double) ((((int) d) * f) + 1.0f)) + (((double) (f - 2.0f)) * (d - ((double) ((int) d))))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.IlO.getMeasuredHeight(), 1073741824));
        if (this.lEW > 0.0f) {
            this.IlO.setPadding(0, ((int) (r7.getMeasuredHeight() - this.lEW)) / 2, 0, 0);
            this.MY.setPadding(0, ((int) (this.IlO.getMeasuredHeight() - this.lEW)) / 2, 0, 0);
        }
    }
}
