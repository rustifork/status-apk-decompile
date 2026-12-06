package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᓭ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0873 extends AbstractC1111 implements InterfaceC0880, InterfaceC0661 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final InterfaceC0880 f2372;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Object f2373;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Map f2374;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Collection f2375;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Field f2376;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static final String f2371 = StringFog.decrypt("pjz/IAz0KgiMMvEMAvAA\n", "6V6VRW+AbGE=\n");

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final String f2370 = StringFog.decrypt("m5Nxc18Gxk4=\n", "/PYFJT5qsys=\n");

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static final String f2369 = StringFog.decrypt("sg8ZA4OZwoc=\n", "wWptVeL1t+I=\n");

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static final String f2368 = StringFog.decrypt("pzv45O/AJQ==\n", "zki+jYqsQbA=\n");

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static final String f2367 = StringFog.decrypt("Y72PS+Ah+pc=\n", "BNj7DYlElvM=\n");

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static final String f2366 = StringFog.decrypt("djY2AQi/8nprLBoA\n", "H0V1bmTTlxk=\n");

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static final String f2365 = StringFog.decrypt("SWJv8hRFj9tNc3LeFQ==\n", "LgcbsXsp474=\n");

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static final String f2364 = StringFog.decrypt("P4m8a+Y=\n", "VvrxCpa4VsA=\n");

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static final String f2363 = StringFog.decrypt("CrvukE9a\n", "bd6a3S4qwJg=\n");

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static final String f2362 = StringFog.decrypt("5ozq/Ep4BXX1\n", "gemerCsKYBs=\n");

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public static final String f2361 = StringFog.decrypt("rsEb62JptUqnxwo=\n", "yaRvogwawSs=\n");

    public C0873(Field field, Object obj, InterfaceC0880 interfaceC0880) {
        this.f2376 = field;
        this.f2373 = obj;
        this.f2372 = interfaceC0880;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Object m11046() {
        Field field = this.f2376;
        if (field != null) {
            try {
                return field.get(this.f2373);
            } catch (Exception unused) {
                return null;
            }
        }
        if (this.f2375 == null && this.f2374 == null) {
            return null;
        }
        return this.f2373;
    }

    public C0873(Collection collection, Object obj, InterfaceC0880 interfaceC0880) {
        this.f2375 = collection;
        this.f2373 = obj;
        this.f2372 = interfaceC0880;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0661
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10757(C1212 c1212, String str, ArrayList arrayList, C0765 c0765, C0903 c0903) {
        boolean z;
        byte b;
        try {
            z = true;
            switch (str.hashCode()) {
                case -2039060844:
                    b = !str.equals(f2365) ? (byte) -1 : (byte) 5;
                    break;
                case -1661939189:
                    if (str.equals(f2361)) {
                        b = 9;
                        break;
                    }
                    break;
                case -1249356250:
                    if (str.equals(f2363)) {
                        b = 7;
                        break;
                    }
                    break;
                case 100472786:
                    if (str.equals(f2364)) {
                        b = 6;
                        break;
                    }
                    break;
                case 429960040:
                    if (str.equals(f2366)) {
                        b = 4;
                        break;
                    }
                    break;
                case 700591008:
                    if (str.equals(f2362)) {
                        b = 8;
                        break;
                    }
                    break;
                case 1406685743:
                    if (str.equals(f2369)) {
                        b = 1;
                        break;
                    }
                    break;
                case 1953253188:
                    if (str.equals(f2367)) {
                        b = 3;
                        break;
                    }
                    break;
                case 1967798203:
                    if (str.equals(f2370)) {
                        b = 0;
                        break;
                    }
                    break;
                case 2058833392:
                    if (str.equals(f2368)) {
                        b = 2;
                        break;
                    }
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            AbstractC0927.m11093(c1212.m11290(), AbstractC1169.m11281("Xw==\n", "eE9U7N/1NKk=\n", AbstractC0701.m10990("nkgMJhlYl0eyVhtpDgCFTK5OFycMWK9NsV8dPS0RhUO/cxM5B1iOTq9TCCxLFYVbs1UaaUw=\n", "2zp+SWt44C8=\n", new StringBuilder(), str)), e, null);
        }
        switch (b) {
            case 0:
                return m11046();
            case 1:
                Object objM11219 = AbstractC1111.m11219(arrayList, 0, Object.class);
                Field field = this.f2376;
                if (field != null) {
                    try {
                        field.set(this.f2373, objM11219);
                        break;
                    } catch (Exception unused) {
                    }
                }
                return null;
            case 2:
                if (this.f2376 == null) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                return this.f2376;
            case 4:
                if (this.f2375 == null) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 5:
                return this.f2375;
            case 6:
                if (this.f2374 == null) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 7:
                return this.f2374;
            case 8:
                return this.f2372;
            case 9:
                return this.f2373;
            default:
                new C5049c0(c1212, c0903, f2371, str).m11027(c1212.m11290());
                return null;
        }
    }

    public C0873(Map map, Object obj, InterfaceC0880 interfaceC0880) {
        this.f2374 = map;
        this.f2373 = obj;
        this.f2372 = interfaceC0880;
    }
}
