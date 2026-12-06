package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ڔ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class ViewOnAttachStateChangeListenerC0681 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final /* synthetic */ C1336 f1808;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f1809;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C0903 f1810;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ boolean f1811;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ List f1812;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1143 f1813;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1143 f1814;

    public ViewOnAttachStateChangeListenerC0681(C1336 c1336, C1143 c1143, C1143 c11432, List list, boolean z, C0903 c0903, C1212 c1212) {
        this.f1808 = c1336;
        this.f1814 = c1143;
        this.f1813 = c11432;
        this.f1812 = list;
        this.f1811 = z;
        this.f1810 = c0903;
        this.f1809 = c1212;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        m10978(this.f1814, view);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        m10978(this.f1813, view);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10978(C1143 c1143, View view) {
        try {
            ArrayList arrayListM11344 = C1336.m11344(this.f1808, this.f1812, new Object[]{this, view});
            if (!this.f1811) {
                AbstractC5073n.m10816(new C0702(this, c1143, arrayListM11344));
                return;
            }
            C0903 c0903 = this.f1810;
            C1212 c1212 = this.f1809;
            c1143.getClass();
            c1143.m11251(c0903, c0903.f2477, c1212, arrayListM11344);
        } catch (Throwable th) {
            AbstractC1303.m11318(this.f1809.m11290(), StringFog.decrypt("tvgvcDFxGL3TxTNeNyUQsJvZKX43NDK7kuQ6eg84AqeW5DhtYzgfoJruOD8=\n", "84pdH0NRcdM=\n") + c1143.f3378, th, false);
        }
    }
}
