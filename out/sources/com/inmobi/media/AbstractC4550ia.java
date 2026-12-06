package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.location.Location;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ia, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4550ia {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6488a;

    public AbstractC4550ia(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f6488a = url;
    }

    public static void b(LinkedHashMap linkedHashMap) {
        Pair pair;
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        Y5.f6284a.getClass();
        Pair pairK = Y5.k();
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (pairK != null) {
            linkedHashMap.put(pairK.getFirst(), pairK.getSecond());
        }
        Pair pairM = Y5.m();
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (pairM != null) {
            linkedHashMap.put(pairM.getFirst(), pairM.getSecond());
        }
        Pair pair2 = Y5.j;
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (pair2 != null) {
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        Context context = AbstractC4674mk.f6581a;
        Pair pair3 = null;
        if (context == null) {
            pair = null;
        } else {
            Intent intentA = AbstractC4487g4.a(context, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            pair = new Pair("d-bat-chrg", (intentA != null ? intentA.getIntExtra("status", -1) : -1) == 2 ? "1" : "0");
        }
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (pair != null) {
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Pair pairQ = Y5.q();
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (pairQ != null) {
            linkedHashMap.put(pairQ.getFirst(), pairQ.getSecond());
        }
        Pair pairH = Y5.h();
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (pairH != null) {
            linkedHashMap.put(pairH.getFirst(), pairH.getSecond());
        }
        Context context2 = AbstractC4674mk.f6581a;
        if (context2 != null) {
            Intent intentA2 = AbstractC4487g4.a(context2, (BroadcastReceiver) null, new IntentFilter("android.intent.action.HEADSET_PLUG"));
            pair3 = (intentA2 == null || intentA2.getIntExtra("state", 0) != 1) ? new Pair("d-w-h", "0") : new Pair("d-w-h", "1");
        }
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (pair3 != null) {
            linkedHashMap.put(pair3.getFirst(), pair3.getSecond());
        }
        Pair pairI = Y5.i();
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (pairI != null) {
            linkedHashMap.put(pairI.getFirst(), pairI.getSecond());
        }
        Pair pairJ = Y5.j();
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (pairJ != null) {
            linkedHashMap.put(pairJ.getFirst(), pairJ.getSecond());
        }
        Pair pairF = Y5.f();
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (pairF != null) {
            linkedHashMap.put(pairF.getFirst(), pairF.getSecond());
        }
        Pair pairL = Y5.l();
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (pairL != null) {
            linkedHashMap.put(pairL.getFirst(), pairL.getSecond());
        }
    }

    public static void c(LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        C4995y7 c4995y7 = C4995y7.f6833a;
        c4995y7.getClass();
        SignalsConfig.FraudSignals config = C4995y7.b();
        C4995y7.c = config;
        HashMap map = new HashMap();
        if (config.getJailBrokenEnabled()) {
            Intrinsics.checkNotNullParameter(config, "config");
            if (config.getJailBrokenEnabled() ? ((Boolean) C4995y7.d.getValue(c4995y7, C4995y7.b[0])).booleanValue() : false) {
                map.put("d-jb", "1");
            }
        }
        if (config.getDebuggerAttachedEnabled()) {
            Intrinsics.checkNotNullParameter(config, "config");
            if (config.getDebuggerAttachedEnabled() ? ((Boolean) C4995y7.e.getValue(c4995y7, C4995y7.b[1])).booleanValue() : false) {
                map.put("u-ada", "1");
            }
        }
        if (config.getHookEnabled()) {
            Intrinsics.checkNotNullParameter(config, "config");
            if (config.getHookEnabled() ? ((Boolean) C4995y7.f.getValue(c4995y7, C4995y7.b[2])).booleanValue() : false) {
                map.put("u-ah", "1");
            }
        }
        Intrinsics.checkNotNullParameter(config, "config");
        long jLongValue = config.getAppInstallTimeEnabled() ? ((Number) C4995y7.g.getValue(c4995y7, C4995y7.b[3])).longValue() : 0L;
        if (config.getAppInstallTimeEnabled() && jLongValue > 0) {
            map.put("u-ait", String.valueOf(jLongValue));
        }
        Intrinsics.checkNotNullParameter(config, "config");
        String str = config.getInstallSourceEnabled() ? (String) C4995y7.h.getValue(c4995y7, C4995y7.b[4]) : null;
        if (config.getInstallSourceEnabled() && str != null && !StringsKt.isBlank(str)) {
            map.put("u-appIS", str);
        }
        linkedHashMap.putAll(map);
    }

    public static void e(LinkedHashMap linkedHashMap) {
        String string;
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        C4666mc c4666mc = C4666mc.f6575a;
        HashMap map = new HashMap();
        Oi oi = Kk.f5990a;
        Context context = AbstractC4674mk.f6581a;
        if (context != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            ConcurrentHashMap concurrentHashMap = Db.b;
            Db dbA = Cb.a(context, "coppa_store");
            Intrinsics.checkNotNullParameter("im_accid", "key");
            string = dbA.f5821a.getString("im_accid", null);
        } else {
            string = null;
        }
        Location locationA = (string == null || Kk.a().getLocationEnabled()) ? C4666mc.a() : null;
        HashMap mapA = locationA != null ? C4666mc.a(locationA, true, Og.a(AbstractC4674mk.f6581a, "android.permission.ACCESS_FINE_LOCATION") ? C4666mc.a(1, 3) : null) : C4666mc.a(AbstractC4700ni.b(), false, null);
        for (Map.Entry entry : mapA.entrySet()) {
            map.put((String) entry.getKey(), entry.getValue().toString());
        }
        linkedHashMap.putAll(map);
        C4666mc c4666mc2 = C4666mc.f6575a;
        HashMap map2 = new HashMap();
        String str = "DENIED";
        if (C4666mc.d() && C4666mc.e()) {
            str = "AUTHORISED";
        }
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = str.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map2.put("loc-consent-status", lowerCase);
        linkedHashMap.putAll(map2);
    }

    public static void f(LinkedHashMap linkedHashMap) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        C5036zk c5036zk = C5036zk.f6866a;
        c5036zk.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        boolean zIsForegroundBackgroundModelEnabled = C5036zk.b().isForegroundBackgroundModelEnabled();
        if (C5036zk.b().getSigControlList().contains(0)) {
            linkedHashMap2.put("st", Long.valueOf(zIsForegroundBackgroundModelEnabled ? C5036zk.k : C5036zk.f));
        }
        long j = AbstractC4674mk.e.get();
        if (j > 0) {
            linkedHashMap2.put("tst", Long.valueOf(j));
        }
        if (C5036zk.b().getSigControlList().contains(5)) {
            C4344b2 c4344b2 = C5036zk.p;
            KProperty[] kPropertyArr = C5036zk.b;
            if (((Number) c4344b2.getValue(c5036zk, kPropertyArr[0])).intValue() != -1) {
                linkedHashMap2.put("cnt", Integer.valueOf(((Number) c4344b2.getValue(c5036zk, kPropertyArr[0])).intValue()));
            }
        }
        if (C5036zk.b().getSigControlList().contains(6)) {
            C4344b2 c4344b22 = C5036zk.q;
            KProperty[] kPropertyArr2 = C5036zk.b;
            if (((Number) c4344b22.getValue(c5036zk, kPropertyArr2[1])).intValue() != -1) {
                linkedHashMap2.put("u-ret", Integer.valueOf(((Number) c4344b22.getValue(c5036zk, kPropertyArr2[1])).intValue()));
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) C5036zk.g);
        if (!C5036zk.b().getSigControlList().contains(1)) {
            mutableList.set(0, -1);
        }
        if (!C5036zk.b().getSigControlList().contains(2)) {
            mutableList.set(1, -1);
        }
        if (!C5036zk.b().getSigControlList().contains(3)) {
            mutableList.set(2, -1);
        }
        if (!C5036zk.b().getSigControlList().contains(4)) {
            mutableList.set(3, -1);
        }
        if (!(mutableList instanceof Collection) || !mutableList.isEmpty()) {
            Iterator it = mutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((Number) it.next()).intValue() != -1) {
                    linkedHashMap2.put("dep", mutableList);
                    break;
                }
            }
        }
        if (zIsForegroundBackgroundModelEnabled && C5036zk.b().getSigControlList().contains(7) && C5036zk.j.get()) {
            linkedHashMap2.put("f-dur", Long.valueOf(AbstractC4674mk.d.get() ? (System.currentTimeMillis() - C5036zk.l) + C5036zk.f6867n : C5036zk.f6867n));
        }
        try {
            jSONObject = new JSONObject(linkedHashMap2);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        if (jSONObject.length() > 0) {
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            linkedHashMap.put("sData", string);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(LinkedHashMap linkedHashMap) {
        boolean z;
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (H5.a(AbstractC4674mk.f6581a) != null) {
            J4 j4 = AbstractC5020z4.f6856a;
            Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
            z = ((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getCctEnabled();
        }
        linkedHashMap.put("cct-enabled", String.valueOf(z));
    }

    public static void d(LinkedHashMap linkedHashMap) {
        SharedPreferences sharedPreferencesA;
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        String strValueOf = "";
        if (AbstractC4674mk.f6581a != null && (sharedPreferencesA = Dk.a()) != null && sharedPreferencesA.contains("IABGPP_HDR_GppString")) {
            strValueOf = String.valueOf(sharedPreferencesA.getString("IABGPP_HDR_GppString", ""));
        }
        if (AbstractC4487g4.a(strValueOf)) {
            linkedHashMap.put("gpp", strValueOf);
        }
    }

    public static JSONObject a(String str) throws JSONException {
        if (Intrinsics.areEqual(str, "banner")) {
            return H9.c.a();
        }
        if (Intrinsics.areEqual("audio", str)) {
            D9 d9 = D9.c;
            JSONObject jSONObject = new JSONObject();
            long j = d9.f5776a / 1000;
            if (j != 0) {
                jSONObject.put("a-lastAudioPlayedTs", String.valueOf(j));
            }
            int i = d9.b;
            if (i > 0) {
                jSONObject.put("a-audioFreq", String.valueOf(i));
            }
            Context context = AbstractC4674mk.f6581a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db dbA = Cb.a(context, "audio_pref_file");
                Intrinsics.checkNotNullParameter("user_mute_count", "key");
                int i2 = dbA.f5821a.getInt("user_mute_count", -1);
                if (i2 > 0) {
                    jSONObject.put("a-umc", String.valueOf(i2));
                }
            }
            return jSONObject;
        }
        return new JSONObject();
    }
}
