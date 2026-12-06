package com.bytedance.sdk.component.Cc.EO.IlO.MY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.Cc.cl;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements cl {
    private com.bytedance.sdk.component.Cc.EO.IlO.EO<String, Bitmap> EO;
    private int IlO;
    private int MY;

    public MY(int i, int i2) {
        this.MY = i;
        this.IlO = i2;
        this.EO = new com.bytedance.sdk.component.Cc.EO.IlO.EO<String, Bitmap>(i) { // from class: com.bytedance.sdk.component.Cc.EO.IlO.MY.MY.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bytedance.sdk.component.Cc.EO.IlO.EO
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public int MY(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return MY.IlO(bitmap);
            }
        };
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public boolean IlO(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return false;
        }
        this.EO.IlO(str, bitmap);
        return true;
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public Bitmap IlO(String str) {
        return this.EO.IlO(str);
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public boolean MY(String str) {
        return this.EO.IlO(str) != null;
    }

    public static int IlO(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
