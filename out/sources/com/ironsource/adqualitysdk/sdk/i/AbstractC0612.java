package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ՙ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0612 {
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
    public final C1046 m10946(C0903 c0903, C1212 c1212) {
        try {
            c0903.f2473.add(this);
            C1046 c1046Mo10779 = mo10779(c0903, c1212);
            c0903.m11058(this);
            return c1046Mo10779;
        } catch (AbstractC0817 e) {
            throw e;
        } catch (Throwable th) {
            throw new C1305(c1212, c0903, StringFog.decrypt("2iQaFDvfhlD6NR0PIJGECOwiCQ8skoZG63Y=\n", "n1Zoe0n/4yg=\n") + this + "\n" + th, th);
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public int mo10804() {
        return 1;
    }

    /* JADX INFO: renamed from: ﾒ */
    public int mo10805(C0903 c0903) {
        return 1;
    }

    /* JADX INFO: renamed from: ﾒ */
    public abstract C1046 mo10779(C0903 c0903, C1212 c1212);
}
