package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.core.model.oeT;

/* JADX INFO: loaded from: classes9.dex */
public class EO extends rp {
    public EO(Context context) {
        super(context);
        this.MY = false;
    }

    @Override // com.bytedance.sdk.openadsdk.common.rp
    public void IlO() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.EO.1
            @Override // java.lang.Runnable
            public void run() {
                if (EO.this.IlO != null) {
                    EO.this.setVisibility(0);
                }
            }
        });
    }

    public void IlO(oeT oet, String str, int i, String str2, long j, boolean z, int i2, long j2) {
        if (getVisibility() != 8) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, str, i, str2, SystemClock.elapsedRealtime() - j, z, i2, j2);
            super.MY();
        }
    }
}
