package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.丶, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1173 implements InterfaceC1222 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C1140 f3458;

    public C1173(C1140 c1140) {
        this.f3458 = c1140;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC1222
    /* JADX INFO: renamed from: ﾒ */
    public final void mo11026(String str) {
        C1140 c1140 = this.f3458;
        c1140.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            c1140.f3362 = new JSONObject(str);
        } catch (JSONException unused) {
        }
    }
}
