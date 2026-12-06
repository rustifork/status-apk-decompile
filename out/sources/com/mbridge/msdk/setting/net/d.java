package com.mbridge.msdk.setting.net;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.g;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: compiled from: SettingRequestDiff.java */
/* JADX INFO: loaded from: classes14.dex */
public class d {
    public static void a(Context context, e eVar) {
        if (eVar == null) {
            return;
        }
        try {
            eVar.a("gaid", g.d());
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                q0.b("SettingRequestDiff", e.getMessage());
            }
        }
    }
}
