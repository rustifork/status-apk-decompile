package com.unity3d.ads.core.data.manager;

import com.facebook.appevents.internal.Constants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.protobuf.Timestamp;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.manager.TransactionEventManager;
import com.unity3d.ads.core.data.model.exception.TransactionException;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TransactionEventRepository;
import com.unity3d.ads.core.domain.billing.IsBillingClientAvailable;
import com.unity3d.ads.core.domain.billing.ProductDetailsFetcher;
import com.unity3d.ads.core.domain.billing.ProductDetailsResult;
import com.unity3d.ads.core.domain.events.GetTransactionData;
import com.unity3d.ads.core.domain.events.GetTransactionRequest;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import com.unity3d.services.store.gpbl.BillingResultResponseCode;
import com.unity3d.services.store.gpbl.bridges.BillingResultBridge;
import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.BillingClientAdapter;
import com.unity3d.services.store.gpbl.listeners.BillingInitializationListener;
import com.unity3d.services.store.gpbl.listeners.PurchasesResponseListener;
import gatewayprotocol.v1.TransactionEventRequestOuterClass;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TransactionEventManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0018\u001a\u00020\u0019H\u0086\u0002J(\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/unity3d/ads/core/data/manager/TransactionEventManager;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "billingClientAdapter", "Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingClientAdapter;", "getTransactionData", "Lcom/unity3d/ads/core/domain/events/GetTransactionData;", "getTransactionRequest", "Lcom/unity3d/ads/core/domain/events/GetTransactionRequest;", "transactionEventRepository", "Lcom/unity3d/ads/core/data/repository/TransactionEventRepository;", "iapTransactionStore", "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;", "isBillingClientAvailable", "Lcom/unity3d/ads/core/domain/billing/IsBillingClientAvailable;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "productDetailsFetcher", "Lcom/unity3d/ads/core/domain/billing/ProductDetailsFetcher;", "logger", "Lcom/unity3d/ads/core/log/Logger;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/unity3d/services/store/gpbl/bridges/billingclient/BillingClientAdapter;Lcom/unity3d/ads/core/domain/events/GetTransactionData;Lcom/unity3d/ads/core/domain/events/GetTransactionRequest;Lcom/unity3d/ads/core/data/repository/TransactionEventRepository;Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;Lcom/unity3d/ads/core/domain/billing/IsBillingClientAvailable;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/billing/ProductDetailsFetcher;Lcom/unity3d/ads/core/log/Logger;)V", "invoke", "", "onPurchasesReceived", "billingResult", "Lcom/unity3d/services/store/gpbl/bridges/BillingResultBridge;", "purchases", "", "Lcom/unity3d/services/store/gpbl/bridges/PurchaseBridge;", "transactionOrigin", "Lgatewayprotocol/v1/TransactionEventRequestOuterClass$TransactionOrigin;", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransactionEventManager {
    public static final String BILLING_SERVICE_UNAVAILABLE = "Billing client is not available";
    private static final String INAPP = "inapp";
    private static final String SUBS = "subs";
    private final BillingClientAdapter billingClientAdapter;
    private final GetTransactionData getTransactionData;
    private final GetTransactionRequest getTransactionRequest;
    private final ByteStringDataSource iapTransactionStore;
    private final IsBillingClientAvailable isBillingClientAvailable;
    private final Logger logger;
    private final ProductDetailsFetcher productDetailsFetcher;
    private final CoroutineScope scope;
    private final SessionRepository sessionRepository;
    private final TransactionEventRepository transactionEventRepository;

    public TransactionEventManager(CoroutineScope scope, BillingClientAdapter billingClientAdapter, GetTransactionData getTransactionData, GetTransactionRequest getTransactionRequest, TransactionEventRepository transactionEventRepository, ByteStringDataSource iapTransactionStore, IsBillingClientAvailable isBillingClientAvailable, SessionRepository sessionRepository, ProductDetailsFetcher productDetailsFetcher, Logger logger) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(getTransactionData, "getTransactionData");
        Intrinsics.checkNotNullParameter(getTransactionRequest, "getTransactionRequest");
        Intrinsics.checkNotNullParameter(transactionEventRepository, "transactionEventRepository");
        Intrinsics.checkNotNullParameter(iapTransactionStore, "iapTransactionStore");
        Intrinsics.checkNotNullParameter(isBillingClientAvailable, "isBillingClientAvailable");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(productDetailsFetcher, "productDetailsFetcher");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.scope = scope;
        this.billingClientAdapter = billingClientAdapter;
        this.getTransactionData = getTransactionData;
        this.getTransactionRequest = getTransactionRequest;
        this.transactionEventRepository = transactionEventRepository;
        this.iapTransactionStore = iapTransactionStore;
        this.isBillingClientAvailable = isBillingClientAvailable;
        this.sessionRepository = sessionRepository;
        this.productDetailsFetcher = productDetailsFetcher;
        this.logger = logger;
    }

    public final void invoke() {
        if (this.isBillingClientAvailable.invoke() && this.billingClientAdapter != null) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
        } else {
            Logger.DefaultImpls.trace$default(this.logger, BILLING_SERVICE_UNAVAILABLE, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: TransactionEventManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1", f = "TransactionEventManager.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionEventManager.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception e) {
                TransactionEventManager.this.logger.trace(TransactionEventManager.BILLING_SERVICE_UNAVAILABLE, e);
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!TransactionEventManager.this.billingClientAdapter.isInitialized()) {
                    final TransactionEventManager transactionEventManager = TransactionEventManager.this;
                    this.L$0 = transactionEventManager;
                    this.label = 1;
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                    cancellableContinuationImpl.initCancellability();
                    final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                    transactionEventManager.billingClientAdapter.initialize(new BillingInitializationListener() { // from class: com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1$1$1
                        private final MutableStateFlow<Boolean> hasBeenResumed = StateFlowKt.MutableStateFlow(false);

                        public final MutableStateFlow<Boolean> getHasBeenResumed() {
                            return this.hasBeenResumed;
                        }

                        private final void tryResume() {
                            Boolean value;
                            Boolean bool;
                            if (cancellableContinuationImpl2.isActive()) {
                                MutableStateFlow<Boolean> mutableStateFlow = this.hasBeenResumed;
                                do {
                                    value = mutableStateFlow.getValue();
                                    bool = value;
                                    bool.booleanValue();
                                } while (!mutableStateFlow.compareAndSet(value, true));
                                if (bool.booleanValue()) {
                                    return;
                                }
                                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl2;
                                Result.Companion companion = Result.INSTANCE;
                                cancellableContinuation.resumeWith(Result.m15024constructorimpl(Unit.INSTANCE));
                            }
                        }

                        private final void tryResumeWithException(Exception exception) {
                            Boolean value;
                            Boolean bool;
                            if (cancellableContinuationImpl2.isActive()) {
                                MutableStateFlow<Boolean> mutableStateFlow = this.hasBeenResumed;
                                do {
                                    value = mutableStateFlow.getValue();
                                    bool = value;
                                    bool.booleanValue();
                                } while (!mutableStateFlow.compareAndSet(value, true));
                                if (bool.booleanValue()) {
                                    return;
                                }
                                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl2;
                                Result.Companion companion = Result.INSTANCE;
                                cancellableContinuation.resumeWith(Result.m15024constructorimpl(ResultKt.createFailure(exception)));
                            }
                        }

                        @Override // com.unity3d.services.store.gpbl.listeners.BillingInitializationListener
                        public void onIsAlreadyInitialized() {
                            tryResume();
                        }

                        @Override // com.unity3d.services.store.gpbl.listeners.BillingClientStateListener
                        public void onBillingSetupFinished(BillingResultBridge billingResult) {
                            Intrinsics.checkNotNullParameter(billingResult, "billingResult");
                            if (billingResult.getResponseCode() != BillingResultResponseCode.OK) {
                                tryResumeWithException(new TransactionException("Billing setup failed"));
                            } else {
                                tryResume();
                            }
                        }

                        @Override // com.unity3d.services.store.gpbl.listeners.BillingClientStateListener
                        public void onBillingServiceDisconnected() {
                            tryResumeWithException(new TransactionException("Billing service disconnected"));
                        }

                        @Override // com.unity3d.services.store.gpbl.listeners.PurchaseUpdatedResponseListener
                        public void onPurchaseUpdated(BillingResultBridge billingResult, List<? extends PurchaseBridge> purchases) {
                            Intrinsics.checkNotNullParameter(billingResult, "billingResult");
                            transactionEventManager.onPurchasesReceived(billingResult, purchases, TransactionEventRequestOuterClass.TransactionOrigin.TRANSACTION_ORIGIN_LIVE_UPDATE);
                        }
                    });
                    Object result = cancellableContinuationImpl.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (TransactionEventManager.this.sessionRepository.getNativeConfiguration().getFeatureFlags().getShouldSendIapHistory()) {
                BillingClientAdapter billingClientAdapter = TransactionEventManager.this.billingClientAdapter;
                final TransactionEventManager transactionEventManager2 = TransactionEventManager.this;
                billingClientAdapter.queryPurchasesAsync("inapp", new PurchasesResponseListener() { // from class: com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1$$ExternalSyntheticLambda0
                    @Override // com.unity3d.services.store.gpbl.listeners.PurchasesResponseListener
                    public final void onPurchaseResponse(BillingResultBridge billingResultBridge, List list) {
                        TransactionEventManager.AnonymousClass1.invokeSuspend$lambda$1(transactionEventManager2, billingResultBridge, list);
                    }
                });
                BillingClientAdapter billingClientAdapter2 = TransactionEventManager.this.billingClientAdapter;
                final TransactionEventManager transactionEventManager3 = TransactionEventManager.this;
                billingClientAdapter2.queryPurchasesAsync("subs", new PurchasesResponseListener() { // from class: com.unity3d.ads.core.data.manager.TransactionEventManager$invoke$1$$ExternalSyntheticLambda1
                    @Override // com.unity3d.services.store.gpbl.listeners.PurchasesResponseListener
                    public final void onPurchaseResponse(BillingResultBridge billingResultBridge, List list) {
                        TransactionEventManager.AnonymousClass1.invokeSuspend$lambda$2(transactionEventManager3, billingResultBridge, list);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(TransactionEventManager transactionEventManager, BillingResultBridge billingResultBridge, List list) {
            transactionEventManager.onPurchasesReceived(billingResultBridge, list, TransactionEventRequestOuterClass.TransactionOrigin.TRANSACTION_ORIGIN_HISTORICAL);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2(TransactionEventManager transactionEventManager, BillingResultBridge billingResultBridge, List list) {
            transactionEventManager.onPurchasesReceived(billingResultBridge, list, TransactionEventRequestOuterClass.TransactionOrigin.TRANSACTION_ORIGIN_HISTORICAL);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.TransactionEventManager$onPurchasesReceived$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionEventManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.data.manager.TransactionEventManager$onPurchasesReceived$1", f = "TransactionEventManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2}, l = {131, 134, 147, 150}, m = "invokeSuspend", n = {"transactionDataList", "deferredPurchaseList", FirebaseAnalytics.Event.PURCHASE, "productId", Constants.GP_IAP_PURCHASE_TIME, "index$iv", FirebaseAnalytics.Param.INDEX, "transactionDataList", "deferredPurchaseList", FirebaseAnalytics.Event.PURCHASE, "index$iv", FirebaseAnalytics.Param.INDEX, "transactionDataList"}, s = {"L$0", "L$1", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$4", "I$0", "I$1", "L$0"})
    static final class C59291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<PurchaseBridge> $purchases;
        final /* synthetic */ TransactionEventRequestOuterClass.TransactionOrigin $transactionOrigin;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        final /* synthetic */ TransactionEventManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C59291(List<? extends PurchaseBridge> list, TransactionEventManager transactionEventManager, TransactionEventRequestOuterClass.TransactionOrigin transactionOrigin, Continuation<? super C59291> continuation) {
            super(2, continuation);
            this.$purchases = list;
            this.this$0 = transactionEventManager;
            this.$transactionOrigin = transactionOrigin;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C59291(this.$purchases, this.this$0, this.$transactionOrigin, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C59291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(11:12|(3:113|13|14)|111|66|(1:68)|70|81|82|26|(21:28|(1:30)|31|99|32|33|101|34|35|(1:38)|(2:107|40)(1:43)|44|(1:46)(1:47)|(2:54|(4:57|109|58|(5:60|61|105|62|(9:65|111|66|(0)|70|81|82|26|(2:83|(4:86|(0)|92|93))(0)))(6:69|70|81|82|26|(0)(0))))|74|97|75|76|82|26|(0)(0))(0)|90) */
        /* JADX WARN: Can't wrap try/catch for region: R(21:28|(1:30)|31|99|32|33|101|34|35|(1:38)|(2:107|40)(1:43)|44|(1:46)(1:47)|(2:54|(4:57|109|58|(5:60|61|105|62|(9:65|111|66|(0)|70|81|82|26|(2:83|(4:86|(0)|92|93))(0)))(6:69|70|81|82|26|(0)(0))))|74|97|75|76|82|26|(0)(0)) */
        /* JADX WARN: Can't wrap try/catch for region: R(5:60|61|105|62|(9:65|111|66|(0)|70|81|82|26|(2:83|(4:86|(0)|92|93))(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x01cb, code lost:
        
            r12 = r4;
            r11 = r13;
            r13 = r15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x01dd, code lost:
        
            r14 = 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x01df, code lost:
        
            r14 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x01e0, code lost:
        
            r5 = r2;
            r2 = r4;
            r9 = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x0247, code lost:
        
            if (r2 == r1) goto L90;
         */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x017d A[Catch: Exception -> 0x01ca, TRY_LEAVE, TryCatch #6 {Exception -> 0x01ca, blocks: (B:58:0x0163, B:60:0x017d), top: B:109:0x0163 }] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x01a8 A[Catch: Exception -> 0x01e3, TryCatch #7 {Exception -> 0x01e3, blocks: (B:66:0x01a2, B:68:0x01a8, B:70:0x01be), top: B:111:0x01a2 }] */
        /* JADX WARN: Removed duplicated region for block: B:69:0x01ba  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x01f4  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0229  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x019e -> B:111:0x01a2). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x01ba -> B:70:0x01be). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x01db -> B:82:0x01f0). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x01e3 -> B:81:0x01ee). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayList;
            Iterator it;
            List list;
            TransactionEventManager transactionEventManager;
            int i;
            char c;
            int i2;
            List<TransactionEventRequestOuterClass.TransactionData> list2;
            int i3;
            List list3;
            Object obj2;
            Iterator it2;
            PurchaseBridge purchaseBridge;
            String str;
            Duration duration;
            TransactionEventManager transactionEventManager2;
            Object objFetchProductDetails;
            Duration durationM16389boximpl;
            String str2;
            Object objInvoke;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = this.label;
            char c2 = 2;
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                arrayList = new ArrayList();
                List<PurchaseBridge> list4 = this.$purchases;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                for (PurchaseBridge purchaseBridge2 : list4) {
                    arrayList2.add(CompletableDeferredKt.CompletableDeferred$default(null, 1, null));
                }
                List<PurchaseBridge> list5 = this.$purchases;
                TransactionEventManager transactionEventManager3 = this.this$0;
                it = list5.iterator();
                list = arrayList2;
                transactionEventManager = transactionEventManager3;
                i = 0;
                if (!it.hasNext()) {
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        objInvoke = obj;
                        this.this$0.transactionEventRepository.addTransactionEvent((TransactionEventRequestOuterClass.TransactionEventRequest) objInvoke);
                        return Unit.INSTANCE;
                    }
                    arrayList = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (!arrayList.isEmpty()) {
                        this.L$0 = null;
                        this.label = 4;
                        objInvoke = this.this$0.getTransactionRequest.invoke(arrayList, this.this$0.billingClientAdapter.getAdapterVersion(), this.$transactionOrigin, this);
                    }
                    return Unit.INSTANCE;
                }
                i3 = this.I$1;
                i2 = this.I$0;
                PurchaseBridge purchaseBridge3 = (PurchaseBridge) this.L$4;
                it = (Iterator) this.L$3;
                transactionEventManager = (TransactionEventManager) this.L$2;
                list = (List) this.L$1;
                List<TransactionEventRequestOuterClass.TransactionData> list6 = (List) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    list2 = list6;
                    c = 2;
                    objFetchProductDetails = obj;
                } catch (Exception unused) {
                    list2 = list6;
                    c = 2;
                    ((CompletableDeferred) list.get(i3)).complete(Unit.INSTANCE);
                    arrayList = list2;
                    i = i2;
                    c2 = c;
                    if (!it.hasNext()) {
                    }
                    return coroutine_suspended;
                }
                ProductDetailsResult productDetailsResult = (ProductDetailsResult) objFetchProductDetails;
                if (productDetailsResult instanceof ProductDetailsResult.Success) {
                    list2.add(transactionEventManager.getTransactionData.invoke(purchaseBridge3, ((ProductDetailsResult.Success) productDetailsResult).getProductDetailsJson()));
                }
                ((CompletableDeferred) list.get(i3)).complete(Unit.INSTANCE);
                arrayList = list2;
                i = i2;
                c2 = c;
                if (!it.hasNext()) {
                    Object next = it.next();
                    int i5 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    PurchaseBridge purchaseBridge4 = (PurchaseBridge) next;
                    Long lBoxLong = Boxing.boxLong(purchaseBridge4.getOriginalJson().optLong(Constants.GP_IAP_PURCHASE_TIME, -1L));
                    if (lBoxLong.longValue() < 0) {
                        lBoxLong = null;
                    }
                    if (lBoxLong != null) {
                        try {
                        } catch (Exception unused2) {
                            list2 = arrayList;
                            i3 = i;
                            i2 = i5;
                            c = 2;
                        }
                        Duration.Companion companion = Duration.INSTANCE;
                        durationM16389boximpl = Duration.m16389boximpl(DurationKt.toDuration(lBoxLong.longValue(), DurationUnit.MILLISECONDS));
                    } else {
                        durationM16389boximpl = null;
                    }
                    String strOptString = purchaseBridge4.getOriginalJson().optString("productId");
                    Intrinsics.checkNotNull(strOptString);
                    if (StringsKt.isBlank(strOptString)) {
                        strOptString = null;
                    }
                    if (durationM16389boximpl != null && (str2 = strOptString) != null && !StringsKt.isBlank(str2)) {
                        ByteStringDataSource byteStringDataSource = transactionEventManager.iapTransactionStore;
                        this.L$0 = arrayList;
                        this.L$1 = list;
                        this.L$2 = transactionEventManager;
                        this.L$3 = it;
                        this.L$4 = purchaseBridge4;
                        this.L$5 = strOptString;
                        this.L$6 = durationM16389boximpl;
                        this.I$0 = i5;
                        this.I$1 = i;
                        this.label = 1;
                        obj2 = byteStringDataSource.get(this);
                        if (obj2 != coroutine_suspended) {
                            Duration duration2 = durationM16389boximpl;
                            list2 = arrayList;
                            i3 = i;
                            transactionEventManager2 = transactionEventManager;
                            purchaseBridge = purchaseBridge4;
                            i2 = i5;
                            duration = duration2;
                            list3 = list;
                            it2 = it;
                            str = strOptString;
                            try {
                            } catch (Exception unused3) {
                                c = 2;
                            }
                            if (Timestamp.parseFrom(((ByteStringStoreOuterClass.ByteStringStore) obj2).getData()).getSeconds() >= Duration.m16405getInWholeSecondsimpl(duration.getRawValue())) {
                                ProductDetailsFetcher productDetailsFetcher = transactionEventManager2.productDetailsFetcher;
                                this.L$0 = list2;
                                this.L$1 = list3;
                                this.L$2 = transactionEventManager2;
                                this.L$3 = it2;
                                this.L$4 = purchaseBridge;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.I$0 = i2;
                                this.I$1 = i3;
                                c = 2;
                                this.label = 2;
                                objFetchProductDetails = productDetailsFetcher.fetchProductDetails(str, this);
                                if (objFetchProductDetails != coroutine_suspended) {
                                    purchaseBridge3 = purchaseBridge;
                                    it = it2;
                                    list = list3;
                                    transactionEventManager = transactionEventManager2;
                                    ProductDetailsResult productDetailsResult2 = (ProductDetailsResult) objFetchProductDetails;
                                    if (productDetailsResult2 instanceof ProductDetailsResult.Success) {
                                    }
                                    ((CompletableDeferred) list.get(i3)).complete(Unit.INSTANCE);
                                    arrayList = list2;
                                    i = i2;
                                    c2 = c;
                                    if (!it.hasNext()) {
                                        CompletableDeferred[] completableDeferredArr = (CompletableDeferred[]) list.toArray(new CompletableDeferred[0]);
                                        this.L$0 = arrayList;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.label = 3;
                                        if (AwaitKt.awaitAll((Deferred[]) Arrays.copyOf(completableDeferredArr, completableDeferredArr.length), this) != coroutine_suspended) {
                                            if (!arrayList.isEmpty()) {
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }
                            } else {
                                c = 2;
                                transactionEventManager = transactionEventManager2;
                                it = it2;
                                list = list3;
                                ((CompletableDeferred) list.get(i3)).complete(Unit.INSTANCE);
                                arrayList = list2;
                                i = i2;
                                c2 = c;
                                if (!it.hasNext()) {
                                }
                            }
                        }
                    }
                    c = 2;
                    ((CompletableDeferred) list.get(i)).complete(Unit.INSTANCE);
                    i = i5;
                    c2 = c;
                    if (!it.hasNext()) {
                    }
                }
                return coroutine_suspended;
            }
            i3 = this.I$1;
            i2 = this.I$0;
            duration = (Duration) this.L$6;
            str = (String) this.L$5;
            purchaseBridge = (PurchaseBridge) this.L$4;
            it2 = (Iterator) this.L$3;
            TransactionEventManager transactionEventManager4 = (TransactionEventManager) this.L$2;
            list3 = (List) this.L$1;
            List<TransactionEventRequestOuterClass.TransactionData> list7 = (List) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                list2 = list7;
                transactionEventManager2 = transactionEventManager4;
                obj2 = obj;
            } catch (Exception unused4) {
                list2 = list7;
                it = it2;
                transactionEventManager = transactionEventManager4;
                list = list3;
                c = 2;
                ((CompletableDeferred) list.get(i3)).complete(Unit.INSTANCE);
                arrayList = list2;
                i = i2;
                c2 = c;
                if (!it.hasNext()) {
                }
                return coroutine_suspended;
            }
            if (Timestamp.parseFrom(((ByteStringStoreOuterClass.ByteStringStore) obj2).getData()).getSeconds() >= Duration.m16405getInWholeSecondsimpl(duration.getRawValue())) {
            }
            c = 2;
            ((CompletableDeferred) list.get(i3)).complete(Unit.INSTANCE);
            arrayList = list2;
            i = i2;
            c2 = c;
            if (!it.hasNext()) {
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPurchasesReceived(BillingResultBridge billingResult, List<? extends PurchaseBridge> purchases, TransactionEventRequestOuterClass.TransactionOrigin transactionOrigin) {
        List<? extends PurchaseBridge> list;
        if (billingResult.getResponseCode() != BillingResultResponseCode.OK || (list = purchases) == null || list.isEmpty() || this.billingClientAdapter == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C59291(purchases, this, transactionOrigin, null), 3, null);
    }
}
