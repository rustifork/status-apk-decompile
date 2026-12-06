package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ι, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public class C0531 extends AbstractC0612 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final AbstractC1103 f1256;

    public C0531(AbstractC1103 abstractC1103) {
        this.f1256 = abstractC1103;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        AbstractC1103 abstractC1103 = this.f1256;
        AbstractC1103 abstractC11032 = ((C0531) obj).f1256;
        return abstractC1103 != null ? abstractC1103.equals(abstractC11032) : abstractC11032 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    public final int hashCode() {
        AbstractC1103 abstractC1103 = this.f1256;
        if (abstractC1103 != null) {
            return abstractC1103.hashCode();
        }
        return 0;
    }

    public String toString() {
        return this.f1256 != null ? AbstractC1169.m11281("4Q==\n", "2hiqD7a/DWA=\n", new StringBuilder().append(this.f1256)) : StringFog.decrypt("RA==\n", "f2j7W9wiKgE=\n");
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ */
    public C1046 mo10779(C0903 c0903, C1212 c1212) {
        AbstractC1103 abstractC1103 = this.f1256;
        return abstractC1103 != null ? abstractC1103.m11208(c0903, c1212) : new C1046(null);
    }
}
