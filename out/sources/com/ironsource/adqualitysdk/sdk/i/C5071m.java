package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5071m extends AbstractC1111 {
    static {
        StringFog.decrypt("/JnmAGDruyTxheIDeOs=\n", "n+uDYRSO6VE=\n");
        StringFog.decrypt("/tU1SrVgJsPi9DN3vkwj\n", "jKBbBdstR6o=\n");
        StringFog.decrypt("AaxespuHi7gYrXmupoynvQ==\n", "ccMtxtTpxtk=\n");
        StringFog.decrypt("S5/h413OcVZClfbYd+Z8XlWk+uV8ynk=\n", "O/CSlxmrHTc=\n");
        StringFog.decrypt("S4Wpz3oJ8O9XlaT0ezjL6UuVpuQ=\n", "OfDHgBRKn4E=\n");
        StringFog.decrypt("Sgiv3Rp+9plUCbnKIX/HolIVucgx\n", "OmfcqVUQtfY=\n");
        StringFog.decrypt("oQZLWHpsHZ+oDFxjUEoekL8MW1hReyWWowxZSA==\n", "0Wk4LD4Jcf4=\n");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static AbstractRunnableC1109 m10807(C1212 c1212, C0903 c0903, ArrayList arrayList) {
        if (AbstractC1111.m11218(arrayList, 0, AbstractRunnableC1109.class)) {
            return (AbstractRunnableC1109) AbstractC1111.m11219(arrayList, 0, AbstractRunnableC1109.class);
        }
        return new C5069l(arrayList.size() > 2 ? AbstractC1111.m11220(arrayList, 2) : AbstractC1111.m11220(arrayList, 1), (C1143) AbstractC1111.m11219(arrayList, 0, C1143.class), c0903, c1212);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static long m10806(ArrayList arrayList) {
        int iIntValue;
        if (arrayList.size() > 1 && AbstractC1111.m11218(arrayList, 1, Integer.class)) {
            iIntValue = ((Integer) AbstractC1111.m11219(arrayList, 1, Integer.class)).intValue();
        } else {
            if (arrayList.size() <= 2) {
                return 0L;
            }
            iIntValue = ((Integer) AbstractC1111.m11219(arrayList, 2, Integer.class)).intValue();
        }
        return iIntValue;
    }
}
