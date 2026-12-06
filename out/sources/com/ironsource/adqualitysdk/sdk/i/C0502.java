package com.ironsource.adqualitysdk.sdk.i;

import com.tapjoy.TJSplitWebView;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0502 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0501 f1208;

    public C0502(C0501 c0501) {
        this.f1208 = c0501;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0501 c0501 = this.f1208;
        TJSplitWebView tJSplitWebView = (TJSplitWebView) arrayList.get(0);
        c0501.getClass();
        return tJSplitWebView.getLastUrl();
    }
}
