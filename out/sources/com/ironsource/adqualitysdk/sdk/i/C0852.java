package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᒷ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0852 {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final String f2309;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static final String f2310;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static final String f2311;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String f2312 = StringFog.decrypt("bUUFKrkrE3hcbgI3vSoLcm1FBSK1Lw==\n", "LiprRNxIZxc=\n");

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String f2313;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final List f2314;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final EnumC0855 f2315;

    static {
        StringFog.decrypt("WsMu0Q==\n", "LrpetIR4sJg=\n");
        StringFog.decrypt("+oY=\n", "jOjGDaVogBE=\n");
        StringFog.decrypt("kxHQfOR9\n", "4XSxD4sTb0U=\n");
        f2311 = StringFog.decrypt("BRIn7Dk=\n", "ZHBImlzBHeQ=\n");
        f2310 = StringFog.decrypt("8xLWhx0=\n", "kXe66GoWozw=\n");
        f2309 = StringFog.decrypt("Q7xkn8o=\n", "JsQF/L4gXOg=\n");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0852(JSONObject jSONObject) {
        byte b;
        String strOptString = jSONObject.optString(StringFog.decrypt("/WVVuA==\n", "iRwl3cwkw/8=\n"));
        int iHashCode = strOptString.hashCode();
        if (iHashCode != 92611485) {
            if (iHashCode != 93621297) {
                b = (iHashCode == 96946943 && strOptString.equals(f2309)) ? (byte) 0 : (byte) -1;
            } else if (strOptString.equals(f2310)) {
                b = 2;
            }
        } else if (strOptString.equals(f2311)) {
            b = 1;
        }
        this.f2315 = b != 0 ? b != 1 ? b != 2 ? EnumC0855.f2325 : EnumC0855.f2323 : EnumC0855.f2324 : EnumC0855.f2322;
        String strOptString2 = jSONObject.optString(StringFog.decrypt("hw8=\n", "8WEZMus3gdc=\n"));
        this.f2314 = TextUtils.isEmpty(strOptString2) ? new ArrayList() : Arrays.asList(strOptString2.split(StringFog.decrypt("Ng==\n", "GtQimnm0ePU=\n")));
        String strOptString3 = jSONObject.optString(StringFog.decrypt("0FNmfzNl\n", "ojYHDFwLkTw=\n"));
        this.f2313 = (TextUtils.isEmpty(strOptString3) || strOptString3.equals(StringFog.decrypt("Bm1idQ==\n", "aBgOGcNjwzo=\n"))) ? null : strOptString3;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m11039(String str) {
        int iOrdinal;
        try {
            iOrdinal = this.f2315.ordinal();
        } catch (Exception e) {
            AbstractC1303.m11318(f2312, StringFog.decrypt("7YRf2rAJTXyIhUXat0VAVsGFTNeuTA==\n", "qPYttcIpJBI=\n"), (Throwable) e, false);
        }
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 1) {
            return this.f2314.size() <= 0 && AbstractC0806.m11022(str, (String) this.f2314.get(0)) >= 0;
        }
        if (iOrdinal == 2) {
            if (this.f2314.size() > 0) {
                return AbstractC0806.m11022(str, (String) this.f2314.get(0)) < 0;
            }
            if (this.f2314.size() <= 0) {
            }
        } else if (iOrdinal == 3) {
            return this.f2314.contains(str);
        }
        return false;
    }
}
