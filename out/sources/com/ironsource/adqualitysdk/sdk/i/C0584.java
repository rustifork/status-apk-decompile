package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ҁ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0584 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0525 f1492;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0591 f1493;

    public C0584(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        this.f1492 = new C0525(applicationContext, str);
        this.f1493 = new C0591(AbstractC0554.f1394, applicationContext.getPackageName(), AbstractC0466.m10890(applicationContext), str2);
    }
}
