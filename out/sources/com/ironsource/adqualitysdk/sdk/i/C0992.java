package com.ironsource.adqualitysdk.sdk.i;

import java.util.Calendar;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴰ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0992 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C0982 f2725;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ String f2726;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f2727;

    public C0992(C0982 c0982, String str, String str2) {
        this.f2725 = c0982;
        this.f2727 = str;
        this.f2726 = str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0982 c0982 = this.f2725;
        String str = this.f2727;
        c0982.m11155(str, this.f2726);
        String strM11281 = AbstractC1169.m11281("6yW3ht5g7yqkPbM=\n", "xUnW9aoVn04=\n", new StringBuilder().append(str));
        String str2 = AbstractC0401.f905;
        c0982.m11155(strM11281, Long.toString(Calendar.getInstance().getTimeInMillis()));
        this.f2725.getClass();
    }
}
