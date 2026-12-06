package com.ironsource.adqualitysdk.sdk.i;

import com.inmobi.ads.AdUnit;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﾅ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1354 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1299 f4099;

    public C1354(C1299 c1299) {
        this.f4099 = c1299;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1299 c1299 = this.f4099;
        byte b = 0;
        String str = (String) arrayList.get(0);
        c1299.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != -2102692847) {
            if (iHashCode != -1357644918) {
                if (iHashCode != 235669401 || !str.equals(StringFog.decrypt("Idj4U4H44KMpyuJPh+Txsj/J6Vud8va5\n", "YJynENO9ofc=\n"))) {
                    b = -1;
                }
            } else if (str.equals(StringFog.decrypt("s8d6+Rttbei71WDlHXF8+a3VbP4MZw==\n", "8oMlukkoLLw=\n"))) {
                b = 1;
            }
        } else if (str.equals(StringFog.decrypt("8ZujjtwqQH/5ibmS2jZRbu+btZ7eI0By\n", "sN/8zY5vASs=\n"))) {
            b = 2;
        }
        if (b == 0) {
            return AdUnit.AdCreativeType.AD_CREATIVE_TYPE_UNSUPPORTED_OR_UNKNOWN;
        }
        if (b == 1) {
            return AdUnit.AdCreativeType.AD_CREATIVE_TYPE_VIDEO;
        }
        if (b != 2) {
            return null;
        }
        return AdUnit.AdCreativeType.AD_CREATIVE_TYPE_DISPLAY;
    }
}
