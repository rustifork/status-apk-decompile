package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5067k extends AbstractC1103 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final AbstractC1103 f465;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final AbstractC1103 f466;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final AbstractC1103 f467;

    public C5067k(AbstractC1103 abstractC1103, AbstractC1103 abstractC11032, AbstractC1103 abstractC11033) {
        this.f467 = abstractC1103;
        this.f466 = abstractC11032;
        this.f465 = abstractC11033;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C5067k c5067k = (C5067k) obj;
        AbstractC1103 abstractC1103 = this.f467;
        if (abstractC1103 == null ? c5067k.f467 != null : !abstractC1103.equals(c5067k.f467)) {
            return false;
        }
        AbstractC1103 abstractC11032 = this.f466;
        if (abstractC11032 == null ? c5067k.f466 != null : !abstractC11032.equals(c5067k.f466)) {
            return false;
        }
        AbstractC1103 abstractC11033 = this.f465;
        AbstractC1103 abstractC11034 = c5067k.f465;
        return abstractC11033 != null ? abstractC11033.equals(abstractC11034) : abstractC11034 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final int hashCode() {
        AbstractC1103 abstractC1103 = this.f467;
        int iHashCode = (abstractC1103 != null ? abstractC1103.hashCode() : 0) * 31;
        AbstractC1103 abstractC11032 = this.f466;
        int iHashCode2 = (iHashCode + (abstractC11032 != null ? abstractC11032.hashCode() : 0)) * 31;
        AbstractC1103 abstractC11033 = this.f465;
        return iHashCode2 + (abstractC11033 != null ? abstractC11033.hashCode() : 0);
    }

    public final String toString() {
        return this.f467 + StringFog.decrypt("iZc5\n", "qagZszQJRlg=\n") + this.f466 + StringFog.decrypt("d3L9\n", "V0jdDSKPBBg=\n") + this.f465;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        return this.f467.m11208(c0903, c1212).m11168() ? this.f466.m11208(c0903, c1212) : this.f465.m11208(c0903, c1212);
    }
}
