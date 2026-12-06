package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import net.pubnative.lite.sdk.vpaid.models.vast.MediaFile;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ʰ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0479 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1023 f1113;

    public C0479(C1023 c1023) {
        this.f1113 = c1023;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1023 c1023 = this.f1113;
        MediaFile mediaFile = (MediaFile) arrayList.get(0);
        c1023.getClass();
        return mediaFile.getText();
    }
}
