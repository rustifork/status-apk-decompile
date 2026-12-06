package com.bytedance.sdk.openadsdk.oem;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.tl;
import com.bytedance.sdk.openadsdk.tV.EO;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IPMiBroadcastReceiver extends BroadcastReceiver {
    private static volatile IPMiBroadcastReceiver IlO;
    private IlO EO;
    private final LruCache<String, oeT> MY;
    private int tV = 0;

    private IPMiBroadcastReceiver() {
        int i = 10;
        int iIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("ip_data_config", "ip_ad_cache_count", 10);
        if (iIlO > 0 && iIlO <= 200) {
            i = iIlO;
        }
        new Object[]{"cacheSize=", Integer.valueOf(i)};
        this.MY = new LruCache<>(i);
    }

    public void IlO(String str, oeT oet) {
        if (TextUtils.isEmpty(str) || oet == null || this.MY.get(str) != null) {
            return;
        }
        this.MY.put(str, oet);
    }

    public oeT IlO(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.MY.get(str);
    }

    public void IlO(IlO ilO) {
        this.EO = ilO;
    }

    public void IlO() {
        this.EO = null;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        if ("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT".equals(intent.getAction())) {
            mmj.EO(new lEW("ip-mi") { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    final int i;
                    final int i2;
                    final int i3;
                    try {
                        int intExtra = 0;
                        final int intExtra2 = intent.getIntExtra("errorCode", 0);
                        if (intExtra2 < 0) {
                            int intExtra3 = intent.getIntExtra("reason", 0);
                            if (intExtra2 == -4 && intExtra3 == -1) {
                                return;
                            } else {
                                i = intExtra3;
                            }
                        } else {
                            i = 0;
                        }
                        if (intExtra2 == 5) {
                            int intExtra4 = intent.getIntExtra("status", 0);
                            if (intExtra4 == -2) {
                                try {
                                    intExtra = intent.getIntExtra("progress", 0);
                                } catch (Throwable unused) {
                                    IPMiBroadcastReceiver.this.tV = 1;
                                }
                                if (intExtra < 100) {
                                    return;
                                }
                            }
                            i2 = intExtra4;
                            i3 = intExtra;
                        } else {
                            i2 = 0;
                            i3 = 0;
                        }
                        String stringExtra = intent.getStringExtra("packageName");
                        IlO ilO = IPMiBroadcastReceiver.this.EO;
                        if (intExtra2 > 0 && ilO != null) {
                            ilO.IlO(stringExtra, intExtra2);
                        }
                        final oeT oetIlO = IPMiBroadcastReceiver.this.IlO(stringExtra);
                        new Object[]{"err_code=", Integer.valueOf(intExtra2), " reason=", Integer.valueOf(i), " status=", Integer.valueOf(i2), " progress=", Integer.valueOf(i3)};
                        if (oetIlO != null) {
                            EO.IlO(System.currentTimeMillis(), oetIlO, zLG.IlO(oetIlO), "ip_listener_log", new com.bytedance.sdk.openadsdk.ea.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.1.1
                                @Override // com.bytedance.sdk.openadsdk.ea.EO.IlO
                                public JSONObject IlO() {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        JSONObject jSONObject2 = new JSONObject();
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("ip_error_code", intExtra2);
                                        oeT oet = oetIlO;
                                        if (oet != null) {
                                            jSONObject3.put("ip_is_w2a", oet.DmF());
                                        }
                                        int i4 = intExtra2;
                                        if (i4 > 0) {
                                            if (i4 == 5) {
                                                jSONObject3.put("ip_status", i2);
                                                jSONObject3.put("ip_exec_type", IPMiBroadcastReceiver.this.tV);
                                            }
                                            if (i2 == -2) {
                                                jSONObject3.put("ip_progress", i3);
                                            }
                                        }
                                        if (intExtra2 < 0) {
                                            jSONObject3.put("ip_reason", i);
                                        }
                                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                                        jSONObject.put("ad_extra_data", jSONObject2);
                                        return jSONObject;
                                    } catch (Throwable th) {
                                        com.bytedance.sdk.component.utils.oeT.EO("IPMiBroadcastReceiver", th.getMessage());
                                        return jSONObject;
                                    }
                                }
                            });
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.oeT.EO("IPMiBroadcastReceiver", th.getMessage());
                    }
                }
            });
        }
    }

    public static IPMiBroadcastReceiver IlO(Context context) {
        int iIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("ip_data_config", "ip_link_listener", 0);
        new Object[]{"open =", Integer.valueOf(iIlO)};
        if (iIlO == 0) {
            return null;
        }
        if (IlO == null) {
            synchronized (IPMiBroadcastReceiver.class) {
                if (IlO == null) {
                    IlO = new IPMiBroadcastReceiver();
                    IntentFilter intentFilter = new IntentFilter("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT");
                    if (Build.VERSION.SDK_INT >= 34 && zLG.NV(context) >= 34) {
                        context.registerReceiver(IlO, intentFilter, 2);
                    } else {
                        context.registerReceiver(IlO, intentFilter);
                    }
                }
            }
        }
        return IlO;
    }

    public static void IlO(final Context context, oeT oet) {
        tl tlVarIWr;
        if (IlO == null && oet != null && (tlVarIWr = oet.IWr()) != null && tlVarIWr.Bc()) {
            bWL.MY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        IPMiBroadcastReceiver.IlO(cl.IlO(context));
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.oeT.EO("IPMiBroadcastReceiver", th.getMessage());
                    }
                }
            });
        }
    }
}
