package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import android.util.JsonToken;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
class oeT {
    static <T> List<com.bytedance.adsdk.MY.Bc.IlO<T>> IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc, float f, HSR<T> hsr, boolean z) throws IOException {
        JsonReader jsonReader2;
        com.bytedance.adsdk.MY.Bc bc2;
        float f2;
        HSR<T> hsr2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            bc.IlO("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals(CampaignEx.JSON_KEY_AD_K)) {
                if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                    jsonReader.beginArray();
                    if (jsonReader.peek() == JsonToken.NUMBER) {
                        JsonReader jsonReader3 = jsonReader;
                        com.bytedance.adsdk.MY.Bc bc3 = bc;
                        float f3 = f;
                        HSR<T> hsr3 = hsr;
                        boolean z3 = z;
                        com.bytedance.adsdk.MY.Bc.IlO IlO = AXM.IlO(jsonReader3, bc3, f3, hsr3, false, z3);
                        jsonReader2 = jsonReader3;
                        bc2 = bc3;
                        f2 = f3;
                        hsr2 = hsr3;
                        z2 = z3;
                        arrayList.add(IlO);
                    } else {
                        jsonReader2 = jsonReader;
                        bc2 = bc;
                        f2 = f;
                        hsr2 = hsr;
                        z2 = z;
                        while (jsonReader2.hasNext()) {
                            arrayList.add(AXM.IlO(jsonReader2, bc2, f2, hsr2, true, z2));
                        }
                    }
                    jsonReader2.endArray();
                    jsonReader = jsonReader2;
                    bc = bc2;
                    f = f2;
                    hsr = hsr2;
                    z = z2;
                } else {
                    JsonReader jsonReader4 = jsonReader;
                    arrayList.add(AXM.IlO(jsonReader4, bc, f, hsr, false, z));
                    jsonReader = jsonReader4;
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        IlO(arrayList);
        return arrayList;
    }

    public static <T> void IlO(List<? extends com.bytedance.adsdk.MY.Bc.IlO<T>> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            com.bytedance.adsdk.MY.Bc.IlO<T> ilO = list.get(i2);
            i2++;
            com.bytedance.adsdk.MY.Bc.IlO<T> ilO2 = list.get(i2);
            ilO.Bc = Float.valueOf(ilO2.vCE);
            if (ilO.MY == null && ilO2.IlO != null) {
                ilO.MY = ilO2.IlO;
                if (ilO instanceof com.bytedance.adsdk.MY.IlO.MY.DmF) {
                    ((com.bytedance.adsdk.MY.IlO.MY.DmF) ilO).IlO();
                }
            }
        }
        com.bytedance.adsdk.MY.Bc.IlO<T> ilO3 = list.get(i);
        if ((ilO3.IlO == null || ilO3.MY == null) && list.size() > 1) {
            list.remove(ilO3);
        }
    }
}
