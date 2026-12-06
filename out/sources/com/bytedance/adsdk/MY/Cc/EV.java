package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class EV {
    private com.bytedance.adsdk.MY.EO.IlO.MY Cc;
    private com.bytedance.adsdk.MY.EO.IlO.MY EO;
    private com.bytedance.adsdk.MY.EO.IlO.IlO IlO;
    private com.bytedance.adsdk.MY.EO.IlO.MY MY;
    private com.bytedance.adsdk.MY.EO.IlO.MY tV;

    NV IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    MY(jsonReader, bc);
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        if (this.IlO == null || this.MY == null || this.EO == null || this.tV == null || this.Cc == null) {
            return null;
        }
        return new NV(this.IlO, this.MY, this.EO, this.tV, this.Cc);
    }

    private void MY(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("v")) {
                strNextString.hashCode();
                switch (strNextString) {
                    case "Distance":
                        this.tV = tV.IlO(jsonReader, bc);
                        break;
                    case "Opacity":
                        this.MY = tV.IlO(jsonReader, bc, false);
                        break;
                    case "Direction":
                        this.EO = tV.IlO(jsonReader, bc, false);
                        break;
                    case "Shadow Color":
                        this.IlO = tV.Bc(jsonReader, bc);
                        break;
                    case "Softness":
                        this.Cc = tV.IlO(jsonReader, bc);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else if (strNextName.equals("nm")) {
                strNextString = jsonReader.nextString();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }
}
