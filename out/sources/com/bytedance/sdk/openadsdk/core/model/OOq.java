package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class OOq {
    private int Bc;
    private String Cc;
    private int DmF;
    private boolean EO;
    private int IlO;
    private int MY;
    private boolean NV;
    private int lEW;
    private int tV;
    private String vCE;

    public static int IlO(int i) {
        return i + 10;
    }

    private static int MY(int i) {
        return i == 1 ? 10 : 5;
    }

    public static boolean bWL(oeT oet) {
        return true;
    }

    public OOq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.EO = jSONObject.optBoolean("is_playable");
        this.tV = jSONObject.optInt("playable_type", 0);
        this.Cc = jSONObject.optString("playable_style");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("playable");
        if (jSONObjectOptJSONObject != null) {
            this.vCE = jSONObjectOptJSONObject.optString("playable_url", "");
            this.Bc = jSONObjectOptJSONObject.optInt("playable_orientation", 0);
            this.MY = jSONObjectOptJSONObject.optInt("new_style", 0);
            this.IlO = jSONObjectOptJSONObject.optInt("close_2_app", 0);
            int iMY = MY(this.tV);
            this.lEW = jSONObjectOptJSONObject.optInt("playable_webview_timeout", iMY);
            this.DmF = jSONObjectOptJSONObject.optInt("playable_js_timeout", iMY);
            this.NV = jSONObjectOptJSONObject.optInt("playable_backup_enable", 0) == 1;
        }
    }

    public static int IlO(oeT oet) {
        int i;
        OOq oOqOeT = oet.oeT();
        if (oOqOeT != null && (i = oOqOeT.IlO) >= 0 && i <= 100) {
            return i;
        }
        return 0;
    }

    public void IlO(JSONObject jSONObject) {
        try {
            jSONObject.put("is_playable", this.EO);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.oeT.EO("PlayableModel", e.getMessage());
        }
        if (!TextUtils.isEmpty(this.vCE)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("playable_url", this.vCE);
                jSONObject2.put("playable_orientation", this.Bc);
                jSONObject2.put("new_style", this.MY);
                jSONObject2.put("close_2_app", this.IlO);
                jSONObject2.put("playable_webview_timeout", this.lEW);
                jSONObject2.put("playable_js_timeout", this.DmF);
                jSONObject2.put("playable_backup_enable", this.NV ? 1 : 0);
                jSONObject.put("playable", jSONObject2);
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.oeT.EO("PlayableModel", e2.getMessage());
            }
        }
        try {
            jSONObject.put("playable_type", this.tV);
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.oeT.EO("PlayableModel", e3.getMessage());
        }
        try {
            jSONObject.put("playable_style", this.Cc);
        } catch (JSONException e4) {
            com.bytedance.sdk.component.utils.oeT.EO("PlayableModel", e4.getMessage());
        }
    }

    private static OOq kBB(oeT oet) {
        if (oet == null) {
            return null;
        }
        return oet.oeT();
    }

    public static boolean MY(oeT oet) {
        OOq oOqKBB = kBB(oet);
        return (oOqKBB == null || !oOqKBB.EO || TextUtils.isEmpty(hp(oet))) ? false : true;
    }

    public static boolean EO(oeT oet) {
        return MY(oet) && pP(oet) == 1;
    }

    public static boolean tV(oeT oet) {
        return EO(oet) && !DmF(oet);
    }

    public static boolean Cc(oeT oet) {
        OOq oOqKBB = kBB(oet);
        return oOqKBB != null && oet.nt() && oOqKBB.EO && !TextUtils.isEmpty(hp(oet));
    }

    public static boolean vCE(oeT oet) {
        return Cc(oet) && pP(oet) == 1;
    }

    public static boolean Bc(oeT oet) {
        OOq oOqKBB = kBB(oet);
        return (oOqKBB == null || oet.nt() || !oOqKBB.EO || TextUtils.isEmpty(hp(oet))) ? false : true;
    }

    public static boolean lEW(oeT oet) {
        OOq oOqOeT = oet.oeT();
        return oOqOeT != null && !oet.nt() && oOqOeT.EO && oOqOeT.MY == 1;
    }

    public static boolean DmF(oeT oet) {
        OOq oOqOeT = oet.oeT();
        return oOqOeT != null && oOqOeT.EO && oOqOeT.MY == 1;
    }

    public static boolean NV(oeT oet) {
        OOq oOqOeT = oet.oeT();
        return oOqOeT != null && oet.nt() && oOqOeT.EO && oOqOeT.MY == 1;
    }

    private static int pP(oeT oet) {
        OOq oOqKBB = kBB(oet);
        if (oOqKBB == null) {
            return 0;
        }
        return oOqKBB.tV;
    }

    public static String EV(oeT oet) {
        OOq oOqKBB = kBB(oet);
        if (oOqKBB == null) {
            return null;
        }
        return oOqKBB.Cc;
    }

    public static String rp(oeT oet) {
        OOq oOqKBB = kBB(oet);
        if (oOqKBB == null) {
            return null;
        }
        return oOqKBB.vCE;
    }

    public static String hp(oeT oet) {
        if (oet == null) {
            return null;
        }
        OOq oOqOeT = oet.oeT();
        if (oOqOeT != null && oOqOeT.EO) {
            String str = oOqOeT.vCE;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        if (oet.vAh() == 20) {
            return oet.pFe();
        }
        if (oet.fdM() != null) {
            return oet.fdM().rp();
        }
        return null;
    }

    public static boolean ea(oeT oet) {
        return ((oet == null || oet.fdM() == null) ? 0 : oet.fdM().xF()) != 1;
    }

    public static boolean zPa(oeT oet) {
        com.bykv.vk.openvk.IlO.IlO.IlO.EO.MY myFdM = oet.fdM();
        return myFdM != null && myFdM.xF() == 1;
    }

    public static int cl(oeT oet) {
        OOq oOqKBB = kBB(oet);
        if (oOqKBB == null) {
            return 0;
        }
        return oOqKBB.Bc;
    }

    public static boolean cL(oeT oet) {
        return Bc(oet) && pP(oet) == 1;
    }

    public static boolean es(oeT oet) {
        return Bc(oet) && pP(oet) == 0;
    }

    public int IlO() {
        return this.lEW;
    }

    public int MY() {
        return this.DmF;
    }

    public boolean EO() {
        return this.NV;
    }

    public static long xF(oeT oet) {
        return Math.max(AXM(oet), oeT(oet));
    }

    public static long AXM(oeT oet) {
        if (kBB(oet) == null) {
            return 5L;
        }
        return r2.IlO();
    }

    public static long oeT(oeT oet) {
        if (kBB(oet) == null) {
            return 5L;
        }
        return r2.MY();
    }

    public static boolean vAh(oeT oet) {
        OOq oOqKBB = kBB(oet);
        return oOqKBB != null && oOqKBB.EO();
    }
}
