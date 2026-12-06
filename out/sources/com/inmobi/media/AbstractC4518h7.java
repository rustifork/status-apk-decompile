package com.inmobi.media;

import io.bidmachine.iab.vast.tags.VastAttributes;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.h7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4518h7 {
    public static final JSONObject a(C4490g7 c4490g7) throws JSONException {
        Intrinsics.checkNotNullParameter(c4490g7, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(VastAttributes.HORIZONTAL_POSITION, Float.valueOf(AbstractC4487g4.a(c4490g7.f6444a)));
        jSONObject.put(VastAttributes.VERTICAL_POSITION, Float.valueOf(AbstractC4487g4.a(c4490g7.b)));
        jSONObject.put("width", c4490g7.c);
        jSONObject.put("height", c4490g7.d);
        return jSONObject;
    }
}
