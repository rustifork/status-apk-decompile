package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ŀ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class ViewOnClickListenerC0400 extends AbstractC1237 implements View.OnClickListener {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f903 = StringFog.decrypt("UWJg0tfDRKt3f1fb0MVdo3tvTMzf1ECV\n", "Hgwjvr6gL+c=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final InterfaceC0402 f904;

    public ViewOnClickListenerC0400(View.OnClickListener onClickListener, InterfaceC0402 interfaceC0402) {
        super(onClickListener);
        this.f904 = interfaceC0402;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.f904.mo10870(this, view);
        } catch (Throwable th) {
            AbstractC1303.m11318(f903, StringFog.decrypt("XgQ5wYhfjsg7Gx/MthaU0n4YLtzaEInldx8oxQ==\n", "G3ZLrvp/56Y=\n"), th, false);
        }
        Object obj = this.f3814;
        if (obj != null) {
            ((View.OnClickListener) obj).onClick(view);
        }
    }
}
