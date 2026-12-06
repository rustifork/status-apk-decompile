package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.גּ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1193 implements InterfaceC1168 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1167 f3578;

    public C1193(C1167 c1167) {
        this.f3578 = c1167;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1168
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo11280(List list) {
        AbstractC1103 abstractC1103M11270 = this.f3578.m11270(list);
        if ((abstractC1103M11270 instanceof C0988) || (abstractC1103M11270 instanceof C5055e0)) {
            return abstractC1103M11270;
        }
        this.f3578.m11278(StringFog.decrypt("7VcVCU8cQSKITAkNXxsLMMldRQ5ZHAQ0zUwABVoNQGY=\n", "qC9lbCxoJEY=\n") + abstractC1103M11270);
        throw null;
    }
}
