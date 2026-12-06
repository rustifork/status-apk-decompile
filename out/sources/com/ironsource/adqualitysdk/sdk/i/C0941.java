package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᖬ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0941 extends AbstractC0958 {

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static final String f2595 = StringFog.decrypt("kEog\n", "4z5TCl23PSg=\n");

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final String f2594 = StringFog.decrypt("vhU=\n", "ymY/iIvYnm8=\n");

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static final String f2593 = StringFog.decrypt("Dns=\n", "ew9mjptIk7E=\n");

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static final String f2592 = StringFog.decrypt("g2jejQ==\n", "7gW/+711/go=\n");

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final int f2598 = (int) TimeUnit.SECONDS.toMillis(120);

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String f2597 = StringFog.decrypt("y9H4AET/Ag==\n", "u6OXdCuRcaM=\n");

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String f2596 = StringFog.decrypt("EcPudM2guQUH\n", "dK+LF7nS1ms=\n");

    public C0941(C1140 c1140) {
        this.f2634 = c1140;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final String m11107() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2635;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(StringFog.decrypt("E5q7\n", "ZujXCFAdhA4=\n"));
        return jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(StringFog.decrypt("aA==\n", "Df2e/16q4Ms=\n"), this.f2596) : this.f2596;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final long m11108() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2635;
        }
        return jSONObject.optLong(f2593, 0L);
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final long m11109() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2635;
        }
        return jSONObject.optLong(f2594, 0L);
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final int m11110() {
        JSONObject jSONObject;
        if (((C1095) AbstractC1094.m11178()).f3211) {
            synchronized (this) {
                jSONObject = this.f2635;
            }
            if (jSONObject.optBoolean(StringFog.decrypt("3LQTxg==\n", "uN1yoVRHbYY=\n"), false)) {
                return m11114();
            }
        }
        return m11118().optInt(StringFog.decrypt("JrI7\n", "S8RI414Id7k=\n"), 9850);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final int m11111() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2635;
        }
        return jSONObject.optInt(StringFog.decrypt("Os82\n", "V6pGdd6yOuM=\n"), 40);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final HashMap m11112() {
        JSONObject jSONObject;
        HashMap map = new HashMap();
        synchronized (this) {
            jSONObject = this.f2635;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(StringFog.decrypt("YwJSaQ==\n", "BXY7HbhjgGE=\n"));
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                int iOptInt = jSONObjectOptJSONObject.optInt(next, -1);
                if (iOptInt >= 0) {
                    map.put(next, Integer.valueOf(iOptInt));
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final List m11113() {
        JSONObject jSONObject;
        C1140 c1140 = this.f2634;
        JSONObject jSONObject2 = c1140.f3362;
        String str = c1140.f3363;
        List arrayList = new ArrayList();
        String str2 = AbstractC1138.f3356;
        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            arrayList = AbstractC1138.m11244(jSONArrayOptJSONArray);
        }
        synchronized (this) {
            jSONObject = this.f2635;
        }
        String strDecrypt = StringFog.decrypt("GnIj\n", "fwZbTZSvbGo=\n");
        List arrayList2 = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(strDecrypt);
        if (jSONArrayOptJSONArray2 != null) {
            arrayList2 = AbstractC1138.m11244(jSONArrayOptJSONArray2);
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final int m11114() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f2635;
        }
        return jSONObject.optInt(StringFog.decrypt("2hibZ+1ExA==\n", "vnH6AIAyt+E=\n"), 1000000);
    }
}
