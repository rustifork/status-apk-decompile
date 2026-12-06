package com.applovin.impl;

import com.applovin.mediation.MaxAdFormat;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public abstract class j3 extends a3 {
    protected j3(c3 c3Var, JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.mediation.h hVar, com.applovin.impl.sdk.l lVar) {
        super(c3Var, jSONObject, jSONObject2, hVar, lVar);
    }

    public float m0() {
        return b("viewability_min_alpha", ((Float) this.f4845a.a(z4.y1)).floatValue() / 100.0f);
    }

    public int n0() {
        return a("viewability_min_pixels", -1);
    }

    public int o0() {
        MaxAdFormat format = getFormat();
        z4 z4Var = format == MaxAdFormat.BANNER ? z4.r1 : format == MaxAdFormat.MREC ? z4.t1 : format == MaxAdFormat.LEADER ? z4.v1 : format == MaxAdFormat.NATIVE ? z4.x1 : null;
        if (z4Var != null) {
            return a("viewability_min_height", ((Integer) this.f4845a.a(z4Var)).intValue());
        }
        return 0;
    }

    public float p0() {
        return b("viewability_min_percentage_dp", -1.0f);
    }

    public float q0() {
        return b("viewability_min_percentage_pixels", -1.0f);
    }

    public long r0() {
        return a("viewability_timer_min_visible_ms", ((Long) this.f4845a.a(z4.z1)).longValue());
    }

    public int s0() {
        MaxAdFormat format = getFormat();
        z4 z4Var = format == MaxAdFormat.BANNER ? z4.q1 : format == MaxAdFormat.MREC ? z4.s1 : format == MaxAdFormat.LEADER ? z4.u1 : format == MaxAdFormat.NATIVE ? z4.w1 : null;
        if (z4Var != null) {
            return a("viewability_min_width", ((Integer) this.f4845a.a(z4Var)).intValue());
        }
        return 0;
    }

    public boolean t0() {
        return n0() >= 0 || p0() >= 0.0f || q0() >= 0.0f;
    }
}
