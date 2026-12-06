package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ד, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0622 extends C1117 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final AbstractC1103[] f1584;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final AbstractC1103 f1585;

    public C0622(AbstractC1103 abstractC1103, String str, ArrayList arrayList, ArrayList arrayList2) {
        super(str, arrayList2);
        this.f1585 = abstractC1103;
        if (arrayList != null) {
            AbstractC1103[] abstractC1103Arr = new AbstractC1103[arrayList.size()];
            this.f1584 = abstractC1103Arr;
            arrayList.toArray(abstractC1103Arr);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.C1117, com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C0622 c0622 = (C0622) obj;
        AbstractC1103 abstractC1103 = this.f1585;
        if (abstractC1103 == null ? c0622.f1585 == null : abstractC1103.equals(c0622.f1585)) {
            return Arrays.equals(this.f1584, c0622.f1584);
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.C1117, com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        AbstractC1103 abstractC1103 = this.f1585;
        return Arrays.hashCode(this.f1584) + ((iHashCode + (abstractC1103 != null ? abstractC1103.hashCode() : 0)) * 31);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.C1117
    public final String toString() {
        return mo10968(this.f3286);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.C1117
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String mo10968(Object[] objArr) {
        return AbstractC1169.m11281("Kw==\n", "AreEyzDfvMM=\n", new StringBuilder().append(this.f1585).append(StringFog.decrypt("pg==\n", "iKKFLO5+myE=\n")).append(this.f3287).append(this.f1584 != null ? AbstractC1169.m11281("pw==\n", "mSRntv+wHHg=\n", new StringBuilder().append(StringFog.decrypt("nw==\n", "o7+CrOmewpQ=\n")).append(AbstractC1103.m11207(this.f1584))) : "").append(StringFog.decrypt("Tg==\n", "ZmPP5h5osjc=\n")).append(AbstractC1103.m11207(objArr)));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.C1117, com.ironsource.adqualitysdk.sdk.i.AbstractC1103
    /* JADX INFO: renamed from: ﾒ */
    public final C1046 mo10778(C0903 c0903, C1212 c1212) {
        C1143 c1143M11032;
        C1046 c1046M11251;
        ArrayList arrayList = new ArrayList();
        for (AbstractC1103 abstractC1103 : this.f3286) {
            arrayList.add(abstractC1103.m11208(c0903, c1212).f3103);
        }
        AbstractC1103 abstractC11032 = this.f1585;
        if ((abstractC11032 instanceof C5055e0) && ((C5055e0) abstractC11032).f411.equals(StringFog.decrypt("Gtygs4U=\n", "aanQ1vdKtB8=\n"))) {
            C1143 c1143M110322 = c1212.f3721.f2267.m11032(this.f3287);
            c1143M110322.getClass();
            C1046 c1046M112512 = c1143M110322.m11251(c0903, c0903.f2477, c1212, arrayList);
            c1046M112512.f3102 = false;
            return c1046M112512;
        }
        Object obj = this.f1585.m11208(c0903, c1212).f3103;
        if (obj instanceof InterfaceC0661) {
            return new C1046(((InterfaceC0661) obj).mo10757(c1212, this.f3287, arrayList, c1212.f3717, c0903));
        }
        if (obj instanceof C1212) {
            synchronized (obj) {
                C1212 c12122 = (C1212) obj;
                String str = this.f3287;
                if (str != null) {
                    c1143M11032 = c12122.f3721.m11032(str);
                } else {
                    c12122.getClass();
                    c1143M11032 = null;
                }
                if (c1143M11032 == null) {
                    throw new C5096z(c1212, c0903, this.f3287, StringFog.decrypt("ldFQ/vvLvma1wFfl4IW8Pr3GVvnmj/s=\n", "0KMikYnr2x4=\n") + this.f3287);
                }
                c1046M11251 = c1143M11032.m11251(c0903, c12122.f3720.f2477, c12122, arrayList);
                c1046M11251.f3102 = false;
            }
            return c1046M11251;
        }
        try {
            AbstractC1103[] abstractC1103Arr = this.f1584;
            Method methodM11146 = abstractC1103Arr != null ? AbstractC0964.m11146(obj, this.f3287, m10967(abstractC1103Arr, c0903, c1212)) : AbstractC0964.m11147(obj, this.f3287, (List) arrayList);
            if (methodM11146 == null) {
                arrayList.add(0, obj);
                return new C1046(c1212.f3719.mo10757(c1212, this.f3287, arrayList, c1212.f3717, c0903));
            }
            if (!Modifier.isPublic(methodM11146.getDeclaringClass().getModifiers())) {
                try {
                    methodM11146.setAccessible(true);
                } catch (RuntimeException unused) {
                }
            }
            return new C1046(methodM11146.invoke(obj, arrayList.toArray()));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new C1305(c1212, c0903, StringFog.decrypt("C6/BFI3cFakrvsYPlpIX8SO4xxOQmFA=\n", "Tt2ze//8cNE=\n") + this, e);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static ArrayList m10967(AbstractC1103[] abstractC1103Arr, C0903 c0903, C1212 c1212) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC1103 abstractC1103 : abstractC1103Arr) {
            arrayList.add((Class) abstractC1103.m11208(c0903, c1212).f3103);
        }
        return arrayList;
    }
}
