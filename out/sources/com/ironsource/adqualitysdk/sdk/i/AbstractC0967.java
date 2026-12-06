package com.ironsource.adqualitysdk.sdk.i;

import java.math.BigDecimal;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᚆ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0967 extends AbstractC1221 {
    public AbstractC0967(AbstractC1103 abstractC1103, AbstractC1103 abstractC11032) {
        super(abstractC1103, abstractC11032);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        Object obj = this.f3736.m11208(c0903, c1212).f3103;
        Object obj2 = this.f3735.m11208(c0903, c1212).f3103;
        try {
            return new C1046(Boolean.valueOf(mo11048(new BigDecimal(obj.toString()).compareTo(new BigDecimal(obj2.toString())))));
        } catch (Exception unused) {
            return ((obj instanceof String) && (obj2 instanceof String)) ? new C1046(Boolean.valueOf(mo11002((String) obj, (String) obj2))) : new C1046(Boolean.valueOf(mo11001(obj, obj2)));
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public abstract boolean mo11048(int i);

    /* JADX INFO: renamed from: ﾒ */
    public abstract boolean mo11001(Object obj, Object obj2);

    /* JADX INFO: renamed from: ﾒ */
    public abstract boolean mo11002(String str, String str2);
}
