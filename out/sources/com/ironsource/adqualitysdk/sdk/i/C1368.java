package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﾘ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1368 extends AbstractC1103 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C5055e0 f4142;

    public C1368(C5055e0 c5055e0) {
        this.f4142 = c5055e0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C5055e0 c5055e0 = this.f4142;
        C5055e0 c5055e02 = ((C1368) obj).f4142;
        return c5055e0 != null ? c5055e0.equals(c5055e02) : c5055e02 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final int hashCode() {
        int iHashCode = C1368.class.hashCode() * 31;
        C5055e0 c5055e0 = this.f4142;
        return iHashCode + (c5055e0 != null ? c5055e0.hashCode() : 0);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        C1046 c1046M11208 = this.f4142.m11208(c0903, c1212);
        c0903.m11059(this.f4142.f411, Integer.valueOf(c1046M11208.m11167().intValue() - 1));
        return c1046M11208;
    }
}
