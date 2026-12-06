package com.bytedance.sdk.openadsdk.cl;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.lEW;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.openadsdk.core.bWL;
import com.bytedance.sdk.openadsdk.core.cl;
import java.util.List;
import kotlinx.datetime.internal.DateCalculationsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    private static volatile HandlerThread EO = lEW.IlO("pag__bus_monitor", 0);
    private static volatile IlO IlO;
    private static Boolean MY;
    private static volatile Handler tV;

    public static IlO IlO() {
        if (IlO == null) {
            synchronized (EO.class) {
                if (IlO == null) {
                    IlO = IlO.IlO(new MY() { // from class: com.bytedance.sdk.openadsdk.cl.EO.1
                        @Override // com.bytedance.sdk.openadsdk.cl.MY
                        public Context getContext() {
                            return cl.IlO();
                        }

                        @Override // com.bytedance.sdk.openadsdk.cl.MY
                        public Handler getHandler() {
                            return EO.Cc();
                        }

                        @Override // com.bytedance.sdk.openadsdk.cl.MY
                        public int getUploadIntervalTime() {
                            int iIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("bus_monitor_config", "interval", 43200000);
                            return iIlO < 3600000 ? DateCalculationsKt.MILLIS_PER_DAY : iIlO;
                        }

                        @Override // com.bytedance.sdk.openadsdk.cl.MY
                        public boolean isMonitorOpen() {
                            if (EO.MY != null) {
                                return EO.MY.booleanValue();
                            }
                            Boolean unused = EO.MY = Boolean.valueOf(com.bytedance.sdk.openadsdk.AXM.IlO.IlO("bus_monitor_config", "enable", 0) == 1);
                            return EO.MY.booleanValue();
                        }

                        @Override // com.bytedance.sdk.openadsdk.cl.MY
                        public void onMonitorUpload(List<com.bytedance.sdk.openadsdk.cl.MY.IlO> list) {
                            if (list == null || list.isEmpty()) {
                                return;
                            }
                            for (final com.bytedance.sdk.openadsdk.cl.MY.IlO ilO : list) {
                                com.bytedance.sdk.openadsdk.ea.EO.IlO();
                                com.bytedance.sdk.openadsdk.ea.EO.IlO("bus_monitor", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.cl.EO.1.1
                                    @Override // com.bytedance.sdk.openadsdk.ea.MY
                                    public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                                        JSONObject jSONObject = new JSONObject();
                                        try {
                                            jSONObject.put("sdk_version", ilO.MY());
                                            jSONObject.put("scene", ilO.EO());
                                            jSONObject.put("start_count", ilO.tV());
                                            jSONObject.put("success_count", ilO.Cc());
                                            jSONObject.put("fail_count", ilO.vCE());
                                            jSONObject.put("rit", ilO.Bc());
                                            jSONObject.put("tag", ilO.lEW());
                                            jSONObject.put("label", ilO.DmF());
                                            jSONObject.put("mediation", ilO.EV());
                                            jSONObject.put("is_init", ilO.rp());
                                            jSONObject.put("extra", ilO.hp());
                                            String string = jSONObject.toString();
                                            new Object[]{"logStr = ", string};
                                            return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("bus_monitor").MY(string);
                                        } catch (Exception e) {
                                            oeT.IlO("BusMonitorUtils", "onMonitorUpload: ", e);
                                            return null;
                                        }
                                    }
                                });
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.cl.MY
                        public int getOnceLogCount() {
                            int iIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("bus_monitor_config", "once_count", 10);
                            if (iIlO > 100 || iIlO < 5) {
                                return 10;
                            }
                            return iIlO;
                        }

                        @Override // com.bytedance.sdk.openadsdk.cl.MY
                        public int getOnceLogInterval() {
                            int iIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("bus_monitor_config", "once_interval", 10000);
                            if (iIlO < 10000) {
                                return 10000;
                            }
                            return iIlO;
                        }

                        @Override // com.bytedance.sdk.openadsdk.cl.MY
                        public HandlerThread getSafeHandlerThread(String str, int i) {
                            return lEW.IlO(str, i);
                        }
                    });
                }
            }
        }
        return IlO;
    }

    public static void IlO(tV tVVar) {
        IlO().IlO(new Cc(tVVar, 1, 0, 0));
    }

    public static void MY(tV tVVar) {
        IlO().IlO(new Cc(tVVar, 0, 1, 0));
    }

    public static void EO(tV tVVar) {
        IlO().IlO(new Cc(tVVar, 0, 0, 1));
    }

    public static void MY() {
        IlO().IlO(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Handler Cc() {
        if (EO == null || !EO.isAlive()) {
            synchronized (bWL.class) {
                if (EO == null || !EO.isAlive()) {
                    EO = lEW.IlO("csj_init_handle", -1);
                    tV = new Handler(EO.getLooper());
                }
            }
        } else if (tV == null) {
            synchronized (bWL.class) {
                if (tV == null) {
                    tV = new Handler(EO.getLooper());
                }
            }
        }
        return tV;
    }
}
