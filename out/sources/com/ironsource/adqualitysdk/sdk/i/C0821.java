package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᒃ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0821 implements InterfaceC0688 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1212 f2210;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f2211;

    public C0821(C1212 c1212, ArrayList arrayList) {
        this.f2210 = c1212;
        this.f2211 = arrayList;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0688
    /* JADX INFO: renamed from: ﾇ */
    public final void mo10979(Activity activity) {
        String strDecrypt = StringFog.decrypt("euv+YkZLhPpw9sxiV1uT\n", "FYW4DSU+96g=\n");
        if (C1212.m11288(this.f2210, activity, this.f2211)) {
            String strM10928 = AbstractC0542.m10928("3ce+WBFndyHQ3r1qG2pnILI=\n", "nLfOHn4EAlI=\n", new StringBuilder(), strDecrypt);
            C1212.m11287(this.f2210, strM10928, true, false, Collections.singletonList(activity));
            AbstractC5073n.m10816(new C0862(this, strM10928, activity));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0688
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10980(Activity activity) {
        String strDecrypt = StringFog.decrypt("IdBdX884HsMhzW8=\n", "Tr4bMKxNbY8=\n");
        if (C1212.m11288(this.f2210, activity, this.f2211)) {
            String strM10928 = AbstractC0542.m10928("3ce+WBFndyHQ3r1qG2pnILI=\n", "nLfOHn4EAlI=\n", new StringBuilder(), strDecrypt);
            C1212.m11287(this.f2210, strM10928, true, false, Collections.singletonList(activity));
            AbstractC5073n.m10816(new C0862(this, strM10928, activity));
        }
    }
}
