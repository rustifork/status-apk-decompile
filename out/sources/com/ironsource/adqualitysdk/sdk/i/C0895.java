package com.ironsource.adqualitysdk.sdk.i;

import com.fyber.fairbid.internal.Constants;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᔃ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0895 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0823 f2458;

    public C0895(C0823 c0823) {
        this.f2458 = c0823;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0823 c0823 = this.f2458;
        byte b = 0;
        String str = (String) arrayList.get(0);
        c0823.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != -1372958932) {
            if (iHashCode != 433141802) {
                if (iHashCode != 543046670) {
                    b = (iHashCode == 1951953708 && str.equals(StringFog.decrypt("ZnFC/Wb8\n", "JDAMsyOua/g=\n"))) ? (byte) 1 : (byte) -1;
                } else if (str.equals(StringFog.decrypt("onXc6aM4wpA=\n", "8DCLqPF8h9Q=\n"))) {
                    b = 3;
                }
            } else if (!str.equals(StringFog.decrypt("dXuOY1S3eA==\n", "IDXFLRvgNgA=\n"))) {
            }
        } else if (str.equals(StringFog.decrypt("zkpkO1gvPurTTXEy\n", "hwQwfgp8aqM=\n"))) {
            b = 2;
        }
        if (b == 0) {
            return Constants.AdType.UNKNOWN;
        }
        if (b == 1) {
            return Constants.AdType.BANNER;
        }
        if (b == 2) {
            return Constants.AdType.INTERSTITIAL;
        }
        if (b != 3) {
            return null;
        }
        return Constants.AdType.REWARDED;
    }
}
