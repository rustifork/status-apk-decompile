package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ʷ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0486 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C0472 f1121;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ Intent f1122;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Context f1123;

    public C0486(C0472 c0472, Context context, Intent intent) {
        this.f1121 = c0472;
        this.f1123 = context;
        this.f1122 = intent;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0472 c0472 = this.f1121;
        C1143 c1143 = c0472.f1028;
        C0903 c0903 = c0472.f1027;
        C1212 c1212 = c0472.f1026;
        ArrayList arrayListM11344 = C1336.m11344(c0472.f1024, c0472.f1025, new Object[]{c0472, this.f1123, this.f1122});
        c1143.getClass();
        c1143.m11251(c0903, c0903.f2477, c1212, arrayListM11344);
    }
}
