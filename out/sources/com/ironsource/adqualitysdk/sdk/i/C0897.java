package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᔅ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0897 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String f2463;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f2464;

    public C0897(String str, String str2) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException(StringFog.decrypt("Ijzrscm3O2oYF86x0qc6bVEWz+WfsCw5ExTB/9Q=\n", "cXigkb/SSRk=\n"));
        }
        if (str2 == null || str2.trim().isEmpty()) {
            throw new IllegalArgumentException(StringFog.decrypt("AIN5nC+WTyoggGGcC6ccNmGdZshGsApiI59o0g0=\n", "QfMJvGbSb0I=\n"));
        }
        this.f2464 = str;
        this.f2463 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0897)) {
            return false;
        }
        C0897 c0897 = (C0897) obj;
        c0897.getClass();
        return this.f2464.equals(c0897.f2464) && this.f2463.equals(c0897.f2463);
    }

    public final int hashCode() {
        Long l = 300000L;
        return l.hashCode() + ((((((this.f2463.hashCode() + (this.f2464.hashCode() * 31)) * 31) + 2) * 31) + 2) * 31);
    }

    public final String toString() {
        return AbstractC0542.m10928("34m2wRceowmW2q/BAjqZD5beltNS\n", "86nboG9KymQ=\n", new StringBuilder().append(StringFog.decrypt("3IbQCRck03H2hsE/Ci/5eeiYwBgOF/pi/IrcElhm\n", "j+OzfGVBnxA=\n")).append(this.f2464).append('\'').append(StringFog.decrypt("yYs5W0wFACmE2DAWGw==\n", "5atYKzxMZGE=\n")).append(this.f2463).append('\'').append(StringFog.decrypt("nfSXkN9SjKbDudo=\n", "sdTn/L4m6sk=\n")).append(2).append(StringFog.decrypt("xPOIaTPHh3iboIJpMOOMbY3u\n", "6NPrBl639R0=\n")).append(2), "300000}");
    }
}
