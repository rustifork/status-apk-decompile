package com.applovin.impl;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.applovin.impl.f2;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.Thread;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.bouncycastle.i18n.ErrorBundle;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public abstract class g2 {
    private static volatile ExecutorService g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.applovin.impl.sdk.l f4766a;
    protected final com.applovin.impl.sdk.p b;
    private final f2.b c;
    private final Map d = Collections.synchronizedMap(new HashMap());
    private final Set e = Collections.synchronizedSet(new HashSet());
    private static final int f = (int) TimeUnit.SECONDS.toMillis(30);
    private static final Object h = new Object();

    class a implements ThreadFactory {

        /* JADX INFO: renamed from: com.applovin.impl.g2$a$a, reason: collision with other inner class name */
        class C0178a implements Thread.UncaughtExceptionHandler {
            C0178a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                g2.this.f4766a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    g2.this.f4766a.Q().a("HealthEventsReporter", "Caught unhandled exception", th);
                }
            }
        }

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:health_events_reporter");
            thread.setDaemon(true);
            thread.setPriority(((Integer) g2.this.f4766a.a(z4.S)).intValue());
            thread.setUncaughtExceptionHandler(new C0178a());
            return thread;
        }
    }

    public g2(com.applovin.impl.sdk.l lVar, f2.b bVar) {
        this.f4766a = lVar;
        this.b = lVar.Q();
        this.c = bVar;
        a();
    }

    private void a() {
        if (g != null) {
            return;
        }
        synchronized (h) {
            if (g != null) {
                return;
            }
            g = Executors.newFixedThreadPool(1, new a());
        }
    }

    private void c(f2 f2Var, List list) {
        HttpURLConnection httpURLConnection;
        Throwable th;
        if (f2Var.a() == f2.b.AD || f2Var.a() == f2.b.MEDIATED_AD || f2Var.a() == f2.b.USER_SESSION || !q7.a(((Integer) this.f4766a.a(z4.B)).intValue())) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            try {
                httpURLConnection = (HttpURLConnection) a(f2Var, map).openConnection();
                try {
                    int i = f;
                    httpURLConnection.setConnectTimeout(i);
                    httpURLConnection.setReadTimeout(i);
                    httpURLConnection.setDefaultUseCaches(false);
                    httpURLConnection.setAllowUserInteraction(false);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("AppLovin-Event-Type", f2Var.b());
                    int responseCode = httpURLConnection.getResponseCode();
                    if (com.applovin.impl.sdk.p.a()) {
                        this.b.a("HealthEventsReporter", f2Var.b() + " reported with code " + responseCode + " and extra parameters " + map);
                    }
                    this.d.put(f2Var, Long.valueOf(System.currentTimeMillis()));
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (com.applovin.impl.sdk.p.a()) {
                            this.b.d("HealthEventsReporter", "Failed to report " + f2Var.b() + " with extra parameters " + map, th);
                        }
                        q7.a(httpURLConnection, this.f4766a);
                    } finally {
                        q7.a(httpURLConnection, this.f4766a);
                    }
                }
            } catch (Throwable th3) {
                httpURLConnection = null;
                th = th3;
            }
        }
    }

    public void d(f2 f2Var, Map map) {
        a(f2Var, map, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(String str, f2 f2Var, JSONObject jSONObject) {
        HttpURLConnection httpURLConnection = null;
        try {
            URL url = new URL(str);
            byte[] bytes = jSONObject.toString().getBytes("UTF-8");
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
            try {
                int i = f;
                httpURLConnection2.setConnectTimeout(i);
                httpURLConnection2.setReadTimeout(i);
                httpURLConnection2.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                httpURLConnection2.setDefaultUseCaches(false);
                httpURLConnection2.setAllowUserInteraction(false);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setInstanceFollowRedirects(true);
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setFixedLengthStreamingMode(bytes.length);
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setRequestProperty("AppLovin-Event-Type", f2Var.b());
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                outputStream.write(bytes);
                outputStream.close();
                int responseCode = httpURLConnection2.getResponseCode();
                if (com.applovin.impl.sdk.p.a()) {
                    this.b.a("HealthEventsReporter", f2Var.b() + " reported with code " + responseCode);
                }
                this.d.put(f2Var, Long.valueOf(System.currentTimeMillis()));
                q7.a(httpURLConnection2, this.f4766a);
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                try {
                    if (com.applovin.impl.sdk.p.a()) {
                        this.b.d("HealthEventsReporter", "Failed to report " + f2Var.b(), th);
                    }
                } finally {
                    q7.a(httpURLConnection, this.f4766a);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void d(final f2 f2Var, List list) {
        final String str = (String) this.f4766a.a(z4.C);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        double dA = f2Var.a(this.f4766a);
        if (q7.a(dA)) {
            if (((Boolean) this.f4766a.a(z4.I)).booleanValue()) {
                a(str, f2Var, a(f2Var, dA, list));
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final JSONObject jSONObjectA = a(f2Var, dA, Collections.singletonList((Map) it.next()));
                g.execute(new Runnable() { // from class: com.applovin.impl.g2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(str, f2Var, jSONObjectA);
                    }
                });
            }
        }
    }

    public void a(f2 f2Var, String str) {
        a(f2Var, str, new HashMap());
    }

    public void a(f2 f2Var, String str, Map map) {
        map.put("source", str);
        d(f2Var, map);
    }

    public void a(f2 f2Var, String str, Map map, String str2) {
        if (!StringUtils.isValidString(str2) || this.e.add(str2)) {
            map.put("source", str);
            a(f2Var, str, map);
        }
    }

    public void a(f2 f2Var, Map map, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        a(f2Var, arrayList, j);
    }

    private Map b(f2 f2Var, Map map) {
        HashMap map2 = new HashMap();
        map2.put("type", f2Var.b());
        if (f2Var == f2.S0 || f2Var == f2.R0 || f2Var == f2.i1 || f2Var == f2.g1) {
            if (((Boolean) this.f4766a.a(z4.r4)).booleanValue()) {
                CollectionUtils.putStringIfValid("wvvc", String.valueOf(o8.d()), map2);
                CollectionUtils.putStringIfValid("wvv", o8.c(), map2);
                CollectionUtils.putStringIfValid("wvpn", o8.b(), map2);
            }
            CollectionUtils.putStringIfValid("oglv", this.f4766a.B().K(), map2);
        }
        Map mapN = this.f4766a.B().N();
        map2.put("platform", String.valueOf(mapN.get("platform")));
        map2.put("country_code", String.valueOf(mapN.get("country_code")));
        map2.put("cc", this.f4766a.w().getCountryCode());
        map2.put("applovin_random_token", this.f4766a.j0());
        map2.put("compass_random_token", this.f4766a.v());
        map2.put(DeviceRequestsHelper.DEVICE_INFO_MODEL, Build.MODEL);
        map2.put("brand", Build.MANUFACTURER);
        map2.put("brand_name", Build.BRAND);
        map2.put("hardware", Build.HARDWARE);
        map2.put("revision", Build.DEVICE);
        map2.put("os", Build.VERSION.RELEASE);
        map2.put("api_level", String.valueOf(Build.VERSION.SDK_INT));
        map2.put("sdk_version", String.valueOf(AppLovinSdk.VERSION));
        CollectionUtils.putStringIfValid("ad_review_sdk_version", j.b(), map2);
        map2.put("md", (String) this.f4766a.a(z4.t));
        b(map2);
        a(map2);
        if (map != null) {
            map2.putAll(c(f2Var, map));
        }
        return map2;
    }

    private Map c(f2 f2Var, Map map) {
        HashMap map2 = new HashMap(map);
        if (f2Var == f2.W0) {
            map2.remove(ErrorBundle.DETAIL_ENTRY);
        }
        return map2;
    }

    public void a(final f2 f2Var, final List list, long j) {
        if (a(f2Var, j)) {
            return;
        }
        try {
            if (q7.i()) {
                g.execute(new Runnable() { // from class: com.applovin.impl.g2$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(f2Var, list);
                    }
                });
            } else {
                b(f2Var, list);
            }
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.p.a()) {
                this.b.d("HealthEventsReporter", "Failed to report " + f2Var.b() + " with extra parameters collection " + list, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(f2 f2Var, List list) {
        if (AppLovinSdkUtils.isEmulator()) {
            return;
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.b.a("HealthEventsReporter", "Reporting " + f2Var.b() + " with extra parameters collection " + list);
        }
        if (this.c != f2Var.a()) {
            m1.a("Health event " + f2Var.b() + " category: " + f2Var.a() + " does not match the reporter category: " + this.c, new Object[0]);
        }
        c(f2Var, list);
        d(f2Var, list);
    }

    private URL a(f2 f2Var, Map map) throws UnsupportedEncodingException {
        StringBuilder sb = new StringBuilder("https://ms.applovin.com/1.0/sdk/error?");
        Iterator it = b(f2Var, map).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String strEncode = URLEncoder.encode((String) entry.getKey(), "UTF-8");
            sb.append(strEncode).append(com.amazon.a.a.o.b.f.b).append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
            if (it.hasNext()) {
                sb.append("&");
            }
        }
        return new URL(sb.toString());
    }

    private void b(Map map) {
        PackageInfo packageInfoA = q7.a(com.applovin.impl.sdk.l.p(), 0);
        map.put(CampaignEx.JSON_KEY_PACKAGE_NAME, com.applovin.impl.sdk.l.p().getPackageName());
        map.put("app_version", packageInfoA != null ? packageInfoA.versionName : "");
        map.put("app_version_code", String.valueOf(packageInfoA != null ? packageInfoA.versionCode : 0));
    }

    private JSONObject a(f2 f2Var, double d, List list) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putLong(jSONObject, "ts_ms", System.currentTimeMillis());
        if (f2Var == f2.S0 || f2Var == f2.R0 || f2Var == f2.i1 || f2Var == f2.g1) {
            if (((Boolean) this.f4766a.a(z4.r4)).booleanValue()) {
                JsonUtils.putStringIfValid(jSONObject, "wvvc", String.valueOf(o8.d()));
                JsonUtils.putStringIfValid(jSONObject, "wvv", o8.c());
                JsonUtils.putStringIfValid(jSONObject, "wvpn", o8.b());
            }
            JsonUtils.putStringIfValid(jSONObject, "oglv", this.f4766a.B().K());
        }
        JSONObject jSONObject2 = new JSONObject();
        Map mapN = this.f4766a.B().N();
        JsonUtils.putObject(jSONObject2, "platform", mapN.get("platform"));
        JsonUtils.putObject(jSONObject2, "os", mapN.get("os"));
        JsonUtils.putObject(jSONObject2, "api_level", String.valueOf(mapN.get("api_level")));
        JsonUtils.putObject(jSONObject2, "brand", mapN.get("brand"));
        JsonUtils.putObject(jSONObject2, DeviceRequestsHelper.DEVICE_INFO_MODEL, mapN.get(DeviceRequestsHelper.DEVICE_INFO_MODEL));
        JsonUtils.putObject(jSONObject2, "brand_name", mapN.get("brand_name"));
        JsonUtils.putObject(jSONObject2, "hardware", mapN.get("hardware"));
        JsonUtils.putObject(jSONObject2, "revision", mapN.get("revision"));
        JsonUtils.putObject(jSONObject2, "country_code", mapN.get("country_code"));
        JsonUtils.putObject(jSONObject2, "cc", this.f4766a.w().getCountryCode());
        JsonUtils.putObject(jSONObject2, "applovin_random_token", this.f4766a.j0());
        JsonUtils.putObject(jSONObject2, "compass_random_token", this.f4766a.v());
        JsonUtils.putObject(jSONObject2, "art", StringUtils.emptyIfNull(this.f4766a.s()));
        JsonUtils.putObject(jSONObject2, "ad_review_sdk_version", StringUtils.emptyIfNull(j.b()));
        Map mapG = this.f4766a.B().G();
        JsonUtils.putObject(jSONObject2, "sdk_version", mapG.get("sdk_version"));
        JsonUtils.putObject(jSONObject2, "plugin_version", this.f4766a.a(z4.P3));
        JsonUtils.putObject(jSONObject2, "app_version", mapG.get("app_version"));
        JsonUtils.putObject(jSONObject2, CampaignEx.JSON_KEY_PACKAGE_NAME, mapG.get(CampaignEx.JSON_KEY_PACKAGE_NAME));
        JsonUtils.putObject(jSONObject2, "app_version_code", String.valueOf(mapG.get("app_version_code")));
        JsonUtils.putObject(jSONObject2, "first_install", Boolean.toString(Boolean.TRUE.equals((Boolean) mapG.get("first_install_v2"))));
        JsonUtils.putObject(jSONObject2, "md", this.f4766a.a(z4.t));
        JsonUtils.putObject(jSONObject2, "mediation_provider", this.f4766a.X());
        SessionTracker sessionTrackerO0 = this.f4766a.o0();
        JsonUtils.putObject(jSONObject2, "app_state", sessionTrackerO0.getCurrentApplicationState().b());
        JsonUtils.putObject(jSONObject2, "app_state_duration_ms", Long.valueOf(sessionTrackerO0.getCurrentApplicationStateDurationMillis()));
        JsonUtils.putObject(jSONObject2, SDKAnalyticsEvents.PARAMETER_SESSION_ID, sessionTrackerO0.getSessionId());
        JsonUtils.putObject(jSONObject2, "session_duration_ms", Long.valueOf(System.currentTimeMillis() - com.applovin.impl.sdk.l.o()));
        JsonUtils.putObject(jSONObject, "shared_fields", jSONObject2);
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            JSONObject jSONObject3 = new JSONObject();
            JsonUtils.putDouble(jSONObject3, "ts_ms", System.currentTimeMillis());
            JsonUtils.putString(jSONObject3, "type", f2Var.b());
            JsonUtils.putDouble(jSONObject3, "weight", d);
            JsonUtils.putString(jSONObject3, "level", "DEBUG");
            a(map);
            JsonUtils.putAll(jSONObject3, (Map<String, ?>) map);
            jSONArray.put(jSONObject3);
        }
        JsonUtils.putObject(jSONObject, "events", jSONArray);
        return jSONObject;
    }

    private void a(Map map) {
        if (map == null) {
            return;
        }
        Object objA = this.f4766a.J().a();
        Long lC = this.f4766a.J().c();
        if (objA instanceof com.applovin.impl.sdk.ad.b) {
            map.put("fs_ad_network", "AppLovin");
            map.put("fs_ad_creative_id", Long.toString(((com.applovin.impl.sdk.ad.b) objA).getAdIdNumber()));
            map.put("fs_ad_memory_usage", lC != null ? lC.toString() : "Error");
        } else {
            if (objA instanceof a3) {
                a3 a3Var = (a3) objA;
                map.put("fs_ad_network", a3Var.getNetworkName());
                map.put("fs_ad_creative_id", a3Var.getCreativeId());
                map.put("fs_ad_memory_usage", lC != null ? lC.toString() : "Error");
                return;
            }
            map.put("fs_ad_network", "None");
            map.put("fs_ad_creative_id", "None");
            map.put("fs_ad_memory_usage", "None");
        }
    }

    private boolean a(f2 f2Var, long j) {
        Long l = (Long) this.d.get(f2Var);
        return System.currentTimeMillis() - (l != null ? l.longValue() : -1L) < j;
    }
}
