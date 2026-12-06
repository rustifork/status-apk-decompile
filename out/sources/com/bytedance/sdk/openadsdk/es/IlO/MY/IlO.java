package com.bytedance.sdk.openadsdk.es.IlO.MY;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.openadsdk.core.settings.hp;
import com.bytedance.sdk.openadsdk.multipro.tV.tV;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.mmj;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private static volatile IlO Cc;
    private Boolean IlO = null;
    private AtomicLong MY = new AtomicLong(0);
    private int EO = 0;
    private String tV = "";

    public static IlO IlO() {
        if (Cc == null) {
            synchronized (IlO.class) {
                if (Cc == null) {
                    IlO ilO = new IlO();
                    Cc = ilO;
                    ilO.EO();
                }
            }
        }
        return Cc;
    }

    private IlO() {
    }

    public String MY() {
        if (EO()) {
            return this.tV;
        }
        return "";
    }

    public void IlO(String str) {
        this.tV = str;
    }

    public void IlO(boolean z) {
        if (this.EO == 1 || !TextUtils.isEmpty(MY())) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (z || this.MY.get() <= jElapsedRealtime) {
            this.MY.set(jElapsedRealtime + 300000);
            mmj.IlO((lEW) new DeviceUtils.EO());
        }
    }

    public void IlO(int i) {
        this.EO = i;
    }

    public boolean EO() {
        Boolean bool = this.IlO;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zOOq = false;
        int iIlO = tV.IlO("pag_allow", "gaid", 0);
        if (iIlO == 0) {
            zOOq = hp.aP().OOq("gaid");
        } else if (iIlO == 2) {
            zOOq = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOOq);
        this.IlO = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public void MY(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                this.IlO = null;
                tV.IlO("pag_allows", "gaid", (Integer) 0);
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (jSONArray.getString(i).equals("gaid")) {
                    tV.IlO("pag_allows", "gaid", (Integer) 2);
                    this.IlO = Boolean.TRUE;
                    return;
                }
            }
            this.IlO = Boolean.FALSE;
            tV.IlO("pag_allows", "gaid", (Integer) 1);
        } catch (Throwable unused) {
        }
    }

    public void IlO(JSONObject jSONObject) {
        if (!EO() || jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("gaid", this.tV);
        } catch (JSONException unused) {
        }
    }
}
