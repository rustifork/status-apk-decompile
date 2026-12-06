package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Calendar;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᕝ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0928 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final /* synthetic */ C0918 f2511;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC1222 f2512;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ String f2513;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ AbstractC0819 f2514;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ String f2515;

    public C0928(C0918 c0918, String str, AbstractC0819 abstractC0819, String str2, InterfaceC1222 interfaceC1222) {
        this.f2511 = c0918;
        this.f2515 = str;
        this.f2514 = abstractC0819;
        this.f2513 = str2;
        this.f2512 = interfaceC1222;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        boolean z;
        int i;
        String str = this.f2515;
        AbstractC0819 abstractC0819 = this.f2514;
        String str2 = this.f2513;
        InterfaceC1222 interfaceC1222 = this.f2512;
        C1007 c1007 = this.f2511.f2500.f3131;
        synchronized (c1007) {
            z = c1007.f2925;
        }
        if (!z) {
            m11095(abstractC0819, interfaceC1222);
            return;
        }
        try {
            C0885 c0885M11209 = AbstractC1110.m11209(str);
            if (c0885M11209 == null || c0885M11209.f2446.f2451 != 200) {
                boolean z2 = c0885M11209 != null && ((i = c0885M11209.f2446.f2451) == 403 || i == 404);
                if (!this.f2511.f2500.f3131.m11166()) {
                    m11095(abstractC0819, interfaceC1222);
                    return;
                }
                if (z2 && str.contains(StringFog.decrypt("oSvrgg==\n", "xEWdrRQpsUk=\n"))) {
                    abstractC0819.f2204 = false;
                    this.f2511.m11091(abstractC0819, interfaceC1222);
                    return;
                } else if (z2 && str.endsWith(StringFog.decrypt("uRPAnNbLJ3G2Dsw=\n", "02Cv8visXV8=\n"))) {
                    abstractC0819.f2203 = false;
                    this.f2511.m11091(abstractC0819, interfaceC1222);
                    return;
                } else {
                    AbstractC1303.m11318(StringFog.decrypt("jKOlRR+C5Oc=\n", "3sbIKmvnoKU=\n"), StringFog.decrypt("+Q7U95LsVpPaG97znuYR1Q==\n", "v2+9m/eIdvU=\n") + str + StringFog.decrypt("uOje/J0alyi0q8LsmU4=\n", "lMitiPxu4ls=\n") + (c0885M11209 != null ? c0885M11209.f2446.f2451 : -1), (Throwable) null, false);
                    this.f2511.getClass();
                    AbstractC5073n.m10817(new C0926(interfaceC1222, str2, null));
                    return;
                }
            }
            String strM11094 = m11094(c0885M11209.f2447);
            if (!Charset.forName(StringFog.decrypt("KFwKv+1VoeY=\n", "fQ8n/r4W6K8=\n")).newEncoder().canEncode(strM11094)) {
                AbstractC1303.m11318(StringFog.decrypt("t7DYIeIlS0Q=\n", "5dW1TpZADwY=\n"), StringFog.decrypt("D5NSpJhPfpkv1kKik1Zkm2uQQ7mMHw==\n", "S/Yx1uE/Cvw=\n") + str + StringFog.decrypt("2HCD0vnaEtCLM4XS+9oX15wzj9TsyQg=\n", "+BPsvI27e74=\n"), (Throwable) null, false);
                this.f2511.getClass();
                AbstractC5073n.m10817(new C0926(interfaceC1222, str2, null));
            } else {
                if (TextUtils.isEmpty(strM11094)) {
                    AbstractC1303.m11318(StringFog.decrypt("8RNoHkLLac8=\n", "o3YFcTauLY0=\n"), StringFog.decrypt("hhdEqCdT7MutWBS8LV7hxqxYAq87X64=\n", "yHhk3VQyjqc=\n") + str, (Throwable) null, false);
                    this.f2511.getClass();
                    AbstractC5073n.m10817(new C0926(interfaceC1222, str2, null));
                    return;
                }
                C0982 c0982 = this.f2511.f2501;
                c0982.m11155(str2, strM11094);
                String str3 = str2 + StringFog.decrypt("6yW3ht5g7yqkPbM=\n", "xUnW9aoVn04=\n");
                String str4 = AbstractC0401.f905;
                c0982.m11155(str3, Long.toString(Calendar.getInstance().getTimeInMillis()));
                this.f2511.getClass();
                AbstractC5073n.m10817(new C0926(interfaceC1222, str2, strM11094));
            }
        } catch (Exception e) {
            if (!this.f2511.f2500.f3131.m11166()) {
                m11095(abstractC0819, interfaceC1222);
                return;
            }
            AbstractC1303.m11318(StringFog.decrypt("Bns1v/KU3QY=\n", "VB5Y0IbxmUQ=\n"), AbstractC0542.m10928("bWbOsCvZu9ZcYNWxPtmu1kV7yLp5qqjBQXrb/z+Ls94I\n", "KBS831n53LM=\n", new StringBuilder(), str), (Throwable) e, false);
            this.f2511.getClass();
            AbstractC5073n.m10817(new C0926(interfaceC1222, str2, null));
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m11094(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString(StringFog.decrypt("wzUn\n", "pltEGcOj5Pg=\n"));
        if (TextUtils.isEmpty(strOptString)) {
            return str;
        }
        byte[] bArrM10869 = AbstractC0401.m10869(strOptString, C0918.f2497, jSONObject.optString(StringFog.decrypt("5KU=\n", "jdP4tO6KaI8=\n")), jSONObject.optString(StringFog.decrypt("BDp8dg==\n", "d1sQAn/Yda0=\n")));
        if (bArrM10869 == null) {
            return "";
        }
        try {
            if (bArrM10869.length >= 2 && (bArrM10869[0] & 255) == 31 && (bArrM10869[1] & 255) == 139) {
                bArrM10869 = AbstractC0452.m10886(bArrM10869);
            }
            return new String(bArrM10869, StringFog.decrypt("jL/ERzI=\n", "2euCagp3+N8=\n"));
        } catch (IOException e) {
            AbstractC1303.m11318(StringFog.decrypt("djAtI8EC528=\n", "JFVATLVnoy0=\n"), StringFog.decrypt("6tdDux6KMuPJyVCgBcQ8rcjfWKQczz+t38RIuAPLPw==\n", "r6Ux1GyqW40=\n"), (Throwable) e, false);
            return "";
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11095(AbstractC0819 abstractC0819, InterfaceC1222 interfaceC1222) {
        C1007 c1007 = this.f2511.f2500.f3131;
        C1026 c1026 = new C1026(this, abstractC0819, interfaceC1222);
        synchronized (c1007) {
            c1007.f2924.add(c1026);
        }
    }
}
