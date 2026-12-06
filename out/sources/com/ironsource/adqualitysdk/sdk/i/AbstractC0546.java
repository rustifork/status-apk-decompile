package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ϝ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0546 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final Set f1373;

    static {
        StringFog.decrypt("o8+GoYDnoYmdyZuRiw==\n", "wqv3/umJyP0=\n");
        StringFog.decrypt("hnrIRDY4AJyAcsNZNj8KhJZ1\n", "8xusN2lLZe8=\n");
        StringFog.decrypt("/d8eDya1PRTm3S8JOrkWO/fXHgY9tw==\n", "lLhwYFTQYmQ=\n");
        f1373 = Collections.unmodifiableSet(new HashSet(Arrays.asList(StringFog.decrypt("yo0STz3KZEb0iw9/Ng==\n", "q+ljEFSkDTI=\n"), StringFog.decrypt("mBhZysFekPueEFLXwVma44gX\n", "7Xk9uZ4t9Yg=\n"))));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static boolean m10929(AbstractMap abstractMap, String str) {
        if (abstractMap.containsKey(str)) {
            return false;
        }
        int size = abstractMap.size();
        Iterator it = f1373.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (abstractMap.containsKey((String) it.next())) {
                i++;
            }
        }
        return size >= i + 5;
    }
}
