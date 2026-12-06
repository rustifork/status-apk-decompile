package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes9.dex */
public class nvX extends vCE implements com.bytedance.sdk.component.adexpress.dynamic.Cc {
    TextView IlO;
    FrameLayout MY;
    boolean xF;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Cc
    public boolean Cc() {
        return true;
    }

    public nvX(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        this.xF = false;
        this.ea = new View(context);
        this.ea.setTag(Integer.valueOf(getClickArea()));
        this.IlO = new TextView(context);
        this.MY = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, 40.0f), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(context, 15.0f));
        layoutParams.gravity = 8388693;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.IlO.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.IlO.setBackground(gradientDrawable);
        this.IlO.setTextSize(10.0f);
        this.IlO.setGravity(17);
        this.IlO.setTextColor(-1);
        this.IlO.setVisibility(8);
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            addView(this.MY, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(this.IlO);
        addView(this.ea, getWidgetLayoutParams());
        if (!com.bytedance.sdk.component.adexpress.tV.MY()) {
            addView(this.MY, getWidgetLayoutParams());
        }
        dynamicRootView.videoView = this.MY;
        dynamicRootView.setVideoListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vCE, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        super.DmF();
        double dCc = 0.0d;
        double dTV = 0.0d;
        for (com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lewRp = this.hp; lewRp != null; lewRp = lewRp.rp()) {
            double dVCE = dTV + ((double) lewRp.vCE());
            double dBc = dCc + ((double) lewRp.Bc());
            dTV = dVCE - ((double) lewRp.tV());
            dCc = dBc - ((double) lewRp.Cc());
        }
        try {
            float f = (float) dTV;
            int iIlO = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), f);
            int iIlO2 = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), f + this.Cc);
            if (com.bytedance.sdk.component.adexpress.tV.MY.IlO(getContext())) {
                es esVar = (es) this.bWL.getChildAt(0);
                int dynamicWidth = esVar.getDynamicWidth();
                int i = dynamicWidth - iIlO2;
                iIlO2 = dynamicWidth - iIlO;
                iIlO = i;
            }
            if (!"open_ad".equals(this.bWL.getRenderRequest().tV())) {
                es esVar2 = (es) this.bWL.getChildAt(0);
                float f2 = (float) dCc;
                esVar2.IlO.IlO(iIlO, (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), f2), iIlO2, (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), f2 + this.vCE));
            } else {
                this.bWL.videoView = this.MY;
            }
        } catch (Exception unused) {
        }
        this.bWL.updateRenderInfoForVideo(dTV, dCc, this.Cc, this.vCE, this.rp.ea());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Cc
    public void setTimeUpdate(int i) {
        String str;
        String str2;
        if (this.hp.NV().Cc().BC() && i > 0 && !this.xF) {
            if (i >= 60) {
                str = "0" + (i / 60);
            } else {
                str = "00";
            }
            String str3 = str + ":";
            int i2 = i % 60;
            if (i2 <= 9) {
                str2 = str3 + "0" + i2;
            } else {
                str2 = str3 + i2;
            }
            this.IlO.setText(str2);
            this.IlO.setVisibility(0);
            return;
        }
        this.xF = true;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            EO(getChildAt(i3));
        }
        this.IlO.setVisibility(8);
    }

    private void EO(View view) {
        if (view == this.IlO || view == this.es) {
            return;
        }
        try {
            if (((Integer) view.getTag(com.bytedance.sdk.component.adexpress.dynamic.IlO.vCE)).intValue() == 1) {
                return;
            }
        } catch (Throwable unused) {
        }
        int i = 0;
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            EO(viewGroup.getChildAt(i));
            i++;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Cc
    public void IlO() {
        this.IlO.setVisibility(8);
    }
}
