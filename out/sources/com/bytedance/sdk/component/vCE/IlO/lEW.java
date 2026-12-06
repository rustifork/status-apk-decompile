package com.bytedance.sdk.component.vCE.IlO;

import android.content.Context;
import androidx.compose.material3.internal.CalendarModelKt;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class lEW {
    private static volatile com.bytedance.sdk.component.vCE.IlO.Cc.IlO NV;
    private static lEW hp;
    private volatile com.bytedance.sdk.component.vCE.IlO.IlO.Cc Bc;
    private volatile com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO Cc;
    private volatile Cc DmF;
    private volatile com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO EO;
    private volatile com.bytedance.sdk.component.vCE.IlO.MY.EO EV;
    private volatile Context IlO;
    private volatile com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO MY;
    private final AtomicBoolean bWL = new AtomicBoolean(false);
    private long ea;
    private volatile boolean lEW;
    private volatile Map<Integer, com.bytedance.sdk.component.vCE.IlO.MY.EO> rp;
    private volatile com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO tV;
    private volatile com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO vCE;

    public boolean IlO() {
        return this.bWL.get();
    }

    public void IlO(boolean z) {
        this.bWL.set(z);
    }

    public boolean MY() {
        return this.lEW;
    }

    public void MY(boolean z) {
        this.lEW = z;
    }

    public Map<Integer, com.bytedance.sdk.component.vCE.IlO.MY.EO> EO() {
        return this.rp;
    }

    public com.bytedance.sdk.component.vCE.IlO.IlO.Cc tV() {
        return this.Bc;
    }

    public static com.bytedance.sdk.component.vCE.IlO.Cc.IlO Cc() {
        if (NV == null) {
            synchronized (lEW.class) {
                if (NV == null) {
                    NV = new com.bytedance.sdk.component.vCE.IlO.Cc.MY();
                }
            }
        }
        return NV;
    }

    public void IlO(com.bytedance.sdk.component.vCE.IlO.IlO.Cc cc) {
        this.Bc = cc;
    }

    public Context vCE() {
        return this.IlO;
    }

    public void IlO(Context context) {
        this.IlO = context;
    }

    private lEW() {
    }

    public static synchronized lEW Bc() {
        if (hp == null) {
            hp = new lEW();
        }
        return hp;
    }

    public void IlO(com.bytedance.sdk.component.vCE.IlO.MY.EO eo) {
        this.EV = eo;
    }

    public com.bytedance.sdk.component.vCE.IlO.MY.EO lEW() {
        return this.EV;
    }

    public void DmF() {
        com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.MY();
    }

    public com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO NV() {
        return this.vCE;
    }

    public void IlO(com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO) {
        this.vCE = ilO;
    }

    public void EV() {
        com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.EO();
    }

    public void IlO(com.bytedance.sdk.component.vCE.IlO.tV.IlO ilO) {
        if (ilO == null) {
            return;
        }
        ilO.IlO(System.currentTimeMillis());
        com.bytedance.sdk.component.vCE.IlO.MY.tV.IlO.IlO(ilO, ilO.tV());
    }

    public void IlO(String str, boolean z) {
        com.bytedance.sdk.component.vCE.IlO.vCE.IlO.IlO().IlO(str, z);
    }

    public void IlO(String str, List<String> list, boolean z, Map<String, String> map, int i, String str2) {
        com.bytedance.sdk.component.vCE.IlO.vCE.IlO.IlO().IlO(str, list, z, map, i, str2);
    }

    public void MY(com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO) {
        this.MY = ilO;
    }

    public com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO rp() {
        return this.MY;
    }

    public void EO(com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO) {
        this.EO = ilO;
    }

    public com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO hp() {
        return this.EO;
    }

    public void tV(com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO) {
        this.tV = ilO;
    }

    public com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO bWL() {
        return this.tV;
    }

    public com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ea() {
        return this.Cc;
    }

    public void Cc(com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO) {
        this.Cc = ilO;
    }

    public void IlO(Cc cc) {
        this.DmF = cc;
    }

    public Cc zPa() {
        return this.DmF;
    }

    public void IlO(long j) {
        this.ea = j;
    }

    public long cl() {
        return this.ea * CalendarModelKt.MillisecondsIn24Hours;
    }
}
