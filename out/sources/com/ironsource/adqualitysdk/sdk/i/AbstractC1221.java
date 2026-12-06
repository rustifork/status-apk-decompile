package com.ironsource.adqualitysdk.sdk.i;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﭡ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC1221 extends AbstractC1103 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final AbstractC1103 f3735;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final AbstractC1103 f3736;

    public AbstractC1221(AbstractC1103 abstractC1103, AbstractC1103 abstractC11032) {
        this.f3736 = abstractC1103;
        this.f3735 = abstractC11032;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        AbstractC1221 abstractC1221 = (AbstractC1221) obj;
        AbstractC1103 abstractC1103 = this.f3736;
        if (abstractC1103 == null ? abstractC1221.f3736 != null : !abstractC1103.equals(abstractC1221.f3736)) {
            return false;
        }
        AbstractC1103 abstractC11032 = this.f3735;
        AbstractC1103 abstractC11033 = abstractC1221.f3735;
        return abstractC11032 != null ? abstractC11032.equals(abstractC11033) : abstractC11033 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final int hashCode() {
        AbstractC1103 abstractC1103 = this.f3736;
        int iHashCode = (abstractC1103 != null ? abstractC1103.hashCode() : 0) * 31;
        AbstractC1103 abstractC11032 = this.f3735;
        return iHashCode + (abstractC11032 != null ? abstractC11032.hashCode() : 0);
    }

    public final String toString() {
        return this.f3736 + ServerSentEventKt.SPACE + mo11047() + ServerSentEventKt.SPACE + this.f3735;
    }

    /* JADX INFO: renamed from: ﾒ */
    public abstract String mo11047();
}
