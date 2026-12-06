package com.bytedance.sdk.component.Cc.tV.EO.IlO.MY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.Cc.cl;

/* JADX INFO: loaded from: classes9.dex */
public class EO implements cl {
    private final cl IlO;
    private final com.bytedance.sdk.component.Cc.tV.EO.IlO.IlO MY;

    public EO(cl clVar) {
        this(clVar, null);
    }

    public EO(cl clVar, com.bytedance.sdk.component.Cc.tV.EO.IlO.IlO ilO) {
        this.IlO = clVar;
        this.MY = ilO;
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
