package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.w4;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
class l5 extends k5 {
    l5(com.applovin.impl.sdk.l lVar) {
        super("TaskApiSubmitData", lVar);
    }

    private void b(JSONObject jSONObject) {
        com.applovin.impl.sdk.m mVarB = this.f4823a.B();
        Map mapP = mVarB.p();
        q7.a("platform", "type", mapP);
        q7.a("api_level", "sdk_version", mapP);
        JsonUtils.putObject(jSONObject, DeviceRequestsHelper.DEVICE_INFO_PARAM, new JSONObject(mapP));
        Map mapG = mVarB.G();
        q7.a("sdk_version", "applovin_sdk_version", mapG);
        q7.a("ia", "installed_at", mapG);
        JsonUtils.putObject(jSONObject, "app_info", new JSONObject(mapG));
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.d(this.b, "Submitting user data...");
        }
        Map mapC = s0.c(this.f4823a);
        JSONObject jSONObject = new JSONObject();
        b(jSONObject);
        if (((Boolean) this.f4823a.a(z4.I5)).booleanValue() || ((Boolean) this.f4823a.a(z4.C5)).booleanValue()) {
            JsonUtils.putAll(jSONObject, (Map<String, ?>) mapC);
            mapC = null;
        }
        a(mapC, jSONObject);
    }

    class a extends o6 {
        a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.l lVar) {
            super(aVar, lVar);
        }

        @Override // com.applovin.impl.o6, com.applovin.impl.r0.e
        public void a(String str, JSONObject jSONObject, int i) {
            l5.this.a(jSONObject);
        }

        @Override // com.applovin.impl.o6, com.applovin.impl.r0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            s0.a(i, this.f4823a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject, "results", new JSONArray()), 0, new JSONObject());
        this.f4823a.q0().a(z4.f, JsonUtils.getString(jSONObject2, "device_id", ""));
        this.f4823a.q0().a(z4.j, JsonUtils.getString(jSONObject2, "device_token", ""));
        s0.a(jSONObject2, this.f4823a);
    }

    private void a(Map map, JSONObject jSONObject) {
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.f4823a).b(s0.b("2.0/device", this.f4823a)).a(s0.a("2.0/device", this.f4823a)).b(map).a(jSONObject).c("POST").b(((Boolean) this.f4823a.a(z4.Q5)).booleanValue()).a((Object) new JSONObject()).a(((Integer) this.f4823a.a(z4.c3)).intValue()).a(w4.a.a(((Integer) this.f4823a.a(z4.z5)).intValue())).a(), this.f4823a);
        aVar.c(z4.n0);
        aVar.b(z4.o0);
        this.f4823a.s0().a(aVar);
    }
}
