package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class ViewOnLayoutChangeListenerC5062h0 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C5074n0 f417;

    public ViewOnLayoutChangeListenerC5062h0(C5074n0 c5074n0) {
        this.f417 = c5074n0;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        try {
            this.f417.m10822(view);
        } catch (Throwable th) {
            AbstractC1303.m11318(StringFog.decrypt("yhLnFdlcVT79FeYO/Uo=\n", "nHuCYpg4JnY=\n"), StringFog.decrypt("uksHa+DhUO7fVhtI87hW9Yt6HWX8plw=\n", "/zl1BJLBOYA=\n"), th, false);
        }
    }
}
