package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public abstract class D1 {
    public static Map a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("networks");
        if (jSONArrayOptJSONArray2 == null) {
            return MapsKt.emptyMap();
        }
        int length = jSONArrayOptJSONArray2.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i);
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString = jSONObjectOptJSONObject2.optString("nn");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String string = StringsKt.trim((CharSequence) strOptString).toString();
                if (string.length() != 0 && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("activities")) != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Intrinsics.checkNotNull(next);
                        String string2 = StringsKt.trim((CharSequence) next).toString();
                        if (string2.length() != 0 && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(next)) != null) {
                            int length2 = jSONArrayOptJSONArray.length();
                            for (int i2 = 0; i2 < length2; i2++) {
                                String strOptString2 = jSONArrayOptJSONArray.optString(i2);
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                String string3 = StringsKt.trim((CharSequence) strOptString2).toString();
                                if (string3.length() != 0) {
                                    C1 c1 = new C1(string, string2);
                                    Object arrayList = linkedHashMap.get(string3);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        linkedHashMap.put(string3, arrayList);
                                    }
                                    List list = (List) arrayList;
                                    if (!list.contains(c1)) {
                                        list.add(c1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }
}
