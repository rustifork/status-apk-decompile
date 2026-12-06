package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ị, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1084 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String f3184;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String f3185;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final List f3186;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean f3187;

    public C1084(boolean z, List list, String str, String str2) {
        this.f3187 = z;
        this.f3186 = Collections.unmodifiableList(new ArrayList(list));
        this.f3185 = str;
        this.f3184 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1084.class == obj.getClass()) {
            C1084 c1084 = (C1084) obj;
            if (this.f3187 != c1084.f3187 || !this.f3186.equals(c1084.f3186)) {
                return false;
            }
            String str = this.f3185;
            if (str == null ? c1084.f3185 != null : !str.equals(c1084.f3185)) {
                return false;
            }
            String str2 = this.f3184;
            String str3 = c1084.f3184;
            if (str2 != null) {
                return str2.equals(str3);
            }
            if (str3 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f3186.hashCode() + ((this.f3187 ? 1 : 0) * 31)) * 31;
        String str = this.f3185;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f3184;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return StringFog.decrypt("eUIFasi0l+B7VRlpzaSJ4VxTCXnSo88=\n", "KTBqHKHQ8pI=\n") + this.f3187 + StringFog.decrypt("1wz8XWnTMtSIEQ==\n", "+yyPNA69U7g=\n") + this.f3186 + StringFog.decrypt("9uobTmSdg0v9\n", "2spvIQ/47XY=\n") + this.f3185 + '\'' + StringFog.decrypt("bG6+UOwIcWtn\n", "QE7bIp5nA1Y=\n") + this.f3184 + "'}";
    }
}
