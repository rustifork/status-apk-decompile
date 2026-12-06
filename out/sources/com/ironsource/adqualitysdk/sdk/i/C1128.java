package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ⁿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1128 {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public S0 f3321;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final ArrayList f3322 = new ArrayList();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final Context f3323;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final AbstractC0548 f3324;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final C0628 f3325;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C1134 f3326;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0865 f3327;

    public C1128(Context context, C0865 c0865, C1134 c1134, C0628 c0628, AbstractC0548 abstractC0548) {
        this.f3327 = c0865;
        this.f3326 = c1134;
        this.f3325 = c0628;
        this.f3324 = abstractC0548;
        this.f3323 = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m11234() {
        for (C1212 c1212 : this.f3322) {
            C1165 c1165 = c1212.f3712;
            c1165.getClass();
            AbstractC5073n.m10815(new C1188(c1165));
            C1165 c11652 = c1212.f3712;
            c11652.getClass();
            AbstractC5073n.m10815(new C1166(c11652));
            C1165 c11653 = c1212.f3712;
            c11653.getClass();
            AbstractC5073n.m10815(new C1176(c11653));
            if (c1212.f3716 != null) {
                AbstractC1240 abstractC1240M11298 = AbstractC1240.m11298();
                C0621 c0621 = c1212.f3716;
                synchronized (abstractC1240M11298) {
                    abstractC1240M11298.f3821.remove(c0621);
                }
                c1212.f3716 = null;
            }
            C0854 c0854 = c1212.f3715;
            if (c0854 != null) {
                c0854.m11040();
                c1212.f3715 = null;
            }
            c1212.f3717 = null;
        }
        AbstractC5073n.m10815(new C1135(this));
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final synchronized boolean m11235() {
        return this.f3324.mo10872();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m11236() {
        LinkedHashMap linkedHashMap;
        String strM10930 = this.f3324.m10930();
        String str = null;
        if (TextUtils.isEmpty(strM10930) || StringFog.decrypt("/eqBNFTicw==\n", "uKTAdhinN9k=\n").equals(strM10930) || StringFog.decrypt("VqWNBrxG7Z8=\n", "EuzeR/4KqNs=\n").equals(strM10930)) {
            return null;
        }
        C0865 c0865 = this.f3327;
        String strM109302 = this.f3324.m10930();
        if (c0865.f2347 == null) {
            JSONObject jSONObjectOptJSONObject = c0865.f2354.optJSONObject(C0865.f2343);
            if (jSONObjectOptJSONObject != null) {
                linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    linkedHashMap.put(next, jSONObjectOptJSONObject.optString(next, null));
                }
            } else {
                linkedHashMap = null;
            }
            if (linkedHashMap != null) {
                ArrayList<String> arrayList = new ArrayList(linkedHashMap.keySet());
                Collections.sort(arrayList, new C0867());
                for (String str2 : arrayList) {
                    if (AbstractC0806.m11022(strM109302, str2) >= 0) {
                        str = (String) linkedHashMap.get(str2);
                    }
                }
                c0865.f2347 = str;
            }
        }
        return c0865.f2347;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized ArrayList m11237() {
        if (this.f3322 != null) {
            return new ArrayList(this.f3322);
        }
        return new ArrayList();
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C0833 m11238(C0787 c0787) {
        if (c0787 != null) {
            return new C0833(c0787, m11238((C0787) this.f3327.m11044().get(c0787.f2138)));
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m11239() {
        if (this.f3324.mo10872()) {
            for (C1212 c1212 : m11237()) {
                this.f3327.m11045().f2478.m11059(c1212.f3721.f2268.f2140, c1212);
            }
        }
    }
}
