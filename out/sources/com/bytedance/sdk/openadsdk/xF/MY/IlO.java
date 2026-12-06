package com.bytedance.sdk.openadsdk.xF.MY;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private List<C0309IlO> EO;
    private String IlO;
    private List<C0309IlO> MY;

    public void IlO(String str) {
        this.IlO = str;
    }

    public void IlO(List<C0309IlO> list) {
        this.MY = list;
    }

    public void MY(List<C0309IlO> list) {
        this.EO = list;
    }

    public String IlO() {
        return this.IlO;
    }

    public List<C0309IlO> MY() {
        return this.MY;
    }

    public List<C0309IlO> EO() {
        return this.EO;
    }

    public static IlO MY(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            IlO ilO = new IlO();
            ilO.IlO(jSONObject.optString("version"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    C0309IlO c0309IlOIlO = C0309IlO.IlO(jSONArrayOptJSONArray.optJSONObject(i));
                    if (c0309IlOIlO != null) {
                        if (c0309IlOIlO.EO == 1) {
                            arrayList.add(c0309IlOIlO);
                        } else if (c0309IlOIlO.EO == 2 && arrayList2.size() < 10) {
                            arrayList2.add(c0309IlOIlO);
                        }
                    }
                }
            }
            ilO.IlO(arrayList);
            ilO.MY(arrayList2);
            return ilO;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.xF.MY.IlO$IlO, reason: collision with other inner class name */
    public static class C0309IlO {
        private int EO;
        private String IlO;
        private String MY;

        public static C0309IlO IlO(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0309IlO c0309IlO = new C0309IlO();
            c0309IlO.IlO = jSONObject.optString("url");
            c0309IlO.MY = jSONObject.optString("md5");
            c0309IlO.EO = jSONObject.optInt("type");
            return c0309IlO;
        }

        public String IlO() {
            return this.IlO;
        }

        public boolean equals(Object obj) {
            String str;
            if (obj instanceof C0309IlO) {
                String str2 = this.IlO;
                if (str2 != null) {
                    C0309IlO c0309IlO = (C0309IlO) obj;
                    if (str2.equals(c0309IlO.IlO) && (str = this.MY) != null && str.equals(c0309IlO.MY)) {
                        return true;
                    }
                }
                return false;
            }
            return super.equals(obj);
        }
    }
}
