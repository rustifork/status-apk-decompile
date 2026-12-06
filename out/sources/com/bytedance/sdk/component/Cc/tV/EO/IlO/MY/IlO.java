package com.bytedance.sdk.component.Cc.tV.EO.IlO.MY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.Cc.cl;

/* JADX INFO: loaded from: classes9.dex */
public class IlO implements cl {
    private int EO;
    private long IlO = 4194304;
    private int MY;
    private com.bytedance.sdk.component.Cc.tV.EO.IlO.EO<String, Bitmap> tV;

    public IlO(int i, int i2) {
        this.MY = i2;
        this.EO = i;
        this.tV = new com.bytedance.sdk.component.Cc.tV.EO.IlO.EO<>(this.MY);
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public boolean IlO(String str, Bitmap bitmap) {
        if (str != null && bitmap != null) {
            try {
                int iIlO = IlO(bitmap);
                if (iIlO <= this.IlO && iIlO != 0) {
                    this.tV.IlO(str, bitmap);
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public Bitmap IlO(String str) {
        try {
            return this.tV.IlO(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public boolean MY(String str) {
        return this.tV.IlO(str) != null;
    }

    public static int IlO(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
