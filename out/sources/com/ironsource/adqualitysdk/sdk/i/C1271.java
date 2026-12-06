package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﺏ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1271 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final C0982 f3898;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String f3899;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f3900;

    static {
        StringFog.decrypt("0H/TO6qfEtDhf9c2\n", "kx6wU8/MZr8=\n");
    }

    public C1271(C0982 c0982, String str, String str2) {
        this.f3899 = str2;
        this.f3900 = str;
        this.f3898 = c0982;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m11311(C1271 c1271) {
        c1271.getClass();
        return AbstractC1169.m11281("eQ==\n", "UMngT/hSF34=\n", new StringBuilder().append(StringFog.decrypt("UcT045HBwshgxPDu1Lo=\n", "EqWXi/SStqc=\n")).append(c1271.f3900));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11312(C1340 c1340, C1072 c1072) {
        synchronized (this) {
        }
        C0982.m11152().post(new C1283(this, c1340, c1072));
    }
}
