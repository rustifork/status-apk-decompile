package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᕪ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0929 extends AbstractC0834 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f2516;

    public C0929(C1212 c1212) {
        this.f2516 = c1212;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0834, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C1212 c1212 = this.f2516;
        c1212.m11297(AbstractC1232.f3768, C1212.m11286(c1212, activity));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0834, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C1212 c1212 = this.f2516;
        c1212.m11297(AbstractC1232.f3767, C1212.m11286(c1212, activity));
    }
}
