package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ḻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1061 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final ConcurrentHashMap f3124 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final byte[] m11169() {
        C1067 c1067 = (C1067) this.f3124.get(1);
        if (c1067 == null) {
            throw new IllegalArgumentException(StringFog.decrypt("Nhlr3W9J3VwKViDLcxvNVg0YL45sVNkZExMyjkN/kRk=\n", "eHZLrgo7qzk=\n") + 1);
        }
        byte[] bArrM11172 = c1067.m11172();
        byte[] bArr = new byte[bArrM11172.length];
        System.arraycopy(bArrM11172, 0, bArr, 0, bArrM11172.length);
        return bArr;
    }
}
