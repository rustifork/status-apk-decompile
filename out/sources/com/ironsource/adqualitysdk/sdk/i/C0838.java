package com.ironsource.adqualitysdk.sdk.i;

import com.hyprmx.android.sdk.placement.PlacementType;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᒩ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0838 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0758 f2286;

    public C0838(C0758 c0758) {
        this.f2286 = c0758;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0758 c0758 = this.f2286;
        byte b = 0;
        String str = (String) arrayList.get(0);
        c0758.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != -1617199657) {
            if (iHashCode != -1372958932) {
                if (iHashCode != -65580248) {
                    if (iHashCode != 543046670 || !str.equals(StringFog.decrypt("1gjWLnaaIJA=\n", "hE2BbyTeZdQ=\n"))) {
                        b = -1;
                    }
                } else if (str.equals(StringFog.decrypt("pKLylIwGTq2jrOqCnw1D\n", "6u2my8VIB/k=\n"))) {
                    b = 3;
                }
            } else if (str.equals(StringFog.decrypt("MDsGJ3JWnM4tPBMu\n", "eXVSYiAFyIc=\n"))) {
                b = 1;
            }
        } else if (str.equals(StringFog.decrypt("G9ms+bKcwQ==\n", "Upf6uP7Vhck=\n"))) {
            b = 2;
        }
        if (b == 0) {
            return PlacementType.REWARDED;
        }
        if (b == 1) {
            return PlacementType.INTERSTITIAL;
        }
        if (b == 2) {
            return PlacementType.INVALID;
        }
        if (b != 3) {
            return null;
        }
        return PlacementType.NOT_INITIALIZED;
    }
}
