package com.inmobi.media;

import com.facebook.react.uimanager.ViewProps;
import kotlin.Lazy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class Jq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5971a;
    public final int b;
    public final int c;
    public final int d;

    public Jq(int i, int i2, int i3, int i4) {
        this.f5971a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("left", AbstractC4487g4.a(this.f5971a));
            jSONObject.put("top", AbstractC4487g4.a(this.b));
            jSONObject.put("right", AbstractC4487g4.a(this.c));
            jSONObject.put(ViewProps.BOTTOM, AbstractC4487g4.a(this.d));
            return jSONObject;
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            Ba.a(new C4570j3(e));
            return new JSONObject();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jq)) {
            return false;
        }
        Jq jq = (Jq) obj;
        return this.f5971a == jq.f5971a && this.b == jq.b && this.c == jq.c && this.d == jq.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + Hj.a(this.c, Hj.a(this.b, Integer.hashCode(this.f5971a) * 31, 31), 31);
    }

    public final String toString() {
        return "Insets(left=" + this.f5971a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + ")";
    }
}
