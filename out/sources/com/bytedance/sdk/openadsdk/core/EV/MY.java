package com.bytedance.sdk.openadsdk.core.EV;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.openadsdk.core.EV.EO.IlO;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends EO {
    private long EV;
    private long NV;

    public MY(int i, int i2, long j, long j2, IlO.EnumC0269IlO enumC0269IlO, IlO.MY my, String str, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list2, String str2) {
        super(i, i2, enumC0269IlO, my, str, list, list2, str2);
        this.NV = j;
        this.EV = j2;
        this.DmF = "icon_click";
    }

    @Override // com.bytedance.sdk.openadsdk.core.EV.EO
    public JSONObject IlO() throws JSONException {
        JSONObject jSONObjectIlO = super.IlO();
        if (jSONObjectIlO != null) {
            jSONObjectIlO.put("offset", this.NV);
            jSONObjectIlO.put(TypedValues.TransitionType.S_DURATION, this.EV);
        }
        return jSONObjectIlO;
    }

    public static MY IlO(JSONObject jSONObject) {
        EO eoMY = EO.MY(jSONObject);
        if (eoMY == null) {
            return null;
        }
        return new MY(eoMY.IlO, eoMY.MY, jSONObject.optLong("offset", -1L), jSONObject.optLong(TypedValues.TransitionType.S_DURATION, -1L), eoMY.EO, eoMY.tV, eoMY.Cc, eoMY.vCE, eoMY.Bc, eoMY.lEW);
    }
}
