package com.inmobi.media;

import android.content.ContentValues;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4991y3 {
    public static final ContentValues a(C4826s3 c4826s3) {
        String string;
        Intrinsics.checkNotNullParameter(c4826s3, "<this>");
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(c4826s3.f6700a));
        contentValues.put("url", c4826s3.b);
        contentValues.put("pending_attempts", Integer.valueOf(c4826s3.f));
        contentValues.put(CampaignEx.JSON_KEY_ST_TS, Long.valueOf(c4826s3.g));
        contentValues.put("created_ts", Long.valueOf(c4826s3.h));
        contentValues.put("follow_redirect", Boolean.valueOf(c4826s3.d));
        contentValues.put("ping_in_webview", Boolean.valueOf(c4826s3.e));
        Map map = c4826s3.c;
        if (map != null && !map.isEmpty()) {
            try {
                Map map2 = c4826s3.c;
                Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                string = new JSONObject(map2).toString();
            } catch (Exception unused) {
                string = "";
            }
            Intrinsics.checkNotNull(string);
            contentValues.put("track_extras", string);
        }
        return contentValues;
    }
}
