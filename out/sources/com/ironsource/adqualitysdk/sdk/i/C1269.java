package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﺋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1269 extends AbstractC0729 {
    public C1269(AbstractC1103 abstractC1103, AbstractC1103 abstractC11032) {
        super(abstractC1103, abstractC11032);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0729
    /* JADX INFO: renamed from: ﾒ */
    public final Number mo10999(Number number, Number number2) {
        return ((number instanceof Double) || (number2 instanceof Double)) ? Double.valueOf(number.doubleValue() - number2.doubleValue()) : ((number instanceof Long) || (number2 instanceof Long)) ? Long.valueOf(number.longValue() - number2.longValue()) : Integer.valueOf(number.intValue() - number2.intValue());
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1221
    /* JADX INFO: renamed from: ﾒ */
    public final String mo11047() {
        return StringFog.decrypt("dg==\n", "W1RU3b2Gei4=\n");
    }
}
