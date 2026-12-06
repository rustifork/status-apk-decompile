package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﮐ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1239 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C1205 f3818;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ Activity f3819;

    public C1239(C1205 c1205, Activity activity) {
        this.f3818 = c1205;
        this.f3819 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        if (C1205.m11285(this.f3818, this.f3819)) {
            AbstractC5073n.m10819(new C1249(this));
            C1205 c1205 = this.f3818;
            c1205.f3682 = false;
            c1205.f3683 = true;
            if ((!c1205.f3684 || c1205.f3681) && !this.f3819.isFinishing()) {
                C1205 c12052 = this.f3818;
                Activity activity = this.f3819;
                c12052.getClass();
                String hexString = Integer.toHexString(activity.hashCode());
                if (c12052.f3684) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(AbstractC1232.f3757, true);
                    } catch (JSONException e) {
                        AbstractC0522.m10901(C1205.f3679, StringFog.decrypt("G1Y2CCQ1YMU6TSoAdnFu7zFQFwI4cSHVMQQuFDl7O4E=\n", "XiREZ1YVAaE=\n") + e.getLocalizedMessage());
                    }
                    c12052.m10917(jSONObject, activity, hexString);
                } else {
                    c12052.f3684 = true;
                    c12052.m10917(new JSONObject(), activity, hexString);
                }
            }
            this.f3818.f3681 = false;
        }
    }
}
