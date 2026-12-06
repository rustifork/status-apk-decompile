package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ڋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0672 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ C0617 f1786;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ AbstractRunnableC1109 f1787;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ AbstractC0464 f1788;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ Context f1789;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f1790;

    public C0672(C0617 c0617, String str, Context context, AbstractC0464 abstractC0464, AbstractRunnableC1109 abstractRunnableC1109) {
        this.f1786 = c0617;
        this.f1790 = str;
        this.f1789 = context;
        this.f1788 = abstractC0464;
        this.f1787 = abstractRunnableC1109;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        if (this.f1786.f1578.get()) {
            return;
        }
        AbstractC5073n.m10819(new C0679(this, this.f1790.toLowerCase()));
    }
}
