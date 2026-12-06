package com.bykv.vk.openvk.IlO.IlO.MY;

import com.bykv.vk.openvk.IlO.IlO.IlO.IlO.MY;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    private static MY Cc = null;
    public static int EO = 10;
    public static int IlO = 10;
    public static int MY = 10;
    public static int tV = 10;

    public static void IlO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            IlO = jSONObject.optInt("splash", 10);
            MY = jSONObject.optInt("reward", 10);
            EO = jSONObject.optInt("brand", 10);
            int iOptInt = jSONObject.optInt("other", 10);
            tV = iOptInt;
            if (IlO < 0) {
                IlO = 10;
            }
            if (MY < 0) {
                MY = 10;
            }
            if (EO < 0) {
                EO = 10;
            }
            if (iOptInt < 0) {
                tV = 10;
            }
            new Object[]{"splash=", Integer.valueOf(IlO), ",reward=", Integer.valueOf(MY), ",brand=", Integer.valueOf(EO), ",other=", Integer.valueOf(tV)};
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void IlO(MY my) {
        Cc = my;
    }

    public static void IlO() {
        MY my = Cc;
        if (my != null) {
            my.tV();
        }
    }

    public static int MY() {
        return IlO;
    }

    public static int EO() {
        return MY;
    }

    public static int tV() {
        return EO;
    }

    public static int Cc() {
        return tV;
    }
}
