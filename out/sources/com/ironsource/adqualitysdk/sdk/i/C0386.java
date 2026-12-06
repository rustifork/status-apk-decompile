package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Į, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0386 implements InterfaceC0385 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C1336 f811;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ List f812;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f813;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0903 f814;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1143 f815;

    public C0386(C1336 c1336, C1143 c1143, C0903 c0903, C1212 c1212, List list) {
        this.f811 = c1336;
        this.f815 = c1143;
        this.f814 = c0903;
        this.f813 = c1212;
        this.f812 = list;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0385
    /* JADX INFO: renamed from: ﾒ */
    public final boolean mo10867(C0383 c0383, MediaPlayer mediaPlayer, int i, int i2) {
        C1143 c1143 = this.f815;
        C0903 c0903 = this.f814;
        C1212 c1212 = this.f813;
        ArrayList arrayListM11344 = C1336.m11344(this.f811, this.f812, new Object[]{this, c0383, mediaPlayer, Integer.valueOf(i), Integer.valueOf(i2)});
        c1143.getClass();
        return c1143.m11251(c0903, c0903.f2477, c1212, arrayListM11344).m11168();
    }
}
