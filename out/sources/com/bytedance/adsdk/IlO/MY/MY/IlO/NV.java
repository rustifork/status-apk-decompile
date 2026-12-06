package com.bytedance.adsdk.IlO.MY.MY.IlO;

import com.amazon.a.a.o.b.f;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class NV implements com.bytedance.adsdk.IlO.MY.MY.IlO {
    private com.bytedance.adsdk.IlO.MY.IlO.IlO EO;
    private com.bytedance.adsdk.IlO.MY.MY.IlO[] IlO;
    private String MY;

    public NV(String str) {
        this.MY = str;
    }

    public void IlO(com.bytedance.adsdk.IlO.MY.MY.IlO[] ilOArr) {
        this.IlO = ilOArr;
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public Object IlO(Map<String, JSONObject> map) {
        com.bytedance.adsdk.IlO.MY.IlO.IlO ilO = new com.bytedance.adsdk.IlO.MY.IlO.IlO();
        this.EO = ilO;
        ilO.IlO(this.MY);
        Object[] objArr = new Object[this.IlO.length];
        int i = 0;
        while (true) {
            com.bytedance.adsdk.IlO.MY.MY.IlO[] ilOArr = this.IlO;
            if (i < ilOArr.length) {
                com.bytedance.adsdk.IlO.MY.MY.IlO ilO2 = ilOArr[i];
                if (ilO2 != null) {
                    objArr[i] = ilO2.IlO(map);
                }
                i++;
            } else {
                this.EO.IlO(objArr);
                return com.bytedance.adsdk.IlO.DmF.IlO(this.MY).IlO(map.get("default_key"), objArr);
            }
        }
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public com.bytedance.adsdk.IlO.MY.tV.Cc IlO() {
        return com.bytedance.adsdk.IlO.MY.tV.MY.METHOD;
    }

    @Override // com.bytedance.adsdk.IlO.MY.MY.IlO
    public String MY() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.MY).append("(");
        com.bytedance.adsdk.IlO.MY.MY.IlO[] ilOArr = this.IlO;
        if (ilOArr != null && ilOArr.length > 0) {
            int i = 0;
            while (true) {
                com.bytedance.adsdk.IlO.MY.MY.IlO[] ilOArr2 = this.IlO;
                if (i >= ilOArr2.length) {
                    break;
                }
                sb.append(ilOArr2[i].MY()).append(f.f4369a);
                i++;
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
