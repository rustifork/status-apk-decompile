package com.inmobi.media;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.facebook.device.yearclass.YearClass;
import com.google.android.gms.appset.AppSetIdInfo;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.RootConfig;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okio.Buffer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Gm {
    public static final void b() {
        HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("networkType", Y5.o()), TuplesKt.to("plType", "AB"));
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("AdGetSignalsCalled", mapHashMapOf, EnumC4704nm.f6602a);
    }

    public static String a(Map map, String str) throws JSONException {
        Map map2;
        String string;
        Z9 z9A = AbstractC4531hj.a("getToken", "AB");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter("AB", "placementType");
        Map map3 = AbstractC4962x1.a("AB", map).f6762a;
        if (map3 != null) {
            String str2 = (String) map3.get("tp");
            if (!TextUtils.isEmpty(str2)) {
                AbstractC4702nk.b = str2;
            }
            String str3 = (String) map3.get("tp-v");
            if (!TextUtils.isEmpty(str3)) {
                AbstractC4702nk.f6601a = str3;
            }
        }
        a();
        if (!AbstractC4674mk.c()) {
            if (z9A != null) {
                Intrinsics.checkNotNullExpressionValue("com.inmobi.media.Gm", "LOG_TAG");
                z9A.b("com.inmobi.media.Gm", "InMobi SDK is not initialised. Cannot fetch a token.");
            }
            a(90, jCurrentTimeMillis, z9A);
            return null;
        }
        Context context = AbstractC4674mk.f6581a;
        C4528hg c4528hg = context != null ? new C4528hg(context, z9A) : null;
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(RootConfig.class, "clazz");
        J4 j42 = AbstractC5020z4.f6856a;
        if (((RootConfig) j42.a(RootConfig.class)).getMonetizationDisabled()) {
            a(YearClass.CLASS_2012, jCurrentTimeMillis, z9A);
            if (z9A != null) {
                Intrinsics.checkNotNullExpressionValue("com.inmobi.media.Gm", "LOG_TAG");
                z9A.b("com.inmobi.media.Gm", "Monetization disabled. cannot provide token");
            }
            return null;
        }
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        Nm uidMap = new Nm(((AdConfig) j42.a(AdConfig.class)).getIncludeIds());
        Hm metaData = new Hm(str, map3);
        C4471fg c4471fgA = c4528hg != null ? c4528hg.a() : null;
        Intrinsics.checkNotNullParameter(uidMap, "uidMap");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        Intrinsics.checkNotNullParameter("https://www.123.com", "url");
        Intrinsics.checkNotNullParameter("https://www.123.com", "url");
        J4 j43 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
        SignalsConfig signalsConfig = (SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class);
        LinkedHashMap payload = new LinkedHashMap();
        String strA = AbstractC4408d9.a();
        if (strA != null) {
        }
        Intrinsics.checkNotNullParameter(payload, "<this>");
        C4394cn c4394cnA = AbstractC4366bn.a();
        String str4 = c4394cnA.f6381a;
        if (str4 != null) {
        }
        payload.put("is-unifid-service-used", String.valueOf(c4394cnA.b));
        AbstractC4550ia.e(payload);
        payload.put("d-media-volume", String.valueOf(Y5.f6284a.a(AbstractC4674mk.f6581a, false)));
        HashMap map4 = new HashMap();
        String string2 = new JSONObject(uidMap.a()).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        map4.put("u-id-map", string2);
        payload.putAll(map4);
        String str5 = metaData.f5922a;
        if (str5 != null) {
        }
        HashMap map5 = new HashMap();
        map5.putAll(AbstractC4992y4.f6830a);
        payload.putAll(map5);
        Map map6 = metaData.b;
        Intrinsics.checkNotNullParameter(payload, "<this>");
        if (map6 != null) {
            for (Map.Entry entry : map6.entrySet()) {
                String str6 = (String) entry.getKey();
                String str7 = (String) entry.getValue();
                if (!payload.containsKey(str6)) {
                    payload.put(str6, str7);
                }
            }
        }
        Intrinsics.checkNotNullParameter(payload, "<this>");
        J4 j44 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
        JSONObject ext = ((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getExt();
        if (ext != null && ext.length() > 0) {
            String string3 = ext.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            payload.put("im-ext", string3);
        }
        Intrinsics.checkNotNullParameter(payload, "<this>");
        Y5 y5 = Y5.f6284a;
        y5.getClass();
        if (Y5.s()) {
            if (AbstractC4601k6.e) {
                string = null;
            } else {
                string = AbstractC4601k6.c;
                if (string == null) {
                    Context context2 = AbstractC4674mk.f6581a;
                    if (context2 == null) {
                        string = null;
                    } else {
                        ConcurrentHashMap concurrentHashMap = Db.b;
                        Db dbA = Cb.a(context2, "display_info_store");
                        Intrinsics.checkNotNullParameter("gesture_margin", "key");
                        string = dbA.f5821a.getString("gesture_margin", null);
                    }
                    AbstractC4601k6.c = string;
                }
            }
            if (string != null) {
                payload.put("d-device-gesture-margins", string);
            }
        }
        AbstractC4550ia.d(payload);
        AbstractC4550ia.f(payload);
        AbstractC4550ia.a(payload);
        AbstractC4550ia.b(payload);
        payload.put("h-user-agent", AbstractC4674mk.b());
        Intrinsics.checkNotNullParameter(payload, "<this>");
        String str8 = AbstractC4757pi.f6639a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str9 = AbstractC4757pi.f6639a;
        if (str9 != null) {
            linkedHashMap.put("u-nip", str9);
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap != null) {
            payload.putAll(linkedHashMap);
        }
        payload.putAll(AbstractC4700ni.a());
        payload.putAll(AbstractC4601k6.c());
        payload.putAll(AbstractC4657m3.a());
        if (c4471fgA != null && (map2 = c4471fgA.f6433a) != null) {
            payload.putAll(map2);
        }
        Intrinsics.checkNotNullParameter(payload, "<this>");
        Lazy lazy = G0.c;
        if (!((CopyOnWriteArrayList) lazy.getValue()).isEmpty()) {
            String string4 = new JSONArray((Collection) lazy.getValue()).toString();
            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
            payload.put("u-r-crid", string4);
        }
        JSONObject jSONObjectA = H9.c.a();
        if (jSONObjectA.length() > 0) {
            String string5 = jSONObjectA.toString();
            Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
            payload.put("audioObject", string5);
        }
        AppSetIdInfo appSetIdInfo = V1.f6219a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        V1.a(linkedHashMap2);
        payload.putAll(linkedHashMap2);
        if (signalsConfig.getPublisher().getEnableAB()) {
            Intrinsics.checkNotNullParameter(payload, "<this>");
            JSONObject jSONObjectF = C4530hi.f6473a.f();
            if (jSONObjectF.length() > 0) {
                String string6 = jSONObjectF.toString();
                Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
                payload.put("extData", string6);
            }
        }
        Intrinsics.checkNotNullParameter(payload, "<this>");
        payload.put("u-appsecure", String.valueOf((int) U1.e));
        Intrinsics.checkNotNullParameter(payload, "<this>");
        if (C4629l5.e() && AbstractC4487g4.a(C4629l5.d())) {
            payload.put("ik", C4629l5.f);
            payload.put("c_data", C4629l5.d());
            Context context3 = AbstractC4674mk.f6581a;
            int i = 1;
            if (context3 != null) {
                ConcurrentHashMap concurrentHashMap2 = Db.b;
                Db dbA2 = Cb.a(context3, "c_data_store");
                Intrinsics.checkNotNullParameter("akv", "key");
                i = dbA2.f5821a.getInt("akv", 1);
            }
            payload.put("aKV", String.valueOf(i));
        }
        Intrinsics.checkNotNullParameter(payload, "<this>");
        JSONObject jSONObjectB = AbstractC5023z7.b();
        if (jSONObjectB != null) {
            String string7 = jSONObjectB.toString();
            Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
            payload.put("consentObject", string7);
        }
        Intrinsics.checkNotNullParameter(payload, "<this>");
        payload.putAll(U1.d);
        payload.putAll(y5.a(false));
        payload.putAll(AbstractC4464f9.a());
        AbstractC4550ia.c(payload);
        Li.a((HashMap) payload);
        Intrinsics.checkNotNullParameter(payload, "mHttpHeaders");
        payload.put("User-Agent", AbstractC4674mk.b());
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (!AbstractC5023z7.a()) {
            if (z9A != null) {
                Intrinsics.checkNotNullExpressionValue("com.inmobi.media.Gm", "LOG_TAG");
                z9A.b("com.inmobi.media.Gm", "get Signals failed - GDPR Compliance");
            }
            a(2141, jCurrentTimeMillis, z9A);
            return null;
        }
        a(jCurrentTimeMillis, z9A);
        if (z9A != null) {
            Intrinsics.checkNotNullExpressionValue("com.inmobi.media.Gm", "LOG_TAG");
            z9A.a("com.inmobi.media.Gm", "get signals success");
        }
        byte[] bArrEncode = Base64.encode(new Buffer().writeUtf8(AbstractC4487g4.a(payload)).readByteArray(), 8);
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "encode(...)");
        return new String(bArrEncode, Charsets.UTF_8);
    }

    public static void a(final int i, final long j, Z9 z9) {
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("com.inmobi.media.Gm", "LOG_TAG");
            z9.c("com.inmobi.media.Gm", "submitAdGetSignalsFailed - errorCode - " + i + ", startTime - " + j);
        }
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Gm$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Gm.a(j, i);
            }
        };
        Context context = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
        if (z9 != null) {
            z9.a();
        }
    }

    public static final void a(long j, int i) {
        HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("latency", Long.valueOf(System.currentTimeMillis() - j)), TuplesKt.to("networkType", Y5.o()), TuplesKt.to("errorCode", Integer.valueOf(i)), TuplesKt.to("plType", "AB"));
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("AdGetSignalsFailed", mapHashMapOf, EnumC4704nm.f6602a);
    }

    public static void a(final long j, Z9 z9) {
        if (z9 != null) {
            Intrinsics.checkNotNullExpressionValue("com.inmobi.media.Gm", "LOG_TAG");
            z9.c("com.inmobi.media.Gm", "submitAdGetSignalsSucceeded - startTime - " + j);
        }
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Gm$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                Gm.a(j);
            }
        };
        Context context = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
        if (z9 != null) {
            z9.a();
        }
    }

    public static final void a(long j) {
        HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("latency", Long.valueOf(System.currentTimeMillis() - j)), TuplesKt.to("networkType", Y5.o()), TuplesKt.to("plType", "AB"));
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("AdGetSignalsSucceeded", mapHashMapOf, EnumC4704nm.f6602a);
    }

    public static void a() {
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.Gm$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Gm.b();
            }
        };
        Context context = AbstractC4674mk.f6581a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC4674mk.h.submit(runnable);
    }
}
