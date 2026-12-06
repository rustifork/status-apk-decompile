package com.bytedance.sdk.openadsdk.es.IlO.IlO;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.zLG;

/* JADX INFO: loaded from: classes9.dex */
public class Bc {
    public static vCE IlO(Context context, oeT oet, String str) {
        if (EO.IlO()) {
            return new Cc(context, oet, str);
        }
        if (zLG.lEW(context)) {
            return new tV(context, oet, str);
        }
        return new IlO(context, oet, str);
    }
}
