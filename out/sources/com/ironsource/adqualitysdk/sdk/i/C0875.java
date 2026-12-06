package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᓯ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0875 extends AbstractC1103 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String f2378;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final AbstractC1103 f2379;

    public C0875(AbstractC1103 abstractC1103, String str) {
        this.f2379 = abstractC1103;
        this.f2378 = str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C0875 c0875 = (C0875) obj;
        AbstractC1103 abstractC1103 = this.f2379;
        if (abstractC1103 == null ? c0875.f2379 != null : !abstractC1103.equals(c0875.f2379)) {
            return false;
        }
        String str = this.f2378;
        String str2 = c0875.f2378;
        return str != null ? str.equals(str2) : str2 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final int hashCode() {
        AbstractC1103 abstractC1103 = this.f2379;
        int iHashCode = (abstractC1103 != null ? abstractC1103.hashCode() : 0) * 31;
        String str = this.f2378;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return this.f2379.toString() + StringFog.decrypt("zA==\n", "4iX8u5PO46I=\n") + this.f2378;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        C1143 c1143M11032;
        Object obj = this.f2379.m11208(c0903, c1212).f3103;
        if (!(obj instanceof C1212)) {
            try {
                return new C1046(obj.getClass().getDeclaredField(this.f2378).get(obj));
            } catch (IllegalAccessException | NoSuchFieldException e) {
                throw new C1305(c1212, c0903, AbstractC1169.m11281("og==\n", "hS3MoDKxqWo=\n", new StringBuilder().append(StringFog.decrypt("/b7sqktgdNTZoOukTSl/xZiq96BVJDHD26/7tkpgNg==\n", "uMyexTlAEaI=\n")).append(this)), e);
            }
        }
        C1212 c12122 = (C1212) obj;
        String str = this.f2378;
        if (str != null) {
            c1143M11032 = c12122.f3721.m11032(str);
        } else {
            c12122.getClass();
            c1143M11032 = null;
        }
        return new C1046(c1143M11032);
    }
}
