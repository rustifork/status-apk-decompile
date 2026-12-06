package com.bytedance.sdk.openadsdk.tV.Cc.MY;

import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.EO;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO<T extends EO> {
    private boolean Cc = false;
    private JSONObject EO;
    private oeT IlO;
    private String MY;
    private T tV;

    public IlO(oeT oet, String str, JSONObject jSONObject, T t) {
        this.IlO = oet;
        this.MY = str;
        this.EO = jSONObject;
        this.tV = t;
    }

    public oeT IlO() {
        return this.IlO;
    }

    public String MY() {
        return this.MY;
    }

    public JSONObject EO() {
        if (this.EO == null) {
            this.EO = new JSONObject();
        }
        return this.EO;
    }

    public T tV() {
        return this.tV;
    }

    public boolean Cc() {
        return this.Cc;
    }

    public void IlO(boolean z) {
        this.Cc = z;
    }
}
