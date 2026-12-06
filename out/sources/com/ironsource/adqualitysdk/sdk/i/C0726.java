package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.দ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0726 extends AbstractC1103 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final AbstractC1103 f1886;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C5055e0 f1887;

    public C0726(C5055e0 c5055e0, AbstractC1103 abstractC1103) {
        this.f1887 = c5055e0;
        this.f1886 = abstractC1103;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C0726 c0726 = (C0726) obj;
        C5055e0 c5055e0 = this.f1887;
        if (c5055e0 == null ? c0726.f1887 != null : !c5055e0.equals(c0726.f1887)) {
            return false;
        }
        AbstractC1103 abstractC1103 = this.f1886;
        AbstractC1103 abstractC11032 = c0726.f1886;
        return abstractC1103 != null ? abstractC1103.equals(abstractC11032) : abstractC11032 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final int hashCode() {
        C5055e0 c5055e0 = this.f1887;
        int iHashCode = (c5055e0 != null ? c5055e0.hashCode() : 0) * 31;
        AbstractC1103 abstractC1103 = this.f1886;
        return iHashCode + (abstractC1103 != null ? abstractC1103.hashCode() : 0);
    }

    public final String toString() {
        return this.f1887 + StringFog.decrypt("1i7q\n", "9hPKYm/cfOA=\n") + this.f1886;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        C1046 c1046M11208 = this.f1886.m11208(c0903, c1212);
        c0903.m11059(this.f1887.f411, c1046M11208.f3103);
        return c1046M11208;
    }
}
