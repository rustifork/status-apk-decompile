package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᓙ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0868 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0854 f2356;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Activity f2357;

    public C0868(C0854 c0854, Activity activity) {
        this.f2356 = c0854;
        this.f2357 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0854 c0854 = this.f2356;
        c0854.f2320 = true;
        InterfaceC0688 interfaceC0688 = c0854.f2319;
        if (interfaceC0688 != null) {
            interfaceC0688.mo10980(this.f2357);
        }
    }
}
