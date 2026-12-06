package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ʏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0469 implements InterfaceC0402 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C1336 f1011;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ List f1012;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f1013;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0903 f1014;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1143 f1015;

    public C0469(C1336 c1336, C1143 c1143, C0903 c0903, C1212 c1212, List list) {
        this.f1011 = c1336;
        this.f1015 = c1143;
        this.f1014 = c0903;
        this.f1013 = c1212;
        this.f1012 = list;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0402
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10870(ViewOnClickListenerC0400 viewOnClickListenerC0400, View view) {
        C1143 c1143 = this.f1015;
        C0903 c0903 = this.f1014;
        C1212 c1212 = this.f1013;
        ArrayList arrayListM11344 = C1336.m11344(this.f1011, this.f1012, new Object[]{this, viewOnClickListenerC0400, view});
        c1143.getClass();
        c1143.m11251(c0903, c0903.f2477, c1212, arrayListM11344);
    }
}
