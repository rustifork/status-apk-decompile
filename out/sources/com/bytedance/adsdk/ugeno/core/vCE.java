package com.bytedance.adsdk.ugeno.core;

import android.text.TextUtils;
import com.facebook.appevents.codeless.internal.Constants;
import com.facebook.react.uimanager.ViewProps;
import io.bidmachine.iab.vast.tags.VastTagName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class vCE {
    private boolean Bc;
    private String Cc;
    private String EO;
    private JSONObject IlO;
    private JSONObject MY;
    private JSONObject tV;
    private JSONObject vCE;

    public vCE(JSONObject jSONObject, JSONObject jSONObject2) {
        this(jSONObject, jSONObject2, null);
    }

    public vCE(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null) {
            if (jSONObject.has("body")) {
                this.IlO = jSONObject.optJSONObject("body");
            } else {
                this.IlO = jSONObject.optJSONObject("main_template");
            }
            this.MY = jSONObject.optJSONObject("sub_templates");
            if (jSONObject.has("meta")) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("meta");
            } else {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("template_info");
            }
            if (jSONObjectOptJSONObject != null) {
                if (jSONObject.has("body")) {
                    this.Bc = true;
                    String strOptString = jSONObjectOptJSONObject.optString("version");
                    this.EO = strOptString;
                    if (TextUtils.isEmpty(strOptString)) {
                        this.EO = "3.0";
                    }
                } else {
                    this.EO = jSONObjectOptJSONObject.optString("sdk_version");
                }
                if (jSONObjectOptJSONObject.has("adType")) {
                    this.Cc = jSONObjectOptJSONObject.optString("adType");
                }
            } else if (jSONObject.has("body")) {
                this.EO = "3.0";
                this.Bc = true;
            }
            this.tV = jSONObject2;
            this.vCE = jSONObject3;
        }
    }

    public IlO IlO() {
        return Cc();
    }

    private IlO Cc() {
        if (!tV()) {
            return IlO(this.IlO, (IlO) null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ViewProps.FLEX_DIRECTION, "row");
            jSONObject.put(ViewProps.JUSTIFY_CONTENT, "flex_start");
            jSONObject.put(ViewProps.ALIGN_ITEMS, "flex_start");
            jSONObject.put("clickable", false);
            jSONObject.put("width", "match_parent");
            jSONObject.put("height", "wrap_content");
            String strOptString = this.tV.optString("xSize");
            if (!TextUtils.isEmpty(strOptString)) {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                if (jSONObject2.optInt("width") > 0) {
                    jSONObject.put("width", jSONObject2.optInt("width"));
                }
                if (jSONObject2.optInt("height") > 0) {
                    jSONObject.put("height", jSONObject2.optInt("height"));
                }
            }
        } catch (JSONException unused) {
        }
        IlO ilO = new IlO();
        ilO.MY = "View";
        ilO.IlO = "virtualNode";
        ilO.EO = jSONObject;
        ilO.vCE = null;
        ilO.Bc = this.EO;
        ilO.lEW = this.Cc;
        ilO.IlO(IlO(this.IlO, ilO));
        return ilO;
    }

    public String MY() {
        return this.EO;
    }

    public List<IlO> EO() {
        if (this.MY == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = this.MY.keys();
        while (itKeys.hasNext()) {
            IlO IlO2 = IlO(this.MY.optJSONObject(itKeys.next()), (IlO) null);
            if (IlO2 != null) {
                arrayList.add(IlO2);
            }
        }
        return arrayList;
    }

    private IlO IlO(JSONObject jSONObject, IlO ilO) {
        String strOptString;
        String strOptString2;
        IlO IlO2;
        if (jSONObject == null) {
            return null;
        }
        if (jSONObject.has("type")) {
            strOptString = jSONObject.optString("type");
        } else {
            strOptString = jSONObject.optString("name");
        }
        String strOptString3 = jSONObject.optString("id");
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.equals(next, "children")) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException unused) {
                }
            }
        }
        IlO ilO2 = new IlO();
        ilO2.IlO = strOptString3;
        if (!this.Bc || !TextUtils.equals(VastTagName.VIDEO, strOptString)) {
            ilO2.MY = strOptString;
        } else {
            ilO2.MY = strOptString + "V3";
        }
        ilO2.EO = jSONObject2;
        ilO2.vCE = ilO;
        ilO2.Bc = this.EO;
        ilO2.lEW = this.Cc;
        if (jSONObject2.has("i18n")) {
            ilO2.tV = jSONObject2.optJSONObject("i18n");
        }
        if (TextUtils.equals(strOptString, "CustomComponent")) {
            IlO(jSONObject, ilO2.EO);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int i = 0;
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObject.has("type")) {
                    strOptString2 = jSONObject.optString("type");
                } else {
                    strOptString2 = jSONObject.optString("name");
                }
                String strIlO = com.bytedance.adsdk.ugeno.EO.MY.IlO(jSONObjectOptJSONObject.optString("id"), this.tV);
                if (TextUtils.equals(strOptString2, "Template")) {
                    JSONObject jSONObject3 = this.MY;
                    if (jSONObject3 != null) {
                        jSONObjectOptJSONObject = jSONObject3.optJSONObject(strIlO);
                        IlO2 = IlO(jSONObjectOptJSONObject, ilO2);
                    } else {
                        IlO2 = null;
                    }
                } else {
                    IlO2 = IlO(jSONObjectOptJSONObject, ilO2);
                }
                if (IlO2 != null) {
                    IlO2.MY(MY(IlO2));
                    IlO2.IlO(IlO(IlO2));
                }
                if (EO(IlO2)) {
                    i++;
                    ilO2.MY(IlO2);
                } else if (IlO2 != null) {
                    ilO2.IlO(i2 - i, IlO2);
                }
            }
        }
        return ilO2;
    }

    public boolean IlO(IlO ilO) {
        JSONObject jSONObjectTV;
        if (ilO == null || (jSONObjectTV = ilO.tV()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectTV.optString("width"), "match_parent");
    }

    public boolean MY(IlO ilO) {
        JSONObject jSONObjectTV;
        if (ilO == null || (jSONObjectTV = ilO.tV()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectTV.optString("height"), "match_parent");
    }

    public boolean EO(IlO ilO) {
        JSONObject jSONObjectTV;
        if (ilO == null || (jSONObjectTV = ilO.tV()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectTV.optString(ViewProps.POSITION), Constants.PATH_TYPE_ABSOLUTE);
    }

    public boolean tV() {
        return this.Bc;
    }

    private void IlO(JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.vCE == null || jSONObject2 == null) {
            return;
        }
        try {
            String strOptString = this.vCE.optString(jSONObject2.optString("targetId"));
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject(strOptString);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("targetProps");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObjectOptJSONObject.opt(next);
                    if (TextUtils.equals(next, "events") && jSONObject3.has("events")) {
                        if (objOpt instanceof JSONArray) {
                            com.bytedance.adsdk.ugeno.Bc.MY.IlO(jSONObject3.optJSONArray("events"), (JSONArray) objOpt);
                        }
                    } else {
                        jSONObject3.put(next, objOpt);
                    }
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                jSONArrayOptJSONArray.put(jSONObject3);
                if (jSONObject.has("children")) {
                    return;
                }
                jSONObject.put("children", jSONArrayOptJSONArray);
            }
        } catch (JSONException unused) {
        }
    }

    public static boolean tV(IlO ilO) {
        return (ilO == null || ilO.EO == null) ? false : true;
    }

    public static class IlO {
        private String Bc;
        private LinkedList<IlO> Cc;
        private boolean DmF;
        private JSONObject EO;
        private String IlO;
        private String MY;
        private boolean NV;
        private String lEW;
        private JSONObject tV;
        private IlO vCE;

        public String IlO() {
            return this.IlO;
        }

        public String MY() {
            return this.Bc;
        }

        public String EO() {
            return this.MY;
        }

        public void IlO(String str) {
            this.MY = str;
        }

        public void IlO(boolean z) {
            this.DmF = z;
        }

        public void MY(boolean z) {
            this.NV = z;
        }

        public JSONObject tV() {
            return this.EO;
        }

        public List<IlO> Cc() {
            return this.Cc;
        }

        public void IlO(IlO ilO) {
            if (this.Cc == null) {
                this.Cc = new LinkedList<>();
            }
            this.Cc.add(ilO);
        }

        public void MY(IlO ilO) {
            if (this.Cc == null) {
                this.Cc = new LinkedList<>();
            }
            this.Cc.addLast(ilO);
        }

        public void IlO(int i, IlO ilO) {
            if (this.Cc == null) {
                this.Cc = new LinkedList<>();
            }
            this.Cc.add(i, ilO);
        }

        public JSONObject vCE() {
            return this.tV;
        }

        public String toString() {
            return "UGNode{id='" + this.IlO + "', name='" + this.MY + "'}";
        }
    }
}
