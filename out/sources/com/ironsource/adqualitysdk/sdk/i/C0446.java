package com.ironsource.adqualitysdk.sdk.i;

import com.bytedance.sdk.openadsdk.TTAdConfig;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ɢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0446 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0377 f979;

    public C0446(C0377 c0377) {
        this.f979 = c0377;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0377 c0377 = this.f979;
        TTAdConfig tTAdConfig = (TTAdConfig) arrayList.get(0);
        c0377.getClass();
        return tTAdConfig.getAppId();
    }
}
