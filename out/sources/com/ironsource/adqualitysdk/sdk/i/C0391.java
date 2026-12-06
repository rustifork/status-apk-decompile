package com.ironsource.adqualitysdk.sdk.i;

import com.inmobi.ads.AdUnit;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ĵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0391 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1299 f836;

    public C0391(C1299 c1299) {
        this.f836 = c1299;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1299 c1299 = this.f836;
        byte b = 0;
        String str = (String) arrayList.get(0);
        c1299.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 556003820) {
            if (iHashCode != 556062505) {
                b = (iHashCode == 1382961856 && str.equals(StringFog.decrypt("j3va6rIDmI6eYNH+oxSMjoB0y+ikHw==\n", "zj+Fp/NR09s=\n"))) ? (byte) 2 : (byte) -1;
            } else if (str.equals(StringFog.decrypt("kJ2zbkjCR2iBhrh6WdVTdJ+Us2la30I=\n", "0dnsIwmQDD0=\n"))) {
                b = 1;
            }
        } else if (!str.equals(StringFog.decrypt("eJz8oi8PtUxph/e2PhihUHeV/Kc6ELI=\n", "Odij725d/hk=\n"))) {
        }
        if (b == 0) {
            return AdUnit.AdMarkupType.AD_MARKUP_TYPE_INM_HTML;
        }
        if (b == 1) {
            return AdUnit.AdMarkupType.AD_MARKUP_TYPE_INM_JSON;
        }
        if (b != 2) {
            return null;
        }
        return AdUnit.AdMarkupType.AD_MARKUP_TYPE_UNKNOWN;
    }
}
