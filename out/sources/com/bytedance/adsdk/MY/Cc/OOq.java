package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
class OOq {
    static com.bytedance.adsdk.MY.IlO.MY.DmF IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        return new com.bytedance.adsdk.MY.IlO.MY.DmF(bc, AXM.IlO(jsonReader, bc, com.bytedance.adsdk.MY.vCE.vCE.IlO(), wPn.IlO, jsonReader.peek() == JsonToken.BEGIN_OBJECT, false));
    }
}
