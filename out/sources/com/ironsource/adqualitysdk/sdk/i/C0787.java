package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Ꮀ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0787 {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final HashMap f2133;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final HashMap f2134;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final ArrayList f2135;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final ArrayList f2136;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final boolean f2137;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String f2138;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String f2139;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String f2140;

    static {
        StringFog.decrypt("emr8R72e4bp1bOFVsZc=\n", "NgOPM9jwhMg=\n");
        StringFog.decrypt("Ga7YxqM=\n", "atuoo9FYWEk=\n");
        StringFog.decrypt("EjzPI4yE8Hg=\n", "c168V/7lkww=\n");
        StringFog.decrypt("tVKVHzyQgA==\n", "2Df4fVni8wM=\n");
        StringFog.decrypt("cKfHKT8=\n", "A8KzXE+TrA0=\n");
        StringFog.decrypt("f3V2zZJt\n", "GgMTo+YeMqo=\n");
        StringFog.decrypt("rrvb3wYy1Q==\n", "w96vt2lWpqE=\n");
    }

    public C0787(String str, String str2, JSONObject jSONObject) {
        ArrayList arrayList;
        ArrayList arrayList2;
        HashMap linkedHashMap;
        this.f2140 = AbstractC0488.m10898(str2);
        this.f2139 = AbstractC0488.m10898(str);
        this.f2138 = AbstractC0488.m10898(jSONObject.optString(StringFog.decrypt("XaV/H7w=\n", "LtAPes4xLYg=\n")));
        this.f2137 = jSONObject.optBoolean(StringFog.decrypt("3HPVt0bonqc=\n", "vRGmwzSJ/dM=\n"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(StringFog.decrypt("7OM29PNMFQ==\n", "gYZblpY+ZhI=\n"));
        HashMap linkedHashMap2 = null;
        if (jSONArrayOptJSONArray != null) {
            arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strM10898 = AbstractC0488.m10898(jSONArrayOptJSONArray.optString(i));
                if (strM10898 != null) {
                    arrayList.add(strM10898);
                }
            }
        } else {
            arrayList = null;
        }
        this.f2136 = arrayList == null ? new ArrayList() : arrayList;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(StringFog.decrypt("uss+Vso=\n", "ya5KI7ohqoU=\n"));
        if (jSONArrayOptJSONArray2 != null) {
            arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                arrayList2.add(new C0779(jSONArrayOptJSONArray2.optJSONObject(i2)));
            }
        } else {
            arrayList2 = null;
        }
        this.f2135 = arrayList2 == null ? new ArrayList() : arrayList2;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(StringFog.decrypt("e6Uh7eAZ\n", "HtNEg5RqlgE=\n"));
        if (jSONObjectOptJSONObject != null) {
            linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, new C1234(jSONObjectOptJSONObject.optJSONObject(next)));
            }
        } else {
            linkedHashMap = null;
        }
        this.f2134 = linkedHashMap == null ? new HashMap() : linkedHashMap;
        C1143[] c1143Arr = {null};
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(StringFog.decrypt("5f6auO2x1g==\n", "iJvu0ILVpXc=\n"));
        if (jSONObjectOptJSONObject2 != null) {
            linkedHashMap2 = new LinkedHashMap();
            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                C1143 c1143 = new C1143(this, next2, jSONObjectOptJSONObject2.optJSONObject(next2), c1143Arr[0]);
                c1143Arr[0] = c1143;
                linkedHashMap2.put(next2, c1143);
            }
        }
        this.f2133 = linkedHashMap2 == null ? new HashMap() : linkedHashMap2;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList(this.f2133.values());
        Collections.sort(arrayList, new C0793());
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(((C1143) it.next()).toString());
            sb.append("\n\n");
        }
        return sb.toString();
    }
}
