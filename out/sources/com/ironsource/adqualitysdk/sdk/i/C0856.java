package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᒻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0856 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Object f2328 = new Object();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public volatile C5094y f2329;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f2327 = StringFog.decrypt("iPPAtA6XB8KL9JKzC8oGlommxuNbxFfCiPbAv1/CUJKOpcbjCcQGlYv0krFbkVXO2/LAtwjDWpWN\npcbkCsoHlo6jwOQOxFTPjqXK5VvKVZWMocvnW8tSloj/xucCwQDOiaGX5AzEB8KNppWyDpEGk470\nluNYywCT3vTG5wiTWsSB8Q==\n", "uMfzhjryYvc=\n");

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final C0856 f2326 = new C0856();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11042(Context context, String str) {
        synchronized (this.f2328) {
            if (this.f2329 != null) {
                return;
            }
            C5094y c5094y = new C5094y(new C0897(IronSourceAdQuality.getSDKVersion(), AbstractC0806.m11019(str)));
            c5094y.f620.f3124.put(1, C1067.m11171(f2327));
            c5094y.m10863(context);
            this.f2329 = c5094y;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11041() {
        synchronized (this.f2328) {
            this.f2329 = null;
            C0725.f1882.m10998();
        }
    }
}
