package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴦ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0985 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0981 f2716;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Activity f2717;

    public C0985(C0981 c0981, Activity activity) {
        this.f2716 = c0981;
        this.f2717 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0643 c0643 = this.f2716.f2681.f2644;
        String strDecrypt = StringFog.decrypt("Qn7pykYsilFXZeXNUBc=\n", "JBGKvzVz+DQ=\n");
        c0643.getClass();
        AbstractC5073n.m10816(new C0658(c0643, strDecrypt));
        this.f2716.f2681.m11141(StringFog.decrypt("Y9e7Q8v7C+V2zLdE3cA=\n", "BbjYNrikeYA=\n"), C0981.m11151(this.f2716, this.f2717));
    }
}
