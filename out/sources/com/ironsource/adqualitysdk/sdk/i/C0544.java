package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ϛ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0544 implements ISAdQualityInitListener {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final /* synthetic */ C0523 f1371;

    public C0544(C0523 c0523) {
        this.f1371 = c0523;
    }

    @Override // com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener
    public final void adQualitySdkInitFailed(ISAdQualityInitError iSAdQualityInitError, String str) {
        C1163 c1163 = this.f1371.f1233.f4042;
        c1163.m11258(c1163.f3430, iSAdQualityInitError, str);
    }

    @Override // com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener
    public final void adQualitySdkInitSuccess() {
        long j;
        C1163 c1163 = this.f1371.f1233.f4042;
        if (c1163.f3426) {
            String strDecrypt = StringFog.decrypt("/FkI5d3nXL7CTgzZ1+xGucJeGNbY61Sp9g==\n", "nT15urSJNco=\n");
            JSONObject jSONObject = new JSONObject();
            try {
                String strDecrypt2 = StringFog.decrypt("G/2A\n", "cpn0CtsV9dg=\n");
                synchronized (c1163) {
                    j = c1163.f3428;
                }
                if (j > 0) {
                    String str = AbstractC0401.f905;
                    jSONObject.put(strDecrypt2, SystemClock.elapsedRealtime() - j);
                }
            } catch (JSONException unused) {
            }
            if (c1163.f3427.compareAndSet(false, true)) {
                AbstractC5073n.m10819(new C1177(c1163, strDecrypt, jSONObject));
            }
        }
        AbstractC5073n.m10815(new C1180(c1163));
    }
}
