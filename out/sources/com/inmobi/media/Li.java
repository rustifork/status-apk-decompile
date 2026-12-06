package com.inmobi.media;

import android.os.Build;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Li {
    public static final Map a(Map map) {
        if (!Ki.f5988a) {
            return map == null ? MapsKt.emptyMap() : map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("X-Build-Id", Build.ID), TuplesKt.to("X-Android-Version", Build.VERSION.RELEASE), TuplesKt.to("X-Build-Model", Build.MODEL));
        String strB = Ki.b();
        if (strB != null) {
            if (StringsKt.isBlank(strB)) {
                strB = null;
            }
            if (strB != null) {
                mapMutableMapOf.put("X-WebView-Version", strB);
            }
        }
        for (Map.Entry entry : mapMutableMapOf.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, str2);
            }
        }
        return linkedHashMap;
    }

    public static final void a(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (Ki.f5988a) {
            Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("d-build-v", Build.ID), TuplesKt.to("os-v", Build.VERSION.RELEASE), TuplesKt.to("d-build-model", Build.MODEL));
            String strB = Ki.b();
            if (strB != null) {
                if (StringsKt.isBlank(strB)) {
                    strB = null;
                }
                if (strB != null) {
                    mapMutableMapOf.put("d-wv-v", strB);
                }
            }
            for (Map.Entry entry : mapMutableMapOf.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (!map.containsKey(str)) {
                    map.put(str, str2);
                }
            }
        }
    }
}
