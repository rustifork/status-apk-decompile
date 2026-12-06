package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.network.a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w4;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinWebViewActivity;
import io.ktor.http.ContentDisposition;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public abstract class t5 extends k5 {
    protected final u g;
    private final String h;

    public t5(u uVar, String str, com.applovin.impl.sdk.l lVar) {
        super(str, lVar);
        this.g = uVar;
        this.h = lVar.b();
    }

    private Map g() {
        HashMap map = new HashMap(3);
        map.put("AppLovin-Zone-Id", this.g.e());
        if (this.g.f() != null) {
            map.put("AppLovin-Ad-Size", this.g.f().getLabel());
        }
        if (this.g.g() != null) {
            map.put("AppLovin-Ad-Type", this.g.g().getLabel());
        }
        return map;
    }

    protected abstract k5 a(JSONObject jSONObject);

    protected void a(int i, String str) {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.b(this.b, "Unable to fetch " + this.g + " ad: server returned " + i);
        }
        this.f4823a.g().a(f2.z, this.g, new AppLovinError(i, str));
    }

    protected void b(JSONObject jSONObject) {
        s0.c(jSONObject, this.f4823a);
        s0.b(jSONObject, this.f4823a);
        s0.a(jSONObject, this.f4823a);
        u.a(jSONObject);
        this.f4823a.s0().a(a(jSONObject));
    }

    protected abstract String e();

    protected abstract String f();

    protected Map h() {
        HashMap map = new HashMap(4);
        map.put("zone_id", this.g.e());
        if (this.g.f() != null) {
            map.put(ContentDisposition.Parameters.Size, this.g.f().getLabel());
        }
        if (this.g.g() != null) {
            map.put("require", this.g.g().getLabel());
        }
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        w4.a aVarA;
        Map map;
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Fetching next ad of zone: " + this.g);
        }
        if (((Boolean) this.f4823a.a(z4.X3)).booleanValue() && q7.k() && com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "User is connected to a VPN");
        }
        q7.a(this.f4823a, this.b);
        this.f4823a.g().a(f2.x, this.g, (AppLovinError) null);
        try {
            JSONObject andResetCustomPostBody = this.f4823a.l().getAndResetCustomPostBody();
            String str = "POST";
            if (((Boolean) this.f4823a.a(z4.k3)).booleanValue()) {
                aVarA = w4.a.a(((Integer) this.f4823a.a(z4.v5)).intValue());
                JSONObject jSONObject = new JSONObject(this.f4823a.B().a(h(), false, true));
                map = new HashMap();
                if (!((Boolean) this.f4823a.a(z4.G5)).booleanValue() && !((Boolean) this.f4823a.a(z4.C5)).booleanValue()) {
                    map.put("rid", UUID.randomUUID().toString());
                }
                if (!((Boolean) this.f4823a.a(z4.n5)).booleanValue()) {
                    map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f4823a.k0());
                }
                JsonUtils.putAll(jSONObject, andResetCustomPostBody);
                andResetCustomPostBody = jSONObject;
            } else {
                w4.a aVarA2 = w4.a.a(((Integer) this.f4823a.a(z4.w5)).intValue());
                Map mapA = q7.a(this.f4823a.B().a(h(), false, false));
                if (!((Boolean) this.f4823a.a(z4.O6)).booleanValue()) {
                    mapA.remove("video_decoders");
                }
                if (andResetCustomPostBody == null) {
                    str = "GET";
                    andResetCustomPostBody = null;
                }
                aVarA = aVarA2;
                map = mapA;
            }
            if (q7.h(a()) || q7.j(a())) {
                map.putAll(this.f4823a.l().getAndResetCustomQueryParams());
            }
            if (StringUtils.isValidString(this.h)) {
                map.put("sts", this.h);
            }
            a.C0190a c0190aF = com.applovin.impl.sdk.network.a.a(this.f4823a).b(f()).a(e()).b(map).c(str).a(g()).a((Object) new JSONObject()).a(((Integer) this.f4823a.a(z4.Z2)).intValue()).c(((Boolean) this.f4823a.a(z4.a3)).booleanValue()).d(((Boolean) this.f4823a.a(z4.b3)).booleanValue()).c(((Integer) this.f4823a.a(z4.Y2)).intValue()).a(aVarA).f(true);
            if (andResetCustomPostBody != null) {
                c0190aF.a(andResetCustomPostBody);
                c0190aF.b(((Boolean) this.f4823a.a(z4.R5)).booleanValue());
            }
            a aVar = new a(c0190aF.a(), this.f4823a);
            aVar.c(z4.l0);
            aVar.b(z4.m0);
            this.f4823a.s0().a(aVar);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Unable to fetch ad for zone id: " + this.g, th);
            }
            a(0, th.getMessage());
        }
    }

    class a extends o6 {
        a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.l lVar) {
            super(aVar, lVar);
        }

        @Override // com.applovin.impl.o6, com.applovin.impl.r0.e
        public void a(String str, JSONObject jSONObject, int i) {
            if (i == 200) {
                JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", this.m.a());
                JsonUtils.putLong(jSONObject, "ad_fetch_response_size", this.m.b());
                HashMap map = new HashMap(5);
                CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), map);
                CollectionUtils.putStringIfValid("code", String.valueOf(i), map);
                CollectionUtils.putStringIfValid("ad_zone_id", t5.this.g.e(), map);
                CollectionUtils.putStringIfValid("latency_ms", String.valueOf(this.m.a()), map);
                CollectionUtils.putStringIfValid("response_size", String.valueOf(this.m.b()), map);
                this.f4823a.g().d(f2.y, map);
                t5.this.b(jSONObject);
                return;
            }
            t5.this.a(i, MaxAdapterError.NO_FILL.getErrorMessage());
        }

        @Override // com.applovin.impl.o6, com.applovin.impl.r0.e
        public void a(String str, int i, String str2, JSONObject jSONObject) {
            t5.this.a(i, str2);
            this.f4823a.E().a("fetchAd", str, i, str2);
        }
    }
}
