package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import com.bytedance.adsdk.MY.EO.MY.es;
import com.google.common.base.Ascii;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
class cl {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dd A[PHI: r17
      0x00dd: PHI (r17v12 int) = 
      (r17v1 int)
      (r17v2 int)
      (r17v3 int)
      (r17v4 int)
      (r17v5 int)
      (r17v6 int)
      (r17v7 int)
      (r17v8 int)
      (r17v9 int)
      (r17v10 int)
      (r17v11 int)
      (r17v13 int)
     binds: [B:53:0x00db, B:49:0x00cf, B:45:0x00c2, B:41:0x00b7, B:37:0x00ac, B:33:0x009f, B:29:0x0092, B:25:0x0085, B:21:0x0075, B:17:0x0065, B:13:0x0055, B:9:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static com.bytedance.adsdk.MY.EO.MY.vCE IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        int i;
        byte b;
        com.bytedance.adsdk.MY.EO.IlO.EO eo;
        com.bytedance.adsdk.MY.EO.IlO.vCE vce;
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        com.bytedance.adsdk.MY.EO.MY.Bc bc2 = null;
        com.bytedance.adsdk.MY.EO.IlO.EO eoIlO = null;
        com.bytedance.adsdk.MY.EO.IlO.vCE vceEO = null;
        com.bytedance.adsdk.MY.EO.IlO.vCE vceEO2 = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO = null;
        es.IlO ilO = null;
        es.MY my = null;
        com.bytedance.adsdk.MY.EO.IlO.MY my2 = null;
        float fNextDouble = 0.0f;
        boolean zNextBoolean = false;
        com.bytedance.adsdk.MY.EO.IlO.tV tVVarMY = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            String str = strNextString;
            com.bytedance.adsdk.MY.EO.IlO.tV tVVar = tVVarMY;
            com.bytedance.adsdk.MY.EO.MY.Bc bc3 = bc2;
            switch (strNextName.hashCode()) {
                case 100:
                    i = 1;
                    b = !strNextName.equals("d") ? (byte) -1 : (byte) 0;
                    break;
                case 101:
                    i = 1;
                    if (strNextName.equals("e")) {
                        b = 1;
                        break;
                    }
                    break;
                case 103:
                    i = 1;
                    if (strNextName.equals("g")) {
                        b = 2;
                        break;
                    }
                    break;
                case 111:
                    i = 1;
                    if (strNextName.equals("o")) {
                        b = 3;
                        break;
                    }
                    break;
                case CUSTOM_ACTION_15_VALUE:
                    i = 1;
                    if (strNextName.equals("s")) {
                        b = 4;
                        break;
                    }
                    break;
                case 116:
                    i = 1;
                    if (strNextName.equals("t")) {
                        b = 5;
                        break;
                    }
                    break;
                case 119:
                    i = 1;
                    if (strNextName.equals("w")) {
                        b = 6;
                        break;
                    }
                    break;
                case 3324:
                    i = 1;
                    if (strNextName.equals("hd")) {
                        b = 7;
                        break;
                    }
                    break;
                case 3447:
                    i = 1;
                    if (strNextName.equals("lc")) {
                        b = 8;
                        break;
                    }
                    break;
                case 3454:
                    i = 1;
                    if (strNextName.equals("lj")) {
                        b = 9;
                        break;
                    }
                    break;
                case 3487:
                    i = 1;
                    if (strNextName.equals("ml")) {
                        b = 10;
                        break;
                    }
                    break;
                case 3519:
                    i = 1;
                    if (strNextName.equals("nm")) {
                        b = Ascii.VT;
                        break;
                    }
                    break;
                default:
                    b = -1;
                    i = 1;
                    break;
            }
            switch (b) {
                case 0:
                    JsonReader jsonReader2 = jsonReader;
                    jsonReader2.beginArray();
                    while (jsonReader2.hasNext()) {
                        jsonReader2.beginObject();
                        com.bytedance.adsdk.MY.EO.IlO.MY myIlO2 = null;
                        String strNextString2 = null;
                        while (jsonReader.hasNext()) {
                            com.bytedance.adsdk.MY.EO.IlO.EO eo2 = eoIlO;
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            com.bytedance.adsdk.MY.EO.IlO.vCE vce2 = vceEO;
                            if (strNextName2.equals("n")) {
                                strNextString2 = jsonReader.nextString();
                            } else if (strNextName2.equals("v")) {
                                myIlO2 = tV.IlO(jsonReader, bc);
                            } else {
                                jsonReader.skipValue();
                            }
                            eoIlO = eo2;
                            vceEO = vce2;
                        }
                        com.bytedance.adsdk.MY.EO.IlO.EO eo3 = eoIlO;
                        com.bytedance.adsdk.MY.EO.IlO.vCE vce3 = vceEO;
                        jsonReader.endObject();
                        if (strNextString2.equals("o")) {
                            my2 = myIlO2;
                            eoIlO = eo3;
                            vceEO = vce3;
                            jsonReader2 = jsonReader;
                        } else {
                            if (strNextString2.equals("d") || strNextString2.equals("g")) {
                                bc.IlO(true);
                                arrayList.add(myIlO2);
                            }
                            jsonReader2 = jsonReader;
                            eoIlO = eo3;
                            vceEO = vce3;
                        }
                    }
                    eo = eoIlO;
                    vce = vceEO;
                    jsonReader.endArray();
                    if (arrayList.size() == 1) {
                        arrayList.add(arrayList.get(0));
                    }
                    strNextString = str;
                    tVVarMY = tVVar;
                    eoIlO = eo;
                    bc2 = bc3;
                    vceEO = vce;
                    break;
                case 1:
                    vceEO2 = tV.EO(jsonReader, bc);
                    strNextString = str;
                    tVVarMY = tVVar;
                    bc2 = bc3;
                    break;
                case 2:
                    jsonReader.beginObject();
                    int iNextInt = -1;
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.hashCode();
                        if (strNextName3.equals(CampaignEx.JSON_KEY_AD_K)) {
                            eoIlO = tV.IlO(jsonReader, bc, iNextInt);
                        } else if (strNextName3.equals("p")) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    strNextString = str;
                    tVVarMY = tVVar;
                    bc2 = bc3;
                    break;
                case 3:
                    tVVarMY = tV.MY(jsonReader, bc);
                    strNextString = str;
                    bc2 = bc3;
                    break;
                case 4:
                    vceEO = tV.EO(jsonReader, bc);
                    strNextString = str;
                    tVVarMY = tVVar;
                    bc2 = bc3;
                    break;
                case 5:
                    bc2 = jsonReader.nextInt() == i ? com.bytedance.adsdk.MY.EO.MY.Bc.LINEAR : com.bytedance.adsdk.MY.EO.MY.Bc.RADIAL;
                    strNextString = str;
                    tVVarMY = tVVar;
                    break;
                case 6:
                    myIlO = tV.IlO(jsonReader, bc);
                    strNextString = str;
                    tVVarMY = tVVar;
                    bc2 = bc3;
                    break;
                case 7:
                    zNextBoolean = jsonReader.nextBoolean();
                    strNextString = str;
                    tVVarMY = tVVar;
                    bc2 = bc3;
                    break;
                case 8:
                    ilO = es.IlO.values()[jsonReader.nextInt() - 1];
                    strNextString = str;
                    tVVarMY = tVVar;
                    bc2 = bc3;
                    break;
                case 9:
                    my = es.MY.values()[jsonReader.nextInt() - 1];
                    strNextString = str;
                    tVVarMY = tVVar;
                    bc2 = bc3;
                    break;
                case 10:
                    fNextDouble = (float) jsonReader.nextDouble();
                    strNextString = str;
                    tVVarMY = tVVar;
                    bc2 = bc3;
                    break;
                case 11:
                    strNextString = jsonReader.nextString();
                    tVVarMY = tVVar;
                    bc2 = bc3;
                    break;
                default:
                    jsonReader.skipValue();
                    eo = eoIlO;
                    vce = vceEO;
                    strNextString = str;
                    tVVarMY = tVVar;
                    eoIlO = eo;
                    bc2 = bc3;
                    vceEO = vce;
                    break;
            }
        }
        com.bytedance.adsdk.MY.EO.IlO.tV tVVar2 = tVVarMY;
        return new com.bytedance.adsdk.MY.EO.MY.vCE(strNextString, bc2, eoIlO, tVVar2 == null ? new com.bytedance.adsdk.MY.EO.IlO.tV(Collections.singletonList(new com.bytedance.adsdk.MY.Bc.IlO(100))) : tVVar2, vceEO, vceEO2, myIlO, ilO, my, fNextDouble, arrayList, my2, zNextBoolean);
    }
}
