package com.ironsource.adqualitysdk.sdk.i;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ȓ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0436 implements InterfaceC1248 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C1336 f966;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ List f967;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f968;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0903 f969;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1143 f970;

    public C0436(C1336 c1336, C1143 c1143, C0903 c0903, C1212 c1212, List list) {
        this.f966 = c1336;
        this.f970 = c1143;
        this.f969 = c0903;
        this.f968 = c1212;
        this.f967 = list;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1248
    /* JADX INFO: renamed from: ﾒ */
    public final boolean mo10871(ViewOnTouchListenerC1244 viewOnTouchListenerC1244, View view, MotionEvent motionEvent) {
        C1143 c1143 = this.f970;
        C0903 c0903 = this.f969;
        C1212 c1212 = this.f968;
        ArrayList arrayListM11344 = C1336.m11344(this.f966, this.f967, new Object[]{this, viewOnTouchListenerC1244, view, motionEvent});
        c1143.getClass();
        return c1143.m11251(c0903, c0903.f2477, c1212, arrayListM11344).m11168();
    }
}
