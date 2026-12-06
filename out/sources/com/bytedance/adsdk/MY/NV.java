package com.bytedance.adsdk.MY;

import android.graphics.Bitmap;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes9.dex */
public class NV {
    private final List<IlO> Bc;
    private final String Cc;
    private final int[][] DmF;
    private final String EO;
    private Bitmap EV;
    private final int IlO;
    private final int MY;
    private final JSONArray NV;
    private final String lEW;
    private final String tV;
    private final String vCE;

    public static class IlO {
        public String Bc;
        public int Cc;
        public String EO;
        public int IlO;
        public int MY;
        public String tV;
        public int vCE;
    }

    public NV(int i, int i2, String str, String str2, String str3, String str4, List<IlO> list, String str5, int[][] iArr, JSONArray jSONArray) {
        this.IlO = i;
        this.MY = i2;
        this.EO = str;
        this.tV = str2;
        this.Cc = str3;
        this.vCE = str4;
        this.Bc = list;
        this.lEW = str5;
        this.DmF = iArr;
        this.NV = jSONArray;
    }

    public int IlO() {
        return this.IlO;
    }

    public int MY() {
        return this.MY;
    }

    public List<IlO> EO() {
        return this.Bc;
    }

    public String tV() {
        return this.vCE;
    }

    public String Cc() {
        return this.lEW;
    }

    public int[][] vCE() {
        return this.DmF;
    }

    public JSONArray Bc() {
        return this.NV;
    }

    public String lEW() {
        return this.EO;
    }

    public String DmF() {
        return this.tV;
    }

    public String NV() {
        return this.Cc;
    }

    public Bitmap EV() {
        return this.EV;
    }

    public void IlO(Bitmap bitmap) {
        this.EV = bitmap;
    }
}
