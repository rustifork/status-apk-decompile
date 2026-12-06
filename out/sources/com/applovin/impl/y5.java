package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.r0;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.v;
import com.applovin.impl.w4;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class y5 extends k5 {
    private final r0.e g;

    public y5(r0.e eVar, com.applovin.impl.sdk.l lVar) {
        super("TaskFetchMediationDebuggerInfo", lVar, true);
        this.g = eVar;
    }

    protected Map e() {
        HashMap map = new HashMap();
        map.put("sdk_version", AppLovinSdk.VERSION);
        if (!((Boolean) this.f4823a.a(z4.n5)).booleanValue()) {
            map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f4823a.k0());
        }
        Map mapG = this.f4823a.B().G();
        map.put(CampaignEx.JSON_KEY_PACKAGE_NAME, String.valueOf(mapG.get(CampaignEx.JSON_KEY_PACKAGE_NAME)));
        map.put("app_version", String.valueOf(mapG.get("app_version")));
        Map mapN = this.f4823a.B().N();
        map.put("platform", String.valueOf(mapN.get("platform")));
        map.put("os", String.valueOf(mapN.get("os")));
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map mapE = e();
        JSONObject jSONObjectA = a(a());
        if (((Boolean) this.f4823a.a(z4.F5)).booleanValue() || ((Boolean) this.f4823a.a(z4.C5)).booleanValue()) {
            JsonUtils.putAll(jSONObjectA, (Map<String, ?>) mapE);
            mapE = null;
        }
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.f4823a).c("POST").b(n3.i(this.f4823a)).a(n3.h(this.f4823a)).b(mapE).a(jSONObjectA).a((Object) new JSONObject()).c(((Long) this.f4823a.a(t3.v7)).intValue()).a(w4.a.a(((Integer) this.f4823a.a(z4.u5)).intValue())).a(), this.f4823a, d());
        aVar.c(t3.r7);
        aVar.b(t3.s7);
        this.f4823a.s0().a(aVar);
    }

    class a extends o6 {
        a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.l lVar, boolean z) {
            super(aVar, lVar, z);
        }

        @Override // com.applovin.impl.o6, com.applovin.impl.r0.e
        public void a(String str, JSONObject jSONObject, int i) {
            y5.this.g.a(str, jSONObject, i);
        }

        @Override // com.applovin.impl.o6, com.applovin.impl.r0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            y5.this.g.a(str, i, str2, jSONObject);
        }
    }

    private JSONObject a(Context context) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putJsonArrayIfValid(jSONObject, "installed_mediation_adapters", y3.b(this.f4823a));
        JsonUtils.putBoolean(jSONObject, "is_tablet", AppLovinSdkUtils.isTablet(context));
        v.a aVarF = this.f4823a.B().f();
        JsonUtils.putStringIfValid(jSONObject, "dnt_code", aVarF.b().b());
        JsonUtils.putStringIfValid(jSONObject, "idfa", aVarF.a());
        Map mapM0 = this.f4823a.m0();
        if (!CollectionUtils.isEmpty(mapM0)) {
            JsonUtils.putJSONObject(jSONObject, "segments", new JSONObject(mapM0));
        }
        return jSONObject;
    }
}
