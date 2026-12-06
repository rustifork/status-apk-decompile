package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5068k0 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C5074n0 f468;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ View f469;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Activity f470;

    public C5068k0(C5074n0 c5074n0, Activity activity, View view) {
        this.f468 = c5074n0;
        this.f470 = activity;
        this.f469 = view;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        this.f468.f502.clear();
        C5074n0 c5074n0 = this.f468;
        Activity activity = this.f470;
        View view = this.f469;
        Class cls = c5074n0.f504;
        C5072m0 c5072m0 = c5074n0.f503;
        boolean z = c5072m0.f486;
        List list = c5072m0.f482;
        List list2 = c5072m0.f480;
        ArrayList arrayList = c5074n0.f502;
        if (view != null) {
            AbstractC5076o0.m10833(view, cls, null, false, z, list, list2, arrayList);
        } else {
            AbstractC5076o0.m10836(activity, cls, -1, null, false, z, list, list2, arrayList);
        }
        View view2 = this.f469;
        C5074n0 c5074n02 = this.f468;
        Class cls2 = c5074n02.f504;
        C5072m0 c5072m02 = c5074n02.f503;
        if (AbstractC5076o0.m10838(view2, cls2, null, c5072m02.f482, c5072m02.f480)) {
            this.f468.f502.add(this.f469);
        }
        ArrayList arrayList2 = new ArrayList(this.f468.f502);
        C5074n0 c5074n03 = this.f468;
        if (c5074n03.f503.f483) {
            AbstractC5073n.m10817(new C5066j0(this, arrayList2));
        } else {
            C5074n0.m10821(c5074n03, arrayList2);
        }
    }
}
