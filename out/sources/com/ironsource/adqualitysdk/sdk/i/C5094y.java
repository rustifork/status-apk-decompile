package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5094y {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public volatile C0746 f615;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public C0786 f616;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public Context f617;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final C0739 f618;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final C1318 f619;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final C1061 f620;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C1112 f621;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0897 f622;

    public C5094y(C0897 c0897) {
        C1112 c1112 = new C1112();
        this.f615 = new C0746(new C0767());
        this.f622 = c0897;
        this.f621 = c1112;
        C1061 c1061 = new C1061();
        this.f620 = c1061;
        this.f619 = new C1318(c1112, c1061, c0897);
        this.f618 = new C0739();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10863(Context context) {
        this.f617 = context.getApplicationContext();
        Context context2 = this.f617;
        C1108 c1108 = new C1108(this.f617);
        C0889 c0889 = new C0889(this.f617);
        Context context3 = this.f617;
        this.f616 = new C0786(context2, Arrays.asList(c1108, c0889, new C1317(context3), new C0689(context3)));
        m10862();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0746 m10862() {
        C1012 c1012;
        C0837 c0837;
        C0786 c0786 = this.f616;
        if (c0786 != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i = 1;
            try {
                C0952 c0952 = c0786.f2131;
                Context context = c0786.f2132;
                c0952.getClass();
                c1012 = C0952.m11117(context);
            } catch (Exception e) {
                arrayList.add(StringFog.decrypt("JZivK8GDBfgehLQ26pVKqg==\n", "d/fAX4nmcIo=\n") + e.getMessage());
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(7);
                c1012 = new C1012(true, true, arrayList3);
            }
            arrayList2.addAll(c1012.f2932);
            try {
                C0835 c0835 = c0786.f2130;
                Context context2 = c0786.f2132;
                c0835.getClass();
                c0837 = C0835.m11036(context2);
            } catch (Exception e2) {
                arrayList.add(StringFog.decrypt("Pw4UbSDZPrQYFAZtO8M9mRMVFXAh2DqyBVpH\n", "dmBnGVKsU9E=\n") + e2.getMessage());
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(21);
                c0837 = new C0837(true, true, true, true, arrayList4);
            }
            arrayList2.addAll(c0837.f2281);
            HashMap map = new HashMap();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList<C0788> arrayList7 = new ArrayList();
            for (InterfaceC0772 interfaceC0772 : c0786.f2129) {
                try {
                    C1084 c1084Mo10982 = interfaceC0772.mo10982();
                    arrayList7.add(new C0788(interfaceC0772.getName(), c1084Mo10982));
                    arrayList2.addAll(c1084Mo10982.f3186);
                    if (!c1084Mo10982.f3187 && c1084Mo10982.f3184 != null) {
                        arrayList.add(interfaceC0772.getName() + StringFog.decrypt("E6Q=\n", "KYQK4xQo9DA=\n") + c1084Mo10982.f3184);
                    }
                    if (c1084Mo10982.f3185 != null) {
                        map.put(interfaceC0772.getName(), c1084Mo10982.f3185);
                    }
                    interfaceC0772.getName();
                    for (Integer num : c1084Mo10982.f3186) {
                        int iIntValue = num.intValue();
                        if (iIntValue != 30 && iIntValue != 31 && iIntValue != 33 && iIntValue != 32 && iIntValue != 40 && iIntValue != 42 && iIntValue != 44 && iIntValue != 41) {
                            if (iIntValue == 63 || iIntValue == 64 || iIntValue == 61 || iIntValue == 62 || iIntValue == 60) {
                                arrayList5.add(num);
                            } else if (iIntValue >= 50 && iIntValue <= 56) {
                                arrayList6.add(num);
                            }
                        }
                    }
                } catch (Exception e3) {
                    arrayList.add(interfaceC0772.getName() + StringFog.decrypt("ua4=\n", "g44HRNgB/cA=\n") + e3.getMessage());
                    arrayList7.add(new C0788(interfaceC0772.getName(), new C1084(false, Collections.emptyList(), null, null)));
                    i = i;
                }
            }
            int i2 = i;
            boolean z = c1012.f2934;
            boolean z2 = c1012.f2933;
            boolean z3 = c0837.f2285;
            boolean z4 = c0837.f2284;
            boolean z5 = c0837.f2283;
            boolean z6 = c0837.f2282;
            int iIntValue2 = !z ? 1 : 0;
            if (!z2) {
                iIntValue2++;
            }
            if (!z3 && !z4 && !z5 && !z6) {
                iIntValue2 += 2;
            }
            for (C0788 c0788 : arrayList7) {
                if (c0788.f2141.f3187) {
                    Integer num2 = (Integer) C0786.f2127.get(c0788.f2142);
                    iIntValue2 += num2 != null ? num2.intValue() : i2;
                }
            }
            C0767 c0767 = new C0767();
            c0767.f2091 = iIntValue2;
            c0767.f2090 = arrayList5;
            c0767.f2089 = arrayList6;
            c0767.f2088 = map;
            c0767.f2087 = arrayList2;
            c0767.f2086 = arrayList;
            C0746 c0746 = new C0746(c0767);
            this.f615 = c0746;
            return c0746;
        }
        throw new IllegalStateException(StringFog.decrypt("VXxyzZstrvcgU1no+Cuy+3RUV/CxOLn2Lh11/bQu/PtuVEL1uS616GUVVfO2NrnqdBQW+rEwr+Yu\n", "AD02nNhC3JI=\n"));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final byte[] m10864(byte[] bArr, String str) {
        C0739 c0739 = this.f618;
        C1208 c1208 = (C1208) c0739.f2008.remove(str);
        if (c1208 == null || System.currentTimeMillis() - c1208.f3690 > c0739.f2009) {
            c1208 = null;
        }
        if (c1208 != null) {
            return AbstractC1196.m11283(bArr, c1208, this.f621);
        }
        throw new IllegalStateException(AbstractC0542.m10928("Of9bA1F2q50Y/lsWW3C2kFf2FAIUd72FAvUIBH1h4tQ=\n", "d5B7cDQF2PQ=\n", new StringBuilder(), str));
    }
}
