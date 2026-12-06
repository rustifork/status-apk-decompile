package com.bytedance.adsdk.MY.Cc;

import android.graphics.Path;
import android.util.JsonReader;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
class zPa {
    static com.bytedance.adsdk.MY.EO.MY.Cc IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        int iNextInt;
        com.bytedance.adsdk.MY.EO.IlO.tV tVVar = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strNextString = null;
        com.bytedance.adsdk.MY.EO.MY.Bc bc2 = null;
        com.bytedance.adsdk.MY.EO.IlO.EO eoIlO = null;
        com.bytedance.adsdk.MY.EO.IlO.vCE vceEO = null;
        com.bytedance.adsdk.MY.EO.IlO.vCE vceEO2 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            iNextInt = -1;
            switch (strNextName) {
                case "e":
                    vceEO2 = tV.EO(jsonReader, bc);
                    break;
                case "g":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals(CampaignEx.JSON_KEY_AD_K)) {
                            eoIlO = tV.IlO(jsonReader, bc, iNextInt);
                        } else if (strNextName2.equals("p")) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                case "o":
                    tVVar = tV.MY(jsonReader, bc);
                    break;
                case "r":
                    fillType = jsonReader.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case "s":
                    vceEO = tV.EO(jsonReader, bc);
                    break;
                case "t":
                    bc2 = jsonReader.nextInt() == 1 ? com.bytedance.adsdk.MY.EO.MY.Bc.LINEAR : com.bytedance.adsdk.MY.EO.MY.Bc.RADIAL;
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
        if (tVVar == null) {
            tVVar = new com.bytedance.adsdk.MY.EO.IlO.tV(Collections.singletonList(new com.bytedance.adsdk.MY.Bc.IlO(100)));
        }
        return new com.bytedance.adsdk.MY.EO.MY.Cc(strNextString, bc2, fillType, eoIlO, tVVar, vceEO, vceEO2, null, null, zNextBoolean);
    }
}
