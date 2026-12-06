package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private long Cc;
    private List<C0218IlO> EO;
    private String IlO;
    private float MY;
    private long tV;
    private String vCE;

    public String IlO() {
        return this.IlO;
    }

    public void IlO(String str) {
        this.IlO = str;
    }

    public void IlO(float f) {
        this.MY = f;
    }

    public float MY() {
        return this.MY;
    }

    public List<C0218IlO> EO() {
        return this.EO;
    }

    public void IlO(List<C0218IlO> list) {
        this.EO = list;
    }

    public long tV() {
        return this.tV;
    }

    public void IlO(long j) {
        this.tV = j;
    }

    public long Cc() {
        return this.Cc;
    }

    public void MY(long j) {
        this.Cc = j;
    }

    public String vCE() {
        return this.vCE;
    }

    public void MY(String str) {
        this.vCE = str;
    }

    public static IlO IlO(String str, com.bytedance.adsdk.ugeno.MY.EO eo) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return IlO(new JSONObject(str), eo);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static IlO IlO(JSONObject jSONObject, com.bytedance.adsdk.ugeno.MY.EO eo) {
        return IlO(jSONObject, null, eo);
    }

    public static IlO IlO(JSONObject jSONObject, JSONObject jSONObject2, com.bytedance.adsdk.ugeno.MY.EO eo) {
        if (jSONObject == null) {
            return null;
        }
        IlO ilO = new IlO();
        ilO.IlO(jSONObject.optString("ordering"));
        String strOptString = jSONObject.optString("loop");
        if (TextUtils.equals("infinite", strOptString)) {
            ilO.IlO(-1.0f);
        } else {
            try {
                ilO.IlO(Float.parseFloat(strOptString));
            } catch (NumberFormatException unused) {
                ilO.IlO(0.0f);
            }
        }
        ilO.IlO(jSONObject.optLong(TypedValues.TransitionType.S_DURATION, 0L));
        ilO.MY(com.bytedance.adsdk.ugeno.Bc.EO.IlO(com.bytedance.adsdk.ugeno.EO.MY.IlO(jSONObject.optString("startDelay"), eo.rp()), 0L));
        ilO.MY(jSONObject.optString("loopMode"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("animators");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObject2 != null) {
                    com.bytedance.adsdk.ugeno.Bc.MY.IlO(jSONObject2, jSONObjectOptJSONObject);
                }
                arrayList.add(C0218IlO.IlO(jSONObjectOptJSONObject, eo));
            }
            ilO.IlO(arrayList);
        }
        return ilO;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.IlO$IlO, reason: collision with other inner class name */
    public static class C0218IlO {
        private float Bc;
        private String Cc;
        private String DmF;
        private String EO;
        private long IlO;
        private float MY;
        private String NV;
        private float[] lEW;
        private long tV;
        private float vCE;

        public long IlO() {
            return this.IlO;
        }

        public void IlO(long j) {
            this.IlO = j;
        }

        public float MY() {
            return this.MY;
        }

        public void IlO(float f) {
            this.MY = f;
        }

        public String EO() {
            return this.EO;
        }

        public void IlO(String str) {
            this.EO = str;
        }

        public long tV() {
            return this.tV;
        }

        public void MY(long j) {
            this.tV = j;
        }

        public String Cc() {
            return this.Cc;
        }

        public void MY(String str) {
            this.Cc = str;
        }

        public float vCE() {
            return this.vCE;
        }

        public void MY(float f) {
            this.vCE = f;
        }

        public float Bc() {
            return this.Bc;
        }

        public void EO(float f) {
            this.Bc = f;
        }

        public float[] lEW() {
            return this.lEW;
        }

        public void IlO(float[] fArr) {
            this.lEW = fArr;
        }

        public String DmF() {
            return this.DmF;
        }

        public String NV() {
            return this.NV;
        }

        public void EO(String str) {
            this.NV = str;
        }

        public void tV(String str) {
            this.DmF = str;
        }

        public static C0218IlO IlO(JSONObject jSONObject, com.bytedance.adsdk.ugeno.MY.EO eo) {
            if (jSONObject == null) {
                return null;
            }
            C0218IlO c0218IlO = new C0218IlO();
            c0218IlO.IlO(jSONObject.optLong(TypedValues.TransitionType.S_DURATION));
            String strOptString = jSONObject.optString("loop");
            if (TextUtils.equals("infinite", strOptString)) {
                c0218IlO.IlO(-1.0f);
            } else {
                try {
                    c0218IlO.IlO(Float.parseFloat(strOptString));
                } catch (NumberFormatException unused) {
                    c0218IlO.IlO(0.0f);
                }
            }
            c0218IlO.IlO(jSONObject.optString("loopMode"));
            c0218IlO.MY(jSONObject.optString("type"));
            if (TextUtils.equals(c0218IlO.Cc(), "ripple")) {
                c0218IlO.EO(jSONObject.optString("rippleColor"));
            }
            View viewEV = eo.EV();
            Context context = viewEV != null ? viewEV.getContext() : null;
            if (TextUtils.equals(c0218IlO.Cc(), "backgroundColor")) {
                String strIlO = com.bytedance.adsdk.ugeno.EO.MY.IlO(jSONObject.optString("valueTo"), eo.rp());
                int iIlO = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(jSONObject.optString("valueFrom"));
                int iIlO2 = com.bytedance.adsdk.ugeno.Bc.IlO.IlO(strIlO);
                c0218IlO.MY(iIlO);
                c0218IlO.EO(iIlO2);
            } else if ((TextUtils.equals(c0218IlO.Cc(), ViewProps.TRANSLATE_X) || TextUtils.equals(c0218IlO.Cc(), ViewProps.TRANSLATE_Y)) && context != null) {
                try {
                    float fIlO = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(context, (float) jSONObject.optDouble("valueFrom"));
                    float fIlO2 = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(context, (float) jSONObject.optDouble("valueTo"));
                    c0218IlO.MY(fIlO);
                    c0218IlO.EO(fIlO2);
                } catch (Exception unused2) {
                    Log.e("animation", "animation ");
                }
            } else {
                c0218IlO.MY((float) jSONObject.optDouble("valueFrom"));
                c0218IlO.EO((float) jSONObject.optDouble("valueTo"));
            }
            c0218IlO.tV(jSONObject.optString("interpolator"));
            String strIlO2 = com.bytedance.adsdk.ugeno.EO.MY.IlO(jSONObject.optString("startDelay"), eo.rp());
            Log.d("TAG", "createAnimationModel: ");
            c0218IlO.MY(com.bytedance.adsdk.ugeno.Bc.EO.IlO(strIlO2, 0L));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("values");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                float[] fArr = new float[jSONArrayOptJSONArray.length()];
                int i = 0;
                if ((TextUtils.equals(c0218IlO.Cc(), ViewProps.TRANSLATE_X) || TextUtils.equals(c0218IlO.Cc(), ViewProps.TRANSLATE_Y)) && context != null) {
                    while (i < jSONArrayOptJSONArray.length()) {
                        fArr[i] = com.bytedance.adsdk.ugeno.Bc.lEW.IlO(context, (float) IlO.IlO(jSONArrayOptJSONArray.optString(i), eo.rp()));
                        i++;
                    }
                } else {
                    while (i < jSONArrayOptJSONArray.length()) {
                        fArr[i] = (float) IlO.IlO(jSONArrayOptJSONArray.optString(i), eo.rp());
                        i++;
                    }
                }
                c0218IlO.IlO(fArr);
            }
            return c0218IlO;
        }
    }

    public static double IlO(Object obj, JSONObject jSONObject) {
        if (obj instanceof String) {
            return com.bytedance.adsdk.ugeno.Bc.EO.IlO(com.bytedance.adsdk.ugeno.EO.MY.IlO((String) obj, jSONObject), 0.0d);
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Long) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Integer) {
            return ((Double) obj).doubleValue();
        }
        return 0.0d;
    }
}
