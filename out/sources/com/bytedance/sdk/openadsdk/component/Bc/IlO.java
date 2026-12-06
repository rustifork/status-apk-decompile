package com.bytedance.sdk.openadsdk.component.Bc;

import android.content.Context;
import com.bytedance.sdk.component.utils.Bc;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.vCE;
import com.bytedance.sdk.openadsdk.core.DmF;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.multipro.MY;
import com.facebook.internal.NativeProtocol;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    public static File IlO(String str) {
        return new File(CacheDirFactory.getICacheDir(0).MY() + File.separator + str);
    }

    public static File MY(String str) {
        return IlO(cl.IlO(), vCE.IlO(cl.IlO()).MY(), str);
    }

    public static File IlO(Context context, String str, String str2) {
        return Bc.IlO(context, MY.EO(), str, str2);
    }

    public static void IlO(File file) {
        if (file == null) {
            return;
        }
        try {
            Bc.MY(file);
        } catch (Throwable unused) {
        }
    }

    public static void IlO(Context context) {
        try {
            vCE.IlO(context).IlO();
        } catch (Throwable unused) {
        }
    }

    public static String IlO() {
        return Bc.IlO(cl.IlO(), MY.EO(), vCE.IlO(cl.IlO()).MY()).getAbsolutePath();
    }

    public static void IlO(JSONObject jSONObject, int i, boolean z) {
        try {
            String strLEW = DmF.MY().lEW();
            int iDmF = DmF.MY().DmF();
            JSONObject jSONObject2 = jSONObject.getJSONObject("creative");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, strLEW);
            if (!z) {
                jSONObject3.put("app_icon_id", "@".concat(String.valueOf(iDmF)));
            } else if (DmF.MY().DmF() != 0) {
                jSONObject3.put("app_icon_id", "local://pag_open_icon_id");
            }
            jSONObject2.put("open_app_info", jSONObject3);
            if (jSONObject2.optJSONObject("video") == null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("video_duration", cl.tV().oeT(String.valueOf(i)));
                jSONObject2.put("video", jSONObject4);
            }
        } catch (Exception e) {
            oeT.EO("TTAppOpenUtils", e.getMessage());
        }
    }

    public static int IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet, int i) {
        return i - oet.TU();
    }
}
