package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ῑ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public class C1117 extends AbstractC1103 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f3285 = StringFog.decrypt("1Qud\n", "uWT6Y8el8y8=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final AbstractC1103[] f3286;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f3287;

    public C1117(String str, ArrayList arrayList) {
        this.f3287 = AbstractC0488.m10898(str);
        AbstractC1103[] abstractC1103Arr = new AbstractC1103[arrayList.size()];
        this.f3286 = abstractC1103Arr;
        arrayList.toArray(abstractC1103Arr);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C1117 c1117 = (C1117) obj;
        if (this.f3287.equals(c1117.f3287)) {
            return Arrays.equals(this.f3286, c1117.f3286);
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public int hashCode() {
        String str = this.f3287;
        return Arrays.hashCode(this.f3286) + ((str != null ? str.hashCode() : 0) * 31);
    }

    public String toString() {
        return mo10968(this.f3286);
    }

    /* JADX INFO: renamed from: ﾇ */
    public String mo10968(Object[] objArr) {
        return AbstractC1169.m11281("oA==\n", "iTVUB+S5lNI=\n", new StringBuilder().append(this.f3287).append(StringFog.decrypt("lQ==\n", "vScSt84d+TU=\n")).append(AbstractC1103.m11207(objArr)));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public C1046 mo10778(C0903 c0903, C1212 c1212) {
        C1143 c1143;
        ArrayList arrayList = new ArrayList();
        for (AbstractC1103 abstractC1103 : this.f3286) {
            arrayList.add(abstractC1103.m11208(c0903, c1212).f3103);
        }
        if (this.f3287.equals(f3285)) {
            AbstractC0927.m11093(StringFog.decrypt("fqtKDpN6Ew==\n", "LfkGUd81VN0=\n"), c1212.m11290() + StringFog.decrypt("dXM=\n", "T1Pu/9eG0Ko=\n") + arrayList.get(0), null, null);
            return new C1046(null);
        }
        try {
            c1143 = (C1143) c0903.m11057(this.f3287);
        } catch (Exception unused) {
            c1143 = null;
        }
        if (c1143 != null) {
            C1046 c1046M11251 = c1143.m11251(c0903, c0903.f2477, c1212, arrayList);
            return c1046M11251 != null ? new C1046(c1046M11251.f3103) : new C1046(null);
        }
        C1143 c1143M11032 = c1212.f3721.m11032(this.f3287);
        if (c1143M11032 == null) {
            return new C1046(c1212.f3719.mo10757(c1212, this.f3287, arrayList, c1212.f3717, c0903));
        }
        C1046 c1046M112512 = c1143M11032.m11251(c0903, c0903.f2477, c1212, arrayList);
        c1046M112512.f3102 = false;
        return c1046M112512;
    }
}
