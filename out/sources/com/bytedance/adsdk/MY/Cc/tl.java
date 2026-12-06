package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import com.bytedance.adsdk.MY.EO.MY.DmF;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
class tl {
    static com.bytedance.adsdk.MY.EO.MY.DmF IlO(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        DmF.IlO IlO = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "mm":
                    IlO = DmF.IlO.IlO(jsonReader.nextInt());
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.MY.EO.MY.DmF(strNextString, IlO, zNextBoolean);
    }
}
