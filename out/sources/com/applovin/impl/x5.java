package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.f6;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.v3;
import com.applovin.impl.w4;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import kotlin.UByte$$ExternalSyntheticBackport0;
import org.bouncycastle.i18n.ErrorBundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class x5 extends k5 {
    private final c3 g;
    private final JSONArray h;
    private final Context i;
    private final a.InterfaceC0182a j;

    public x5(c3 c3Var, JSONArray jSONArray, Context context, com.applovin.impl.sdk.l lVar, a.InterfaceC0182a interfaceC0182a) {
        super("TaskFetchMediatedAd", lVar, c3Var.b());
        this.g = c3Var;
        this.h = jSONArray;
        this.i = context;
        this.j = interfaceC0182a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JSONObject jSONObject) {
        try {
            s0.c(jSONObject, this.f4823a);
            s0.b(jSONObject, this.f4823a);
            s0.a(jSONObject, this.f4823a);
            n3.f(jSONObject, this.f4823a);
            n3.d(jSONObject, this.f4823a);
            n3.e(jSONObject, this.f4823a);
            n3.g(jSONObject, this.f4823a);
            this.f4823a.n().a();
            MaxAdFormat maxAdFormatA = this.g.a();
            MaxAdFormat fromString = MaxAdFormat.formatFromString(JsonUtils.getString(jSONObject, FirebaseAnalytics.Param.AD_FORMAT, null));
            if (maxAdFormatA == fromString) {
                a(jSONObject);
                return;
            }
            String strB = this.g.b();
            if (fromString == null) {
                if (com.applovin.impl.sdk.p.a()) {
                    this.c.b(this.b, "Mediated ad response is missing the ad format field for ad unit " + strB);
                }
                if (jSONObject.has(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS)) {
                    HashMap map = new HashMap(3);
                    CollectionUtils.putStringIfValid(ErrorBundle.DETAIL_ENTRY, "Missing ad format field", map);
                    CollectionUtils.putStringIfValid("ad_unit_id", strB, map);
                    CollectionUtils.putStringIfValid("mcode", JsonUtils.getString(jSONObject, "mcode", ""), map);
                    this.f4823a.E().a(f2.h1, this.b, map);
                }
                this.j.onAdLoadFailed(strB, MaxAdapterError.NO_FILL);
                return;
            }
            String label = fromString.getLabel();
            String label2 = maxAdFormatA.getLabel();
            String str = "Incorrect format (" + label + ") loaded for (" + label2 + ") ad. Please verify if the ad unit ID (" + strB + ") is assigned to the correct ad format.";
            if (q7.a(maxAdFormatA, fromString)) {
                com.applovin.impl.sdk.p.j(this.b, str);
                a(jSONObject);
                return;
            }
            m1.a(str, new Object[0]);
            com.applovin.impl.sdk.p.h(this.b, str);
            this.j.onAdLoadFailed(strB, new MaxAdapterError(MaxAdapterError.INVALID_CONFIGURATION, 0, str));
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("ad_unit_id", strB);
            CollectionUtils.putStringIfValid("name", label2, mapHashMap);
            CollectionUtils.putStringIfValid(ErrorBundle.DETAIL_ENTRY, label, mapHashMap);
            this.f4823a.E().a(f2.Z0, "incompatible_ad_format", mapHashMap);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Unable to process mediated ad response for ad unit " + this.g.b(), th);
            }
            throw new RuntimeException("Unable to process ad: " + th);
        }
    }

    private void c(JSONObject jSONObject) {
        JSONObject andResetCustomPostBodyData = this.f4823a.Z().getAndResetCustomPostBodyData();
        if (andResetCustomPostBodyData == null || !q7.h(com.applovin.impl.sdk.l.p())) {
            return;
        }
        JsonUtils.putAll(jSONObject, andResetCustomPostBodyData);
    }

    private void d(JSONObject jSONObject) {
        if (((Boolean) this.f4823a.a(z4.P4)).booleanValue()) {
            w3 w3VarA0 = this.f4823a.a0();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            u3 u3Var = u3.f;
            JsonUtils.putAll(jSONObject3, (Map<String, ?>) w3VarA0.a(u3Var, v3.a.AD_UNIT_ID));
            JsonUtils.putJSONObject(jSONObject2, "arpau", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            JsonUtils.putAll(jSONObject4, (Map<String, ?>) w3VarA0.a(u3Var, v3.a.AD_FORMAT));
            JsonUtils.putJSONObject(jSONObject2, "arpaf", jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            JsonUtils.putAll(jSONObject5, (Map<String, ?>) w3VarA0.a(u3.g, v3.a.AD));
            JsonUtils.putJSONObject(jSONObject2, "ttdasipa_ms", jSONObject5);
            JsonUtils.putJSONObject(jSONObject, "mediation_stats", jSONObject2);
        }
    }

    private String e() {
        return n3.a(this.f4823a);
    }

    private String f() {
        return n3.b(this.f4823a);
    }

    private JSONObject g() throws JSONException {
        Map mapA = this.f4823a.B().a((Map) null, false, true);
        mapA.putAll(this.g.c());
        JSONObject jSONObject = new JSONObject(mapA);
        e(jSONObject);
        h(jSONObject);
        f(jSONObject);
        c(jSONObject);
        g(jSONObject);
        d(jSONObject);
        return jSONObject;
    }

    private Map h() {
        HashMap map = new HashMap(4);
        map.put("AppLovin-Ad-Unit-Id", this.g.b());
        map.put("AppLovin-Ad-Format", this.g.a().getLabel());
        Map mapD = this.g.d();
        CollectionUtils.putObjectToStringIfValid("AppLovin-Retry-Attempt", mapD.get("retry_attempt"), map);
        CollectionUtils.putObjectToStringIfValid("AppLovin-Retry-Delay-Sec", mapD.get("retry_delay_sec"), map);
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        x5 x5Var;
        JSONObject jSONObjectG;
        HashMap map;
        MaxAdFormat maxAdFormatA = this.g.a();
        String strB = this.g.b();
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Fetching next ad for " + maxAdFormatA.getLabel() + " ad unit " + strB);
        }
        m2.a();
        if (((Boolean) this.f4823a.a(z4.X3)).booleanValue() && q7.k() && com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "User is connected to a VPN");
        }
        this.f4823a.R().a(f2.h0, maxAdFormatA, strB, (MaxError) null);
        if (((Boolean) this.f4823a.a(z4.P4)).booleanValue()) {
            w3 w3VarA0 = this.f4823a.a0();
            u3 u3Var = u3.f;
            w3VarA0.a(u3Var, v3.a(strB));
            w3VarA0.a(u3Var, v3.a(maxAdFormatA));
        }
        q7.a(this.f4823a, this.b);
        try {
            jSONObjectG = g();
            map = new HashMap();
            if (!((Boolean) this.f4823a.a(z4.E5)).booleanValue() && !((Boolean) this.f4823a.a(z4.C5)).booleanValue()) {
                map.put("rid", UUID.randomUUID().toString());
            }
            if (!((Boolean) this.f4823a.a(z4.n5)).booleanValue()) {
                map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f4823a.k0());
            }
            if (this.f4823a.u0().c()) {
                map.put("test_mode", "1");
            }
            List listB = this.f4823a.u0().b();
            String str = this.f4823a.p0().getExtraParameters().get("fan");
            if (listB != null && !listB.isEmpty()) {
                String strM = UByte$$ExternalSyntheticBackport0.m((CharSequence) com.amazon.a.a.o.b.f.f4369a, (Iterable) listB);
                map.put("filter_ad_network", strM);
                if (!this.f4823a.u0().c()) {
                    map.put("fhkZsVqYC7", "1");
                }
                if (this.f4823a.u0().d()) {
                    map.put("force_ad_network", strM);
                }
            } else if (StringUtils.isValidString(str)) {
                map.put("filter_ad_network", str);
            }
            x5Var = this;
        } catch (Throwable th) {
            th = th;
            x5Var = this;
        }
        try {
            a aVar = x5Var.new a(com.applovin.impl.sdk.network.a.a(this.f4823a).c("POST").a(h()).b(f()).a(e()).b(map).a(jSONObjectG).b(((Boolean) this.f4823a.a(t3.B8)).booleanValue()).a((Object) new JSONObject()).c(((Long) this.f4823a.a(t3.u7)).intValue()).a(((Integer) this.f4823a.a(z4.Z2)).intValue()).b(((Long) this.f4823a.a(t3.t7)).intValue()).a(w4.a.a(((Integer) this.f4823a.a(z4.t5)).intValue())).f(true).a(), this.f4823a, strB, maxAdFormatA);
            aVar.c(t3.r7);
            aVar.b(t3.s7);
            x5Var.f4823a.s0().a(aVar);
        } catch (Throwable th2) {
            th = th2;
            if (com.applovin.impl.sdk.p.a()) {
                x5Var.c.a(x5Var.b, "Unable to fetch ad for Ad Unit ID: " + strB, th);
            }
            a("", 0, th.getMessage());
        }
    }

    class a extends o6 {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f5124n;
        final /* synthetic */ MaxAdFormat o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.l lVar, String str, MaxAdFormat maxAdFormat) {
            super(aVar, lVar);
            this.f5124n = str;
            this.o = maxAdFormat;
        }

        @Override // com.applovin.impl.o6, com.applovin.impl.r0.e
        public void a(String str, JSONObject jSONObject, int i) {
            if (i != 200) {
                x5.this.a(str, i, null);
                return;
            }
            JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", this.m.a());
            JsonUtils.putLong(jSONObject, "ad_fetch_response_size", this.m.b());
            HashMap map = new HashMap(6);
            CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), map);
            CollectionUtils.putStringIfValid("code", String.valueOf(i), map);
            CollectionUtils.putStringIfValid("ad_unit_id", this.f5124n, map);
            CollectionUtils.putStringIfValid(FirebaseAnalytics.Param.AD_FORMAT, this.o.getLabel(), map);
            CollectionUtils.putStringIfValid("latency_ms", String.valueOf(this.m.a()), map);
            CollectionUtils.putStringIfValid("response_size", String.valueOf(this.m.b()), map);
            this.f4823a.R().d(f2.i0, map);
            x5.this.b(jSONObject);
        }

        @Override // com.applovin.impl.o6, com.applovin.impl.r0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            x5.this.a(str, i, str2);
            this.f4823a.E().a("fetchMediatedAd", str, i, str2);
        }
    }

    private void e(JSONObject jSONObject) throws JSONException {
        String strB = this.g.b();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ad_unit_id", strB);
        jSONObject2.put(FirebaseAnalytics.Param.AD_FORMAT, this.g.a().getLabel());
        Map map = CollectionUtils.map(this.g.d());
        com.applovin.impl.sdk.q qVarC0 = this.f4823a.c0();
        CollectionUtils.putStringIfValid("previous_request_id", qVarC0.b(strB), map);
        CollectionUtils.putStringIfValid("previous_loaded_request_id", qVarC0.a(strB), map);
        q.a aVarC = qVarC0.c(strB);
        if (aVarC != null) {
            if (Boolean.parseBoolean(this.f4823a.p0().getExtraParameters().get("esc"))) {
                map.put("previous_winning_network", "APPLOVIN_NETWORK");
                map.put("previous_winning_network_name", "AppLovin");
            } else {
                map.put("previous_winning_network", aVarC.a());
                map.put("previous_winning_network_name", aVarC.c());
            }
            if (this.f4823a.T() != null) {
                Queue<a3> queueC = this.f4823a.T().c(strB);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (a3 a3Var : queueC) {
                    arrayList.add(a3Var.c());
                    arrayList2.add(a3Var.getNetworkName());
                }
                CollectionUtils.putStringIfValid("queued_ad_networks", UByte$$ExternalSyntheticBackport0.m((CharSequence) com.amazon.a.a.o.b.f.f4369a, (Iterable) arrayList), map);
                CollectionUtils.putStringIfValid("queued_ad_network_names", UByte$$ExternalSyntheticBackport0.m((CharSequence) com.amazon.a.a.o.b.f.f4369a, (Iterable) arrayList2), map);
            }
        }
        jSONObject2.put("extra_parameters", CollectionUtils.toJson(map));
        jSONObject.put("ad_info", jSONObject2);
    }

    private void f(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("disabled", new JSONArray(this.f4823a.V().a()));
            jSONObject2.put("installed", y3.b(this.f4823a));
            jSONObject2.put("initialized", this.f4823a.U().b());
            jSONObject2.put("initialized_classnames", new JSONArray((Collection) this.f4823a.U().a()));
            jSONObject2.put("loaded_classnames", new JSONArray(this.f4823a.V().c()));
            jSONObject2.put("failed_classnames", new JSONArray(this.f4823a.V().b()));
            jSONObject.put("adapters_info", jSONObject2);
        } catch (Exception e) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Failed to populate adapter classNames", e);
            }
            throw new RuntimeException("Failed to populate classNames: " + e);
        }
    }

    private void a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        k5 h6Var;
        if (((Boolean) this.f4823a.a(t3.G8)).booleanValue()) {
            jSONObject2 = jSONObject;
            h6Var = new i6(this.g, jSONObject2, this.i, this.f4823a, this.j);
        } else {
            jSONObject2 = jSONObject;
            h6Var = new h6(this.g, jSONObject, this.i, this.f4823a, this.j);
        }
        long j = JsonUtils.getLong(jSONObject2, "process_waterfall_delay_ms", -1L);
        if (j > 0) {
            this.f4823a.s0().a(h6Var, f6.b.MEDIATION, j, true);
        } else {
            this.f4823a.s0().a(h6Var);
        }
    }

    private void h(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = this.h;
        if (jSONArray != null) {
            jSONObject.put("signal_data", jSONArray);
        }
    }

    private void g(JSONObject jSONObject) {
        JsonUtils.putObject(jSONObject, "sdk_extra_parameters", new JSONObject(this.f4823a.p0().getExtraParameters()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i, String str2) {
        MaxErrorImpl maxErrorImpl;
        String strB = this.g.b();
        if (com.applovin.impl.sdk.p.a()) {
            this.c.b(this.b, "Unable to fetch ad for ad unit " + strB + ": server returned " + i);
        }
        if (i == -1009) {
            maxErrorImpl = new MaxErrorImpl(-1009, str2);
        } else if (i == -1001) {
            maxErrorImpl = new MaxErrorImpl(-1001, str2);
        } else if (StringUtils.isValidString(str2)) {
            maxErrorImpl = new MaxErrorImpl(-1000, str2);
        } else {
            maxErrorImpl = new MaxErrorImpl(-1);
        }
        HashMap map = new HashMap(5);
        CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), map);
        CollectionUtils.putStringIfValid("code", String.valueOf(i), map);
        CollectionUtils.putStringIfValid("error_message", str2, map);
        CollectionUtils.putStringIfValid("ad_unit_id", strB, map);
        CollectionUtils.putStringIfValid(FirebaseAnalytics.Param.AD_FORMAT, this.g.a().getLabel(), map);
        this.f4823a.R().d(f2.j0, map);
        v2.a(this.j, strB, maxErrorImpl);
    }
}
