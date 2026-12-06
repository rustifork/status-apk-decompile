package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5058f0 extends AbstractC0612 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final ArrayList f414;

    public C5058f0(ArrayList arrayList) {
        this.f414 = arrayList;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (super.equals(obj)) {
            return this.f414.equals(((C5058f0) obj).f414);
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    public final int hashCode() {
        return this.f414.hashCode() + (C5058f0.class.hashCode() * 31);
    }

    public final String toString() {
        return AbstractC1169.m11281("pg==\n", "napx5J3S/rc=\n", new StringBuilder().append(StringFog.decrypt("abJoag==\n", "H9MaSuZbT7I=\n")).append(TextUtils.join(StringFog.decrypt("A4E=\n", "L6G9yeM78uc=\n"), this.f414)));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0612
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C1046 mo10779(C0903 c0903, C1212 c1212) {
        List listAsList;
        for (AbstractC1103 abstractC1103 : this.f414) {
            C5055e0 c5055e0 = abstractC1103 instanceof C5055e0 ? (C5055e0) abstractC1103 : abstractC1103 instanceof C0726 ? ((C0726) abstractC1103).f1887 : null;
            if (c5055e0 != null && (listAsList = Arrays.asList(c5055e0.f411)) != null) {
                Iterator it = listAsList.iterator();
                while (it.hasNext()) {
                    c0903.f2479.put((String) it.next(), null);
                }
            }
            abstractC1103.mo10778(c0903, c1212);
        }
        return new C1046(null);
    }
}
