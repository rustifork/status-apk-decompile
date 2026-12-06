package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Γ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0519 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C0518 f1224;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ MediaPlayer f1225;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0394 f1226;

    public C0519(C0518 c0518, C0394 c0394, MediaPlayer mediaPlayer) {
        this.f1224 = c0518;
        this.f1226 = c0394;
        this.f1225 = mediaPlayer;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        this.f1224.f1223.mo10866(this.f1226, this.f1225);
    }
}
