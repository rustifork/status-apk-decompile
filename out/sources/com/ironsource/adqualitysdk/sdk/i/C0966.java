package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᚁ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0966 extends AbstractC1250 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final AbstractC0612[] f2665;

    public C0966(ArrayList arrayList, byte b) {
        super(b);
        AbstractC0612[] abstractC0612Arr = new AbstractC0612[arrayList.size()];
        this.f2665 = abstractC0612Arr;
        arrayList.toArray(abstractC0612Arr);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (super.equals(obj)) {
            return Arrays.equals(this.f2665, ((C0966) obj).f2665);
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    public final int hashCode() {
        return Arrays.hashCode(this.f2665);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("rzo=\n", "1DAtlHqbBls=\n"));
        for (AbstractC0612 abstractC0612 : this.f2665) {
            byte b = this.f3841;
            for (int i = 0; i < b; i++) {
                sb.append("  ");
            }
            sb.append(abstractC0612.toString());
            sb.append("\n");
        }
        int i2 = this.f3841 - 1;
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("  ");
        }
        sb.append(StringFog.decrypt("IQ==\n", "XGeIplefFOU=\n"));
        return sb.toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10779(C0903 c0903, C1212 c1212) {
        C1046 c1046 = new C1046(null);
        C0903 c09032 = new C0903(new HashMap(), c0903, false);
        int i = c0903.f2471;
        c0903.f2471 = 0;
        for (AbstractC0612 abstractC0612 : this.f2665) {
            c1046 = abstractC0612.m10946(c09032, c1212);
            if (c1046.f3102 || c1046.f3101 || c1046.f3100) {
                c0903.f2471 = i;
                return c1046;
            }
            c0903.f2471++;
        }
        c0903.f2471 = i;
        return c1046;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ */
    public final int mo10804() {
        int iMo10804 = 2;
        for (AbstractC0612 abstractC0612 : this.f2665) {
            iMo10804 += abstractC0612.mo10804();
        }
        return iMo10804;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ */
    public final int mo10805(C0903 c0903) {
        int iMo10804 = 1;
        for (int i = 0; i < c0903.f2471; i++) {
            iMo10804 += this.f2665[i].mo10804();
        }
        return iMo10804;
    }
}
