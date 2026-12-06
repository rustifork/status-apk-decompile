package com.bytedance.adsdk.MY.EO;

/* JADX INFO: loaded from: classes9.dex */
public class vCE {
    private final String EO;
    public final float IlO;
    public final float MY;

    public vCE(String str, float f, float f2) {
        this.EO = str;
        this.MY = f2;
        this.IlO = f;
    }

    public boolean IlO(String str) {
        if (this.EO.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.EO.endsWith("\r")) {
            String str2 = this.EO;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
