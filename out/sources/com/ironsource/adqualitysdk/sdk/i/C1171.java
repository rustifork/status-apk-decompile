package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.丨, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1171 extends AbstractC0729 {
    public C1171(AbstractC1103 abstractC1103, AbstractC1103 abstractC11032) {
        super(abstractC1103, abstractC11032);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0729
    /* JADX INFO: renamed from: ﾒ */
    public final Number mo10999(Number number, Number number2) {
        if ((number instanceof Double) || (number2 instanceof Double)) {
            return Double.valueOf(number2.doubleValue() * number.doubleValue());
        }
        if ((number instanceof Long) || (number2 instanceof Long)) {
            return Long.valueOf(number2.longValue() * number.longValue());
        }
        return Integer.valueOf(number2.intValue() * number.intValue());
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1221
    /* JADX INFO: renamed from: ﾒ */
    public final String mo11047() {
        return StringFog.decrypt("Gw==\n", "MYZoq+Tox+0=\n");
    }
}
