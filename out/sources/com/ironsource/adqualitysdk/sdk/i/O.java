package com.ironsource.adqualitysdk.sdk.i;

import com.unity3d.services.core.webview.WebViewApp;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class O implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ Y f280;

    public O(Y y) {
        this.f280 = y;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        Y y = this.f280;
        Object obj = arrayList.get(0);
        y.getClass();
        WebViewApp.setCurrentApp((W) obj);
        return null;
    }
}
