package com.bytedance.sdk.component.vCE.IlO.IlO.IlO;

import android.content.Context;
import com.bytedance.sdk.component.vCE.IlO.IlO.IlO.MY;

/* JADX INFO: loaded from: classes9.dex */
public class IlO extends MY {
    private static volatile IlO IlO;

    @Override // com.bytedance.sdk.component.vCE.IlO.IlO.IlO.MY
    public /* bridge */ /* synthetic */ MY.C0247MY IlO() {
        return super.IlO();
    }

    public static IlO IlO(Context context) {
        if (IlO == null) {
            synchronized (IlO.class) {
                if (IlO == null) {
                    IlO = new IlO(context);
                }
            }
        }
        return IlO;
    }

    private IlO(Context context) {
        super(context);
    }
}
