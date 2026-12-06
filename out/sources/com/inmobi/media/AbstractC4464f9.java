package com.inmobi.media;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Calendar;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.f9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4464f9 {
    public static HashMap a() {
        String str;
        HashMap map = new HashMap();
        try {
            map.put("mk-version", AbstractC4702nk.a());
            C4989y1 c4989y1 = Mm.f6037a;
            Boolean bool = c4989y1 != null ? c4989y1.c : null;
            if (bool != null) {
                map.put("u-id-adt", bool.booleanValue() ? "1" : "0");
            }
            map.put(CampaignEx.JSON_KEY_ST_TS, String.valueOf(Calendar.getInstance().getTimeInMillis()));
            Calendar calendar = Calendar.getInstance();
            map.put("tz", String.valueOf(calendar.get(16) + calendar.get(15)));
            C5036zk.f6866a.getClass();
            HashMap map2 = new HashMap();
            if (C5036zk.e && (str = C5036zk.d) != null) {
                map2.put("u-s-id", str);
            }
            map.putAll(map2);
            return map;
        } catch (Exception e) {
            Intrinsics.checkNotNullExpressionValue("f9", "TAG");
            String str2 = "SDK encountered unexpected error in getting UID info; " + e.getMessage();
            return map;
        }
    }
}
