package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴫ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0988 extends AbstractC1103 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f2721;

    public C0988(String str) {
        this.f2721 = AbstractC0488.m10898(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        String str = this.f2721;
        String str2 = ((C0988) obj).f2721;
        return str != null ? str.equals(str2) : str2 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final int hashCode() {
        String str = this.f2721;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return this.f2721;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        AbstractC0548 abstractC0548 = c1212.f3718;
        String str = this.f2721;
        return new C1046(abstractC0548.m10931(str.substring(0, str.length() - StringFog.decrypt("bku/l7Pn\n", "QCjT9sCU6SU=\n").length()), true));
    }
}
