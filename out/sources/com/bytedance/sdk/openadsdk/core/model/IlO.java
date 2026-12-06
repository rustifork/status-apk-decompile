package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private long Bc;
    private boolean Cc;
    private String EO;
    private int EV;
    private String IlO;
    private int MY;
    private String hp;
    private boolean lEW;
    private AXM rp;
    private C0287IlO tV;
    private List<oeT> vCE = new ArrayList();
    private JSONObject DmF = new JSONObject();
    private volatile boolean NV = false;

    public JSONObject IlO() {
        return this.DmF;
    }

    public void IlO(JSONObject jSONObject) {
        this.DmF = jSONObject;
    }

    public String MY() {
        oeT oetVCE = vCE();
        if (oetVCE != null) {
            return oetVCE.JAC();
        }
        return "";
    }

    public void IlO(String str) {
        this.IlO = str;
    }

    public int EO() {
        return this.MY;
    }

    public void IlO(int i) {
        this.MY = i;
    }

    public void MY(String str) {
        this.EO = str;
    }

    public List<oeT> tV() {
        return this.vCE;
    }

    public void IlO(oeT oet) {
        this.vCE.add(oet);
    }

    public void IlO(List<oeT> list) {
        this.vCE = list;
    }

    public void IlO(long j) {
        this.Bc = j;
    }

    public static Map<String, oeT> IlO(IlO ilO) {
        if (ilO == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (oeT oet : ilO.tV()) {
            if (!TextUtils.isEmpty(oet.tU())) {
                map.put(oet.tU(), oet);
            }
        }
        if (map.size() != 0) {
            return map;
        }
        return null;
    }

    public boolean Cc() {
        List<oeT> list = this.vCE;
        return list != null && list.size() > 0;
    }

    public oeT vCE() {
        if (this.vCE.size() > 0) {
            return this.vCE.get(0);
        }
        return null;
    }

    public boolean Bc() {
        if (DmF() != null && tV() != null && tV().size() > 1) {
            this.Cc = true;
        } else {
            this.Cc = false;
            IlO((C0287IlO) null);
        }
        return this.Cc;
    }

    public boolean lEW() {
        return this.lEW;
    }

    public void IlO(boolean z) {
        this.lEW = z;
    }

    public C0287IlO DmF() {
        return this.tV;
    }

    public void IlO(C0287IlO c0287IlO) {
        this.tV = c0287IlO;
        if (c0287IlO == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.IlO.MY.MY.IlO(oeT.IlO.IlO(c0287IlO, ""));
    }

    public AXM NV() {
        return this.rp;
    }

    public void IlO(AXM axm) {
        this.rp = axm;
    }

    public boolean EV() {
        return this.NV;
    }

    public void rp() {
        this.NV = false;
    }

    public void MY(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        IlO(C0287IlO.IlO(jSONObject.optJSONObject("tpl_info")));
    }

    public void MY(int i) {
        this.EV = i;
    }

    public boolean hp() {
        return this.EV == 1;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.IlO$IlO, reason: collision with other inner class name */
    public static class C0287IlO extends oeT.IlO {
        private int IlO;

        public void IlO(int i) {
            this.IlO = i;
        }

        public int IlO() {
            return this.IlO;
        }

        public JSONObject MY() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", vCE());
                jSONObject.put("md5", Bc());
                jSONObject.put("url", lEW());
                jSONObject.put("data", DmF());
                jSONObject.put("diff_data", NV());
                jSONObject.put("version", Cc());
                jSONObject.put("dynamic_creative", EV());
                jSONObject.put("count_down_time", IlO());
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }

        public static C0287IlO IlO(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0287IlO c0287IlO = new C0287IlO();
            c0287IlO.EO(jSONObject.optString("id"));
            c0287IlO.tV(jSONObject.optString("md5"));
            c0287IlO.Cc(jSONObject.optString("url"));
            c0287IlO.vCE(jSONObject.optString("data"));
            c0287IlO.Bc(jSONObject.optString("diff_data"));
            c0287IlO.MY(jSONObject.optString("version"));
            c0287IlO.lEW(jSONObject.optString("dynamic_creative"));
            c0287IlO.IlO(jSONObject.optInt("count_down_time"));
            if (IlO(c0287IlO)) {
                return c0287IlO;
            }
            return null;
        }

        private static boolean IlO(C0287IlO c0287IlO) {
            return (c0287IlO == null || TextUtils.isEmpty(c0287IlO.vCE()) || TextUtils.isEmpty(c0287IlO.lEW())) ? false : true;
        }
    }

    public JSONObject bWL() {
        try {
            JSONObject jSONObject = new JSONObject();
            C0287IlO c0287IlODmF = DmF();
            if (c0287IlODmF != null) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObjectMY = c0287IlODmF.MY();
                if (jSONObjectMY != null) {
                    jSONObject2.put("tpl_info", jSONObjectMY);
                    jSONObject.put("choose_ui_data", jSONObject2);
                }
            }
            AXM axmNV = NV();
            if (axmNV != null) {
                jSONObject.put("loop_config", axmNV.EV());
            }
            List<oeT> list = this.vCE;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.vCE.size(); i++) {
                    jSONArray.put(this.vCE.get(i).eDn());
                }
                jSONObject.put("creatives", jSONArray);
            }
            jSONObject.put("is_choose_ad_original", this.lEW);
            jSONObject.put("multi_ad_style", this.EV);
            jSONObject.put("request_id", this.IlO);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("AdInfo", "toJsonObj: ", th);
            return null;
        }
    }

    public static IlO EO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            IlO ilO = new IlO();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("choose_ui_data");
            if (jSONObjectOptJSONObject != null) {
                ilO.MY(jSONObjectOptJSONObject);
            }
            ilO.IlO(AXM.IlO(jSONObject.optJSONObject("loop_config")));
            ilO.MY(jSONObject.optInt("multi_ad_style", 0));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    oeT oetIlO = com.bytedance.sdk.openadsdk.core.MY.IlO(jSONArrayOptJSONArray.optJSONObject(i));
                    if (oetIlO != null) {
                        oetIlO.DmF(ilO.hp());
                        arrayList.add(oetIlO);
                    }
                }
                ilO.IlO(arrayList);
            }
            ilO.IlO(jSONObject.optBoolean("is_choose_ad_original", false));
            ilO.IlO(jSONObject.optString("request_id", ""));
            return ilO;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("AdInfo", "fromJson: ", th);
            return null;
        }
    }

    public void EO(String str) {
        this.hp = str;
    }

    public String ea() {
        return this.hp;
    }
}
