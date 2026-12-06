package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ڑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0678 extends C0642 {

    /* JADX INFO: renamed from: ﺟ, reason: contains not printable characters */
    public static final String f1804 = StringFog.decrypt("64HDr7Gx9t7Tgt4=\n", "veSx3NjemJc=\n");

    public C0678(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.C0642, com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        return MobileAds.getVersion().toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.C0642, com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo10750(String str) {
        return (str.hashCode() == -1938329210 && str.equals(f1804)) ? VersionInfo.class : super.mo10750(str);
    }
}
