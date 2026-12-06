package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5055e0 extends AbstractC1103 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f411;

    public C5055e0(String str) {
        this.f411 = AbstractC0488.m10898(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (super.equals(obj)) {
            return this.f411.equals(((C5055e0) obj).f411);
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final int hashCode() {
        String str = this.f411;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return this.f411;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        C1143 c1143M11032;
        try {
            return new C1046(c0903.m11057(this.f411));
        } catch (Exception e) {
            String str = this.f411;
            if (str != null) {
                c1143M11032 = c1212.f3721.m11032(str);
            } else {
                c1212.getClass();
                c1143M11032 = null;
            }
            if (c1143M11032 != null) {
                return new C1046(c1143M11032);
            }
            throw new C1305(c1212, c0903, AbstractC1169.m11281("wQ==\n", "5idUfU86wy0=\n", new StringBuilder().append(StringFog.decrypt("ekfnVYBhGnheWeBbhigRaR9Q7UqAJAx9Vlr7GtU=\n", "PzWVOvJBfw4=\n")).append(this)), e);
        }
    }
}
