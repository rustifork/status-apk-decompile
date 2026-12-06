package com.bytedance.sdk.openadsdk.core.rp.Cc;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO;
import com.bykv.vk.openvk.IlO.IlO.IlO.EO.EO;
import com.bytedance.sdk.component.MY.IlO.Bc;
import com.bytedance.sdk.component.lEW.lEW;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.DmF;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.EV;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.NV;
import com.bytedance.sdk.openadsdk.tV.Cc.MY.rp;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.zLG;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    public static final com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO IlO = new com.bykv.vk.openvk.IlO.IlO.MY.IlO.MY.IlO();

    private static boolean IlO(EO eo) {
        return true;
    }

    public static void IlO(final EO eo, final IlO.InterfaceC0202IlO interfaceC0202IlO) {
        oeT oet;
        AdSlot adSlot;
        if ((eo.vCE() > 0 || eo.hp()) && eo.cL() != -2) {
            if (eo.cL() != 1) {
                eo.Cc(6000);
                eo.vCE(6000);
                eo.Bc(6000);
                boolean z = eo.Cc("material_meta") != null && (eo.Cc("material_meta") instanceof oeT);
                boolean z2 = eo.Cc("ad_slot") != null && (eo.Cc("ad_slot") instanceof AdSlot);
                if (z && z2) {
                    oeT oet2 = (oeT) eo.Cc("material_meta");
                    AdSlot adSlot2 = (AdSlot) eo.Cc("ad_slot");
                    MY(eo, oet2, adSlot2);
                    oet = oet2;
                    adSlot = adSlot2;
                } else {
                    oet = null;
                    adSlot = null;
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                final AdSlot adSlot3 = adSlot;
                final oeT oet3 = oet;
                final IlO.InterfaceC0202IlO interfaceC0202IlO2 = new IlO.InterfaceC0202IlO() { // from class: com.bytedance.sdk.openadsdk.core.rp.Cc.IlO.1
                    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0202IlO
                    public void IlO(EO eo2, int i) {
                        IlO.InterfaceC0202IlO interfaceC0202IlO3 = interfaceC0202IlO;
                        if (interfaceC0202IlO3 != null) {
                            interfaceC0202IlO3.IlO(eo2, i);
                        }
                        if (oet3 == null || adSlot3 == null) {
                            return;
                        }
                        IlO.MY(eo, oet3, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime);
                    }

                    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0202IlO
                    public void IlO(EO eo2, int i, String str) {
                        IlO.InterfaceC0202IlO interfaceC0202IlO3 = interfaceC0202IlO;
                        if (interfaceC0202IlO3 != null) {
                            interfaceC0202IlO3.IlO(eo2, i, str);
                        }
                        if (oet3 == null || adSlot3 == null) {
                            return;
                        }
                        IlO.MY(eo, oet3, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime, i, str);
                    }

                    @Override // com.bykv.vk.openvk.IlO.IlO.IlO.Cc.IlO.InterfaceC0202IlO
                    public void MY(EO eo2, int i) {
                        AdSlot adSlot4;
                        IlO.InterfaceC0202IlO interfaceC0202IlO3 = interfaceC0202IlO;
                        if (interfaceC0202IlO3 != null) {
                            interfaceC0202IlO3.IlO(eo2, i);
                        }
                        oeT oet4 = oet3;
                        if (oet4 != null && (adSlot4 = adSlot3) != null) {
                            IlO.EO(eo, oet4, adSlot4);
                        }
                        new Object[]{"cancel: ", eo.cl()};
                    }
                };
                if (!IlO(eo.zPa())) {
                    if (interfaceC0202IlO != null) {
                        interfaceC0202IlO.IlO(eo, 404, "unexpected url: " + eo.zPa());
                    }
                    MY(eo, oet3, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime, -1, "video url is invalid");
                    return;
                } else {
                    lEW lew = new lEW("VideoPreload") { // from class: com.bytedance.sdk.openadsdk.core.rp.Cc.IlO.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                IlO.IlO.IlO(cl.IlO(), eo, interfaceC0202IlO2);
                            } catch (Throwable th) {
                                th.getMessage();
                            }
                        }
                    };
                    if (mmj.vCE()) {
                        mmj.MY(lew);
                        return;
                    } else {
                        lew.run();
                        return;
                    }
                }
            }
        }
        if (interfaceC0202IlO != null) {
            interfaceC0202IlO.IlO(eo, 100);
        }
    }

    private static void MY(EO eo, oeT oet, AdSlot adSlot) {
        if (IlO(eo)) {
            com.bytedance.sdk.openadsdk.ea.EO.IlO("load_video_start", new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oet, zLG.EO(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(oet, (String) null, -1, eo), new EV(eo.zPa(), eo.hp() ? eo.rp() : eo.vCE())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void MY(EO eo, oeT oet, AdSlot adSlot, long j, int i, String str) {
        if (IlO(eo)) {
            String strEO = zLG.EO(adSlot.getDurationSlotType());
            JSONObject jSONObjectIlO = com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(oet, (String) null, -1, eo);
            NV nv = new NV();
            nv.IlO(eo.zPa());
            nv.IlO(eo.vCE());
            nv.MY(j);
            nv.IlO(i);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            nv.MY(str);
            nv.EO("");
            com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO((com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO<NV>) new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oet, strEO, jSONObjectIlO, nv));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void MY(EO eo, oeT oet, AdSlot adSlot, long j) {
        if (IlO(eo)) {
            String strEO = zLG.EO(adSlot.getDurationSlotType());
            JSONObject jSONObjectIlO = com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(oet, (String) null, -1, eo);
            rp rpVar = new rp();
            rpVar.IlO(eo.zPa());
            rpVar.IlO(eo.vCE());
            rpVar.MY(j);
            if (eo.oeT() == 1) {
                rpVar.EO(1L);
            } else {
                rpVar.EO(0L);
            }
            com.bytedance.sdk.openadsdk.ea.EO.IlO("load_video_success", new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oet, strEO, jSONObjectIlO, rpVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void EO(EO eo, oeT oet, AdSlot adSlot) {
        if (IlO(eo)) {
            com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.MY((com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO<DmF>) new com.bytedance.sdk.openadsdk.tV.Cc.MY.IlO(oet, zLG.EO(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.tV.Cc.IlO.IlO.IlO(oet, (String) null, -1, eo), new DmF(eo.zPa(), eo.vCE())));
        }
    }

    public static boolean IlO(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            str2 = "http:" + str.substring(3);
        } else {
            str2 = str.regionMatches(true, 0, "wss:", 0, 4) ? "https:" + str.substring(4) : str;
        }
        return Bc.EO(str2) != null;
    }
}
