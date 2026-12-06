package com.bytedance.sdk.openadsdk.component.reward.IlO;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.vAh;
import com.bytedance.sdk.openadsdk.core.pP;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    private static final SparseArray<WeakReference<oeT>> IlO = new SparseArray<>();

    public static void IlO(IlO ilO, Intent intent, Bundle bundle) {
        IlO(intent, ilO);
        IlO(bundle, ilO);
    }

    public static oeT IlO(Intent intent, Bundle bundle, com.bytedance.sdk.openadsdk.core.rp.tV.MY my) {
        if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            com.bytedance.sdk.openadsdk.core.model.IlO ilOBc = pP.IlO().Bc();
            vah = ilOBc != null ? new vAh(ilOBc) : null;
            if (my != null) {
                my.IlO(bundle);
            }
            pP.IlO().vCE();
        } else if (intent != null) {
            try {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_AD_INFO);
                if (stringExtra != null) {
                    vah = new vAh(com.bytedance.sdk.openadsdk.core.model.IlO.EO(new JSONObject(stringExtra)));
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.RFDM", "", e);
            }
        }
        if (bundle != null) {
            try {
                WeakReference<oeT> weakReference = IlO.get(bundle.getInt("meta_tmp"));
                if (weakReference != null) {
                    vah = weakReference.get();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.RFDM", "", th);
            }
        }
        if (vah != null) {
            vah.IlO(vah.kBB(), 7);
        }
        return vah;
    }

    public static void IlO(Intent intent, IlO ilO) {
        if (intent == null) {
            return;
        }
        ilO.vAh.MY(intent.getBooleanExtra("video_is_cached", false));
        ilO.quf = intent.getStringExtra("multi_process_listener_key");
        ilO.nm = intent.getIntExtra("orientation_angle", 0) == 3;
    }

    public static void IlO(Bundle bundle, IlO ilO) {
        if (bundle == null) {
            return;
        }
        ilO.quf = bundle.getString("multi_process_listener_key");
        ilO.vAh.MY(bundle.getBoolean("video_is_cached", false));
        ilO.uvo = bundle.getBoolean("is_mute");
        if (bundle.getLong("video_current") > 0) {
            ilO.vAh.MY(bundle.getLong("video_current", 0L));
        }
        ilO.IlO(bundle.getBoolean("has_show_skip_btn"));
    }

    public static void IlO(IlO ilO, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            oeT oet = ilO.MY;
            IlO.append(oet.hashCode(), new WeakReference<>(oet));
            bundle.putInt("meta_tmp", oet.hashCode());
            bundle.putString("multi_process_listener_key", ilO.quf);
            bundle.putBoolean("video_is_cached", ilO.vAh.vSq());
            bundle.putLong("video_current", ilO.vAh.EV());
            bundle.putBoolean("is_mute", ilO.uvo);
            bundle.putBoolean("has_show_skip_btn", ilO.ii);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void IlO(Intent intent, Activity activity, boolean z, com.bytedance.sdk.openadsdk.core.model.IlO ilO, String str) {
        int rotation;
        if (activity == null) {
            intent.addFlags(268435456);
        } else {
            try {
                rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.oeT.IlO("TTAD.RFDM", "", e);
                rotation = 0;
            }
            intent.putExtra("orientation_angle", rotation);
            intent.putExtra("video_is_cached", z);
            if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                JSONObject jSONObjectBWL = ilO.bWL();
                if (jSONObjectBWL == null) {
                    return;
                }
                intent.putExtra(TTAdConstant.MULTI_PROCESS_AD_INFO, jSONObjectBWL.toString());
                intent.putExtra("multi_process_listener_key", str);
                return;
            }
            pP.IlO().vCE();
            pP.IlO().IlO(ilO);
            return;
        }
        rotation = 0;
        intent.putExtra("orientation_angle", rotation);
        intent.putExtra("video_is_cached", z);
        if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
        }
    }
}
