package com.inmobi.media;

import android.content.ContentValues;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.unified.UnifiedMediationParams;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Hh {
    public static final ContentValues a(Vg vg) {
        Intrinsics.checkNotNullParameter(vg, "<this>");
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", vg.b);
        contentValues.put("url", vg.f6230a);
        Map map = vg.c;
        Intrinsics.checkNotNullParameter(map, "<this>");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
        }
        contentValues.put("headers", jSONObject.toString());
        contentValues.put("allow_redirects", String.valueOf(vg.d));
        contentValues.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, vg.e);
        contentValues.put("ack_required", String.valueOf(vg.f));
        contentValues.put("time_created", Long.valueOf(vg.i));
        contentValues.put("retry_count", Integer.valueOf(vg.g));
        contentValues.put("owner", vg.h);
        Long l = vg.j;
        contentValues.put("retryAfter", Long.valueOf(l != null ? l.longValue() : 0L));
        Ij ij = vg.k;
        if (ij != null) {
            String string = new JSONObject().put("plType", ij.f5943a.f).put("plId", ij.f5943a.f6808a).put("adType", ij.f5943a.e).put("markupType", ij.b).put("networkType", Y5.g()).put("creativeType", ij.f).put(UnifiedMediationParams.KEY_CREATIVE_ID, ij.g).put("isRewarded", ij.h).put("adPosition", ij.i).put("metadataBlob", ij.d).put("impressionId", ij.c).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            contentValues.put("telemetry_metadata", string);
        }
        contentValues.put("status", vg.l);
        return contentValues;
    }

    public static final Vg a(ContentValues contentValues) {
        String str;
        Ij ij;
        JSONObject jSONObject;
        C4907v0 c4907v0;
        Intrinsics.checkNotNullParameter(contentValues, "<this>");
        String asString = contentValues.getAsString("id");
        String asString2 = contentValues.getAsString("url");
        JSONObject jSONObject2 = new JSONObject(contentValues.getAsString("headers"));
        Intrinsics.checkNotNullParameter(jSONObject2, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (true) {
            String str2 = "";
            if (!itKeys.hasNext()) {
                break;
            }
            String next = itKeys.next();
            String string = jSONObject2.getString(next);
            if (string != null) {
                str2 = string;
            }
            linkedHashMap.put(next, str2);
        }
        boolean z = Boolean.parseBoolean(contentValues.getAsString("allow_redirects"));
        String asString3 = contentValues.getAsString(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
        boolean z2 = Boolean.parseBoolean(contentValues.getAsString("ack_required"));
        Integer asInteger = contentValues.getAsInteger("retry_count");
        int iIntValue = asInteger != null ? asInteger.intValue() : 0;
        String asString4 = contentValues.getAsString("owner");
        if (asString4 == null) {
            asString4 = "unknown";
        }
        String str3 = asString4;
        Long asLong = contentValues.getAsLong("retryAfter");
        Long asLong2 = contentValues.getAsLong("time_created");
        String asString5 = contentValues.getAsString("status");
        if (asString5 == null) {
            asString5 = "idle";
        }
        String str4 = asString5;
        Intrinsics.checkNotNull(asString2);
        Intrinsics.checkNotNull(asString);
        Intrinsics.checkNotNull(asString3);
        Intrinsics.checkNotNull(asLong2);
        long jLongValue = asLong2.longValue();
        String json = contentValues.getAsString("telemetry_metadata");
        if (json != null) {
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                jSONObject = new JSONObject(json);
                String string2 = jSONObject.getString("adType");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                c4907v0 = new C4907v0(string2);
                str = asString2;
            } catch (JSONException unused) {
                str = asString2;
            }
            try {
                c4907v0.b = jSONObject.getLong("plId");
                C4961x0 c4961x0A = c4907v0.a();
                String string3 = jSONObject.getString("markupType");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = jSONObject.getString("impressionId");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String strOptString = jSONObject.optString("metadataBlob", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String string5 = jSONObject.getString("creativeType");
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String string6 = jSONObject.getString(UnifiedMediationParams.KEY_CREATIVE_ID);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                ij = new Ij(c4961x0A, string3, string4, strOptString, 0, string5, string6, jSONObject.getBoolean("isRewarded"), jSONObject.getInt("adPosition"), null, null, null, null);
            } catch (JSONException unused2) {
                ij = null;
            }
        } else {
            str = asString2;
            ij = null;
        }
        return new Vg(str, asString, linkedHashMap, z, asString3, z2, iIntValue, str3, jLongValue, asLong, ij, str4);
    }
}
