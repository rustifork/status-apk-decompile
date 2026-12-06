package com.bytedance.adsdk.MY.EO;

import com.bytedance.adsdk.MY.EO.MY.zPa;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    private final String Cc;
    private final double EO;
    private final List<zPa> IlO;
    private final char MY;
    private final double tV;
    private final String vCE;

    public static int IlO(char c, String str, String str2) {
        return (((c * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public tV(List<zPa> list, char c, double d, double d2, String str, String str2) {
        this.IlO = list;
        this.MY = c;
        this.EO = d;
        this.tV = d2;
        this.Cc = str;
        this.vCE = str2;
    }

    public List<zPa> IlO() {
        return this.IlO;
    }

    public double MY() {
        return this.tV;
    }

    public int hashCode() {
        return IlO(this.MY, this.vCE, this.Cc);
    }
}
