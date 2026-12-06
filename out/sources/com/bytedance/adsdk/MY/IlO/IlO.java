package com.bytedance.adsdk.MY.IlO;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.MY.vCE.Cc;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends Paint {
    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }

    public IlO() {
    }

    public IlO(int i) {
        super(i);
    }

    public IlO(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public IlO(int i, PorterDuff.Mode mode) {
        super(i);
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i) {
        if (Build.VERSION.SDK_INT < 29) {
            setColor((Cc.IlO(i, 0, 255) << 24) | (getColor() & ViewCompat.MEASURED_SIZE_MASK));
        } else {
            super.setAlpha(Cc.IlO(i, 0, 255));
        }
    }
}
