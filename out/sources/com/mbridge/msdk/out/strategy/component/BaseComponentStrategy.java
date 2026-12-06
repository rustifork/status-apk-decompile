package com.mbridge.msdk.out.strategy.component;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.config.manager.a;
import com.mbridge.msdk.config.manager.callback.b;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbbid.common.b$$ExternalSyntheticLambda0;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.video.bt.module.orglistener.g;
import com.sun.jna.Callback;
import io.bidmachine.unified.UnifiedMediationParams;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public abstract class BaseComponentStrategy {
    protected static final long DEFAULT_TIMEOUT_MS = 3000;
    protected static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    protected static final String TAG = "BaseComponentStrategy";
    protected int adType;
    protected String bidToken;
    protected String extraData;
    protected b mComponentCallbackListener;
    protected NewInterstitialListener newInterstitialListener;
    protected String placementId;
    protected g rewardVideoListener;
    protected String unitId;
    protected String userId;
    protected boolean isReady = true;
    protected boolean isRewardPlusOpen = false;
    protected int isSilent = 0;
    protected Map<String, Object> developerSettingMap = new HashMap();
    protected volatile boolean isQuerying = false;
    protected volatile Looper triggerThreadLooper = null;

    /* JADX INFO: renamed from: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$1, reason: invalid class name */
    class AnonymousClass1 implements b {
        AnonymousClass1() {
        }

        /* JADX INFO: renamed from: lambda$onAdClose$1$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$1, reason: not valid java name */
        /* synthetic */ void m11429xfdc28320(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
            g gVar = BaseComponentStrategy.this.rewardVideoListener;
            if (gVar != null) {
                gVar.onAdClose(mBridgeIds, rewardInfo);
            }
        }

        /* JADX INFO: renamed from: lambda$onAdShow$0$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$1, reason: not valid java name */
        /* synthetic */ void m11430x60546702(MBridgeIds mBridgeIds) {
            g gVar = BaseComponentStrategy.this.rewardVideoListener;
            if (gVar != null) {
                gVar.onAdShow(mBridgeIds);
            }
        }

        /* JADX INFO: renamed from: lambda$onEndCardShow$5$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$1, reason: not valid java name */
        /* synthetic */ void m11431x214ab4f7(MBridgeIds mBridgeIds) {
            g gVar = BaseComponentStrategy.this.rewardVideoListener;
            if (gVar != null) {
                gVar.onEndcardShow(mBridgeIds);
            }
        }

        /* JADX INFO: renamed from: lambda$onLoadSuccess$8$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$1, reason: not valid java name */
        /* synthetic */ void m11432x9d9c83cf(MBridgeIds mBridgeIds) {
            g gVar = BaseComponentStrategy.this.rewardVideoListener;
            if (gVar != null) {
                gVar.onLoadSuccess(mBridgeIds);
            }
        }

        /* JADX INFO: renamed from: lambda$onShowFail$2$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$1, reason: not valid java name */
        /* synthetic */ void m11433x32c92b3f(MBridgeIds mBridgeIds, String str) {
            g gVar = BaseComponentStrategy.this.rewardVideoListener;
            if (gVar != null) {
                gVar.onShowFail(mBridgeIds, str);
            }
        }

        /* JADX INFO: renamed from: lambda$onVideoAdClicked$3$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$1, reason: not valid java name */
        /* synthetic */ void m11434xfd99df4e(MBridgeIds mBridgeIds) {
            g gVar = BaseComponentStrategy.this.rewardVideoListener;
            if (gVar != null) {
                gVar.onVideoAdClicked(mBridgeIds);
            }
        }

        /* JADX INFO: renamed from: lambda$onVideoComplete$4$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$1, reason: not valid java name */
        /* synthetic */ void m11435xe446eba2(MBridgeIds mBridgeIds) {
            g gVar = BaseComponentStrategy.this.rewardVideoListener;
            if (gVar != null) {
                gVar.onVideoComplete(mBridgeIds);
            }
        }

        /* JADX INFO: renamed from: lambda$onVideoLoadFail$6$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$1, reason: not valid java name */
        /* synthetic */ void m11436xbf2db0cf(MBridgeIds mBridgeIds, String str) {
            g gVar = BaseComponentStrategy.this.rewardVideoListener;
            if (gVar != null) {
                gVar.onVideoLoadFail(mBridgeIds, str);
            }
        }

        /* JADX INFO: renamed from: lambda$onVideoLoadSuccess$7$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$1, reason: not valid java name */
        /* synthetic */ void m11437x84e3f68b(MBridgeIds mBridgeIds) {
            g gVar = BaseComponentStrategy.this.rewardVideoListener;
            if (gVar != null) {
                gVar.onVideoLoadSuccess(mBridgeIds);
            }
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onAdClose(final MBridgeIds mBridgeIds, final RewardInfo rewardInfo) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11429xfdc28320(mBridgeIds, rewardInfo);
                }
            });
            BaseComponentStrategy.this.sendApiEndMetrics(mBridgeIds, "adClose", 0, "");
        }

        public void onAdCloseWithIVReward(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onAdShow(final MBridgeIds mBridgeIds) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11430x60546702(mBridgeIds);
                }
            });
            BaseComponentStrategy.this.sendApiEndMetrics(mBridgeIds, "showResult", 1, "");
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onEndCardShow(final MBridgeIds mBridgeIds) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$1$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11431x214ab4f7(mBridgeIds);
                }
            });
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onLoadSuccess(final MBridgeIds mBridgeIds) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$1$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11432x9d9c83cf(mBridgeIds);
                }
            });
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onShowFail(final MBridgeIds mBridgeIds, final String str) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$1$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11433x32c92b3f(mBridgeIds, str);
                }
            });
            BaseComponentStrategy.this.sendApiEndMetrics(mBridgeIds, "showResult", 2, str);
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onVideoAdClicked(final MBridgeIds mBridgeIds) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$1$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11434xfd99df4e(mBridgeIds);
                }
            });
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onVideoComplete(final MBridgeIds mBridgeIds) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$1$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11435xe446eba2(mBridgeIds);
                }
            });
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onVideoLoadFail(final MBridgeIds mBridgeIds, final String str) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11436xbf2db0cf(mBridgeIds, str);
                }
            });
            BaseComponentStrategy.this.sendApiEndMetrics(mBridgeIds, "loadEnd", 2, str);
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onVideoLoadSuccess(final MBridgeIds mBridgeIds) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$1$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11437x84e3f68b(mBridgeIds);
                }
            });
            BaseComponentStrategy.this.sendApiEndMetrics(mBridgeIds, "loadEnd", 1, "");
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$2, reason: invalid class name */
    class AnonymousClass2 implements b {
        AnonymousClass2() {
        }

        /* JADX INFO: renamed from: lambda$onAdClose$1$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$2, reason: not valid java name */
        /* synthetic */ void m11438xfdc28321(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
            NewInterstitialListener newInterstitialListener = BaseComponentStrategy.this.newInterstitialListener;
            if (newInterstitialListener != null) {
                newInterstitialListener.onAdClose(mBridgeIds, rewardInfo);
            }
        }

        /* JADX INFO: renamed from: lambda$onAdShow$0$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$2, reason: not valid java name */
        /* synthetic */ void m11439x60546703(MBridgeIds mBridgeIds) {
            NewInterstitialListener newInterstitialListener = BaseComponentStrategy.this.newInterstitialListener;
            if (newInterstitialListener != null) {
                newInterstitialListener.onAdShow(mBridgeIds);
            }
        }

        /* JADX INFO: renamed from: lambda$onEndCardShow$5$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$2, reason: not valid java name */
        /* synthetic */ void m11440x214ab4f8(MBridgeIds mBridgeIds) {
            NewInterstitialListener newInterstitialListener = BaseComponentStrategy.this.newInterstitialListener;
            if (newInterstitialListener != null) {
                newInterstitialListener.onEndcardShow(mBridgeIds);
            }
        }

        /* JADX INFO: renamed from: lambda$onLoadSuccess$8$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$2, reason: not valid java name */
        /* synthetic */ void m11441x9d9c83d0(MBridgeIds mBridgeIds) {
            NewInterstitialListener newInterstitialListener = BaseComponentStrategy.this.newInterstitialListener;
            if (newInterstitialListener != null) {
                newInterstitialListener.onLoadCampaignSuccess(mBridgeIds);
            }
        }

        /* JADX INFO: renamed from: lambda$onShowFail$2$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$2, reason: not valid java name */
        /* synthetic */ void m11442x32c92b40(MBridgeIds mBridgeIds, String str) {
            NewInterstitialListener newInterstitialListener = BaseComponentStrategy.this.newInterstitialListener;
            if (newInterstitialListener != null) {
                newInterstitialListener.onShowFail(mBridgeIds, str);
            }
        }

        /* JADX INFO: renamed from: lambda$onVideoAdClicked$3$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$2, reason: not valid java name */
        /* synthetic */ void m11443xfd99df4f(MBridgeIds mBridgeIds) {
            NewInterstitialListener newInterstitialListener = BaseComponentStrategy.this.newInterstitialListener;
            if (newInterstitialListener != null) {
                newInterstitialListener.onAdClicked(mBridgeIds);
            }
        }

        /* JADX INFO: renamed from: lambda$onVideoComplete$4$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$2, reason: not valid java name */
        /* synthetic */ void m11444xe446eba3(MBridgeIds mBridgeIds) {
            NewInterstitialListener newInterstitialListener = BaseComponentStrategy.this.newInterstitialListener;
            if (newInterstitialListener != null) {
                newInterstitialListener.onVideoComplete(mBridgeIds);
            }
        }

        /* JADX INFO: renamed from: lambda$onVideoLoadFail$6$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$2, reason: not valid java name */
        /* synthetic */ void m11445xbf2db0d0(MBridgeIds mBridgeIds, String str) {
            NewInterstitialListener newInterstitialListener = BaseComponentStrategy.this.newInterstitialListener;
            if (newInterstitialListener != null) {
                newInterstitialListener.onResourceLoadFail(mBridgeIds, str);
            }
        }

        /* JADX INFO: renamed from: lambda$onVideoLoadSuccess$7$com-mbridge-msdk-out-strategy-component-BaseComponentStrategy$2, reason: not valid java name */
        /* synthetic */ void m11446x84e3f68c(MBridgeIds mBridgeIds) {
            NewInterstitialListener newInterstitialListener = BaseComponentStrategy.this.newInterstitialListener;
            if (newInterstitialListener != null) {
                newInterstitialListener.onResourceLoadSuccess(mBridgeIds);
            }
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onAdClose(final MBridgeIds mBridgeIds, final RewardInfo rewardInfo) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$2$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11438xfdc28321(mBridgeIds, rewardInfo);
                }
            });
            BaseComponentStrategy.this.sendApiEndMetrics(mBridgeIds, "adClose", 0, "");
        }

        public void onAdCloseWithIVReward(MBridgeIds mBridgeIds, RewardInfo rewardInfo) {
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onAdShow(final MBridgeIds mBridgeIds) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$2$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11439x60546703(mBridgeIds);
                }
            });
            BaseComponentStrategy.this.sendApiEndMetrics(mBridgeIds, "showResult", 1, "");
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onEndCardShow(final MBridgeIds mBridgeIds) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11440x214ab4f8(mBridgeIds);
                }
            });
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onLoadSuccess(final MBridgeIds mBridgeIds) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$2$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11441x9d9c83d0(mBridgeIds);
                }
            });
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onShowFail(final MBridgeIds mBridgeIds, final String str) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$2$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11442x32c92b40(mBridgeIds, str);
                }
            });
            BaseComponentStrategy.this.sendApiEndMetrics(mBridgeIds, "showResult", 2, str);
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onVideoAdClicked(final MBridgeIds mBridgeIds) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11443xfd99df4f(mBridgeIds);
                }
            });
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onVideoComplete(final MBridgeIds mBridgeIds) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$2$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11444xe446eba3(mBridgeIds);
                }
            });
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onVideoLoadFail(final MBridgeIds mBridgeIds, final String str) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$2$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11445xbf2db0d0(mBridgeIds, str);
                }
            });
            BaseComponentStrategy.this.sendApiEndMetrics(mBridgeIds, "loadEnd", 2, str);
        }

        @Override // com.mbridge.msdk.config.manager.callback.b
        public void onVideoLoadSuccess(final MBridgeIds mBridgeIds) {
            BaseComponentStrategy.this.threadConsistentCallback(new Runnable() { // from class: com.mbridge.msdk.out.strategy.component.BaseComponentStrategy$2$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m11446x84e3f68c(mBridgeIds);
                }
            });
            BaseComponentStrategy.this.sendApiEndMetrics(mBridgeIds, "loadEnd", 1, "");
        }
    }

    public BaseComponentStrategy(String str, String str2, int i) {
        this.placementId = str;
        this.unitId = str2;
        this.adType = i;
        String str3 = i == 94 ? "rv_init" : i == 287 ? "iv_init" : "";
        if (!TextUtils.isEmpty(str3)) {
            sendApiCallEvent(c.a(), str3, null);
        }
        recordTriggerThread();
    }

    private b createInterstitialVideoListener() {
        return new AnonymousClass2();
    }

    private b createRewardVideoListener() {
        return new AnonymousClass1();
    }

    private void sendApiStartMetrics(String str, String str2, Map<String, Object> map) {
        try {
            if (!str2.equals("c1") && !str2.equals("c2") && !str2.equals("c3")) {
                return;
            }
            HashMap map2 = new HashMap();
            map2.put(SDKConstants.PARAM_CONTEXT_CONTEXT_ID, str);
            HashMap map3 = new HashMap(map);
            map3.remove("sdk_context");
            map2.put("value", map3);
            com.mbridge.msdk.config.component.common.metrics.b.a(str2.equals("c1") ? "m_pipe_load_start" : str2.equals("c2") ? "m_pipe_show_start" : "m_pipe_isready_start", map2);
        } catch (Throwable th) {
            q0.b(TAG, th.getMessage());
        }
    }

    private void sendReadyEndMetrics(String str, Object obj, long j) {
        try {
            HashMap map = new HashMap();
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            map.put(SDKConstants.PARAM_CONTEXT_CONTEXT_ID, str);
            map.put("result", Integer.valueOf(obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false ? 1 : 2));
            map.put(TypedValues.TransitionType.S_DURATION, Long.valueOf(j));
            HashMap map2 = new HashMap();
            map2.put("placement_id", this.placementId);
            map2.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.unitId);
            map2.put("ad_type", Integer.valueOf(this.adType));
            map.put("value", map2);
            com.mbridge.msdk.config.component.common.metrics.b.a("m_pipe_isready_end", map);
        } catch (Throwable th) {
            q0.b(TAG, th.getMessage());
        }
    }

    public void clearBitmapCache() {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a();
    }

    public void clearVideoCache() {
        o0.b();
        sendApiCallEvent(c.a(), "c20", null);
    }

    public String getCreativeIdWithUnitId() {
        sendApiCallEvent(c.a(), "c18", null);
        if (a.c().b().b(UnifiedMediationParams.KEY_CREATIVE_ID) == null) {
            return "";
        }
        Object objB = a.c().b().b(UnifiedMediationParams.KEY_CREATIVE_ID);
        if (!(objB instanceof Map)) {
            return "";
        }
        Object obj = ((Map) objB).get(this.unitId);
        return obj instanceof String ? (String) obj : "";
    }

    public String getRequestId() {
        sendApiCallEvent(c.a(), "c17", null);
        if (a.c().b().b("requestId") == null) {
            return "";
        }
        Object objB = a.c().b().b("requestId");
        return objB instanceof String ? (String) objB : "";
    }

    protected synchronized boolean isReadyWithSyncWait(boolean z) {
        if (this.isQuerying) {
            return false;
        }
        try {
            try {
                this.isQuerying = true;
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.mbridge.msdk.config.component.common.util.a aVar = new com.mbridge.msdk.config.component.common.util.a();
                b$$ExternalSyntheticLambda0 b__externalsyntheticlambda0 = new b$$ExternalSyntheticLambda0(aVar);
                HashMap map = new HashMap();
                map.put(Callback.METHOD_NAME, b__externalsyntheticlambda0);
                HashMap map2 = new HashMap();
                map2.put("bid_token", TextUtils.isEmpty(this.bidToken) ? "" : this.bidToken);
                map2.put("is_hb", Integer.valueOf(z ? 1 : 0));
                map2.put("sdk_context", map);
                String strA = c.a();
                sendApiCallEvent(strA, "c3", map2);
                Map map3 = (Map) aVar.a(a.p);
                this.isQuerying = false;
                if (map3 != null) {
                    Object obj = map3.get("ready_state");
                    sendReadyEndMetrics(strA, obj, System.currentTimeMillis() - jCurrentTimeMillis);
                    if (obj instanceof Boolean) {
                        return ((Boolean) obj).booleanValue();
                    }
                }
                return false;
            } catch (Exception e) {
                q0.b(TAG, "isReadyWithSyncWait error: " + e.getMessage(), e);
                return false;
            }
        } catch (InterruptedException e2) {
            q0.b(TAG, "isReadyWithSyncWait interrupted: " + e2.getMessage(), e2);
            return false;
        }
    }

    public void playVideoMute(int i) {
        this.isSilent = i;
        this.developerSettingMap.put("mute_state", Integer.valueOf(i));
        sendApiCallEvent(c.a(), "c13", null);
    }

    protected void recordTriggerThread() {
        this.triggerThreadLooper = Looper.myLooper();
    }

    protected void sendApiCallEvent(String str, String str2, Map<String, Object> map) {
        try {
            Map<String, Object> map2 = new HashMap<>();
            map2.put("placement_id", this.placementId);
            map2.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.unitId);
            map2.put("ad_type", Integer.valueOf(this.adType));
            map2.putAll(this.developerSettingMap);
            if (map != null && !map.isEmpty()) {
                map2.putAll(map);
            }
            if (!map2.containsKey("sdk_context")) {
                HashMap map3 = new HashMap();
                map3.put(Callback.METHOD_NAME, this.mComponentCallbackListener);
                map2.put("sdk_context", map3);
            }
            a.c().a(str, str2, map2);
            sendApiStartMetrics(str, str2, map2);
        } catch (Exception e) {
            q0.b(TAG, "sendComponentEvent error: " + e.getMessage(), e);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        try {
            HashMap map = new HashMap();
            map.put("title", str);
            map.put("content", str2);
            map.put("confirm", str3);
            map.put("cancel", str4);
            this.developerSettingMap.put("dialog_config", map);
            sendApiCallEvent(c.a(), "c14", map);
        } catch (Exception e) {
            q0.b(TAG, "BaseComponentStrategy setAlertDialogText error: " + e.getMessage(), e);
        }
    }

    public void setExtraInfo(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        HashMap map = new HashMap();
        map.put("extra_info", jSONObject);
        this.developerSettingMap.put("extra_info", jSONObject);
        sendApiCallEvent(c.a(), "c16", map);
    }

    public void setIVRewardEnable(int i, int i2) {
        int i3 = i == com.mbridge.msdk.foundation.same.a.H ? 2 : i;
        if (i == com.mbridge.msdk.foundation.same.a.I) {
            i3 = 4;
        }
        HashMap map = new HashMap();
        map.put("ivReward_type", Integer.valueOf(i3));
        map.put("ivReward_value", Integer.valueOf(i2));
        this.developerSettingMap.put("iv_reward", map);
        sendApiCallEvent(c.a(), "c19", map);
    }

    public void setInterstitialVideoListener(NewInterstitialListener newInterstitialListener) {
        this.newInterstitialListener = newInterstitialListener;
        this.mComponentCallbackListener = createInterstitialVideoListener();
    }

    public void setRewardPlus(boolean z) {
        this.isRewardPlusOpen = z;
        this.developerSettingMap.put("reward_plus_open", Boolean.valueOf(z));
        HashMap map = new HashMap();
        map.put("reward_plus_open", Boolean.valueOf(z));
        sendApiCallEvent(c.a(), "c15", map);
    }

    @Deprecated
    public void setRewardVideoListener(NewInterstitialListener newInterstitialListener) {
        this.newInterstitialListener = newInterstitialListener;
        this.mComponentCallbackListener = createInterstitialVideoListener();
    }

    protected void threadConsistentCallback(Runnable runnable) {
        if (this.triggerThreadLooper == Looper.getMainLooper()) {
            MAIN_HANDLER.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void sendApiEndMetrics(MBridgeIds mBridgeIds, String str, int i, String str2) {
        byte b;
        try {
            int iHashCode = str.hashCode();
            if (iHashCode != -1178337387) {
                if (iHashCode != 336615957) {
                    b = (iHashCode == 740662650 && str.equals("showResult")) ? (byte) 1 : (byte) -1;
                } else if (str.equals("loadEnd")) {
                    b = 0;
                }
            } else if (str.equals("adClose")) {
                b = 2;
            }
            String str3 = "";
            String str4 = b != 0 ? b != 1 ? b != 2 ? "" : "m_pipe_show_close" : "m_pipe_show_result" : "m_pipe_load_end";
            if (TextUtils.isEmpty(str4)) {
                return;
            }
            HashMap map = new HashMap();
            String contextId = mBridgeIds != null ? mBridgeIds.getContextId() : "";
            if (!TextUtils.isEmpty(contextId)) {
                str3 = contextId;
            }
            map.put(SDKConstants.PARAM_CONTEXT_CONTEXT_ID, str3);
            map.put("result", Integer.valueOf(i));
            if (!TextUtils.isEmpty(str2)) {
                map.put("reason", str2);
            }
            HashMap map2 = new HashMap();
            map2.put("placement_id", this.placementId);
            map2.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.unitId);
            map2.put("ad_type", Integer.valueOf(this.adType));
            map.put("value", map2);
            com.mbridge.msdk.config.component.common.metrics.b.a(str4, map);
        } catch (Throwable th) {
            q0.b(TAG, th.getMessage());
        }
    }

    public void setRewardVideoListener(g gVar) {
        this.rewardVideoListener = gVar;
        this.mComponentCallbackListener = createRewardVideoListener();
    }

    public void setIVRewardEnable(int i, double d) {
        int i2 = i == com.mbridge.msdk.foundation.same.a.H ? 1 : i;
        if (i == com.mbridge.msdk.foundation.same.a.I) {
            i2 = 3;
        }
        HashMap map = new HashMap();
        map.put("ivReward_type", Integer.valueOf(i2));
        map.put("ivReward_value", Double.valueOf(d));
        this.developerSettingMap.put("iv_reward", map);
        sendApiCallEvent(c.a(), "c19", map);
    }
}
