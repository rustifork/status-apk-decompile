package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5092x extends AbstractC0612 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final C5055e0 f611;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0966 f612;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0966 f613;

    public C5092x(C0966 c0966, C0966 c09662, C5055e0 c5055e0) {
        this.f613 = c0966;
        this.f612 = c09662;
        this.f611 = c5055e0;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C5092x c5092x = (C5092x) obj;
        C0966 c0966 = this.f613;
        if (c0966 == null ? c5092x.f613 != null : !c0966.equals(c5092x.f613)) {
            return false;
        }
        C0966 c09662 = this.f612;
        if (c09662 == null ? c5092x.f612 != null : !c09662.equals(c5092x.f612)) {
            return false;
        }
        C5055e0 c5055e0 = this.f611;
        C5055e0 c5055e02 = c5092x.f611;
        return c5055e0 != null ? c5055e0.equals(c5055e02) : c5055e02 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    public final int hashCode() {
        C0966 c0966 = this.f613;
        int iHashCode = (c0966 != null ? Arrays.hashCode(c0966.f2665) : 0) * 31;
        C0966 c09662 = this.f612;
        int iHashCode2 = (iHashCode + (c09662 != null ? Arrays.hashCode(c09662.f2665) : 0)) * 31;
        C5055e0 c5055e0 = this.f611;
        return iHashCode2 + (c5055e0 != null ? c5055e0.hashCode() : 0);
    }

    public final String toString() {
        return StringFog.decrypt("E35UqA==\n", "ZwwtiPQeNP8=\n") + this.f613 + StringFog.decrypt("VdxHhKmlT4Q=\n", "db8m8MrNb6w=\n") + this.f611 + StringFog.decrypt("Wic=\n", "cwdb1oOuRls=\n") + this.f612;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10779(C0903 c0903, C1212 c1212) {
        try {
            C0966 c0966 = this.f613;
            if (c0966 != null) {
                return c0966.m10946(new C0903(new HashMap(), c0903, false), c1212);
            }
        } catch (Throwable th) {
            if (this.f612 != null) {
                c0903.f2472.add(this);
                HashMap map = new HashMap();
                C5055e0 c5055e0 = this.f611;
                if (c5055e0 != null) {
                    map.put(AbstractC0488.m10898(c5055e0.f411), th);
                }
                return this.f612.m10946(new C0903(map, c0903, false), c1212);
            }
        }
        return new C1046(null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ */
    public final int mo10804() {
        return (this.f612.mo10804() + this.f613.mo10804()) - 1;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ */
    public final int mo10805(C0903 c0903) {
        if (c0903.f2472.contains(this)) {
            return this.f613.mo10804() - 1;
        }
        return 0;
    }
}
