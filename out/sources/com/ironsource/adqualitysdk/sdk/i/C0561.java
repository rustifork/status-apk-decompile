package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.gms.ads.MobileAds;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.У, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0561 extends AbstractC0464 {
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0464
    /* JADX INFO: renamed from: ﻐ */
    public final String mo10752() {
        if (AbstractC0901.m11053(new C0567())) {
            return null;
        }
        return StringFog.decrypt("Y6J6RTASmkFsqDkKORmHSWmpOQw6DttHZL45JjgfnEpljHMY\n", "AM0Xa1d99SY=\n");
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0464
    /* JADX INFO: renamed from: ﻛ */
    public final Class mo10753() throws ClassNotFoundException {
        if (AbstractC0901.m11053(new C0567())) {
            throw new ClassNotFoundException();
        }
        return MobileAds.class;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0464
    /* JADX INFO: renamed from: ｋ */
    public final String mo10755() {
        return StringFog.decrypt("fs5O9kw=\n", "H6ojmS5QBfE=\n");
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0464
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC0548 mo10754() {
        try {
            if (Prode.class.getName().equals("com.ironsource.adqualitysdk.sdk.i.Prode")) {
                Class.forName(StringFog.decrypt("CMmIbS6Y12YHw8siJ5PKbgLCyyQkhJZgD9XLFSyFy2gEyKwtL5g=\n", "a6blQ0n3uAE=\n"));
            }
            return new C0678(StringFog.decrypt("fs5O9kw=\n", "H6ojmS5QBfE=\n"));
        } catch (Throwable unused) {
            return new C0642(StringFog.decrypt("fs5O9kw=\n", "H6ojmS5QBfE=\n"));
        }
    }
}
