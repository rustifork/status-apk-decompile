package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.yandex.mobile.ads.common.YandexAds;

/* JADX INFO: loaded from: classes13.dex */
public final class B1 extends C1 {

    /* JADX INFO: renamed from: ᕆ, reason: contains not printable characters */
    public static final String f166 = StringFog.decrypt("hgg22DQanGCs\n", "32lYvFFi3QQ=\n");

    public B1(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.C1, com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String mo10749() {
        return YandexAds.getLibraryVersion();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.C1, com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Class mo10750(String str) {
        return (str.hashCode() == 1400209119 && str.equals(f166)) ? YandexAds.class : super.mo10750(str);
    }
}
