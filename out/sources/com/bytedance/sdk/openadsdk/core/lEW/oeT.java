package com.bytedance.sdk.openadsdk.core.lEW;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class oeT implements com.bytedance.sdk.openadsdk.core.NV.vCE.EO {
    private String vCE;
    private long IlO = 0;
    private long MY = 0;
    private int EO = 0;
    private String tV = null;
    private String Cc = null;
    private final AtomicBoolean Bc = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.core.NV.vCE.EO
    public void IlO(String str) {
        this.vCE = str;
        this.IlO = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.sdk.openadsdk.core.NV.vCE.EO
    public void IlO(int i, String str, String str2) {
        this.EO = i;
        this.tV = str;
        this.Cc = str2;
        this.MY = SystemClock.elapsedRealtime();
        this.Bc.set(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.NV.vCE.EO
    public void MY(String str) {
        this.Cc = str;
        this.MY = SystemClock.elapsedRealtime();
        this.Bc.set(true);
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet, String str) {
        if (this.Bc.get()) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, false, str, "success", this.MY - this.IlO, this.Cc, this.vCE, 0, null);
        } else {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, false, str, "fail", this.MY - this.IlO, this.Cc, this.vCE, this.EO, this.tV);
        }
    }
}
