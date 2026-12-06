package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.appsflyer.AppsFlyerProperties;
import com.bytedance.sdk.component.utils.wPn;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.oc;
import com.bytedance.sdk.openadsdk.utils.oeT;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.react.uimanager.ViewProps;
import com.inmobi.sdk.InMobiSdk;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class EV extends com.bytedance.sdk.component.lEW.lEW {
    private final Set<Cc> EO;
    private final IlO IlO;
    private final NV MY;

    public interface IlO {
        void IlO(boolean z);
    }

    public EV(IlO ilO, NV nv, Cc... ccArr) {
        super("SetF");
        HashSet hashSet = new HashSet();
        this.EO = hashSet;
        this.IlO = ilO;
        this.MY = nv;
        hashSet.addAll(Arrays.asList(ccArr));
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d("TTAD.SdkSettingsFetch", "Start Try");
        int iIlO = wPn.IlO(cl.IlO(), 0L);
        if (iIlO == 0) {
            Log.d("TTAD.SdkSettingsFetch", "No net");
            this.IlO.IlO(false);
            return;
        }
        JSONObject jSONObjectIlO = IlO(iIlO);
        com.bytedance.sdk.component.Bc.MY.tV tVVarMY = com.bytedance.sdk.openadsdk.cL.Bc.IlO().MY().MY();
        try {
            tVVarMY.MY(com.bytedance.sdk.openadsdk.lEW.tV.IlO(tVVarMY, zLG.IlO("/api/ad/union/sdk/settings/", false, true)));
            tVVarMY.MY("User-Agent", zLG.EO());
        } catch (Exception unused) {
        }
        String string = MY(jSONObjectIlO).toString();
        if (cl.tV().quf() && com.bytedance.sdk.openadsdk.core.wPn.IlO().tV() == 1) {
            zLG.IlO("Pangle_Debug_Mode", string, cl.IlO());
        }
        tVVarMY.IlO(string, cl.tV().zPa());
        tVVarMY.IlO(6);
        tVVarMY.IlO("setting");
        com.bytedance.sdk.openadsdk.cl.EO.IlO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.settings.EV.1
            @Override // com.bytedance.sdk.openadsdk.cl.tV
            public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                ilO.MY("settings_fetch");
                return ilO;
            }
        });
        tVVarMY.IlO(new com.bytedance.sdk.component.Bc.IlO.IlO() { // from class: com.bytedance.sdk.openadsdk.core.settings.EV.2
            @Override // com.bytedance.sdk.component.Bc.IlO.IlO
            public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, com.bytedance.sdk.component.Bc.MY my) {
                JSONObject jSONObject;
                int iOptInt;
                int iIlO2 = my.IlO();
                String strTV = my.tV();
                if (cl.tV().quf() && com.bytedance.sdk.openadsdk.core.wPn.IlO().tV() == 1) {
                    zLG.IlO("Pangle_Debug_Mode", strTV, cl.IlO());
                }
                if (my.vCE() && !TextUtils.isEmpty(strTV)) {
                    String strEO = null;
                    try {
                        jSONObject = new JSONObject(strTV);
                    } catch (JSONException unused2) {
                        jSONObject = null;
                    }
                    if (jSONObject != null && (iOptInt = jSONObject.optInt("cypher", -1)) != -1) {
                        if (iOptInt == 3) {
                            strEO = com.bytedance.sdk.component.utils.IlO.EO(jSONObject.optString("message"));
                            if (!TextUtils.isEmpty(strEO)) {
                                try {
                                    jSONObject = new JSONObject(strEO);
                                } catch (Throwable unused3) {
                                }
                            }
                        }
                        try {
                            EV.this.IlO(strEO, my.EO());
                        } catch (Throwable unused4) {
                        }
                        try {
                            EV.this.IlO(jSONObject);
                            cl.tV().IlO(System.currentTimeMillis());
                            com.bytedance.sdk.openadsdk.cl.EO.MY(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.settings.EV.2.1
                                @Override // com.bytedance.sdk.openadsdk.cl.tV
                                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                                    ilO.MY("settings_fetch");
                                    return ilO;
                                }
                            });
                            oeT.MY();
                        } catch (Throwable unused5) {
                        }
                        EV.this.IlO.IlO(true);
                        return;
                    }
                } else {
                    com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.settings.EV.2.2
                        @Override // com.bytedance.sdk.openadsdk.cl.tV
                        public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                            com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                            ilO.MY("settings_fetch");
                            return ilO;
                        }
                    });
                    if (eo != null) {
                        oeT.IlO(eo.tV());
                    }
                }
                if (!my.vCE()) {
                    com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO("settings_fetch", eo.tV(), iIlO2, my.MY());
                }
                EV.this.IlO.IlO(false);
            }

            @Override // com.bytedance.sdk.component.Bc.IlO.IlO
            public void IlO(com.bytedance.sdk.component.Bc.MY.EO eo, IOException iOException) {
                EV.this.IlO.IlO(false);
                com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.core.settings.EV.2.3
                    @Override // com.bytedance.sdk.openadsdk.cl.tV
                    public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                        com.bytedance.sdk.openadsdk.cl.MY.IlO ilO = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                        ilO.MY("settings_fetch");
                        return ilO;
                    }
                });
                if (eo != null) {
                    oeT.IlO(eo.tV());
                    com.bytedance.sdk.openadsdk.ea.IlO.Cc.IlO("settings_fetch", eo.tV(), -1, iOException != null ? iOException.getMessage() : null);
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.EV.MY(com.bytedance.sdk.openadsdk.core.rp.IlO(cl.IlO()));
        DeviceUtils.EV();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(String str, Map<String, String> map) {
        int i = 1;
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                HashMap map2 = new HashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        map2.put(key.toLowerCase(Locale.US), entry.getValue());
                    }
                }
                int i2 = Integer.parseInt((String) map2.get("active-control"));
                long j = Long.parseLong((String) map2.get(CampaignEx.JSON_KEY_ST_TS));
                String str2 = (String) map2.get("pst");
                String strIlO = com.bykv.vk.openvk.IlO.IlO.IlO.Bc.MY.IlO(str + i2 + j);
                if (strIlO != null) {
                    if (strIlO.equalsIgnoreCase(str2)) {
                        i = i2;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        DmF.IlO(i);
    }

    public static JSONObject IlO(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            vCE vceTV = cl.tV();
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_MODEL, Build.MODEL);
            jSONObject.put("device_city", zLG.cL());
            com.bytedance.sdk.openadsdk.es.IlO.MY.IlO.IlO().IlO(jSONObject);
            jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES, com.bytedance.sdk.openadsdk.core.DmF.MY().NV());
            jSONObject.put("pa_consent", com.bytedance.sdk.openadsdk.core.DmF.MY().EV());
            if (vceTV.OOq("mcc")) {
                jSONObject.put("mcc", oc.MY());
            }
            Context contextIlO = cl.IlO();
            jSONObject.put("conn_type", zLG.Bc(i));
            jSONObject.put("os", 1);
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("aos_api_level", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("language", com.bytedance.sdk.openadsdk.core.rp.MY());
            jSONObject.put("time_zone", zLG.AXM());
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, zLG.Cc());
            jSONObject.put(ViewProps.POSITION, zLG.IlO() ? 1 : 2);
            jSONObject.put("app_version", zLG.Bc());
            jSONObject.put(VastAttributes.VENDOR, Build.MANUFACTURER);
            jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.rp.EO(contextIlO));
            String strTV = com.bytedance.sdk.openadsdk.core.DmF.MY().tV();
            if (strTV != null) {
                jSONObject.put("app_id", strTV);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put(CampaignEx.JSON_KEY_ST_TS, jCurrentTimeMillis);
            String strConcat = "";
            if (strTV != null) {
                strConcat = strTV.concat(String.valueOf(jCurrentTimeMillis)).concat(BuildConfig.VERSION_NAME);
            }
            jSONObject.put("req_sign", com.bytedance.sdk.component.utils.Cc.IlO(strConcat));
            jSONObject.put("tcstring", hp.EO(contextIlO));
            jSONObject.put("tcf_gdpr", hp.MY(contextIlO));
            jSONObject.put("lmt", DeviceUtils.EO());
            jSONObject.put("locale_language", DeviceUtils.tV());
            jSONObject.put(AppsFlyerProperties.CHANNEL, "main");
            JSONObject jSONObjectCc = vceTV.Cc();
            if (jSONObjectCc != null) {
                jSONObject.put("digest", jSONObjectCc);
            }
            jSONObject.put("data_time", vceTV.vCE());
            jSONObject.put("app_set_id_scope", tV.MY());
            jSONObject.put("app_set_id", tV.EO());
            jSONObject.put("installed_source", tV.tV());
            if (vceTV.OOq("gaid")) {
                jSONObject.put("did", com.bytedance.sdk.openadsdk.core.rp.IlO(cl.IlO()));
            }
            jSONObject.put("gaid", com.bytedance.sdk.openadsdk.es.IlO.MY.IlO.IlO().MY());
            String strBc = com.bytedance.sdk.openadsdk.core.DmF.MY().Bc();
            if (!TextUtils.isEmpty(strBc)) {
                jSONObject.put("mediation", strBc);
            }
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, DeviceUtils.IlO(contextIlO, true));
            jSONObject.put("adx_id", com.bytedance.sdk.openadsdk.core.DmF.MY().tl());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONObject MY(JSONObject jSONObject) {
        return com.bytedance.sdk.component.utils.IlO.IlO(jSONObject);
    }

    public boolean IlO(JSONObject jSONObject) {
        this.MY.IlO(jSONObject);
        for (Cc cc : this.EO) {
            if (cc != null) {
                cc.IlO(jSONObject);
            }
        }
        return this.MY.EO;
    }

    public static boolean IlO() {
        return BinderPoolService.IlO;
    }
}
