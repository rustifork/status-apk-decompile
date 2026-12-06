package com.unity3d.ads.core.domain;

import android.content.Context;
import android.util.Base64;
import com.google.protobuf.ByteString;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AdPlayerScope;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.CoroutineOpportunity;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.WebViewConfiguration;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.CacheWebViewAssets;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.adload.WebViewLessLoadStrategy;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.extensions.ErrorExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.properties.SdkProperties;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.AllowedPiiOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.OperativeEventErrorDataKt;
import gatewayprotocol.v1.OperativeEventRequestOuterClass;
import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlin.time.TimeSource;
import kotlin.time.TimedValue;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJN\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/H\u0096B¢\u0006\u0002\u00101J&\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020+2\u0006\u00107\u001a\u000208H\u0082@¢\u0006\u0002\u00109J0\u0010:\u001a\u0002032\u0006\u0010;\u001a\u00020<2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010=\u001a\u0004\u0018\u00010>H\u0082@¢\u0006\u0002\u0010?R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidHandleGatewayAdResponse;", "Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;", "adRepository", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "getWebViewContainerUseCase", "Lcom/unity3d/ads/core/domain/AndroidGetWebViewContainerUseCase;", "getWebViewBridge", "Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "getHandleInvocationsFromAdViewer", "Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;", "campaignRepository", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "getOperativeEventApi", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "getLatestWebViewConfiguration", "Lcom/unity3d/ads/core/domain/GetLatestWebViewConfiguration;", "adPlayerScope", "Lcom/unity3d/ads/adplayer/AdPlayerScope;", "getAdPlayer", "Lcom/unity3d/ads/core/domain/GetAdPlayer;", "cacheWebViewAssets", "Lcom/unity3d/ads/core/domain/CacheWebViewAssets;", "webViewLessLoadStrategy", "Lcom/unity3d/ads/core/domain/adload/WebViewLessLoadStrategy;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "<init>", "(Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/AndroidGetWebViewContainerUseCase;Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;Lcom/unity3d/ads/core/data/repository/CampaignRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;Lcom/unity3d/ads/core/domain/GetLatestWebViewConfiguration;Lcom/unity3d/ads/adplayer/AdPlayerScope;Lcom/unity3d/ads/core/domain/GetAdPlayer;Lcom/unity3d/ads/core/domain/CacheWebViewAssets;Lcom/unity3d/ads/core/domain/adload/WebViewLessLoadStrategy;Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "invoke", "Lcom/unity3d/ads/core/data/model/LoadResult;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Lcom/unity3d/ads/UnityAdsLoadOptions;", "opportunityId", "Lcom/google/protobuf/ByteString;", "response", "Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;", "context", "Landroid/content/Context;", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "", "adType", "Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticAdType;", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "", "forceWebViewLoad", "(Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/google/protobuf/ByteString;Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;Landroid/content/Context;Ljava/lang/String;Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticAdType;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadUrl", "", "adObject", "Lcom/unity3d/ads/core/data/model/AdObject;", "webViewUrl", "webviewContainer", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Lcom/unity3d/ads/adplayer/WebViewContainer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanup", "t", "", "adPlayer", "Lcom/unity3d/ads/adplayer/AdPlayer;", "(Ljava/lang/Throwable;Lcom/google/protobuf/ByteString;Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;Lcom/unity3d/ads/adplayer/AdPlayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidHandleGatewayAdResponse implements HandleGatewayAdResponse {
    private final AdPlayerScope adPlayerScope;
    private final AdRepository adRepository;
    private final CacheWebViewAssets cacheWebViewAssets;
    private final CampaignRepository campaignRepository;
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetAdPlayer getAdPlayer;
    private final HandleInvocationsFromAdViewer getHandleInvocationsFromAdViewer;
    private final GetLatestWebViewConfiguration getLatestWebViewConfiguration;
    private final GetOperativeEventApi getOperativeEventApi;
    private final GetWebViewBridgeUseCase getWebViewBridge;
    private final AndroidGetWebViewContainerUseCase getWebViewContainerUseCase;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final WebViewLessLoadStrategy webViewLessLoadStrategy;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$cleanup$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", f = "AndroidHandleGatewayAdResponse.kt", i = {0}, l = {301, 307}, m = "cleanup", n = {"adPlayer"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHandleGatewayAdResponse.this.cleanup(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", f = "AndroidHandleGatewayAdResponse.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 8}, l = {103, 131, 145, 178, 194, 232, 233, 238, 268}, m = "invoke", n = {HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "opportunityId", "response", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "adType", "adPlayer", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "forceWebViewLoad", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "opportunityId", "response", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "adType", "adPlayer", "webviewConfiguration", "adScope", "tmpAdObject", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "forceWebViewLoad", "mark$iv$iv", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "opportunityId", "response", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "adType", "adPlayer", "webviewConfiguration", "adScope", "tmpAdObject", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "forceWebViewLoad", "diskWarmSuccess", "opportunityId", "response", "adPlayer", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "opportunityId", "response", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "adType", "adPlayer", "webviewConfiguration", "adScope", "tmpAdObject", "webViewUrl", "base64ImpressionConfiguration", "forceWebViewLoad", "diskWarmSuccess", "mark$iv$iv", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "opportunityId", "response", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "adPlayer", "webviewConfiguration", "adScope", "adObject", "diskWarmSuccess", "loadAdViewerStartedTime", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "opportunityId", "response", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "adPlayer", "webviewConfiguration", "adScope", "adObject", "diskWarmSuccess", "loadAdViewerStartedTime", "opportunityId", "response", "adPlayer", "loadEvent", "t"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "Z$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class C59421 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C59421(Continuation<? super C59421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHandleGatewayAdResponse.this.invoke(null, null, null, null, null, null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$loadUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", f = "AndroidHandleGatewayAdResponse.kt", i = {0, 0}, l = {277}, m = "loadUrl", n = {"adObject", "mark$iv$iv"}, s = {"L$0", "J$0"})
    static final class C59431 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C59431(Continuation<? super C59431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidHandleGatewayAdResponse.this.loadUrl(null, null, null, this);
        }
    }

    public AndroidHandleGatewayAdResponse(AdRepository adRepository, AndroidGetWebViewContainerUseCase getWebViewContainerUseCase, GetWebViewBridgeUseCase getWebViewBridge, DeviceInfoRepository deviceInfoRepository, HandleInvocationsFromAdViewer getHandleInvocationsFromAdViewer, CampaignRepository campaignRepository, SendDiagnosticEvent sendDiagnosticEvent, GetOperativeEventApi getOperativeEventApi, GetLatestWebViewConfiguration getLatestWebViewConfiguration, AdPlayerScope adPlayerScope, GetAdPlayer getAdPlayer, CacheWebViewAssets cacheWebViewAssets, WebViewLessLoadStrategy webViewLessLoadStrategy, SessionRepository sessionRepository) {
        Intrinsics.checkNotNullParameter(adRepository, "adRepository");
        Intrinsics.checkNotNullParameter(getWebViewContainerUseCase, "getWebViewContainerUseCase");
        Intrinsics.checkNotNullParameter(getWebViewBridge, "getWebViewBridge");
        Intrinsics.checkNotNullParameter(deviceInfoRepository, "deviceInfoRepository");
        Intrinsics.checkNotNullParameter(getHandleInvocationsFromAdViewer, "getHandleInvocationsFromAdViewer");
        Intrinsics.checkNotNullParameter(campaignRepository, "campaignRepository");
        Intrinsics.checkNotNullParameter(sendDiagnosticEvent, "sendDiagnosticEvent");
        Intrinsics.checkNotNullParameter(getOperativeEventApi, "getOperativeEventApi");
        Intrinsics.checkNotNullParameter(getLatestWebViewConfiguration, "getLatestWebViewConfiguration");
        Intrinsics.checkNotNullParameter(adPlayerScope, "adPlayerScope");
        Intrinsics.checkNotNullParameter(getAdPlayer, "getAdPlayer");
        Intrinsics.checkNotNullParameter(cacheWebViewAssets, "cacheWebViewAssets");
        Intrinsics.checkNotNullParameter(webViewLessLoadStrategy, "webViewLessLoadStrategy");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        this.adRepository = adRepository;
        this.getWebViewContainerUseCase = getWebViewContainerUseCase;
        this.getWebViewBridge = getWebViewBridge;
        this.deviceInfoRepository = deviceInfoRepository;
        this.getHandleInvocationsFromAdViewer = getHandleInvocationsFromAdViewer;
        this.campaignRepository = campaignRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getOperativeEventApi = getOperativeEventApi;
        this.getLatestWebViewConfiguration = getLatestWebViewConfiguration;
        this.adPlayerScope = adPlayerScope;
        this.getAdPlayer = getAdPlayer;
        this.cacheWebViewAssets = cacheWebViewAssets;
        this.webViewLessLoadStrategy = webViewLessLoadStrategy;
        this.sessionRepository = sessionRepository;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00c0: MOVE (r4 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:25:0x00c0 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00c1: MOVE (r8 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:25:0x00c0 */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0409 A[Catch: CancellationException -> 0x0404, TryCatch #40 {CancellationException -> 0x0404, blocks: (B:117:0x03f9, B:122:0x0409, B:124:0x040d, B:126:0x0412, B:129:0x043e, B:125:0x0410), top: B:399:0x03f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x043e A[Catch: CancellationException -> 0x0404, TRY_LEAVE, TryCatch #40 {CancellationException -> 0x0404, blocks: (B:117:0x03f9, B:122:0x0409, B:124:0x040d, B:126:0x0412, B:129:0x043e, B:125:0x0410), top: B:399:0x03f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x04b1 A[Catch: CancellationException -> 0x04c7, TRY_ENTER, TRY_LEAVE, TryCatch #37 {CancellationException -> 0x04c7, blocks: (B:141:0x04b1, B:151:0x04ec), top: B:395:0x04af }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04ce A[Catch: CancellationException -> 0x0993, TRY_ENTER, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x0993, blocks: (B:139:0x04a5, B:146:0x04ce, B:153:0x04f5, B:156:0x0512), top: B:337:0x04a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0688 A[Catch: CancellationException -> 0x095a, TRY_ENTER, TryCatch #6 {CancellationException -> 0x095a, blocks: (B:215:0x0657, B:222:0x068a, B:221:0x0688), top: B:335:0x0657 }] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x082b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0840 A[Catch: CancellationException -> 0x094f, TRY_LEAVE, TryCatch #31 {CancellationException -> 0x094f, blocks: (B:249:0x083c, B:251:0x0840), top: B:383:0x083c }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x08dd  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x09ef  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x09f6  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0357 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0774 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x03f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0681 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:406:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:408:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:410:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02e4 A[Catch: CancellationException -> 0x01e5, TRY_ENTER, TryCatch #22 {CancellationException -> 0x01e5, blocks: (B:49:0x01d6, B:82:0x02e4, B:84:0x02ec), top: B:366:0x01d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0310 A[Catch: CancellationException -> 0x099e, TRY_ENTER, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x099e, blocks: (B:80:0x02d1, B:91:0x0347, B:87:0x0310), top: B:329:0x02d1 }] */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v14 */
    /* JADX WARN: Type inference failed for: r18v15 */
    /* JADX WARN: Type inference failed for: r18v17 */
    /* JADX WARN: Type inference failed for: r18v31 */
    /* JADX WARN: Type inference failed for: r18v32 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r38v1 */
    /* JADX WARN: Type inference failed for: r5v34, types: [T, com.unity3d.ads.adplayer.AdPlayer] */
    @Override // com.unity3d.ads.core.domain.HandleGatewayAdResponse
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(UnityAdsLoadOptions unityAdsLoadOptions, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, Context context, String str, DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, boolean z, boolean z2, Continuation<? super LoadResult> continuation) throws Throwable {
        C59421 c59421;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        ByteString byteString2;
        ByteString byteString3;
        C59421 c594212;
        AdResponseOuterClass.AdResponse adResponse2;
        NonCancellable nonCancellable;
        AnonymousClass5 anonymousClass5;
        CancellationException cancellationException;
        Throwable cause;
        ByteString byteString4;
        AdResponseOuterClass.AdResponse adResponse3;
        boolean z3;
        Object objInvoke;
        UnityAdsLoadOptions unityAdsLoadOptions2;
        Ref.ObjectRef objectRef3;
        ByteString byteString5;
        AdResponseOuterClass.AdResponse adResponse4;
        String str2;
        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType2;
        boolean z4;
        String errorText;
        ErrorOuterClass.PublicErrorCode errorCode;
        WebViewConfiguration webViewConfiguration;
        CoroutineScope coroutineScope;
        String str3;
        UnityAdsLoadOptions unityAdsLoadOptions3;
        boolean z5;
        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType3;
        AdObject adObject;
        AdObject adObject2;
        String str4;
        Object obj;
        long jM16506markNowz9LOYto;
        boolean z6;
        Object objWarmFromDisk;
        boolean z7;
        WebViewConfiguration webViewConfiguration2;
        Ref.ObjectRef objectRef4;
        long j;
        CoroutineScope coroutineScope2;
        AdObject adObject3;
        String str5;
        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType4;
        AdObject adObject4;
        TimedValue timedValue;
        boolean z8;
        boolean zBooleanValue;
        boolean z9;
        AdObject adObject5;
        AdResponseOuterClass.AdResponse adResponse5;
        String str6;
        ?? r2;
        Ref.ObjectRef objectRef5;
        WebViewConfiguration webViewConfiguration3;
        boolean z10;
        CoroutineScope coroutineScope3;
        UnityAdsLoadOptions unityAdsLoadOptions4;
        AdObject adObject6;
        boolean z11;
        WebViewConfiguration webViewConfiguration4;
        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType5;
        String str7;
        int i;
        ByteString byteString6;
        Ref.ObjectRef objectRef6;
        boolean z12;
        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType;
        Ref.ObjectRef objectRef7;
        ByteString byteString7;
        Ref.ObjectRef objectRef8;
        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType6;
        String str8;
        String strEncodeToString;
        long jM16506markNowz9LOYto2;
        AdObject adObject7;
        String str9;
        UnityAdsLoadOptions unityAdsLoadOptions5;
        ?? r22;
        String str10;
        AdObject adObject8;
        WebViewConfiguration webViewConfiguration5;
        CoroutineScope coroutineScope4;
        long j2;
        ?? r18;
        Object objInvoke2;
        int i2;
        ByteString byteString8;
        String str11;
        AdResponseOuterClass.AdResponse adResponse6;
        WebViewConfiguration webViewConfiguration6;
        Ref.ObjectRef objectRef9;
        ?? r23;
        Object objM15024constructorimpl;
        AdObject adObject9;
        String str12;
        WebViewConfiguration webViewConfiguration7;
        int i3;
        ?? r24;
        UnityAdsLoadOptions unityAdsLoadOptions6;
        boolean z13;
        Object value;
        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType2;
        Object obj2;
        CoroutineScope coroutineScope5;
        long j3;
        AdObject adObject10;
        LoadEvent loadEvent;
        WebViewConfiguration webViewConfiguration8;
        int i4;
        long j4;
        Object objLoadUrl;
        WebViewConfiguration webViewConfiguration9;
        UnityAdsLoadOptions unityAdsLoadOptions7;
        AdObject adObject11;
        Object objSingle;
        WebViewConfiguration webViewConfiguration10;
        UnityAdsLoadOptions unityAdsLoadOptions8;
        JSONObject data;
        LoadEvent loadEvent2;
        ByteString byteString9;
        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = this;
        if (continuation instanceof C59421) {
            c59421 = (C59421) continuation;
            if ((c59421.label & Integer.MIN_VALUE) != 0) {
                c59421.label -= Integer.MIN_VALUE;
            } else {
                c59421 = androidHandleGatewayAdResponse.new C59421(continuation);
            }
        }
        C59421 c594213 = c59421;
        Object obj3 = c594213.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
        } catch (CancellationException e) {
            e = e;
            objectRef2 = objectRef;
            byteString3 = byteString2;
            c594212 = c594213;
        }
        switch (c594213.label) {
            case 0:
                ResultKt.throwOnFailure(obj3);
                Ref.ObjectRef objectRef10 = new Ref.ObjectRef();
                try {
                    try {
                    } catch (CancellationException e2) {
                        e = e2;
                        byteString3 = byteString;
                        c594212 = c594213;
                        objectRef2 = objectRef10;
                        adResponse2 = adResponse;
                    }
                } catch (CancellationException e3) {
                    e = e3;
                    byteString4 = byteString;
                }
                if (adResponse.hasError()) {
                    ErrorOuterClass.PublicErrorCode errorCode2 = adResponse.getError().getErrorCode();
                    Intrinsics.checkNotNullExpressionValue(errorCode2, "getErrorCode(...)");
                    ErrorOuterClass.Error error = adResponse.getError();
                    if (error == null || (errorCode = error.getErrorCode()) == null || (errorText = UnityAdsErrorKt.getLoadErrorMsg(errorCode)) == null) {
                        errorText = adResponse.getError().getErrorText();
                    }
                    String str13 = errorText;
                    String errorText2 = adResponse.getError().getErrorText();
                    ErrorOuterClass.Error error2 = adResponse.getError();
                    Intrinsics.checkNotNullExpressionValue(error2, "getError(...)");
                    return new LoadResult.Failure(errorCode2, str13, null, "gateway", errorText2, ErrorExtensionsKt.getErrorTokenOrNull(error2), 4, null);
                }
                if (adResponse.getAdData().isEmpty()) {
                    return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NO_FILL, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_NO_FILL, null, "no_fill", null, null, 52, null);
                }
                GetLatestWebViewConfiguration getLatestWebViewConfiguration = androidHandleGatewayAdResponse.getLatestWebViewConfiguration;
                String entryPoint = adResponse.getWebviewConfiguration().getEntryPoint();
                Integer numBoxInt = Boxing.boxInt(adResponse.getWebviewConfiguration().getVersion());
                List<String> additionalFilesList = adResponse.getWebviewConfiguration().getAdditionalFilesList();
                String type = adResponse.getWebviewConfiguration().getType();
                c594213.L$0 = unityAdsLoadOptions;
                byteString4 = byteString;
                try {
                    c594213.L$1 = byteString4;
                    adResponse3 = adResponse;
                    try {
                        c594213.L$2 = adResponse3;
                        c594213.L$3 = str;
                        c594213.L$4 = diagnosticAdType;
                        c594213.L$5 = objectRef10;
                        c594213.Z$0 = z;
                        z3 = z2;
                        c594213.Z$1 = z3;
                        c594213.label = 1;
                        objInvoke = getLatestWebViewConfiguration.invoke(entryPoint, numBoxInt, additionalFilesList, type, c594213);
                    } catch (CancellationException e4) {
                        e = e4;
                        c594212 = c594213;
                        objectRef2 = objectRef10;
                        byteString3 = byteString4;
                        adResponse2 = adResponse3;
                    }
                } catch (CancellationException e5) {
                    e = e5;
                    adResponse3 = adResponse;
                }
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                unityAdsLoadOptions2 = unityAdsLoadOptions;
                objectRef3 = objectRef10;
                byteString5 = byteString4;
                adResponse4 = adResponse3;
                str2 = str;
                diagnosticAdType2 = diagnosticAdType;
                z4 = z;
                try {
                    webViewConfiguration = (WebViewConfiguration) objInvoke;
                    CoroutineScope coroutineScopePlus = CoroutineScopeKt.plus(androidHandleGatewayAdResponse.adPlayerScope, new CoroutineOpportunity(byteString5));
                    if (!z3) {
                        AdObject ad = androidHandleGatewayAdResponse.adRepository.getAd(byteString5);
                        if (ad == null) {
                            return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "webviewless_ad_not_found", null, null, 52, null);
                        }
                        adObject = ad;
                        coroutineScope = coroutineScopePlus;
                        str3 = str2;
                        unityAdsLoadOptions3 = unityAdsLoadOptions2;
                        z5 = z4;
                        diagnosticAdType3 = diagnosticAdType2;
                    } else {
                        ByteString trackingToken = adResponse4.getTrackingToken();
                        Intrinsics.checkNotNullExpressionValue(trackingToken, "getTrackingToken(...)");
                        ByteString byteString10 = byteString5;
                        try {
                            AdObject adObject12 = new AdObject(coroutineScopePlus, byteString10, str2, trackingToken, false, null, null, null, unityAdsLoadOptions2, z4, diagnosticAdType2, null, null, null, null, null, null, 129264, null);
                            coroutineScope = coroutineScopePlus;
                            str3 = str2;
                            unityAdsLoadOptions3 = unityAdsLoadOptions2;
                            z5 = z4;
                            diagnosticAdType3 = diagnosticAdType2;
                            adObject = adObject12;
                        } catch (CancellationException e6) {
                            e = e6;
                            c594212 = c594213;
                            byteString5 = byteString10;
                            objectRef2 = objectRef3;
                            adResponse2 = adResponse4;
                            byteString3 = byteString5;
                        }
                    }
                } catch (CancellationException e7) {
                    e = e7;
                    c594212 = c594213;
                }
                if (!androidHandleGatewayAdResponse.sessionRepository.getNativeConfiguration().getFeatureFlags().getUseOptimisticWebviewCache()) {
                    try {
                        SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED, (Double) null, (Map) null, (Map) null, adObject, (Integer) null, (ByteString) null, 110, (Object) null);
                        adObject2 = adObject;
                        str4 = "?platform=android&mode=ad-viewer&webviewType=";
                        try {
                            jM16506markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m16506markNowz9LOYto();
                            CacheWebViewAssets cacheWebViewAssets = androidHandleGatewayAdResponse.cacheWebViewAssets;
                            c594213.L$0 = unityAdsLoadOptions3;
                            c594213.L$1 = byteString5;
                            c594213.L$2 = adResponse4;
                            c594213.L$3 = str3;
                            c594213.L$4 = diagnosticAdType3;
                            c594213.L$5 = objectRef3;
                            c594213.L$6 = webViewConfiguration;
                            c594213.L$7 = coroutineScope;
                            c594213.L$8 = adObject2;
                            c594213.Z$0 = z5;
                            c594213.Z$1 = z3;
                            c594213.J$0 = jM16506markNowz9LOYto;
                            z6 = z3;
                            c594213.label = 2;
                            objWarmFromDisk = cacheWebViewAssets.warmFromDisk(webViewConfiguration, c594213);
                            obj = coroutine_suspended;
                        } catch (CancellationException e8) {
                            e = e8;
                            obj = coroutine_suspended;
                            objectRef2 = objectRef3;
                            c594212 = c594213;
                            coroutine_suspended = obj;
                            adResponse2 = adResponse4;
                            byteString3 = byteString5;
                            nonCancellable = NonCancellable.INSTANCE;
                            anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e, byteString3, adResponse2, objectRef2, null);
                            c594212.L$0 = e;
                            c594212.L$1 = null;
                            c594212.L$2 = null;
                            c594212.L$3 = null;
                            c594212.L$4 = null;
                            c594212.L$5 = null;
                            c594212.L$6 = null;
                            c594212.L$7 = null;
                            c594212.L$8 = null;
                            c594212.L$9 = null;
                            c594212.L$10 = null;
                            c594212.label = 9;
                            if (BuildersKt.withContext(nonCancellable, anonymousClass5, c594212) == coroutine_suspended) {
                            }
                        }
                    } catch (CancellationException e9) {
                        e = e9;
                        objectRef2 = objectRef3;
                        c594212 = c594213;
                        adResponse2 = adResponse4;
                        byteString3 = byteString5;
                    }
                    if (objWarmFromDisk != obj) {
                        z7 = z6;
                        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType7 = diagnosticAdType3;
                        webViewConfiguration2 = webViewConfiguration;
                        objectRef4 = objectRef3;
                        j = jM16506markNowz9LOYto;
                        coroutineScope2 = coroutineScope;
                        adObject3 = adObject2;
                        str5 = str3;
                        diagnosticAdType4 = diagnosticAdType7;
                        try {
                            objectRef7 = objectRef4;
                            try {
                                CoroutineScope coroutineScope6 = coroutineScope2;
                                timedValue = new TimedValue(Boxing.boxBoolean(((Boolean) objWarmFromDisk).booleanValue()), TimeSource.Monotonic.ValueTimeMark.m16511elapsedNowUwyO8pc(j), null);
                                objectRef2 = objectRef7;
                                adObject4 = adObject3;
                                z3 = z7;
                                coroutineScope = coroutineScope6;
                                z8 = z5;
                                if (timedValue != null) {
                                    try {
                                        zBooleanValue = ((Boolean) timedValue.getValue()).booleanValue();
                                    } catch (CancellationException e10) {
                                        e = e10;
                                        c594212 = c594213;
                                        coroutine_suspended = obj;
                                        adResponse2 = adResponse4;
                                        byteString3 = byteString5;
                                        nonCancellable = NonCancellable.INSTANCE;
                                        anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e, byteString3, adResponse2, objectRef2, null);
                                        c594212.L$0 = e;
                                        c594212.L$1 = null;
                                        c594212.L$2 = null;
                                        c594212.L$3 = null;
                                        c594212.L$4 = null;
                                        c594212.L$5 = null;
                                        c594212.L$6 = null;
                                        c594212.L$7 = null;
                                        c594212.L$8 = null;
                                        c594212.L$9 = null;
                                        c594212.L$10 = null;
                                        c594212.label = 9;
                                        if (BuildersKt.withContext(nonCancellable, anonymousClass5, c594212) == coroutine_suspended) {
                                        }
                                    }
                                } else {
                                    zBooleanValue = false;
                                }
                                if (timedValue != null) {
                                    SendDiagnosticEvent sendDiagnosticEvent = androidHandleGatewayAdResponse.sendDiagnosticEvent;
                                    if (zBooleanValue) {
                                        diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME;
                                    } else {
                                        diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME;
                                    }
                                    z9 = zBooleanValue;
                                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, Boxing.boxDouble(Duration.m16427toDoubleimpl(timedValue.m16528getDurationUwyO8pc(), DurationUnit.MILLISECONDS)), (Map) null, (Map) null, adObject4, (Integer) null, (ByteString) null, 108, (Object) null);
                                    adObject5 = adObject4;
                                } else {
                                    z9 = zBooleanValue;
                                    adObject5 = adObject4;
                                }
                            } catch (CancellationException e11) {
                                e = e11;
                                objectRef2 = objectRef7;
                                c594212 = c594213;
                                coroutine_suspended = obj;
                                adResponse2 = adResponse4;
                                byteString3 = byteString5;
                                nonCancellable = NonCancellable.INSTANCE;
                                anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e, byteString3, adResponse2, objectRef2, null);
                                c594212.L$0 = e;
                                c594212.L$1 = null;
                                c594212.L$2 = null;
                                c594212.L$3 = null;
                                c594212.L$4 = null;
                                c594212.L$5 = null;
                                c594212.L$6 = null;
                                c594212.L$7 = null;
                                c594212.L$8 = null;
                                c594212.L$9 = null;
                                c594212.L$10 = null;
                                c594212.label = 9;
                                if (BuildersKt.withContext(nonCancellable, anonymousClass5, c594212) == coroutine_suspended) {
                                }
                            }
                        } catch (CancellationException e12) {
                            e = e12;
                            objectRef7 = objectRef4;
                        }
                        if (!z9) {
                            CacheWebViewAssets cacheWebViewAssets2 = androidHandleGatewayAdResponse.cacheWebViewAssets;
                            c594213.L$0 = unityAdsLoadOptions3;
                            c594213.L$1 = byteString5;
                            c594213.L$2 = adResponse4;
                            c594213.L$3 = str5;
                            c594213.L$4 = diagnosticAdType4;
                            c594213.L$5 = objectRef2;
                            c594213.L$6 = webViewConfiguration2;
                            c594213.L$7 = coroutineScope;
                            c594213.L$8 = adObject5;
                            c594213.Z$0 = z8;
                            c594213.Z$1 = z3;
                            boolean z14 = z9;
                            c594213.I$0 = z14 ? 1 : 0;
                            boolean z15 = z3;
                            c594213.label = 3;
                            try {
                            } catch (CancellationException e13) {
                                e = e13;
                                c594213 = c594213;
                                c594212 = c594213;
                                coroutine_suspended = obj;
                                adResponse2 = adResponse4;
                                byteString3 = byteString5;
                            }
                            if (CacheWebViewAssets.DefaultImpls.invoke$default(cacheWebViewAssets2, webViewConfiguration2, false, c594213, 2, null) != obj) {
                                String str14 = str5;
                                adResponse5 = adResponse4;
                                webViewConfiguration4 = webViewConfiguration2;
                                diagnosticAdType5 = diagnosticAdType4;
                                str7 = str14;
                                i = z14 ? 1 : 0;
                                byteString6 = byteString5;
                                objectRef6 = objectRef2;
                                z12 = z15;
                                objectRef5 = objectRef6;
                                str6 = str7;
                                diagnosticAdType4 = diagnosticAdType5;
                                z10 = z8;
                                coroutineScope3 = coroutineScope;
                                unityAdsLoadOptions4 = unityAdsLoadOptions3;
                                adObject6 = adObject5;
                                z11 = z12;
                                webViewConfiguration3 = webViewConfiguration4;
                                byteString3 = byteString6;
                                r2 = i;
                                try {
                                    try {
                                    } catch (CancellationException e14) {
                                        e = e14;
                                        objectRef2 = objectRef5;
                                        c594212 = c594213;
                                        adResponse2 = adResponse5;
                                    }
                                } catch (CancellationException e15) {
                                    e = e15;
                                    objectRef8 = objectRef5;
                                    c594212 = c594213;
                                    adResponse2 = adResponse5;
                                }
                                if (webViewConfiguration3.getEntryPoint().length() == 0) {
                                    return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "no_webview_entry_point", null, null, 52, null);
                                }
                                String configUrl = SdkProperties.getConfigUrl();
                                Intrinsics.checkNotNull(configUrl);
                                CoroutineScope coroutineScope7 = coroutineScope3;
                                UnityAdsLoadOptions unityAdsLoadOptions9 = unityAdsLoadOptions4;
                                String str15 = str6;
                                boolean z16 = z10;
                                if (!StringsKt.endsWith$default(configUrl, ".html", false, 2, (Object) null)) {
                                    configUrl = null;
                                }
                                if (configUrl == null) {
                                    configUrl = webViewConfiguration3.getEntryPoint();
                                }
                                try {
                                    URI uri = new URI(configUrl);
                                    StringBuilder sbAppend = new StringBuilder(str4).append(webViewConfiguration3.getType()).append(Typography.amp);
                                    String query = uri.getQuery();
                                    if (query == null) {
                                        query = "";
                                    }
                                    ?? r182 = r2;
                                    String str16 = StringsKt.substringBeforeLast$default(configUrl, "?", (String) null, 2, (Object) null) + sbAppend.append(query).toString();
                                    if (!z11) {
                                        try {
                                        } catch (CancellationException e16) {
                                            e = e16;
                                            c594212 = c594213;
                                            adResponse2 = adResponse5;
                                        }
                                        if (diagnosticAdType4 != DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_BANNER && adResponse5.hasCampaignMetadata() && adResponse5.getCampaignMetadata().getAssetsToCacheCount() > 0) {
                                            WebViewLessLoadStrategy webViewLessLoadStrategy = androidHandleGatewayAdResponse.webViewLessLoadStrategy;
                                            c594213.L$0 = byteString3;
                                            c594213.L$1 = adResponse5;
                                            c594213.L$2 = objectRef5;
                                            c594213.L$3 = null;
                                            c594213.L$4 = null;
                                            c594213.L$5 = null;
                                            c594213.L$6 = null;
                                            c594213.L$7 = null;
                                            c594213.L$8 = null;
                                            c594213.label = 4;
                                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType8 = diagnosticAdType4;
                                            c594212 = c594213;
                                            adResponse2 = adResponse5;
                                            try {
                                                Object objInvoke3 = webViewLessLoadStrategy.invoke(coroutineScope7, str16, unityAdsLoadOptions9, byteString3, adResponse2, str15, diagnosticAdType8, z16, c594212);
                                                if (objInvoke3 != obj) {
                                                    return objInvoke3;
                                                }
                                            } catch (CancellationException e17) {
                                                e = e17;
                                                objectRef2 = objectRef5;
                                                coroutine_suspended = obj;
                                                nonCancellable = NonCancellable.INSTANCE;
                                                anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e, byteString3, adResponse2, objectRef2, null);
                                                c594212.L$0 = e;
                                                c594212.L$1 = null;
                                                c594212.L$2 = null;
                                                c594212.L$3 = null;
                                                c594212.L$4 = null;
                                                c594212.L$5 = null;
                                                c594212.L$6 = null;
                                                c594212.L$7 = null;
                                                c594212.L$8 = null;
                                                c594212.L$9 = null;
                                                c594212.L$10 = null;
                                                c594212.label = 9;
                                                if (BuildersKt.withContext(nonCancellable, anonymousClass5, c594212) == coroutine_suspended) {
                                                }
                                            }
                                        } else {
                                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType9 = diagnosticAdType4;
                                            c594212 = c594213;
                                            adResponse2 = adResponse5;
                                            diagnosticAdType6 = diagnosticAdType9;
                                            str8 = str15;
                                            try {
                                                AdObject adObject13 = adObject6;
                                                strEncodeToString = Base64.encodeToString(adResponse2.getImpressionConfiguration().toByteArray(), 2);
                                                jM16506markNowz9LOYto2 = TimeSource.Monotonic.INSTANCE.m16506markNowz9LOYto();
                                                try {
                                                    Result.Companion companion = Result.INSTANCE;
                                                    AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase = androidHandleGatewayAdResponse.getWebViewContainerUseCase;
                                                    Object obj4 = obj;
                                                    try {
                                                        AdPlayerScope adPlayerScope = androidHandleGatewayAdResponse.adPlayerScope;
                                                        c594212.L$0 = unityAdsLoadOptions9;
                                                        c594212.L$1 = byteString3;
                                                        c594212.L$2 = adResponse2;
                                                        c594212.L$3 = str8;
                                                        c594212.L$4 = diagnosticAdType6;
                                                        c594212.L$5 = objectRef5;
                                                        c594212.L$6 = webViewConfiguration3;
                                                        c594212.L$7 = coroutineScope7;
                                                        objectRef8 = objectRef5;
                                                        adObject7 = adObject13;
                                                        try {
                                                            c594212.L$8 = adObject7;
                                                            c594212.L$9 = str16;
                                                            str9 = str16;
                                                            try {
                                                                c594212.L$10 = strEncodeToString;
                                                                c594212.Z$0 = z11;
                                                                strEncodeToString = strEncodeToString;
                                                                boolean z17 = r182 == true ? 1 : 0;
                                                                try {
                                                                    c594212.I$0 = z17 ? 1 : 0;
                                                                    c594212.J$0 = jM16506markNowz9LOYto2;
                                                                    r182 = z17 ? 1 : 0;
                                                                    try {
                                                                        c594212.label = 5;
                                                                        objInvoke2 = androidGetWebViewContainerUseCase.invoke(adPlayerScope, adObject7, c594212);
                                                                        obj = obj4;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        obj = obj4;
                                                                        r18 = r182;
                                                                        unityAdsLoadOptions5 = unityAdsLoadOptions9;
                                                                        r22 = r18;
                                                                        str10 = strEncodeToString;
                                                                        adObject8 = adObject7;
                                                                        webViewConfiguration5 = webViewConfiguration3;
                                                                        coroutineScope4 = coroutineScope7;
                                                                        j2 = jM16506markNowz9LOYto2;
                                                                        r23 = r22;
                                                                        try {
                                                                            Result.Companion companion2 = Result.INSTANCE;
                                                                            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
                                                                            adObject9 = adObject8;
                                                                            str12 = str8;
                                                                            webViewConfiguration7 = webViewConfiguration5;
                                                                            objectRef9 = objectRef8;
                                                                            r24 = r23;
                                                                        } catch (CancellationException e18) {
                                                                            e = e18;
                                                                            coroutine_suspended = obj;
                                                                            objectRef2 = objectRef8;
                                                                        }
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    obj = obj4;
                                                                    unityAdsLoadOptions5 = unityAdsLoadOptions9;
                                                                    r22 = z17;
                                                                    str10 = strEncodeToString;
                                                                    adObject8 = adObject7;
                                                                    webViewConfiguration5 = webViewConfiguration3;
                                                                    coroutineScope4 = coroutineScope7;
                                                                    j2 = jM16506markNowz9LOYto2;
                                                                    r23 = r22;
                                                                    Result.Companion companion22 = Result.INSTANCE;
                                                                    objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
                                                                    adObject9 = adObject8;
                                                                    str12 = str8;
                                                                    webViewConfiguration7 = webViewConfiguration5;
                                                                    objectRef9 = objectRef8;
                                                                    r24 = r23;
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                strEncodeToString = strEncodeToString;
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            str9 = str16;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        objectRef8 = objectRef5;
                                                        adObject7 = adObject13;
                                                        obj = obj4;
                                                        str9 = str16;
                                                        r18 = r182;
                                                        unityAdsLoadOptions5 = unityAdsLoadOptions9;
                                                        r22 = r18;
                                                        str10 = strEncodeToString;
                                                        adObject8 = adObject7;
                                                        webViewConfiguration5 = webViewConfiguration3;
                                                        coroutineScope4 = coroutineScope7;
                                                        j2 = jM16506markNowz9LOYto2;
                                                        r23 = r22;
                                                        Result.Companion companion222 = Result.INSTANCE;
                                                        objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
                                                        adObject9 = adObject8;
                                                        str12 = str8;
                                                        webViewConfiguration7 = webViewConfiguration5;
                                                        objectRef9 = objectRef8;
                                                        r24 = r23;
                                                        Object obj5 = objM15024constructorimpl;
                                                        unityAdsLoadOptions6 = unityAdsLoadOptions5;
                                                        try {
                                                            ?? r38 = r24;
                                                            CoroutineScope coroutineScope8 = coroutineScope4;
                                                            z13 = z11;
                                                            TimedValue timedValue2 = new TimedValue(Result.m15023boximpl(obj5), TimeSource.Monotonic.ValueTimeMark.m16511elapsedNowUwyO8pc(j2), null);
                                                            value = ((Result) timedValue2.component1()).getValue();
                                                            long duration = timedValue2.getDuration();
                                                            SendDiagnosticEvent sendDiagnosticEvent2 = androidHandleGatewayAdResponse.sendDiagnosticEvent;
                                                            if (Result.m15031isSuccessimpl(value)) {
                                                            }
                                                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, diagnosticEventType2, Boxing.boxDouble(Duration.m16427toDoubleimpl(duration, DurationUnit.MILLISECONDS)), (Map) null, (Map) null, adObject9, (Integer) null, (ByteString) null, 108, (Object) null);
                                                            AdObject adObject14 = adObject9;
                                                            Object value2 = ((Result) timedValue2.getValue()).getValue();
                                                            ResultKt.throwOnFailure(value2);
                                                            AndroidWebViewContainer androidWebViewContainer = (AndroidWebViewContainer) value2;
                                                            WebViewBridge webViewBridgeInvoke = androidHandleGatewayAdResponse.getWebViewBridge.invoke(androidWebViewContainer, androidHandleGatewayAdResponse.adPlayerScope);
                                                            objectRef9.element = androidHandleGatewayAdResponse.getAdPlayer.invoke(webViewBridgeInvoke, androidWebViewContainer, adObject14, diagnosticAdType6);
                                                            AdObject adObjectCopy$default = AdObject.copy$default(adObject14, adObject14.getAdScope(), null, null, null, false, null, (AdPlayer) objectRef9.element, null, null, false, null, null, null, null, null, null, adObject14.getWebViewLessLoadingRequiredData(), 65470, null);
                                                            FlowKt.launchIn(FlowKt.onEach(androidHandleGatewayAdResponse.deviceInfoRepository.getAllowedPii(), new AnonymousClass2(objectRef9, null)), ((AdPlayer) objectRef9.element).getScope());
                                                            long jM16506markNowz9LOYto3 = TimeSource.Monotonic.INSTANCE.m16506markNowz9LOYto();
                                                            SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_STARTED_AD_VIEWER, (Double) null, (Map) null, (Map) null, adObjectCopy$default, (Integer) null, (ByteString) null, 110, (Object) null);
                                                            HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = androidHandleGatewayAdResponse.getHandleInvocationsFromAdViewer;
                                                            ByteString adData = adResponse2.getAdData();
                                                            obj2 = obj;
                                                        } catch (CancellationException e19) {
                                                            e = e19;
                                                            coroutine_suspended = obj;
                                                        }
                                                        try {
                                                            Intrinsics.checkNotNullExpressionValue(adData, "getAdData(...)");
                                                            String base64$default = ProtobufExtensionsKt.toBase64$default(adData, false, 1, null);
                                                            Intrinsics.checkNotNull(str10);
                                                            ByteString adDataRefreshToken = adResponse2.getAdDataRefreshToken();
                                                            Intrinsics.checkNotNullExpressionValue(adDataRefreshToken, "getAdDataRefreshToken(...)");
                                                            WebViewConfiguration webViewConfiguration11 = webViewConfiguration7;
                                                            webViewBridgeInvoke.setExposedFunctions(handleInvocationsFromAdViewer.invoke(base64$default, ProtobufExtensionsKt.toBase64$default(adDataRefreshToken, false, 1, null), str10, adObjectCopy$default));
                                                            if (z13) {
                                                            }
                                                            String str17 = str9;
                                                            c594212.L$0 = unityAdsLoadOptions6;
                                                            c594212.L$1 = byteString3;
                                                            c594212.L$2 = adResponse2;
                                                            c594212.L$3 = str12;
                                                            c594212.L$4 = objectRef9;
                                                            c594212.L$5 = webViewConfiguration11;
                                                            coroutineScope5 = coroutineScope8;
                                                            c594212.L$6 = coroutineScope5;
                                                            c594212.L$7 = adObjectCopy$default;
                                                            c594212.L$8 = null;
                                                            c594212.L$9 = null;
                                                            c594212.L$10 = null;
                                                            c594212.I$0 = r38 == true ? 1 : 0;
                                                            j4 = jM16506markNowz9LOYto3;
                                                            c594212.J$0 = j4;
                                                            c594212.label = 6;
                                                            objLoadUrl = androidHandleGatewayAdResponse.loadUrl(adObject14, str17, androidWebViewContainer, c594212);
                                                            coroutine_suspended = obj2;
                                                            if (objLoadUrl != coroutine_suspended) {
                                                            }
                                                        } catch (CancellationException e20) {
                                                            e = e20;
                                                            coroutine_suspended = obj2;
                                                            objectRef2 = objectRef9;
                                                            nonCancellable = NonCancellable.INSTANCE;
                                                            anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e, byteString3, adResponse2, objectRef2, null);
                                                            c594212.L$0 = e;
                                                            c594212.L$1 = null;
                                                            c594212.L$2 = null;
                                                            c594212.L$3 = null;
                                                            c594212.L$4 = null;
                                                            c594212.L$5 = null;
                                                            c594212.L$6 = null;
                                                            c594212.L$7 = null;
                                                            c594212.L$8 = null;
                                                            c594212.L$9 = null;
                                                            c594212.L$10 = null;
                                                            c594212.label = 9;
                                                            if (BuildersKt.withContext(nonCancellable, anonymousClass5, c594212) == coroutine_suspended) {
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    objectRef8 = objectRef5;
                                                    adObject7 = adObject13;
                                                }
                                            } catch (CancellationException e21) {
                                                e = e21;
                                                objectRef8 = objectRef5;
                                                coroutine_suspended = obj;
                                                objectRef2 = objectRef8;
                                            }
                                            if (objInvoke2 != obj) {
                                                unityAdsLoadOptions5 = unityAdsLoadOptions9;
                                                i2 = r182 == true ? 1 : 0;
                                                str10 = strEncodeToString;
                                                byteString8 = byteString3;
                                                str11 = str9;
                                                adResponse6 = adResponse2;
                                                webViewConfiguration6 = webViewConfiguration3;
                                                adObject8 = adObject7;
                                                coroutineScope4 = coroutineScope7;
                                                j2 = jM16506markNowz9LOYto2;
                                                objectRef9 = objectRef8;
                                                try {
                                                    objM15024constructorimpl = Result.m15024constructorimpl((AndroidWebViewContainer) objInvoke2);
                                                    adObject9 = adObject8;
                                                    str12 = str8;
                                                    webViewConfiguration7 = webViewConfiguration6;
                                                    adResponse2 = adResponse6;
                                                    str9 = str11;
                                                    byteString3 = byteString8;
                                                    r24 = i2;
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    objectRef8 = objectRef9;
                                                    webViewConfiguration5 = webViewConfiguration6;
                                                    i3 = i2;
                                                    adResponse2 = adResponse6;
                                                    str9 = str11;
                                                    byteString3 = byteString8;
                                                    r23 = i3;
                                                    Result.Companion companion2222 = Result.INSTANCE;
                                                    objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
                                                    adObject9 = adObject8;
                                                    str12 = str8;
                                                    webViewConfiguration7 = webViewConfiguration5;
                                                    objectRef9 = objectRef8;
                                                    r24 = r23;
                                                }
                                                Object obj52 = objM15024constructorimpl;
                                                unityAdsLoadOptions6 = unityAdsLoadOptions5;
                                                ?? r382 = r24;
                                                CoroutineScope coroutineScope82 = coroutineScope4;
                                                z13 = z11;
                                                TimedValue timedValue22 = new TimedValue(Result.m15023boximpl(obj52), TimeSource.Monotonic.ValueTimeMark.m16511elapsedNowUwyO8pc(j2), null);
                                                value = ((Result) timedValue22.component1()).getValue();
                                                long duration2 = timedValue22.getDuration();
                                                SendDiagnosticEvent sendDiagnosticEvent22 = androidHandleGatewayAdResponse.sendDiagnosticEvent;
                                                if (Result.m15031isSuccessimpl(value)) {
                                                    diagnosticEventType2 = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_FAILURE_TIME;
                                                } else {
                                                    try {
                                                        diagnosticEventType2 = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_SUCCESS_TIME;
                                                    } catch (CancellationException e22) {
                                                        e = e22;
                                                        objectRef2 = objectRef9;
                                                        coroutine_suspended = obj;
                                                    }
                                                }
                                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent22, diagnosticEventType2, Boxing.boxDouble(Duration.m16427toDoubleimpl(duration2, DurationUnit.MILLISECONDS)), (Map) null, (Map) null, adObject9, (Integer) null, (ByteString) null, 108, (Object) null);
                                                AdObject adObject142 = adObject9;
                                                Object value22 = ((Result) timedValue22.getValue()).getValue();
                                                ResultKt.throwOnFailure(value22);
                                                AndroidWebViewContainer androidWebViewContainer2 = (AndroidWebViewContainer) value22;
                                                WebViewBridge webViewBridgeInvoke2 = androidHandleGatewayAdResponse.getWebViewBridge.invoke(androidWebViewContainer2, androidHandleGatewayAdResponse.adPlayerScope);
                                                objectRef9.element = androidHandleGatewayAdResponse.getAdPlayer.invoke(webViewBridgeInvoke2, androidWebViewContainer2, adObject142, diagnosticAdType6);
                                                AdObject adObjectCopy$default2 = AdObject.copy$default(adObject142, adObject142.getAdScope(), null, null, null, false, null, (AdPlayer) objectRef9.element, null, null, false, null, null, null, null, null, null, adObject142.getWebViewLessLoadingRequiredData(), 65470, null);
                                                FlowKt.launchIn(FlowKt.onEach(androidHandleGatewayAdResponse.deviceInfoRepository.getAllowedPii(), new AnonymousClass2(objectRef9, null)), ((AdPlayer) objectRef9.element).getScope());
                                                long jM16506markNowz9LOYto32 = TimeSource.Monotonic.INSTANCE.m16506markNowz9LOYto();
                                                SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_STARTED_AD_VIEWER, (Double) null, (Map) null, (Map) null, adObjectCopy$default2, (Integer) null, (ByteString) null, 110, (Object) null);
                                                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer2 = androidHandleGatewayAdResponse.getHandleInvocationsFromAdViewer;
                                                ByteString adData2 = adResponse2.getAdData();
                                                obj2 = obj;
                                                Intrinsics.checkNotNullExpressionValue(adData2, "getAdData(...)");
                                                String base64$default2 = ProtobufExtensionsKt.toBase64$default(adData2, false, 1, null);
                                                Intrinsics.checkNotNull(str10);
                                                ByteString adDataRefreshToken2 = adResponse2.getAdDataRefreshToken();
                                                Intrinsics.checkNotNullExpressionValue(adDataRefreshToken2, "getAdDataRefreshToken(...)");
                                                WebViewConfiguration webViewConfiguration112 = webViewConfiguration7;
                                                webViewBridgeInvoke2.setExposedFunctions(handleInvocationsFromAdViewer2.invoke(base64$default2, ProtobufExtensionsKt.toBase64$default(adDataRefreshToken2, false, 1, null), str10, adObjectCopy$default2));
                                                if (z13) {
                                                    try {
                                                    } catch (CancellationException e23) {
                                                        e = e23;
                                                    }
                                                    if (androidHandleGatewayAdResponse.sessionRepository.getNativeConfiguration().getFeatureFlags().getWebviewLessLoadParallelActivityLaunch()) {
                                                        try {
                                                            BuildersKt__Builders_commonKt.launch$default(androidHandleGatewayAdResponse.adPlayerScope, null, null, new AndroidHandleGatewayAdResponse$invoke$loadEvent$1(androidHandleGatewayAdResponse, adObject142, str9, androidWebViewContainer2, null), 3, null);
                                                            coroutineScope5 = coroutineScope82;
                                                            j3 = jM16506markNowz9LOYto32;
                                                            adObject10 = adObjectCopy$default2;
                                                            loadEvent = LoadEvent.Completed.INSTANCE;
                                                            webViewConfiguration8 = webViewConfiguration112;
                                                            coroutine_suspended = obj2;
                                                            i4 = r382 == true ? 1 : 0;
                                                            try {
                                                                if (loadEvent instanceof LoadEvent.Error) {
                                                                    SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CREATE_AD_OBJECT_FAILURE_TIME, Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m16507boximpl(j3))), (Map) null, (Map) null, adObject10, (Integer) null, (ByteString) null, 108, (Object) null);
                                                                    NonCancellable nonCancellable2 = NonCancellable.INSTANCE;
                                                                    LoadEvent loadEvent3 = loadEvent;
                                                                    ByteString byteString11 = byteString3;
                                                                    AdResponseOuterClass.AdResponse adResponse7 = adResponse2;
                                                                    Ref.ObjectRef objectRef11 = objectRef9;
                                                                    try {
                                                                        loadEvent2 = loadEvent3;
                                                                        objectRef2 = objectRef11;
                                                                        AnonymousClass3 anonymousClass3 = androidHandleGatewayAdResponse.new AnonymousClass3(loadEvent3, byteString11, adResponse7, objectRef11, null);
                                                                        c594212.L$0 = byteString3;
                                                                        c594212.L$1 = adResponse2;
                                                                        c594212.L$2 = objectRef2;
                                                                        c594212.L$3 = loadEvent2;
                                                                        c594212.L$4 = null;
                                                                        c594212.L$5 = null;
                                                                        c594212.L$6 = null;
                                                                        c594212.L$7 = null;
                                                                        c594212.L$8 = null;
                                                                        c594212.L$9 = null;
                                                                        c594212.L$10 = null;
                                                                        c594212.label = 8;
                                                                        if (BuildersKt.withContext(nonCancellable2, anonymousClass3, c594212) == coroutine_suspended) {
                                                                            return coroutine_suspended;
                                                                        }
                                                                        byteString9 = byteString3;
                                                                        try {
                                                                            return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), null, 36, null);
                                                                        } catch (CancellationException e24) {
                                                                            e = e24;
                                                                            byteString3 = byteString9;
                                                                        }
                                                                    } catch (CancellationException e25) {
                                                                        e = e25;
                                                                        androidHandleGatewayAdResponse = androidHandleGatewayAdResponse;
                                                                        byteString3 = byteString11;
                                                                        adResponse2 = adResponse7;
                                                                        objectRef2 = objectRef11;
                                                                    }
                                                                } else {
                                                                    SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CREATE_AD_OBJECT_SUCCESS_TIME, Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.m16507boximpl(j3))), (Map) null, (Map) null, adObject10, (Integer) null, (ByteString) null, 108, (Object) null);
                                                                    AdObject adObject15 = adObject10;
                                                                    if (i4 != 0) {
                                                                        BuildersKt__Builders_commonKt.launch$default(coroutineScope5, null, null, androidHandleGatewayAdResponse.new AnonymousClass4(webViewConfiguration8, null), 3, null);
                                                                    }
                                                                    androidHandleGatewayAdResponse.campaignRepository.setLoadTimestamp(byteString3);
                                                                    androidHandleGatewayAdResponse.adRepository.addAd(byteString3, adObject15);
                                                                    String objectId = unityAdsLoadOptions6.getObjectId();
                                                                    if ((objectId == null || StringsKt.isBlank(objectId)) && (data = unityAdsLoadOptions6.getData()) != null && !data.has(LegacyLoadUseCase.KEY_AD_MARKUP)) {
                                                                        androidHandleGatewayAdResponse.adRepository.enqueueOpportunityForPlacement(str12, byteString3);
                                                                    }
                                                                    return new LoadResult.Success(adObject15);
                                                                }
                                                            } catch (CancellationException e26) {
                                                                e = e26;
                                                                objectRef2 = objectRef9;
                                                            }
                                                        } catch (CancellationException e27) {
                                                            e = e27;
                                                            androidHandleGatewayAdResponse = androidHandleGatewayAdResponse;
                                                            objectRef2 = objectRef9;
                                                            coroutine_suspended = obj2;
                                                        }
                                                        nonCancellable = NonCancellable.INSTANCE;
                                                        anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e, byteString3, adResponse2, objectRef2, null);
                                                        c594212.L$0 = e;
                                                        c594212.L$1 = null;
                                                        c594212.L$2 = null;
                                                        c594212.L$3 = null;
                                                        c594212.L$4 = null;
                                                        c594212.L$5 = null;
                                                        c594212.L$6 = null;
                                                        c594212.L$7 = null;
                                                        c594212.L$8 = null;
                                                        c594212.L$9 = null;
                                                        c594212.L$10 = null;
                                                        c594212.label = 9;
                                                        if (BuildersKt.withContext(nonCancellable, anonymousClass5, c594212) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                        cancellationException = e;
                                                    }
                                                }
                                                String str172 = str9;
                                                c594212.L$0 = unityAdsLoadOptions6;
                                                c594212.L$1 = byteString3;
                                                c594212.L$2 = adResponse2;
                                                c594212.L$3 = str12;
                                                c594212.L$4 = objectRef9;
                                                c594212.L$5 = webViewConfiguration112;
                                                coroutineScope5 = coroutineScope82;
                                                c594212.L$6 = coroutineScope5;
                                                c594212.L$7 = adObjectCopy$default2;
                                                c594212.L$8 = null;
                                                c594212.L$9 = null;
                                                c594212.L$10 = null;
                                                c594212.I$0 = r382 == true ? 1 : 0;
                                                j4 = jM16506markNowz9LOYto32;
                                                c594212.J$0 = j4;
                                                c594212.label = 6;
                                                objLoadUrl = androidHandleGatewayAdResponse.loadUrl(adObject142, str172, androidWebViewContainer2, c594212);
                                                coroutine_suspended = obj2;
                                                if (objLoadUrl != coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                webViewConfiguration9 = webViewConfiguration112;
                                                objectRef2 = objectRef9;
                                                unityAdsLoadOptions7 = unityAdsLoadOptions6;
                                                adObject11 = adObjectCopy$default2;
                                                i4 = r382 == true ? 1 : 0;
                                                try {
                                                    Flow<LoadEvent> onLoadEvent = ((AdPlayer) objectRef2.element).getOnLoadEvent();
                                                    c594212.L$0 = unityAdsLoadOptions7;
                                                    c594212.L$1 = byteString3;
                                                    c594212.L$2 = adResponse2;
                                                    c594212.L$3 = str12;
                                                    c594212.L$4 = objectRef2;
                                                    c594212.L$5 = webViewConfiguration9;
                                                    c594212.L$6 = coroutineScope5;
                                                    c594212.L$7 = adObject11;
                                                    c594212.I$0 = i4;
                                                    c594212.J$0 = j4;
                                                    c594212.label = 7;
                                                    objSingle = FlowKt.single(onLoadEvent, c594212);
                                                } catch (CancellationException e28) {
                                                    e = e28;
                                                }
                                                if (objSingle != coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                UnityAdsLoadOptions unityAdsLoadOptions10 = unityAdsLoadOptions7;
                                                webViewConfiguration10 = webViewConfiguration9;
                                                obj3 = objSingle;
                                                unityAdsLoadOptions8 = unityAdsLoadOptions10;
                                                objectRef9 = objectRef2;
                                                adObject10 = adObject11;
                                                loadEvent = (LoadEvent) obj3;
                                                unityAdsLoadOptions6 = unityAdsLoadOptions8;
                                                webViewConfiguration8 = webViewConfiguration10;
                                                j3 = j4;
                                                if (loadEvent instanceof LoadEvent.Error) {
                                                }
                                                nonCancellable = NonCancellable.INSTANCE;
                                                anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e, byteString3, adResponse2, objectRef2, null);
                                                c594212.L$0 = e;
                                                c594212.L$1 = null;
                                                c594212.L$2 = null;
                                                c594212.L$3 = null;
                                                c594212.L$4 = null;
                                                c594212.L$5 = null;
                                                c594212.L$6 = null;
                                                c594212.L$7 = null;
                                                c594212.L$8 = null;
                                                c594212.L$9 = null;
                                                c594212.L$10 = null;
                                                c594212.label = 9;
                                                if (BuildersKt.withContext(nonCancellable, anonymousClass5, c594212) == coroutine_suspended) {
                                                }
                                            }
                                            break;
                                        }
                                    }
                                } catch (Throwable unused) {
                                    objectRef8 = objectRef5;
                                    c594212 = c594213;
                                    adResponse2 = adResponse5;
                                    coroutine_suspended = obj;
                                    try {
                                        return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "invalid_url", configUrl, null, 36, null);
                                    } catch (CancellationException e29) {
                                        e = e29;
                                    }
                                }
                                cause = cancellationException.getCause();
                                if (cause != null) {
                                    throw cancellationException;
                                }
                                throw cause;
                                coroutine_suspended = obj;
                                objectRef2 = objectRef8;
                                nonCancellable = NonCancellable.INSTANCE;
                                anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e, byteString3, adResponse2, objectRef2, null);
                                c594212.L$0 = e;
                                c594212.L$1 = null;
                                c594212.L$2 = null;
                                c594212.L$3 = null;
                                c594212.L$4 = null;
                                c594212.L$5 = null;
                                c594212.L$6 = null;
                                c594212.L$7 = null;
                                c594212.L$8 = null;
                                c594212.L$9 = null;
                                c594212.L$10 = null;
                                c594212.label = 9;
                                if (BuildersKt.withContext(nonCancellable, anonymousClass5, c594212) == coroutine_suspended) {
                                }
                            }
                            break;
                        } else {
                            String str18 = str5;
                            adResponse5 = adResponse4;
                            byteString3 = byteString5;
                            str6 = str18;
                            r2 = z9;
                            objectRef5 = objectRef2;
                            webViewConfiguration3 = webViewConfiguration2;
                            z10 = z8;
                            coroutineScope3 = coroutineScope;
                            unityAdsLoadOptions4 = unityAdsLoadOptions3;
                            adObject6 = adObject5;
                            z11 = z3;
                            if (webViewConfiguration3.getEntryPoint().length() == 0) {
                            }
                            coroutine_suspended = obj;
                            objectRef2 = objectRef8;
                            nonCancellable = NonCancellable.INSTANCE;
                            anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e, byteString3, adResponse2, objectRef2, null);
                            c594212.L$0 = e;
                            c594212.L$1 = null;
                            c594212.L$2 = null;
                            c594212.L$3 = null;
                            c594212.L$4 = null;
                            c594212.L$5 = null;
                            c594212.L$6 = null;
                            c594212.L$7 = null;
                            c594212.L$8 = null;
                            c594212.L$9 = null;
                            c594212.L$10 = null;
                            c594212.label = 9;
                            if (BuildersKt.withContext(nonCancellable, anonymousClass5, c594212) == coroutine_suspended) {
                            }
                        }
                    }
                    return obj;
                }
                str4 = "?platform=android&mode=ad-viewer&webviewType=";
                obj = coroutine_suspended;
                adObject4 = adObject;
                timedValue = null;
                str5 = str3;
                diagnosticAdType4 = diagnosticAdType3;
                webViewConfiguration2 = webViewConfiguration;
                objectRef2 = objectRef3;
                z8 = z5;
                if (timedValue != null) {
                }
                if (timedValue != null) {
                }
                if (!z9) {
                }
                break;
                adResponse3 = adResponse;
                c594212 = c594213;
                objectRef2 = objectRef10;
                byteString3 = byteString4;
                adResponse2 = adResponse3;
                nonCancellable = NonCancellable.INSTANCE;
                anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e, byteString3, adResponse2, objectRef2, null);
                c594212.L$0 = e;
                c594212.L$1 = null;
                c594212.L$2 = null;
                c594212.L$3 = null;
                c594212.L$4 = null;
                c594212.L$5 = null;
                c594212.L$6 = null;
                c594212.L$7 = null;
                c594212.L$8 = null;
                c594212.L$9 = null;
                c594212.L$10 = null;
                c594212.label = 9;
                if (BuildersKt.withContext(nonCancellable, anonymousClass5, c594212) == coroutine_suspended) {
                }
                break;
            case 1:
                z3 = c594213.Z$1;
                boolean z18 = c594213.Z$0;
                objectRef3 = (Ref.ObjectRef) c594213.L$5;
                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType10 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) c594213.L$4;
                String str19 = (String) c594213.L$3;
                adResponse4 = (AdResponseOuterClass.AdResponse) c594213.L$2;
                byteString5 = (ByteString) c594213.L$1;
                UnityAdsLoadOptions unityAdsLoadOptions11 = (UnityAdsLoadOptions) c594213.L$0;
                try {
                    ResultKt.throwOnFailure(obj3);
                    z4 = z18;
                    diagnosticAdType2 = diagnosticAdType10;
                    str2 = str19;
                    unityAdsLoadOptions2 = unityAdsLoadOptions11;
                    objInvoke = obj3;
                    webViewConfiguration = (WebViewConfiguration) objInvoke;
                    CoroutineScope coroutineScopePlus2 = CoroutineScopeKt.plus(androidHandleGatewayAdResponse.adPlayerScope, new CoroutineOpportunity(byteString5));
                    if (!z3) {
                    }
                    if (!androidHandleGatewayAdResponse.sessionRepository.getNativeConfiguration().getFeatureFlags().getUseOptimisticWebviewCache()) {
                    }
                } catch (CancellationException e30) {
                    e = e30;
                    objectRef2 = objectRef3;
                    c594212 = c594213;
                    adResponse2 = adResponse4;
                    byteString3 = byteString5;
                    nonCancellable = NonCancellable.INSTANCE;
                    anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e, byteString3, adResponse2, objectRef2, null);
                    c594212.L$0 = e;
                    c594212.L$1 = null;
                    c594212.L$2 = null;
                    c594212.L$3 = null;
                    c594212.L$4 = null;
                    c594212.L$5 = null;
                    c594212.L$6 = null;
                    c594212.L$7 = null;
                    c594212.L$8 = null;
                    c594212.L$9 = null;
                    c594212.L$10 = null;
                    c594212.label = 9;
                    if (BuildersKt.withContext(nonCancellable, anonymousClass5, c594212) == coroutine_suspended) {
                    }
                }
                break;
            case 2:
                j = c594213.J$0;
                boolean z19 = c594213.Z$1;
                z5 = c594213.Z$0;
                adObject3 = (AdObject) c594213.L$8;
                CoroutineScope coroutineScope9 = (CoroutineScope) c594213.L$7;
                WebViewConfiguration webViewConfiguration12 = (WebViewConfiguration) c594213.L$6;
                Ref.ObjectRef objectRef12 = (Ref.ObjectRef) c594213.L$5;
                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType11 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) c594213.L$4;
                String str20 = (String) c594213.L$3;
                adResponse5 = (AdResponseOuterClass.AdResponse) c594213.L$2;
                byteString7 = (ByteString) c594213.L$1;
                z7 = z19;
                UnityAdsLoadOptions unityAdsLoadOptions12 = (UnityAdsLoadOptions) c594213.L$0;
                try {
                    ResultKt.throwOnFailure(obj3);
                    obj = coroutine_suspended;
                    coroutineScope2 = coroutineScope9;
                    adResponse4 = adResponse5;
                    str5 = str20;
                    diagnosticAdType4 = diagnosticAdType11;
                    webViewConfiguration2 = webViewConfiguration12;
                    byteString5 = byteString7;
                    str4 = "?platform=android&mode=ad-viewer&webviewType=";
                    objectRef4 = objectRef12;
                    unityAdsLoadOptions3 = unityAdsLoadOptions12;
                    objWarmFromDisk = obj3;
                    objectRef7 = objectRef4;
                    CoroutineScope coroutineScope62 = coroutineScope2;
                    timedValue = new TimedValue(Boxing.boxBoolean(((Boolean) objWarmFromDisk).booleanValue()), TimeSource.Monotonic.ValueTimeMark.m16511elapsedNowUwyO8pc(j), null);
                    objectRef2 = objectRef7;
                    adObject4 = adObject3;
                    z3 = z7;
                    coroutineScope = coroutineScope62;
                    z8 = z5;
                    if (timedValue != null) {
                    }
                    if (timedValue != null) {
                    }
                    if (!z9) {
                    }
                } catch (CancellationException e31) {
                    e = e31;
                    c594212 = c594213;
                    objectRef2 = objectRef12;
                    adResponse2 = adResponse5;
                    byteString3 = byteString7;
                    break;
                }
                break;
            case 3:
                i = c594213.I$0;
                z12 = c594213.Z$1;
                z8 = c594213.Z$0;
                adObject5 = (AdObject) c594213.L$8;
                coroutineScope = (CoroutineScope) c594213.L$7;
                webViewConfiguration4 = (WebViewConfiguration) c594213.L$6;
                objectRef6 = (Ref.ObjectRef) c594213.L$5;
                diagnosticAdType5 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) c594213.L$4;
                str7 = (String) c594213.L$3;
                adResponse5 = (AdResponseOuterClass.AdResponse) c594213.L$2;
                byteString7 = (ByteString) c594213.L$1;
                unityAdsLoadOptions3 = (UnityAdsLoadOptions) c594213.L$0;
                try {
                    ResultKt.throwOnFailure(obj3);
                    str4 = "?platform=android&mode=ad-viewer&webviewType=";
                    byteString6 = byteString7;
                    obj = coroutine_suspended;
                    objectRef5 = objectRef6;
                    str6 = str7;
                    diagnosticAdType4 = diagnosticAdType5;
                    z10 = z8;
                    coroutineScope3 = coroutineScope;
                    unityAdsLoadOptions4 = unityAdsLoadOptions3;
                    adObject6 = adObject5;
                    z11 = z12;
                    webViewConfiguration3 = webViewConfiguration4;
                    byteString3 = byteString6;
                    r2 = i;
                    if (webViewConfiguration3.getEntryPoint().length() == 0) {
                    }
                } catch (CancellationException e32) {
                    e = e32;
                    c594212 = c594213;
                    objectRef2 = objectRef6;
                    adResponse2 = adResponse5;
                    byteString3 = byteString7;
                }
                coroutine_suspended = obj;
                objectRef2 = objectRef8;
                nonCancellable = NonCancellable.INSTANCE;
                anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e, byteString3, adResponse2, objectRef2, null);
                c594212.L$0 = e;
                c594212.L$1 = null;
                c594212.L$2 = null;
                c594212.L$3 = null;
                c594212.L$4 = null;
                c594212.L$5 = null;
                c594212.L$6 = null;
                c594212.L$7 = null;
                c594212.L$8 = null;
                c594212.L$9 = null;
                c594212.L$10 = null;
                c594212.label = 9;
                if (BuildersKt.withContext(nonCancellable, anonymousClass5, c594212) == coroutine_suspended) {
                }
                break;
            case 4:
                objectRef2 = (Ref.ObjectRef) c594213.L$2;
                AdResponseOuterClass.AdResponse adResponse8 = (AdResponseOuterClass.AdResponse) c594213.L$1;
                ByteString byteString12 = (ByteString) c594213.L$0;
                try {
                    ResultKt.throwOnFailure(obj3);
                    return obj3;
                } catch (CancellationException e33) {
                    e = e33;
                    byteString3 = byteString12;
                    c594212 = c594213;
                    adResponse2 = adResponse8;
                }
                break;
            case 5:
                j2 = c594213.J$0;
                int i5 = c594213.I$0;
                z11 = c594213.Z$0;
                str10 = (String) c594213.L$10;
                str11 = (String) c594213.L$9;
                adObject8 = (AdObject) c594213.L$8;
                CoroutineScope coroutineScope10 = (CoroutineScope) c594213.L$7;
                WebViewConfiguration webViewConfiguration13 = (WebViewConfiguration) c594213.L$6;
                objectRef9 = (Ref.ObjectRef) c594213.L$5;
                diagnosticAdType6 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) c594213.L$4;
                str8 = (String) c594213.L$3;
                adResponse6 = (AdResponseOuterClass.AdResponse) c594213.L$2;
                byteString8 = (ByteString) c594213.L$1;
                unityAdsLoadOptions5 = (UnityAdsLoadOptions) c594213.L$0;
                try {
                    ResultKt.throwOnFailure(obj3);
                    obj = coroutine_suspended;
                    coroutineScope4 = coroutineScope10;
                    c594212 = c594213;
                    webViewConfiguration6 = webViewConfiguration13;
                    objInvoke2 = obj3;
                    i2 = i5;
                    objM15024constructorimpl = Result.m15024constructorimpl((AndroidWebViewContainer) objInvoke2);
                    adObject9 = adObject8;
                    str12 = str8;
                    webViewConfiguration7 = webViewConfiguration6;
                    adResponse2 = adResponse6;
                    str9 = str11;
                    byteString3 = byteString8;
                    r24 = i2;
                } catch (Throwable th8) {
                    th = th8;
                    objectRef8 = objectRef9;
                    webViewConfiguration5 = webViewConfiguration13;
                    obj = coroutine_suspended;
                    coroutineScope4 = coroutineScope10;
                    c594212 = c594213;
                    i3 = i5;
                    adResponse2 = adResponse6;
                    str9 = str11;
                    byteString3 = byteString8;
                    r23 = i3;
                    Result.Companion companion22222 = Result.INSTANCE;
                    objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
                    adObject9 = adObject8;
                    str12 = str8;
                    webViewConfiguration7 = webViewConfiguration5;
                    objectRef9 = objectRef8;
                    r24 = r23;
                    Object obj522 = objM15024constructorimpl;
                    unityAdsLoadOptions6 = unityAdsLoadOptions5;
                    ?? r3822 = r24;
                    CoroutineScope coroutineScope822 = coroutineScope4;
                    z13 = z11;
                    TimedValue timedValue222 = new TimedValue(Result.m15023boximpl(obj522), TimeSource.Monotonic.ValueTimeMark.m16511elapsedNowUwyO8pc(j2), null);
                    value = ((Result) timedValue222.component1()).getValue();
                    long duration22 = timedValue222.getDuration();
                    SendDiagnosticEvent sendDiagnosticEvent222 = androidHandleGatewayAdResponse.sendDiagnosticEvent;
                    if (Result.m15031isSuccessimpl(value)) {
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent222, diagnosticEventType2, Boxing.boxDouble(Duration.m16427toDoubleimpl(duration22, DurationUnit.MILLISECONDS)), (Map) null, (Map) null, adObject9, (Integer) null, (ByteString) null, 108, (Object) null);
                    AdObject adObject1422 = adObject9;
                    Object value222 = ((Result) timedValue222.getValue()).getValue();
                    ResultKt.throwOnFailure(value222);
                    AndroidWebViewContainer androidWebViewContainer22 = (AndroidWebViewContainer) value222;
                    WebViewBridge webViewBridgeInvoke22 = androidHandleGatewayAdResponse.getWebViewBridge.invoke(androidWebViewContainer22, androidHandleGatewayAdResponse.adPlayerScope);
                    objectRef9.element = androidHandleGatewayAdResponse.getAdPlayer.invoke(webViewBridgeInvoke22, androidWebViewContainer22, adObject1422, diagnosticAdType6);
                    AdObject adObjectCopy$default22 = AdObject.copy$default(adObject1422, adObject1422.getAdScope(), null, null, null, false, null, (AdPlayer) objectRef9.element, null, null, false, null, null, null, null, null, null, adObject1422.getWebViewLessLoadingRequiredData(), 65470, null);
                    FlowKt.launchIn(FlowKt.onEach(androidHandleGatewayAdResponse.deviceInfoRepository.getAllowedPii(), new AnonymousClass2(objectRef9, null)), ((AdPlayer) objectRef9.element).getScope());
                    long jM16506markNowz9LOYto322 = TimeSource.Monotonic.INSTANCE.m16506markNowz9LOYto();
                    SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_STARTED_AD_VIEWER, (Double) null, (Map) null, (Map) null, adObjectCopy$default22, (Integer) null, (ByteString) null, 110, (Object) null);
                    HandleInvocationsFromAdViewer handleInvocationsFromAdViewer22 = androidHandleGatewayAdResponse.getHandleInvocationsFromAdViewer;
                    ByteString adData22 = adResponse2.getAdData();
                    obj2 = obj;
                    Intrinsics.checkNotNullExpressionValue(adData22, "getAdData(...)");
                    String base64$default22 = ProtobufExtensionsKt.toBase64$default(adData22, false, 1, null);
                    Intrinsics.checkNotNull(str10);
                    ByteString adDataRefreshToken22 = adResponse2.getAdDataRefreshToken();
                    Intrinsics.checkNotNullExpressionValue(adDataRefreshToken22, "getAdDataRefreshToken(...)");
                    WebViewConfiguration webViewConfiguration1122 = webViewConfiguration7;
                    webViewBridgeInvoke22.setExposedFunctions(handleInvocationsFromAdViewer22.invoke(base64$default22, ProtobufExtensionsKt.toBase64$default(adDataRefreshToken22, false, 1, null), str10, adObjectCopy$default22));
                    if (z13) {
                    }
                    String str1722 = str9;
                    c594212.L$0 = unityAdsLoadOptions6;
                    c594212.L$1 = byteString3;
                    c594212.L$2 = adResponse2;
                    c594212.L$3 = str12;
                    c594212.L$4 = objectRef9;
                    c594212.L$5 = webViewConfiguration1122;
                    coroutineScope5 = coroutineScope822;
                    c594212.L$6 = coroutineScope5;
                    c594212.L$7 = adObjectCopy$default22;
                    c594212.L$8 = null;
                    c594212.L$9 = null;
                    c594212.L$10 = null;
                    c594212.I$0 = r3822 == true ? 1 : 0;
                    j4 = jM16506markNowz9LOYto322;
                    c594212.J$0 = j4;
                    c594212.label = 6;
                    objLoadUrl = androidHandleGatewayAdResponse.loadUrl(adObject1422, str1722, androidWebViewContainer22, c594212);
                    coroutine_suspended = obj2;
                    if (objLoadUrl != coroutine_suspended) {
                    }
                }
                Object obj5222 = objM15024constructorimpl;
                unityAdsLoadOptions6 = unityAdsLoadOptions5;
                ?? r38222 = r24;
                CoroutineScope coroutineScope8222 = coroutineScope4;
                z13 = z11;
                TimedValue timedValue2222 = new TimedValue(Result.m15023boximpl(obj5222), TimeSource.Monotonic.ValueTimeMark.m16511elapsedNowUwyO8pc(j2), null);
                value = ((Result) timedValue2222.component1()).getValue();
                long duration222 = timedValue2222.getDuration();
                SendDiagnosticEvent sendDiagnosticEvent2222 = androidHandleGatewayAdResponse.sendDiagnosticEvent;
                if (Result.m15031isSuccessimpl(value)) {
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2222, diagnosticEventType2, Boxing.boxDouble(Duration.m16427toDoubleimpl(duration222, DurationUnit.MILLISECONDS)), (Map) null, (Map) null, adObject9, (Integer) null, (ByteString) null, 108, (Object) null);
                AdObject adObject14222 = adObject9;
                Object value2222 = ((Result) timedValue2222.getValue()).getValue();
                ResultKt.throwOnFailure(value2222);
                AndroidWebViewContainer androidWebViewContainer222 = (AndroidWebViewContainer) value2222;
                WebViewBridge webViewBridgeInvoke222 = androidHandleGatewayAdResponse.getWebViewBridge.invoke(androidWebViewContainer222, androidHandleGatewayAdResponse.adPlayerScope);
                objectRef9.element = androidHandleGatewayAdResponse.getAdPlayer.invoke(webViewBridgeInvoke222, androidWebViewContainer222, adObject14222, diagnosticAdType6);
                AdObject adObjectCopy$default222 = AdObject.copy$default(adObject14222, adObject14222.getAdScope(), null, null, null, false, null, (AdPlayer) objectRef9.element, null, null, false, null, null, null, null, null, null, adObject14222.getWebViewLessLoadingRequiredData(), 65470, null);
                FlowKt.launchIn(FlowKt.onEach(androidHandleGatewayAdResponse.deviceInfoRepository.getAllowedPii(), new AnonymousClass2(objectRef9, null)), ((AdPlayer) objectRef9.element).getScope());
                long jM16506markNowz9LOYto3222 = TimeSource.Monotonic.INSTANCE.m16506markNowz9LOYto();
                SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_STARTED_AD_VIEWER, (Double) null, (Map) null, (Map) null, adObjectCopy$default222, (Integer) null, (ByteString) null, 110, (Object) null);
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer222 = androidHandleGatewayAdResponse.getHandleInvocationsFromAdViewer;
                ByteString adData222 = adResponse2.getAdData();
                obj2 = obj;
                Intrinsics.checkNotNullExpressionValue(adData222, "getAdData(...)");
                String base64$default222 = ProtobufExtensionsKt.toBase64$default(adData222, false, 1, null);
                Intrinsics.checkNotNull(str10);
                ByteString adDataRefreshToken222 = adResponse2.getAdDataRefreshToken();
                Intrinsics.checkNotNullExpressionValue(adDataRefreshToken222, "getAdDataRefreshToken(...)");
                WebViewConfiguration webViewConfiguration11222 = webViewConfiguration7;
                webViewBridgeInvoke222.setExposedFunctions(handleInvocationsFromAdViewer222.invoke(base64$default222, ProtobufExtensionsKt.toBase64$default(adDataRefreshToken222, false, 1, null), str10, adObjectCopy$default222));
                if (z13) {
                }
                String str17222 = str9;
                c594212.L$0 = unityAdsLoadOptions6;
                c594212.L$1 = byteString3;
                c594212.L$2 = adResponse2;
                c594212.L$3 = str12;
                c594212.L$4 = objectRef9;
                c594212.L$5 = webViewConfiguration11222;
                coroutineScope5 = coroutineScope8222;
                c594212.L$6 = coroutineScope5;
                c594212.L$7 = adObjectCopy$default222;
                c594212.L$8 = null;
                c594212.L$9 = null;
                c594212.L$10 = null;
                c594212.I$0 = r38222 == true ? 1 : 0;
                j4 = jM16506markNowz9LOYto3222;
                c594212.J$0 = j4;
                c594212.label = 6;
                objLoadUrl = androidHandleGatewayAdResponse.loadUrl(adObject14222, str17222, androidWebViewContainer222, c594212);
                coroutine_suspended = obj2;
                if (objLoadUrl != coroutine_suspended) {
                }
                break;
            case 6:
                long j5 = c594213.J$0;
                i4 = c594213.I$0;
                adObject11 = (AdObject) c594213.L$7;
                coroutineScope5 = (CoroutineScope) c594213.L$6;
                WebViewConfiguration webViewConfiguration14 = (WebViewConfiguration) c594213.L$5;
                Ref.ObjectRef objectRef13 = (Ref.ObjectRef) c594213.L$4;
                str12 = (String) c594213.L$3;
                AdResponseOuterClass.AdResponse adResponse9 = (AdResponseOuterClass.AdResponse) c594213.L$2;
                ByteString byteString13 = (ByteString) c594213.L$1;
                UnityAdsLoadOptions unityAdsLoadOptions13 = (UnityAdsLoadOptions) c594213.L$0;
                ResultKt.throwOnFailure(obj3);
                unityAdsLoadOptions7 = unityAdsLoadOptions13;
                j4 = j5;
                webViewConfiguration9 = webViewConfiguration14;
                objectRef2 = objectRef13;
                byteString3 = byteString13;
                c594212 = c594213;
                adResponse2 = adResponse9;
                Flow<LoadEvent> onLoadEvent2 = ((AdPlayer) objectRef2.element).getOnLoadEvent();
                c594212.L$0 = unityAdsLoadOptions7;
                c594212.L$1 = byteString3;
                c594212.L$2 = adResponse2;
                c594212.L$3 = str12;
                c594212.L$4 = objectRef2;
                c594212.L$5 = webViewConfiguration9;
                c594212.L$6 = coroutineScope5;
                c594212.L$7 = adObject11;
                c594212.I$0 = i4;
                c594212.J$0 = j4;
                c594212.label = 7;
                objSingle = FlowKt.single(onLoadEvent2, c594212);
                if (objSingle != coroutine_suspended) {
                }
                break;
            case 7:
                long j6 = c594213.J$0;
                i4 = c594213.I$0;
                adObject11 = (AdObject) c594213.L$7;
                coroutineScope5 = (CoroutineScope) c594213.L$6;
                WebViewConfiguration webViewConfiguration15 = (WebViewConfiguration) c594213.L$5;
                Ref.ObjectRef objectRef14 = (Ref.ObjectRef) c594213.L$4;
                str12 = (String) c594213.L$3;
                AdResponseOuterClass.AdResponse adResponse10 = (AdResponseOuterClass.AdResponse) c594213.L$2;
                ByteString byteString14 = (ByteString) c594213.L$1;
                UnityAdsLoadOptions unityAdsLoadOptions14 = (UnityAdsLoadOptions) c594213.L$0;
                ResultKt.throwOnFailure(obj3);
                objectRef2 = objectRef14;
                unityAdsLoadOptions8 = unityAdsLoadOptions14;
                j4 = j6;
                webViewConfiguration10 = webViewConfiguration15;
                byteString3 = byteString14;
                c594212 = c594213;
                adResponse2 = adResponse10;
                objectRef9 = objectRef2;
                adObject10 = adObject11;
                loadEvent = (LoadEvent) obj3;
                unityAdsLoadOptions6 = unityAdsLoadOptions8;
                webViewConfiguration8 = webViewConfiguration10;
                j3 = j4;
                if (loadEvent instanceof LoadEvent.Error) {
                }
                nonCancellable = NonCancellable.INSTANCE;
                anonymousClass5 = androidHandleGatewayAdResponse.new AnonymousClass5(e, byteString3, adResponse2, objectRef2, null);
                c594212.L$0 = e;
                c594212.L$1 = null;
                c594212.L$2 = null;
                c594212.L$3 = null;
                c594212.L$4 = null;
                c594212.L$5 = null;
                c594212.L$6 = null;
                c594212.L$7 = null;
                c594212.L$8 = null;
                c594212.L$9 = null;
                c594212.L$10 = null;
                c594212.label = 9;
                if (BuildersKt.withContext(nonCancellable, anonymousClass5, c594212) == coroutine_suspended) {
                }
                break;
            case 8:
                loadEvent2 = (LoadEvent) c594213.L$3;
                objectRef2 = (Ref.ObjectRef) c594213.L$2;
                AdResponseOuterClass.AdResponse adResponse11 = (AdResponseOuterClass.AdResponse) c594213.L$1;
                byteString9 = (ByteString) c594213.L$0;
                try {
                    ResultKt.throwOnFailure(obj3);
                    c594212 = c594213;
                    adResponse2 = adResponse11;
                    return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), null, 36, null);
                } catch (CancellationException e34) {
                    e = e34;
                    byteString3 = byteString9;
                    c594212 = c594213;
                    adResponse2 = adResponse11;
                }
                break;
            case 9:
                cancellationException = (CancellationException) c594213.L$0;
                ResultKt.throwOnFailure(obj3);
                cause = cancellationException.getCause();
                if (cause != null) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lgatewayprotocol/v1/AllowedPiiOuterClass$AllowedPii;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$2", f = "AndroidHandleGatewayAdResponse.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<AllowedPiiOuterClass.AllowedPii, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<AdPlayer> $adPlayer;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Ref.ObjectRef<AdPlayer> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$adPlayer = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$adPlayer, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AllowedPiiOuterClass.AllowedPii allowedPii, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(allowedPii, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AllowedPiiOuterClass.AllowedPii allowedPii = (AllowedPiiOuterClass.AllowedPii) this.L$0;
                AdPlayer adPlayer = this.$adPlayer.element;
                byte[] byteArray = allowedPii.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                this.label = 1;
                if (adPlayer.onAllowedPiiChange(byteArray, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$3", f = "AndroidHandleGatewayAdResponse.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<AdPlayer> $adPlayer;
        final /* synthetic */ LoadEvent $loadEvent;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(LoadEvent loadEvent, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, Ref.ObjectRef<AdPlayer> objectRef, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$loadEvent = loadEvent;
            this.$opportunityId = byteString;
            this.$response = adResponse;
            this.$adPlayer = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass3(this.$loadEvent, this.$opportunityId, this.$response, this.$adPlayer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (AndroidHandleGatewayAdResponse.this.cleanup(new Error(((LoadEvent.Error) this.$loadEvent).getMessage()), this.$opportunityId, this.$response, this.$adPlayer.element, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$4, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$4", f = "AndroidHandleGatewayAdResponse.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WebViewConfiguration $webviewConfiguration;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(WebViewConfiguration webViewConfiguration, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$webviewConfiguration = webViewConfiguration;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass4(this.$webviewConfiguration, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (AndroidHandleGatewayAdResponse.this.cacheWebViewAssets.invoke(this.$webviewConfiguration, true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$5, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$5", f = "AndroidHandleGatewayAdResponse.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<AdPlayer> $adPlayer;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        final /* synthetic */ CancellationException $t;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(CancellationException cancellationException, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, Ref.ObjectRef<AdPlayer> objectRef, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$t = cancellationException;
            this.$opportunityId = byteString;
            this.$response = adResponse;
            this.$adPlayer = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass5(this.$t, this.$opportunityId, this.$response, this.$adPlayer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (AndroidHandleGatewayAdResponse.this.cleanup(this.$t, this.$opportunityId, this.$response, this.$adPlayer.element, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadUrl(AdObject adObject, String str, WebViewContainer webViewContainer, Continuation<? super Unit> continuation) {
        C59431 c59431;
        Throwable th;
        AdObject adObject2;
        long j;
        Object objM15024constructorimpl;
        if (continuation instanceof C59431) {
            c59431 = (C59431) continuation;
            if ((c59431.label & Integer.MIN_VALUE) != 0) {
                c59431.label -= Integer.MIN_VALUE;
            } else {
                c59431 = new C59431(continuation);
            }
        }
        Object obj = c59431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c59431.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long jM16506markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m16506markNowz9LOYto();
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = this;
                c59431.L$0 = adObject;
                c59431.J$0 = jM16506markNowz9LOYto;
                c59431.label = 1;
                if (webViewContainer.loadUrl(str, c59431) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                adObject2 = adObject;
                j = jM16506markNowz9LOYto;
            } catch (Throwable th2) {
                th = th2;
                adObject2 = adObject;
                j = jM16506markNowz9LOYto;
                Result.Companion companion2 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c59431.J$0;
            adObject2 = (AdObject) c59431.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th3) {
                th = th3;
                Result.Companion companion22 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
        }
        objM15024constructorimpl = Result.m15024constructorimpl(Unit.INSTANCE);
        AdObject adObject3 = adObject2;
        TimedValue timedValue = new TimedValue(Result.m15023boximpl(objM15024constructorimpl), TimeSource.Monotonic.ValueTimeMark.m16511elapsedNowUwyO8pc(j), null);
        Object value = ((Result) timedValue.component1()).getValue();
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, Result.m15031isSuccessimpl(value) ? DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_FILE_SUCCESS_TIME : DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_FILE_FAILURE_TIME, Boxing.boxDouble(Duration.m16427toDoubleimpl(timedValue.getDuration(), DurationUnit.MILLISECONDS)), (Map) null, (Map) null, adObject3, (Integer) null, (ByteString) null, 108, (Object) null);
        ResultKt.throwOnFailure(value);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a8, code lost:
    
        if (r14.destroy(r9) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object cleanup(Throwable th, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, AdPlayer adPlayer, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        String message;
        AdPlayer adPlayer2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object obj = anonymousClass12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass12.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OperativeEventErrorDataKt.Dsl.Companion companion = OperativeEventErrorDataKt.Dsl.INSTANCE;
            OperativeEventRequestOuterClass.OperativeEventErrorData.Builder builderNewBuilder = OperativeEventRequestOuterClass.OperativeEventErrorData.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
            OperativeEventErrorDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
            dsl_create.setErrorType(OperativeEventRequestOuterClass.OperativeEventErrorType.OPERATIVE_EVENT_ERROR_TYPE_UNSPECIFIED);
            Throwable cause = th.getCause();
            if ((cause == null || (message = cause.getMessage()) == null) && (message = th.getMessage()) == null) {
                message = "";
            }
            dsl_create.setMessage(message);
            OperativeEventRequestOuterClass.OperativeEventErrorData operativeEventErrorData_build = dsl_create._build();
            GetOperativeEventApi getOperativeEventApi = this.getOperativeEventApi;
            OperativeEventRequestOuterClass.OperativeEventType operativeEventType = OperativeEventRequestOuterClass.OperativeEventType.OPERATIVE_EVENT_TYPE_LOAD_ERROR;
            ByteString trackingToken = adResponse.getTrackingToken();
            Intrinsics.checkNotNullExpressionValue(trackingToken, "getTrackingToken(...)");
            ByteString byteString2 = operativeEventErrorData_build.toByteString();
            Intrinsics.checkNotNullExpressionValue(byteString2, "toByteString(...)");
            adPlayer2 = adPlayer;
            anonymousClass12.L$0 = adPlayer2;
            anonymousClass12.label = 1;
            if (GetOperativeEventApi.invoke$default(getOperativeEventApi, operativeEventType, byteString, trackingToken, byteString2, null, null, anonymousClass12, 48, null) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        adPlayer2 = (AdPlayer) anonymousClass12.L$0;
        ResultKt.throwOnFailure(obj);
        if (adPlayer2 == null) {
            return Unit.INSTANCE;
        }
        anonymousClass12.L$0 = null;
        anonymousClass12.label = 2;
    }
}
