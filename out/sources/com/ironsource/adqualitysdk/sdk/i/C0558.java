package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Г, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0558 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ C0537 f1397;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ int f1398;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ int f1399;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ MediaPlayer f1400;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0383 f1401;

    public C0558(C0537 c0537, C0383 c0383, MediaPlayer mediaPlayer, int i, int i2) {
        this.f1397 = c0537;
        this.f1401 = c0383;
        this.f1400 = mediaPlayer;
        this.f1399 = i;
        this.f1398 = i2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        this.f1397.f1361.mo10867(this.f1401, this.f1400, this.f1399, this.f1398);
    }
}
