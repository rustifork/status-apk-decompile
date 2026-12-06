package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.component.utils.MY;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.bytedance.sdk.openadsdk.utils.pP;
import com.bytedance.sdk.openadsdk.utils.vSq;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
class lEW extends PAGRewardedAd {
    private boolean Cc;
    private boolean DmF;
    private final AdSlot EO;
    private final Context IlO;
    private final com.bytedance.sdk.openadsdk.core.model.IlO MY;
    private boolean lEW;
    private com.bytedance.sdk.openadsdk.IlO.Cc.IlO tV;
    private final AtomicBoolean vCE = new AtomicBoolean(false);
    private final String Bc = pP.IlO();

    lEW(Context context, com.bytedance.sdk.openadsdk.core.model.IlO ilO, AdSlot adSlot) {
        this.IlO = context;
        this.MY = ilO;
        this.EO = adSlot;
    }

    public void IlO() {
        if (this.vCE.get()) {
            return;
        }
        this.Cc = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.tV = new DmF(pAGRewardedAdInteractionListener);
        IlO(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.tV = new DmF(pAGRewardedAdInteractionCallback);
        IlO(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(Activity activity) {
        Intent intent;
        if (activity != null && activity.isFinishing()) {
            activity = null;
        }
        com.bytedance.sdk.openadsdk.core.model.IlO ilO = this.MY;
        if (ilO != null && ilO.Cc()) {
            boolean zBc = this.MY.Bc();
            final oeT oetVCE = this.MY.vCE();
            if (!com.bykv.vk.openvk.IlO.IlO.MY.MY.IlO.IlO()) {
                com.bytedance.sdk.openadsdk.tV.EO.IlO(oetVCE, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
                throw new IllegalStateException("Cannot be called in a child thread —— TTRewardVideoAd.showRewardVideoAd");
            }
            List<oeT> listTV = this.MY.tV();
            if (listTV != null) {
                Iterator<oeT> it = listTV.iterator();
                while (it.hasNext()) {
                    IPMiBroadcastReceiver.IlO(this.IlO, it.next());
                }
            }
            if (this.vCE.compareAndSet(false, true)) {
                if (oetVCE == null || oetVCE.fdM() == null) {
                    com.bytedance.sdk.openadsdk.tV.EO.IlO(oetVCE, "fullscreen_interstitial_ad", "materialMeta error ");
                    return;
                }
                Context contextIlO = activity == null ? this.IlO : activity;
                if (contextIlO == null) {
                    contextIlO = cl.IlO();
                }
                if (com.bytedance.sdk.openadsdk.core.settings.hp.aP().tU() && IlO(this.MY)) {
                    intent = new Intent(contextIlO, (Class<?>) TTAdActivity.class);
                } else if (zBc || IlO(oetVCE)) {
                    intent = new Intent(contextIlO, (Class<?>) TTRewardExpressVideoActivity.class);
                } else {
                    intent = new Intent(contextIlO, (Class<?>) TTRewardVideoActivity.class);
                }
                Intent intent2 = intent;
                com.bytedance.sdk.openadsdk.component.reward.IlO.MY.IlO(intent2, activity, this.Cc, this.MY, this.Bc);
                intent2.putExtra("media_extra", this.EO.getMediaExtra());
                intent2.putExtra("user_id", this.EO.getUserID());
                intent2.putExtra("start_show_time", SystemClock.elapsedRealtime());
                if (!com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
                    com.bytedance.sdk.openadsdk.core.pP.IlO().IlO(this.tV);
                    this.tV = null;
                }
                final boolean z = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("start_activity_async", 0) == 1;
                if (z) {
                    com.bytedance.sdk.openadsdk.cl.EO.IlO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.component.reward.lEW.1
                        @Override // com.bytedance.sdk.openadsdk.cl.tV
                        public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                            com.bytedance.sdk.openadsdk.cl.MY.IlO ilO2 = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                            ilO2.MY("start_activity");
                            ilO2.tV("rewarded_video");
                            return ilO2;
                        }
                    });
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                com.bytedance.sdk.component.utils.MY.IlO(contextIlO, intent2, new MY.InterfaceC0245MY() { // from class: com.bytedance.sdk.openadsdk.component.reward.lEW.2
                    @Override // com.bytedance.sdk.component.utils.MY.InterfaceC0245MY
                    public void IlO() {
                        if (z) {
                            com.bytedance.sdk.openadsdk.cl.EO.MY(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.component.reward.lEW.2.1
                                @Override // com.bytedance.sdk.openadsdk.cl.tV
                                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO2 = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                                    ilO2.MY("start_activity");
                                    ilO2.tV("rewarded_video");
                                    return ilO2;
                                }
                            });
                            final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            com.bytedance.sdk.openadsdk.ea.EO.IlO("start_activity_action", false, new com.bytedance.sdk.openadsdk.ea.MY() { // from class: com.bytedance.sdk.openadsdk.component.reward.lEW.2.2
                                @Override // com.bytedance.sdk.openadsdk.ea.MY
                                public com.bytedance.sdk.openadsdk.ea.IlO.EO getLogStats() throws Exception {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put(TypedValues.TransitionType.S_DURATION, jElapsedRealtime2);
                                    return com.bytedance.sdk.openadsdk.ea.IlO.tV.MY().IlO("start_activity_action").MY(jSONObject.toString());
                                }
                            });
                        }
                    }

                    @Override // com.bytedance.sdk.component.utils.MY.InterfaceC0245MY
                    public void IlO(Throwable th) {
                        com.bytedance.sdk.openadsdk.tV.EO.IlO(oetVCE, "fullscreen_interstitial_ad", "activity start  fail ");
                        if (z) {
                            com.bytedance.sdk.openadsdk.cl.EO.EO(new com.bytedance.sdk.openadsdk.cl.tV() { // from class: com.bytedance.sdk.openadsdk.component.reward.lEW.2.3
                                @Override // com.bytedance.sdk.openadsdk.cl.tV
                                public com.bytedance.sdk.openadsdk.cl.MY.IlO generatorModel() {
                                    com.bytedance.sdk.openadsdk.cl.MY.IlO ilO2 = new com.bytedance.sdk.openadsdk.cl.MY.IlO();
                                    ilO2.MY("start_activity");
                                    ilO2.tV("rewarded_video");
                                    return ilO2;
                                }
                            });
                        }
                    }
                }, true);
                if (zBc) {
                    return;
                }
                IlO.IlO(this.MY.vCE(), this.Cc, true);
            }
        }
    }

