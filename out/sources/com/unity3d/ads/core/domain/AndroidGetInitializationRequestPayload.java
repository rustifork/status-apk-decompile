package com.unity3d.ads.core.domain;

import com.amazon.a.a.o.b.f;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.core.configuration.MediationInitBlobMetadataReader;
import com.unity3d.ads.core.data.datasource.GoogleAppIdDataSource;
import com.unity3d.ads.core.data.datasource.InstallReferrerDataSource;
import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.LegacyUserConsentRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import gatewayprotocol.v1.ClientInfoOuterClass;
import gatewayprotocol.v1.InitializationDeviceInfoKt;
import gatewayprotocol.v1.InitializationRequestKt;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import org.json.JSONException;

/* JADX INFO: compiled from: AndroidGetInitializationRequestPayload.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u0013H\u0096B¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetInitializationRequestPayload;", "Lcom/unity3d/ads/core/domain/GetInitializationRequestPayload;", "getClientInfo", "Lcom/unity3d/ads/core/domain/GetClientInfo;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "legacyUserConsentRepository", "Lcom/unity3d/ads/core/data/repository/LegacyUserConsentRepository;", "mediationInitBlobMetadataReader", "Lcom/unity3d/ads/core/configuration/MediationInitBlobMetadataReader;", "installReferrerDataSource", "Lcom/unity3d/ads/core/data/datasource/InstallReferrerDataSource;", "googleAppIdDataSource", "Lcom/unity3d/ads/core/data/datasource/GoogleAppIdDataSource;", "<init>", "(Lcom/unity3d/ads/core/domain/GetClientInfo;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/LegacyUserConsentRepository;Lcom/unity3d/ads/core/configuration/MediationInitBlobMetadataReader;Lcom/unity3d/ads/core/data/datasource/InstallReferrerDataSource;Lcom/unity3d/ads/core/data/datasource/GoogleAppIdDataSource;)V", "invoke", "Lgatewayprotocol/v1/InitializationRequestOuterClass$InitializationRequest;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidGetInitializationRequestPayload implements GetInitializationRequestPayload {
    private static final String BLOB_EXTRA_KEY = "uads_init_blob";
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetClientInfo getClientInfo;
    private final GoogleAppIdDataSource googleAppIdDataSource;
    private final InstallReferrerDataSource installReferrerDataSource;
    private final LegacyUserConsentRepository legacyUserConsentRepository;
    private final MediationInitBlobMetadataReader mediationInitBlobMetadataReader;
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidGetInitializationRequestPayload.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload", f = "AndroidGetInitializationRequestPayload.kt", i = {0, 1, 2, 2, 3, 3, 4, 5, 6, 7, 8, 9}, l = {29, 30, 38, 39, 51, 56, 61, 66, 81, 105}, m = "invoke", n = {"$this$invoke_u24lambda_u2413", "$this$invoke_u24lambda_u2413", "$this$invoke_u24lambda_u2413", "$this$invoke_u24lambda_u2413_u24lambda_u242", "$this$invoke_u24lambda_u2413", "$this$invoke_u24lambda_u2413_u24lambda_u242", "$this$invoke_u24lambda_u2413", "$this$invoke_u24lambda_u2413", "$this$invoke_u24lambda_u2413", "$this$invoke_u24lambda_u2413", "$this$invoke_u24lambda_u2413", "$this$invoke_u24lambda_u2413"}, s = {"L$1", "L$1", "L$1", "L$4", "L$1", "L$4", "L$1", "L$1", "L$1", "L$1", "L$1", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidGetInitializationRequestPayload.this.invoke(this);
        }
    }

    public AndroidGetInitializationRequestPayload(GetClientInfo getClientInfo, SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository, LegacyUserConsentRepository legacyUserConsentRepository, MediationInitBlobMetadataReader mediationInitBlobMetadataReader, InstallReferrerDataSource installReferrerDataSource, GoogleAppIdDataSource googleAppIdDataSource) {
        Intrinsics.checkNotNullParameter(getClientInfo, "getClientInfo");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(deviceInfoRepository, "deviceInfoRepository");
        Intrinsics.checkNotNullParameter(legacyUserConsentRepository, "legacyUserConsentRepository");
        Intrinsics.checkNotNullParameter(mediationInitBlobMetadataReader, "mediationInitBlobMetadataReader");
        Intrinsics.checkNotNullParameter(installReferrerDataSource, "installReferrerDataSource");
        Intrinsics.checkNotNullParameter(googleAppIdDataSource, "googleAppIdDataSource");
        this.getClientInfo = getClientInfo;
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.legacyUserConsentRepository = legacyUserConsentRepository;
        this.mediationInitBlobMetadataReader = mediationInitBlobMetadataReader;
        this.installReferrerDataSource = installReferrerDataSource;
        this.googleAppIdDataSource = googleAppIdDataSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02a1 A[PHI: r1 r4 r5
      0x02a1: PHI (r1v75 java.lang.Object) = (r1v74 java.lang.Object), (r1v1 java.lang.Object) binds: [B:61:0x029d, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x02a1: PHI (r4v29 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r4v26 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r4v31 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:61:0x029d, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x02a1: PHI (r5v13 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r5v10 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r5v15 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:61:0x029d, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02c3 A[PHI: r1 r4 r5
      0x02c3: PHI (r1v79 java.lang.Object) = (r1v78 java.lang.Object), (r1v1 java.lang.Object) binds: [B:70:0x02bf, B:15:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x02c3: PHI (r4v32 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r4v29 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r4v34 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:70:0x02bf, B:15:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x02c3: PHI (r5v16 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r5v13 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r5v18 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:70:0x02bf, B:15:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02e0 A[PHI: r1 r4 r5
      0x02e0: PHI (r1v83 java.lang.Object) = (r1v82 java.lang.Object), (r1v1 java.lang.Object) binds: [B:76:0x02dc, B:14:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x02e0: PHI (r4v35 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r4v32 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r4v37 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:76:0x02dc, B:14:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x02e0: PHI (r5v19 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r5v16 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r5v21 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:76:0x02dc, B:14:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0326 A[PHI: r1 r4 r5
      0x0326: PHI (r1v95 java.lang.Object) = (r1v92 java.lang.Object), (r1v1 java.lang.Object) binds: [B:91:0x0322, B:13:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0326: PHI (r4v38 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r4v35 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r4v40 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:91:0x0322, B:13:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0326: PHI (r5v22 gatewayprotocol.v1.InitializationRequestKt$Dsl) = (r5v19 gatewayprotocol.v1.InitializationRequestKt$Dsl), (r5v24 gatewayprotocol.v1.InitializationRequestKt$Dsl) binds: [B:91:0x0322, B:13:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0333  */
    @Override // com.unity3d.ads.core.domain.GetInitializationRequestPayload
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(Continuation<? super InitializationRequestOuterClass.InitializationRequest> continuation) throws JSONException {
        AnonymousClass1 anonymousClass1;
        InitializationRequestKt.Dsl dsl_create;
        InitializationRequestKt.Dsl dsl;
        InitializationRequestKt.Dsl dsl2;
        InitializationRequestKt.Dsl dsl3;
        String analyticsUserId;
        InitializationDeviceInfoKt.Dsl dsl_create2;
        InitializationDeviceInfoKt.Dsl dsl4;
        InitializationRequestKt.Dsl dsl5;
        InitializationRequestKt.Dsl dsl6;
        InitializationDeviceInfoKt.Dsl dsl7;
        InitializationDeviceInfoKt.Dsl dsl8;
        final InitializationRequestKt.Dsl dsl9;
        InitializationRequestKt.Dsl dsl10;
        ByteString byteString;
        String str;
        String str2;
        ByteString byteString2;
        ByteString byteString3;
        String legacyFlowUserConsent;
        String unityInstallationId;
        String unityMegaSessionId;
        String str3;
        String str4;
        InitializationConfigurationInternal initializationConfiguration;
        InitializationRequestKt.Dsl dsl11;
        InitializationRequestKt.Dsl dsl12;
        ByteString byteStringUtf8;
        Map<String, String> extras;
        Map mutableMap;
        String str5;
        ByteString byteStringUtf82;
        String userIdentifier;
        String googleAppId;
        InitializationRequestOuterClass.InstallReferrer installReferrer;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object obj = null;
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(objInvoke);
                InitializationRequestKt.Dsl.Companion companion = InitializationRequestKt.Dsl.INSTANCE;
                InitializationRequestOuterClass.InitializationRequest.Builder builderNewBuilder = InitializationRequestOuterClass.InitializationRequest.newBuilder();
                Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
                dsl_create = companion._create(builderNewBuilder);
                Storage storage = StorageManager.getStorage(StorageManager.StorageType.PRIVATE);
                if (storage.readStorage()) {
                    Object obj2 = storage.get("configuration.hasInitialized");
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    boolean z = bool != null ? bool.booleanValue() : false;
                    dsl_create.setIsFirstInit(!z);
                    GetClientInfo getClientInfo = this.getClientInfo;
                    anonymousClass1.L$0 = dsl_create;
                    anonymousClass1.L$1 = dsl_create;
                    anonymousClass1.L$2 = dsl_create;
                    anonymousClass1.label = 1;
                    objInvoke = getClientInfo.invoke(anonymousClass1);
                    if (objInvoke != coroutine_suspended) {
                        dsl = dsl_create;
                        dsl2 = dsl;
                        dsl_create.setClientInfo((ClientInfoOuterClass.ClientInfo) objInvoke);
                        DeviceInfoRepository deviceInfoRepository = this.deviceInfoRepository;
                        anonymousClass1.L$0 = dsl2;
                        anonymousClass1.L$1 = dsl;
                        anonymousClass1.L$2 = dsl;
                        anonymousClass1.label = 2;
                        objInvoke = deviceInfoRepository.getIdfi(anonymousClass1);
                        if (objInvoke != coroutine_suspended) {
                            dsl3 = dsl;
                            dsl3.setIdfi((String) objInvoke);
                            analyticsUserId = this.deviceInfoRepository.getAnalyticsUserId();
                            if (analyticsUserId != null) {
                                dsl.setAnalyticsUserId(analyticsUserId);
                            }
                            dsl.setSessionId(this.sessionRepository.getSessionId());
                            InitializationDeviceInfoKt.Dsl.Companion companion2 = InitializationDeviceInfoKt.Dsl.INSTANCE;
                            InitializationRequestOuterClass.InitializationDeviceInfo.Builder builderNewBuilder2 = InitializationRequestOuterClass.InitializationDeviceInfo.newBuilder();
                            Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder(...)");
                            dsl_create2 = companion2._create(builderNewBuilder2);
                            dsl_create2.setBundleId(this.deviceInfoRepository.getAppName());
                            dsl_create2.setDeviceModel(this.deviceInfoRepository.getModel());
                            dsl_create2.setDeviceMake(this.deviceInfoRepository.getManufacturer());
                            dsl_create2.setOsVersion(this.deviceInfoRepository.getOsVersion());
                            DeviceInfoRepository deviceInfoRepository2 = this.deviceInfoRepository;
                            anonymousClass1.L$0 = dsl2;
                            anonymousClass1.L$1 = dsl;
                            anonymousClass1.L$2 = dsl_create2;
                            anonymousClass1.L$3 = dsl;
                            anonymousClass1.L$4 = dsl_create2;
                            anonymousClass1.L$5 = dsl_create2;
                            anonymousClass1.label = 3;
                            objInvoke = deviceInfoRepository2.staticDeviceInfo(anonymousClass1);
                            if (objInvoke != coroutine_suspended) {
                                dsl4 = dsl_create2;
                                dsl5 = dsl;
                                dsl6 = dsl2;
                                dsl7 = dsl4;
                                dsl_create2.setTotalDiskSpace(((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke).getTotalDiskSpace());
                                DeviceInfoRepository deviceInfoRepository3 = this.deviceInfoRepository;
                                anonymousClass1.L$0 = dsl6;
                                anonymousClass1.L$1 = dsl5;
                                anonymousClass1.L$2 = dsl7;
                                anonymousClass1.L$3 = dsl;
                                anonymousClass1.L$4 = dsl4;
                                anonymousClass1.L$5 = dsl4;
                                anonymousClass1.label = 4;
                                objInvoke = deviceInfoRepository3.staticDeviceInfo(anonymousClass1);
                                if (objInvoke != coroutine_suspended) {
                                    dsl8 = dsl4;
                                    dsl8.setTotalRamMemory(((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke).getTotalRamMemory());
                                    dsl4.setCurrentUiTheme(this.deviceInfoRepository.getCurrentUiTheme());
                                    String networkOperator = this.deviceInfoRepository.getDynamicDeviceInfo().getNetworkOperator();
                                    Intrinsics.checkNotNullExpressionValue(networkOperator, "getNetworkOperator(...)");
                                    dsl4.setNetworkOperator(networkOperator);
                                    dsl4.setBatteryLevel(this.deviceInfoRepository.getDynamicDeviceInfo().getBatteryLevel());
                                    dsl4.setBatteryStatus(this.deviceInfoRepository.getDynamicDeviceInfo().getBatteryStatus());
                                    dsl4.setSystemBootTime(this.deviceInfoRepository.getSystemBootTime());
                                    String language = this.deviceInfoRepository.getDynamicDeviceInfo().getLanguage();
                                    Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
                                    dsl4.setLanguage(language);
                                    dsl4.setLocalList(CollectionsKt.joinToString$default(this.deviceInfoRepository.getLocaleList(), f.f4369a, null, null, 0, null, null, 62, null));
                                    dsl4.setConnectionType(this.deviceInfoRepository.getConnectionTypeStr());
                                    String bundleVersion = this.deviceInfoRepository.cachedStaticDeviceInfo().getBundleVersion();
                                    Intrinsics.checkNotNullExpressionValue(bundleVersion, "getBundleVersion(...)");
                                    dsl4.setBundleVersion(bundleVersion);
                                    dsl.setDeviceInfo(dsl7._build());
                                    DeviceInfoRepository deviceInfoRepository4 = this.deviceInfoRepository;
                                    anonymousClass1.L$0 = dsl6;
                                    anonymousClass1.L$1 = dsl5;
                                    anonymousClass1.L$2 = null;
                                    anonymousClass1.L$3 = null;
                                    anonymousClass1.L$4 = null;
                                    anonymousClass1.L$5 = null;
                                    anonymousClass1.label = 5;
                                    objInvoke = deviceInfoRepository4.getAuidByteString(anonymousClass1);
                                    if (objInvoke != coroutine_suspended) {
                                        dsl9 = dsl5;
                                        dsl10 = dsl6;
                                        byteString = (ByteString) objInvoke;
                                        if (byteString != null) {
                                            dsl9.setAuid(byteString);
                                        }
                                        DeviceInfoRepository deviceInfoRepository5 = this.deviceInfoRepository;
                                        anonymousClass1.L$0 = dsl10;
                                        anonymousClass1.L$1 = dsl9;
                                        anonymousClass1.label = 6;
                                        objInvoke = deviceInfoRepository5.getAuidString(anonymousClass1);
                                        if (objInvoke != coroutine_suspended) {
                                            str = (String) objInvoke;
                                            str2 = str;
                                            if (str2 != null && str2.length() != 0) {
                                                dsl9.setAuidString(str);
                                            }
                                            SessionRepository sessionRepository = this.sessionRepository;
                                            anonymousClass1.L$0 = dsl10;
                                            anonymousClass1.L$1 = dsl9;
                                            anonymousClass1.label = 7;
                                            objInvoke = sessionRepository.getPrivacy(anonymousClass1);
                                            if (objInvoke != coroutine_suspended) {
                                                byteString2 = (ByteString) objInvoke;
                                                if (!byteString2.isEmpty()) {
                                                    dsl9.setPrivacy(byteString2);
                                                }
                                                SessionRepository sessionRepository2 = this.sessionRepository;
                                                anonymousClass1.L$0 = dsl10;
                                                anonymousClass1.L$1 = dsl9;
                                                anonymousClass1.label = 8;
                                                objInvoke = sessionRepository2.getGatewayCache(anonymousClass1);
                                                if (objInvoke != coroutine_suspended) {
                                                    byteString3 = (ByteString) objInvoke;
                                                    if (!byteString3.isEmpty()) {
                                                        dsl9.setCache(byteString3);
                                                    }
                                                    legacyFlowUserConsent = this.legacyUserConsentRepository.getLegacyFlowUserConsent();
                                                    if (legacyFlowUserConsent != null) {
                                                        dsl9.setLegacyFlowUserConsent(legacyFlowUserConsent);
                                                    }
                                                    unityInstallationId = this.sessionRepository.getUnityInstallationId();
                                                    if (unityInstallationId != null) {
                                                        dsl9.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                                                    }
                                                    unityMegaSessionId = this.sessionRepository.getUnityMegaSessionId();
                                                    if (unityMegaSessionId != null) {
                                                        dsl9.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                                                    }
                                                    DeviceInfoRepository deviceInfoRepository6 = this.deviceInfoRepository;
                                                    anonymousClass1.L$0 = dsl10;
                                                    anonymousClass1.L$1 = dsl9;
                                                    anonymousClass1.label = 9;
                                                    objInvoke = deviceInfoRepository6.getUnityBuildGuid(anonymousClass1);
                                                    if (objInvoke != coroutine_suspended) {
                                                        str3 = (String) objInvoke;
                                                        if (str3 != null || str3.length() == 0) {
                                                            objInvoke = null;
                                                        }
                                                        str4 = (String) objInvoke;
                                                        if (str4 != null) {
                                                            dsl9.setUnityBuildGuid(str4);
                                                        }
                                                        initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
                                                        if (initializationConfiguration != null && (extras = initializationConfiguration.getExtras()) != null && (mutableMap = MapsKt.toMutableMap(extras)) != null) {
                                                            str5 = (String) mutableMap.remove(BLOB_EXTRA_KEY);
                                                            if (str5 != null && (byteStringUtf82 = ByteStringsKt.toByteStringUtf8(str5)) != null) {
                                                                new MutablePropertyReference0Impl(dsl9) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                                                                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                                                                    public Object get() {
                                                                        return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                                                    }

                                                                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                                                                    public void set(Object obj3) {
                                                                        ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                                                                    }
                                                                }.set(byteStringUtf82);
                                                            }
                                                            dsl9.putAllExtras(dsl9.getExtrasMap(), mutableMap);
                                                        }
                                                        if (!dsl9.hasUadsInitBlob()) {
                                                            MediationInitBlobMetadataReader mediationInitBlobMetadataReader = this.mediationInitBlobMetadataReader;
                                                            Object obj3 = mediationInitBlobMetadataReader.getJsonStorage().get(mediationInitBlobMetadataReader.getKey());
                                                            if (obj3 != null) {
                                                                if (!(obj3 != null ? obj3 instanceof String : true)) {
                                                                    obj3 = null;
                                                                }
                                                                if (obj3 != null) {
                                                                    obj = obj3;
                                                                }
                                                            }
                                                            String str6 = (String) obj;
                                                            if (str6 != null && (byteStringUtf8 = ByteStringsKt.toByteStringUtf8(str6)) != null) {
                                                                new MutablePropertyReference0Impl(dsl9) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                                                                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                                                                    public Object get() {
                                                                        return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                                                    }

                                                                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                                                                    public void set(Object obj4) {
                                                                        ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj4);
                                                                    }
                                                                }.set(byteStringUtf8);
                                                            }
                                                        }
                                                        if (dsl9.getIsFirstInit()) {
                                                            InstallReferrerDataSource installReferrerDataSource = this.installReferrerDataSource;
                                                            anonymousClass1.L$0 = dsl10;
                                                            anonymousClass1.L$1 = dsl9;
                                                            anonymousClass1.label = 10;
                                                            objInvoke = installReferrerDataSource.invoke(anonymousClass1);
                                                            if (objInvoke != coroutine_suspended) {
                                                                dsl11 = dsl9;
                                                                dsl12 = dsl10;
                                                                installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke;
                                                                if (installReferrer != null) {
                                                                    dsl11.setInstallReferrer(installReferrer);
                                                                }
                                                                dsl10 = dsl12;
                                                                dsl9 = dsl11;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl9.setExternalUserIdentifier(userIdentifier);
                }
                if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId() && (googleAppId = this.googleAppIdDataSource.getGoogleAppId()) != null) {
                    dsl9.setGoogleAppId(googleAppId);
                }
                return dsl10._build();
            case 1:
                dsl_create = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl2 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                dsl_create.setClientInfo((ClientInfoOuterClass.ClientInfo) objInvoke);
                DeviceInfoRepository deviceInfoRepository7 = this.deviceInfoRepository;
                anonymousClass1.L$0 = dsl2;
                anonymousClass1.L$1 = dsl;
                anonymousClass1.L$2 = dsl;
                anonymousClass1.label = 2;
                objInvoke = deviceInfoRepository7.getIdfi(anonymousClass1);
                if (objInvoke != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                dsl3 = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl2 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                dsl3.setIdfi((String) objInvoke);
                analyticsUserId = this.deviceInfoRepository.getAnalyticsUserId();
                if (analyticsUserId != null) {
                }
                dsl.setSessionId(this.sessionRepository.getSessionId());
                InitializationDeviceInfoKt.Dsl.Companion companion22 = InitializationDeviceInfoKt.Dsl.INSTANCE;
                InitializationRequestOuterClass.InitializationDeviceInfo.Builder builderNewBuilder22 = InitializationRequestOuterClass.InitializationDeviceInfo.newBuilder();
                Intrinsics.checkNotNullExpressionValue(builderNewBuilder22, "newBuilder(...)");
                dsl_create2 = companion22._create(builderNewBuilder22);
                dsl_create2.setBundleId(this.deviceInfoRepository.getAppName());
                dsl_create2.setDeviceModel(this.deviceInfoRepository.getModel());
                dsl_create2.setDeviceMake(this.deviceInfoRepository.getManufacturer());
                dsl_create2.setOsVersion(this.deviceInfoRepository.getOsVersion());
                DeviceInfoRepository deviceInfoRepository22 = this.deviceInfoRepository;
                anonymousClass1.L$0 = dsl2;
                anonymousClass1.L$1 = dsl;
                anonymousClass1.L$2 = dsl_create2;
                anonymousClass1.L$3 = dsl;
                anonymousClass1.L$4 = dsl_create2;
                anonymousClass1.L$5 = dsl_create2;
                anonymousClass1.label = 3;
                objInvoke = deviceInfoRepository22.staticDeviceInfo(anonymousClass1);
                if (objInvoke != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 3:
                dsl_create2 = (InitializationDeviceInfoKt.Dsl) anonymousClass1.L$5;
                dsl4 = (InitializationDeviceInfoKt.Dsl) anonymousClass1.L$4;
                dsl = (InitializationRequestKt.Dsl) anonymousClass1.L$3;
                dsl7 = (InitializationDeviceInfoKt.Dsl) anonymousClass1.L$2;
                dsl5 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl6 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                dsl_create2.setTotalDiskSpace(((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke).getTotalDiskSpace());
                DeviceInfoRepository deviceInfoRepository32 = this.deviceInfoRepository;
                anonymousClass1.L$0 = dsl6;
                anonymousClass1.L$1 = dsl5;
                anonymousClass1.L$2 = dsl7;
                anonymousClass1.L$3 = dsl;
                anonymousClass1.L$4 = dsl4;
                anonymousClass1.L$5 = dsl4;
                anonymousClass1.label = 4;
                objInvoke = deviceInfoRepository32.staticDeviceInfo(anonymousClass1);
                if (objInvoke != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 4:
                dsl8 = (InitializationDeviceInfoKt.Dsl) anonymousClass1.L$5;
                dsl4 = (InitializationDeviceInfoKt.Dsl) anonymousClass1.L$4;
                dsl = (InitializationRequestKt.Dsl) anonymousClass1.L$3;
                dsl7 = (InitializationDeviceInfoKt.Dsl) anonymousClass1.L$2;
                dsl5 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl6 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                dsl8.setTotalRamMemory(((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke).getTotalRamMemory());
                dsl4.setCurrentUiTheme(this.deviceInfoRepository.getCurrentUiTheme());
                String networkOperator2 = this.deviceInfoRepository.getDynamicDeviceInfo().getNetworkOperator();
                Intrinsics.checkNotNullExpressionValue(networkOperator2, "getNetworkOperator(...)");
                dsl4.setNetworkOperator(networkOperator2);
                dsl4.setBatteryLevel(this.deviceInfoRepository.getDynamicDeviceInfo().getBatteryLevel());
                dsl4.setBatteryStatus(this.deviceInfoRepository.getDynamicDeviceInfo().getBatteryStatus());
                dsl4.setSystemBootTime(this.deviceInfoRepository.getSystemBootTime());
                String language2 = this.deviceInfoRepository.getDynamicDeviceInfo().getLanguage();
                Intrinsics.checkNotNullExpressionValue(language2, "getLanguage(...)");
                dsl4.setLanguage(language2);
                dsl4.setLocalList(CollectionsKt.joinToString$default(this.deviceInfoRepository.getLocaleList(), f.f4369a, null, null, 0, null, null, 62, null));
                dsl4.setConnectionType(this.deviceInfoRepository.getConnectionTypeStr());
                String bundleVersion2 = this.deviceInfoRepository.cachedStaticDeviceInfo().getBundleVersion();
                Intrinsics.checkNotNullExpressionValue(bundleVersion2, "getBundleVersion(...)");
                dsl4.setBundleVersion(bundleVersion2);
                dsl.setDeviceInfo(dsl7._build());
                DeviceInfoRepository deviceInfoRepository42 = this.deviceInfoRepository;
                anonymousClass1.L$0 = dsl6;
                anonymousClass1.L$1 = dsl5;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.label = 5;
                objInvoke = deviceInfoRepository42.getAuidByteString(anonymousClass1);
                if (objInvoke != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 5:
                dsl9 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl10 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                byteString = (ByteString) objInvoke;
                if (byteString != null) {
                }
                DeviceInfoRepository deviceInfoRepository52 = this.deviceInfoRepository;
                anonymousClass1.L$0 = dsl10;
                anonymousClass1.L$1 = dsl9;
                anonymousClass1.label = 6;
                objInvoke = deviceInfoRepository52.getAuidString(anonymousClass1);
                if (objInvoke != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 6:
                dsl9 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl10 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                str = (String) objInvoke;
                str2 = str;
                if (str2 != null) {
                    dsl9.setAuidString(str);
                }
                SessionRepository sessionRepository3 = this.sessionRepository;
                anonymousClass1.L$0 = dsl10;
                anonymousClass1.L$1 = dsl9;
                anonymousClass1.label = 7;
                objInvoke = sessionRepository3.getPrivacy(anonymousClass1);
                if (objInvoke != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 7:
                dsl9 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl10 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                byteString2 = (ByteString) objInvoke;
                if (!byteString2.isEmpty()) {
                }
                SessionRepository sessionRepository22 = this.sessionRepository;
                anonymousClass1.L$0 = dsl10;
                anonymousClass1.L$1 = dsl9;
                anonymousClass1.label = 8;
                objInvoke = sessionRepository22.getGatewayCache(anonymousClass1);
                if (objInvoke != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 8:
                dsl9 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl10 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                byteString3 = (ByteString) objInvoke;
                if (!byteString3.isEmpty()) {
                }
                legacyFlowUserConsent = this.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                }
                unityInstallationId = this.sessionRepository.getUnityInstallationId();
                if (unityInstallationId != null) {
                }
                unityMegaSessionId = this.sessionRepository.getUnityMegaSessionId();
                if (unityMegaSessionId != null) {
                }
                DeviceInfoRepository deviceInfoRepository62 = this.deviceInfoRepository;
                anonymousClass1.L$0 = dsl10;
                anonymousClass1.L$1 = dsl9;
                anonymousClass1.label = 9;
                objInvoke = deviceInfoRepository62.getUnityBuildGuid(anonymousClass1);
                if (objInvoke != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 9:
                dsl9 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl10 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                str3 = (String) objInvoke;
                if (str3 != null) {
                    if (str3 != null || str3.length() == 0) {
                    }
                    str4 = (String) objInvoke;
                    if (str4 != null) {
                    }
                    initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
                    if (initializationConfiguration != null) {
                        str5 = (String) mutableMap.remove(BLOB_EXTRA_KEY);
                        if (str5 != null) {
                            new MutablePropertyReference0Impl(dsl9) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                                public Object get() {
                                    return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                                }

                                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                                public void set(Object obj32) {
                                    ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj32);
                                }
                            }.set(byteStringUtf82);
                        }
                        dsl9.putAllExtras(dsl9.getExtrasMap(), mutableMap);
                    }
                    if (!dsl9.hasUadsInitBlob()) {
                    }
                    if (dsl9.getIsFirstInit()) {
                    }
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                }
                if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId()) {
                    dsl9.setGoogleAppId(googleAppId);
                }
                return dsl10._build();
            case 10:
                dsl11 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl12 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke;
                if (installReferrer != null) {
                }
                dsl10 = dsl12;
                dsl9 = dsl11;
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                }
                if (this.sessionRepository.getNativeConfiguration().getFeatureFlags().getCollectGoogleAppId()) {
                }
                return dsl10._build();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
