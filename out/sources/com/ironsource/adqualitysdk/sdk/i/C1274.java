package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﺓ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1274 extends AbstractC1111 {
    static {
        StringFog.decrypt("dxzGSyyMjQR2\n", "BHmoL2n+/2s=\n");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11313(C1212 c1212, ArrayList arrayList) {
        boolean zBooleanValue;
        JSONObject jSONObject;
        String str = (String) AbstractC1111.m11219(arrayList, 0, String.class);
        String str2 = c1212.m11290() + StringFog.decrypt("MA==\n", "CpC9ibpNQG4=\n") + Integer.toHexString(str.hashCode());
        Throwable th = (Throwable) AbstractC1111.m11219(arrayList, 1, Throwable.class);
        try {
            if (arrayList.size() <= 2) {
                AbstractC1303.m11317(c1212.m11290(), str, str2, th, null, null, true, false, false);
                return;
            }
            if (AbstractC1111.m11218(arrayList, 2, JSONObject.class)) {
                JSONObject jSONObject2 = (JSONObject) AbstractC1111.m11219(arrayList, 2, JSONObject.class);
                if (arrayList.size() > 3 && AbstractC1111.m11218(arrayList, 3, Boolean.class)) {
                    zBooleanValue = ((Boolean) AbstractC1111.m11219(arrayList, 3, Boolean.class)).booleanValue();
                }
                jSONObject = jSONObject2;
                zBooleanValue = zBooleanValue;
            } else {
                zBooleanValue = AbstractC1111.m11218(arrayList, 2, Boolean.class) ? ((Boolean) AbstractC1111.m11219(arrayList, 2, Boolean.class)).booleanValue() : false;
                jSONObject = null;
            }
            AbstractC1303.m11317(c1212.m11290(), str, str2, th, null, jSONObject, true, false, zBooleanValue);
        } catch (Throwable unused) {
        }
    }
}
