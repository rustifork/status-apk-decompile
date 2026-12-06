package com.ironsource.adqualitysdk.sdk.i;

import com.smaato.sdk.richmedia.ad.RichMediaAdObject;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ˢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0511 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0997 f1216;

    public C0511(C0997 c0997) {
        this.f1216 = c0997;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0997 c0997 = this.f1216;
        RichMediaAdObject richMediaAdObject = (RichMediaAdObject) arrayList.get(0);
        c0997.getClass();
        return richMediaAdObject.getContent();
    }
}
