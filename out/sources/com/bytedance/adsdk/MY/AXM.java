package com.bytedance.adsdk.MY;

import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class AXM {
    private final Map<String, String> IlO;
    private boolean MY;

    public String IlO(String str) {
        return str;
    }

    public String IlO(String str, String str2) {
        return IlO(str2);
    }

    public final String MY(String str, String str2) {
        if (this.MY && this.IlO.containsKey(str2)) {
            return this.IlO.get(str2);
        }
        String strIlO = IlO(str, str2);
        if (this.MY) {
            this.IlO.put(str2, strIlO);
        }
        return strIlO;
    }
}
