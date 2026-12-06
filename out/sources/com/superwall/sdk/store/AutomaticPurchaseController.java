package com.superwall.sdk.store;

import android.app.Activity;
import android.content.Context;
import com.amazon.a.a.o.b.f;
import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryPurchasesParams;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.Constants;
import com.facebook.imageutils.TiffUtil;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.superwall.sdk.Superwall;
import com.superwall.sdk.config.models.ConfigurationStatus;
import com.superwall.sdk.delegate.PurchaseResult;
import com.superwall.sdk.delegate.RestorationResult;
import com.superwall.sdk.delegate.subscription_controller.PurchaseController;
import com.superwall.sdk.logger.LogLevel;
import com.superwall.sdk.logger.LogScope;
import com.superwall.sdk.logger.Logger;
import com.superwall.sdk.misc.IOScope;
import com.superwall.sdk.misc.Task_RetryingKt;
import com.superwall.sdk.models.customer.CustomerInfoMergingKt;
import com.superwall.sdk.models.entitlements.Entitlement;
import com.superwall.sdk.models.entitlements.SubscriptionStatus;
import com.superwall.sdk.store.abstractions.product.BasePlanType;
import com.superwall.sdk.store.abstractions.product.OfferType;
import com.superwall.sdk.store.abstractions.product.RawStoreProduct;
import com.superwall.sdk.store.transactions.PlayBillingErrors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: AutomaticPurchaseController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 B2\u00020\u00012\u00020\u0002:\u0001BB;\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0002J$\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010$H\u0002J2\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\b\u0010&\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010$H\u0096@¢\u0006\u0002\u0010-J\u000e\u0010.\u001a\u00020/H\u0096@¢\u0006\u0002\u00100J \u00101\u001a\u00020!2\u0006\u00102\u001a\u0002032\u000e\u00104\u001a\n\u0012\u0004\u0012\u000206\u0018\u000105H\u0016J\u0018\u00107\u001a\u00020!2\b\b\u0002\u00108\u001a\u000209H\u0082@¢\u0006\u0002\u0010:J$\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060=0<2\u0006\u0010>\u001a\u00020$H\u0082@¢\u0006\u0004\b?\u0010@J\u0016\u0010A\u001a\u00020!2\f\u00104\u001a\b\u0012\u0004\u0012\u0002060=H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R#\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/superwall/sdk/store/AutomaticPurchaseController;", "Lcom/superwall/sdk/delegate/subscription_controller/PurchaseController;", "Lcom/android/billingclient/api/PurchasesUpdatedListener;", "context", "Landroid/content/Context;", "scope", "Lcom/superwall/sdk/misc/IOScope;", "entitlementsInfo", "Lcom/superwall/sdk/store/Entitlements;", "getBilling", "Lkotlin/Function2;", "Lcom/android/billingclient/api/BillingClient;", "<init>", "(Landroid/content/Context;Lcom/superwall/sdk/misc/IOScope;Lcom/superwall/sdk/store/Entitlements;Lkotlin/jvm/functions/Function2;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getScope", "()Lcom/superwall/sdk/misc/IOScope;", "getEntitlementsInfo", "()Lcom/superwall/sdk/store/Entitlements;", "getGetBilling", "()Lkotlin/jvm/functions/Function2;", "billingClient", "isConnected", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "purchaseResults", "Lcom/superwall/sdk/delegate/PurchaseResult;", "reconnectMilliseconds", "", InAppPurchaseConstants.METHOD_START_CONNECTION, "", "syncSubscriptionStatus", "buildFullId", "", "subscriptionId", Constants.GP_IAP_BASE_PLAN_ID, Constants.GP_IAP_OFFER_ID, FirebaseAnalytics.Event.PURCHASE, "activity", "Landroid/app/Activity;", "productDetails", "Lcom/android/billingclient/api/ProductDetails;", "(Landroid/app/Activity;Lcom/android/billingclient/api/ProductDetails;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restorePurchases", "Lcom/superwall/sdk/delegate/RestorationResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPurchasesUpdated", "billingResult", "Lcom/android/billingclient/api/BillingResult;", "purchases", "", "Lcom/android/billingclient/api/Purchase;", "syncSubscriptionStatusAndWait", "count", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryPurchasesOfType", "Lkotlin/Result;", "", "productType", "queryPurchasesOfType-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acknowledgePurchasesIfNecessary", "Companion", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AutomaticPurchaseController implements PurchaseController, PurchasesUpdatedListener {
    private static final int MAX_RETRIES = 3;
    private static final long QUERY_TIMEOUT_MS = 10000;
    private BillingClient billingClient;
    private Context context;
    private final Entitlements entitlementsInfo;
    private final Function2<Context, PurchasesUpdatedListener, BillingClient> getBilling;
    private final MutableStateFlow<Boolean> isConnected;
    private final MutableStateFlow<PurchaseResult> purchaseResults;
    private long reconnectMilliseconds;
    private final IOScope scope;

    /* JADX INFO: renamed from: com.superwall.sdk.store.AutomaticPurchaseController$purchase$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AutomaticPurchaseController.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.AutomaticPurchaseController", f = "AutomaticPurchaseController.kt", i = {0, 0, 0}, l = {257, 268}, m = FirebaseAnalytics.Event.PURCHASE, n = {"this", "activity", "flowParams"}, s = {"L$0", "L$1", "L$2"})
    static final class C58641 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C58641(Continuation<? super C58641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutomaticPurchaseController.this.purchase(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.AutomaticPurchaseController$restorePurchases$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AutomaticPurchaseController.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.AutomaticPurchaseController", f = "AutomaticPurchaseController.kt", i = {}, l = {TiffUtil.TIFF_TAG_ORIENTATION}, m = "restorePurchases", n = {}, s = {})
    static final class C58661 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C58661(Continuation<? super C58661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutomaticPurchaseController.this.restorePurchases(this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.AutomaticPurchaseController$syncSubscriptionStatusAndWait$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AutomaticPurchaseController.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.AutomaticPurchaseController", f = "AutomaticPurchaseController.kt", i = {0, 0, 1, 1, 2, 2, 2}, l = {324, 326, 328}, m = "syncSubscriptionStatusAndWait", n = {"this", "count", "this", "count", "this", "subscriptionPurchases", "count"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "L$1", "I$0"})
    static final class C58691 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C58691(Continuation<? super C58691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AutomaticPurchaseController.this.syncSubscriptionStatusAndWait(0, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AutomaticPurchaseController(Context context, IOScope scope, Entitlements entitlementsInfo, Function2<? super Context, ? super PurchasesUpdatedListener, ? extends BillingClient> getBilling) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(entitlementsInfo, "entitlementsInfo");
        Intrinsics.checkNotNullParameter(getBilling, "getBilling");
        this.context = context;
        this.scope = scope;
        this.entitlementsInfo = entitlementsInfo;
        this.getBilling = getBilling;
        this.billingClient = (BillingClient) getBilling.invoke(context, this);
        this.isConnected = StateFlowKt.MutableStateFlow(false);
        this.purchaseResults = StateFlowKt.MutableStateFlow(null);
        this.reconnectMilliseconds = 1000L;
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass2(null), 3, null);
    }

    public final Context getContext() {
        return this.context;
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final IOScope getScope() {
        return this.scope;
    }

    public final Entitlements getEntitlementsInfo() {
        return this.entitlementsInfo;
    }

    public /* synthetic */ AutomaticPurchaseController(Context context, IOScope iOScope, Entitlements entitlements, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, iOScope, entitlements, (i & 8) != 0 ? new Function2() { // from class: com.superwall.sdk.store.AutomaticPurchaseController$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AutomaticPurchaseController._init_$lambda$0((Context) obj, (PurchasesUpdatedListener) obj2);
            }
        } : function2);
    }

    public final Function2<Context, PurchasesUpdatedListener, BillingClient> getGetBilling() {
        return this.getBilling;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BillingClient _init_$lambda$0(Context ctx, PurchasesUpdatedListener listener) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            return BillingClient.newBuilder(ctx).setListener(listener).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).build();
        } catch (Throwable th) {
            Logger logger = Logger.INSTANCE;
            LogLevel logLevel = LogLevel.error;
            LogScope logScope = LogScope.nativePurchaseController;
            String str = AutomaticPurchaseControllerKt.BILLING_INSANTIATION_ERROR;
            String message = th.getMessage();
            if (message == null) {
                message = "Unknown message";
            }
            logger.debug(logLevel, logScope, str, MapsKt.mapOf(TuplesKt.to("error_message", message)), th);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.AutomaticPurchaseController$2, reason: invalid class name */
    /* JADX INFO: compiled from: AutomaticPurchaseController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.AutomaticPurchaseController$2", f = "AutomaticPurchaseController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AutomaticPurchaseController.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AutomaticPurchaseController.this.startConnection();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startConnection() {
        try {
            this.billingClient.startConnection(new BillingClientStateListener() { // from class: com.superwall.sdk.store.AutomaticPurchaseController.startConnection.1
                @Override // com.android.billingclient.api.BillingClientStateListener
                public void onBillingSetupFinished(BillingResult billingResult) {
                    Intrinsics.checkNotNullParameter(billingResult, "billingResult");
                    AutomaticPurchaseController.this.isConnected.setValue(Boolean.valueOf(billingResult.getResponseCode() == 0));
                    AutomaticPurchaseController.this.syncSubscriptionStatus();
                }

                @Override // com.android.billingclient.api.BillingClientStateListener
                public void onBillingServiceDisconnected() {
                    AutomaticPurchaseController.this.isConnected.setValue(false);
                    Logger.debug$default(Logger.INSTANCE, LogLevel.error, LogScope.nativePurchaseController, "ExternalNativePurchaseController billing client disconnected, retrying in " + AutomaticPurchaseController.this.reconnectMilliseconds + " milliseconds", null, null, 24, null);
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AutomaticPurchaseController$startConnection$1$onBillingServiceDisconnected$1(AutomaticPurchaseController.this, null), 3, null);
                    AutomaticPurchaseController automaticPurchaseController = AutomaticPurchaseController.this;
                    automaticPurchaseController.reconnectMilliseconds = Math.min(automaticPurchaseController.reconnectMilliseconds * ((long) 2), 16000L);
                }
            });
        } catch (IllegalStateException e) {
            Logger.debug$default(Logger.INSTANCE, LogLevel.error, LogScope.nativePurchaseController, "IllegalStateException when connecting to billing client for ExternalNativePurchaseController: " + e.getMessage(), null, null, 24, null);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.AutomaticPurchaseController$syncSubscriptionStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AutomaticPurchaseController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.AutomaticPurchaseController$syncSubscriptionStatus$1", f = "AutomaticPurchaseController.kt", i = {}, l = {144, 145}, m = "invokeSuspend", n = {}, s = {})
    static final class C58681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C58681(Continuation<? super C58681> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AutomaticPurchaseController.this.new C58681(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C58681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.superwall.sdk.store.AutomaticPurchaseController$syncSubscriptionStatus$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AutomaticPurchaseController.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.superwall.sdk.store.AutomaticPurchaseController$syncSubscriptionStatus$1$1", f = "AutomaticPurchaseController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C17181 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            /* synthetic */ boolean Z$0;
            int label;

            C17181(Continuation<? super C17181> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C17181 c17181 = new C17181(continuation);
                c17181.Z$0 = ((Boolean) obj).booleanValue();
                return c17181;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
                return ((C17181) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.Z$0);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
        
            if (com.superwall.sdk.store.AutomaticPurchaseController.syncSubscriptionStatusAndWait$default(r6.this$0, 0, r6, 1, null) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.first(Superwall.INSTANCE.getHasInitialized(), new C17181(null), this) != coroutine_suspended) {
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
            ResultKt.throwOnFailure(obj);
            this.label = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncSubscriptionStatus() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C58681(null), 3, null);
    }

    private final String buildFullId(String subscriptionId, String basePlanId, String offerId) {
        StringBuilder sb = new StringBuilder();
        sb.append(subscriptionId);
        if (basePlanId != null) {
            sb.append(":" + basePlanId);
        }
        if (offerId != null) {
            sb.append(":" + offerId);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0187, code lost:
    
        if (r4 == r6) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    @Override // com.superwall.sdk.delegate.subscription_controller.PurchaseController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object purchase(Activity activity, ProductDetails productDetails, String str, String str2, Continuation<? super PurchaseResult> continuation) {
        C58641 c58641;
        String offerToken;
        BillingFlowParams billingFlowParamsBuild;
        AutomaticPurchaseController automaticPurchaseController;
        Activity activity2;
        if (continuation instanceof C58641) {
            c58641 = (C58641) continuation;
            if ((c58641.label & Integer.MIN_VALUE) != 0) {
                c58641.label -= Integer.MIN_VALUE;
            } else {
                c58641 = new C58641(continuation);
            }
        }
        Object objFirst = c58641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c58641.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFirst);
            this.purchaseResults.setValue(null);
            String productId = productDetails.getProductId();
            Intrinsics.checkNotNullExpressionValue(productId, "getProductId(...)");
            RawStoreProduct.SelectedOfferDetails selectedOffer = new RawStoreProduct(productDetails, buildFullId(productId, str, str2), BasePlanType.INSTANCE.from(str), OfferType.INSTANCE.from(str2)).getSelectedOffer();
            if (selectedOffer instanceof RawStoreProduct.SelectedOfferDetails.Subscription) {
                offerToken = ((RawStoreProduct.SelectedOfferDetails.Subscription) selectedOffer).getUnderlying().getOfferToken();
            } else {
                if (selectedOffer instanceof RawStoreProduct.SelectedOfferDetails.OneTime) {
                    RawStoreProduct.SelectedOfferDetails.OneTime oneTime = (RawStoreProduct.SelectedOfferDetails.OneTime) selectedOffer;
                    if (oneTime.getPurchaseOptionId() != null || str2 != null) {
                        offerToken = oneTime.getUnderlying().getOfferToken();
                    }
                } else if (selectedOffer != null) {
                    throw new NoWhenBranchMatchedException();
                }
                offerToken = null;
            }
            String str3 = offerToken;
            boolean z = str3 == null || str3.length() == 0;
            BillingFlowParams.ProductDetailsParams.Builder productDetails2 = BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(productDetails);
            if (!z) {
                Intrinsics.checkNotNull(offerToken);
                productDetails2.setOfferToken(offerToken);
            }
            BillingFlowParams.ProductDetailsParams productDetailsParamsBuild = productDetails2.build();
            Intrinsics.checkNotNullExpressionValue(productDetailsParamsBuild, "build(...)");
            try {
                Superwall.INSTANCE.getInstance().getOptions().getPassIdentifiersToPlayStore();
            } catch (Throwable unused) {
                Logger.debug$default(Logger.INSTANCE, LogLevel.error, LogScope.nativePurchaseController, "Error getting Superwall options", null, null, 24, null);
            }
            try {
                Superwall.INSTANCE.getInstance().getUserId();
            } catch (Throwable unused2) {
                Logger.debug$default(Logger.INSTANCE, LogLevel.error, LogScope.nativePurchaseController, "Error getting userId", null, null, 24, null);
            }
            BillingFlowParams.Builder builderNewBuilder = BillingFlowParams.newBuilder();
            builderNewBuilder.setObfuscatedAccountId(Superwall.INSTANCE.getInstance().getExternalAccountId());
            billingFlowParamsBuild = builderNewBuilder.setProductDetailsParamsList(CollectionsKt.listOf(productDetailsParamsBuild)).build();
            Intrinsics.checkNotNullExpressionValue(billingFlowParamsBuild, "build(...)");
            Logger.debug$default(Logger.INSTANCE, LogLevel.info, LogScope.nativePurchaseController, "Waiting for billing client to be connected", null, null, 24, null);
            MutableStateFlow<Boolean> mutableStateFlow = this.isConnected;
            C58652 c58652 = new C58652(null);
            c58641.L$0 = this;
            c58641.L$1 = activity;
            c58641.L$2 = billingFlowParamsBuild;
            c58641.label = 1;
            if (FlowKt.first(mutableStateFlow, c58652, c58641) != coroutine_suspended) {
                automaticPurchaseController = this;
                activity2 = activity;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFirst);
            PurchaseResult purchaseResult = (PurchaseResult) objFirst;
            return purchaseResult == null ? new PurchaseResult.Failed("Purchase failed") : purchaseResult;
        }
        billingFlowParamsBuild = (BillingFlowParams) c58641.L$2;
        activity2 = (Activity) c58641.L$1;
        automaticPurchaseController = (AutomaticPurchaseController) c58641.L$0;
        ResultKt.throwOnFailure(objFirst);
        Logger.debug$default(Logger.INSTANCE, LogLevel.info, LogScope.nativePurchaseController, "Billing client is connected", null, null, 24, null);
        automaticPurchaseController.billingClient.launchBillingFlow(activity2, billingFlowParamsBuild);
        MutableStateFlow<PurchaseResult> mutableStateFlow2 = automaticPurchaseController.purchaseResults;
        AutomaticPurchaseController$purchase$value$1 automaticPurchaseController$purchase$value$1 = new AutomaticPurchaseController$purchase$value$1(null);
        c58641.L$0 = null;
        c58641.L$1 = null;
        c58641.L$2 = null;
        c58641.label = 2;
        objFirst = FlowKt.first(mutableStateFlow2, automaticPurchaseController$purchase$value$1, c58641);
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.AutomaticPurchaseController$purchase$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AutomaticPurchaseController.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.AutomaticPurchaseController$purchase$2", f = "AutomaticPurchaseController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C58652 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
        /* synthetic */ boolean Z$0;
        int label;

        C58652(Continuation<? super C58652> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C58652 c58652 = new C58652(continuation);
            c58652.Z$0 = ((Boolean) obj).booleanValue();
            return c58652;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
            return ((C58652) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(this.Z$0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // com.superwall.sdk.delegate.subscription_controller.PurchaseController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object restorePurchases(Continuation<? super RestorationResult> continuation) {
        C58661 c58661;
        if (continuation instanceof C58661) {
            c58661 = (C58661) continuation;
            if ((c58661.label & Integer.MIN_VALUE) != 0) {
                c58661.label -= Integer.MIN_VALUE;
            } else {
                c58661 = new C58661(continuation);
            }
        }
        Object obj = c58661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c58661.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c58661.label = 1;
            if (syncSubscriptionStatusAndWait$default(this, 0, c58661, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return new RestorationResult.Restored();
    }

    @Override // com.android.billingclient.api.PurchasesUpdatedListener
    public void onPurchasesUpdated(BillingResult billingResult, List<Purchase> purchases) {
        PurchaseResult.Purchased purchased;
        String message;
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        int responseCode = billingResult.getResponseCode();
        if (responseCode == 0) {
            if (purchases != null) {
                acknowledgePurchasesIfNecessary(purchases);
            }
            purchased = new PurchaseResult.Purchased();
        } else if (responseCode == 1) {
            purchased = new PurchaseResult.Cancelled();
        } else {
            PlayBillingErrors playBillingErrorsFromCode = PlayBillingErrors.INSTANCE.fromCode(billingResult.getResponseCode());
            if (playBillingErrorsFromCode == null || (message = playBillingErrorsFromCode.getMessage()) == null) {
                message = "Unknown error " + billingResult.getResponseCode();
            }
            purchased = new PurchaseResult.Failed(message);
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(purchased, null), 3, null);
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.AutomaticPurchaseController$onPurchasesUpdated$1, reason: invalid class name */
    /* JADX INFO: compiled from: AutomaticPurchaseController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.AutomaticPurchaseController$onPurchasesUpdated$1", f = "AutomaticPurchaseController.kt", i = {}, l = {311}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PurchaseResult $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PurchaseResult purchaseResult, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = purchaseResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AutomaticPurchaseController.this.new AnonymousClass1(this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (AutomaticPurchaseController.this.purchaseResults.emit(this.$result, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AutomaticPurchaseController.this.syncSubscriptionStatus();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object syncSubscriptionStatusAndWait(int i, Continuation<? super Unit> continuation) {
        C58691 c58691;
        AutomaticPurchaseController automaticPurchaseController;
        int i2;
        AutomaticPurchaseController automaticPurchaseController2;
        int i3;
        Object objRetryOrNull$default;
        List listEmptyList;
        int i4;
        AutomaticPurchaseController automaticPurchaseController3;
        List listEmptyList2;
        List listPlus;
        Iterator it;
        Iterator it2;
        SubscriptionStatus.Inactive active;
        if (continuation instanceof C58691) {
            c58691 = (C58691) continuation;
            if ((c58691.label & Integer.MIN_VALUE) != 0) {
                c58691.label -= Integer.MIN_VALUE;
            } else {
                c58691 = new C58691(continuation);
            }
        }
        C58691 c586912 = c58691;
        Object obj = c586912.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c586912.label;
        boolean z = true;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<ConfigurationStatus> configurationStateListener = Superwall.INSTANCE.getInstance().getConfigurationStateListener();
            C58702 c58702 = new C58702(null);
            c586912.L$0 = this;
            c586912.I$0 = i;
            c586912.label = 1;
            if (FlowKt.first(configurationStateListener, c58702, c586912) != coroutine_suspended) {
                automaticPurchaseController = this;
                i2 = i;
            }
            return coroutine_suspended;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                int i6 = c586912.I$0;
                AutomaticPurchaseController automaticPurchaseController4 = (AutomaticPurchaseController) c586912.L$0;
                ResultKt.throwOnFailure(obj);
                i3 = i6;
                automaticPurchaseController2 = automaticPurchaseController4;
                List list = (List) obj;
                AutomaticPurchaseController$syncSubscriptionStatusAndWait$inAppPurchases$1 automaticPurchaseController$syncSubscriptionStatusAndWait$inAppPurchases$1 = new AutomaticPurchaseController$syncSubscriptionStatusAndWait$inAppPurchases$1(automaticPurchaseController2, null);
                c586912.L$0 = automaticPurchaseController2;
                c586912.L$1 = list;
                c586912.I$0 = i3;
                c586912.label = 3;
                objRetryOrNull$default = Task_RetryingKt.retryOrNull$default(3, null, automaticPurchaseController$syncSubscriptionStatusAndWait$inAppPurchases$1, c586912, 2, null);
                if (objRetryOrNull$default != coroutine_suspended) {
                    listEmptyList = list;
                    obj = objRetryOrNull$default;
                    i4 = i3;
                    automaticPurchaseController3 = automaticPurchaseController2;
                    listEmptyList2 = (List) obj;
                    int i7 = 0;
                    if (listEmptyList != null) {
                    }
                    if (listEmptyList == null) {
                    }
                    List list2 = listEmptyList;
                    if (listEmptyList2 == null) {
                    }
                    listPlus = CollectionsKt.plus((Collection) list2, (Iterable) listEmptyList2);
                    if (listPlus instanceof Collection) {
                        it = listPlus.iterator();
                        while (it.hasNext()) {
                        }
                        z = false;
                    }
                    Logger logger = Logger.INSTANCE;
                    LogLevel logLevel = LogLevel.debug;
                    LogScope logScope = LogScope.nativePurchaseController;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
                    it2 = listPlus.iterator();
                    while (it2.hasNext()) {
                    }
                    List list3 = listPlus;
                    Logger.debug$default(logger, logLevel, logScope, "Found purchases: " + arrayList, null, null, 24, null);
                    if (z) {
                    }
                    if (Superwall.INSTANCE.getInitialized()) {
                    }
                }
                return coroutine_suspended;
            }
            if (i5 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = c586912.I$0;
            listEmptyList = (List) c586912.L$1;
            automaticPurchaseController3 = (AutomaticPurchaseController) c586912.L$0;
            ResultKt.throwOnFailure(obj);
            listEmptyList2 = (List) obj;
            int i72 = 0;
            boolean z2 = listEmptyList != null || listEmptyList2 == null;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list22 = listEmptyList;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            listPlus = CollectionsKt.plus((Collection) list22, (Iterable) listEmptyList2);
            if ((listPlus instanceof Collection) || !listPlus.isEmpty()) {
                it = listPlus.iterator();
                while (it.hasNext()) {
                    if (((Purchase) it.next()).getPurchaseState() == 1) {
                        break;
                    }
                }
                z = false;
            } else {
                z = false;
            }
            Logger logger2 = Logger.INSTANCE;
            LogLevel logLevel2 = LogLevel.debug;
            LogScope logScope2 = LogScope.nativePurchaseController;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
            it2 = listPlus.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                int i8 = i72 + 1;
                if (i72 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Purchase purchase = (Purchase) next;
                List<String> products = purchase.getProducts();
                Intrinsics.checkNotNullExpressionValue(products, "getProducts(...)");
                arrayList2.add("<" + i72 + ". Products: " + CollectionsKt.joinToString$default(products, f.f4369a, null, null, 0, null, null, 62, null) + " id: " + purchase.getOrderId() + " time: " + purchase.getPurchaseTime() + " state: " + purchase.getPurchaseState() + " >");
                i72 = i8;
                it2 = it2;
                listPlus = listPlus;
            }
            List list32 = listPlus;
            Logger.debug$default(logger2, logLevel2, logScope2, "Found purchases: " + arrayList2, null, null, 24, null);
            if (z) {
                active = SubscriptionStatus.Inactive.INSTANCE;
            } else {
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = list32.iterator();
                while (it3.hasNext()) {
                    List<String> products2 = ((Purchase) it3.next()).getProducts();
                    Intrinsics.checkNotNullExpressionValue(products2, "getProducts(...)");
                    CollectionsKt.addAll(arrayList3, products2);
                }
                Set<String> set = CollectionsKt.toSet(arrayList3);
                ArrayList arrayList4 = new ArrayList();
                for (String str : set) {
                    Entitlements entitlements = automaticPurchaseController3.entitlementsInfo;
                    Intrinsics.checkNotNull(str);
                    CollectionsKt.addAll(arrayList4, entitlements.byProductId$superwall_release(str));
                }
                Set<Entitlement> set2 = CustomerInfoMergingKt.toSet(arrayList4);
                Set<Entitlement> set3 = set2;
                Logger.debug$default(Logger.INSTANCE, LogLevel.debug, LogScope.nativePurchaseController, "Found entitlements: " + CollectionsKt.joinToString$default(set3, null, null, null, 0, null, new Function1() { // from class: com.superwall.sdk.store.AutomaticPurchaseController$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AutomaticPurchaseController.syncSubscriptionStatusAndWait$lambda$13$lambda$11((Entitlement) obj2);
                    }
                }, 31, null), null, null, 24, null);
                automaticPurchaseController3.entitlementsInfo.setActiveDeviceEntitlements$superwall_release(set2);
                if (set2.isEmpty()) {
                    active = SubscriptionStatus.Inactive.INSTANCE;
                } else {
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set3, 10));
                    Iterator<T> it4 = set3.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(Entitlement.copy$default((Entitlement) it4.next(), null, null, true, null, null, null, null, null, null, null, null, null, null, 8187, null));
                    }
                    active = new SubscriptionStatus.Active(CustomerInfoMergingKt.toSet(arrayList5));
                }
            }
            if (Superwall.INSTANCE.getInitialized()) {
                Logger.debug$default(Logger.INSTANCE, LogLevel.error, LogScope.nativePurchaseController, "Attempting to sync subscription status before Superwall has been initialized.", null, null, 24, null);
                return Unit.INSTANCE;
            }
            Superwall.INSTANCE.getInstance().internallySetSubscriptionStatus$superwall_release(active);
            if (z2 && i4 < 3) {
                BuildersKt__Builders_commonKt.launch$default(automaticPurchaseController3.scope, null, null, new AnonymousClass4(i4, automaticPurchaseController3, null), 3, null);
            }
            return Unit.INSTANCE;
        }
        int i9 = c586912.I$0;
        AutomaticPurchaseController automaticPurchaseController5 = (AutomaticPurchaseController) c586912.L$0;
        ResultKt.throwOnFailure(obj);
        i2 = i9;
        automaticPurchaseController = automaticPurchaseController5;
        AutomaticPurchaseController$syncSubscriptionStatusAndWait$subscriptionPurchases$1 automaticPurchaseController$syncSubscriptionStatusAndWait$subscriptionPurchases$1 = new AutomaticPurchaseController$syncSubscriptionStatusAndWait$subscriptionPurchases$1(automaticPurchaseController, null);
        c586912.L$0 = automaticPurchaseController;
        c586912.I$0 = i2;
        c586912.label = 2;
        Object objRetryOrNull$default2 = Task_RetryingKt.retryOrNull$default(3, null, automaticPurchaseController$syncSubscriptionStatusAndWait$subscriptionPurchases$1, c586912, 2, null);
        if (objRetryOrNull$default2 != coroutine_suspended) {
            automaticPurchaseController2 = automaticPurchaseController;
            i3 = i2;
            obj = objRetryOrNull$default2;
            List list4 = (List) obj;
            AutomaticPurchaseController$syncSubscriptionStatusAndWait$inAppPurchases$1 automaticPurchaseController$syncSubscriptionStatusAndWait$inAppPurchases$12 = new AutomaticPurchaseController$syncSubscriptionStatusAndWait$inAppPurchases$1(automaticPurchaseController2, null);
            c586912.L$0 = automaticPurchaseController2;
            c586912.L$1 = list4;
            c586912.I$0 = i3;
            c586912.label = 3;
            objRetryOrNull$default = Task_RetryingKt.retryOrNull$default(3, null, automaticPurchaseController$syncSubscriptionStatusAndWait$inAppPurchases$12, c586912, 2, null);
            if (objRetryOrNull$default != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    static /* synthetic */ Object syncSubscriptionStatusAndWait$default(AutomaticPurchaseController automaticPurchaseController, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return automaticPurchaseController.syncSubscriptionStatusAndWait(i, continuation);
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.AutomaticPurchaseController$syncSubscriptionStatusAndWait$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AutomaticPurchaseController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/superwall/sdk/config/models/ConfigurationStatus;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.AutomaticPurchaseController$syncSubscriptionStatusAndWait$2", f = "AutomaticPurchaseController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C58702 extends SuspendLambda implements Function2<ConfigurationStatus, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C58702(Continuation<? super C58702> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C58702 c58702 = new C58702(continuation);
            c58702.L$0 = obj;
            return c58702;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ConfigurationStatus configurationStatus, Continuation<? super Boolean> continuation) {
            return ((C58702) create(configurationStatus, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((ConfigurationStatus) this.L$0) instanceof ConfigurationStatus.Configured);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence syncSubscriptionStatusAndWait$lambda$13$lambda$11(Entitlement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.AutomaticPurchaseController$syncSubscriptionStatusAndWait$4, reason: invalid class name */
    /* JADX INFO: compiled from: AutomaticPurchaseController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.AutomaticPurchaseController$syncSubscriptionStatusAndWait$4", f = "AutomaticPurchaseController.kt", i = {}, l = {387, 388}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $count;
        int label;
        final /* synthetic */ AutomaticPurchaseController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(int i, AutomaticPurchaseController automaticPurchaseController, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$count = i;
            this.this$0 = automaticPurchaseController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$count, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
        
            if (r6.this$0.syncSubscriptionStatusAndWait(r6.$count + 1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Duration.Companion companion = Duration.INSTANCE;
                this.label = 1;
                if (DelayKt.m16537delayVtjQ1oo(DurationKt.toDuration(this.$count, DurationUnit.SECONDS), this) != coroutine_suspended) {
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
            ResultKt.throwOnFailure(obj);
            this.label = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX INFO: renamed from: queryPurchasesOfType-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m13756queryPurchasesOfTypegIAlus(String str, Continuation<? super Result<? extends List<? extends Purchase>>> continuation) {
        AutomaticPurchaseController$queryPurchasesOfType$1 automaticPurchaseController$queryPurchasesOfType$1;
        if (continuation instanceof AutomaticPurchaseController$queryPurchasesOfType$1) {
            automaticPurchaseController$queryPurchasesOfType$1 = (AutomaticPurchaseController$queryPurchasesOfType$1) continuation;
            if ((automaticPurchaseController$queryPurchasesOfType$1.label & Integer.MIN_VALUE) != 0) {
                automaticPurchaseController$queryPurchasesOfType$1.label -= Integer.MIN_VALUE;
            } else {
                automaticPurchaseController$queryPurchasesOfType$1 = new AutomaticPurchaseController$queryPurchasesOfType$1(this, continuation);
            }
        }
        Object objWithTimeoutOrNull = automaticPurchaseController$queryPurchasesOfType$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = automaticPurchaseController$queryPurchasesOfType$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            QueryPurchasesParams queryPurchasesParamsBuild = QueryPurchasesParams.newBuilder().setProductType(str).build();
            Intrinsics.checkNotNullExpressionValue(queryPurchasesParamsBuild, "build(...)");
            if (!this.billingClient.isReady()) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m15024constructorimpl(ResultKt.createFailure(new IllegalStateException("Billing client not ready")));
            }
            this.billingClient.queryPurchasesAsync(queryPurchasesParamsBuild, new PurchasesResponseListener() { // from class: com.superwall.sdk.store.AutomaticPurchaseController$$ExternalSyntheticLambda0
                @Override // com.android.billingclient.api.PurchasesResponseListener
                public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
                    AutomaticPurchaseController.queryPurchasesOfType_gIAlu_s$lambda$14(completableDeferredCompletableDeferred$default, billingResult, list);
                }
            });
            AutomaticPurchaseController$queryPurchasesOfType$3 automaticPurchaseController$queryPurchasesOfType$3 = new AutomaticPurchaseController$queryPurchasesOfType$3(completableDeferredCompletableDeferred$default, null);
            automaticPurchaseController$queryPurchasesOfType$1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(10000L, automaticPurchaseController$queryPurchasesOfType$3, automaticPurchaseController$queryPurchasesOfType$1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        Result result = (Result) objWithTimeoutOrNull;
        if (result != null) {
            return result.getValue();
        }
        Result.Companion companion2 = Result.INSTANCE;
        return Result.m15024constructorimpl(ResultKt.createFailure(new IllegalStateException("Query purchases timed out")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queryPurchasesOfType_gIAlu_s$lambda$14(CompletableDeferred completableDeferred, BillingResult billingResult, List purchasesList) {
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        Intrinsics.checkNotNullParameter(purchasesList, "purchasesList");
        if (billingResult.getResponseCode() != 0) {
            Logger.debug$default(Logger.INSTANCE, LogLevel.error, LogScope.nativePurchaseController, "Unable to query for purchases.", null, null, 24, null);
            Result.Companion companion = Result.INSTANCE;
            completableDeferred.complete(Result.m15023boximpl(Result.m15024constructorimpl(ResultKt.createFailure(new Throwable("Billing query failed with code " + billingResult.getResponseCode())))));
            return;
        }
        Result.Companion companion2 = Result.INSTANCE;
        completableDeferred.complete(Result.m15023boximpl(Result.m15024constructorimpl(purchasesList)));
    }

    private final void acknowledgePurchasesIfNecessary(List<? extends Purchase> purchases) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : purchases) {
            Purchase purchase = (Purchase) obj;
            if (purchase.getPurchaseState() == 1 && !purchase.isAcknowledged()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AcknowledgePurchaseParams acknowledgePurchaseParamsBuild = AcknowledgePurchaseParams.newBuilder().setPurchaseToken(((Purchase) it.next()).getPurchaseToken()).build();
            Intrinsics.checkNotNullExpressionValue(acknowledgePurchaseParamsBuild, "build(...)");
            this.billingClient.acknowledgePurchase(acknowledgePurchaseParamsBuild, new AcknowledgePurchaseResponseListener() { // from class: com.superwall.sdk.store.AutomaticPurchaseController$$ExternalSyntheticLambda2
                @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
                public final void onAcknowledgePurchaseResponse(BillingResult billingResult) {
                    AutomaticPurchaseController.acknowledgePurchasesIfNecessary$lambda$17$lambda$16(billingResult);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void acknowledgePurchasesIfNecessary$lambda$17$lambda$16(BillingResult billingResult) {
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        if (billingResult.getResponseCode() != 0) {
            Logger.debug$default(Logger.INSTANCE, LogLevel.error, LogScope.nativePurchaseController, "Unable to acknowledge purchase.", null, null, 24, null);
        }
    }
}
