package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ۊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0695 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C0617 f1834;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ LinkedHashMap f1835;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ Context f1836;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C0458 f1837;

    public C0695(C0617 c0617, C0458 c0458, Context context, LinkedHashMap linkedHashMap) {
        this.f1834 = c0617;
        this.f1837 = c0458;
        this.f1836 = context;
        this.f1835 = linkedHashMap;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        boolean zMo11179;
        AbstractC5073n.m10815(new C0705(this));
        C0617 c0617 = this.f1834;
        Context context = this.f1836;
        LinkedHashMap linkedHashMap = this.f1835;
        synchronized (c0617) {
            zMo11179 = AbstractC1094.m11178().mo11179();
        }
        if (!zMo11179) {
            AbstractC5073n.m10820(new C0656(c0617), AbstractC1094.m11178().mo11196());
        }
        AbstractC5073n.m10815(new C0626(c0617, context, linkedHashMap));
    }
}
