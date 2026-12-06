package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᴝ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0981 implements InterfaceC0688 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0962 f2681;

    public C0981(C0962 c0962) {
        this.f2681 = c0962;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static JSONObject m11151(C0981 c0981, Activity activity) {
        c0981.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(StringFog.decrypt("i9pgupM1hw==\n", "6rkU9PJY4oU=\n"), activity.getClass().getName());
            return jSONObject;
        } catch (JSONException unused) {
            AbstractC0522.m10901(StringFog.decrypt("LUShJOg2bYAf\n", "bCrASJFCBOM=\n"), StringFog.decrypt("ovzgHQaeKImD5/wVVN8qmY74+wYNnieMius=\n", "546ScnS+Se0=\n"));
            return jSONObject;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0688
    /* JADX INFO: renamed from: ﾇ */
    public final void mo10979(Activity activity) {
        AbstractC5073n.m10816(new C0985(this, activity));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0688
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10980(Activity activity) {
        AbstractC5073n.m10816(new C0987(this, activity));
    }
}
