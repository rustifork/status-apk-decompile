package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.נּ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1203 implements InterfaceC1168 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1167 f3677;

    public C1203(C1167 c1167) {
        this.f3677 = c1167;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1168
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo11280(List list) {
        AbstractC1103 abstractC1103M11269 = this.f3677.m11269(list);
        if ((abstractC1103M11269 instanceof C5055e0) || (abstractC1103M11269 instanceof C0726)) {
            return abstractC1103M11269;
        }
        this.f3677.m11278(StringFog.decrypt("3JKsXKbUPBi5nL1LrME7EPzKvkyxgCsZ+o+1T6DEeQ==\n", "mercOcWgWXw=\n") + abstractC1103M11269);
        throw null;
    }
}
