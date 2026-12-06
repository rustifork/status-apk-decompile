package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᐹ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0815 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final /* synthetic */ C0617 f2192;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final /* synthetic */ String f2193;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ String f2194;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ C1128 f2195;

    public C0815(C0617 c0617, C1128 c1128, String str, String str2) {
        this.f2192 = c0617;
        this.f2195 = c1128;
        this.f2194 = str;
        this.f2193 = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0192  */
    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo10758() throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObjectM10951 = C0617.m10951(this.f2192, this.f2195);
        jSONObjectM10951.put(StringFog.decrypt("sBc=\n", "1W8diu+4x2g=\n"), true);
        C0617.m10948(this.f2192).put(this.f2195.f3327.f2352, jSONObjectM10951);
        String strM10930 = this.f2195.f3324.m10930();
        C0530 c0530 = this.f2192.f1569;
        if (StringFog.decrypt("v6ElnI+sqd4=\n", "++h23c3g7Jo=\n").equals(strM10930)) {
            AbstractC0522.m10908(StringFog.decrypt("uaaKM4shbgmIhIUzjyV/FA==\n", "+snkXe5CGmY=\n"), this.f2195.f3327.f2351 + StringFog.decrypt("uUNZluWpX1z2UhaR+OxYQepBVJTuqA==\n", "mSA2+IvMPCg=\n"));
            if (c0530 != null) {
                AbstractC5073n.m10815(new C0575(c0530, this.f2194, EnumC0597.f1532));
            }
        } else if (this.f2192.m10965(this.f2194)) {
            AbstractC0522.m10908(StringFog.decrypt("8PXLtGRvY7nB18S0YGtypA==\n", "s5ql2gEMF9Y=\n"), this.f2195.f3327.f2351 + StringFog.decrypt("E3WPyOw8EoVcZMDR4ypRlVplgcTuPBXRVWSPy6ItGZQTZYXU9DwD\n", "MxbgpoJZcfE=\n"));
            if (c0530 != null) {
                AbstractC5073n.m10815(new C0575(c0530, this.f2194, EnumC0597.f1532));
            }
            jSONObjectM10951.put(StringFog.decrypt("+CW/\n", "nEbMJoi/TMA=\n"), true);
        } else {
            this.f2192.getClass();
            C1095 c1095 = (C1095) AbstractC1094.m11178();
            synchronized (c1095) {
                jSONObject = c1095.f2635;
            }
            if (!jSONObject.optBoolean(c1095.f3235)) {
                C0617 c0617 = this.f2192;
                C1128 c1128 = this.f2195;
                c0617.getClass();
                if (C0617.f1563.equals(strM10930) || (!TextUtils.isEmpty(strM10930) && AbstractC0806.m11022(strM10930, c1128.f3327.f2349) >= 0 && AbstractC0806.m11022(strM10930, c1128.f3327.f2348) <= 0)) {
                    C0617 c06172 = this.f2192;
                    C1128 c11282 = this.f2195;
                    String str = this.f2194;
                    c06172.getClass();
                    C0730 c0730 = new C0730(c06172, c11282, str);
                    if (this.f2195.m11235()) {
                        AbstractC5073n.m10819(c0730);
                    } else if (c0530 != null) {
                        String str2 = this.f2194;
                        C0847 c0847 = c0530.f1252;
                        if (c0847 == null) {
                            AbstractC5073n.m10819(c0730);
                        } else {
                            RunnableC0594 runnableC0594 = new RunnableC0594(c0730);
                            if (c0847.f2300) {
                                AbstractC5073n.m10819(c0730);
                            } else {
                                c0847.f2301.add(new C0848(str2, runnableC0594, System.currentTimeMillis()));
                                if (c0847.f2299) {
                                    for (C0848 c0848 : new ArrayList(c0847.f2301)) {
                                        if (!c0848.f2303) {
                                            c0848.f2303 = true;
                                            C0530 c05302 = c0847.f2302;
                                            String str3 = c0848.f2306;
                                            EnumC0604 enumC0604 = EnumC0604.f1544;
                                            c05302.getClass();
                                            AbstractC5073n.m10815(new C0593(c05302, str3, enumC0604));
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    jSONObjectM10951.put(StringFog.decrypt("WEpg\n", "KzwToM1bnnQ=\n"), false);
                    if (c0530 != null) {
                        AbstractC5073n.m10815(new C0593(c0530, this.f2194, EnumC0604.f1549));
                    }
                    AbstractC1303.m11319(StringFog.decrypt("iMLPxddwrO+54MDF03S98g==\n", "y62hq7IT2IA=\n"), AbstractC1169.m11281("3RVJ/jAbWySEGU7+LQFfdJIOTrs6VE193QhSu34XQGqTGVmqMQY=\n", "/Xw63l50LwQ=\n", AbstractC0701.m10990("C1eKWmaE8LtYbaF/Zg==\n", "KwTOEUbylck=\n", new StringBuilder().append(this.f2193), strM10930)), null, true, true, false);
                    if (this.f2195.m11235()) {
                        ((C0544) this.f2192.m10959()).adQualitySdkInitFailed(ISAdQualityInitError.AD_NETWORK_VERSION_NOT_SUPPORTED_YET, AbstractC1169.m11281("D1li8v7OCLhWVWXy49QM6EBCZbf0gR7hD0R5t7DCE/ZBVXKm/9M=\n", "LzAR0pChfJg=\n", new StringBuilder().append(this.f2195.f3327.f2351).append(StringFog.decrypt("EeRVCmsjY5JC3n4vaw==\n", "MbcRQUtVBuA=\n")).append(this.f2195.f3324.m10930())));
                    }
                }
            }
        }
        jSONObjectM10951.remove(StringFog.decrypt("Ypw=\n", "B+ROaJLicoo=\n"));
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo11000(Throwable th) {
        C0530 c0530 = this.f2192.f1569;
        if (c0530 != null) {
            AbstractC5073n.m10815(new C0593(c0530, this.f2194, EnumC0604.f1545));
        }
        AbstractC1303.m11319(StringFog.decrypt("Fhm0jyHcp0onO7uPJdi2Vw==\n", "VXba4US/0yU=\n"), StringFog.decrypt("z/DCuD0t6S7j9tm2I2T6KeTlkLQgY+4l6fbfpW8=\n", "ioKw108NgEA=\n") + this.f2194, th, true, true, true);
    }
}
