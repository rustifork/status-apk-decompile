package com.bytedance.sdk.openadsdk.core.EV.MY;

import com.bytedance.sdk.openadsdk.core.EV.MY.EO;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends EO implements Comparable<MY> {
    private final float IlO;

    private MY(float f, String str, EO.EnumC0270EO enumC0270EO, Boolean bool) {
        super(str, enumC0270EO, bool);
        this.IlO = f;
    }

    public boolean IlO(float f) {
        return this.IlO <= f && !Cc();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public int compareTo(MY my) {
        if (my == null) {
            return 1;
        }
        float f = this.IlO;
        float f2 = my.IlO;
        if (f > f2) {
            return 1;
        }
        return f < f2 ? -1 : 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.EV.MY.EO
    public void k_() {
        super.k_();
    }

    public static class IlO {
        private final String IlO;
        private final float MY;
        private EO.EnumC0270EO EO = EO.EnumC0270EO.TRACKING_URL;
        private boolean tV = false;

        public IlO(String str, float f) {
            this.IlO = str;
            this.MY = f;
        }

        public MY IlO() {
            return new MY(this.MY, this.IlO, this.EO, Boolean.valueOf(this.tV));
        }
    }

    public JSONObject MY() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", EO());
        jSONObject.put("trackingFraction", this.IlO);
        return jSONObject;
    }
}
