package com.ironsource.adqualitysdk.sdk.i;

import com.inmobi.ads.AdContainer;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ĸ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0392 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1299 f837;

    public C0392(C1299 c1299) {
        this.f837 = c1299;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C1299 c1299 = this.f837;
        byte b = 0;
        String str = (String) arrayList.get(0);
        c1299.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != -1097819034) {
            if (iHashCode != 1554700484 || !str.equals(StringFog.decrypt("h3K0yIIXMJSDYaHSlx8qk5lyvMWC\n", "1z71i8daddo=\n"))) {
                b = -1;
            }
        } else if (str.equals(StringFog.decrypt("dzY2lE89NixzJSOOWjUsJHI2O4RJIjYnaQ==\n", "J3p31wpwc2I=\n"))) {
            b = 1;
        }
        if (b == 0) {
            return AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE;
        }
        if (b != 1) {
            return null;
        }
        return AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN;
    }
}
