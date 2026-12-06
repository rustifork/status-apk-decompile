package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.у, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0572 extends AbstractC0612 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final AbstractC0612 f1450;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final AbstractC1103 f1451;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final AbstractC1103 f1452;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final AbstractC1103 f1453;

    public C0572(AbstractC1103 abstractC1103, AbstractC1103 abstractC11032, AbstractC1103 abstractC11033, AbstractC0612 abstractC0612) {
        this.f1453 = abstractC1103;
        this.f1452 = abstractC11032;
        this.f1451 = abstractC11033;
        this.f1450 = abstractC0612;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C0572 c0572 = (C0572) obj;
        AbstractC1103 abstractC1103 = this.f1453;
        if (abstractC1103 == null ? c0572.f1453 != null : !abstractC1103.equals(c0572.f1453)) {
            return false;
        }
        AbstractC1103 abstractC11032 = this.f1452;
        if (abstractC11032 == null ? c0572.f1452 != null : !abstractC11032.equals(c0572.f1452)) {
            return false;
        }
        AbstractC1103 abstractC11033 = this.f1451;
        if (abstractC11033 == null ? c0572.f1451 != null : !abstractC11033.equals(c0572.f1451)) {
            return false;
        }
        AbstractC0612 abstractC0612 = this.f1450;
        AbstractC0612 abstractC06122 = c0572.f1450;
        return abstractC0612 != null ? abstractC0612.equals(abstractC06122) : abstractC06122 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    public final int hashCode() {
        AbstractC1103 abstractC1103 = this.f1453;
        int iHashCode = (abstractC1103 != null ? abstractC1103.hashCode() : 0) * 31;
        AbstractC1103 abstractC11032 = this.f1452;
        int iHashCode2 = (iHashCode + (abstractC11032 != null ? abstractC11032.hashCode() : 0)) * 31;
        AbstractC1103 abstractC11033 = this.f1451;
        int iHashCode3 = (iHashCode2 + (abstractC11033 != null ? abstractC11033.hashCode() : 0)) * 31;
        AbstractC0612 abstractC0612 = this.f1450;
        return iHashCode3 + (abstractC0612 != null ? abstractC0612.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("0pXZB50=\n", "tPqrJ7WrP6o=\n"));
        AbstractC1103 abstractC1103 = this.f1453;
        if (abstractC1103 != null) {
            sb.append(abstractC1103);
        }
        sb.append(StringFog.decrypt("EA8=\n", "Ky8xXyZgp4M=\n"));
        sb.append(this.f1452);
        sb.append(StringFog.decrypt("Ep0=\n", "Kb2/9RN3Hd8=\n"));
        AbstractC1103 abstractC11032 = this.f1451;
        if (abstractC11032 != null) {
            sb.append(abstractC11032);
        }
        sb.append(StringFog.decrypt("xZY=\n", "7LZV7gDHJtQ=\n"));
        sb.append(this.f1450);
        return sb.toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ */
    public final int mo10805(C0903 c0903) {
        return 0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10779(C0903 c0903, C1212 c1212) {
        AbstractC1103 abstractC1103 = this.f1453;
        if (abstractC1103 != null) {
            abstractC1103.m11208(c0903, c1212);
        }
        while (this.f1452.m11208(c0903, c1212).m11168()) {
            C1046 c1046M10946 = this.f1450.m10946(c0903, c1212);
            if (c1046M10946.f3101) {
                break;
            }
            if (c1046M10946.f3102) {
                return c1046M10946;
            }
            AbstractC1103 abstractC11032 = this.f1451;
            if (abstractC11032 != null) {
                abstractC11032.m11208(c0903, c1212);
            }
        }
        return new C1046(null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ */
    public final int mo10804() {
        return this.f1450.mo10804();
    }
}
