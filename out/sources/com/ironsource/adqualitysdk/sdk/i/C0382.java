package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ī, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0382 implements InterfaceC1267 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C1336 f799;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ List f800;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f801;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0903 f802;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1143 f803;

    public C0382(C1336 c1336, C1143 c1143, C0903 c0903, C1212 c1212, List list) {
        this.f799 = c1336;
        this.f803 = c1143;
        this.f802 = c0903;
        this.f801 = c1212;
        this.f800 = list;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1267
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void mo10865(C1261 c1261, MediaPlayer mediaPlayer) {
        C1143 c1143 = this.f803;
        C0903 c0903 = this.f802;
        C1212 c1212 = this.f801;
        ArrayList arrayListM11344 = C1336.m11344(this.f799, this.f800, new Object[]{this, c1261, mediaPlayer});
        c1143.getClass();
        c1143.m11251(c0903, c0903.f2477, c1212, arrayListM11344);
    }
}
