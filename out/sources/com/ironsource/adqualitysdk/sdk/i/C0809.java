package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᐯ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0809 implements InterfaceC1222 {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final /* synthetic */ C0617 f2175;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final /* synthetic */ C0812 f2176;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ AbstractC0464 f2177;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ String f2178;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ AbstractC0548 f2179;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ Context f2180;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f2181;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ boolean f2182;

    public C0809(C0617 c0617, boolean z, String str, Context context, AbstractC0548 abstractC0548, String str2, AbstractC0464 abstractC0464, C0812 c0812) {
        this.f2175 = c0617;
        this.f2182 = z;
        this.f2181 = str;
        this.f2180 = context;
        this.f2179 = abstractC0548;
        this.f2178 = str2;
        this.f2177 = abstractC0464;
        this.f2176 = c0812;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1222
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void mo11026(String str) {
        C0530 c0530;
        if (TextUtils.isEmpty(str)) {
            if (this.f2182 || (c0530 = this.f2175.f1569) == null) {
                return;
            }
            AbstractC5073n.m10815(new C0593(c0530, this.f2181, EnumC0604.f1546));
            return;
        }
        C0617 c0617 = this.f2175;
        Context context = this.f2180;
        AbstractC0548 abstractC0548 = this.f2179;
        c0617.getClass();
        C1128 c1128 = TextUtils.isEmpty(str) ? null : new C1128(context, new C0865(str, c0617.f1571), c0617.f1565, c0617.f1572, abstractC0548);
        C0617 c06172 = this.f2175;
        Context context2 = this.f2180;
        String str2 = this.f2178;
        String str3 = this.f2181;
        AbstractC0464 abstractC0464 = this.f2177;
        AbstractC0548 abstractC05482 = this.f2179;
        C0812 c0812 = this.f2176;
        c06172.getClass();
        AbstractC5073n.m10819(new C0736(c06172, c1128, abstractC0464, str3, false, c0812, str2, abstractC05482, context2));
    }
}
