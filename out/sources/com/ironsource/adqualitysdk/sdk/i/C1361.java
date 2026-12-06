package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﾍ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1361 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str = AbstractC1347.f4092;
        JSONObject jSONObject = new JSONObject();
        if (intent != null) {
            try {
                jSONObject.put(AbstractC1347.f4068, intent.hasExtra(StringFog.decrypt("3NWHIfjUHg==\n", "rLnyRp+xesA=\n")) ? intent.getIntExtra(StringFog.decrypt("CHwA9l5l4g==\n", "eBB1kTkAhuM=\n"), -1) : -1);
                jSONObject.put(AbstractC1347.f4067, Math.round(((intent.hasExtra(StringFog.decrypt("1PHj1Gk=\n", "uJSVsQUzDa8=\n")) ? intent.getIntExtra(StringFog.decrypt("oQPh6Hk=\n", "zWaXjRUmOfk=\n"), -1) : -1) * 100.0f) / (intent.hasExtra(StringFog.decrypt("QWBX9wY=\n", "MgM2m2P90bs=\n")) ? intent.getIntExtra(StringFog.decrypt("vo+IT+M=\n", "zezpI4bSUDE=\n"), -1) : -1)));
            } catch (Throwable th) {
                AbstractC0522.m10901(AbstractC1347.f4092, StringFog.decrypt("fodhnARcZCpfnH2UVh5kOk+QYYpWEGA4Xplg0wITJSRImn3JVg==\n", "O/UT83Z8BU4=\n") + th.getLocalizedMessage());
            }
        }
        synchronized (AbstractC1347.class) {
            AbstractC1347.f4065 = jSONObject;
        }
    }
}
