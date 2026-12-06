package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0655 extends AbstractC1103 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final AbstractC1103 f1766;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final AbstractC1103 f1767;

    public AbstractC0655(AbstractC1103 abstractC1103, AbstractC1103 abstractC11032) {
        this.f1767 = abstractC1103;
        this.f1766 = abstractC11032;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        AbstractC0655 abstractC0655 = (AbstractC0655) obj;
        AbstractC1103 abstractC1103 = this.f1767;
        if (abstractC1103 == null ? abstractC0655.f1767 != null : !abstractC1103.equals(abstractC0655.f1767)) {
            return false;
        }
        AbstractC1103 abstractC11032 = this.f1766;
        AbstractC1103 abstractC11033 = abstractC0655.f1766;
        return abstractC11032 != null ? abstractC11032.equals(abstractC11033) : abstractC11033 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public int hashCode() {
        AbstractC1103 abstractC1103 = this.f1767;
        int iHashCode = (abstractC1103 != null ? abstractC1103.hashCode() : 0) * 31;
        AbstractC1103 abstractC11032 = this.f1766;
        return iHashCode + (abstractC11032 != null ? abstractC11032.hashCode() : 0);
    }

    public String toString() {
        return AbstractC1169.m11281("rA==\n", "8bdGvWB/56M=\n", new StringBuilder().append(this.f1767.toString()).append(StringFog.decrypt("pw==\n", "/I2tFuTXllE=\n")).append(this.f1766.toString()));
    }
}
