package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.os.Handler;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ח, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0626 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C0617 f1590;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ LinkedHashMap f1591;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Context f1592;

    public C0626(C0617 c0617, Context context, LinkedHashMap linkedHashMap) {
        this.f1590 = c0617;
        this.f1592 = context;
        this.f1591 = linkedHashMap;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        this.f1590.f1570 = AbstractC1094.m11178().mo11194();
        this.f1590.m10962(this.f1592, this.f1591, new C0647(this));
        AbstractC1094 abstractC1094M11178 = AbstractC1094.m11178();
        C0639 c0639 = new C0639(this);
        C1095 c1095 = (C1095) abstractC1094M11178;
        Handler handler = c1095.f3222;
        if (handler != null) {
            handler.post(new C1148(c1095, c0639));
        }
    }
}
