package com.ironsource.adqualitysdk.sdk.i;

import android.webkit.WebView;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.υ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC0538 implements Runnable {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ AbstractC0524 f1362;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f1363;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f1364;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ Object f1365;

    public RunnableC0538(AbstractC0524 abstractC0524, Object obj, ArrayList arrayList, JSONObject jSONObject) {
        this.f1362 = abstractC0524;
        this.f1365 = obj;
        this.f1364 = arrayList;
        this.f1363 = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1362.m10916(this.f1365, this.f1364);
        AbstractC0524.m10913(this.f1362, this.f1363, (WebView) this.f1364.get(0), this.f1365);
    }
}
