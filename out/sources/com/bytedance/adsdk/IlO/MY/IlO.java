package com.bytedance.adsdk.IlO.MY;

import com.bytedance.adsdk.IlO.MY.EO.IlO.Bc;
import com.bytedance.adsdk.IlO.MY.EO.IlO.Cc;
import com.bytedance.adsdk.IlO.MY.EO.IlO.DmF;
import com.bytedance.adsdk.IlO.MY.EO.IlO.EO;
import com.bytedance.adsdk.IlO.MY.EO.IlO.MY;
import com.bytedance.adsdk.IlO.MY.EO.IlO.NV;
import com.bytedance.adsdk.IlO.MY.EO.IlO.lEW;
import com.bytedance.adsdk.IlO.MY.EO.IlO.tV;
import com.bytedance.adsdk.IlO.MY.EO.IlO.vCE;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private static final com.bytedance.adsdk.IlO.MY.EO.IlO IlO;
    private String Cc;
    private com.bytedance.adsdk.IlO.MY.MY.IlO EO;
    private final com.bytedance.adsdk.IlO.MY.EO.IlO MY;
    private Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> tV = new LinkedList();

    static {
        int i = 8;
        vCE[] vceArr = {new NV(), new tV(), new DmF(), new MY(), new Cc(), new com.bytedance.adsdk.IlO.MY.EO.IlO.IlO(), new Bc(), new EO(), new lEW()};
        final com.bytedance.adsdk.IlO.MY.EO.IlO ilO = new com.bytedance.adsdk.IlO.MY.EO.IlO() { // from class: com.bytedance.adsdk.IlO.MY.IlO.1
            @Override // com.bytedance.adsdk.IlO.MY.EO.IlO
            public int IlO(String str, int i2, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque) {
                return i2;
            }
        };
        while (i >= 0) {
            final vCE vce = vceArr[i];
            i--;
            ilO = new com.bytedance.adsdk.IlO.MY.EO.IlO() { // from class: com.bytedance.adsdk.IlO.MY.IlO.2
                @Override // com.bytedance.adsdk.IlO.MY.EO.IlO
                public int IlO(String str, int i2, Deque<com.bytedance.adsdk.IlO.MY.MY.IlO> deque) {
                    return vce.IlO(str, i2, deque, ilO);
                }
            };
        }
        IlO = ilO;
    }

    private IlO(String str, com.bytedance.adsdk.IlO.MY.EO.IlO ilO) {
        this.MY = ilO;
        this.Cc = str;
        try {
            IlO();
        } catch (Exception e) {
            throw new com.bytedance.adsdk.IlO.IlO.MY(str, e);
        }
    }

    public static IlO IlO(String str) {
        return new IlO(str, IlO);
    }

    private void IlO() {
        int length = this.Cc.length();
        int i = 0;
        while (i < length) {
            int iIlO = this.MY.IlO(this.Cc, i, this.tV);
            if (iIlO == i) {
                throw new IllegalArgumentException("Unrecognized expression, unrecognized characters encountered during parsing:" + this.Cc.substring(0, i));
            }
            i = iIlO;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            com.bytedance.adsdk.IlO.MY.MY.IlO ilOPollFirst = this.tV.pollFirst();
            if (ilOPollFirst != null) {
                arrayList.add(0, ilOPollFirst);
            } else {
                this.EO = com.bytedance.adsdk.IlO.MY.Cc.MY.IlO(arrayList, this.Cc, i);
                this.tV = null;
                return;
            }
        }
    }

    public <T> T IlO(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("default_key", jSONObject);
        return (T) IlO(map);
    }

    public <T> T IlO(Map<String, JSONObject> map) {
        return (T) this.EO.IlO(map);
    }
}
