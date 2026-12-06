package com.bytedance.sdk.openadsdk.component.IlO;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.openadsdk.core.MY.EO;
import com.bytedance.sdk.openadsdk.core.lEW.DmF;
import com.bytedance.sdk.openadsdk.core.lEW.lEW;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.es.IlO.IlO.Bc;
import java.util.HashMap;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    public static IlO IlO(oeT oet, Activity activity, com.bytedance.sdk.openadsdk.component.lEW.IlO ilO) {
        IlO ilO2 = new IlO(activity.getApplicationContext(), oet, "open_ad", 4, ilO);
        ilO2.IlO(activity.findViewById(R.id.content));
        ilO2.MY(activity.findViewById(520093713));
        IlO(activity.getApplicationContext(), oet, ilO2);
        IlO(ilO2, oet);
        return ilO2;
    }

    public static DmF IlO(oeT oet, Activity activity, final com.bytedance.sdk.openadsdk.component.lEW.IlO ilO, com.bytedance.sdk.openadsdk.component.DmF.MY my) {
        DmF dmF = new DmF(activity, oet, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.IlO.MY.1
            @Override // com.bytedance.sdk.openadsdk.core.MY.MY, com.bytedance.sdk.openadsdk.core.MY.EO
            public void IlO(View view, float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, boolean z) {
                HashMap map = new HashMap();
                map.put(TypedValues.TransitionType.S_DURATION, Long.valueOf(ilO.EO()));
                IlO(map);
                super.IlO(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        dmF.IlO(my);
        IlO(activity.getApplicationContext(), oet, dmF);
        IlO(dmF, oet);
        return dmF;
    }

    public static lEW MY(oeT oet, Activity activity, final com.bytedance.sdk.openadsdk.component.lEW.IlO ilO, com.bytedance.sdk.openadsdk.component.DmF.MY my) {
        lEW lew = new lEW(activity.getApplicationContext(), oet, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.IlO.MY.2
            @Override // com.bytedance.sdk.openadsdk.core.MY.IlO, com.bytedance.sdk.openadsdk.core.MY.MY, com.bytedance.sdk.openadsdk.core.MY.EO
            public void IlO(View view, float f, float f2, float f3, float f4, SparseArray<EO.IlO> sparseArray, boolean z) {
                HashMap map = new HashMap();
                map.put(TypedValues.TransitionType.S_DURATION, Long.valueOf(ilO.EO()));
                IlO(map);
                super.IlO(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        lew.IlO((View) my);
        IlO(activity.getApplicationContext(), oet, lew);
        IlO(lew, oet);
        return lew;
    }

    public static void IlO(com.bytedance.sdk.openadsdk.core.MY.MY my, oeT oet) {
        HashMap map = new HashMap();
        map.put("click_area", Integer.valueOf(oet.es()));
        map.put("openad_creative_type", oeT.Cc(oet) ? "video_normal_ad" : "image_normal_ad");
        map.put("click_scence", Integer.valueOf(OOq.EO(oet) ? 3 : 1));
        my.IlO(map);
    }

    private static void IlO(Context context, oeT oet, com.bytedance.sdk.openadsdk.core.MY.MY my) {
        if (oet == null || oet.Jz() != 4) {
            return;
        }
        my.IlO(Bc.IlO(context, oet, "open_ad"));
    }
}
