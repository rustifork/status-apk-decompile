package com.bytedance.adsdk.MY.Cc;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
class dY {
    static com.bytedance.adsdk.MY.EO.MY.EV IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        String strNextString = null;
        com.bytedance.adsdk.MY.EO.IlO.hp<PointF, PointF> hpVarMY = null;
        com.bytedance.adsdk.MY.EO.IlO.vCE vceEO = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "p":
                    hpVarMY = IlO.MY(jsonReader, bc);
                    break;
                case "r":
                    myIlO = tV.IlO(jsonReader, bc);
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
        return new com.bytedance.adsdk.MY.EO.MY.EV(strNextString, hpVarMY, vceEO, myIlO, zNextBoolean);
    }
}
