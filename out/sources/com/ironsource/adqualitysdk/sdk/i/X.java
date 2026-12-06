package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.unity3d.ads.UnityAds;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import com.unity3d.services.banners.BannerView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes13.dex */
public final class X extends AbstractC0548 {

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static final String f319 = StringFog.decrypt("10IQrPBYGr7iTzOr7VU=\n", "liZFwpksW90=\n");

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static final String f318 = StringFog.decrypt("gdAeVQ4RThibjBdVCBpVGovcFghVHkMfzN4XDhUWU0Kj2yYVEgtmD5bWBRIPBg==\n", "4r9ze3t/J2w=\n");

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    public static final String f317 = StringFog.decrypt("SaLfuuZNwJNutA==\n", "C8Ox1IM/lvo=\n");

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static final String f316 = StringFog.decrypt("FwaIw2pnViUNWoHDbGxNJx0KgJ4xa14/GgyXnjFLXj8aDJe7dmxI\n", "dGnl7R8JP1E=\n");

    public X(String str) {
        super(str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﻛ */
    public final String mo10749() {
        String version = UnityAds.getVersion();
        if (version != null) {
            return version.split(StringFog.decrypt("7w==\n", "wqMSSuoaA1U=\n"))[0];
        }
        return null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾇ */
    public final HashMap mo10751() {
        return new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0548
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class mo10750(String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != 252148886) {
            if (iHashCode != 961844241) {
                if (iHashCode != 1067215379) {
                    b = (iHashCode == 1531208100 && str.equals(f318)) ? (byte) 1 : (byte) -1;
                } else if (str.equals(f316)) {
                    b = 3;
                }
            } else if (str.equals(f317)) {
                b = 2;
            }
        } else if (str.equals(f319)) {
            b = 0;
        }
        if (b == 0 || b == 1) {
            return AdUnitActivity.class;
        }
        if (b == 2 || b == 3) {
            return BannerView.class;
        }
        return null;
    }
}
