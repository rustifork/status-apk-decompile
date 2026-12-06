package com.applovin.impl;

import com.applovin.impl.sdk.m;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.v;
import com.applovin.impl.w4;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class v6 extends k5 {
    private final r2 g;
    private final Exception h;

    public v6(com.applovin.impl.sdk.l lVar, r2 r2Var, Exception exc) {
        super("TaskValidateLicense", lVar);
        this.g = r2Var;
        this.h = exc;
    }

    private String e() {
        return s0.a((String) this.f4823a.a(z4.v0), (String) this.f4823a.a(z4.w0), this.f4823a);
    }

    private JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        v.a aVarF = this.f4823a.B().f();
        JsonUtils.putBoolean(jSONObject, "dnt", aVarF.c());
        JsonUtils.putString(jSONObject, "dnt_code", aVarF.b().b());
        if (((Boolean) this.f4823a.a(z4.C3)).booleanValue() && StringUtils.isValidString(aVarF.a())) {
            JsonUtils.putString(jSONObject, "idfa", aVarF.a());
        }
        m.b bVarH = this.f4823a.B().H();
        if (((Boolean) this.f4823a.a(z4.D3)).booleanValue() && bVarH != null) {
            JsonUtils.putString(jSONObject, "idfv", bVarH.f5048a);
            JsonUtils.putInt(jSONObject, "idfv_scope", bVarH.b);
        }
        String strE = this.f4823a.y0().e();
        if (((Boolean) this.f4823a.a(z4.E3)).booleanValue() && StringUtils.isValidString(strE)) {
            JsonUtils.putString(jSONObject, "cuid", strE);
        }
        if (((Boolean) this.f4823a.a(z4.H3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "compass_random_token", this.f4823a.v());
        }
        if (((Boolean) this.f4823a.a(z4.J3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "applovin_random_token", this.f4823a.j0());
        }
        JsonUtils.putAll(jSONObject, (Map<String, ?>) this.f4823a.B().e());
        JSONObject jSONObject2 = new JSONObject();
        r2 r2Var = this.g;
        if (r2Var != null) {
            JsonUtils.putString(jSONObject2, "lsig", r2Var.d());
            JsonUtils.putString(jSONObject2, "lsigd", this.g.e());
            JsonUtils.putInt(jSONObject2, "r_code", this.g.c());
            JsonUtils.putInt(jSONObject2, "n", this.g.b());
        }
        Exception exc = this.h;
        if (exc != null) {
            JsonUtils.putStringIfValid(jSONObject2, "lvfr", exc.toString());
        }
        JsonUtils.putObject(jSONObject, "lvd", jSONObject2);
        return jSONObject;
    }

    private String g() {
        return s0.a((String) this.f4823a.a(z4.u0), (String) this.f4823a.a(z4.w0), this.f4823a);
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.f4823a).b(g()).a(e()).a(f()).c("POST").b(((Boolean) this.f4823a.a(z4.U5)).booleanValue()).a((Object) new JSONObject()).a(((Integer) this.f4823a.a(z4.w3)).intValue()).a(w4.a.a(((Integer) this.f4823a.a(z4.B5)).intValue())).a(), this.f4823a);
        aVar.c(z4.u0);
        aVar.b(z4.v0);
        this.f4823a.s0().a(aVar);
    }

    class a extends o6 {
        a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.l lVar) {
            super(aVar, lVar);
        }

        @Override // com.applovin.impl.o6, com.applovin.impl.r0.e
        public void a(String str, JSONObject jSONObject, int i) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "License Validation successful");
            }
            c5.b(b5.i, Boolean.FALSE, com.applovin.impl.sdk.l.p());
            Map map = CollectionUtils.map("code", String.valueOf(i));
            CollectionUtils.putStringIfValid("url", str, map);
            this.f4823a.x0().d(f2.l, map);
        }

        @Override // com.applovin.impl.o6, com.applovin.impl.r0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.b, "Failed to validate license: ");
            }
            if (!this.f4823a.c(z4.A).contains(String.valueOf(i))) {
                c5.b(b5.i, Boolean.FALSE, com.applovin.impl.sdk.l.p());
            }
            Map map = CollectionUtils.map("error_code", String.valueOf(i));
            CollectionUtils.putStringIfValid("error_message", str2, map);
            CollectionUtils.putStringIfValid("url", str, map);
            this.f4823a.x0().d(f2.m, map);
        }
    }
}
