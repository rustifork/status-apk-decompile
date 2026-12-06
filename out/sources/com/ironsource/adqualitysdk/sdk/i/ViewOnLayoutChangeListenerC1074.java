package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import android.view.ViewGroup;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ṿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class ViewOnLayoutChangeListenerC1074 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1005 f3172;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ ViewGroup f3173;

    public ViewOnLayoutChangeListenerC1074(C1005 c1005, ViewGroup viewGroup) {
        this.f3172 = c1005;
        this.f3173 = viewGroup;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        C1341 c1341M11361 = C1341.m11361();
        synchronized (c1341M11361) {
            z = c1341M11361.f4054;
        }
        if (z) {
            return;
        }
        try {
            C1005.m11158(this.f3172, this.f3173, this);
        } catch (Throwable th) {
            AbstractC1303.m11318(StringFog.decrypt("QBwYtUeFxpRyEx+bT5rmnmkVBYRDm+SSZBU=\n", "B3B31ybpkvs=\n"), StringFog.decrypt("CwGseKcHDrVuHLBbtF4Irjowtna7QAI=\n", "TnPeF9UnZ9s=\n"), th, false);
        }
    }
}
