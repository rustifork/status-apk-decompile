package com.bykv.vk.openvk.IlO.IlO.IlO.EO;

import android.os.Build;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class EO implements Serializable {
    private int AXM;
    private MY Bc;
    private boolean DmF;
    public int EO;
    public String MY;
    private int bWL;
    private boolean cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private long f5186cl;
    private int ea;
    private boolean es;
    private String hp;
    private String lEW;
    private int tl;
    private MY vCE;
    private int xF;
    private String zPa;
    private int NV = 204800;
    private int EV = 0;
    private int rp = 0;
    protected float IlO = -1.0f;
    public final HashMap<String, Object> tV = new HashMap<>();
    private int oeT = 10000;
    private int vAh = 10000;
    private int kBB = 10000;
    private int pP = 0;
    public int Cc = 1;
    private JSONObject OOq = new JSONObject();

    public EO(String str, MY my, MY my2, int i, int i2) {
        this.xF = 0;
        this.AXM = 0;
        this.lEW = str;
        this.vCE = my;
        this.Bc = my2;
        this.xF = i;
        this.AXM = i2;
    }

    public void IlO(int i) {
        this.tl = i;
    }

    public boolean IlO() {
        int i = this.tl;
        return i == 1 || i == 2;
    }

    public boolean MY() {
        return this.tl == 2;
    }

    public JSONObject EO() {
        return this.OOq;
    }

    public int tV() {
        return this.OOq.optInt("pitaya_cache_size", 0);
    }

    public String Cc() {
        return this.lEW;
    }

    public void IlO(String str) {
        this.lEW = str;
    }

    public int vCE() {
        if (bWL()) {
            return this.Bc.ea();
        }
        MY my = this.vCE;
        if (my != null) {
            return my.ea();
        }
        return 0;
    }

    public boolean Bc() {
        return this.es;
    }

    public void MY(String str) {
        this.hp = str;
    }

    public int lEW() {
        return this.bWL;
    }

    public void MY(int i) {
        this.bWL = i;
    }

    public int DmF() {
        return this.ea;
    }

    public void EO(int i) {
        this.ea = i;
    }

    public void EO(String str) {
        this.zPa = str;
    }

    public long NV() {
        return this.f5186cl;
    }

    public void IlO(long j) {
        this.f5186cl = j;
    }

    public boolean EV() {
        return this.cL;
    }

    public void IlO(boolean z) {
        this.cL = z;
    }

    public long rp() {
        if (bWL()) {
            return this.Bc.Cc();
        }
        MY my = this.vCE;
        if (my != null) {
            return my.Cc();
        }
        return 0L;
    }

    public boolean hp() {
        if (bWL()) {
            return this.Bc.AXM();
        }
        MY my = this.vCE;
        if (my != null) {
            return my.AXM();
        }
        return true;
    }

    public void tV(String str) {
        this.MY = str;
    }

    public void tV(int i) {
        this.EO = i;
    }

    public boolean bWL() {
        MY my;
        if (this.AXM != 1 || (my = this.Bc) == null || TextUtils.isEmpty(my.EV())) {
            return false;
        }
        return com.bykv.vk.openvk.IlO.IlO.IlO.EO.vCE() == 2 ? Build.VERSION.SDK_INT >= 26 : this.xF == 1;
    }

    public float ea() {
        float f = this.IlO;
        if (f != -1.0f) {
            return f;
        }
        if (bWL()) {
            return this.Bc.lEW();
        }
        MY my = this.vCE;
        if (my != null) {
            return my.lEW();
        }
        return -1.0f;
    }

    public String zPa() {
        if (bWL()) {
            return this.Bc.EV();
        }
        MY my = this.vCE;
        if (my != null) {
            return my.EV();
        }
        return null;
    }

    public String cl() {
        if (bWL()) {
            return this.Bc.bWL();
        }
        MY my = this.vCE;
        if (my != null) {
            return my.bWL();
        }
        return null;
    }

    public int cL() {
        return this.xF;
    }

    public synchronized void IlO(String str, Object obj) {
        this.tV.put(str, obj);
    }

    public synchronized Object Cc(String str) {
        return this.tV.get(str);
    }

    public int es() {
        return this.oeT;
    }

    public void Cc(int i) {
        this.oeT = i;
    }

    public int xF() {
        return this.vAh;
    }

    public void vCE(int i) {
        this.vAh = i;
    }

    public int AXM() {
        return this.kBB;
    }

    public void Bc(int i) {
        this.kBB = i;
    }

    public int oeT() {
        return this.pP;
    }

    public void lEW(int i) {
        this.pP = i;
    }

    public MY vAh() {
        return this.vCE;
    }

    public MY kBB() {
        return this.Bc;
    }

    public void MY(boolean z) {
        this.DmF = z;
    }

    public boolean pP() {
        return this.DmF;
    }
}
