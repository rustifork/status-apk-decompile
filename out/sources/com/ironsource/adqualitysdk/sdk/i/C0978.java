package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴗ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0978 extends AbstractC1103 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final AbstractC1103 f2678;

    public C0978(AbstractC1103 abstractC1103) {
        this.f2678 = abstractC1103;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        AbstractC1103 abstractC1103 = this.f2678;
        AbstractC1103 abstractC11032 = ((C0978) obj).f2678;
        return abstractC1103 != null ? abstractC1103.equals(abstractC11032) : abstractC11032 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final int hashCode() {
        int iHashCode = C0978.class.hashCode() * 31;
        AbstractC1103 abstractC1103 = this.f2678;
        return iHashCode + (abstractC1103 != null ? abstractC1103.hashCode() : 0);
    }

    public final String toString() {
        return StringFog.decrypt("qg==\n", "i0Z62JRDuL0=\n") + this.f2678;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        return new C1046(Boolean.valueOf(!this.f2678.m11208(c0903, c1212).m11168()));
    }
}
