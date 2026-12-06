package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ƭ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0424 extends AbstractC0834 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0409 f935;

    public C0424(C0409 c0409) {
        this.f935 = c0409;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC0834, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        AbstractC5073n.m10819(new C0443(this));
    }
}
