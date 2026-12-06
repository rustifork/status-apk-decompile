package com.bytedance.sdk.component.adexpress.vCE;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class xF extends LinearLayout {
    private IlO Bc;
    private TextView Cc;
    private int DmF;
    private ImageView EO;
    private int EV;
    private TextView IlO;
    private TextView MY;
    private int NV;
    private LinearLayout lEW;
    private JSONObject rp;
    private com.bytedance.sdk.component.utils.tl tV;
    private TextView vCE;

    public interface IlO {
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    public xF(Context context, View view, int i, int i2, int i3, JSONObject jSONObject) {
        super(context);
        this.DmF = i;
        this.NV = i2;
        this.EV = i3;
        this.rp = jSONObject;
        IlO(context, view);
    }

    protected void IlO(Context context, View view) {
        addView(view);
        this.lEW = (LinearLayout) findViewById(2097610727);
        this.EO = (ImageView) findViewById(2097610725);
        this.IlO = (TextView) findViewById(2097610724);
        this.MY = (TextView) findViewById(2097610726);
        this.Cc = (TextView) findViewById(2097610723);
        this.vCE = (TextView) findViewById(2097610728);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.lEW.setBackground(gradientDrawable);
    }

    public void setShakeText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.Cc.setVisibility(8);
            this.vCE.setVisibility(8);
        } else {
            this.Cc.setText(str);
        }
    }

    public LinearLayout getShakeLayout() {
        return this.lEW;
    }

    public void setOnShakeViewListener(IlO ilO) {
        this.Bc = ilO;
    }

    public void IlO() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
        postDelayed(new AnonymousClass1(), 500L);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vCE.xF$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (xF.this.EO != null) {
                final RotateAnimation rotateAnimation = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
                rotateAnimation.setInterpolator(new MY(null));
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.vCE.xF.1.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        xF.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.vCE.xF.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                xF.this.EO.startAnimation(rotateAnimation);
                            }
                        }, 250L);
                    }
                });
                xF.this.EO.startAnimation(rotateAnimation);
            }
        }
    }

    private static class MY implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f <= 0.25f ? (f * (-2.0f)) + 0.5f : f <= 0.5f ? (f * 4.0f) - 1.0f : f <= 0.75f ? (f * (-4.0f)) + 3.0f : (f * 2.0f) - 1.5f;
        }

        private MY() {
        }

        /* synthetic */ MY(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.tV == null) {
                this.tV = new com.bytedance.sdk.component.utils.tl(getContext().getApplicationContext(), 1);
            }
            new Object() { // from class: com.bytedance.sdk.component.adexpress.vCE.xF.2
            };
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
