package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.vCE;

/* JADX INFO: loaded from: classes9.dex */
public class Cc extends vCE {
    private static volatile Cc IlO;

    @Override // com.bytedance.sdk.openadsdk.core.vCE
    public /* bridge */ /* synthetic */ vCE.EO IlO() {
        return super.IlO();
    }

    public static Cc IlO(Context context) {
        if (IlO == null) {
            synchronized (Cc.class) {
                if (IlO == null) {
                    IlO = new Cc(context);
                }
            }
        }
        return IlO;
    }

    private Cc(Context context) {
        super(context);
    }
}
