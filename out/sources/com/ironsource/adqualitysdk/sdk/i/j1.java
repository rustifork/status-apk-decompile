package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: loaded from: classes13.dex */
public final class j1 extends AbstractC0612 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final AbstractC0612 f463;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final AbstractC1103 f464;

    public j1(AbstractC1103 abstractC1103, AbstractC0612 abstractC0612) {
        this.f464 = abstractC1103;
        this.f463 = abstractC0612;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        AbstractC1103 abstractC1103 = this.f464;
        if (abstractC1103 == null ? j1Var.f464 != null : !abstractC1103.equals(j1Var.f464)) {
            return false;
        }
        AbstractC0612 abstractC0612 = this.f463;
        AbstractC0612 abstractC06122 = j1Var.f463;
        return abstractC0612 != null ? abstractC0612.equals(abstractC06122) : abstractC06122 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    public final int hashCode() {
        AbstractC1103 abstractC1103 = this.f464;
        int iHashCode = (abstractC1103 != null ? abstractC1103.hashCode() : 0) * 31;
        AbstractC0612 abstractC0612 = this.f463;
        return iHashCode + (abstractC0612 != null ? abstractC0612.hashCode() : 0);
    }

    public final String toString() {
        return StringFog.decrypt("fH2KMa2pGg==\n", "CxXjXciJMuA=\n") + this.f464 + StringFog.decrypt("j/k=\n", "ptl1+rpgmfQ=\n") + this.f463;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final int mo10805(C0903 c0903) {
        return 0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10779(C0903 c0903, C1212 c1212) {
        while (this.f464.m11208(c0903, c1212).m11168()) {
            C1046 c1046M10946 = this.f463.m10946(c0903, c1212);
            if (c1046M10946.f3101) {
                break;
            }
            if (c1046M10946.f3102) {
                return c1046M10946;
            }
        }
        return new C1046(null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final int mo10804() {
        return this.f463.mo10804();
    }
}
