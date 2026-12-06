package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᘣ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0959 implements Comparable {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C1340 f2636;

    public C0959(C1340 c1340) {
        this.f2636 = c1340;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        JSONObject jSONObject;
        C0959 c0959 = (C0959) obj;
        synchronized (this) {
            jSONObject = this.f2636.f4036;
        }
        long jOptLong = jSONObject.optLong(StringFog.decrypt("udY=\n", "zaU0w2m9PYM=\n"));
        long jM11123 = c0959.m11123();
        if (jOptLong < jM11123) {
            return -1;
        }
        if (jOptLong != jM11123) {
            return 1;
        }
        long jM11121 = m11121();
        long jM111212 = c0959.m11121();
        if (jM11121 < jM111212) {
            return -1;
        }
        return jM11121 == jM111212 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0959.class != obj.getClass()) {
            return false;
        }
        return this.f2636.f4035.equals(((C0959) obj).f2636.f4035);
    }

    public final int hashCode() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2636.f4036;
        }
        if (jSONObject != null) {
            return m11122().hashCode();
        }
        return 0;
    }

    public final String toString() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2636.f4036;
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m11120() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2636.f4036;
        }
        return jSONObject.optString(StringFog.decrypt("GBWi\n", "bXzGNXQmi1k=\n"), null);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final long m11121() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2636.f4036;
        }
        return jSONObject.optInt(StringFog.decrypt("dWQ=\n", "EAqJxzlm1Qo=\n"));
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized JSONObject m11122() {
        return this.f2636.f4036;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m11124(int i, HashMap map) {
        JSONObject jSONObject = this.f2636.f4036;
        if (jSONObject != null) {
            AbstractC1138.m11247(jSONObject, i, map);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final long m11123() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2636.f4036;
        }
        return jSONObject.optLong(StringFog.decrypt("udY=\n", "zaU0w2m9PYM=\n"));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m11125(String str) {
        JSONObject jSONObject;
        try {
            synchronized (this) {
                jSONObject = this.f2636.f4036;
            }
            jSONObject.put(StringFog.decrypt("l8M8\n", "4qpY7bYhldw=\n"), str);
        } catch (JSONException unused) {
        }
    }
}
