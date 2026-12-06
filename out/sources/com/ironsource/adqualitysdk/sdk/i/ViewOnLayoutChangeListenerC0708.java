package com.ironsource.adqualitysdk.sdk.i;

import android.view.View;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ܢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class ViewOnLayoutChangeListenerC0708 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ C1336 f1853;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f1854;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C0903 f1855;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1143 f1856;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ boolean f1857;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ List f1858;

    public ViewOnLayoutChangeListenerC0708(C1336 c1336, C1143 c1143, C1212 c1212, C0903 c0903, List list, boolean z) {
        this.f1853 = c1336;
        this.f1858 = list;
        this.f1857 = z;
        this.f1856 = c1143;
        this.f1855 = c0903;
        this.f1854 = c1212;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        try {
            ArrayList arrayListM11344 = C1336.m11344(this.f1853, this.f1858, new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
            if (!this.f1857) {
                AbstractC5073n.m10816(new C0777(this, arrayListM11344));
                return;
            }
            C1143 c1143 = this.f1856;
            C0903 c0903 = this.f1855;
            C1212 c1212 = this.f1854;
            c1143.getClass();
            c1143.m11251(c0903, c0903.f2477, c1212, arrayListM11344);
        } catch (Throwable th) {
            AbstractC1303.m11318(this.f1854.m11290(), StringFog.decrypt("0MXwDfpWLIW1+Owu6Q8qnuH06gPmESCn/MT2B+YTN8v82fEL7BNl\n", "lbeCYoh2Res=\n") + this.f1856.f3378, th, false);
        }
    }
}
