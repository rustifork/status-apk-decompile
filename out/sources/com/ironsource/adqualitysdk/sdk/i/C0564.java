package com.ironsource.adqualitysdk.sdk.i;

import android.os.Handler;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.з, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0564 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0530 f1407;

    public C0564(C0530 c0530) {
        this.f1407 = c0530;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C1202 c1202 = this.f1407.f1254;
        if (c1202 != null) {
            Handler handler = c1202.f3673;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            c1202.f3673 = null;
            this.f1407.f1254 = null;
        }
        this.f1407.getClass();
        HashMap map = this.f1407.f1255;
        if (map != null) {
            map.clear();
        }
    }
}
