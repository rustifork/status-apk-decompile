package com.bytedance.sdk.openadsdk.core.EV;

import com.bytedance.sdk.openadsdk.core.EV.EO.IlO;
import com.bytedance.sdk.openadsdk.core.EV.MY.EO;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    protected List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> Bc;
    protected String Cc;
    protected IlO.EnumC0269IlO EO;
    protected int IlO;
    protected int MY;
    private String NV;
    protected String lEW;
    private oeT rp;
    protected IlO.MY tV;
    protected List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> vCE;
    private final AtomicBoolean EV = new AtomicBoolean(false);
    protected String DmF = "endcard_click";

    public EO(int i, int i2, IlO.EnumC0269IlO enumC0269IlO, IlO.MY my, String str, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list2, String str2) {
        this.vCE = new ArrayList();
        this.Bc = new ArrayList();
        this.IlO = i;
        this.MY = i2;
        this.EO = enumC0269IlO;
        this.tV = my;
        this.Cc = str;
        this.vCE = list;
        this.Bc = list2;
        this.lEW = str2;
    }

    public int MY() {
        return this.IlO;
    }

    public int EO() {
        return this.MY;
    }

    public void IlO(long j) {
        com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(this.vCE, null, j, this.NV, new EO.MY(this.DmF, this.rp));
    }

    public void MY(long j) {
        if (this.EV.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.core.EV.MY.EO.MY(this.Bc, null, j, this.NV);
        }
    }

    public static float IlO(int i, int i2, int i3, int i4, IlO.MY my, IlO.EnumC0269IlO enumC0269IlO) {
        if (i2 == 0 || i4 == 0) {
            return 0.0f;
        }
        float f = i;
        float f2 = i3;
        return IlO(my, enumC0269IlO) / ((Math.abs((f / i2) - (f2 / i4)) + Math.abs((f - f2) / f)) + 1.0f);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.EV.EO$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[IlO.MY.values().length];
            IlO = iArr;
            try {
                iArr[IlO.MY.STATIC_RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[IlO.MY.HTML_RESOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IlO[IlO.MY.IFRAME_RESOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static float IlO(IlO.MY my, IlO.EnumC0269IlO enumC0269IlO) {
        int i = AnonymousClass1.IlO[my.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return i != 3 ? 0.0f : 1.0f;
            }
            return 1.2f;
        }
        if (IlO.EnumC0269IlO.JAVASCRIPT.equals(enumC0269IlO)) {
            return 1.0f;
        }
        return IlO.EnumC0269IlO.IMAGE.equals(enumC0269IlO) ? 0.8f : 0.0f;
    }

    public String tV() {
        int i = AnonymousClass1.IlO[this.tV.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return this.Cc;
            }
            if (i != 3) {
                return null;
            }
            return "<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"" + this.IlO + "\" height=\"" + this.MY + "\" src=\"" + this.Cc + "\"></iframe>";
        }
        if (this.EO == IlO.EnumC0269IlO.IMAGE) {
            return "<html><head></head><body style=\"margin:0;padding:0\"><img src=\"" + this.Cc + "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>";
        }
        if (this.EO == IlO.EnumC0269IlO.JAVASCRIPT) {
            return "<script src=\"" + this.Cc + "\"></script>";
        }
        return null;
    }

    public String Cc() {
        if (this.tV == IlO.MY.STATIC_RESOURCE && this.EO == IlO.EnumC0269IlO.IMAGE) {
            return this.Cc;
        }
        return null;
    }

    public String vCE() {
        return this.Cc;
    }

    public void IlO(String str) {
        this.NV = str;
    }

    public static EO MY(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        String strOptString = jSONObject.optString("creativeType", IlO.EnumC0269IlO.NONE.toString());
        String strOptString2 = jSONObject.optString("resourceType", IlO.MY.HTML_RESOURCE.toString());
        String strOptString3 = jSONObject.optString("contentUrl");
        String strOptString4 = jSONObject.optString("clickThroughUri");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("clickTrackers");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("creativeViewTrackers");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            arrayList.add(new EO.IlO(jSONArrayOptJSONArray.optString(i)).IlO());
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
            arrayList2.add(new EO.IlO(jSONArrayOptJSONArray2.optString(i2)).IlO());
        }
        return new EO(iOptInt, iOptInt2, IlO.EnumC0269IlO.valueOf(strOptString), IlO.MY.valueOf(strOptString2), strOptString3, arrayList, arrayList2, strOptString4);
    }

    public JSONObject IlO() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", this.IlO);
        jSONObject.put("height", this.MY);
        jSONObject.put("creativeType", this.EO.toString());
        jSONObject.put("resourceType", this.tV.toString());
        jSONObject.put("contentUrl", this.Cc);
        jSONObject.put("clickThroughUri", this.lEW);
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(this.vCE));
        jSONObject.put("creativeViewTrackers", com.bytedance.sdk.openadsdk.core.EV.MY.EO.IlO(this.Bc));
        return jSONObject;
    }

    public void IlO(oeT oet) {
        this.rp = oet;
    }
}
