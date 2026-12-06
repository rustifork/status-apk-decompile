package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.л, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0566 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C0530 f1409;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ boolean f1410;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1128 f1411;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f1412;

    public C0566(C0530 c0530, String str, C1128 c1128, boolean z) {
        this.f1409 = c0530;
        this.f1412 = str;
        this.f1411 = c1128;
        this.f1410 = z;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0595 c0595M10925 = this.f1409.m10925(this.f1412);
        if (c0595M10925 != null) {
            C1128 c1128 = this.f1411;
            boolean z = this.f1410;
            C0865 c0865 = c1128.f3327;
            c0595M10925.f1528 = c0865.f2352;
            c0595M10925.f1527 = c0865.f2351;
            c0595M10925.f1526 = c0865.f2350;
            c0595M10925.f1525 = c1128.f3324.m10930();
            if (StringFog.decrypt("DrWO4NKv6A==\n", "S/vPop7qrCY=\n").equals(c0595M10925.f1525) || StringFog.decrypt("FKQuqRRr8a0=\n", "UO196FYntOk=\n").equals(c0595M10925.f1525)) {
                c0595M10925.f1525 = C0595.f1514;
            }
            C0865 c08652 = c1128.f3327;
            c0595M10925.f1524 = c08652.f2349;
            c0595M10925.f1523 = c08652.f2348;
            c0595M10925.f1522 = c1128.m11236();
            c0595M10925.f1519 = z;
        }
    }
}
