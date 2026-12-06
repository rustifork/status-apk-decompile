package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.EnumSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ノ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1163 {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final EnumSet f3424 = EnumSet.of(ISAdQualityInitError.CONNECTOR_LOAD_TIMEOUT, ISAdQualityInitError.AD_NETWORK_VERSION_NOT_SUPPORTED_YET, ISAdQualityInitError.AD_NETWORK_SDK_REQUIRES_NEWER_AD_QUALITY_SDK, ISAdQualityInitError.NO_NETWORK_CONNECTION, ISAdQualityInitError.CONFIG_LOAD_TIMEOUT, ISAdQualityInitError.EXCEPTION_ON_INIT);

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0697 f3429;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final CopyOnWriteArraySet f3430 = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public long f3428 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final AtomicBoolean f3427 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public volatile boolean f3426 = false;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public volatile boolean f3425 = false;

    public C1163(C0697 c0697) {
        this.f3429 = c0697;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11258(Set set, ISAdQualityInitError iSAdQualityInitError, String str) {
        long j;
        if (set == null) {
            return;
        }
        if (set == this.f3430 && this.f3426 && f3424.contains(iSAdQualityInitError)) {
            String strDecrypt = StringFog.decrypt("4pfYbH3GpXbclchaePevY++fy1J3ww==\n", "g/OpMxSozAI=\n");
            String strName = iSAdQualityInitError.name();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(StringFog.decrypt("uLJVN8w=\n", "3cA4RKuT/og=\n"), strName);
                String strDecrypt2 = StringFog.decrypt("rFAZ\n", "xTRt5T49J5M=\n");
                synchronized (this) {
                    j = this.f3428;
                }
                if (j > 0) {
                    String str2 = AbstractC0401.f905;
                    jSONObject.put(strDecrypt2, SystemClock.elapsedRealtime() - j);
                }
            } catch (JSONException unused) {
            }
            if (this.f3427.compareAndSet(false, true)) {
                AbstractC5073n.m10819(new C1177(this, strDecrypt, jSONObject));
            }
        }
        AbstractC5073n.m10815(new C1178(set, iSAdQualityInitError, str));
    }
}
