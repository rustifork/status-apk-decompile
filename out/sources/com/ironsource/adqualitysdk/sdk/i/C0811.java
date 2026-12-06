package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᐳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0811 extends AbstractC1363 implements InterfaceC0661 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0774 f2188 = new C0774();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final String f2187 = StringFog.decrypt("bmW0q2gYLbRgSLeRfhot\n", "DwHQ/xFoSOA=\n");

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f2186 = StringFog.decrypt("8ILFN+f3hPPxotwk5+uW5fOC\n", "g+ekRYSfwpw=\n");

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String f2185 = StringFog.decrypt("VnghhJaMWh1BYA==\n", "JRNI9NDlP3E=\n");

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static final String f2184 = StringFog.decrypt("Nlqr8bAhp6IqebbLrQ==\n", "RT/fpclRwvY=\n");

    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0661
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10757(C1212 c1212, String str, ArrayList arrayList, C0765 c0765, C0903 c0903) {
        byte b;
        try {
            switch (str.hashCode()) {
                case -1347544616:
                    b = !str.equals(f2186) ? (byte) -1 : (byte) 2;
                    break;
                case -923635536:
                    if (str.equals(f2184)) {
                        b = 0;
                        break;
                    }
                    break;
                case -216533736:
                    if (str.equals(f2185)) {
                        b = 1;
                        break;
                    }
                    break;
                case 94094958:
                    if (str.equals(StringFog.decrypt("liP1faw=\n", "9FacEcj7Ar4=\n"))) {
                        b = 8;
                        break;
                    }
                    break;
                case 108404047:
                    if (str.equals(StringFog.decrypt("5ropYZI=\n", "lN9aBOYzX5o=\n"))) {
                        b = 7;
                        break;
                    }
                    break;
                case 387034026:
                    if (str.equals(StringFog.decrypt("vOUYZSOMTLGc9QlyModpvrzz\n", "z4B5F0DkBd8=\n"))) {
                        b = 5;
                        break;
                    }
                    break;
                case 391966482:
                    if (str.equals(StringFog.decrypt("dlU0rs0Fw49+VCKQ9g7jh3RdJYfH\n", "FzFQ46Jhquk=\n"))) {
                        b = 3;
                        break;
                    }
                    break;
                case 1067445448:
                    if (str.equals(f2187)) {
                        b = 6;
                        break;
                    }
                    break;
                case 1423210564:
                    if (str.equals(StringFog.decrypt("ZuK89ld657tu46rIbHHLpWTqrd9d\n", "B4bYuzgejt0=\n"))) {
                        b = 4;
                        break;
                    }
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            AbstractC0927.m11093(c1212.m11290(), AbstractC1169.m11281("iA==\n", "r5mgvaUru5k=\n", AbstractC0701.m10990("442PEP+qbdDPk5hf6PJ/29OLlBHqqlzRw5OZO+jsc9bPi5QQ46p02dKWixqt53/MzpCZX6o=\n", "pv/9f42KGrg=\n", new StringBuilder(), str)), e, null);
        }
        switch (b) {
            case 0:
                this.f2188.f2102 = (Class) AbstractC1111.m11219(arrayList, 0, Class.class);
                return this;
            case 1:
                this.f2188.f2101 = ((Integer) AbstractC1111.m11219(arrayList, 0, Integer.class)).intValue();
                return this;
            case 2:
                this.f2188.f2100 = ((Boolean) AbstractC1111.m11219(arrayList, 0, Boolean.class)).booleanValue();
                return this;
            case 3:
                int iIntValue = ((Integer) AbstractC1111.m11219(arrayList, 0, Integer.class)).intValue();
                C0774 c0774 = this.f2188;
                c0774.f4105 = iIntValue | c0774.f4105;
                return this;
            case 4:
                int iIntValue2 = ((Integer) AbstractC1111.m11219(arrayList, 0, Integer.class)).intValue();
                C0774 c07742 = this.f2188;
                c07742.f4104 = iIntValue2 | c07742.f4104;
                return this;
            case 5:
                boolean zBooleanValue = ((Boolean) AbstractC1111.m11219(arrayList, 0, Boolean.class)).booleanValue();
                int iIntValue3 = arrayList.size() > 1 ? ((Integer) AbstractC1111.m11219(arrayList, 1, Integer.class)).intValue() : -1;
                C0774 c07743 = this.f2188;
                c07743.f4107 = zBooleanValue;
                c07743.f4106 = iIntValue3;
                return this;
            case 6:
                this.f2188.f2099.add((Class) AbstractC1111.m11219(arrayList, 0, Class.class));
                return this;
            case 7:
                this.f2188.m11012();
                return this;
            case 8:
                return this.f2188;
            default:
                new C5049c0(c1212, c0903, StringFog.decrypt("l5DIQpDkPbq4l8Ranc82\n", "0fmtLvSgWNw=\n"), str).m11027(c1212.m11290());
                return null;
        }
    }
}