    private static boolean IlO(oeT oet) {
        if (oet == null) {
            return false;
        }
        int iVAh = oet.vAh();
        return (oet.oc() != 2 || iVAh == 5 || iVAh == 33 || iVAh == 6 || iVAh == 19 || iVAh == 12) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.model.IlO ilO = this.MY;
        if (ilO == null || ilO.vCE() == null) {
            return null;
        }
        return this.MY.vCE().tN();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        com.bytedance.sdk.openadsdk.core.model.IlO ilO = this.MY;
        if (ilO == null || ilO.vCE() == null || this.MY.vCE().tN() == null) {
            return null;
        }
        try {
            return this.MY.vCE().tN().get(str);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("TTRewardVideoAdImpl", th.getMessage());
            return null;
        }
    }

    private void IlO(final int i) {
        if (com.bytedance.sdk.openadsdk.multipro.MY.EO()) {
            mmj.EO(new com.bytedance.sdk.component.lEW.lEW("Reward_registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.component.reward.lEW.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.IlO IlO = com.bytedance.sdk.openadsdk.multipro.aidl.IlO.IlO();
                    if (i != 0 || lEW.this.tV == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.aidl.MY.tV tVVar = new com.bytedance.sdk.openadsdk.multipro.aidl.MY.tV(lEW.this.tV);
                    IListenerManager iListenerManagerAsInterface = com.bytedance.sdk.openadsdk.multipro.aidl.IlO.Bc.asInterface(IlO.IlO(0));
                    if (iListenerManagerAsInterface != null) {
                        try {
                            iListenerManagerAsInterface.registerRewardVideoListener(lEW.this.Bc, tVVar);
                        } catch (RemoteException e) {
                            com.bytedance.sdk.component.utils.oeT.EO("TTRewardVideoAdImpl", e.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.lEW) {
            return;
        }
        vSq.IlO(this.MY.vCE(), d);
        this.lEW = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.DmF) {
            return;
        }
        vSq.IlO(this.MY.vCE(), d, str, str2);
        this.DmF = true;
    }

    public static boolean IlO(com.bytedance.sdk.openadsdk.core.model.IlO ilO) {
        oeT oetVCE;
        if (ilO == null || (oetVCE = ilO.vCE()) == null || es.EO(oetVCE)) {
            return false;
        }
        if (oetVCE.WIv()) {
            return true;
        }
        try {
            String strIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("rviv_new_arch", (String) null);
            if (TextUtils.isEmpty(strIlO)) {
                return false;
            }
            JSONArray jSONArray = new JSONArray(strIlO);
            for (int i = 0; i < jSONArray.length(); i++) {
                if (oetVCE.vAh() == jSONArray.getInt(i)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
