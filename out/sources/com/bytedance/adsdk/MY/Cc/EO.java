package com.bytedance.adsdk.MY.Cc;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    /* JADX WARN: Removed duplicated region for block: B:115:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static com.bytedance.adsdk.MY.EO.IlO.rp IlO(JsonReader jsonReader, com.bytedance.adsdk.MY.Bc bc) throws IOException {
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO;
        com.bytedance.adsdk.MY.Bc bc2 = bc;
        boolean z = jsonReader.peek() == JsonToken.BEGIN_OBJECT;
        if (z) {
            jsonReader.beginObject();
        }
        com.bytedance.adsdk.MY.EO.IlO.MY my = null;
        com.bytedance.adsdk.MY.EO.IlO.Cc ccIlO = null;
        com.bytedance.adsdk.MY.EO.IlO.hp<PointF, PointF> hpVarMY = null;
        com.bytedance.adsdk.MY.EO.IlO.Bc bcTV = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO2 = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO3 = null;
        com.bytedance.adsdk.MY.EO.IlO.tV tVVarMY = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO4 = null;
        com.bytedance.adsdk.MY.EO.IlO.MY myIlO5 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "a":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals(CampaignEx.JSON_KEY_AD_K)) {
                            ccIlO = IlO.IlO(jsonReader, bc);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    bc2 = bc;
                    break;
                case "o":
                    tVVarMY = tV.MY(jsonReader, bc);
                    bc2 = bc;
                    break;
                case "p":
                    hpVarMY = IlO.MY(jsonReader, bc);
                    bc2 = bc;
                    break;
                case "r":
                    myIlO = tV.IlO(jsonReader, bc2, false);
                    if (!myIlO.EO().isEmpty()) {
                        myIlO.EO().add(new com.bytedance.adsdk.MY.Bc.IlO(bc2, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(bc2.Bc())));
                    } else {
                        if (((com.bytedance.adsdk.MY.Bc.IlO) myIlO.EO().get(0)).IlO != 0) {
                            my = myIlO;
                            bc2 = bc;
                        } else {
                            myIlO.EO().set(0, new com.bytedance.adsdk.MY.Bc.IlO(bc, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(bc.Bc())));
                        }
                        break;
                    }
                    bc2 = bc;
                    my = myIlO;
                    break;
                case "s":
                    bcTV = tV.tV(jsonReader, bc);
                    break;
                case "eo":
                    myIlO5 = tV.IlO(jsonReader, bc2, false);
                    break;
                case "rz":
                    bc2.IlO("Lottie doesn't support 3D layers.");
                    myIlO = tV.IlO(jsonReader, bc2, false);
                    if (!myIlO.EO().isEmpty()) {
                    }
                    bc2 = bc;
                    my = myIlO;
                    break;
                case "sa":
                    myIlO3 = tV.IlO(jsonReader, bc2, false);
                    break;
                case "sk":
                    myIlO2 = tV.IlO(jsonReader, bc2, false);
                    break;
                case "so":
                    myIlO4 = tV.IlO(jsonReader, bc2, false);
                    break;
                default:
                    jsonReader.skipValue();
                    bc2 = bc;
                    break;
            }
        }
        if (z) {
            jsonReader.endObject();
        }
        return new com.bytedance.adsdk.MY.EO.IlO.rp(IlO(ccIlO) ? null : ccIlO, IlO(hpVarMY) ? null : hpVarMY, IlO(bcTV) ? null : bcTV, IlO(my) ? null : my, tVVarMY, myIlO4, myIlO5, MY(myIlO2) ? null : myIlO2, EO(myIlO3) ? null : myIlO3);
    }

    private static boolean IlO(com.bytedance.adsdk.MY.EO.IlO.Cc cc) {
        if (cc != null) {
            return cc.MY() && cc.EO().get(0).IlO.equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean IlO(com.bytedance.adsdk.MY.EO.IlO.hp<PointF, PointF> hpVar) {
        if (hpVar != null) {
            return !(hpVar instanceof com.bytedance.adsdk.MY.EO.IlO.DmF) && hpVar.MY() && hpVar.EO().get(0).IlO.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean IlO(com.bytedance.adsdk.MY.EO.IlO.MY my) {
        if (my != null) {
            return my.MY() && ((Float) ((com.bytedance.adsdk.MY.Bc.IlO) my.EO().get(0)).IlO).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean IlO(com.bytedance.adsdk.MY.EO.IlO.Bc bc) {
        if (bc != null) {
            return bc.MY() && ((com.bytedance.adsdk.MY.Bc.EO) ((com.bytedance.adsdk.MY.Bc.IlO) bc.EO().get(0)).IlO).MY(1.0f, 1.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean MY(com.bytedance.adsdk.MY.EO.IlO.MY my) {
        if (my != null) {
            return my.MY() && ((Float) ((com.bytedance.adsdk.MY.Bc.IlO) my.EO().get(0)).IlO).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean EO(com.bytedance.adsdk.MY.EO.IlO.MY my) {
        if (my != null) {
            return my.MY() && ((Float) ((com.bytedance.adsdk.MY.Bc.IlO) my.EO().get(0)).IlO).floatValue() == 0.0f;
        }
        return true;
    }
}
