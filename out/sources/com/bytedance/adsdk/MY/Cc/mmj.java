package com.bytedance.adsdk.MY.Cc;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class mmj implements HSR<com.bytedance.adsdk.MY.EO.MY.bWL> {
    public static final mmj IlO = new mmj();

    private mmj() {
    }

    @Override // com.bytedance.adsdk.MY.Cc.HSR
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.MY.EO.MY.bWL MY(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> listIlO = null;
        List<PointF> listIlO2 = null;
        List<PointF> listIlO3 = null;
        boolean zNextBoolean = false;
        while (true) {
            if (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "c":
                        zNextBoolean = jsonReader.nextBoolean();
                        break;
                    case "i":
                        listIlO2 = xF.IlO(jsonReader, f);
                        break;
                    case "o":
                        listIlO3 = xF.IlO(jsonReader, f);
                        break;
                    case "v":
                        listIlO = xF.IlO(jsonReader, f);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else {
                jsonReader.endObject();
                if (jsonReader.peek() == JsonToken.END_ARRAY) {
                    jsonReader.endArray();
                }
                if (listIlO == null || listIlO2 == null || listIlO3 == null) {
                    throw new IllegalArgumentException("Shape data was missing information.");
                }
                if (listIlO.isEmpty()) {
                    return new com.bytedance.adsdk.MY.EO.MY.bWL(new PointF(), false, Collections.emptyList());
                }
                int size = listIlO.size();
                PointF pointF = listIlO.get(0);
                ArrayList arrayList = new ArrayList(size);
                for (int i = 1; i < size; i++) {
                    PointF pointF2 = listIlO.get(i);
                    int i2 = i - 1;
                    arrayList.add(new com.bytedance.adsdk.MY.EO.IlO(com.bytedance.adsdk.MY.vCE.Cc.IlO(listIlO.get(i2), listIlO3.get(i2)), com.bytedance.adsdk.MY.vCE.Cc.IlO(pointF2, listIlO2.get(i)), pointF2));
                }
                if (zNextBoolean) {
                    PointF pointF3 = listIlO.get(0);
                    int i3 = size - 1;
                    arrayList.add(new com.bytedance.adsdk.MY.EO.IlO(com.bytedance.adsdk.MY.vCE.Cc.IlO(listIlO.get(i3), listIlO3.get(i3)), com.bytedance.adsdk.MY.vCE.Cc.IlO(pointF3, listIlO2.get(0)), pointF3));
                }
                return new com.bytedance.adsdk.MY.EO.MY.bWL(pointF, zNextBoolean, arrayList);
            }
        }
    }
}
