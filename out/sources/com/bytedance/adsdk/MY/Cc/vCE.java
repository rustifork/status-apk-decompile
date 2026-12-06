package com.bytedance.adsdk.MY.Cc;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
class vCE {
    static com.bytedance.adsdk.MY.EO.MY.MY IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc, int i) throws IOException {
        boolean z = i == 3;
        boolean zNextBoolean = false;
        String strNextString = null;
        com.bytedance.adsdk.MY.EO.IlO.hp<PointF, PointF> hpVarMY = null;
        com.bytedance.adsdk.MY.EO.IlO.vCE vceEO = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "d":
                    if (jsonReader.nextInt() != 3) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                    break;
                case "p":
                    hpVarMY = IlO.MY(jsonReader, bc);
                    break;
                case "s":
                    vceEO = tV.EO(jsonReader, bc);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.MY.EO.MY.MY(strNextString, hpVarMY, vceEO, z, zNextBoolean);
    }
}
