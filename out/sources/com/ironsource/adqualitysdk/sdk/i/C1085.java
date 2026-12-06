package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ị, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1085 extends AbstractC1221 {
    public C1085(AbstractC1103 abstractC1103, AbstractC1103 abstractC11032) {
        super(abstractC1103, abstractC11032);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        C1046 c1046M11208 = this.f3736.m11208(c0903, c1212);
        C1046 c1046M112082 = this.f3735.m11208(c0903, c1212);
        if ((c1046M11208.f3103 instanceof String) || (c1046M112082.f3103 instanceof String)) {
            return new C1046("" + c1046M11208.f3103 + c1046M112082.f3103);
        }
        Number numberM11167 = c1046M11208.m11167();
        Number numberM111672 = c1046M112082.m11167();
        if ((numberM11167 instanceof Double) || (numberM111672 instanceof Double)) {
            return new C1046(Double.valueOf(numberM111672.doubleValue() + numberM11167.doubleValue()));
        }
        if ((numberM11167 instanceof Long) || (numberM111672 instanceof Long)) {
            return new C1046(Long.valueOf(numberM111672.longValue() + numberM11167.longValue()));
        }
        return new C1046(Integer.valueOf(numberM111672.intValue() + numberM11167.intValue()));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1221
    /* JADX INFO: renamed from: ﾒ */
    public final String mo11047() {
        return StringFog.decrypt("8Q==\n", "2gbxT+w7Ghc=\n");
    }
}
