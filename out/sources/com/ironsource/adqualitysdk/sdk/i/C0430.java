package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ǰ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0430 extends AbstractC1250 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final AbstractC0612 f955;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final AbstractC0612 f956;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final AbstractC1103 f957;

    public C0430(AbstractC1103 abstractC1103, AbstractC0612 abstractC0612, AbstractC0612 abstractC06122, byte b) {
        super(b);
        this.f957 = abstractC1103;
        this.f956 = abstractC0612;
        this.f955 = abstractC06122;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C0430 c0430 = (C0430) obj;
        AbstractC1103 abstractC1103 = this.f957;
        if (abstractC1103 == null ? c0430.f957 != null : !abstractC1103.equals(c0430.f957)) {
            return false;
        }
        AbstractC0612 abstractC0612 = this.f956;
        if (abstractC0612 == null ? c0430.f956 != null : !abstractC0612.equals(c0430.f956)) {
            return false;
        }
        AbstractC0612 abstractC06122 = this.f955;
        AbstractC0612 abstractC06123 = c0430.f955;
        return abstractC06122 != null ? abstractC06122.equals(abstractC06123) : abstractC06123 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    public final int hashCode() {
        AbstractC1103 abstractC1103 = this.f957;
        int iHashCode = (abstractC1103 != null ? abstractC1103.hashCode() : 0) * 31;
        AbstractC0612 abstractC0612 = this.f956;
        int iHashCode2 = (iHashCode + (abstractC0612 != null ? abstractC0612.hashCode() : 0)) * 31;
        AbstractC0612 abstractC06122 = this.f955;
        return iHashCode2 + (abstractC06122 != null ? abstractC06122.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("LuL2hg==\n", "R4TWrudQ0bQ=\n"));
        sb.append(this.f957);
        sb.append(StringFog.decrypt("DiI=\n", "JwL31lJHTWo=\n"));
        sb.append(this.f956);
        if (this.f955 != null) {
            if (this.f956 instanceof C0966) {
                sb.append(ServerSentEventKt.SPACE);
            } else {
                sb.append("\n");
                byte b = this.f3841;
                for (int i = 0; i < b; i++) {
                    sb.append("  ");
                }
            }
            sb.append(StringFog.decrypt("zn5NizE=\n", "qxI+7hFcdCo=\n"));
            sb.append(this.f955);
        }
        return sb.toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10779(C0903 c0903, C1212 c1212) {
        if (this.f957.m11208(c0903, c1212).m11168()) {
            return this.f956.m10946(c0903, c1212);
        }
        if (this.f955 == null) {
            return new C1046(Boolean.FALSE);
        }
        c0903.f2472.add(this);
        return this.f955.m10946(c0903, c1212);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ */
    public final int mo10804() {
        int iMo10804 = this.f956.mo10804();
        AbstractC0612 abstractC0612 = this.f955;
        if (abstractC0612 == null) {
            return iMo10804;
        }
        int iMo108042 = abstractC0612.mo10804() + iMo10804;
        return this.f956 instanceof C0966 ? iMo108042 - 1 : iMo108042;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ */
    public final int mo10805(C0903 c0903) {
        if (!c0903.f2472.contains(this)) {
            return 0;
        }
        int iMo10804 = this.f956.mo10804();
        return this.f956 instanceof C0966 ? iMo10804 - 1 : iMo10804;
    }
}
