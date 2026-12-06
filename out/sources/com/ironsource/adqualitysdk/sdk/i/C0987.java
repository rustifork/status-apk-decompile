package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴩ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0987 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0981 f2719;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Activity f2720;

    public C0987(C0981 c0981, Activity activity) {
        this.f2719 = c0981;
        this.f2720 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        C0643 c0643 = this.f2719.f2681.f2644;
        String strDecrypt = StringFog.decrypt("vTwYuKgb7xKoJw==\n", "21N7zdtEg30=\n");
        c0643.getClass();
        AbstractC5073n.m10816(new C0658(c0643, strDecrypt));
        this.f2719.f2681.m11141(StringFog.decrypt("Z7D2fO8eiVNyqw==\n", "Ad+VCZxB5Tw=\n"), C0981.m11151(this.f2719, this.f2720));
    }
}
