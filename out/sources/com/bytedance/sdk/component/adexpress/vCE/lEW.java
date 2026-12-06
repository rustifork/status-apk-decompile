package com.bytedance.sdk.component.adexpress.vCE;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes9.dex */
public class lEW extends vAh {
    private int Cc;
    private ImageView EO;
    private TextView IlO;
    private ImageView MY;
    private ImageView tV;
    private AnimatorSet vCE;

    @Override // com.bytedance.sdk.component.adexpress.vCE.vAh
    protected void IlO(Context context) {
    }

    public lEW(Context context) {
        super(context);
        this.vCE = new AnimatorSet();
        MY(context);
    }

    private void MY(Context context) {
        addView(com.bytedance.sdk.component.adexpress.EO.IlO.MY(context));
        this.MY = (ImageView) findViewById(2097610751);
        this.EO = (ImageView) findViewById(2097610750);
        this.tV = (ImageView) findViewById(2097610749);
        this.IlO = (TextView) findViewById(2097610748);
    }

    public void setButtonText(String str) {
        if (this.IlO == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.IlO.setText(str);
    }

    private void tV() {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "alphaColor", 0, 60);
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        objectAnimatorOfInt.setDuration(2000L);
        objectAnimatorOfInt.setRepeatCount(-1);
        objectAnimatorOfInt.start();
    }

    public float getAlphaColor() {
        return this.Cc;
    }

    public void setAlphaColor(int i) {
        if (i < 0 || i > 60) {
            return;
        }
        int i2 = i + 195;
        this.tV.setColorFilter(Color.rgb(i2, i2, i2), PorterDuff.Mode.SRC_IN);
        int i3 = ((i + 20) % 60) + 195;
        this.EO.setColorFilter(Color.rgb(i3, i3, i3), PorterDuff.Mode.SRC_IN);
        int i4 = ((i + 40) % 60) + 195;
        this.MY.setColorFilter(Color.rgb(i4, i4, i4), PorterDuff.Mode.SRC_IN);
    }

    @Override // com.bytedance.sdk.component.adexpress.vCE.vAh
    public void IlO() {
        tV();
    }

    @Override // com.bytedance.sdk.component.adexpress.vCE.vAh
    public void MY() {
        this.vCE.cancel();
    }
}
