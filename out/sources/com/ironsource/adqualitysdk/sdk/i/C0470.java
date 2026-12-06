package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ʔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0470 implements InterfaceC0568 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f1016;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0903 f1017;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1143 f1018;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f1019;

    public C0470(ArrayList arrayList, C1143 c1143, C0903 c0903, C1212 c1212) {
        this.f1019 = arrayList;
        this.f1018 = c1143;
        this.f1017 = c0903;
        this.f1016 = c1212;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0568
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void mo10891() {
        this.f1019.add(0, this);
        C1143 c1143 = this.f1018;
        C0903 c0903 = this.f1017;
        c1143.m11251(c0903, c0903.f2477, this.f1016, this.f1019);
        this.f1019.remove(0);
    }
}
