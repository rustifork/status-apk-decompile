package com.bytedance.sdk.component.vCE.IlO.vCE;

import android.text.TextUtils;
import com.amazon.a.a.o.b.f;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class tV {
    private String Bc;
    private final int Cc;
    private final boolean EO;
    private boolean EV;
    private final String IlO;
    private final String MY;
    private String lEW;
    private final String vCE;
    private int tV = -1;
    private int DmF = 0;
    private String NV = null;

    tV(String str, String str2, boolean z, int i, String str3) {
        this.IlO = str;
        this.MY = str2;
        this.EO = z;
        this.Cc = i;
        this.vCE = str3;
    }

    public String IlO() {
        return this.IlO;
    }

    public String MY() {
        return this.MY;
    }

    public boolean EO() {
        return this.EO;
    }

    public int tV() {
        return this.tV;
    }

    public void IlO(int i) {
        this.tV = i;
    }

    public int Cc() {
        return this.Cc;
    }

    public String vCE() {
        return this.vCE;
    }

    public void IlO(String str) {
        this.Bc = str;
    }

    public String Bc() {
        return this.Bc;
    }

    public void MY(int i) {
        this.DmF = i;
        if (i == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.Bc)) {
            this.Bc = String.valueOf(this.DmF);
        } else {
            this.Bc += f.f4369a + this.DmF;
        }
    }

    public int lEW() {
        return this.DmF;
    }

    public void MY(String str) {
        this.lEW = str;
    }

    public String DmF() {
        return this.lEW;
    }

    public void EO(String str) {
        this.NV = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(this.lEW)) {
            this.lEW = String.valueOf(this.NV);
        } else {
            this.lEW += f.f4369a + this.NV;
        }
    }

    public void IlO(boolean z) {
        this.EV = z;
    }

    public boolean NV() {
        return this.EV;
    }

    public Runnable IlO(String str, Map<String, String> map) {
        return IlO.IlO().IlO(this, str, map);
    }

    public boolean EV() {
        return this.tV == -1;
    }
}
