package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᒱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0846 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0738 f2298;

    public C0846(C0738 c0738) {
        this.f2298 = c0738;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0738 c0738 = this.f2298;
        Context context = (Context) arrayList.get(0);
        c0738.getClass();
        return AppLovinBroadcastManager.getInstance(context);
    }
}
