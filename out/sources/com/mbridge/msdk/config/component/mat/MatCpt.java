package com.mbridge.msdk.config.component.mat;

import com.mbridge.msdk.config.component.base.a;
import com.mbridge.msdk.config.component.common.express.d;
import com.mbridge.msdk.config.component.common.util.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class MatCpt extends a {
    ArrayList<Map<String, Object>> h;
    d i;

    @Override // com.mbridge.msdk.config.component.base.a
    protected void b(Map<String, Object> map) {
        super.b(map);
        this.f = "920001";
        Object obj = map.get(c.c("118"));
        if (obj instanceof List) {
            this.h = (ArrayList) obj;
        }
        this.i = new d();
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void d() {
        super.d();
        ArrayList<Map<String, Object>> arrayList = this.h;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Object objA = null;
        for (Map<String, Object> map : this.h) {
            String strValueOf = String.valueOf(map.get(c.c("142")));
            String strValueOf2 = String.valueOf(map.get(c.c("118")));
            String strValueOf3 = String.valueOf(map.get(c.c("143")));
            Object objA2 = this.i.a(strValueOf, this.d);
            boolean zEquals = false;
            if (objA2 instanceof Integer) {
                if (((Integer) objA2).intValue() == 1) {
                    zEquals = true;
                }
            } else if (objA2 instanceof String) {
                zEquals = String.valueOf(objA2).equals("1");
            }
            if (zEquals) {
                objA = this.i.a(strValueOf2, this.d);
                if (strValueOf3.equals("N")) {
                    break;
                }
            }
        }
        HashMap map2 = new HashMap();
        map2.put(c.c("data"), objA);
        a(a("920002", (Map<String, Object>) map2));
    }
}
