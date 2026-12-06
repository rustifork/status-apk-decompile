package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes9.dex */
public class wPn implements com.bytedance.sdk.component.Cc.zPa {
    private final WeakReference<ImageView> IlO;

    public wPn(ImageView imageView) {
        this.IlO = new WeakReference<>(imageView);
    }

    @Override // com.bytedance.sdk.component.Cc.zPa
    public void IlO(com.bytedance.sdk.component.Cc.EV ev) {
        ImageView imageView = this.IlO.get();
        if (imageView == null) {
            return;
        }
        try {
            Object objMY = ev.MY();
            if (objMY instanceof Bitmap) {
                imageView.setImageBitmap((Bitmap) objMY);
                return;
            }
            if (objMY instanceof Drawable) {
                if (Build.VERSION.SDK_INT >= 28 && (objMY instanceof AnimatedImageDrawable)) {
                    ((AnimatedImageDrawable) objMY).start();
                }
                imageView.setImageDrawable((Drawable) objMY);
                return;
            }
            imageView.setVisibility(8);
        } catch (Throwable unused) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.Cc.zPa
    public void IlO(int i, String str, Throwable th) {
        ImageView imageView = this.IlO.get();
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }
}
