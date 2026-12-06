package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5064i0 implements k1 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C5074n0 f452;

    public C5064i0(C5074n0 c5074n0) {
        this.f452 = c5074n0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.k1
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void mo10795(View view) {
        view.removeOnLayoutChangeListener(this.f452.f508);
        this.f452.f505.remove(view);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.k1
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void mo10796(View view) {
        view.addOnLayoutChangeListener(this.f452.f508);
        C5074n0 c5074n0 = this.f452;
        c5074n0.f505.put(view, c5074n0.f508);
    }
}
