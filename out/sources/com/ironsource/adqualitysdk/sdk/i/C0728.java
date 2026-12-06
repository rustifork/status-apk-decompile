package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ন, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0728 extends AbstractC1103 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final AbstractC1103[] f1888;

    public C0728(ArrayList arrayList) {
        AbstractC1103[] abstractC1103Arr = new AbstractC1103[arrayList.size()];
        this.f1888 = abstractC1103Arr;
        arrayList.toArray(abstractC1103Arr);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (super.equals(obj)) {
            return Arrays.equals(this.f1888, ((C0728) obj).f1888);
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final int hashCode() {
        return Arrays.hashCode(this.f1888);
    }

    public final String toString() {
        return AbstractC1169.m11281("zg==\n", "k2gHXfNLo04=\n", new StringBuilder().append(StringFog.decrypt("Hw==\n", "RNchdj7Lrpc=\n")).append(AbstractC1103.m11207(this.f1888)));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC1103 abstractC1103 : this.f1888) {
            arrayList.add(abstractC1103.m11208(c0903, c1212).f3103);
        }
        return new C1046(arrayList);
    }
}
