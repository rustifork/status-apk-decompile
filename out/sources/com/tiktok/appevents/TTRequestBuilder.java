package com.tiktok.appevents;

import android.os.SystemClock;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.hermes.intl.Constants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTIdentifierFactory;
import com.tiktok.util.SystemInfoUtil;
import com.tiktok.util.TTUtil;
import com.tiktok.util.TimeUtil;
import java.util.Date;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class TTRequestBuilder {
    private static final String TAG = "com.tiktok.appevents.TTRequestBuilder";
    private static JSONObject basePayloadCache = null;
    private static boolean containTestCode = false;
    private static JSONObject contextForApiCache;
    private static JSONObject healthBasePayloadCache;

    TTRequestBuilder() {
    }

    public static JSONObject getBasePayload() {
        TTUtil.checkThread(TAG);
        boolean z = TikTokBusinessSdk.isInSdkDebugMode().booleanValue() || TikTokBusinessSdk.isEnableDebugMode().booleanValue();
        try {
            JSONObject jSONObject = basePayloadCache;
            if (jSONObject != null) {
                if (z != containTestCode) {
                    if (z) {
                        jSONObject.put("test_event_code", String.valueOf(TikTokBusinessSdk.getTTAppId()));
                        containTestCode = true;
                    } else {
                        jSONObject.remove("test_event_code");
                        containTestCode = false;
                    }
                }
                return basePayloadCache;
            }
            JSONObject jSONObject2 = new JSONObject();
            if (TikTokBusinessSdk.onlyAppIdProvided()) {
                jSONObject2.put("app_id", TikTokBusinessSdk.getAppId());
            } else {
                jSONObject2.put("tiktok_app_id", TikTokBusinessSdk.getFirstTTAppIds());
            }
            if (z) {
                jSONObject2.put("test_event_code", String.valueOf(TikTokBusinessSdk.getTTAppId()));
                containTestCode = true;
            }
            jSONObject2.put("event_source", "APP_EVENTS_SDK");
            basePayloadCache = jSONObject2;
            return jSONObject2;
        } catch (Exception e) {
            TTCrashHandler.handleCrash(TAG, e, 2);
            JSONObject jSONObject3 = new JSONObject();
            basePayloadCache = jSONObject3;
            return jSONObject3;
        }
    }

    private static JSONObject getImmutableContextForApi(TTAppEvent event) throws JSONException {
        TTIdentifierFactory.AdIdInfo googleAdIdInfo;
        JSONObject jSONObject = contextForApiCache;
        if (jSONObject != null) {
            freshOsVersion(jSONObject, event);
            return contextForApiCache;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        TTIdentifierFactory.AdIdInfo adIdInfo = null;
        try {
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("did_start", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)), null);
            googleAdIdInfo = TikTokBusinessSdk.isGaidCollectionEnabled() ? TTIdentifierFactory.getGoogleAdIdInfo(TikTokBusinessSdk.getApplicationContext()) : null;
        } catch (Exception unused) {
        }
        try {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("did_end", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis2)).put("latency", jCurrentTimeMillis2 - jCurrentTimeMillis).put("success", (googleAdIdInfo.getAdId() == null || googleAdIdInfo.getAdId() == "") ? false : true), null);
        } catch (Exception unused2) {
            adIdInfo = googleAdIdInfo;
            googleAdIdInfo = adIdInfo;
        }
        JSONObject jSONObjectContextBuilderWithLocalAndLibrary = contextBuilderWithLocalAndLibrary(googleAdIdInfo);
        contextForApiCache = jSONObjectContextBuilderWithLocalAndLibrary;
        freshOsVersion(jSONObjectContextBuilderWithLocalAndLibrary, event);
        return contextForApiCache;
    }

    public static JSONObject ddlJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObjectContextBuilder = contextBuilder(TikTokBusinessSdk.isGaidCollectionEnabled() ? TTIdentifierFactory.getGoogleAdIdInfo(TikTokBusinessSdk.getApplicationContext()) : null, true);
            jSONObjectContextBuilder.put("user", TTUserInfo.sharedInstance.toJsonObject());
            jSONObject.put("tiktok_app_id", TikTokBusinessSdk.getTTAppId());
            jSONObject.put("context", jSONObjectContextBuilder);
            jSONObject.put("timestamp", TimeUtil.getISO8601Timestamp(new Date(System.currentTimeMillis())));
            jSONObject.put("ip", SystemInfoUtil.getLocalIpAddress());
            String userAgent = SystemInfoUtil.getUserAgent();
            if (userAgent != null) {
                jSONObject.put("user_agent", userAgent);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private static void freshOsVersion(JSONObject contextForApiCache2, TTAppEvent event) {
        try {
            JSONObject jSONObject = contextForApiCache2.getJSONObject(DeviceRequestsHelper.DEVICE_INFO_DEVICE);
            if (event != null && jSONObject != null) {
                jSONObject.put("os_version", SystemInfoUtil.getAndroidVersion());
                jSONObject.remove("version");
            } else {
                jSONObject.put("version", SystemInfoUtil.getAndroidVersion());
                jSONObject.remove("os_version");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static JSONObject getContextForApi(TTAppEvent event) throws JSONException {
        JSONObject jSONObject = new JSONObject(getImmutableContextForApi(event).toString());
        jSONObject.put("user", event.getUserInfo().toJsonObject());
        return jSONObject;
    }

    private static Locale getCurrentLocale() {
        return TikTokBusinessSdk.getApplicationContext().getResources().getConfiguration().getLocales().get(0);
    }

    static String getBcp47Language() {
        return getCurrentLocale().toLanguageTag();
    }

    private static JSONObject contextBuilderWithLocalAndLibrary(TTIdentifierFactory.AdIdInfo adIdInfo) throws JSONException {
        JSONObject jSONObjectContextBuilder = contextBuilder(adIdInfo, false);
        jSONObjectContextBuilder.put(Constants.LOCALE, getBcp47Language());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "tiktok/" + TTRequest.LIBRARY_NAME);
        jSONObject.put("version", SystemInfoUtil.getSDKVersion());
        jSONObjectContextBuilder.put("library", jSONObject);
        return jSONObjectContextBuilder;
    }

    private static JSONObject contextBuilder(TTIdentifierFactory.AdIdInfo adIdInfo, boolean isDDL) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (TikTokBusinessSdk.bothIdsProvided()) {
            jSONObject.put("id", TikTokBusinessSdk.getAppId());
        }
        jSONObject.put("name", SystemInfoUtil.getAppName());
        jSONObject.put("namespace", SystemInfoUtil.getPackageName());
        jSONObject.put("version", SystemInfoUtil.getAppVersionName());
        jSONObject.put("build", SystemInfoUtil.getAppVersionCode() + "");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("platform", "Android");
        jSONObject2.put("os_version", SystemInfoUtil.getAndroidVersion());
        if (adIdInfo != null) {
            jSONObject2.put("gaid", adIdInfo.getAdId());
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject.put("tiktok_app_id", TikTokBusinessSdk.getTTAppId());
        jSONObject.put(DiagnosticsEntry.APP_SESSION_ID_KEY, SystemInfoUtil.getAppSessionId());
        jSONObject.put("anonymous_id", TTUserInfo.sharedInstance.anonymousId);
        jSONObject3.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject);
        jSONObject3.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, jSONObject2);
        if (SystemInfoUtil.getInstallReferrer() != null) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("gp_referrer", SystemInfoUtil.getInstallReferrer().getGoogleInstallReferrer());
            jSONObject3.put("ad", jSONObject4);
        }
        if (!isDDL) {
            jSONObject3.put("ip", SystemInfoUtil.getLocalIpAddress());
            String userAgent = SystemInfoUtil.getUserAgent();
            if (userAgent != null) {
                jSONObject3.put("user_agent", userAgent);
            }
        }
        return jSONObject3;
    }

    private static JSONObject enrichDeviceBase(JSONObject d) throws JSONException {
        JSONObject jSONObject = new JSONObject(d.toString());
        jSONObject.put("id", TTUtil.getOrGenAnoId(TikTokBusinessSdk.getApplicationContext(), false));
        jSONObject.put("user_agent", SystemInfoUtil.getUserAgent());
        jSONObject.put("ip", SystemInfoUtil.getLocalIpAddress());
        jSONObject.put("network", SystemInfoUtil.getNetworkClass(TikTokBusinessSdk.getApplicationContext()));
        jSONObject.put("session", TikTokBusinessSdk.getSessionID());
        jSONObject.put(Constants.LOCALE, getBcp47Language());
        jSONObject.put(CampaignEx.JSON_KEY_ST_TS, System.currentTimeMillis() - SystemClock.elapsedRealtime());
        return jSONObject;
    }

    public static JSONObject getHealthMonitorBase() throws JSONException {
        JSONObject jSONObject = healthBasePayloadCache;
        if (jSONObject != null) {
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, enrichDeviceBase(jSONObject.getJSONObject(DeviceRequestsHelper.DEVICE_INFO_DEVICE)));
            return healthBasePayloadCache;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject(getImmutableContextForApi(null).getJSONObject(MBridgeConstans.DYNAMIC_VIEW_WX_APP).toString());
        jSONObject3.put("app_namespace", SystemInfoUtil.getPackageName());
        jSONObject2.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject3);
        jSONObject2.put("library", getImmutableContextForApi(null).get("library"));
        jSONObject2.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, enrichDeviceBase(getImmutableContextForApi(null).getJSONObject(DeviceRequestsHelper.DEVICE_INFO_DEVICE)));
        jSONObject2.put("log_extra", (Object) null);
        healthBasePayloadCache = jSONObject2;
        return jSONObject2;
    }
}
