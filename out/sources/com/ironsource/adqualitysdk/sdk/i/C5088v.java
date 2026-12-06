package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C5088v {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static C5088v f562;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public HashMap f564;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final HashMap f565 = new HashMap();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Handler f563 = new Handler(Looper.getMainLooper());

    static {
        StringFog.decrypt("nVjNykmmdd2MVMzAToxE0JlS\n", "6Te4qSHiEKk=\n");
        StringFog.decrypt("A3+B\n", "YgvtADyh7es=\n");
        StringFog.decrypt("jik=\n", "/EVtTlSFaZs=\n");
        StringFog.decrypt("68sV\n", "haR7m9u/uK4=\n");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static synchronized C5088v m10856() {
        if (f562 == null) {
            f562 = new C5088v();
        }
        return f562;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized boolean m10859(Activity activity) {
        return EnumC5086u.f558 == m10860(activity);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized EnumC5086u m10860(Activity activity) {
        if (activity != null) {
            String name = activity.getClass().getName();
            if (m10858().containsKey(name)) {
                return (EnumC5086u) m10858().get(name);
            }
            if (m10861().containsKey(name)) {
                return (EnumC5086u) m10861().get(name);
            }
        }
        return EnumC5086u.m10855(AbstractC1094.m11178().mo11192());
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized HashMap m10858() {
        return new HashMap(this.f565);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized boolean m10857(Activity activity) {
        return EnumC5086u.f557 == m10860(activity);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized Map m10861() {
        JSONObject jSONObjectOptJSONObject;
        if (this.f564 == null) {
            this.f564 = new HashMap();
            C1140 c1140 = ((C1095) AbstractC1094.m11178()).f2634;
            if (c1140 != null) {
                jSONObjectOptJSONObject = c1140.f3362.optJSONObject(C1140.f3359);
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = c1140.f3361;
                }
            } else {
                jSONObjectOptJSONObject = null;
            }
            if (jSONObjectOptJSONObject != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    linkedHashMap.put(next, EnumC5086u.m10855(jSONObjectOptJSONObject.optString(next)));
                }
                this.f564 = linkedHashMap;
            }
        }
        return this.f564;
    }
}
