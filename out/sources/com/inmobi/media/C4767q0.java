package com.inmobi.media;

import android.content.Context;
import com.google.android.gms.appset.AppSetIdInfo;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4767q0 extends AbstractC4550ia {
    public final Nm b;
    public final C4710o0 c;
    public final Cm d;
    public final C4471fg e;
    public final Z9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4767q0(String str, Nm nm, C4710o0 metaData, Cm timeoutConfig, C4471fg c4471fg, Z9 z9, boolean z) {
        super(str == null ? AdConfig.DEFAULT_AD_SERVER_URL : str);
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        Intrinsics.checkNotNullParameter(timeoutConfig, "timeoutConfig");
        this.b = nm;
        this.c = metaData;
        this.d = timeoutConfig;
        this.e = c4471fg;
        this.f = z9;
    }

    public final Mf a() {
        String string;
        Map map;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = AbstractC4674mk.c;
        if (str == null) {
            throw new IllegalArgumentException("Account Id cannot be null");
        }
        linkedHashMap.put("account_id", str);
        linkedHashMap.putAll(AbstractC4601k6.c());
        linkedHashMap.put("client-request-id", this.c.f6607a);
        linkedHashMap.put("sdk-flavor", "row");
        this.c.getClass();
        linkedHashMap.put("format", "unifiedSdkJson");
        String str2 = this.c.e;
        if (str2 != null) {
        }
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        C4394cn c4394cnA = AbstractC4366bn.a();
        String str3 = c4394cnA.f6381a;
        if (str3 != null) {
        }
        linkedHashMap.put("is-unifid-service-used", String.valueOf(c4394cnA.b));
        long j = this.c.c;
        if (j != Long.MIN_VALUE) {
            linkedHashMap.put("im-plid", String.valueOf(j));
        }
        AbstractC4550ia.e(linkedHashMap);
        linkedHashMap.putAll(AbstractC4657m3.a());
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        linkedHashMap.putAll(AbstractC4657m3.b());
        linkedHashMap.putAll(AbstractC4657m3.c());
        C4471fg c4471fg = this.e;
        if (c4471fg != null && (map = c4471fg.f6433a) != null) {
            linkedHashMap.putAll(map);
        }
        HashMap map2 = new HashMap();
        map2.putAll(AbstractC4992y4.f6830a);
        linkedHashMap.putAll(map2);
        String str4 = this.c.g;
        if (str4 != null) {
        }
        Map map3 = this.c.f;
        if (map3 != null) {
            linkedHashMap.putAll(map3);
        }
        this.c.getClass();
        linkedHashMap.put("int-origin", "im");
        AbstractC4550ia.d(linkedHashMap);
        AbstractC4550ia.f(linkedHashMap);
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        Lazy lazy = G0.c;
        if (!((CopyOnWriteArrayList) lazy.getValue()).isEmpty()) {
            String string2 = new JSONArray((Collection) lazy.getValue()).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            linkedHashMap.put("u-r-crid", string2);
        }
        linkedHashMap.put("m10n_context", Intrinsics.areEqual("others", this.c.d) ? "M10N_CONTEXT_OTHER" : "M10N_CONTEXT_ACTIVITY");
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        Y5.f6284a.getClass();
        HashMap map4 = null;
        if (Y5.s()) {
            if (AbstractC4601k6.e) {
                string = null;
            } else {
                string = AbstractC4601k6.c;
                if (string == null) {
                    Context context = AbstractC4674mk.f6581a;
                    if (context == null) {
                        string = null;
                    } else {
                        ConcurrentHashMap concurrentHashMap = Db.b;
                        Db dbA = Cb.a(context, "display_info_store");
                        Intrinsics.checkNotNullParameter("gesture_margin", "key");
                        string = dbA.f5821a.getString("gesture_margin", null);
                    }
                    AbstractC4601k6.c = string;
                }
            }
            if (string != null) {
                linkedHashMap.put("d-device-gesture-margins", string);
            }
        }
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
        JSONObject ext = ((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getExt();
        if (ext != null && ext.length() > 0) {
            String string3 = ext.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            linkedHashMap.put("im-ext", string3);
        }
        Map map5 = this.c.b;
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (map5 != null) {
            for (Map.Entry entry : map5.entrySet()) {
                String str5 = (String) entry.getKey();
                String str6 = (String) entry.getValue();
                if (!linkedHashMap.containsKey(str5)) {
                    linkedHashMap.put(str5, str6);
                }
            }
        }
        AbstractC4550ia.a(linkedHashMap);
        C4710o0 metaData = this.c;
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        String str7 = metaData.e;
        if (str7 != null && AbstractC4550ia.a(str7).length() > 0) {
            String string4 = AbstractC4550ia.a(str7).toString();
            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
            linkedHashMap.put("audioObject", string4);
        }
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        String str8 = AbstractC4757pi.f6639a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str9 = AbstractC4757pi.f6639a;
        if (str9 != null) {
            linkedHashMap2.put("u-nip", str9);
        } else {
            linkedHashMap2 = null;
        }
        if (linkedHashMap2 != null) {
            linkedHashMap.putAll(linkedHashMap2);
        }
        linkedHashMap.putAll(AbstractC4700ni.a());
        AppSetIdInfo appSetIdInfo = V1.f6219a;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        V1.a(linkedHashMap3);
        linkedHashMap.putAll(linkedHashMap3);
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (C4629l5.e() && AbstractC4487g4.a(C4629l5.d())) {
            linkedHashMap.put("ik", C4629l5.f);
            linkedHashMap.put("c_data", C4629l5.d());
            Context context2 = AbstractC4674mk.f6581a;
            int i = 1;
            if (context2 != null) {
                ConcurrentHashMap concurrentHashMap2 = Db.b;
                Db dbA2 = Cb.a(context2, "c_data_store");
                Intrinsics.checkNotNullParameter("akv", "key");
                i = dbA2.f5821a.getInt("akv", 1);
            }
            linkedHashMap.put("aKV", String.valueOf(i));
        }
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        linkedHashMap.put("u-appsecure", String.valueOf((int) U1.e));
        Nm nm = this.b;
        if (nm != null) {
            map4 = new HashMap();
            String string5 = new JSONObject(nm.a()).toString();
            Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
            map4.put("u-id-map", string5);
        }
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        if (map4 != null) {
            for (Map.Entry entry2 : map4.entrySet()) {
                linkedHashMap.put((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        J4 j42 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
        if (((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getPublisher().getEnableMCO()) {
            Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
            JSONObject jSONObjectF = C4530hi.f6473a.f();
            if (jSONObjectF.length() > 0) {
                String string6 = jSONObjectF.toString();
                Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
                linkedHashMap.put("extData", string6);
            }
        }
        AbstractC4550ia.b(linkedHashMap);
        boolean z = this.c.h;
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        linkedHashMap.putAll(U1.d);
        linkedHashMap.putAll(Y5.f6284a.a(z));
        linkedHashMap.putAll(AbstractC4464f9.a());
        AbstractC4550ia.c(linkedHashMap);
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        JSONObject jSONObjectB = AbstractC5023z7.b();
        if (jSONObjectB != null) {
            String string7 = jSONObjectB.toString();
            Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
            linkedHashMap.put("consentObject", string7);
        }
        this.c.getClass();
        Li.a((HashMap) linkedHashMap);
        Z9 z9 = this.f;
        if (z9 != null) {
            z9.c("AdNetworkRequest", linkedHashMap.toString());
        }
        String str10 = this.f6488a;
        LinkedHashMap mHttpHeaders = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(mHttpHeaders, "mHttpHeaders");
        mHttpHeaders.put("User-Agent", AbstractC4674mk.b());
        return new Mf(str10, mHttpHeaders, this.d, new B7(linkedHashMap), null, 48);
    }
}
