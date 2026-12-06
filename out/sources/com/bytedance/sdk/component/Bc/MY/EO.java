package com.bytedance.sdk.component.Bc.MY;

import android.text.TextUtils;
import com.bytedance.sdk.component.MY.IlO.EV;
import com.bytedance.sdk.component.MY.IlO.rp;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public abstract class EO {
    String Cc;
    protected EV EO;
    int vCE;
    protected String tV = null;
    protected final Map<String, String> Bc = new HashMap();
    protected String lEW = null;
    protected boolean DmF = false;

    public void IlO(String str) {
        this.Cc = str;
    }

    public void IlO(int i) {
        this.vCE = i;
    }

    public EO(EV ev) {
        this.EO = ev;
        try {
            EO(UUID.randomUUID().toString());
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void MY(String str) {
        this.lEW = str;
    }

    public void MY(String str, String str2) {
        this.Bc.put(str, str2);
    }

    public void tV(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.Bc.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public void EO(String str) {
        this.tV = str;
    }

    public String EO() {
        return this.tV;
    }

    public void MY() {
        EV ev;
        if (this.tV == null || (ev = this.EO) == null) {
            return;
        }
        com.bytedance.sdk.component.MY.IlO.tV tVVarIlO = ev.IlO();
        synchronized (tVVarIlO) {
            for (com.bytedance.sdk.component.MY.IlO.MY my : tVVarIlO.EO()) {
                if (this.tV.equals(my.IlO().IlO())) {
                    my.EO();
                }
            }
            for (com.bytedance.sdk.component.MY.IlO.MY my2 : tVVarIlO.tV()) {
                if (this.tV.equals(my2.IlO().IlO())) {
                    my2.EO();
                }
            }
        }
    }

    protected void IlO(rp.IlO ilO) {
        if (ilO != null && this.Bc.size() > 0) {
            for (Map.Entry<String, String> entry : this.Bc.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    ilO.MY(key, value);
                }
            }
        }
    }

    public String tV() {
        return this.lEW;
    }
}
