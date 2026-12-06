package com.ironsource.adqualitysdk.sdk.i;

import com.amazon.device.ads.DTBFetchManager;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﬥ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1189 extends HashMap implements InterfaceC0685 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1181 f3564;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0765 f3565;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1189(C1181 c1181, HashMap map, C0765 c0765) {
        super(map);
        this.f3564 = c1181;
        this.f3565 = c0765;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        String str = (String) obj;
        DTBFetchManager dTBFetchManager = (DTBFetchManager) obj2;
        this.f3564.m10932(this, this.f3565, StringFog.decrypt("wAwPouS9lGrJOSOF5qyFacw5PozMqIcs9C05\n", "hFhN5IHJ9wI=\n"), str, dTBFetchManager);
        return (DTBFetchManager) super.put(str, dTBFetchManager);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0685
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10773() {
        return this;
    }
}
