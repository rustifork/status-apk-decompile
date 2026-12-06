package com.bytedance.sdk.openadsdk.core.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.material3.internal.CalendarModelKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.settings.Cc;
import com.bytedance.sdk.openadsdk.core.settings.EV;
import com.bytedance.sdk.openadsdk.core.settings.rp;
import com.bytedance.sdk.openadsdk.tV.IlO.bWL;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.UByte$$ExternalSyntheticBackport0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class hp implements EV.IlO, vCE {
    final Cc.MY<ConcurrentHashMap<String, Integer>> Bc;
    private Set<String> NV;
    private Cc.MY<JSONObject> OOq;
    private final NV bWL;
    private int cL;

    /* JADX INFO: renamed from: cl, reason: collision with root package name */
    private int f5405cl;
    private final AtomicBoolean ea;
    private boolean es;
    private final com.bytedance.sdk.openadsdk.core.settings.IlO hp;
    private final Cc.MY<Map<String, Integer>> kBB;
    Cc.MY<bWL> lEW;
    private final BroadcastReceiver oeT;
    private final Set<String> pP;
    private final Cc.MY<Set<String>> tl;
    private final Runnable vAh;
    private volatile boolean zPa;
    public static final String IlO = UByte$$ExternalSyntheticBackport0.m((CharSequence) "_", new CharSequence[]{"bus_con_collect", zLG.kBB()});
    public static final String MY = UByte$$ExternalSyntheticBackport0.m((CharSequence) "_", new CharSequence[]{"bus_con", zLG.kBB(), zLG.vAh(), "timeout"});
    public static final String EO = UByte$$ExternalSyntheticBackport0.m((CharSequence) "_", new CharSequence[]{"bus_con", zLG.kBB(), zLG.vAh(), "alpha"});
    private static final String DmF = zLG.cl();
    private static final com.bytedance.sdk.component.lEW.lEW EV = new com.bytedance.sdk.component.lEW.lEW("TemplateReInitTask") { // from class: com.bytedance.sdk.openadsdk.core.settings.hp.1
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.adexpress.IlO.MY.Cc.MY().DmF();
            com.bytedance.sdk.component.adexpress.IlO.MY.Cc.MY().MY(false);
            com.bytedance.sdk.component.adexpress.IlO.MY.MY.MY();
            com.bytedance.sdk.component.adexpress.IlO.MY.Cc.MY().EO();
        }
    };
    public static String tV = "";
    public static String Cc = AndroidTcfDataSource.TCF_TCSTRING_KEY;
    private static boolean rp = false;
    private static final ConcurrentLinkedQueue<rp.IlO> xF = new ConcurrentLinkedQueue<>();
    private static final lEW AXM = new lEW();
    static final ConcurrentHashMap<String, Integer> vCE = new ConcurrentHashMap<>();

    private static final class IlO {
        static final hp IlO = new hp();
    }

    private static int EO(boolean z) {
        return z ? 20 : 5;
    }

    private hp() {
        this.NV = Collections.synchronizedSet(new HashSet());
        this.hp = new com.bytedance.sdk.openadsdk.core.settings.IlO();
        this.bWL = new NV(new rp.IlO() { // from class: com.bytedance.sdk.openadsdk.core.settings.hp.5
            @Override // com.bytedance.sdk.openadsdk.core.settings.rp.IlO
            public void IlO() {
                rp.IlO[] ilOArr;
                boolean unused = hp.rp = true;
                if (hp.xF == null || hp.xF.size() == 0 || (ilOArr = (rp.IlO[]) hp.xF.toArray()) == null) {
                    return;
                }
                for (rp.IlO ilO : ilOArr) {
                    ilO.IlO();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.rp.IlO
            public void MY() {
                if (hp.xF == null || hp.xF.isEmpty()) {
                    return;
                }
                Iterator it = hp.xF.iterator();
                while (it.hasNext()) {
                    ((rp.IlO) it.next()).MY();
                }
            }
        });
        this.ea = new AtomicBoolean(false);
        this.zPa = false;
        this.f5405cl = 5000;
        this.cL = 10;
        AnonymousClass9 anonymousClass9 = new AnonymousClass9();
        this.oeT = anonymousClass9;
        this.vAh = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.hp.10
            @Override // java.lang.Runnable
            public void run() {
                hp.this.tV(2);
                hp.this.IRy();
            }
        };
        this.Bc = new Cc.MY<ConcurrentHashMap<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.hp.11
            @Override // com.bytedance.sdk.openadsdk.core.settings.Cc.MY
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public ConcurrentHashMap<String, Integer> MY(String str) {
                if (TextUtils.isEmpty(str)) {
                    return hp.vCE;
                }
                ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        int iOptInt = jSONObject.optInt(next, 100);
                        if (!TextUtils.isEmpty(next) && iOptInt >= 0 && iOptInt <= 100) {
                            concurrentHashMap.put(next, Integer.valueOf(iOptInt));
                        }
                    }
                    return concurrentHashMap;
                } catch (JSONException e) {
                    Log.i("TTAD.SdkSettings", e.getMessage());
                    return concurrentHashMap;
                }
            }
        };
        this.kBB = new Cc.MY<Map<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.hp.12
            @Override // com.bytedance.sdk.openadsdk.core.settings.Cc.MY
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public Map<String, Integer> MY(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    HashMap map = new HashMap(jSONObject.length());
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!TextUtils.isEmpty(next)) {
                            int iOptInt = jSONObject.optInt(next, 100);
                            if (iOptInt >= 0 && iOptInt <= 100) {
                                map.put(next, Integer.valueOf(iOptInt));
                            } else {
                                map.put(next, 100);
                            }
                        }
                    }
                    return map;
                } catch (Exception e) {
                    oeT.EO("get applog rate from sp failed:" + e.getMessage(), new Object[0]);
                    return null;
                }
            }
        };
        this.pP = new HashSet();
        this.tl = new Cc.MY<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.hp.2
            @Override // com.bytedance.sdk.openadsdk.core.settings.Cc.MY
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public Set<String> MY(String str) {
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        int iOptInt = jSONObject.optInt("applog_count");
                        if (iOptInt >= 2 && iOptInt <= 100) {
                            hp.this.cL = iOptInt;
                        }
                        int iOptInt2 = jSONObject.optInt("applog_interval");
                        if (iOptInt2 >= 100 && iOptInt2 <= 30000) {
                            hp.this.f5405cl = iOptInt2;
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("core_label_arr");
                        if (jSONArray != null) {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                String string = jSONArray.getString(i);
                                if (!TextUtils.isEmpty(string)) {
                                    hashSet.add(string);
                                }
                            }
                        }
                    } catch (JSONException e) {
                        Log.i("TTAD.SdkSettings", e.getMessage());
                    }
                }
                return hashSet.size() == 0 ? new HashSet(Arrays.asList(CampaignEx.JSON_NATIVE_VIDEO_CLICK, "show", "insight_log", "mrc_show")) : hashSet;
            }
        };
        this.OOq = new Cc.MY<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.hp.3
            @Override // com.bytedance.sdk.openadsdk.core.settings.Cc.MY
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public JSONObject MY(String str) {
                JSONObject jSONObject;
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th) {
                    oeT.EO("TTAD.SdkSettings", th.getMessage());
                    jSONObject = null;
                }
                return jSONObject == null ? new JSONObject() : jSONObject;
            }
        };
        this.lEW = new Cc.MY<bWL>() { // from class: com.bytedance.sdk.openadsdk.core.settings.hp.4
            @Override // com.bytedance.sdk.openadsdk.core.settings.Cc.MY
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public bWL MY(String str) {
                bWL bwl = new bWL();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    bwl.IlO(jSONObject.optInt("enable_strategy", 0) == 1);
                    bwl.IlO(IlO(jSONObject.optJSONObject("default")));
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("adid_configs");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            bwl.IlO(next, IlO(jSONObjectOptJSONObject.getJSONObject(next)));
                        }
                    }
                } catch (Exception unused) {
                }
                return bwl;
            }

            private bWL.IlO IlO(JSONObject jSONObject) {
                if (jSONObject != null) {
                    return new bWL.IlO(jSONObject.optInt("retry_times", -1), jSONObject.optInt(SDKConstants.PARAM_A2U_TIME_INTERVAL, -1));
                }
                return null;
            }
        };
        try {
            Context contextIlO = cl.IlO();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("_dataChanged");
            if (Build.VERSION.SDK_INT >= 33) {
                contextIlO.registerReceiver(anonymousClass9, intentFilter, 4);
            } else {
                contextIlO.registerReceiver(anonymousClass9, intentFilter);
            }
        } catch (Exception e) {
            oeT.IlO("TTAD.SdkSettings", "", e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public void IlO() {
        try {
            EO.IlO();
            this.bWL.EO();
            this.hp.EO();
            Context contextIlO = cl.IlO();
            File file = new File(new File(contextIlO.getDataDir(), "shared_prefs"), "tt_sdk_settings.xml");
            if (file.exists() && file.isFile()) {
                contextIlO.deleteSharedPreferences(file.getName().replace(".xml", ""));
            }
        } catch (Throwable unused) {
        }
    }

    private static void MY(int i, boolean z) {
        Context contextIlO = cl.IlO();
        if (contextIlO != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(contextIlO.getPackageName());
                intent.setAction("_tryFetRemoDat");
                intent.putExtra("_force", z);
                intent.putExtra("_source", i);
                contextIlO.sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    public static void NST() {
        Context contextIlO;
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO() && (contextIlO = cl.IlO()) != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(contextIlO.getPackageName());
                intent.setAction("_dataChanged");
                contextIlO.sendBroadcast(intent);
            } catch (Throwable th) {
                oeT.IlO("TTAD.SdkSettings", "", th);
            }
        }
    }

    public static int MY(Context context) {
        SharedPreferences sharedPreferencesTV;
        if (context == null || (sharedPreferencesTV = tV(context)) == null) {
            return -2;
        }
        int i = sharedPreferencesTV.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE);
        int i2 = sharedPreferencesTV.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE);
        if (i == Integer.MIN_VALUE && i2 == Integer.MIN_VALUE) {
            return -2;
        }
        return sharedPreferencesTV.getInt("IABTCF_gdprApplies", -1);
    }

    public static String EO(Context context) {
        SharedPreferences sharedPreferencesTV;
        return (context == null || (sharedPreferencesTV = tV(context)) == null) ? "" : sharedPreferencesTV.getString(Cc, "");
    }

    private static SharedPreferences tV(Context context) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context);
        } catch (Exception unused) {
            return null;
        }
    }

    public static vCE aP() {
        if (cl.IlO() == null) {
            IllegalStateException illegalStateException = new IllegalStateException("context is null");
            Log.e("TTAD.SdkSettings", "context is null", illegalStateException);
            ApmHelper.reportCustomError("context is null", "context is null", illegalStateException);
            return AXM;
        }
        return IlO.IlO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public synchronized void MY() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.zPa;
        this.hp.IlO(this.zPa);
        this.bWL.IlO(this.zPa);
        EO.IlO(!z);
        this.zPa = true;
        new Object[]{"loadLocalData: finished, used", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), "ms"};
        if (!z) {
            com.bytedance.sdk.openadsdk.core.bWL.MY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.hp.6
                @Override // java.lang.Runnable
                public void run() {
                    if (EV.IlO()) {
                        hp.this.tV(1);
                        hp.this.IRy();
                    } else {
                        com.bytedance.sdk.openadsdk.multipro.aidl.IlO.IlO().MY();
                    }
                }
            }, 1000L);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String EO() {
        return this.bWL.IlO("aes_key", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int tV() {
        return this.bWL.IlO("max_tpl_cnts", 100);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public JSONObject Cc() {
        return (JSONObject) this.bWL.IlO("digest", null, Cc.IlO);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public long vCE() {
        return this.bWL.IlO("data_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public void Bc() {
        this.bWL.IlO().IlO("tt_sdk_settings").IlO("ab_test_param").IlO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public void IlO(JSONObject jSONObject, Cc.IlO ilO) {
        if (jSONObject == null || !jSONObject.has("dyn_draw_engine_url")) {
            return;
        }
        NV nv = this.bWL;
        String str = DmF;
        String strIlO = nv.IlO("dyn_draw_engine_url", str);
        final String strOptString = jSONObject.optString("dyn_draw_engine_url", str);
        if (!TextUtils.isEmpty(strIlO) && !TextUtils.isEmpty(strOptString) && !strOptString.equals(strIlO)) {
            com.bytedance.sdk.openadsdk.core.bWL.MY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.hp.7
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.equals(hp.this.bWL.IlO("dyn_draw_engine_url", hp.DmF), strOptString)) {
                        com.bytedance.sdk.component.adexpress.IlO.MY.Cc.MY().EO();
                    }
                }
            }, 5000L);
        }
        ilO.IlO("dyn_draw_engine_url", strOptString);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int IlO(String str) {
        if (str == null) {
            return 0;
        }
        return cl.tV().tl(str).es;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public void MY(JSONObject jSONObject, Cc.IlO ilO) {
        if (jSONObject.has("is_gdpr_user")) {
            int iOptInt = jSONObject.optInt("is_gdpr_user", -1);
            ilO.IlO("isGdprUser", (iOptInt == -1 || iOptInt == 1 || iOptInt == 0) ? iOptInt : -1);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean lEW() {
        return this.bWL.IlO("if_both_open", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String DmF() {
        return this.bWL.IlO("ab_test_version", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int NV() {
        return this.bWL.IlO("load_callback_strategy", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int EV() {
        return this.bWL.IlO("splash_video_load_strategy", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int IlO(String str, int i) {
        Integer num;
        Map map = (Map) this.bWL.IlO("perf_con_stats_rate", vCE, this.Bc);
        return (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) ? i : num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int wPn(String str) {
        Integer num;
        Map map = (Map) this.bWL.IlO("perf_con_applog_rate", null, this.kBB);
        if (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) {
            return 100;
        }
        return num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int VH() {
        return this.bWL.IlO("perf_con_drawable_code", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public Set<String> rp() {
        return KS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int hp() {
        KS();
        return this.cL;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int bWL() {
        KS();
        return this.f5405cl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean ea() {
        return this.bWL.IlO("allow_blind_mode_request_ad", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean zPa() {
        return this.bWL.IlO("support_gzip", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean cl() {
        return this.bWL.IlO("ad_revenue_enable", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean pFe() {
        return this.bWL.IlO("bus_con_adshow_check_enable", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int ts() {
        int iIlO = this.bWL.IlO("bus_con_token_thread_count", 4);
        if (iIlO <= 0 || iIlO > 30) {
            return 4;
        }
        return iIlO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String BO() {
        return this.bWL.IlO("bus_con_express_host", "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int dm() {
        return this.bWL.IlO("bus_con_behavior_count", 300);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String OW() {
        return this.bWL.IlO("bus_con_check_clz", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean tf() {
        return this.bWL.IlO("bus_con_url_check", 1) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean KT() {
        return this.bWL.IlO(IlO, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int uI() {
        return this.bWL.IlO(MY, 10000);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public float cJK() {
        return this.bWL.IlO(EO, 1.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int cL() {
        return this.bWL.IlO("loadedCallbackOpportunity", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String es() {
        return this.bWL.IlO("ab_test_param", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean xF() {
        return this.bWL.IlO("landingpage_new_style", -1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public long AXM() {
        return this.bWL.IlO(TypedValues.TransitionType.S_DURATION, 10000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int oeT() {
        return this.bWL.IlO(AppLovinMediationProvider.MAX, 50);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public Bc vAh() {
        return (Bc) this.bWL.IlO("insert_js_config", Bc.IlO, new Cc.MY<Bc>() { // from class: com.bytedance.sdk.openadsdk.core.settings.hp.8
            @Override // com.bytedance.sdk.openadsdk.core.settings.Cc.MY
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public Bc MY(String str) {
                return new Bc(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String kBB() {
        return this.bWL.IlO("playableLoadH5Url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int pP() {
        int iIlO = this.bWL.IlO("fetch_tpl_timeout_ctrl", 3000);
        if (iIlO <= 0) {
            return 3000;
        }
        return iIlO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int tl() {
        int iIlO = this.bWL.IlO("fetch_tpl_second", 0);
        if (iIlO <= 0) {
            return 0;
        }
        return iIlO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public void OOq() {
        String strOs = Os();
        if (TextUtils.isEmpty(strOs)) {
            return;
        }
        if (strOs.equals("zh-Hant")) {
            com.bytedance.sdk.component.utils.rp.IlO(cl.IlO(), "zh", "tw");
        } else {
            com.bytedance.sdk.component.utils.rp.IlO(cl.IlO(), strOs, null);
        }
        try {
            TTAdDislikeToast.onResourceUpdated();
        } catch (Throwable th) {
            oeT.EO("TTAD.SdkSettings", th.getMessage());
        }
    }

    private String Os() {
        return this.bWL.IlO("force_language", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean MY(String str) {
        return tl(str).EO == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean EO(String str) {
        return tl(str).oc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean tV(String str) {
        int i = tl(str).Cc;
        if (i != 1) {
            return i == 2 && xF.EO(cl.IlO()) != 0;
        }
        return xF.tV(cl.IlO());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean Cc(String str) {
        return tl(str).Bc == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int vCE(String str) {
        return tl(str).cL;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean Bc(String str) {
        return str == null || tl(str).bWL == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int lEW(String str) {
        if (str == null) {
            return 1500;
        }
        return tl(str).zPa;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int DmF(String str) {
        return tl(str).EV;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int NV(String str) {
        return tl(str).rp;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean EV(String str) {
        try {
            return tl(str).vAh != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean wPn() {
        return this.bWL.MY();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int rp(String str) {
        return tl(String.valueOf(str)).lEW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean hp(String str) {
        return rp(str) != 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int bWL(String str) {
        return tl(str).NV;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int IlO(String str, boolean z) {
        if (str == null) {
            return EO(z);
        }
        MY myTl = tl(str);
        return myTl.pP != -1 ? myTl.pP : EO(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean ea(String str) {
        return tl(str).oeT == 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean zPa(String str) {
        return str == null || DeviceUtils.NV(cl.IlO()) == 0 || tl(str).hp == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String oc() {
        return this.bWL.IlO("ads_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String vSq() {
        return this.bWL.IlO("settings_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String dY() {
        return this.bWL.IlO("app_log_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String lMM() {
        return this.bWL.IlO("policy_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int nvX() {
        return this.bWL.IlO("ivrv_downward", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String YA() {
        return this.bWL.IlO("dyn_draw_engine_url", DmF);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String mmj() {
        return this.bWL.IlO("dc", "TX");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int DM() {
        return this.bWL.IlO("isGdprUser", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int IlO(int i) {
        return tl(String.valueOf(i)).nvX;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int MY(int i) {
        return tl(String.valueOf(i)).MY;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int EO(int i) {
        return tl(String.valueOf(i)).DmF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int zLG() {
        return this.bWL.IlO("vbtt", 5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public JSONObject cl(String str) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(this.bWL.IlO("core_settings", ""));
            try {
                jSONObject2.put("ad_slot_setting", tl(str).YA);
                return jSONObject2;
            } catch (JSONException e) {
                e = e;
                jSONObject = jSONObject2;
                oeT.EO("TTAD.SdkSettings", "getCoreSettingJsonObj", e.getMessage());
                return jSONObject;
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int cL(String str) {
        return tl(str).xF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean es(String str) {
        return tl(str).AXM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int xF(String str) {
        return tl(str).tl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int AXM(String str) {
        return tl(str).OOq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int oeT(String str) {
        return tl(str).wPn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean vAh(String str) {
        return tl(str).dY;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int kBB(String str) {
        return tl(str).lMM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean pP(String str) {
        return cl.tV().tl(str).ea == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public MY tl(String str) {
        return EO.IlO(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean BS() {
        int iIlO = this.bWL.IlO("privacy_ad_enable", Integer.MAX_VALUE);
        if (iIlO == 1) {
            return true;
        }
        if (iIlO == 0) {
            return false;
        }
        int iEs = zLG.es();
        return iEs == 1 || iEs == 2 || iEs == 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int ssS() {
        int iIlO = this.bWL.IlO("privacy_personalized_ad", Integer.MAX_VALUE);
        if (iIlO != Integer.MAX_VALUE) {
            return iIlO;
        }
        int iEs = zLG.es();
        if (iEs == 1 || iEs == 2) {
            return 2;
        }
        return iEs != 3 ? 0 : 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean HTA() {
        return this.bWL.IlO("perf_con_apm_native", Integer.MAX_VALUE) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean HSR() {
        boolean z = this.bWL.IlO("bus_con_sec_type", Integer.MAX_VALUE) != 0;
        new Object[]{"secSdk type: ", Boolean.valueOf(z)};
        return z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean AK() {
        return this.bWL.IlO("bus_con_dislike_report_raw", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean quf() {
        return this.bWL.IlO("privacy_debug_unlock", 1) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean OOq(String str) {
        Set set = (Set) this.bWL.IlO("privacy_fields_allowed", Collections.emptySet(), Cc.MY);
        if (set.isEmpty()) {
            int iEs = zLG.es();
            if (iEs != 1) {
                if (iEs != 2 && iEs != 3) {
                    return false;
                }
                if (!"mcc".equals(str) && !"mnc".equals(str)) {
                    return false;
                }
            }
            return true;
        }
        return set.contains(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean Aw() {
        return this.bWL.IlO("privacy_app_reg", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean uvo() {
        return this.zPa;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean KC() {
        return this.bWL.IlO("global_rate", 1.0f) == 1.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean Ea() {
        return this.bWL.IlO("read_video_from_cache", 1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int Dxv() {
        int iIlO = this.bWL.IlO("perf_con_webview_cache_count", 0);
        if (iIlO < 0) {
            return 0;
        }
        return iIlO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int fdM() {
        int iIlO = this.bWL.IlO("perf_con_webview_cache_count_v3", 0);
        if (iIlO < 0) {
            return 0;
        }
        return iIlO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String[] hL() {
        Set<String> set;
        try {
            set = this.NV;
        } catch (Throwable unused) {
        }
        if (set == null || set.size() == 0) {
            JSONArray jSONArray = new JSONArray(this.bWL.IlO("gecko_hosts", (String) null));
            if (jSONArray.length() != 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.NV.add(jSONArray.getString(i));
                }
            }
            Set<String> setIlO = NV.IlO(this.NV);
            this.NV = setIlO;
            if (setIlO != null) {
                if (setIlO.size() == 0) {
                }
            }
            return null;
        }
        return (String[]) this.NV.toArray(new String[0]);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int Jz() {
        return this.bWL.IlO("blank_detect_rate", 30);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public JSONObject wD() {
        return (JSONObject) this.bWL.IlO("video_cache_config", null, Cc.IlO);
    }

    public long ao() {
        long jIlO = this.bWL.IlO("req_inter_min", 600000L);
        if (jIlO < 0 || jIlO > CalendarModelKt.MillisecondsIn24Hours) {
            return 600000L;
        }
        return jIlO;
    }

    public long XvI() {
        return this.bWL.IlO("last_req_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public void IlO(long j) {
        this.bWL.IlO().IlO("last_req_time", j).IlO();
    }

    void IRy() {
        if (EV.IlO()) {
            com.bytedance.sdk.openadsdk.core.bWL.MY().removeCallbacks(this.vAh);
            com.bytedance.sdk.openadsdk.core.bWL.MY().postDelayed(this.vAh, ao());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public void tV(int i) {
        IlO(i, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public void IlO(int i, boolean z) {
        if (!com.bytedance.sdk.openadsdk.core.bWL.Cc() && i != 1 && i != 2) {
            if (z) {
                this.es = true;
                return;
            }
            return;
        }
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.DmF.MY().tV())) {
                return;
            }
            if (this.es) {
                this.es = false;
                if (!z) {
                    z = true;
                }
            }
            long jXvI = XvI();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jAo = ao();
            long j = jCurrentTimeMillis - jXvI;
            if (z || j >= jAo) {
                if (!EV.IlO()) {
                    MY(i, z);
                } else if (this.ea.compareAndSet(false, true)) {
                    mmj.MY((com.bytedance.sdk.component.lEW.lEW) new EV(this, this.bWL, this.hp));
                    com.bytedance.sdk.openadsdk.core.bWL.MY().removeCallbacks(this.vAh);
                }
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("settings request error", "settings", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.EV.IlO
    public void IlO(boolean z) {
        this.ea.set(false);
        IRy();
        if (z) {
            HashMap map = new HashMap();
            Set<String> setLa = La();
            if (setLa != null && !setLa.isEmpty()) {
                map.put(PglSSConfig.CUSTOMINFO_KEY_ALLOWED_FIELDS, setLa);
            }
            String strHp = zLG.hp();
            if (!TextUtils.isEmpty(strHp)) {
                map.put(PglSSConfig.CUSTOMINFO_KEY_TRANSFER_HOST, strHp);
            }
            map.put(PglSSConfig.CUSTOMINFO_KEY_TARGET_IDC, eDn());
            com.bytedance.sdk.openadsdk.core.DmF.MY.MY().IlO(map);
            NST();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public void IlO(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("_tryFetRemoDat");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.oeT, intentFilter, 4);
            } else {
                context.registerReceiver(this.oeT, intentFilter);
            }
        } catch (Exception e) {
            oeT.IlO("TTAD.SdkSettings", "", e);
        }
        if (uvo()) {
            tV(1);
            IRy();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.hp$9, reason: invalid class name */
    class AnonymousClass9 extends BroadcastReceiver {
        private final Runnable MY = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.hp.9.1
            @Override // java.lang.Runnable
            public void run() {
                mmj.MY(new com.bytedance.sdk.component.lEW.lEW("LoadLocalData") { // from class: com.bytedance.sdk.openadsdk.core.settings.hp.9.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            hp.this.MY();
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        };

        AnonymousClass9() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            if (intent == null) {
                return;
            }
            mmj.MY(new com.bytedance.sdk.component.lEW.lEW("setting_receiver") { // from class: com.bytedance.sdk.openadsdk.core.settings.hp.9.2
                @Override // java.lang.Runnable
                public void run() {
                    String action = intent.getAction();
                    if ("_tryFetRemoDat".equals(action)) {
                        hp.this.IlO(intent.getIntExtra("_source", 0), intent.getBooleanExtra("_force", false));
                    } else if ("_dataChanged".equals(action)) {
                        com.bytedance.sdk.component.utils.DmF.IlO().removeCallbacks(AnonymousClass9.this.MY);
                        com.bytedance.sdk.component.utils.DmF.IlO().postDelayed(AnonymousClass9.this.MY, 10000L);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean nm() {
        if (com.bytedance.sdk.component.adexpress.tV.MY.IlO(cl.IlO())) {
            return this.bWL.IlO("support_rtl", false);
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int ii() {
        return this.bWL.IlO("bus_con_send_log_type", 1);
    }

    private Set<String> KS() {
        return (Set) this.bWL.IlO("perf_con_applog_send", this.pP, this.tl);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int Tx() {
        return this.bWL.IlO("perf_con_thread_stack_size", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean gQ() {
        int iIlO = this.hp.IlO("perf_con_apm", 100);
        if (iIlO == 0) {
            return false;
        }
        return iIlO < 0 || iIlO >= 100 || iIlO > ((int) (Math.random() * 100.0d));
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public long Hg() {
        return this.bWL.IlO("perf_con_adlog_expire_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean gm() {
        return this.bWL.IlO("perf_con_use_new_thread_pool", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean vZk() {
        return this.bWL.IlO("perf_con_is_new_net_thread", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean IlO(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        if (cryptDataScene == PangleEncryptConstant.CryptDataScene.GET_ADS || cryptDataScene == PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN) {
            return this.bWL.IlO("perf_con_crypt_V4_get_ad", false);
        }
        if (cryptDataScene == PangleEncryptConstant.CryptDataScene.APP_LOG) {
            return this.bWL.IlO("perf_con_crypt_V4_applog", false);
        }
        return this.bWL.IlO("perf_con_crypt_V4", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public JSONObject zTS() {
        return (JSONObject) this.bWL.IlO("perf_con_thread_pool_config", new JSONObject(), this.OOq);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean qz() {
        return this.bWL.IlO("perf_con_adlog_turn_off_retry_ad", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean qvT() {
        return this.bWL.IlO("perf_con_adlog_turn_off_retry_stats", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String aa() {
        return this.bWL.IlO("dual_event_url", (String) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int ED() {
        int iIlO = this.bWL.IlO("bus_con_auto_click_delay", 3000);
        if (iIlO <= 0) {
            return 3000;
        }
        return iIlO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public bWL PTq() {
        return (bWL) this.bWL.IlO("perf_con_track_url_strategy", bWL.IlO, this.lEW);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public int tN() {
        return this.bWL.IlO("perf_con_close_button_delay_check_time", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public Set<String> eeU() {
        return (Set) this.bWL.IlO("perf_con_drop2rt_skip_label_list", Collections.emptySet(), Cc.MY);
    }

    public static boolean BC() {
        return rp;
    }

    public static void IlO(rp.IlO ilO) {
        ConcurrentLinkedQueue<rp.IlO> concurrentLinkedQueue = xF;
        if (concurrentLinkedQueue.contains(ilO)) {
            return;
        }
        concurrentLinkedQueue.add(ilO);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean tU() {
        return this.bWL.IlO("bus_con_rewardedfull_link", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean jM() {
        return this.bWL.IlO("bus_con_video_keep_screen_on", 1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public void BES() {
        Cc.IlO IlO2 = this.bWL.IlO();
        IlO2.IlO("settings_url", "");
        IlO2.IlO();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public Set<String> La() {
        return (Set) this.bWL.IlO("privacy_fields_allowed", Collections.emptySet(), Cc.MY);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean uF() {
        return this.bWL.IlO("token_enable", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public boolean oc(String str) {
        Set set;
        if (TextUtils.isEmpty(str) || (set = (Set) this.bWL.IlO("token_adx_ids", Collections.emptySet(), Cc.MY)) == null || set.size() == 0) {
            return false;
        }
        return set.contains(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.vCE
    public String eDn() {
        return this.bWL.IlO("target_region", "");
    }
}
