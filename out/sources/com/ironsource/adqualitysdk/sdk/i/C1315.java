package com.ironsource.adqualitysdk.sdk.i;

import android.view.KeyEvent;
import android.view.View;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.＿, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1315 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ KeyEvent.Callback f3989;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ Q0 f3990;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ View f3991;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f3992;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC0709 f3993;

    public C1315(InterfaceC0709 interfaceC0709, JSONObject jSONObject, View view, Q0 q0, KeyEvent.Callback callback) {
        this.f3993 = interfaceC0709;
        this.f3992 = jSONObject;
        this.f3991 = view;
        this.f3990 = q0;
        this.f3989 = callback;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        this.f3993.mo10793(this.f3992, this.f3991, this.f3990, this.f3989);
    }
}
