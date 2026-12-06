package io.bidmachine.internal;

import io.bidmachine.core.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final N f10779a = new N();

    private N() {
    }

    private final boolean a(boolean[] zArr, boolean z, Integer num) {
        boolean z2 = false;
        if (!Intrinsics.areEqual(ArraysKt.firstOrNull(zArr), Boolean.TRUE) || !z) {
            return false;
        }
        if ((num != null && num.intValue() == 0) || (num != null && num.intValue() == 2)) {
            z2 = true;
        }
        return true ^ z2;
    }

    private final O c(String str) {
        String strA = a(StringsKt.substringBefore(str, '.', str));
        if (strA == null) {
            return null;
        }
        a aVar = new a(strA);
        aVar.c(6);
        aVar.d(36);
        aVar.d(36);
        aVar.d(12);
        aVar.d(12);
        aVar.d(6);
        aVar.d(12);
        aVar.d(12);
        aVar.d(6);
        boolean z = true;
        aVar.d(1);
        aVar.d(1);
        aVar.d(12);
        boolean[] zArrB = aVar.b(24);
        boolean[] zArrB2 = aVar.b(24);
        aVar.d(1);
        aVar.d(12);
        boolean zB = b(aVar, 736);
        boolean zB2 = b(aVar, 736);
        Map mapA = a(aVar, 736);
        boolean zA = a(zArrB, zB, (Integer) mapA.get(1));
        Iterable intRange = new IntRange(2, 10);
        if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
            Iterator it = intRange.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int iNextInt = ((IntIterator) it).nextInt();
                if (f10779a.a(iNextInt, zArrB2, zB2, (Integer) mapA.get(Integer.valueOf(iNextInt)))) {
                    z = false;
                    break;
                }
            }
        }
        return new O(zA, z);
    }

    public final O b(String str) {
        if (str != null && str.length() != 0) {
            try {
                return c(str);
            } catch (Throwable th) {
                Logger.e(th);
            }
        }
        return null;
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10780a;
        private int b;

        public a(String bits) {
            Intrinsics.checkNotNullParameter(bits, "bits");
            this.f10780a = bits;
        }

        public final boolean a() {
            a(1);
            String str = this.f10780a;
            int i = this.b;
            this.b = i + 1;
            return str.charAt(i) == '1';
        }

        public final boolean[] b(int i) {
            boolean[] zArr = new boolean[i];
            for (int i2 = 0; i2 < i; i2++) {
                zArr[i2] = a();
            }
            return zArr;
        }

        public final int c(int i) {
            a(i);
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i2 << 1;
                String str = this.f10780a;
                int i5 = this.b;
                this.b = i5 + 1;
                i2 = i4 | (str.charAt(i5) == '1' ? 1 : 0);
            }
            return i2;
        }

        public final void d(int i) {
            a(i);
            this.b += i;
        }

        private final void a(int i) {
            if (this.b + i > this.f10780a.length()) {
                throw new IllegalArgumentException("Not enough bits");
            }
        }
    }

    private final boolean a(int i, boolean[] zArr, boolean z, Integer num) {
        boolean z2 = zArr[i - 1];
        boolean z3 = false;
        if (!z2 || !z) {
            return false;
        }
        if ((num != null && num.intValue() == 0) || (num != null && num.intValue() == 1)) {
            z3 = true;
        }
        return !z3;
    }

    private final boolean b(a aVar, int i) {
        int iC = aVar.c(16);
        int i2 = 0;
        if (!aVar.a()) {
            boolean z = false;
            while (i2 < iC) {
                boolean zA = aVar.a();
                i2++;
                if (i2 == i) {
                    z = zA;
                }
            }
            return z;
        }
        int iC2 = aVar.c(12);
        boolean z2 = false;
        while (i2 < iC2) {
            boolean zA2 = aVar.a();
            int iC3 = aVar.c(16);
            int iC4 = zA2 ? aVar.c(16) : iC3;
            if (iC3 <= i && i <= iC4) {
                z2 = true;
            }
            i2++;
        }
        return z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Map a(a aVar, int i) {
        int iIntValue;
        int iC = aVar.c(12);
        if (iC == 0) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i2 = 0; i2 < iC; i2++) {
            int iC2 = aVar.c(6);
            int iC3 = aVar.c(2);
            int iC4 = aVar.c(12);
            for (int i3 = 0; i3 < iC4; i3++) {
                boolean zA = aVar.a();
                int iC5 = aVar.c(16);
                int iC6 = zA ? aVar.c(16) : iC5;
                if (iC5 <= i && i <= iC6) {
                    Integer numValueOf = Integer.valueOf(iC2);
                    Object arrayList = linkedHashMap.get(numValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(numValueOf, arrayList);
                    }
                    ((List) arrayList).add(Integer.valueOf(iC3));
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            if (list.contains(0)) {
                iIntValue = 0;
            } else {
                iIntValue = 1;
                if (!list.contains(1) || !list.contains(2)) {
                    if (!list.contains(1)) {
                        iIntValue = list.contains(2) ? 2 : ((Number) CollectionsKt.first(list)).intValue();
                    }
                }
            }
            linkedHashMap2.put(key, Integer.valueOf(iIntValue));
        }
        return linkedHashMap2;
    }

    private final String a(String str) {
        StringBuilder sb = new StringBuilder(str.length() * 6);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", str.charAt(i), 0, false, 6, (Object) null);
            if (iIndexOf$default < 0) {
                return null;
            }
            String string = Integer.toString(iIndexOf$default, CharsKt.checkRadix(2));
            Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
            sb.append(StringsKt.padStart(string, 6, '0'));
        }
        return sb.toString();
    }
}
