package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5082s {

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static volatile boolean f537;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static volatile C5082s f538;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static final String f541 = StringFog.decrypt("JUfyeQ==\n", "UTWHHLOGMIg=\n");

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static final String f540 = StringFog.decrypt("zi7rA90=\n", "qE+HcLhmlPs=\n");

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static final List f539 = Arrays.asList(StringFog.decrypt("Ekc=\n", "eyGVV78IF24=\n"), StringFog.decrypt("tzdZLw==\n", "0lsqSh5l+f8=\n"), StringFog.decrypt("dhs32A==\n", "GG5btBjjEIc=\n"), StringFog.decrypt("IvjkbYDe\n", "UJ2QGPKw4go=\n"), StringFog.decrypt("yht1ac0=\n", "uW4FDL9NgHo=\n"), StringFog.decrypt("GpUp\n", "budQVdRNEiA=\n"), StringFog.decrypt("hu3YRB4=\n", "5YysJ3aUtpQ=\n"));

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final r[] f547 = new r[128];

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final r[] f546 = new r[128];

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final HashMap f545 = new HashMap();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final HashMap f544 = new HashMap();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final HashMap f543 = new HashMap();

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final HashMap f542 = new HashMap();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean f548 = f537;

    public C5082s() {
        String strDecrypt = StringFog.decrypt("LZVFdGtiJ84pk0NiaTRwulGERmQ=\n", "DKh5SkBPDeE=\n");
        for (int i = 0; i < strDecrypt.length(); i++) {
            char cCharAt = strDecrypt.charAt(i);
            this.f547[cCharAt] = new r(EnumC5079q.f528, String.valueOf(cCharAt));
        }
        for (String str : Arrays.asList(StringFog.decrypt("ylA=\n", "920IGwA2mhY=\n"), StringFog.decrypt("fpg=\n", "X6XxzeezK1Q=\n"), StringFog.decrypt("HUw=\n", "IXGFVZ5YV48=\n"), StringFog.decrypt("sXY=\n", "j0tNtCLqKsU=\n"), StringFog.decrypt("0Cc=\n", "+ww35CnEqPo=\n"), StringFog.decrypt("BWI=\n", "KE9rEZmJ4gU=\n"), StringFog.decrypt("hrk=\n", "+sXlkNoUdYM=\n"), StringFog.decrypt("bk0=\n", "SGvF35uz5Cw=\n"))) {
            this.f546[str.charAt(0)] = new r(EnumC5079q.f528, str);
        }
        for (String str2 : f539) {
            this.f545.put(str2, new r(EnumC5079q.f530, str2));
        }
        HashMap map = this.f545;
        String strDecrypt2 = StringFog.decrypt("qiFPAg==\n", "3lM6Zz0FZEk=\n");
        EnumC5079q enumC5079q = EnumC5079q.f524;
        map.put(strDecrypt2, new r(enumC5079q, StringFog.decrypt("3vySWw==\n", "qo7nPv0WaoA=\n")));
        this.f545.put(StringFog.decrypt("SHNR7xw=\n", "LhI9nHk/ndY=\n"), new r(enumC5079q, StringFog.decrypt("1q4Ei1o=\n", "sM9o+D8PMu8=\n")));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static synchronized void m10847() {
        C5082s c5082s = f538;
        f538 = null;
        if (c5082s != null) {
            c5082s.m10851();
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final synchronized r m10848(String str) {
        if (this.f548) {
            return m10854(this.f545, EnumC5079q.f529, str);
        }
        return new r((f541.equals(str) || f540.equals(str)) ? EnumC5079q.f524 : f539.contains(str) ? EnumC5079q.f530 : EnumC5079q.f529, str);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized r m10849(String str) {
        return m10854(this.f544, EnumC5079q.f527, str);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized void m10851() {
        this.f545.clear();
        this.f544.clear();
        this.f543.clear();
        this.f542.clear();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized r m10850(String str) {
        return m10854(this.f543, EnumC5079q.f526, str);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final r m10852(char c, char c2) {
        if (!this.f548) {
            return new r(EnumC5079q.f528, "" + c + c2);
        }
        return this.f546[c];
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized r m10853(String str) {
        return m10854(this.f543, EnumC5079q.f525, str);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final r m10854(HashMap map, EnumC5079q enumC5079q, String str) {
        if (!this.f548) {
            return new r(enumC5079q, str);
        }
        r rVar = (r) map.get(str);
        if (rVar != null) {
            return rVar;
        }
        r rVar2 = new r(enumC5079q, str);
        map.put(str, rVar2);
        return rVar2;
    }
}
