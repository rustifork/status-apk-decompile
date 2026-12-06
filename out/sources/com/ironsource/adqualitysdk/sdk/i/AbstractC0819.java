package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᑋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0819 {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static final String f2201;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final String f2202 = StringFog.decrypt("pYw9XQ==\n", "wOJLcnGnmnY=\n");

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public String f2205;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String f2206;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String f2207;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f2208;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public boolean f2204 = true;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public boolean f2203 = true;

    static {
        StringFog.decrypt("D0pXT+VRe3Y=\n", "ZTk4Ics0FRU=\n");
        StringFog.decrypt("eM1RBFEvu7V30F0=\n", "Er4+an9IwZs=\n");
        f2201 = StringFog.decrypt("61c6\n", "ijlekv2cN1I=\n");
    }

    public AbstractC0819(String str, String str2, String str3, String str4) {
        this.f2208 = str;
        this.f2207 = str2;
        this.f2206 = str3;
        this.f2205 = str4;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m11028() {
        JSONObject jSONObject;
        String strDecrypt = StringFog.decrypt("I+uHOOZEt7N+\n", "UY7qV5Ih09E=\n");
        if (this.f2204) {
            C1095 c1095 = (C1095) AbstractC1094.m11178();
            synchronized (c1095) {
                jSONObject = c1095.f2635;
            }
            String strOptString = jSONObject.optString(c1095.f3250);
            if (!TextUtils.isEmpty(strOptString)) {
                return AbstractC1169.m11281("qA==\n", "h8Sv6DJDUPI=\n", new StringBuilder().append(strDecrypt).append(f2202).append(strOptString));
            }
        }
        return strDecrypt;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public String mo11029() {
        return m11028() + this.f2208 + StringFog.decrypt("yw==\n", "5HU5N7MzsTs=\n") + this.f2207 + StringFog.decrypt("lQ==\n", "u6Ueo2OOQDw=\n") + f2201 + StringFog.decrypt("fA==\n", "Un/tlfWOrk8=\n") + this.f2206 + StringFog.decrypt("uQ==\n", "l0SQLkNUcIA=\n") + this.f2205;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m11030(String str) {
        StringBuilder sbAppend = new StringBuilder().append(m11028()).append(this.f2208).append(StringFog.decrypt("WA==\n", "dxZkg2iDCLA=\n"));
        String str2 = f2201;
        return AbstractC0701.m10990("iA==\n", "puovG0ugk7Q=\n", AbstractC0701.m10990("qg==\n", "hVDcYkdPsoc=\n", sbAppend.append(str2), str).append(StringFog.decrypt("yg==\n", "5aTYo+E6vjw=\n")).append(this.f2207), str2).append(StringFog.decrypt("Ew==\n", "Pc7fm5XWoNI=\n")).append(this.f2206).append(StringFog.decrypt("zg==\n", "4N8zLS4GZ7g=\n")).append(this.f2205).toString();
    }
}
