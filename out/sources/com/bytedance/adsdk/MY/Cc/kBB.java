package com.bytedance.adsdk.MY.Cc;

import android.graphics.Rect;
import android.util.JsonReader;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.bytedance.adsdk.MY.Bc;
import com.bytedance.adsdk.MY.EO.EO.Cc;
import com.bytedance.adsdk.MY.NV;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class kBB {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static com.bytedance.adsdk.MY.Bc IlO(JsonReader jsonReader) throws IOException {
        float f;
        float fIlO = com.bytedance.adsdk.MY.vCE.vCE.IlO();
        LongSparseArray<com.bytedance.adsdk.MY.EO.EO.Cc> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArray<com.bytedance.adsdk.MY.EO.tV> sparseArray = new SparseArray<>();
        Bc.EO eo = new Bc.EO();
        Bc.IlO ilO = new Bc.IlO();
        Bc.MY my = new Bc.MY();
        com.bytedance.adsdk.MY.Bc bc = new com.bytedance.adsdk.MY.Bc();
        jsonReader.beginObject();
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        String strNextString = null;
        int iNextInt = 0;
        int iNextInt2 = 0;
        float fNextDouble3 = 0.0f;
        while (jsonReader.hasNext()) {
            float f2 = fNextDouble;
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b = -1;
            switch (strNextName.hashCode()) {
                case -1408207997:
                    f = fNextDouble3;
                    if (strNextName.equals("assets")) {
                        b = 0;
                    }
                    break;
                case -1109732030:
                    f = fNextDouble3;
                    if (strNextName.equals("layers")) {
                        b = 1;
                    }
                    break;
                case -865448777:
                    f = fNextDouble3;
                    if (strNextName.equals("globalEvent")) {
                        b = 2;
                    }
                    break;
                case 104:
                    f = fNextDouble3;
                    if (strNextName.equals("h")) {
                        b = 3;
                    }
                    break;
                case 118:
                    f = fNextDouble3;
                    if (strNextName.equals("v")) {
                        b = 4;
                    }
                    break;
                case 119:
                    f = fNextDouble3;
                    if (strNextName.equals("w")) {
                        b = 5;
                    }
                    break;
                case 3208:
                    f = fNextDouble3;
                    if (strNextName.equals("dl")) {
                        b = 6;
                    }
                    break;
                case 3276:
                    f = fNextDouble3;
                    if (strNextName.equals("fr")) {
                        b = 7;
                    }
                    break;
                case 3292:
                    f = fNextDouble3;
                    if (strNextName.equals("gc")) {
                        b = 8;
                    }
                    break;
                case 3367:
                    f = fNextDouble3;
                    if (strNextName.equals("ip")) {
                        b = 9;
                    }
                    break;
                case 3553:
                    f = fNextDouble3;
                    if (strNextName.equals("op")) {
                        b = 10;
                    }
                    break;
                case 94623709:
                    f = fNextDouble3;
                    if (strNextName.equals("chars")) {
                        b = Ascii.VT;
                    }
                    break;
                case 97615364:
                    f = fNextDouble3;
                    if (strNextName.equals("fonts")) {
                        b = Ascii.FF;
                    }
                    break;
                case 110364485:
                    f = fNextDouble3;
                    if (strNextName.equals("timer")) {
                        b = Ascii.CR;
                    }
                    break;
                case 839250809:
                    f = fNextDouble3;
                    if (strNextName.equals("markers")) {
                        b = Ascii.SO;
                    }
                    break;
                default:
                    f = fNextDouble3;
                    break;
            }
            switch (b) {
                case 0:
                    IlO(jsonReader, bc, map, map2);
                    fNextDouble = f2;
                    fNextDouble3 = f;
                    break;
                case 1:
                    IlO(jsonReader, bc, arrayList, longSparseArray);
                    fNextDouble = f2;
                    fNextDouble3 = f;
                    break;
                case 2:
                    IlO(jsonReader, my);
                    fNextDouble = f2;
                    fNextDouble3 = f;
                    break;
                case 3:
                    iNextInt = jsonReader.nextInt();
                    fNextDouble = f2;
                    fNextDouble3 = f;
                    break;
                case 4:
                    String[] strArrSplit = jsonReader.nextString().split("\\.");
                    if (!com.bytedance.adsdk.MY.vCE.vCE.IlO(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        bc.IlO("Lottie only supports bodymovin >= 4.4.0");
                    }
                    fNextDouble = f2;
                    fNextDouble3 = f;
                    break;
                case 5:
                    iNextInt2 = jsonReader.nextInt();
                    fNextDouble = f2;
                    fNextDouble3 = f;
                    break;
                case 6:
                    strNextString = jsonReader.nextString();
                    fNextDouble = f2;
                    fNextDouble3 = f;
                    break;
                case 7:
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    fNextDouble = f2;
                    fNextDouble3 = f;
                    break;
                case 8:
                    IlO(jsonReader, ilO);
                    fNextDouble = f2;
                    fNextDouble3 = f;
                    break;
                case 9:
                    fNextDouble = (float) jsonReader.nextDouble();
                    fNextDouble3 = f;
                    break;
                case 10:
                    fNextDouble3 = ((float) jsonReader.nextDouble()) - 0.01f;
                    fNextDouble = f2;
                    break;
                case 11:
                    IlO(jsonReader, bc, sparseArray);
                    fNextDouble = f2;
                    fNextDouble3 = f;
                    break;
                case 12:
                    IlO(jsonReader, map3);
                    fNextDouble = f2;
                    fNextDouble3 = f;
                    break;
                case 13:
                    IlO(jsonReader, eo);
                    fNextDouble = f2;
                    fNextDouble3 = f;
                    break;
                case 14:
                    IlO(jsonReader, arrayList2);
                    fNextDouble = f2;
                    fNextDouble3 = f;
                    break;
                default:
                    jsonReader.skipValue();
                    fNextDouble = f2;
                    fNextDouble3 = f;
                    break;
            }
        }
        jsonReader.endObject();
        bc.IlO(new Rect(0, 0, (int) (iNextInt2 * fIlO), (int) (iNextInt * fIlO)), fNextDouble, fNextDouble3, fNextDouble2, arrayList, longSparseArray, map, map2, sparseArray, map3, arrayList2, eo, strNextString, ilO, my);
        return bc;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void IlO(JsonReader jsonReader, Bc.MY my) {
        byte b;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3239) {
                    if (iHashCode != 107027) {
                        b = (iHashCode == 3237004 && strNextName.equals("inel")) ? (byte) 0 : (byte) -1;
                    } else if (strNextName.equals("lel")) {
                        b = 2;
                    }
                } else if (strNextName.equals("el")) {
                    b = 1;
                }
                if (b == 0) {
                    my.MY = new int[][]{new int[]{-1, -1}};
                    jsonReader.beginArray();
                    if (jsonReader.hasNext()) {
                        jsonReader.beginArray();
                        for (int i = 0; i < 2; i++) {
                            if (jsonReader.hasNext()) {
                                my.MY[0][i] = jsonReader.nextInt();
                            }
                        }
                        jsonReader.endArray();
                    }
                    jsonReader.endArray();
                } else if (b == 1) {
                    my.IlO = jsonReader.nextString();
                } else if (b == 2) {
                    my.EO = EO(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void IlO(JsonReader jsonReader, Bc.IlO ilO) {
        byte b;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3139) {
                    if (iHashCode != 3232) {
                        if (iHashCode != 3571) {
                            if (iHashCode != 3666) {
                                b = (iHashCode == 98713 && strNextName.equals("cpf")) ? (byte) 4 : (byte) -1;
                            } else if (strNextName.equals("se")) {
                                b = 0;
                            }
                        } else if (strNextName.equals("pc")) {
                            b = 3;
                        }
                    } else if (strNextName.equals("ee")) {
                        b = 2;
                    }
                } else if (strNextName.equals("be")) {
                    b = 1;
                }
                if (b == 0) {
                    ilO.IlO = jsonReader.nextInt();
                } else if (b == 1) {
                    ilO.MY = MY(jsonReader);
                } else if (b == 2) {
                    ilO.EO = MY(jsonReader);
                } else if (b == 3) {
                    ilO.tV = jsonReader.nextInt();
                } else if (b == 4) {
                    MY(jsonReader, ilO);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void MY(JsonReader jsonReader, Bc.IlO ilO) {
        byte b;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3239) {
                    if (iHashCode != 3276) {
                        b = (iHashCode == 107027 && strNextName.equals("lel")) ? (byte) 2 : (byte) -1;
                    } else if (strNextName.equals("fr")) {
                        b = 0;
                    }
                } else if (strNextName.equals("el")) {
                    b = 1;
                }
                if (b == 0) {
                    ilO.Cc = jsonReader.nextInt();
                } else if (b == 1) {
                    ilO.vCE = jsonReader.nextString();
                } else if (b == 2) {
                    ilO.Bc = EO(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        } catch (IOException unused) {
        }
    }

    private static Map<String, Object> MY(JsonReader jsonReader) throws IOException {
        HashMap map = new HashMap();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("lel")) {
                map.put("lel", EO(jsonReader));
            } else if (strNextName.equals("lottie_back")) {
                JSONObject jSONObject = new JSONObject();
                map.put("lottie_back", jSONObject);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.hashCode();
                    if (strNextName2.equals("hd")) {
                        try {
                            jSONObject.putOpt("hd", Integer.valueOf(jsonReader.nextInt()));
                            jSONObject.putOpt("vid", "lottie_back");
                        } catch (JSONException unused) {
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        Object objRemove = map.remove("lottie_back");
        if (objRemove instanceof JSONObject) {
            Object obj = map.get("lel");
            if (obj instanceof JSONArray) {
                ((JSONArray) obj).put(objRemove);
            } else {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(objRemove);
                map.put("lel", jSONArray);
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void IlO(JsonReader jsonReader, Bc.EO eo) {
        byte b;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3123) {
                    if (iHashCode != 3239) {
                        if (iHashCode != 3355) {
                            if (iHashCode != 3418) {
                                if (iHashCode != 3704) {
                                    if (iHashCode != 107027) {
                                        b = (iHashCode == 3237004 && strNextName.equals("inel")) ? (byte) 4 : (byte) -1;
                                    } else if (strNextName.equals("lel")) {
                                        b = 6;
                                    }
                                } else if (strNextName.equals("tl")) {
                                    b = 2;
                                }
                            } else if (strNextName.equals("ke")) {
                                b = 0;
                            }
                        } else if (strNextName.equals("id")) {
                            b = 1;
                        }
                    } else if (strNextName.equals("el")) {
                        b = 5;
                    }
                } else if (strNextName.equals("at")) {
                    b = 3;
                }
                switch (b) {
                    case 0:
                        eo.IlO = jsonReader.nextInt();
                        break;
                    case 1:
                        eo.MY = jsonReader.nextString();
                        break;
                    case 2:
                        eo.EO = jsonReader.nextString();
                        break;
                    case 3:
                        eo.tV = jsonReader.nextString();
                        break;
                    case 4:
                        eo.Cc = new int[]{-1, -1};
                        jsonReader.beginArray();
                        for (int i = 0; i < 2; i++) {
                            if (jsonReader.hasNext()) {
                                eo.Cc[i] = jsonReader.nextInt();
                            }
                        }
                        jsonReader.endArray();
                        break;
                    case 5:
                        eo.vCE = jsonReader.nextString();
                        break;
                    case 6:
                        eo.Bc = EO(jsonReader);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
        } catch (Exception unused) {
        }
    }

    private static void IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc, List<com.bytedance.adsdk.MY.EO.EO.Cc> list, LongSparseArray<com.bytedance.adsdk.MY.EO.EO.Cc> longSparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            com.bytedance.adsdk.MY.EO.EO.Cc ccIlO = vAh.IlO(jsonReader, bc);
            ccIlO.EV();
            Cc.IlO ilO = Cc.IlO.IMAGE;
            list.add(ccIlO);
            longSparseArray.put(ccIlO.Cc(), ccIlO);
        }
        jsonReader.endArray();
    }

    private static void IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc, Map<String, List<com.bytedance.adsdk.MY.EO.EO.Cc>> map, Map<String, com.bytedance.adsdk.MY.NV> map2) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.beginObject();
            String strNextString = null;
            String strNextString2 = null;
            String strNextString3 = null;
            String strNextString4 = null;
            List<NV.IlO> listTV = null;
            String strNextString5 = null;
            int[][] iArr = null;
            JSONArray jSONArrayEO = null;
            int iNextInt = 0;
            int iNextInt2 = 0;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "layers":
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            com.bytedance.adsdk.MY.EO.EO.Cc ccIlO = vAh.IlO(jsonReader, bc);
                            longSparseArray.put(ccIlO.Cc(), ccIlO);
                            arrayList.add(ccIlO);
                        }
                        jsonReader.endArray();
                        break;
                    case "h":
                        iNextInt2 = jsonReader.nextInt();
                        break;
                    case "p":
                        strNextString2 = jsonReader.nextString();
                        break;
                    case "u":
                        strNextString3 = jsonReader.nextString();
                        break;
                    case "w":
                        iNextInt = jsonReader.nextInt();
                        break;
                    case "el":
                        strNextString5 = jsonReader.nextString();
                        break;
                    case "id":
                        strNextString = jsonReader.nextString();
                        break;
                    case "tc":
                        jsonReader.beginArray();
                        listTV = tV(jsonReader);
                        jsonReader.endArray();
                        break;
                    case "lel":
                        jSONArrayEO = EO(jsonReader);
                        break;
                    case "rel":
                        strNextString4 = jsonReader.nextString();
                        break;
                    case "inel":
                        iArr = new int[][]{new int[]{-1, -1}};
                        jsonReader.beginArray();
                        if (jsonReader.hasNext()) {
                            jsonReader.beginArray();
                            for (int i = 0; i < 2; i++) {
                                if (jsonReader.hasNext()) {
                                    iArr[0][i] = jsonReader.nextInt();
                                }
                            }
                            jsonReader.endArray();
                        }
                        jsonReader.endArray();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            if (strNextString2 != null) {
                com.bytedance.adsdk.MY.NV nv = new com.bytedance.adsdk.MY.NV(iNextInt, iNextInt2, strNextString, strNextString2, strNextString3, strNextString4, listTV, strNextString5, iArr, jSONArrayEO);
                map2.put(nv.lEW(), nv);
            } else {
                map.put(strNextString, arrayList);
            }
        }
        jsonReader.endArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static JSONArray EO(JsonReader jsonReader) {
        byte b;
        JSONArray jSONArray = new JSONArray();
        try {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                JSONObject jSONObject = new JSONObject();
                jSONArray.put(jSONObject);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    int iHashCode = strNextName.hashCode();
                    if (iHashCode != 3324) {
                        b = (iHashCode == 116753 && strNextName.equals("vid")) ? (byte) 0 : (byte) -1;
                    } else if (strNextName.equals("hd")) {
                        b = 1;
                    }
                    if (b == 0) {
                        jSONObject.put("vid", jsonReader.nextString());
                    } else if (b == 1) {
                        try {
                            jSONObject.put("hd", jsonReader.nextInt());
                        } catch (JSONException unused) {
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
            }
            jsonReader.endArray();
        } catch (Exception unused2) {
        }
        return jSONArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<NV.IlO> tV(JsonReader jsonReader) {
        byte b;
        try {
            ArrayList arrayList = new ArrayList();
            while (jsonReader.hasNext()) {
                NV.IlO ilO = new NV.IlO();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    int iHashCode = strNextName.hashCode();
                    if (iHashCode != 99) {
                        if (iHashCode != 102) {
                            if (iHashCode != 108) {
                                if (iHashCode != 115) {
                                    if (iHashCode != 3153) {
                                        if (iHashCode != 3449) {
                                            b = (iHashCode == 96670 && strNextName.equals("ali")) ? (byte) 6 : (byte) -1;
                                        } else if (strNextName.equals("le")) {
                                            b = 1;
                                        }
                                    } else if (strNextName.equals("bs")) {
                                        b = 5;
                                    }
                                } else if (strNextName.equals("s")) {
                                    b = 2;
                                }
                            } else if (strNextName.equals("l")) {
                                b = 0;
                            }
                        } else if (strNextName.equals("f")) {
                            b = 4;
                        }
                    } else if (strNextName.equals("c")) {
                        b = 3;
                    }
                    switch (b) {
                        case 0:
                            ilO.IlO = jsonReader.nextInt();
                            break;
                        case 1:
                            ilO.MY = jsonReader.nextInt();
                            break;
                        case 2:
                            ilO.Cc = jsonReader.nextInt();
                            break;
                        case 3:
                            ilO.EO = jsonReader.nextString();
                            break;
                        case 4:
                            ilO.tV = jsonReader.nextString();
                            break;
                        case 5:
                            ilO.vCE = jsonReader.nextInt();
                            break;
                        case 6:
                            ilO.Bc = jsonReader.nextString();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                arrayList.add(ilO);
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    private static void IlO(JsonReader jsonReader, Map<String, com.bytedance.adsdk.MY.EO.EO> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("list")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.bytedance.adsdk.MY.EO.EO eoIlO = bWL.IlO(jsonReader);
                    map.put(eoIlO.MY(), eoIlO);
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    private static void IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc, SparseArray<com.bytedance.adsdk.MY.EO.tV> sparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            com.bytedance.adsdk.MY.EO.tV tVVarIlO = hp.IlO(jsonReader, bc);
            sparseArray.put(tVVarIlO.hashCode(), tVVarIlO);
        }
        jsonReader.endArray();
    }

    private static void IlO(JsonReader jsonReader, List<com.bytedance.adsdk.MY.EO.vCE> list) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            float fNextDouble = 0.0f;
            String strNextString = null;
            float fNextDouble2 = 0.0f;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "cm":
                        strNextString = jsonReader.nextString();
                        break;
                    case "dr":
                        fNextDouble2 = (float) jsonReader.nextDouble();
                        break;
                    case "tm":
                        fNextDouble = (float) jsonReader.nextDouble();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            list.add(new com.bytedance.adsdk.MY.EO.vCE(strNextString, fNextDouble, fNextDouble2));
        }
        jsonReader.endArray();
    }
}
