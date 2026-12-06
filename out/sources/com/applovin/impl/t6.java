package com.applovin.impl;

import com.applovin.impl.r0;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w4;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public abstract class t6 extends k5 {
    protected t6(String str, com.applovin.impl.sdk.l lVar) {
        super(str, lVar);
    }

    protected abstract void a(JSONObject jSONObject);

    void a(JSONObject jSONObject, r0.e eVar) {
        Map mapC = s0.c(this.f4823a);
        if (((Boolean) this.f4823a.a(z4.J5)).booleanValue() || ((Boolean) this.f4823a.a(z4.C5)).booleanValue()) {
            JsonUtils.putAll(jSONObject, (Map<String, ?>) mapC);
            mapC = null;
        }
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.f4823a).b(s0.b(f(), this.f4823a)).a(s0.a(f(), this.f4823a)).b(mapC).a(jSONObject).c("POST").b(((Boolean) this.f4823a.a(z4.T5)).booleanValue()).a((Object) new JSONObject()).a(g()).a(w4.a.a(((Integer) this.f4823a.a(z4.A5)).intValue())).a(), this.f4823a, eVar);
        aVar.c(z4.n0);
        aVar.b(z4.o0);
        this.f4823a.s0().a(aVar);
    }

    protected JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        String strE = this.f4823a.y0().e();
        if (((Boolean) this.f4823a.a(z4.F3)).booleanValue() && StringUtils.isValidString(strE)) {
            JsonUtils.putString(jSONObject, "cuid", strE);
        }
        if (((Boolean) this.f4823a.a(z4.H3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "compass_random_token", this.f4823a.v());
        }
        if (((Boolean) this.f4823a.a(z4.J3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "applovin_random_token", this.f4823a.j0());
        }
        a(jSONObject);
        return jSONObject;
    }

    protected abstract String f();

    protected abstract int g();

    class a extends o6 {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ r0.e f5085n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.l lVar, r0.e eVar) {
            super(aVar, lVar);
            this.f5085n = eVar;
        }

        @Override // com.applovin.impl.o6, com.applovin.impl.r0.e
        public void a(String str, JSONObject jSONObject, int i) {
            this.f5085n.a(str, jSONObject, i);
        }

        @Override // com.applovin.impl.o6, com.applovin.impl.r0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            this.f5085n.a(str, i, str2, jSONObject);
        }
    }

    protected void a(int i) {
        s0.a(i, this.f4823a);
    }
}
