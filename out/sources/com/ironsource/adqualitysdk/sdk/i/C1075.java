package com.ironsource.adqualitysdk.sdk.i;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ẋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1075 implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0934 f3174;

    public C1075(C0934 c0934) {
        this.f3174 = c0934;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        C0934 c0934 = this.f3174;
        byte b = 0;
        String str = (String) arrayList.get(0);
        c0934.getClass();
        switch (str.hashCode()) {
            case -2032180703:
                b = !str.equals(StringFog.decrypt("0/9jZmP+PQ==\n", "l7olJzayadw=\n")) ? (byte) -1 : (byte) 7;
                break;
            case -1841345251:
                if (str.equals(StringFog.decrypt("EwOpwjHI\n", "QFL8g2ONBc4=\n"))) {
                    b = 5;
                    break;
                }
                break;
            case -1372958932:
                if (!str.equals(StringFog.decrypt("bnNGnhGqBLxzdFOX\n", "Jz0S20P5UPU=\n"))) {
                }
                break;
            case -1201514634:
                if (str.equals(StringFog.decrypt("9AZ3aGpVY0k=\n", "okMlPCMWIgU=\n"))) {
                    b = 6;
                    break;
                }
                break;
            case -77725029:
                if (str.equals(StringFog.decrypt("gbC7jj2f5gyI\n", "zfH1ym7cp1w=\n"))) {
                    b = 1;
                    break;
                }
                break;
            case 73622449:
                if (str.equals(StringFog.decrypt("6+i/Sz8=\n", "prr6CGtQYM4=\n"))) {
                    b = 2;
                    break;
                }
                break;
            case 543046670:
                if (str.equals(StringFog.decrypt("IN7jpYaHMdU=\n", "cpu05NTDdJE=\n"))) {
                    b = 4;
                    break;
                }
                break;
            case 1951953708:
                if (str.equals(StringFog.decrypt("0L4fnTb2\n", "kv9R03OkHyo=\n"))) {
                    b = 3;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                return UnitDisplayType.INTERSTITIAL;
            case 1:
                return UnitDisplayType.LANDSCAPE;
            case 2:
                return UnitDisplayType.MRECT;
            case 3:
                return UnitDisplayType.BANNER;
            case 4:
                return UnitDisplayType.REWARDED;
            case 5:
                return UnitDisplayType.SQUARE;
            case 6:
                return UnitDisplayType.VERTICAL;
            case 7:
                return UnitDisplayType.DEFAULT;
            default:
                return null;
        }
    }
}
