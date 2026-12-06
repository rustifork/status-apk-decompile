package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.Intent;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᵇ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1015 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ C1007 f2937;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ Context f2938;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Intent f2939;

    public C1015(C1007 c1007, Intent intent, Context context) {
        this.f2937 = c1007;
        this.f2939 = intent;
        this.f2938 = context;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        try {
            if (this.f2939.getAction().equals(StringFog.decrypt("Nq4657lckXc5pSq7tVqbN3mDEduYcLYNHpYXwY9qthEWjhnQ\n", "V8BeldY19Vk=\n"))) {
                String str = C1007.f2923;
                AbstractC0522.m10908(str, StringFog.decrypt("5QiAg4Tst07IApqajv2oB90EgI3L/bQPxQqR\n", "q2309Oue3G4=\n"));
                if (this.f2939.getBooleanExtra(StringFog.decrypt("QrurgxeN+FxYvZ6FDZo=\n", "LNTo7HnjnT8=\n"), false)) {
                    AbstractC0522.m10908(str, StringFog.decrypt("KeHV1ssLpxsT5pDKy1ijVA/ikMfBQrpeHv3Z0sdYrQ==\n", "fYmwpK4s1Ds=\n"));
                    AbstractC5073n.m10815(new C1057(this));
                } else if (C1007.m11164(this.f2937, this.f2938)) {
                    AbstractC5073n.m10815(new C1038(this));
                } else {
                    AbstractC5073n.m10815(new C1030(this));
                }
            }
        } catch (Exception e) {
            AbstractC1303.m11318(C1007.f2923, StringFog.decrypt("qmrXWRdeervPd8tkAB12vJl9\n", "7xilNmV+E9U=\n"), (Throwable) e, false);
        }
    }
}
