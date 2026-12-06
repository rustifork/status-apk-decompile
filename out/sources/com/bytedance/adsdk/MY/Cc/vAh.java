package com.bytedance.adsdk.MY.Cc;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import com.bytedance.adsdk.MY.EO.EO.Cc;
import com.google.common.base.Ascii;
import com.mbridge.msdk.foundation.entity.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
public class vAh {
    public static com.bytedance.adsdk.MY.EO.EO.Cc IlO(com.bytedance.adsdk.MY.Bc bc) {
        Rect rectTV = bc.tV();
        return new com.bytedance.adsdk.MY.EO.EO.Cc(Collections.emptyList(), bc, "__container", -1L, Cc.IlO.PRE_COMP, -1L, null, Collections.emptyList(), new com.bytedance.adsdk.MY.EO.IlO.rp(), 0, 0, 0, 0.0f, 0.0f, rectTV.width(), rectTV.height(), null, null, Collections.emptyList(), Cc.MY.NONE, null, false, null, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static com.bytedance.adsdk.MY.EO.EO.Cc IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        Float f;
        Cc.MY my = Cc.MY.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jsonReader.beginObject();
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        com.bytedance.adsdk.MY.EO.IlO.NV nvVCE = null;
        com.bytedance.adsdk.MY.EO.IlO.EV evIlO = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO = null;
        com.bytedance.adsdk.MY.EO.MY.IlO IlO = null;
        NV nvIlO = null;
        long jNextInt = 0;
        float fNextDouble = 0.0f;
        float fBc = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        Cc.MY my2 = my;
        long jNextInt2 = -1;
        int iNextInt = 0;
        int iNextInt2 = 0;
        int color = 0;
        boolean zNextBoolean = false;
        String strNextString = "UNSET";
        String strNextString2 = null;
        String strNextString3 = null;
        Cc.IlO ilO = null;
        float fNextDouble5 = 1.0f;
        com.bytedance.adsdk.MY.EO.IlO.rp rpVarIlO = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b = -1;
            switch (strNextName.hashCode()) {
                case -995424086:
                    if (strNextName.equals("parent")) {
                        b = 0;
                    }
                    break;
                case -903568142:
                    if (strNextName.equals("shapes")) {
                        b = 1;
                    }
                    break;
                case 104:
                    if (strNextName.equals("h")) {
                        b = 2;
                    }
                    break;
                case 116:
                    if (strNextName.equals("t")) {
                        b = 3;
                    }
                    break;
                case 119:
                    if (strNextName.equals("w")) {
                        b = 4;
                    }
                    break;
                case 3177:
                    if (strNextName.equals("cl")) {
                        b = 5;
                    }
                    break;
                case 3233:
                    if (strNextName.equals("ef")) {
                        b = 6;
                    }
                    break;
                case 3324:
                    if (strNextName.equals("hd")) {
                        b = 7;
                    }
                    break;
                case 3367:
                    if (strNextName.equals("ip")) {
                        b = 8;
                    }
                    break;
                case 3432:
                    if (strNextName.equals("ks")) {
                        b = 9;
                    }
                    break;
                case 3519:
                    if (strNextName.equals("nm")) {
                        b = 10;
                    }
                    break;
                case 3553:
                    if (strNextName.equals("op")) {
                        b = Ascii.VT;
                    }
                    break;
                case 3664:
                    if (strNextName.equals("sc")) {
                        b = Ascii.FF;
                    }
                    break;
                case 3669:
                    if (strNextName.equals(b.JSON_KEY_SH)) {
                        b = Ascii.CR;
                    }
                    break;
                case 3679:
                    if (strNextName.equals("sr")) {
                        b = Ascii.SO;
                    }
                    break;
                case 3681:
                    if (strNextName.equals("st")) {
                        b = Ascii.SI;
                    }
                    break;
                case 3684:
                    if (strNextName.equals("sw")) {
                        b = Ascii.DLE;
                    }
                    break;
                case 3705:
                    if (strNextName.equals("tm")) {
                        b = 17;
                    }
                    break;
                case 3712:
                    if (strNextName.equals("tt")) {
                        b = Ascii.DC2;
                    }
                    break;
                case 3717:
                    if (strNextName.equals("ty")) {
                        b = 19;
                    }
                    break;
                case 104415:
                    if (strNextName.equals("ind")) {
                        b = Ascii.DC4;
                    }
                    break;
                case 108390670:
                    if (strNextName.equals("refId")) {
                        b = Ascii.NAK;
                    }
                    break;
                case 1441620890:
                    if (strNextName.equals("masksProperties")) {
                        b = Ascii.SYN;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    jNextInt2 = jsonReader.nextInt();
                    break;
                case 1:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.bytedance.adsdk.MY.EO.MY.EO eoIlO = lEW.IlO(jsonReader, bc);
                        if (eoIlO != null) {
                            arrayList2.add(eoIlO);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case 2:
                    fNextDouble3 = (float) (jsonReader.nextDouble() * ((double) com.bytedance.adsdk.MY.vCE.vCE.IlO()));
                    break;
                case 3:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals("a")) {
                            jsonReader.beginArray();
                            if (jsonReader.hasNext()) {
                                evIlO = MY.IlO(jsonReader, bc);
                            }
                            while (jsonReader.hasNext()) {
                                jsonReader.skipValue();
                            }
                            jsonReader.endArray();
                        } else if (strNextName2.equals("d")) {
                            nvVCE = tV.vCE(jsonReader, bc);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                case 4:
                    fNextDouble2 = (float) (jsonReader.nextDouble() * ((double) com.bytedance.adsdk.MY.vCE.vCE.IlO()));
                    break;
                case 5:
                    strNextString3 = jsonReader.nextString();
                    break;
                case 6:
                    jsonReader.beginArray();
                    ArrayList arrayList3 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.hashCode();
                            if (strNextName3.equals("nm")) {
                                arrayList3.add(jsonReader.nextString());
                            } else if (strNextName3.equals("ty")) {
                                int iNextInt3 = jsonReader.nextInt();
                                if (iNextInt3 == 29) {
                                    IlO = Cc.IlO(jsonReader, bc);
                                } else if (iNextInt3 == 25) {
                                    nvIlO = new EV().IlO(jsonReader, bc);
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    bc.IlO("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(String.valueOf(arrayList3)));
                    break;
                case 7:
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case 8:
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case 9:
                    rpVarIlO = EO.IlO(jsonReader, bc);
                    break;
                case 10:
                    strNextString = jsonReader.nextString();
                    break;
                case 11:
                    fBc = (float) jsonReader.nextDouble();
                    break;
                case 12:
                    color = Color.parseColor(jsonReader.nextString());
                    break;
                case 13:
                    iNextInt2 = (int) (jsonReader.nextInt() * com.bytedance.adsdk.MY.vCE.vCE.IlO());
                    break;
                case 14:
                    fNextDouble5 = (float) jsonReader.nextDouble();
                    break;
                case 15:
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    break;
                case 16:
                    iNextInt = (int) (jsonReader.nextInt() * com.bytedance.adsdk.MY.vCE.vCE.IlO());
                    break;
                case 17:
                    myIlO = tV.IlO(jsonReader, bc, false);
                    break;
                case 18:
                    int iNextInt4 = jsonReader.nextInt();
                    if (iNextInt4 >= Cc.MY.values().length) {
                        bc.IlO("Unsupported matte type: ".concat(String.valueOf(iNextInt4)));
                    } else {
                        my2 = Cc.MY.values()[iNextInt4];
                        int i = AnonymousClass1.IlO[my2.ordinal()];
                        if (i == 1) {
                            bc.IlO("Unsupported matte type: Luma");
                        } else if (i == 2) {
                            bc.IlO("Unsupported matte type: Luma Inverted");
                        }
                        bc.IlO(1);
                    }
                    break;
                case 19:
                    int iNextInt5 = jsonReader.nextInt();
                    if (iNextInt5 < Cc.IlO.UNKNOWN.ordinal()) {
                        ilO = Cc.IlO.values()[iNextInt5];
                    } else {
                        ilO = Cc.IlO.UNKNOWN;
                    }
                    break;
                case 20:
                    jNextInt = jsonReader.nextInt();
                    break;
                case 21:
                    strNextString2 = jsonReader.nextString();
                    break;
                case 22:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList.add(pP.IlO(jsonReader, bc));
                    }
                    bc.IlO(arrayList.size());
                    jsonReader.endArray();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        ArrayList arrayList4 = new ArrayList();
        if (fNextDouble > 0.0f) {
            f = fValueOf;
            arrayList4.add(new com.bytedance.adsdk.MY.Bc.IlO(bc, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fNextDouble)));
        } else {
            f = fValueOf;
        }
        if (fBc <= 0.0f) {
            fBc = bc.Bc();
        }
        arrayList4.add(new com.bytedance.adsdk.MY.Bc.IlO(bc, fValueOf2, fValueOf2, null, fNextDouble, Float.valueOf(fBc)));
        arrayList4.add(new com.bytedance.adsdk.MY.Bc.IlO(bc, f, f, null, fBc, Float.valueOf(Float.MAX_VALUE)));
        if (strNextString.endsWith(".ai") || "ai".equals(strNextString3)) {
            bc.IlO("Convert your Illustrator layers to shape layers.");
        }
        return new com.bytedance.adsdk.MY.EO.EO.Cc(arrayList2, bc, strNextString, jNextInt, ilO, jNextInt2, strNextString2, arrayList, rpVarIlO, iNextInt, iNextInt2, color, fNextDouble5, fNextDouble4, fNextDouble2, fNextDouble3, nvVCE, evIlO, arrayList4, my2, myIlO, zNextBoolean, IlO, nvIlO);
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.MY.Cc.vAh$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IlO;

        static {
            int[] iArr = new int[Cc.MY.values().length];
            IlO = iArr;
            try {
                iArr[Cc.MY.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IlO[Cc.MY.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}
