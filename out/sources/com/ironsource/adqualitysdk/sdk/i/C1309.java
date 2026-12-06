package com.ironsource.adqualitysdk.sdk.i;

import android.view.KeyEvent;
import android.view.View;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﻳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1309 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ KeyEvent.Callback f3980;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ Q0 f3981;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ View f3982;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f3983;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC0709 f3984;

    public C1309(InterfaceC0709 interfaceC0709, JSONObject jSONObject, View view, Q0 q0, KeyEvent.Callback callback) {
        this.f3984 = interfaceC0709;
        this.f3983 = jSONObject;
        this.f3982 = view;
        this.f3981 = q0;
        this.f3980 = callback;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        this.f3984.mo10787(this.f3983, this.f3982, this.f3981, this.f3980);
    }
}
