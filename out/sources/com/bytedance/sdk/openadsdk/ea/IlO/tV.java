package com.bytedance.sdk.openadsdk.ea.IlO;

import android.os.Build;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.appsflyer.AppsFlyerProperties;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.DmF;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.ea.IlO.tV;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.bidmachine.iab.vast.tags.VastAttributes;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class tV<T extends tV> implements EO {
    private String Bc;
    private String DmF;
    private String EO;
    private String EV;
    private String IlO;
    private String MY;
    private String NV;
    private String rp;
    private final String tV = BuildConfig.VERSION_NAME;
    private long Cc = System.currentTimeMillis() / 1000;
    private int vCE = 0;
    private int lEW = 0;

    private T zPa() {
        return this;
    }

    public static tV<tV> MY() {
        return new tV<>();
    }

    @Override // com.bytedance.sdk.openadsdk.ea.IlO.EO
    public JSONObject IlO() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ad_sdk_version", Bc());
            jSONObject2.put("app_version", zLG.Bc());
            jSONObject2.put("timestamp", lEW());
            jSONObject2.put("conn_type", xF.MY(cl.IlO()));
            jSONObject2.put(AppsFlyerProperties.APP_ID, TextUtils.isEmpty(DmF.MY().tV()) ? "" : DmF.MY().tV());
            jSONObject2.put(DeviceRequestsHelper.DEVICE_INFO_PARAM, ea());
            if (!TextUtils.isEmpty(EO())) {
                jSONObject2.put("type", EO());
            }
            jSONObject2.put("error_code", EV());
            if (!TextUtils.isEmpty(rp())) {
                jSONObject2.put("error_msg", rp());
            }
            if (!TextUtils.isEmpty(Cc())) {
                jSONObject2.put("rit", Cc());
            }
            if (!TextUtils.isEmpty(vCE())) {
                jSONObject2.put(CampaignEx.JSON_KEY_CREATIVE_ID, vCE());
            }
            if (DmF() > 0) {
                jSONObject2.put("adtype", DmF());
            }
            if (!TextUtils.isEmpty(NV())) {
                jSONObject2.put("req_id", NV());
            }
            if (!TextUtils.isEmpty(hp())) {
                jSONObject2.put("extra", hp());
            }
            String strTV = tV();
            if (TextUtils.isEmpty(strTV)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(strTV);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            }
            if (jSONObject != null) {
                jSONObject.put("os_version_int", Build.VERSION.SDK_INT);
                jSONObject2.put("event_extra", jSONObject.toString());
            } else if (!TextUtils.isEmpty(strTV)) {
                jSONObject2.put("event_extra", strTV);
            }
            if (!TextUtils.isEmpty(bWL())) {
                jSONObject2.put(TypedValues.TransitionType.S_DURATION, bWL());
            }
        } catch (Throwable th) {
            oeT.EO("LogStatsBase", th.getMessage());
        }
        return jSONObject2;
    }

    private JSONObject ea() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", 1);
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_MODEL, Build.MODEL);
            jSONObject.put(VastAttributes.VENDOR, Build.MANUFACTURER);
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, zLG.Cc());
            jSONObject.put("ua", zLG.EO());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public String EO() {
        return this.IlO;
    }

    public T IlO(String str) {
        this.IlO = str;
        return (T) zPa();
    }

    public String tV() {
        return this.EV;
    }

    public T MY(String str) {
        this.EV = str;
        return (T) zPa();
    }

    public String Cc() {
        return this.MY;
    }

    public T EO(String str) {
        this.MY = str;
        return (T) zPa();
    }

    public String vCE() {
        return this.EO;
    }

    public T tV(String str) {
        this.EO = str;
        return (T) zPa();
    }

    public String Bc() {
        return TextUtils.isEmpty(BuildConfig.VERSION_NAME) ? "" : BuildConfig.VERSION_NAME;
    }

    public long lEW() {
        return this.Cc;
    }

    public int DmF() {
        return this.vCE;
    }

    public T IlO(int i) {
        this.vCE = i;
        return (T) zPa();
    }

    public String NV() {
        return this.Bc;
    }

    public T Cc(String str) {
        this.Bc = str;
        return (T) zPa();
    }

    public int EV() {
        return this.lEW;
    }

    public T MY(int i) {
        this.lEW = i;
        return (T) zPa();
    }

    public String rp() {
        return this.DmF;
    }

    public T vCE(String str) {
        this.DmF = str;
        return (T) zPa();
    }

    public String hp() {
        return this.NV;
    }

    public T Bc(String str) {
        this.NV = str;
        return (T) zPa();
    }

    public String bWL() {
        return this.rp;
    }

    public T lEW(String str) {
        this.rp = str;
        return (T) zPa();
    }
}
