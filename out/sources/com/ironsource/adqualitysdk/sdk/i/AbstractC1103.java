package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ἵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC1103 {
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m11207(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        int length = objArr.length;
        boolean z = true;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            if (!z) {
                sb.append(StringFog.decrypt("t9M=\n", "m/NdpebgMCk=\n"));
            }
            if (obj instanceof String) {
                sb.append(StringFog.decrypt("jA==\n", "ro/wrOpOyXk=\n"));
                sb.append(obj);
                sb.append(StringFog.decrypt("/w==\n", "3ZxNMNzhDAQ=\n"));
            } else {
                sb.append(obj);
            }
            i++;
            z = false;
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass();
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C1046 m11208(C0903 c0903, C1212 c1212) {
        C1046 c1046Mo10778 = mo10778(c0903, c1212);
        if (c1046Mo10778 != null) {
            Object obj = c1046Mo10778.f3103;
            if (obj instanceof AbstractC1103) {
                return ((AbstractC1103) obj).m11208(c0903, c1212);
            }
        }
        return c1046Mo10778;
    }

    /* JADX INFO: renamed from: ﾒ */
    public abstract C1046 mo10778(C0903 c0903, C1212 c1212);
}
