package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.unity3d.services.core.webview.WebViewEventCategory;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class V implements InterfaceC0549 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ Y f304;

    public V(Y y) {
        this.f304 = y;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0549
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10748(ArrayList arrayList, C0765 c0765) {
        Y y = this.f304;
        byte b = 0;
        String str = (String) arrayList.get(0);
        y.getClass();
        switch (str.hashCode()) {
            case -1810696374:
                b = !str.equals(StringFog.decrypt("63vKFFyP3jXi\n", "pzKMUR/WnXk=\n")) ? (byte) -1 : (byte) 8;
                break;
            case -1166291365:
                if (str.equals(StringFog.decrypt("arDWmk75Uw==\n", "OeSZyA++Fhc=\n"))) {
                    b = 6;
                    break;
                }
                break;
            case -276710660:
                if (str.equals(StringFog.decrypt("2SjN0Sz0dz7WJNs=\n", "j2GJlGOkO38=\n"))) {
                    b = 1;
                    break;
                }
                break;
            case -54373961:
                if (str.equals(StringFog.decrypt("VLkesfJzI0VBvwSm\n", "F/ZQ/7cwdww=\n"))) {
                    b = 5;
                    break;
                }
                break;
            case 63879010:
                if (str.equals(StringFog.decrypt("pzJQGNU=\n", "5HMTUJCs2IM=\n"))) {
                    b = 4;
                    break;
                }
                break;
            case 1167718561:
                if (str.equals(StringFog.decrypt("w//Fp/buYEnV\n", "ga2K5rKtIRo=\n"))) {
                    b = 7;
                    break;
                }
                break;
            case 1813675631:
                if (str.equals(StringFog.decrypt("5vDz7SCW7Q==\n", "tLWiuGXFuTU=\n"))) {
                    b = 2;
                    break;
                }
                break;
            case 1815350732:
                if (str.equals(StringFog.decrypt("Tn6tl9mTSA==\n", "HDv+2JXFDWE=\n"))) {
                    b = 3;
                    break;
                }
                break;
            case 1926303783:
                if (!str.equals(StringFog.decrypt("Qft+/XH5\n", "AL8rszitMWI=\n"))) {
                }
                break;
        }
        switch (b) {
            case 0:
                return WebViewEventCategory.ADUNIT;
            case 1:
                return WebViewEventCategory.VIDEOPLAYER;
            case 2:
                return WebViewEventCategory.REQUEST;
            case 3:
                return WebViewEventCategory.RESOLVE;
            case 4:
                return WebViewEventCategory.CACHE;
            case 5:
                return WebViewEventCategory.CONNECTIVITY;
            case 6:
                return WebViewEventCategory.STORAGE;
            case 7:
                return WebViewEventCategory.BROADCAST;
            case 8:
                return WebViewEventCategory.LIFECYCLE;
            default:
                return null;
        }
    }
}
