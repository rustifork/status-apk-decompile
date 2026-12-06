package com.ironsource.adqualitysdk.sdk.i;

import android.os.Handler;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ⅈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1134 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final C0962 f3350;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Handler f3351;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public C0536 f3352;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static final String f3347 = StringFog.decrypt("WyFjvpJQ1OR6MnQ=\n", "HlcG0OYDsYo=\n");

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final String f3346 = StringFog.decrypt("606iAvG2ApnvSQ==\n", "ii3WXYHXd+o=\n");

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static final String f3345 = StringFog.decrypt("dqbW4Hrq/sZ6oMY=\n", "F8WivwiPjbM=\n");

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static final String f3344 = StringFog.decrypt("MQOwQyAs7fQkBaA=\n", "UGDEHENeiJU=\n");

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static final String f3343 = StringFog.decrypt("mUmcmcE0pNqMT4w=\n", "+CroxrJAxag=\n");

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static final String f3342 = StringFog.decrypt("jVMUrH6rXOacVQQ=\n", "7DBg8w3fM5Y=\n");

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static final String f3341 = StringFog.decrypt("0GiHrw3loSvDZIqVDQ==\n", "sQvz8GmA0l8=\n");

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static final String f3340 = StringFog.decrypt("zN8DrvJrllnJ4wSF4H6F\n", "rbx38YEK4Dw=\n");

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final HashSet f3349 = new HashSet();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final HashSet f3348 = new HashSet();

    public C1134(Handler handler, C0962 c0962) {
        this.f3350 = c0962;
        this.f3351 = handler;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11241(String str, String str2, String str3, String str4, JSONObject jSONObject, boolean z) {
        synchronized (this.f3348) {
            String str5 = str3 + StringFog.decrypt("vA==\n", "hg2NmUNvl3A=\n") + str2;
            if (!this.f3348.contains(str5) || z || AbstractC1094.m11178().mo11190()) {
                this.f3348.add(str5);
                if (Math.random() * 100.0d >= m11240()) {
                    AbstractC0522.m10902(f3347, StringFog.decrypt("RhxOQ0/I6RBsEh1UXuXoC3AaTwBLzOgXdlUQAErT6RclAR1QT8n+WXYdT0Vd0uIVZg==\n", "AnU9IC66jXk=\n"));
                    return;
                }
                this.f3350.getClass();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(StringFog.decrypt("IVxcXEY=\n", "RC4oPSF+U6A=\n"), str);
                    jSONObject2.put(StringFog.decrypt("UCE2Mns=\n", "NVNbQRzDwEo=\n"), str2);
                    jSONObject2.put(StringFog.decrypt("U8vrqVe/\n", "NrmIxjPayEc=\n"), str3);
                    if (!TextUtils.isEmpty(str4)) {
                        jSONObject2.put(StringFog.decrypt("IueIAw4=\n", "R5X7d2V8gWk=\n"), str4);
                    }
                    if (jSONObject != null) {
                        AbstractC1138.m11248(jSONObject2, jSONObject, false);
                    }
                } catch (JSONException e) {
                    String str6 = C0962.f2643;
                    AbstractC0522.m10910(str6, str6, StringFog.decrypt("lmL6JCjeFsy3eeYsepsF2rxiqCY/jQTJtHU=\n", "0xCIS1r+d6g=\n"), e, null, false);
                }
                String strDecrypt = StringFog.decrypt("bI9tQfnRq3A=\n", "GP8yJIujxAI=\n");
                Iterator it = new HashSet(this.f3349).iterator();
                while (it.hasNext()) {
                    JSONObject jSONObjectMo10997 = ((InterfaceC0851) it.next()).mo10997(strDecrypt, jSONObject2);
                    if (jSONObjectMo10997 != null) {
                        AbstractC1138.m11248(jSONObject2, jSONObjectMo10997, false);
                    }
                }
                this.f3350.m11141(StringFog.decrypt("nAbVi4oc0wM=\n", "6HaK7vhuvHE=\n"), jSONObject2);
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static double m11240() {
        JSONObject jSONObject;
        if (((C1095) AbstractC1094.m11178()).f3211) {
            return 100.0d;
        }
        C1095 c1095 = (C1095) AbstractC1094.m11178();
        synchronized (c1095) {
            jSONObject = c1095.f2635;
        }
        return jSONObject.optDouble(StringFog.decrypt("e46d\n", "D+vthMoPtak=\n"), 5.0d);
    }
}
