package com.bytedance.sdk.component.adexpress.vCE;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes9.dex */
public class OOq extends LinearLayout {
    private com.bytedance.sdk.component.adexpress.dynamic.tV.NV Bc;
    private LinearLayout Cc;
    private TextView EO;
    private TextView IlO;
    private com.bytedance.sdk.component.utils.tl MY;
    private IlO tV;
    private com.bytedance.adsdk.MY.vCE vCE;

    public interface IlO {
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    public OOq(Context context, View view, com.bytedance.sdk.component.adexpress.dynamic.tV.NV nv) {
        super(context);
        this.Bc = nv;
        IlO(context, view);
    }

    private void IlO(Context context, View view) {
        setClipChildren(false);
        addView(view);
        this.Cc = (LinearLayout) findViewById(2097610722);
        this.IlO = (TextView) findViewById(2097610719);
        this.EO = (TextView) findViewById(2097610718);
        com.bytedance.adsdk.MY.vCE vce = (com.bytedance.adsdk.MY.vCE) findViewById(2097610706);
        this.vCE = vce;
        vce.setAnimation("lottie_json/twist_multi_angle.json");
        this.vCE.setImageAssetsFolder("images/");
        this.vCE.IlO(true);
    }

    public void setShakeText(String str) {
        this.EO.setText(str);
    }

    public LinearLayout getWriggleLayout() {
        return this.Cc;
    }

    public View getWriggleProgressIv() {
        return this.vCE;
    }

    public TextView getTopTextView() {
        return this.IlO;
    }

    public void setOnShakeViewListener(IlO ilO) {
        this.tV = ilO;
    }

    public void IlO() {
        postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.vCE.OOq.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    OOq.this.vCE.IlO();
                } catch (Throwable unused) {
                }
            }
        }, 500L);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.MY == null) {
                this.MY = new com.bytedance.sdk.component.utils.tl(getContext().getApplicationContext(), 2);
            }
            new Object() { // from class: com.bytedance.sdk.component.adexpress.vCE.OOq.2
            };
            com.bytedance.sdk.component.adexpress.dynamic.tV.NV nv = this.Bc;
            if (nv != null) {
                nv.EO();
                this.Bc.Cc();
                this.Bc.vCE();
                this.Bc.lEW();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            com.bytedance.adsdk.MY.vCE vce = this.vCE;
            if (vce != null) {
                vce.Cc();
            }
        } catch (Exception unused) {
        }
    }
}
