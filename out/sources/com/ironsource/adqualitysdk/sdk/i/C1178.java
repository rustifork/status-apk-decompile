package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import java.util.Set;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.亠, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1178 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ String f3464;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ ISAdQualityInitError f3465;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Set f3466;

    public C1178(Set set, ISAdQualityInitError iSAdQualityInitError, String str) {
        this.f3466 = set;
        this.f3465 = iSAdQualityInitError;
        this.f3464 = str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        for (ISAdQualityInitListener iSAdQualityInitListener : this.f3466) {
            if (iSAdQualityInitListener != null) {
                iSAdQualityInitListener.adQualitySdkInitFailed(this.f3465, this.f3464);
            }
        }
        this.f3466.clear();
    }
}
