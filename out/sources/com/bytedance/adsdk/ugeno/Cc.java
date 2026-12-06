package com.bytedance.adsdk.ugeno;

import android.content.Context;
import com.bytedance.adsdk.ugeno.tV.NV;
import com.bytedance.adsdk.ugeno.tV.lEW;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class Cc {
    private static volatile Cc IlO;
    private com.bytedance.adsdk.ugeno.core.IlO.IlO Bc;
    private com.bytedance.adsdk.ugeno.EO.IlO Cc;
    private com.bytedance.adsdk.ugeno.core.EO EO;
    private List<com.bytedance.adsdk.ugeno.core.MY> MY;
    private IlO tV;
    private com.bytedance.adsdk.ugeno.core.MY.tV vCE;

    public static Cc IlO() {
        if (IlO == null) {
            synchronized (Cc.class) {
                if (IlO == null) {
                    IlO = new Cc();
                }
            }
        }
        return IlO;
    }

    private Cc() {
    }

    public void IlO(Context context, com.bytedance.adsdk.ugeno.core.EO eo, IlO ilO) {
        this.EO = eo;
        this.tV = ilO;
        vCE();
    }

    public IlO MY() {
        return this.tV;
    }

    private void vCE() {
        ArrayList arrayList = new ArrayList();
        this.MY = arrayList;
        com.bytedance.adsdk.ugeno.core.EO eo = this.EO;
        if (eo != null) {
            arrayList.addAll(eo.IlO());
        }
        com.bytedance.adsdk.ugeno.core.tV.IlO(this.MY);
    }

    public void IlO(com.bytedance.adsdk.ugeno.EO.IlO ilO) {
        this.Cc = ilO;
    }

    public com.bytedance.adsdk.ugeno.EO.IlO EO() {
        return this.Cc;
    }

    public void IlO(lEW lew) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.tV.IlO().IlO());
        if (lew != null) {
            arrayList.addAll(lew.IlO());
        }
        NV.IlO(arrayList);
    }

    public void IlO(com.bytedance.adsdk.ugeno.tV.EO eo) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.tV.Cc().IlO());
        if (eo != null) {
            arrayList.addAll(eo.IlO());
        }
        com.bytedance.adsdk.ugeno.tV.tV.IlO(arrayList);
    }

    public com.bytedance.adsdk.ugeno.core.MY.tV tV() {
        return this.vCE;
    }

    public com.bytedance.adsdk.ugeno.core.IlO.IlO Cc() {
        return this.Bc;
    }
}
