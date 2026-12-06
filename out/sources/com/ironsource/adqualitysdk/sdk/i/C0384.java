package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ĭ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0384 implements InterfaceC0396 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C1336 f806;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ List f807;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f808;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0903 f809;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1143 f810;

    public C0384(C1336 c1336, C1143 c1143, C0903 c0903, C1212 c1212, List list) {
        this.f806 = c1336;
        this.f810 = c1143;
        this.f809 = c0903;
        this.f808 = c1212;
        this.f807 = list;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0396
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void mo10866(C0394 c0394, MediaPlayer mediaPlayer) {
        C1143 c1143 = this.f810;
        C0903 c0903 = this.f809;
        C1212 c1212 = this.f808;
        ArrayList arrayListM11344 = C1336.m11344(this.f806, this.f807, new Object[]{this, c0394, mediaPlayer});
        c1143.getClass();
        c1143.m11251(c0903, c0903.f2477, c1212, arrayListM11344);
    }
}
