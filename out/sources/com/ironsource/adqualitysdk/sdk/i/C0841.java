package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᒬ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0841 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final /* synthetic */ C0617 f2287;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final /* synthetic */ C0647 f2288;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ LinkedHashMap f2289;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ List f2290;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ String f2291;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ Context f2292;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f2293;

    public C0841(C0617 c0617, String str, Context context, String str2, List list, LinkedHashMap linkedHashMap, C0647 c0647) {
        this.f2287 = c0617;
        this.f2293 = str;
        this.f2292 = context;
        this.f2291 = str2;
        this.f2290 = list;
        this.f2289 = linkedHashMap;
        this.f2288 = c0647;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        AbstractC1094 abstractC1094M11178 = AbstractC1094.m11178();
        String str = this.f2293;
        String str2 = this.f2287.f1568;
        C0852 c0852 = (C0852) ((C1095) abstractC1094M11178).mo11194().get(str);
        if (c0852 != null && c0852.m11039(str2)) {
            JSONObject jSONObject = new JSONObject();
            this.f2287.m10964(this.f2293, jSONObject);
            C0617.m10948(this.f2287).put(this.f2293, jSONObject);
            AbstractC5073n.m10818(new C0842(this), AbstractC1094.m11178().mo11195());
            return;
        }
        C0617 c0617 = this.f2287;
        Context context = this.f2292;
        String str3 = this.f2291;
        String str4 = this.f2293;
        List list = this.f2290;
        C0843 c0843 = new C0843(this);
        c0617.getClass();
        AbstractC5073n.m10819(new C0825(c0617, str4, context, str3, list, c0843));
    }
}
