package com.ironsource.adqualitysdk.sdk.i;

import android.os.Handler;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5077p {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final String f514 = StringFog.decrypt("RLoDXrZK10pggBdVplbESH66FF63\n", "ENNuO8U+tic=\n");

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final int f515;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public long f516;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public long f517;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public long f518;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public long f519;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public Boolean f520 = null;

    public C5077p(int i) {
        this.f515 = i;
        AbstractC1094 abstractC1094M11178 = AbstractC1094.m11178();
        C5075o c5075o = new C5075o(this);
        C1095 c1095 = (C1095) abstractC1094M11178;
        Handler handler = c1095.f3222;
        if (handler != null) {
            handler.post(new C1148(c1095, c5075o));
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m10839(JSONObject jSONObject) {
        boolean z;
        long jOptLong;
        try {
            if (jSONObject.optInt(StringFog.decrypt("Uo8r\n", "IeZPG2J5QH4=\n"), 1) == this.f515 || Math.abs((this.f518 - this.f519) - (jSONObject.optLong(StringFog.decrypt("6OGy\n", "jJXBzx3DzTg=\n")) - jSONObject.optLong(StringFog.decrypt("Lxc=\n", "WmOPnbXEBzE=\n")))) <= 10) {
                long jOptLong2 = jSONObject.optLong(StringFog.decrypt("2DI=\n", "rUZ1TTer0uA=\n")) + this.f517;
                jSONObject.put(StringFog.decrypt("Q8pL\n", "Nr4k1DkJ+ew=\n"), this.f517);
                z = true;
                jOptLong = jOptLong2;
            } else {
                jOptLong = jSONObject.optLong(StringFog.decrypt("xYYm\n", "ofJVL5FbRkQ=\n")) + this.f516;
                jSONObject.put(StringFog.decrypt("XGvr\n", "KBiEMd7eXFE=\n"), this.f516);
                z = false;
            }
            jSONObject.put(AbstractC1232.f3801, jOptLong);
            if (!this.f520.booleanValue()) {
                jSONObject.put(StringFog.decrypt("h29/\n", "8xwMtVyJQfc=\n"), false);
            }
            m10840(jSONObject, z);
            m10841(jSONObject, z);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m10842(JSONObject jSONObject) {
        if (!jSONObject.has(StringFog.decrypt("VgR1\n", "I3AaxsxMtdk=\n")) && !jSONObject.has(StringFog.decrypt("D6eA\n", "e9Tvk2lTXcs=\n")) && this.f520 != null) {
            try {
                m10839(jSONObject);
                return true;
            } catch (Exception e) {
                AbstractC1303.m11318(f514, StringFog.decrypt("jmc4j7KEfR2ldiKSr8pnHqJ7LcCl0msKvw==\n", "yxVK4MCkDmQ=\n"), (Throwable) e, false);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10841(JSONObject jSONObject, boolean z) {
        Long lValueOf;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(StringFog.decrypt("VzPxg3b6X+VT\n", "O1KC9yKVKoY=\n"));
            if (jSONObjectOptJSONObject != null) {
                if (z) {
                    long jOptLong = jSONObjectOptJSONObject.optLong(StringFog.decrypt("/A==\n", "icX9cVeI7tc=\n"));
                    lValueOf = jOptLong > 0 ? Long.valueOf(jOptLong + this.f517) : null;
                } else {
                    long jOptLong2 = jSONObjectOptJSONObject.optLong(StringFog.decrypt("qw==\n", "38B1iOMK448=\n"));
                    if (jOptLong2 > 0) {
                        lValueOf = Long.valueOf(jOptLong2 + this.f516);
                    }
                }
                if (lValueOf != null) {
                    jSONObjectOptJSONObject.put(StringFog.decrypt("Tg==\n", "Or4WXlTSPRM=\n"), lValueOf);
                }
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m10840(JSONObject jSONObject, boolean z) {
        long jOptLong;
        long j;
        if (jSONObject.has(StringFog.decrypt("bKc2\n", "H9NFrmBWWRo=\n"))) {
            if (z) {
                jOptLong = jSONObject.optLong(StringFog.decrypt("4SqY\n", "kl/sRum39gU=\n"));
                j = this.f517;
            } else {
                jOptLong = jSONObject.optLong(StringFog.decrypt("mD2o\n", "60nbItk6lpo=\n"));
                j = this.f516;
            }
            try {
                jSONObject.put(StringFog.decrypt("xyoL\n", "tF54XyDVMUk=\n"), jOptLong + j);
            } catch (JSONException unused) {
            }
        }
    }
}
