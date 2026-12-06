package com.bytedance.adsdk.ugeno.tV.tV;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class EV extends IlO {
    private Map<Integer, Boolean> EV;

    public EV(Context context) {
        super(context);
        this.EV = new HashMap();
    }

    @Override // com.bytedance.adsdk.ugeno.tV.tV.IlO
    public boolean IlO(Object... objArr) {
        int i = this.Cc != null ? Integer.parseInt(this.Cc.get("interval")) : -1;
        if (((Integer) objArr[0]).intValue() < i) {
            return true;
        }
        Boolean bool = this.EV.get(Integer.valueOf(i));
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        this.EV.put(Integer.valueOf(i), Boolean.TRUE);
        this.IlO.IlO(this.MY, this.vCE, this.EO.MY());
        return true;
    }
}
