package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴹ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1001 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0956 f2910;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ View f2911;

    public C1001(C0956 c0956, View view) {
        this.f2910 = c0956;
        this.f2911 = view;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0896 c0896 = this.f2910.f2631.f2520;
        View view = this.f2911;
        C0896 c08962 = C0896.f2459;
        synchronized (c0896) {
            Iterator it = c0896.f2461.iterator();
            while (it.hasNext()) {
                ((k1) it.next()).mo10796(view);
            }
        }
    }
}
