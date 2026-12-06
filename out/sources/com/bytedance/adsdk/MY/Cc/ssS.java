package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import com.bytedance.adsdk.MY.EO.MY.es;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
class ssS {
    static com.bytedance.adsdk.MY.EO.MY.es IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        int i;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO;
        int i2;
        ArrayList arrayList = new ArrayList();
        float fNextDouble = 0.0f;
        com.bytedance.adsdk.MY.EO.IlO.tV tVVar = null;
        String strNextString = null;
        com.bytedance.adsdk.MY.EO.IlO.MY my = null;
        com.bytedance.adsdk.MY.EO.IlO.IlO ilOBc = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO2 = null;
        es.IlO ilO = null;
        es.MY my2 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            i = 1;
            switch (strNextName) {
                case "c":
                    ilOBc = tV.Bc(jsonReader, bc);
                    continue;
                    break;
                case "d":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        String strNextString2 = null;
                        myIlO = null;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            if (strNextName2.equals("n")) {
                                strNextString2 = jsonReader.nextString();
                            } else if (strNextName2.equals("v")) {
                                myIlO = tV.IlO(jsonReader, bc);
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        strNextString2.hashCode();
                        switch (strNextString2) {
                            case "d":
                            case "g":
                                i2 = 1;
                                bc.IlO(true);
                                arrayList.add(myIlO);
                                i = i2;
                                break;
                            case "o":
                                my = myIlO;
                                i = 1;
                                break;
                            default:
                                i2 = 1;
                                i = i2;
                                break;
                        }
                    }
                    int i3 = i;
                    jsonReader.endArray();
                    if (arrayList.size() != i3) {
                        break;
                    } else {
                        arrayList.add(arrayList.get(0));
                        break;
                    }
                    break;
                case "o":
                    tVVar = tV.MY(jsonReader, bc);
                    continue;
                    break;
                case "w":
                    myIlO2 = tV.IlO(jsonReader, bc);
                    continue;
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    continue;
                    break;
                case "lc":
                    ilO = es.IlO.values()[jsonReader.nextInt() - 1];
                    continue;
                    break;
                case "lj":
                    my2 = es.MY.values()[jsonReader.nextInt() - 1];
                    continue;
                    break;
                case "ml":
                    fNextDouble = (float) jsonReader.nextDouble();
                    continue;
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (tVVar == null) {
            tVVar = new com.bytedance.adsdk.MY.EO.IlO.tV(Collections.singletonList(new com.bytedance.adsdk.MY.Bc.IlO(100)));
        }
        return new com.bytedance.adsdk.MY.EO.MY.es(strNextString, my, arrayList, ilOBc, tVVar, myIlO2, ilO, my2, fNextDouble, zNextBoolean);
    }
}
