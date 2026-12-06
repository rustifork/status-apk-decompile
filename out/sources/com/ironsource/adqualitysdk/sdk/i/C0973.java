package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0973 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0956 f2673;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ View f2674;

    public C0973(C0956 c0956, View view) {
        this.f2673 = c0956;
        this.f2674 = view;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0896 c0896 = this.f2673.f2631.f2520;
        View view = this.f2674;
        C0896 c08962 = C0896.f2459;
        synchronized (c0896) {
            Iterator it = c0896.f2461.iterator();
            while (it.hasNext()) {
                ((k1) it.next()).mo10795(view);
            }
        }
    }
}
