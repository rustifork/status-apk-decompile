package com.bytedance.adsdk.ugeno.tV.tV;

import android.content.Context;
import com.bytedance.adsdk.ugeno.tV.vCE;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class vCE extends IlO {
    private int EV;
    private int hp;
    private int rp;

    public vCE(Context context) {
        super(context);
        this.EV = -1;
        this.rp = -1;
        this.hp = -1;
    }

    @Override // com.bytedance.adsdk.ugeno.tV.tV.IlO
    public boolean IlO(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int iIlO = com.bytedance.adsdk.ugeno.Bc.EO.IlO(String.valueOf(objArr[0]), -1);
            int iIlO2 = com.bytedance.adsdk.ugeno.Bc.EO.IlO(String.valueOf(objArr[1]), -1);
            int iIlO3 = com.bytedance.adsdk.ugeno.Bc.EO.IlO(String.valueOf(objArr[2]), -1);
            if (this.Cc == null || this.Cc.isEmpty()) {
                HashMap map = new HashMap();
                map.put("fromIndex", Integer.valueOf(iIlO));
                map.put("toIndex", Integer.valueOf(iIlO2));
                map.put("type", Integer.valueOf(iIlO3));
                Iterator<vCE.IlO> it = this.EO.MY().iterator();
                while (it.hasNext()) {
                    it.next().MY(map);
                }
                this.IlO.IlO(this.MY, this.vCE, this.EO.MY());
            } else {
                this.EV = com.bytedance.adsdk.ugeno.Bc.EO.IlO(this.Cc.get("fromIndex"), -1);
                this.rp = com.bytedance.adsdk.ugeno.Bc.EO.IlO(this.Cc.get("toIndex"), -1);
                int iIlO4 = com.bytedance.adsdk.ugeno.Bc.EO.IlO(this.Cc.get("type"), -1);
                this.hp = iIlO4;
                if (iIlO == this.EV && iIlO2 == this.rp && iIlO3 == iIlO4) {
                    this.IlO.IlO(this.MY, this.vCE, this.EO.MY());
                }
            }
        }
        return false;
    }
}
