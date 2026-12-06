package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.רּ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1207 extends AbstractC1103 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final AbstractC1103 f3689;

    public C1207(AbstractC1103 abstractC1103) {
        this.f3689 = abstractC1103;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        AbstractC1103 abstractC1103 = this.f3689;
        AbstractC1103 abstractC11032 = ((C1207) obj).f3689;
        return abstractC1103 != null ? abstractC1103.equals(abstractC11032) : abstractC11032 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final int hashCode() {
        AbstractC1103 abstractC1103 = this.f3689;
        if (abstractC1103 != null) {
            return abstractC1103.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return AbstractC1169.m11281("vw==\n", "lilNJGve0N4=\n", new StringBuilder().append(StringFog.decrypt("Lw==\n", "B2Leu2BZOms=\n")).append(this.f3689));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        return this.f3689.m11208(c0903, c1212);
    }
}
