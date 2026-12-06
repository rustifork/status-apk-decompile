package com.ironsource.adqualitysdk.sdk.i;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﱢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1252 extends AbstractC1103 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C5055e0 f3844;

    public C1252(C5055e0 c5055e0) {
        this.f3844 = c5055e0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C5055e0 c5055e0 = this.f3844;
        C5055e0 c5055e02 = ((C1252) obj).f3844;
        return c5055e0 != null ? c5055e0.equals(c5055e02) : c5055e02 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final int hashCode() {
        int iHashCode = C1252.class.hashCode() * 31;
        C5055e0 c5055e0 = this.f3844;
        return iHashCode + (c5055e0 != null ? c5055e0.hashCode() : 0);
    }

    public final String toString() {
        return AbstractC1169.m11281("tB0=\n", "nzaclctvWQE=\n", new StringBuilder().append(this.f3844.f411));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        C1046 c1046M11208 = this.f3844.m11208(c0903, c1212);
        c0903.m11059(this.f3844.f411, Integer.valueOf(c1046M11208.m11167().intValue() + 1));
        return c1046M11208;
    }
}
