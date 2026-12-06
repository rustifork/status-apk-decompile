package com.ironsource.adqualitysdk.sdk.i;

import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5069l extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f471;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C0903 f472;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1143 f473;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ List f474;

    public C5069l(List list, C1143 c1143, C0903 c0903, C1212 c1212) {
        this.f474 = list;
        this.f473 = c1143;
        this.f472 = c0903;
        this.f471 = c1212;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        this.f474.add(0, this);
        C1143 c1143 = this.f473;
        C0903 c0903 = this.f472;
        C1212 c1212 = this.f471;
        List list = this.f474;
        c1143.getClass();
        c1143.m11251(c0903, c0903.f2477, c1212, list);
        this.f474.remove(0);
    }
}
