package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᔾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0918 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static final String f2497;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final ArrayList f2498 = new ArrayList();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String f2499;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C1064 f2500;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0982 f2501;

    static {
        StringFog.decrypt("mh72BfAQlJM=\n", "yHubaoR10NE=\n");
        StringFog.decrypt("gR1KAu/tF1aeQUAXpOsUG4cKRg7+6hJX\n", "9W8rYYqPdjU=\n");
        StringFog.decrypt("GYCWkCWXYTAPjIuYPdt4Jwg=\n", "au/5/Un2TEM=\n");
        f2497 = StringFog.decrypt("1QUCDIYnPMOdeiNYoSVihLNQelaPYSjekkc0EZ4iK97cZT9RnCJ/1cRLOQmPcX7DhUt4BIlmadml\nTCQvnlt+555HIQXBPg==\n", "8TVNYeoTG7A=\n");
    }

    public C0918(Context context, C1064 c1064, String str) {
        this.f2501 = new C0982(context, StringFog.decrypt("Z9phGLOArgx4hmsN+IatQWHNbRSih6sN\n", "E6gAe9biz28=\n"), StringFog.decrypt("Im/Y+sLU5d40Y8Xy2pj8yTM=\n", "UQC3l661yK0=\n"));
        this.f2500 = c1064;
        this.f2499 = str;
        AbstractC1094 abstractC1094M11178 = AbstractC1094.m11178();
        C1043 c1043 = new C1043(this);
        C1095 c1095 = (C1095) abstractC1094M11178;
        Handler handler = c1095.f3222;
        if (handler != null) {
            handler.post(new C1148(c1095, c1043));
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m11090(AbstractC0819 abstractC0819, InterfaceC1222 interfaceC1222) {
        String str;
        AbstractC0819 abstractC0819M11088 = m11088(abstractC0819);
        String strMo11029 = abstractC0819M11088.mo11029();
        StringBuilder sb = new StringBuilder();
        synchronized (this) {
            str = this.f2499;
        }
        String strM10928 = AbstractC0542.m10928("gw==\n", "rPWW4xA4jy8=\n", sb.append(str), strMo11029);
        String strReplace = abstractC0819M11088.mo11029().replace(StringFog.decrypt("Lg==\n", "AVJvdcVBWbI=\n"), StringFog.decrypt("Cw==\n", "JSrjU93IFwA=\n"));
        if (AbstractC1094.m11178().mo11185() && (AbstractC1094.m11178().mo11183() || this.f2501.m11154(strReplace) == null)) {
            C0928 c0928 = new C0928(this, strM10928, abstractC0819, strReplace, interfaceC1222);
            String str2 = AbstractC0401.f905;
            try {
                Executors.newSingleThreadExecutor().execute(c0928);
            } catch (Throwable th) {
                AbstractC1303.m11318(AbstractC0401.f905, StringFog.decrypt("RBwP4uGkdPpkDQj5+up2omAdBOPwpGXjcgU=\n", "AW59jZOEEYI=\n"), th, false);
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m11091(AbstractC0819 abstractC0819, InterfaceC1222 interfaceC1222) {
        boolean z;
        if (TextUtils.isEmpty(abstractC0819.f2208) || TextUtils.isEmpty(abstractC0819.f2206)) {
            return null;
        }
        String strReplace = m11088(abstractC0819).mo11029().replace(StringFog.decrypt("Lg==\n", "AVJvdcVBWbI=\n"), StringFog.decrypt("Cw==\n", "JSrjU93IFwA=\n"));
        synchronized (this) {
            if (AbstractC1094.m11178().mo11191()) {
                z = true;
            } else {
                this.f2498.add(new C1032(this, abstractC0819, interfaceC1222));
                z = false;
            }
        }
        if (z) {
            m11090(abstractC0819, interfaceC1222);
        }
        return this.f2501.m11154(strReplace);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static AbstractC0819 m11088(AbstractC0819 abstractC0819) {
        JSONObject jSONObject;
        if (abstractC0819 instanceof C0859) {
            AbstractC1094 abstractC1094M11178 = AbstractC1094.m11178();
            C1095 c1095 = (C1095) abstractC1094M11178;
            synchronized (c1095) {
                jSONObject = c1095.f2635;
            }
            if (jSONObject.has(StringFog.decrypt("gBVu\n", "43IYImBCqiw=\n"))) {
                String strMo11198 = abstractC1094M11178.mo11198();
                if (!strMo11198.equals(abstractC0819.f2206)) {
                    abstractC0819 = ((C0859) abstractC0819).mo11031(strMo11198);
                }
            }
        }
        m11089(abstractC0819);
        return abstractC0819;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m11089(AbstractC0819 abstractC0819) {
        String strDecrypt;
        JSONObject jSONObject;
        if (abstractC0819 instanceof C0859) {
            if (abstractC0819.f2203) {
                C1095 c1095 = (C1095) AbstractC1094.m11178();
                synchronized (c1095) {
                    jSONObject = c1095.f2635;
                }
                if (jSONObject.optBoolean(StringFog.decrypt("+s4C\n", "nbRhWxIWDIQ=\n"))) {
                    strDecrypt = StringFog.decrypt("K7AY/PXWgwskrRQ=\n", "QcN3ktux+SU=\n");
                } else {
                    strDecrypt = StringFog.decrypt("lNOnDuwXSRc=\n", "/qDIYMJyJ3Q=\n");
                }
            }
            abstractC0819.f2205 = strDecrypt;
        }
    }
}
