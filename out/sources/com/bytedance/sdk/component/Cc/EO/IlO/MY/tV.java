package com.bytedance.sdk.component.Cc.EO.IlO.MY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.Cc.cl;

/* JADX INFO: loaded from: classes9.dex */
public class tV implements cl {
    private final cl IlO;
    private final com.bytedance.sdk.component.Cc.EO.IlO.MY MY;

    public tV(cl clVar) {
        this(clVar, null);
    }

    public tV(cl clVar, com.bytedance.sdk.component.Cc.EO.IlO.MY my) {
        this.IlO = clVar;
        this.MY = my;
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public boolean IlO(String str, Bitmap bitmap) {
        boolean zIlO = this.IlO.IlO(str, bitmap);
        if (this.MY != null) {
            Boolean.valueOf(zIlO);
        }
        return zIlO;
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public Bitmap IlO(String str) {
        return this.IlO.IlO(str);
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public boolean MY(String str) {
        return this.IlO.MY(str);
    }
}
