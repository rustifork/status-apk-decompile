package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    public static void IlO(ViewGroup viewGroup, com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        if (viewGroup == null || oet == null || TextUtils.isEmpty(oet.kw())) {
            return;
        }
        try {
            if (viewGroup.getTag(zPa.EeJ) != null) {
                return;
            }
            int i = zPa.EeJ;
            viewGroup.setTag(i, Integer.valueOf(i));
            Drawable drawableIlO = IlO(viewGroup.getResources(), oet);
            if (drawableIlO == null) {
                return;
            }
            viewGroup.setForeground(drawableIlO);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("add overlay fail", th.getMessage());
        }
    }

    public static void IlO(Activity activity, com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        if (activity == null || oet == null || TextUtils.isEmpty(oet.kw())) {
            return;
        }
        try {
            if (activity.getWindow().getDecorView().getTag(zPa.EeJ) != null) {
                return;
            }
            View decorView = activity.getWindow().getDecorView();
            int i = zPa.EeJ;
            decorView.setTag(i, Integer.valueOf(i));
            Drawable drawableIlO = IlO(activity.getResources(), oet);
            if (drawableIlO == null) {
                return;
            }
            activity.getWindow().getDecorView().setForeground(drawableIlO);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("add overlay fail", th.getMessage());
        }
    }

    private static Drawable IlO(Resources resources, com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        try {
            String strKw = oet.kw();
            if (TextUtils.isEmpty(strKw)) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(strKw, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            bitmapDrawable.setTargetDensity(resources.getDisplayMetrics());
            return bitmapDrawable;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static class IlO implements View.OnLayoutChangeListener {
        private int EO;
        private final Drawable IlO;
        private int MY;

        public IlO(Drawable drawable) {
            this.IlO = drawable;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (i9 == this.MY && i10 == this.EO) {
                return;
            }
            this.MY = i9;
            this.EO = i10;
            this.IlO.setBounds(0, 0, i9, i10);
        }
    }
}
