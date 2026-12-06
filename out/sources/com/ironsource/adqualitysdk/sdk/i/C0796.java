package com.ironsource.adqualitysdk.sdk.i;

import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᐞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0796 {

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public C1143 f2148;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public int f2157;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public List f2158;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public Class f2159;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public Class f2160;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public Class f2161;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public int f2156 = -1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public int f2155 = -1;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public int f2154 = -1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public int f2153 = -1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public int f2152 = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public int f2151 = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public int f2150 = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public boolean f2149 = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0796.class == obj.getClass()) {
            C0796 c0796 = (C0796) obj;
            if (this.f2157 != c0796.f2157 || this.f2156 != c0796.f2156 || this.f2155 != c0796.f2155 || this.f2154 != c0796.f2154 || this.f2153 != c0796.f2153 || this.f2152 != c0796.f2152 || this.f2151 != c0796.f2151 || this.f2150 != c0796.f2150 || this.f2149 != c0796.f2149) {
                return false;
            }
            Class cls = this.f2161;
            if (cls == null ? c0796.f2161 != null : !cls.equals(c0796.f2161)) {
                return false;
            }
            Class cls2 = this.f2160;
            if (cls2 == null ? c0796.f2160 != null : !cls2.equals(c0796.f2160)) {
                return false;
            }
            Class cls3 = this.f2159;
            if (cls3 == null ? c0796.f2159 != null : !cls3.equals(c0796.f2159)) {
                return false;
            }
            List list = this.f2158;
            if (list == null ? c0796.f2158 != null : !list.equals(c0796.f2158)) {
                return false;
            }
            C1143 c1143 = this.f2148;
            C1143 c11432 = c0796.f2148;
            if (c1143 != null) {
                return c1143.equals(c11432);
            }
            if (c11432 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Class cls = this.f2161;
        int iHashCode = (cls != null ? cls.hashCode() : 0) * 31;
        Class cls2 = this.f2160;
        int iHashCode2 = (iHashCode + (cls2 != null ? cls2.hashCode() : 0)) * 31;
        Class cls3 = this.f2159;
        int iHashCode3 = (iHashCode2 + (cls3 != null ? cls3.hashCode() : 0)) * 31;
        List list = this.f2158;
        int iHashCode4 = (((((((((((((((((((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.f2157) * 31) + this.f2156) * 31) + this.f2155) * 31) + this.f2154) * 31) + this.f2153) * 31) + this.f2152) * 31) + this.f2151) * 31) + this.f2150) * 31) + (this.f2149 ? 1 : 0)) * 31;
        C1143 c1143 = this.f2148;
        return iHashCode4 + (c1143 != null ? c1143.hashCode() : 0);
    }
}
