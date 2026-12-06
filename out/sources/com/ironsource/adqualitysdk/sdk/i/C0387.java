package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.į, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0387 implements InterfaceC1310 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C1336 f816;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ List f817;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f818;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0903 f819;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1143 f820;

    public C0387(C1336 c1336, C1143 c1143, C0903 c0903, C1212 c1212, List list) {
        this.f816 = c1336;
        this.f820 = c1143;
        this.f819 = c0903;
        this.f818 = c1212;
        this.f817 = list;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1310
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void mo10868(C1287 c1287, MediaPlayer mediaPlayer) {
        C1143 c1143 = this.f820;
        C0903 c0903 = this.f819;
        C1212 c1212 = this.f818;
        ArrayList arrayListM11344 = C1336.m11344(this.f816, this.f817, new Object[]{this, c1287, mediaPlayer});
        c1143.getClass();
        c1143.m11251(c0903, c0903.f2477, c1212, arrayListM11344);
    }
}
