package com.superwall.sdk.store.transactions;

import android.app.Activity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import app.notifee.core.event.LogEvent;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.applovin.sdk.AppLovinEventTypes;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.superwall.sdk.Superwall;
import com.superwall.sdk.analytics.internal.TrackingKt;
import com.superwall.sdk.analytics.internal.trackable.InternalSuperwallEvent;
import com.superwall.sdk.analytics.internal.trackable.TrackableSuperwallEvent;
import com.superwall.sdk.analytics.superwall.SuperwallEvents;
import com.superwall.sdk.billing.GoogleBillingWrapper;
import com.superwall.sdk.config.options.SuperwallOptions;
import com.superwall.sdk.delegate.InternalPurchaseResult;
import com.superwall.sdk.delegate.PurchaseResult;
import com.superwall.sdk.delegate.RestorationResult;
import com.superwall.sdk.delegate.subscription_controller.PurchaseController;
import com.superwall.sdk.dependencies.AttributesFactory;
import com.superwall.sdk.dependencies.CacheFactory;
import com.superwall.sdk.dependencies.DeviceHelperFactory;
import com.superwall.sdk.dependencies.EnrichmentFactory;
import com.superwall.sdk.dependencies.HasExternalPurchaseControllerFactory;
import com.superwall.sdk.dependencies.HasInternalPurchaseControllerFactory;
import com.superwall.sdk.dependencies.OptionsFactory;
import com.superwall.sdk.dependencies.StoreTransactionFactory;
import com.superwall.sdk.dependencies.TransactionVerifierFactory;
import com.superwall.sdk.dependencies.TriggerFactory;
import com.superwall.sdk.dependencies.WebToAppFactory;
import com.superwall.sdk.logger.LogLevel;
import com.superwall.sdk.logger.LogScope;
import com.superwall.sdk.logger.Logger;
import com.superwall.sdk.misc.ActivityProvider;
import com.superwall.sdk.misc.AlertControllerFactory;
import com.superwall.sdk.misc.IOScope;
import com.superwall.sdk.misc.ScopesKt;
import com.superwall.sdk.models.entitlements.Entitlement;
import com.superwall.sdk.models.entitlements.SubscriptionStatus;
import com.superwall.sdk.models.paywall.Paywall;
import com.superwall.sdk.paywall.presentation.PaywallInfo;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallResult;
import com.superwall.sdk.paywall.view.PaywallView;
import com.superwall.sdk.paywall.view.PaywallViewState;
import com.superwall.sdk.paywall.view.delegate.PaywallLoadingState;
import com.superwall.sdk.storage.EventsQueue;
import com.superwall.sdk.storage.PurchasingProductdIds;
import com.superwall.sdk.storage.Storage;
import com.superwall.sdk.store.InternalPurchaseController;
import com.superwall.sdk.store.PurchasingObserverState;
import com.superwall.sdk.store.StoreManager;
import com.superwall.sdk.store.abstractions.product.RawStoreProduct;
import com.superwall.sdk.store.abstractions.product.StoreProduct;
import com.superwall.sdk.store.abstractions.transactions.StoreTransaction;
import com.superwall.sdk.store.testmode.TestMode;
import com.superwall.sdk.store.testmode.TestModeTransactionHandler;
import com.superwall.sdk.store.transactions.RestoreType;
import com.superwall.sdk.store.transactions.TransactionError;
import com.superwall.sdk.web.OpenWebRestoreKt;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: TransactionManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002}~BÉ\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012$\b\u0002\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011\u0012F\u0010\u0015\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016\u0012\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00140\u001e\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!\u0012\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0\u001e\u0012\u001e\u0010&\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0'0!\u0012\u0014\b\u0002\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0!\u0012\u001c\u0010)\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001e\u0012\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140!\u00126\u0010+\u001a2\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110-¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\u00140\u0011\u0012]\u0010/\u001aY\b\u0001\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(1\u0012\u0015\u0012\u0013\u0018\u000102¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(3\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(4\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u000100\u00123\b\u0002\u00105\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(1\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000107\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000109\u0012\u0016\b\u0002\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001e¢\u0006\u0004\b;\u0010<J \u0010H\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0080@¢\u0006\u0004\bL\u0010MJ\u0014\u0010N\u001a\u00020\u00142\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00170PJ \u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020T2\b\b\u0002\u0010U\u001a\u00020EH\u0086@¢\u0006\u0002\u0010VJ\"\u0010W\u001a\u00020\u00142\n\b\u0002\u0010X\u001a\u0004\u0018\u00010Y2\u0006\u0010S\u001a\u00020TH\u0082@¢\u0006\u0002\u0010ZJ \u0010[\u001a\u00020\u00142\u0006\u0010\\\u001a\u00020\u00172\u0006\u0010X\u001a\u00020Y2\u0006\u0010S\u001a\u00020TH\u0002J \u0010]\u001a\u00020\u00142\u0006\u0010X\u001a\u00020Y2\u0006\u0010^\u001a\u00020TH\u0080@¢\u0006\u0004\b_\u0010ZJ:\u0010`\u001a\u00020\u00142\u0006\u0010X\u001a\u00020Y2\u0006\u0010S\u001a\u00020T2\u0006\u0010a\u001a\u00020E2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010b2\u0006\u0010U\u001a\u00020EH\u0082@¢\u0006\u0002\u0010cJ\u001e\u0010d\u001a\u00020\u00142\u0006\u0010X\u001a\u00020Y2\u0006\u0010S\u001a\u00020TH\u0082@¢\u0006\u0002\u0010ZJ\u0016\u0010e\u001a\u00020\u00142\u0006\u0010S\u001a\u00020TH\u0082@¢\u0006\u0002\u0010fJ\u0018\u0010g\u001a\u00020h2\b\u0010i\u001a\u0004\u0018\u00010jH\u0086@¢\u0006\u0002\u0010kJ\b\u0010l\u001a\u00020\u0014H\u0002J*\u0010m\u001a\u00020\u00142\n\u0010n\u001a\u00060oj\u0002`p2\u0006\u0010X\u001a\u00020Y2\u0006\u0010J\u001a\u00020qH\u0082@¢\u0006\u0002\u0010rJ0\u0010s\u001a\u00020\u00142\b\u0010t\u001a\u0004\u0018\u00010u2\u0006\u0010X\u001a\u00020Y2\u0006\u0010S\u001a\u00020T2\u0006\u0010a\u001a\u00020EH\u0082@¢\u0006\u0002\u0010vJ>\u0010w\u001a\u00020\u00142\b\b\u0002\u0010x\u001a\u00020y2\u0006\u0010z\u001a\u00020\u00172\u0016\b\u0002\u0010{\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0001\u0018\u00010'2\n\b\u0002\u0010n\u001a\u0004\u0018\u00010|H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010=RP\u0010\u0015\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010>R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00140\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010&\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0'0!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0!X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010)\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010?R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140!X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010+\u001a2\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110-¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\u00140\u0011X\u0082\u0004¢\u0006\u0002\n\u0000Rg\u0010/\u001aY\b\u0001\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(1\u0012\u0015\u0012\u0013\u0018\u000102¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(3\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(4\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u000100X\u0082\u0004¢\u0006\u0004\n\u0002\u0010@R;\u00105\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(1\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010=R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020C0BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010D\u001a\u00020E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006\u007f"}, d2 = {"Lcom/superwall/sdk/store/transactions/TransactionManager;", "", "storeManager", "Lcom/superwall/sdk/store/StoreManager;", "purchaseController", "Lcom/superwall/sdk/delegate/subscription_controller/PurchaseController;", "eventsQueue", "Lcom/superwall/sdk/storage/EventsQueue;", "storage", "Lcom/superwall/sdk/storage/Storage;", "activityProvider", "Lcom/superwall/sdk/misc/ActivityProvider;", "factory", "Lcom/superwall/sdk/store/transactions/TransactionManager$Factory;", "ioScope", "Lcom/superwall/sdk/misc/IOScope;", "track", "Lkotlin/Function2;", "Lcom/superwall/sdk/analytics/internal/trackable/TrackableSuperwallEvent;", "Lkotlin/coroutines/Continuation;", "", "dismiss", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "paywallId", "Lcom/superwall/sdk/paywall/presentation/internal/state/PaywallResult;", "result", "showAlert", "Lkotlin/Function1;", "Lcom/superwall/sdk/misc/AlertControllerFactory$AlertProps;", "subscriptionStatus", "Lkotlin/Function0;", "Lcom/superwall/sdk/models/entitlements/SubscriptionStatus;", "entitlementsById", "", "Lcom/superwall/sdk/models/entitlements/Entitlement;", "allEntitlementsByProductId", "", "webEntitlements", "showRestoreDialogForWeb", "refreshReceipt", "updateState", "cacheKey", "Lcom/superwall/sdk/paywall/view/PaywallViewState$Updates;", "update", "notifyOfTransactionComplete", "Lkotlin/Function4;", "paywallCacheKey", "", "trialEndDate", "productId", "notifyOfTransactionAbandon", "testMode", "Lcom/superwall/sdk/store/testmode/TestMode;", "testModeTransactionHandler", "Lcom/superwall/sdk/store/testmode/TestModeTransactionHandler;", "setSubscriptionStatus", "<init>", "(Lcom/superwall/sdk/store/StoreManager;Lcom/superwall/sdk/delegate/subscription_controller/PurchaseController;Lcom/superwall/sdk/storage/EventsQueue;Lcom/superwall/sdk/storage/Storage;Lcom/superwall/sdk/misc/ActivityProvider;Lcom/superwall/sdk/store/transactions/TransactionManager$Factory;Lcom/superwall/sdk/misc/IOScope;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function2;Lcom/superwall/sdk/store/testmode/TestMode;Lcom/superwall/sdk/store/testmode/TestModeTransactionHandler;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function4;", "transactionsInProgress", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/android/billingclient/api/ProductDetails;", "shouldObserveTransactionFinishingAutomatically", "", "getShouldObserveTransactionFinishingAutomatically", "()Z", "handle", "Lcom/superwall/sdk/delegate/InternalPurchaseResult;", "state", "Lcom/superwall/sdk/store/PurchasingObserverState;", "handle$superwall_release", "(Lcom/superwall/sdk/delegate/InternalPurchaseResult;Lcom/superwall/sdk/store/PurchasingObserverState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePaymentQueue", "removedTransactions", "", FirebaseAnalytics.Event.PURCHASE, "Lcom/superwall/sdk/delegate/PurchaseResult;", "purchaseSource", "Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource;", "shouldDismiss", "(Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "didRestore", AppLovinEventTypes.USER_VIEWED_PRODUCT, "Lcom/superwall/sdk/store/abstractions/product/StoreProduct;", "(Lcom/superwall/sdk/store/abstractions/product/StoreProduct;Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackFailure", "errorMessage", "prepareToPurchase", "source", "prepareToPurchase$superwall_release", "didPurchase", "didStartFreeTrial", "Lcom/android/billingclient/api/Purchase;", "(Lcom/superwall/sdk/store/abstractions/product/StoreProduct;Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource;ZLcom/android/billingclient/api/Purchase;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackCancelled", "handlePendingTransaction", "(Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryToRestorePurchases", "Lcom/superwall/sdk/delegate/RestorationResult;", "paywallView", "Lcom/superwall/sdk/paywall/view/PaywallView;", "(Lcom/superwall/sdk/paywall/view/PaywallView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "askToRestoreFromWeb", "presentAlert", "error", "Ljava/lang/Error;", "Lkotlin/Error;", "Lcom/superwall/sdk/paywall/view/PaywallViewState;", "(Ljava/lang/Error;Lcom/superwall/sdk/store/abstractions/product/StoreProduct;Lcom/superwall/sdk/paywall/view/PaywallViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackTransactionDidSucceed", "transaction", "Lcom/superwall/sdk/store/abstractions/transactions/StoreTransaction;", "(Lcom/superwall/sdk/store/abstractions/transactions/StoreTransaction;Lcom/superwall/sdk/store/abstractions/product/StoreProduct;Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "log", "logLevel", "Lcom/superwall/sdk/logger/LogLevel;", "message", LogEvent.LEVEL_INFO, "", "PurchaseSource", "Factory", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransactionManager {
    private final ActivityProvider activityProvider;
    private final Function0<Map<String, Set<Entitlement>>> allEntitlementsByProductId;
    private final Function3<String, PaywallResult, Continuation<? super Unit>, Object> dismiss;
    private final Function1<String, Set<Entitlement>> entitlementsById;
    private final EventsQueue eventsQueue;
    private final Factory factory;
    private final IOScope ioScope;
    private final Function2<String, Continuation<? super Unit>, Object> notifyOfTransactionAbandon;
    private final Function4<String, Long, String, Continuation<? super Unit>, Object> notifyOfTransactionComplete;
    private final PurchaseController purchaseController;
    private final Function0<Unit> refreshReceipt;
    private final Function1<SubscriptionStatus, Unit> setSubscriptionStatus;
    private final Function1<AlertControllerFactory.AlertProps, Unit> showAlert;
    private final Function1<Continuation<? super Unit>, Object> showRestoreDialogForWeb;
    private final Storage storage;
    private final StoreManager storeManager;
    private final Function0<SubscriptionStatus> subscriptionStatus;
    private final TestMode testMode;
    private final TestModeTransactionHandler testModeTransactionHandler;
    private final Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> track;
    private ConcurrentHashMap<String, ProductDetails> transactionsInProgress;
    private final Function2<String, PaywallViewState.Updates, Unit> updateState;
    private final Function0<Set<Entitlement>> webEntitlements;

    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/superwall/sdk/store/transactions/TransactionManager$Factory;", "Lcom/superwall/sdk/dependencies/OptionsFactory;", "Lcom/superwall/sdk/dependencies/TriggerFactory;", "Lcom/superwall/sdk/dependencies/TransactionVerifierFactory;", "Lcom/superwall/sdk/dependencies/StoreTransactionFactory;", "Lcom/superwall/sdk/dependencies/DeviceHelperFactory;", "Lcom/superwall/sdk/dependencies/CacheFactory;", "Lcom/superwall/sdk/dependencies/HasExternalPurchaseControllerFactory;", "Lcom/superwall/sdk/dependencies/HasInternalPurchaseControllerFactory;", "Lcom/superwall/sdk/dependencies/WebToAppFactory;", "Lcom/superwall/sdk/dependencies/AttributesFactory;", "Lcom/superwall/sdk/dependencies/EnrichmentFactory;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Factory extends OptionsFactory, TriggerFactory, TransactionVerifierFactory, StoreTransactionFactory, DeviceHelperFactory, CacheFactory, HasExternalPurchaseControllerFactory, HasInternalPurchaseControllerFactory, WebToAppFactory, AttributesFactory, EnrichmentFactory {
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$didPurchase$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager", f = "TransactionManager.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 7}, l = {654, 658, 660, EventTypeExtended.EVENT_TYPE_EXTENDED_SK_OVERLAY_DISMISSING_VALUE, 683, 687, 689, 696, 698}, m = "didPurchase", n = {"this", AppLovinEventTypes.USER_VIEWED_PRODUCT, "purchaseSource", "didStartFreeTrial", "shouldDismiss", "this", AppLovinEventTypes.USER_VIEWED_PRODUCT, "purchaseSource", "transaction", "didStartFreeTrial", "shouldDismiss", "this", AppLovinEventTypes.USER_VIEWED_PRODUCT, "purchaseSource", "shouldDismiss", "this", AppLovinEventTypes.USER_VIEWED_PRODUCT, "purchaseSource", FirebaseAnalytics.Event.PURCHASE, "transactionVerifier", "didStartFreeTrial", "this", AppLovinEventTypes.USER_VIEWED_PRODUCT, "purchaseSource", "didStartFreeTrial", "this", AppLovinEventTypes.USER_VIEWED_PRODUCT, "purchaseSource", "didStartFreeTrial", "this", AppLovinEventTypes.USER_VIEWED_PRODUCT, "purchaseSource", "transaction", "didStartFreeTrial"}, s = {"L$0", "L$1", "L$2", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0"})
    static final class C58841 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C58841(Continuation<? super C58841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TransactionManager.this.didPurchase(null, null, false, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$didRestore$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager", f = "TransactionManager.kt", i = {0, 0, 0, 1, 1}, l = {447, 472, 476}, m = "didRestore", n = {"this", AppLovinEventTypes.USER_VIEWED_PRODUCT, "purchaseSource", "this", "purchaseSource"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C58851 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C58851(Continuation<? super C58851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TransactionManager.this.didRestore(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$handlePendingTransaction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager", f = "TransactionManager.kt", i = {0}, l = {797, 825}, m = "handlePendingTransaction", n = {"this"}, s = {"L$0"})
    static final class C58861 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C58861(Continuation<? super C58861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TransactionManager.this.handlePendingTransaction(null, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$purchase$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager", f = "TransactionManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 4, 4, 4, 4, 4, 5, 6, 7, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 10, 11, 11, 11, 11, 11, 12, 13, 14}, l = {307, 308, 314, TypedValues.AttributesType.TYPE_EASING, 328, 332, 346, 349, 367, 369, 387, 394, 404, 426, 430}, m = FirebaseAnalytics.Event.PURCHASE, n = {"this", "purchaseSource", AppLovinEventTypes.USER_VIEWED_PRODUCT, "shouldDismiss", "this", "purchaseSource", AppLovinEventTypes.USER_VIEWED_PRODUCT, "shouldDismiss", "this", "purchaseSource", AppLovinEventTypes.USER_VIEWED_PRODUCT, "result", "shouldDismiss", "result", "this", "purchaseSource", AppLovinEventTypes.USER_VIEWED_PRODUCT, "result", "superwallOptions", "result", "result", "result", "this", "purchaseSource", AppLovinEventTypes.USER_VIEWED_PRODUCT, "rawStoreProduct", "productDetails", "activity", "shouldDismiss", "this", "purchaseSource", AppLovinEventTypes.USER_VIEWED_PRODUCT, "rawStoreProduct", "shouldDismiss", "result", "this", "purchaseSource", AppLovinEventTypes.USER_VIEWED_PRODUCT, "result", "shouldShowPurchaseFailureAlert", "result", "result", "result"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$0", "L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$0", "L$0"})
    static final class C58891 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C58891(Continuation<? super C58891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TransactionManager.this.purchase(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$trackCancelled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager", f = "TransactionManager.kt", i = {0, 0, 1, 1}, l = {735, 737, 766}, m = "trackCancelled", n = {"this", "paywallInfo", "this", "paywallInfo"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C58901 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C58901(Continuation<? super C58901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TransactionManager.this.trackCancelled(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$trackTransactionDidSucceed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager", f = "TransactionManager.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 6, 6, 6, 7, 7, 7}, l = {1018, 1019, 1026, 1028, 1032, 1036, 1055, 1056, 1064, 1069, 1076}, m = "trackTransactionDidSucceed", n = {"this", AppLovinEventTypes.USER_VIEWED_PRODUCT, "purchaseSource", "trialEnd", "paywallInfo", "didStartFreeTrial", "this", AppLovinEventTypes.USER_VIEWED_PRODUCT, "purchaseSource", "trialEnd", "paywallInfo", "didStartFreeTrial", "this", AppLovinEventTypes.USER_VIEWED_PRODUCT, "paywallInfo", "didStartFreeTrial", "this", AppLovinEventTypes.USER_VIEWED_PRODUCT, "didStartFreeTrial", "this", AppLovinEventTypes.USER_VIEWED_PRODUCT, "didStartFreeTrial"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
    static final class C58951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C58951(Continuation<? super C58951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TransactionManager.this.trackTransactionDidSucceed(null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$tryToRestorePurchases$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager", f = "TransactionManager.kt", i = {0, 1, 1, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 5, 6, 6, 6, 6}, l = {841, 852, 858, 865, 881, 888, 914}, m = "tryToRestorePurchases", n = {"this", "this", "paywallView", "this", "paywallView", "this", "paywallView", "restorationResult", "status", "webEntitlements", "hasRestored", "hasEntitlements", "this", "paywallView", "restorationResult", "restorationResult", "this", "paywallView", "restorationResult", "webToAppEnabled"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$0", "L$0", "L$1", "L$2", "Z$0"})
    static final class C58961 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C58961(Continuation<? super C58961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TransactionManager.this.tryToRestorePurchases(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TransactionManager(StoreManager storeManager, PurchaseController purchaseController, EventsQueue eventsQueue, Storage storage, ActivityProvider activityProvider, Factory factory, IOScope ioScope, Function2<? super TrackableSuperwallEvent, ? super Continuation<? super Unit>, ? extends Object> track, Function3<? super String, ? super PaywallResult, ? super Continuation<? super Unit>, ? extends Object> dismiss, Function1<? super AlertControllerFactory.AlertProps, Unit> showAlert, Function0<? extends SubscriptionStatus> subscriptionStatus, Function1<? super String, ? extends Set<Entitlement>> entitlementsById, Function0<? extends Map<String, ? extends Set<Entitlement>>> allEntitlementsByProductId, Function0<? extends Set<Entitlement>> webEntitlements, Function1<? super Continuation<? super Unit>, ? extends Object> showRestoreDialogForWeb, Function0<Unit> refreshReceipt, Function2<? super String, ? super PaywallViewState.Updates, Unit> updateState, Function4<? super String, ? super Long, ? super String, ? super Continuation<? super Unit>, ? extends Object> notifyOfTransactionComplete, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> notifyOfTransactionAbandon, TestMode testMode, TestModeTransactionHandler testModeTransactionHandler, Function1<? super SubscriptionStatus, Unit> function1) {
        Intrinsics.checkNotNullParameter(storeManager, "storeManager");
        Intrinsics.checkNotNullParameter(purchaseController, "purchaseController");
        Intrinsics.checkNotNullParameter(eventsQueue, "eventsQueue");
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(activityProvider, "activityProvider");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        Intrinsics.checkNotNullParameter(showAlert, "showAlert");
        Intrinsics.checkNotNullParameter(subscriptionStatus, "subscriptionStatus");
        Intrinsics.checkNotNullParameter(entitlementsById, "entitlementsById");
        Intrinsics.checkNotNullParameter(allEntitlementsByProductId, "allEntitlementsByProductId");
        Intrinsics.checkNotNullParameter(webEntitlements, "webEntitlements");
        Intrinsics.checkNotNullParameter(showRestoreDialogForWeb, "showRestoreDialogForWeb");
        Intrinsics.checkNotNullParameter(refreshReceipt, "refreshReceipt");
        Intrinsics.checkNotNullParameter(updateState, "updateState");
        Intrinsics.checkNotNullParameter(notifyOfTransactionComplete, "notifyOfTransactionComplete");
        Intrinsics.checkNotNullParameter(notifyOfTransactionAbandon, "notifyOfTransactionAbandon");
        this.storeManager = storeManager;
        this.purchaseController = purchaseController;
        this.eventsQueue = eventsQueue;
        this.storage = storage;
        this.activityProvider = activityProvider;
        this.factory = factory;
        this.ioScope = ioScope;
        this.track = track;
        this.dismiss = dismiss;
        this.showAlert = showAlert;
        this.subscriptionStatus = subscriptionStatus;
        this.entitlementsById = entitlementsById;
        this.allEntitlementsByProductId = allEntitlementsByProductId;
        this.webEntitlements = webEntitlements;
        this.showRestoreDialogForWeb = showRestoreDialogForWeb;
        this.refreshReceipt = refreshReceipt;
        this.updateState = updateState;
        this.notifyOfTransactionComplete = notifyOfTransactionComplete;
        this.notifyOfTransactionAbandon = notifyOfTransactionAbandon;
        this.testMode = testMode;
        this.testModeTransactionHandler = testModeTransactionHandler;
        this.setSubscriptionStatus = function1;
        this.transactionsInProgress = new ConcurrentHashMap<>();
        if (getShouldObserveTransactionFinishingAutomatically()) {
            BuildersKt__Builders_commonKt.launch$default(ioScope, null, null, new AnonymousClass5(null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/superwall/sdk/analytics/internal/trackable/TrackableSuperwallEvent;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager$1", f = "TransactionManager.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(TrackableSuperwallEvent trackableSuperwallEvent, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(trackableSuperwallEvent, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TrackableSuperwallEvent trackableSuperwallEvent = (TrackableSuperwallEvent) this.L$0;
                this.label = 1;
                if (TrackingKt.track(Superwall.INSTANCE.getInstance(), trackableSuperwallEvent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((Result) obj).getValue();
            }
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ TransactionManager(StoreManager storeManager, PurchaseController purchaseController, EventsQueue eventsQueue, Storage storage, ActivityProvider activityProvider, Factory factory, IOScope iOScope, Function2 function2, Function3 function3, Function1 function1, Function0 function0, Function1 function12, Function0 function02, Function0 function03, Function1 function13, Function0 function04, Function2 function22, Function4 function4, Function2 function23, TestMode testMode, TestModeTransactionHandler testModeTransactionHandler, Function1 function14, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(storeManager, purchaseController, eventsQueue, storage, activityProvider, factory, iOScope, (i & 128) != 0 ? new AnonymousClass1(null) : function2, function3, function1, (i & 1024) != 0 ? new Function0() { // from class: com.superwall.sdk.store.transactions.TransactionManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TransactionManager._init_$lambda$0();
            }
        } : function0, function12, function02, (i & 8192) != 0 ? new Function0() { // from class: com.superwall.sdk.store.transactions.TransactionManager$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TransactionManager._init_$lambda$1();
            }
        } : function03, function13, function04, function22, function4, (262144 & i) != 0 ? new AnonymousClass4(null) : function23, (524288 & i) != 0 ? null : testMode, (1048576 & i) != 0 ? null : testModeTransactionHandler, (i & 2097152) != 0 ? null : function14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SubscriptionStatus _init_$lambda$0() {
        return Superwall.INSTANCE.getInstance().getEntitlements().getStatus().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set _init_$lambda$1() {
        return Superwall.INSTANCE.getInstance().getEntitlements().getWeb();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$4, reason: invalid class name */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager$4", f = "TransactionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource;", "", "<init>", "()V", "Internal", "ExternalPurchase", "ObserverMode", "Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource$ExternalPurchase;", "Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource$Internal;", "Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource$ObserverMode;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class PurchaseSource {
        public /* synthetic */ PurchaseSource(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PurchaseSource() {
        }

        /* JADX INFO: compiled from: TransactionManager.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource$Internal;", "Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource;", "productId", "", "state", "Lcom/superwall/sdk/paywall/view/PaywallViewState;", "<init>", "(Ljava/lang/String;Lcom/superwall/sdk/paywall/view/PaywallViewState;)V", "getProductId", "()Ljava/lang/String;", "getState", "()Lcom/superwall/sdk/paywall/view/PaywallViewState;", "paywallInfo", "Lcom/superwall/sdk/paywall/presentation/PaywallInfo;", "getPaywallInfo", "()Lcom/superwall/sdk/paywall/presentation/PaywallInfo;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Internal extends PurchaseSource {
            private final String productId;
            private final PaywallViewState state;

            public static /* synthetic */ Internal copy$default(Internal internal, String str, PaywallViewState paywallViewState, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = internal.productId;
                }
                if ((i & 2) != 0) {
                    paywallViewState = internal.state;
                }
                return internal.copy(str, paywallViewState);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final PaywallViewState getState() {
                return this.state;
            }

            public final Internal copy(String productId, PaywallViewState state) {
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(state, "state");
                return new Internal(productId, state);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Internal)) {
                    return false;
                }
                Internal internal = (Internal) other;
                return Intrinsics.areEqual(this.productId, internal.productId) && Intrinsics.areEqual(this.state, internal.state);
            }

            public int hashCode() {
                return (this.productId.hashCode() * 31) + this.state.hashCode();
            }

            public String toString() {
                return "Internal(productId=" + this.productId + ", state=" + this.state + ")";
            }

            public final String getProductId() {
                return this.productId;
            }

            public final PaywallViewState getState() {
                return this.state;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Internal(String productId, PaywallViewState state) {
                super(null);
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(state, "state");
                this.productId = productId;
                this.state = state;
            }

            public final PaywallInfo getPaywallInfo() {
                return this.state.getInfo();
            }
        }

        /* JADX INFO: compiled from: TransactionManager.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource$ExternalPurchase;", "Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource;", AppLovinEventTypes.USER_VIEWED_PRODUCT, "Lcom/superwall/sdk/store/abstractions/product/StoreProduct;", "<init>", "(Lcom/superwall/sdk/store/abstractions/product/StoreProduct;)V", "getProduct", "()Lcom/superwall/sdk/store/abstractions/product/StoreProduct;", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class ExternalPurchase extends PurchaseSource {
            private final StoreProduct product;

            public static /* synthetic */ ExternalPurchase copy$default(ExternalPurchase externalPurchase, StoreProduct storeProduct, int i, Object obj) {
                if ((i & 1) != 0) {
                    storeProduct = externalPurchase.product;
                }
                return externalPurchase.copy(storeProduct);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final StoreProduct getProduct() {
                return this.product;
            }

            public final ExternalPurchase copy(StoreProduct product) {
                Intrinsics.checkNotNullParameter(product, "product");
                return new ExternalPurchase(product);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ExternalPurchase) && Intrinsics.areEqual(this.product, ((ExternalPurchase) other).product);
            }

            public int hashCode() {
                return this.product.hashCode();
            }

            public String toString() {
                return "ExternalPurchase(product=" + this.product + ")";
            }

            public final StoreProduct getProduct() {
                return this.product;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ExternalPurchase(StoreProduct product) {
                super(null);
                Intrinsics.checkNotNullParameter(product, "product");
                this.product = product;
            }
        }

        /* JADX INFO: compiled from: TransactionManager.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource$ObserverMode;", "Lcom/superwall/sdk/store/transactions/TransactionManager$PurchaseSource;", AppLovinEventTypes.USER_VIEWED_PRODUCT, "Lcom/superwall/sdk/store/abstractions/product/StoreProduct;", "<init>", "(Lcom/superwall/sdk/store/abstractions/product/StoreProduct;)V", "getProduct", "()Lcom/superwall/sdk/store/abstractions/product/StoreProduct;", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class ObserverMode extends PurchaseSource {
            private final StoreProduct product;

            public static /* synthetic */ ObserverMode copy$default(ObserverMode observerMode, StoreProduct storeProduct, int i, Object obj) {
                if ((i & 1) != 0) {
                    storeProduct = observerMode.product;
                }
                return observerMode.copy(storeProduct);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final StoreProduct getProduct() {
                return this.product;
            }

            public final ObserverMode copy(StoreProduct product) {
                Intrinsics.checkNotNullParameter(product, "product");
                return new ObserverMode(product);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ObserverMode) && Intrinsics.areEqual(this.product, ((ObserverMode) other).product);
            }

            public int hashCode() {
                return this.product.hashCode();
            }

            public String toString() {
                return "ObserverMode(product=" + this.product + ")";
            }

            public final StoreProduct getProduct() {
                return this.product;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ObserverMode(StoreProduct product) {
                super(null);
                Intrinsics.checkNotNullParameter(product, "product");
                this.product = product;
            }
        }
    }

    private final boolean getShouldObserveTransactionFinishingAutomatically() {
        return this.factory.makeSuperwallOptions().getShouldObservePurchases();
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$5, reason: invalid class name */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager$5", f = "TransactionManager.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionManager.this.new AnonymousClass5(continuation);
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
                if (FlowKt.collectLatest(FlowKt.filterNotNull(FlowKt.dropWhile(FlowKt.asSharedFlow(TransactionManager.this.storeManager.getBilling().getPurchaseResults()), new AnonymousClass1(TransactionManager.this, null))), new AnonymousClass2(TransactionManager.this, null), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$5$1, reason: invalid class name */
        /* JADX INFO: compiled from: TransactionManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/superwall/sdk/delegate/InternalPurchaseResult;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager$5$1", f = "TransactionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<InternalPurchaseResult, Continuation<? super Boolean>, Object> {
            int label;
            final /* synthetic */ TransactionManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(TransactionManager transactionManager, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = transactionManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InternalPurchaseResult internalPurchaseResult, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(internalPurchaseResult, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(this.this$0.transactionsInProgress.isEmpty());
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$5$2, reason: invalid class name */
        /* JADX INFO: compiled from: TransactionManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/superwall/sdk/delegate/InternalPurchaseResult;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager$5$2", f = "TransactionManager.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<InternalPurchaseResult, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ TransactionManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(TransactionManager transactionManager, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = transactionManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InternalPurchaseResult internalPurchaseResult, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(internalPurchaseResult, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Throwable th;
                PurchasingObserverState.PurchaseError purchaseError;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    InternalPurchaseResult internalPurchaseResult = (InternalPurchaseResult) this.L$0;
                    if (internalPurchaseResult instanceof InternalPurchaseResult.Purchased) {
                        InternalPurchaseResult.Purchased purchased = (InternalPurchaseResult.Purchased) internalPurchaseResult;
                        List<String> products = purchased.getPurchase().getProducts();
                        Intrinsics.checkNotNullExpressionValue(products, "getProducts(...)");
                        TransactionManager transactionManager = this.this$0;
                        Iterator<T> it = products.iterator();
                        while (it.hasNext()) {
                            transactionManager.transactionsInProgress.remove((String) it.next());
                        }
                        BillingResult billingResultBuild = BillingResult.newBuilder().setResponseCode(0).build();
                        Intrinsics.checkNotNullExpressionValue(billingResultBuild, "build(...)");
                        purchaseError = new PurchasingObserverState.PurchaseResult(billingResultBuild, CollectionsKt.listOf(purchased.getPurchase()));
                    } else if (internalPurchaseResult instanceof InternalPurchaseResult.Cancelled) {
                        Set setEntrySet = this.this$0.transactionsInProgress.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                        Object objLast = CollectionsKt.last(setEntrySet);
                        Intrinsics.checkNotNullExpressionValue(objLast, "last(...)");
                        this.this$0.transactionsInProgress.remove(((Map.Entry) objLast).getKey());
                        BillingResult billingResultBuild2 = BillingResult.newBuilder().setResponseCode(1).build();
                        Intrinsics.checkNotNullExpressionValue(billingResultBuild2, "build(...)");
                        purchaseError = new PurchasingObserverState.PurchaseResult(billingResultBuild2, CollectionsKt.emptyList());
                    } else {
                        Set setEntrySet2 = this.this$0.transactionsInProgress.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
                        Object objLast2 = CollectionsKt.last(setEntrySet2);
                        Intrinsics.checkNotNullExpressionValue(objLast2, "last(...)");
                        Map.Entry entry = (Map.Entry) objLast2;
                        this.this$0.transactionsInProgress.remove(entry.getKey());
                        InternalPurchaseResult.Failed failed = internalPurchaseResult instanceof InternalPurchaseResult.Failed ? (InternalPurchaseResult.Failed) internalPurchaseResult : null;
                        if (failed == null || (th = failed.getError()) == null) {
                            th = new Throwable("Unknown error");
                        }
                        Object value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                        purchaseError = new PurchasingObserverState.PurchaseError((ProductDetails) value, th);
                    }
                    this.label = 1;
                    if (this.this$0.handle$superwall_release(internalPurchaseResult, purchaseError, this) == coroutine_suspended) {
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
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x032a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x0363 -> B:102:0x0368). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0106 -> B:32:0x0127). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0167 -> B:40:0x016f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0177 -> B:42:0x017e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x025d -> B:72:0x0282). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x02b4 -> B:80:0x02b9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x02c2 -> B:82:0x02c7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x02ff -> B:92:0x0324). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x0355 -> B:100:0x035a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handle$superwall_release(InternalPurchaseResult internalPurchaseResult, PurchasingObserverState purchasingObserverState, Continuation<? super Unit> continuation) {
        TransactionManager$handle$1 transactionManager$handle$1;
        Iterator it;
        TransactionManager transactionManager;
        Iterator it2;
        TransactionManager transactionManager2;
        String message;
        TransactionManager transactionManager3;
        Map.Entry entry;
        Iterator it3;
        TransactionManager transactionManager4;
        if (continuation instanceof TransactionManager$handle$1) {
            transactionManager$handle$1 = (TransactionManager$handle$1) continuation;
            if ((transactionManager$handle$1.label & Integer.MIN_VALUE) != 0) {
                transactionManager$handle$1.label -= Integer.MIN_VALUE;
            } else {
                transactionManager$handle$1 = new TransactionManager$handle$1(this, continuation);
            }
        }
        Object obj = transactionManager$handle$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = transactionManager$handle$1.label;
        PlayBillingErrors playBillingErrorsFromCode = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.transactionsInProgress.isEmpty()) {
                Logger.debug$default(Logger.INSTANCE, LogLevel.error, LogScope.paywallTransactions, "Transactions in progress is empty but a transaction was attempted to be handled. This is likely a bug. Have you tracked the purchase start?", null, null, 24, null);
                return Unit.INSTANCE;
            }
            Set<Map.Entry<String, ProductDetails>> setEntrySet = this.transactionsInProgress.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Object objLast = CollectionsKt.last(setEntrySet);
            Intrinsics.checkNotNullExpressionValue(objLast, "last(...)");
            Map.Entry entry2 = (Map.Entry) objLast;
            if (internalPurchaseResult instanceof InternalPurchaseResult.Purchased) {
                this.refreshReceipt.invoke();
                this.transactionsInProgress.remove(entry2.getKey());
                Intrinsics.checkNotNull(purchasingObserverState, "null cannot be cast to non-null type com.superwall.sdk.store.PurchasingObserverState.PurchaseResult");
                List<Purchase> purchases = ((PurchasingObserverState.PurchaseResult) purchasingObserverState).getPurchases();
                if (purchases != null) {
                    it3 = purchases.iterator();
                    transactionManager4 = this;
                    if (it3.hasNext()) {
                    }
                }
            } else {
                if (internalPurchaseResult instanceof InternalPurchaseResult.Cancelled) {
                    RawStoreProduct.Companion companion = RawStoreProduct.INSTANCE;
                    Object value = entry2.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    StoreProduct storeProduct = new StoreProduct(companion.from((ProductDetails) value));
                    PurchaseSource.ObserverMode observerMode = new PurchaseSource.ObserverMode(storeProduct);
                    transactionManager$handle$1.L$0 = this;
                    transactionManager$handle$1.L$1 = entry2;
                    transactionManager$handle$1.label = 2;
                    if (trackCancelled(storeProduct, observerMode, transactionManager$handle$1) != coroutine_suspended) {
                        transactionManager3 = this;
                        entry = entry2;
                    }
                    return coroutine_suspended;
                }
                if (internalPurchaseResult instanceof InternalPurchaseResult.Failed) {
                    this.transactionsInProgress.remove(entry2.getKey());
                    Intrinsics.checkNotNull(purchasingObserverState, "null cannot be cast to non-null type com.superwall.sdk.store.PurchasingObserverState.PurchaseError");
                    PurchasingObserverState.PurchaseError purchaseError = (PurchasingObserverState.PurchaseError) purchasingObserverState;
                    StoreProduct storeProduct2 = new StoreProduct(RawStoreProduct.INSTANCE.from(purchaseError.getProduct()));
                    String localizedMessage = purchaseError.getError().getLocalizedMessage();
                    if (localizedMessage != null) {
                        try {
                            playBillingErrorsFromCode = PlayBillingErrors.INSTANCE.fromCode(localizedMessage);
                        } catch (Throwable unused) {
                            Logger.debug$default(Logger.INSTANCE, LogLevel.error, LogScope.nativePurchaseController, "Play store issue occured, code: " + localizedMessage, null, null, 24, null);
                        }
                        if (playBillingErrorsFromCode == null || (message = playBillingErrorsFromCode.getMessage()) == null) {
                            message = "Unknown error";
                        }
                        trackFailure(message, storeProduct2, new PurchaseSource.ObserverMode(storeProduct2));
                    }
                } else if (Intrinsics.areEqual(internalPurchaseResult, InternalPurchaseResult.Pending.INSTANCE)) {
                    Intrinsics.checkNotNull(purchasingObserverState, "null cannot be cast to non-null type com.superwall.sdk.store.PurchasingObserverState.PurchaseResult");
                    this.transactionsInProgress.remove(entry2.getKey());
                    List<Purchase> purchases2 = ((PurchasingObserverState.PurchaseResult) purchasingObserverState).getPurchases();
                    if (purchases2 != null) {
                        it2 = purchases2.iterator();
                        transactionManager2 = this;
                        if (it2.hasNext()) {
                        }
                    }
                } else {
                    if (!Intrinsics.areEqual(internalPurchaseResult, InternalPurchaseResult.Restored.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Intrinsics.checkNotNull(purchasingObserverState, "null cannot be cast to non-null type com.superwall.sdk.store.PurchasingObserverState.PurchaseResult");
                    this.transactionsInProgress.remove(entry2.getKey());
                    List<Purchase> purchases3 = ((PurchasingObserverState.PurchaseResult) purchasingObserverState).getPurchases();
                    if (purchases3 != null) {
                        it = purchases3.iterator();
                        transactionManager = this;
                        if (it.hasNext()) {
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i == 1) {
            Collection collection = (Collection) transactionManager$handle$1.L$5;
            Iterator it4 = (Iterator) transactionManager$handle$1.L$4;
            Collection collection2 = (Collection) transactionManager$handle$1.L$3;
            Purchase purchase = (Purchase) transactionManager$handle$1.L$2;
            Iterator it5 = (Iterator) transactionManager$handle$1.L$1;
            TransactionManager transactionManager5 = (TransactionManager) transactionManager$handle$1.L$0;
            ResultKt.throwOnFailure(obj);
            Unit unit = Unit.INSTANCE;
            Purchase purchase2 = purchase;
            TransactionManager transactionManager6 = transactionManager5;
            Iterator it6 = it4;
            Iterator it7 = it5;
            collection.add(unit);
            collection = collection2;
            Iterator it8 = it6;
            Purchase purchase3 = purchase2;
            if (!it8.hasNext()) {
                String str = (String) it8.next();
                StoreManager storeManager = transactionManager6.storeManager;
                Intrinsics.checkNotNull(str);
                StoreProduct productFromCache = storeManager.getProductFromCache(str);
                if (productFromCache != null) {
                    PurchaseSource.ObserverMode observerMode2 = new PurchaseSource.ObserverMode(productFromCache);
                    boolean hasFreeTrial = productFromCache.getHasFreeTrial();
                    transactionManager$handle$1.L$0 = transactionManager6;
                    transactionManager$handle$1.L$1 = it7;
                    transactionManager$handle$1.L$2 = purchase3;
                    transactionManager$handle$1.L$3 = collection;
                    transactionManager$handle$1.L$4 = it8;
                    transactionManager$handle$1.L$5 = collection;
                    transactionManager$handle$1.label = 1;
                    Purchase purchase4 = purchase3;
                    TransactionManager$handle$1 transactionManager$handle$12 = transactionManager$handle$1;
                    if (transactionManager6.didPurchase(productFromCache, observerMode2, hasFreeTrial, purchase4, true, transactionManager$handle$12) != coroutine_suspended) {
                        it5 = it7;
                        it4 = it8;
                        transactionManager5 = transactionManager6;
                        purchase = purchase4;
                        transactionManager$handle$1 = transactionManager$handle$12;
                        collection2 = collection;
                        Unit unit2 = Unit.INSTANCE;
                        Purchase purchase22 = purchase;
                        TransactionManager transactionManager62 = transactionManager5;
                        Iterator it62 = it4;
                        Iterator it72 = it5;
                        collection.add(unit2);
                        collection = collection2;
                        Iterator it82 = it62;
                        Purchase purchase32 = purchase22;
                        if (!it82.hasNext()) {
                            it3 = it72;
                            transactionManager4 = transactionManager62;
                            if (it3.hasNext()) {
                                purchase32 = (Purchase) it3.next();
                                List<String> products = purchase32.getProducts();
                                Intrinsics.checkNotNullExpressionValue(products, "getProducts(...)");
                                List<String> list = products;
                                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                                it82 = list.iterator();
                                transactionManager62 = transactionManager4;
                                it72 = it3;
                                collection = arrayList;
                                if (!it82.hasNext()) {
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                }
                purchase22 = purchase32;
                it62 = it82;
                unit2 = null;
                collection2 = collection;
                collection.add(unit2);
                collection = collection2;
                Iterator it822 = it62;
                Purchase purchase322 = purchase22;
                if (!it822.hasNext()) {
                }
            }
        } else if (i == 2) {
            entry = (Map.Entry) transactionManager$handle$1.L$1;
            transactionManager3 = (TransactionManager) transactionManager$handle$1.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i == 3) {
            Collection collection3 = (Collection) transactionManager$handle$1.L$4;
            Iterator it9 = (Iterator) transactionManager$handle$1.L$3;
            Collection collection4 = (Collection) transactionManager$handle$1.L$2;
            Iterator it10 = (Iterator) transactionManager$handle$1.L$1;
            TransactionManager transactionManager7 = (TransactionManager) transactionManager$handle$1.L$0;
            ResultKt.throwOnFailure(obj);
            Unit unit3 = Unit.INSTANCE;
            TransactionManager$handle$1 transactionManager$handle$13 = transactionManager$handle$1;
            Iterator it11 = it9;
            Iterator it12 = it10;
            TransactionManager$handle$1 transactionManager$handle$14 = transactionManager$handle$13;
            collection3.add(unit3);
            Iterator it13 = it11;
            collection3 = collection4;
            TransactionManager$handle$1 transactionManager$handle$15 = transactionManager$handle$14;
            TransactionManager transactionManager8 = transactionManager7;
            if (!it13.hasNext()) {
                String str2 = (String) it13.next();
                StoreManager storeManager2 = transactionManager8.storeManager;
                Intrinsics.checkNotNull(str2);
                StoreProduct productFromCache2 = storeManager2.getProductFromCache(str2);
                if (productFromCache2 != null) {
                    PurchaseSource.ObserverMode observerMode3 = new PurchaseSource.ObserverMode(productFromCache2);
                    transactionManager$handle$15.L$0 = transactionManager8;
                    transactionManager$handle$15.L$1 = it12;
                    transactionManager$handle$15.L$2 = collection3;
                    transactionManager$handle$15.L$3 = it13;
                    transactionManager$handle$15.L$4 = collection3;
                    transactionManager$handle$15.label = 3;
                    if (transactionManager8.handlePendingTransaction(observerMode3, transactionManager$handle$15) != coroutine_suspended) {
                        it10 = it12;
                        it9 = it13;
                        transactionManager7 = transactionManager8;
                        transactionManager$handle$1 = transactionManager$handle$15;
                        collection4 = collection3;
                        Unit unit32 = Unit.INSTANCE;
                        TransactionManager$handle$1 transactionManager$handle$132 = transactionManager$handle$1;
                        Iterator it112 = it9;
                        Iterator it122 = it10;
                        TransactionManager$handle$1 transactionManager$handle$142 = transactionManager$handle$132;
                        collection3.add(unit32);
                        Iterator it132 = it112;
                        collection3 = collection4;
                        TransactionManager$handle$1 transactionManager$handle$152 = transactionManager$handle$142;
                        TransactionManager transactionManager82 = transactionManager7;
                        if (!it132.hasNext()) {
                            it2 = it122;
                            transactionManager2 = transactionManager82;
                            transactionManager$handle$1 = transactionManager$handle$152;
                            if (it2.hasNext()) {
                                List<String> products2 = ((Purchase) it2.next()).getProducts();
                                Intrinsics.checkNotNullExpressionValue(products2, "getProducts(...)");
                                List<String> list2 = products2;
                                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                                it132 = list2.iterator();
                                TransactionManager transactionManager9 = transactionManager2;
                                it122 = it2;
                                collection3 = arrayList2;
                                transactionManager$handle$152 = transactionManager$handle$1;
                                transactionManager82 = transactionManager9;
                                if (!it132.hasNext()) {
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                }
                transactionManager7 = transactionManager82;
                transactionManager$handle$142 = transactionManager$handle$152;
                collection4 = collection3;
                it112 = it132;
                unit32 = null;
                collection3.add(unit32);
                Iterator it1322 = it112;
                collection3 = collection4;
                TransactionManager$handle$1 transactionManager$handle$1522 = transactionManager$handle$142;
                TransactionManager transactionManager822 = transactionManager7;
                if (!it1322.hasNext()) {
                }
            }
        } else {
            if (i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Collection collection5 = (Collection) transactionManager$handle$1.L$4;
            Iterator it14 = (Iterator) transactionManager$handle$1.L$3;
            Collection collection6 = (Collection) transactionManager$handle$1.L$2;
            Iterator it15 = (Iterator) transactionManager$handle$1.L$1;
            TransactionManager transactionManager10 = (TransactionManager) transactionManager$handle$1.L$0;
            ResultKt.throwOnFailure(obj);
            Unit unit4 = Unit.INSTANCE;
            TransactionManager$handle$1 transactionManager$handle$16 = transactionManager$handle$1;
            Iterator it16 = it14;
            Iterator it17 = it15;
            TransactionManager$handle$1 transactionManager$handle$17 = transactionManager$handle$16;
            collection5.add(unit4);
            Iterator it18 = it16;
            collection5 = collection6;
            TransactionManager$handle$1 transactionManager$handle$18 = transactionManager$handle$17;
            TransactionManager transactionManager11 = transactionManager10;
            if (!it18.hasNext()) {
                String str3 = (String) it18.next();
                StoreManager storeManager3 = transactionManager11.storeManager;
                Intrinsics.checkNotNull(str3);
                StoreProduct productFromCache3 = storeManager3.getProductFromCache(str3);
                if (productFromCache3 != null) {
                    PurchaseSource.ObserverMode observerMode4 = new PurchaseSource.ObserverMode(productFromCache3);
                    transactionManager$handle$18.L$0 = transactionManager11;
                    transactionManager$handle$18.L$1 = it17;
                    transactionManager$handle$18.L$2 = collection5;
                    transactionManager$handle$18.L$3 = it18;
                    transactionManager$handle$18.L$4 = collection5;
                    transactionManager$handle$18.label = 4;
                    if (transactionManager11.didRestore(productFromCache3, observerMode4, transactionManager$handle$18) != coroutine_suspended) {
                        it15 = it17;
                        it14 = it18;
                        transactionManager10 = transactionManager11;
                        transactionManager$handle$1 = transactionManager$handle$18;
                        collection6 = collection5;
                        Unit unit42 = Unit.INSTANCE;
                        TransactionManager$handle$1 transactionManager$handle$162 = transactionManager$handle$1;
                        Iterator it162 = it14;
                        Iterator it172 = it15;
                        TransactionManager$handle$1 transactionManager$handle$172 = transactionManager$handle$162;
                        collection5.add(unit42);
                        Iterator it182 = it162;
                        collection5 = collection6;
                        TransactionManager$handle$1 transactionManager$handle$182 = transactionManager$handle$172;
                        TransactionManager transactionManager112 = transactionManager10;
                        if (!it182.hasNext()) {
                            it = it172;
                            transactionManager = transactionManager112;
                            transactionManager$handle$1 = transactionManager$handle$182;
                            if (it.hasNext()) {
                                List<String> products3 = ((Purchase) it.next()).getProducts();
                                Intrinsics.checkNotNullExpressionValue(products3, "getProducts(...)");
                                List<String> list3 = products3;
                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                                it182 = list3.iterator();
                                TransactionManager transactionManager12 = transactionManager;
                                it172 = it;
                                collection5 = arrayList3;
                                transactionManager$handle$182 = transactionManager$handle$1;
                                transactionManager112 = transactionManager12;
                                if (!it182.hasNext()) {
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                }
                transactionManager10 = transactionManager112;
                transactionManager$handle$172 = transactionManager$handle$182;
                collection6 = collection5;
                it162 = it182;
                unit42 = null;
                collection5.add(unit42);
                Iterator it1822 = it162;
                collection5 = collection6;
                TransactionManager$handle$1 transactionManager$handle$1822 = transactionManager$handle$172;
                TransactionManager transactionManager1122 = transactionManager10;
                if (!it1822.hasNext()) {
                }
            }
        }
        transactionManager3.transactionsInProgress.remove(entry.getKey());
        return Unit.INSTANCE;
    }

    public final void updatePaymentQueue(List<String> removedTransactions) {
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(removedTransactions, "removedTransactions");
        Set set = (Set) this.storage.read(PurchasingProductdIds.INSTANCE);
        if (set == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                String str = (String) obj;
                List<String> list = removedTransactions;
                boolean z = false;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (Intrinsics.areEqual((String) it.next(), str)) {
                                z = true;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                if (!z) {
                    arrayList.add(obj);
                }
            }
            arrayListEmptyList = arrayList;
        }
        this.storage.write(PurchasingProductdIds.INSTANCE, CollectionsKt.toSet(arrayListEmptyList));
    }

    public static /* synthetic */ Object purchase$default(TransactionManager transactionManager, PurchaseSource purchaseSource, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return transactionManager.purchase(purchaseSource, z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d5 A[PHI: r1 r2 r3 r4 r5
      0x00d5: PHI (r1v34 java.lang.Object) = (r1v33 java.lang.Object), (r1v1 java.lang.Object) binds: [B:47:0x0184, B:20:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x00d5: PHI (r2v21 boolean) = (r2v19 boolean), (r2v35 boolean) binds: [B:47:0x0184, B:20:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x00d5: PHI (r3v12 com.superwall.sdk.store.abstractions.product.StoreProduct) = 
      (r3v9 com.superwall.sdk.store.abstractions.product.StoreProduct)
      (r3v17 com.superwall.sdk.store.abstractions.product.StoreProduct)
     binds: [B:47:0x0184, B:20:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x00d5: PHI (r4v9 com.superwall.sdk.store.transactions.TransactionManager$PurchaseSource) = 
      (r4v6 com.superwall.sdk.store.transactions.TransactionManager$PurchaseSource)
      (r4v21 com.superwall.sdk.store.transactions.TransactionManager$PurchaseSource)
     binds: [B:47:0x0184, B:20:0x00c4] A[DONT_GENERATE, DONT_INLINE]
      0x00d5: PHI (r5v7 com.superwall.sdk.store.transactions.TransactionManager) = 
      (r5v4 com.superwall.sdk.store.transactions.TransactionManager)
      (r5v12 com.superwall.sdk.store.transactions.TransactionManager)
     binds: [B:47:0x0184, B:20:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02b0 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object purchase(PurchaseSource purchaseSource, boolean z, Continuation<? super PurchaseResult> continuation) {
        C58891 c58891;
        StoreProduct product;
        RawStoreProduct rawStoreProduct;
        Activity currentActivity;
        boolean z2;
        StoreProduct storeProduct;
        TransactionManager transactionManager;
        ProductDetails productDetails;
        PurchaseSource purchaseSource2;
        TransactionManager transactionManager2;
        PurchaseSource purchaseSource3;
        boolean z3;
        StoreProduct storeProduct2;
        PurchaseResult purchaseResult;
        SuperwallOptions superwallOptionsMakeSuperwallOptions;
        PurchaseResult purchaseResult2;
        StoreProduct storeProduct3;
        PurchaseSource purchaseSource4;
        TransactionManager transactionManager3;
        StoreProduct storeProduct4;
        PurchaseSource purchaseSource5;
        TransactionManager transactionManager4;
        PurchaseResult purchaseResult3;
        Function3<String, PaywallResult, Continuation<? super Unit>, Object> function3;
        String cacheKey;
        PaywallResult.Purchased purchased;
        C58891 c588912;
        Object objPurchase;
        PurchaseSource purchaseSource6;
        TransactionManager transactionManager5;
        RawStoreProduct rawStoreProduct2;
        StoreProduct storeProduct5;
        PurchaseResult purchaseResult4;
        boolean shouldShowPurchaseFailureAlert;
        PurchaseResult purchaseResult5;
        TransactionManager transactionManager6;
        if (continuation instanceof C58891) {
            c58891 = (C58891) continuation;
            if ((c58891.label & Integer.MIN_VALUE) != 0) {
                c58891.label -= Integer.MIN_VALUE;
            } else {
                c58891 = new C58891(continuation);
            }
        }
        C58891 c588913 = c58891;
        Object objHandlePurchase = c588913.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c588913.label) {
            case 0:
                ResultKt.throwOnFailure(objHandlePurchase);
                if (purchaseSource instanceof PurchaseSource.Internal) {
                    PurchaseSource.Internal internal = (PurchaseSource.Internal) purchaseSource;
                    product = this.storeManager.getProductFromCache(internal.getProductId());
                    if (product == null) {
                        log$default(this, LogLevel.error, "Trying to purchase (" + internal.getProductId() + ") but the product has failed to load. Visit https://superwall.com/l/missing-products to diagnose.", null, null, 12, null);
                        return new PurchaseResult.Failed("Product not found");
                    }
                } else if (purchaseSource instanceof PurchaseSource.ExternalPurchase) {
                    product = ((PurchaseSource.ExternalPurchase) purchaseSource).getProduct();
                } else {
                    if (!(purchaseSource instanceof PurchaseSource.ObserverMode)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    product = ((PurchaseSource.ObserverMode) purchaseSource).getProduct();
                }
                StoreProduct storeProduct6 = product;
                TestMode testMode = this.testMode;
                if (testMode == null || !testMode.isTestMode() || this.testModeTransactionHandler == null) {
                    rawStoreProduct = storeProduct6.getRawStoreProduct();
                    if (rawStoreProduct == null) {
                        return new PurchaseResult.Failed("Missing raw store product for " + storeProduct6.getFullIdentifier());
                    }
                    log$default(this, null, "!!! Purchasing product " + rawStoreProduct.getHasFreeTrial(), null, null, 13, null);
                    ProductDetails underlyingProductDetails = rawStoreProduct.getUnderlyingProductDetails();
                    currentActivity = this.activityProvider.getCurrentActivity();
                    if (currentActivity == null) {
                        return new PurchaseResult.Failed("Activity not found - required for starting the billing flow");
                    }
                    c588913.L$0 = this;
                    c588913.L$1 = purchaseSource;
                    c588913.L$2 = storeProduct6;
                    c588913.L$3 = rawStoreProduct;
                    c588913.L$4 = underlyingProductDetails;
                    c588913.L$5 = currentActivity;
                    c588913.Z$0 = z;
                    c588913.label = 9;
                    if (prepareToPurchase$superwall_release(storeProduct6, purchaseSource, c588913) != coroutine_suspended) {
                        z2 = z;
                        storeProduct = storeProduct6;
                        transactionManager = this;
                        productDetails = underlyingProductDetails;
                        purchaseSource2 = purchaseSource;
                        Activity activity = currentActivity;
                        InternalPurchaseController purchaseController = transactionManager.storeManager.getPurchaseController();
                        String offerId$superwall_release = rawStoreProduct.getOfferId$superwall_release();
                        String basePlanId = rawStoreProduct.getBasePlanId();
                        c588913.L$0 = transactionManager;
                        c588913.L$1 = purchaseSource2;
                        c588913.L$2 = storeProduct;
                        c588913.L$3 = rawStoreProduct;
                        c588913.L$4 = null;
                        c588913.L$5 = null;
                        c588913.Z$0 = z2;
                        c588913.label = 10;
                        c588912 = c588913;
                        objPurchase = purchaseController.purchase(activity, productDetails, basePlanId, offerId$superwall_release, c588912);
                        if (objPurchase != coroutine_suspended) {
                            purchaseSource6 = purchaseSource2;
                            objHandlePurchase = objPurchase;
                            transactionManager5 = transactionManager;
                            rawStoreProduct2 = rawStoreProduct;
                            storeProduct5 = storeProduct;
                            purchaseResult4 = (PurchaseResult) objHandlePurchase;
                            if ((purchaseSource6 instanceof PurchaseSource.ExternalPurchase) || !transactionManager5.factory.makeHasExternalPurchaseController() || transactionManager5.factory.makeHasInternalPurchaseController()) {
                                boolean z4 = rawStoreProduct2.getSelectedOffer() == null;
                                if (purchaseResult4 instanceof PurchaseResult.Purchased) {
                                    TransactionManager transactionManager7 = transactionManager5;
                                    if (purchaseResult4 instanceof PurchaseResult.Failed) {
                                        shouldShowPurchaseFailureAlert = transactionManager7.factory.makeSuperwallOptions().getPaywalls().getShouldShowPurchaseFailureAlert();
                                        Factory factory = transactionManager7.factory;
                                        c588912.L$0 = transactionManager7;
                                        c588912.L$1 = purchaseSource6;
                                        c588912.L$2 = storeProduct5;
                                        c588912.L$3 = purchaseResult4;
                                        c588912.Z$0 = shouldShowPurchaseFailureAlert;
                                        c588912.label = 12;
                                        Object objMakeTriggers = factory.makeTriggers(c588912);
                                        if (objMakeTriggers != coroutine_suspended) {
                                            purchaseResult5 = purchaseResult4;
                                            objHandlePurchase = objMakeTriggers;
                                            transactionManager6 = transactionManager7;
                                            boolean zContains = ((Set) objHandlePurchase).contains(SuperwallEvents.TransactionFail.getRawName());
                                            if (shouldShowPurchaseFailureAlert || zContains) {
                                                transactionManager6.trackFailure(((PurchaseResult.Failed) purchaseResult5).getErrorMessage(), storeProduct5, purchaseSource6);
                                                if (purchaseSource6 instanceof PurchaseSource.Internal) {
                                                    transactionManager6.updateState.invoke(((PurchaseSource.Internal) purchaseSource6).getPaywallInfo().getCacheKey(), new PaywallViewState.Updates.ToggleSpinner(true));
                                                }
                                            } else {
                                                PurchaseResult.Failed failed = (PurchaseResult.Failed) purchaseResult5;
                                                transactionManager6.trackFailure(failed.getErrorMessage(), storeProduct5, purchaseSource6);
                                                if (purchaseSource6 instanceof PurchaseSource.Internal) {
                                                    Error error = new Error(failed.getErrorMessage());
                                                    PaywallViewState state = ((PurchaseSource.Internal) purchaseSource6).getState();
                                                    c588912.L$0 = purchaseResult5;
                                                    c588912.L$1 = null;
                                                    c588912.L$2 = null;
                                                    c588912.L$3 = null;
                                                    c588912.label = 13;
                                                    if (transactionManager6.presentAlert(error, storeProduct5, state, c588912) == coroutine_suspended) {
                                                    }
                                                }
                                            }
                                            return purchaseResult5;
                                        }
                                    } else if (purchaseResult4 instanceof PurchaseResult.Pending) {
                                        c588912.L$0 = purchaseResult4;
                                        c588912.L$1 = null;
                                        c588912.L$2 = null;
                                        c588912.L$3 = null;
                                        c588912.label = 14;
                                        if (transactionManager7.handlePendingTransaction(purchaseSource6, c588912) == coroutine_suspended) {
                                        }
                                    } else {
                                        if (!(purchaseResult4 instanceof PurchaseResult.Cancelled)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        c588912.L$0 = purchaseResult4;
                                        c588912.L$1 = null;
                                        c588912.L$2 = null;
                                        c588912.L$3 = null;
                                        c588912.label = 15;
                                        if (transactionManager7.trackCancelled(storeProduct5, purchaseSource6, c588912) == coroutine_suspended) {
                                        }
                                    }
                                } else {
                                    boolean z5 = z4 && storeProduct5.getHasFreeTrial();
                                    c588912.L$0 = purchaseResult4;
                                    c588912.L$1 = null;
                                    c588912.L$2 = null;
                                    c588912.L$3 = null;
                                    c588912.label = 11;
                                    if (didPurchase$default(transactionManager5, storeProduct5, purchaseSource6, z5, null, z2, c588912, 8, null) == coroutine_suspended) {
                                    }
                                }
                            }
                            return purchaseResult4;
                        }
                    }
                } else {
                    c588913.L$0 = this;
                    c588913.L$1 = purchaseSource;
                    c588913.L$2 = storeProduct6;
                    c588913.Z$0 = z;
                    c588913.label = 1;
                    if (prepareToPurchase$superwall_release(storeProduct6, purchaseSource, c588913) != coroutine_suspended) {
                        transactionManager2 = this;
                        purchaseSource3 = purchaseSource;
                        z3 = z;
                        storeProduct2 = storeProduct6;
                        c588913.L$0 = transactionManager2;
                        c588913.L$1 = purchaseSource3;
                        c588913.L$2 = storeProduct2;
                        c588913.Z$0 = z3;
                        c588913.label = 2;
                        objHandlePurchase = transactionManager2.testModeTransactionHandler.handlePurchase(storeProduct2, purchaseSource3, c588913);
                        if (objHandlePurchase != coroutine_suspended) {
                            TransactionManager transactionManager8 = transactionManager2;
                            StoreProduct storeProduct7 = storeProduct2;
                            PurchaseSource purchaseSource7 = purchaseSource3;
                            purchaseResult = (PurchaseResult) objHandlePurchase;
                            if (!(purchaseResult instanceof PurchaseResult.Purchased)) {
                                SubscriptionStatus subscriptionStatusBuildSubscriptionStatus = transactionManager8.testMode.buildSubscriptionStatus();
                                Function1<SubscriptionStatus, Unit> function1 = transactionManager8.setSubscriptionStatus;
                                if (function1 != null) {
                                    function1.invoke(subscriptionStatusBuildSubscriptionStatus);
                                }
                                boolean hasFreeTrial = storeProduct7.getHasFreeTrial();
                                c588913.L$0 = transactionManager8;
                                c588913.L$1 = purchaseSource7;
                                c588913.L$2 = storeProduct7;
                                c588913.L$3 = purchaseResult;
                                c588913.Z$0 = z3;
                                c588913.label = 3;
                                if (transactionManager8.trackTransactionDidSucceed(null, storeProduct7, purchaseSource7, hasFreeTrial, c588913) != coroutine_suspended) {
                                    storeProduct4 = storeProduct7;
                                    purchaseSource5 = purchaseSource7;
                                    transactionManager4 = transactionManager8;
                                    purchaseResult3 = purchaseResult;
                                    if (z3 && (purchaseSource5 instanceof PurchaseSource.Internal) && transactionManager4.factory.makeSuperwallOptions().getPaywalls().getAutomaticallyDismiss()) {
                                        function3 = transactionManager4.dismiss;
                                        cacheKey = ((PurchaseSource.Internal) purchaseSource5).getPaywallInfo().getCacheKey();
                                        purchased = new PaywallResult.Purchased(storeProduct4.getFullIdentifier());
                                        c588913.L$0 = purchaseResult3;
                                        c588913.L$1 = null;
                                        c588913.L$2 = null;
                                        c588913.L$3 = null;
                                        c588913.label = 4;
                                        if (function3.invoke(cacheKey, purchased, c588913) == coroutine_suspended) {
                                        }
                                    }
                                    return purchaseResult3;
                                }
                            } else {
                                if (purchaseResult instanceof PurchaseResult.Failed) {
                                    transactionManager8.trackFailure(((PurchaseResult.Failed) purchaseResult).getErrorMessage(), storeProduct7, purchaseSource7);
                                    if (purchaseSource7 instanceof PurchaseSource.Internal) {
                                        superwallOptionsMakeSuperwallOptions = transactionManager8.factory.makeSuperwallOptions();
                                        Factory factory2 = transactionManager8.factory;
                                        c588913.L$0 = transactionManager8;
                                        c588913.L$1 = purchaseSource7;
                                        c588913.L$2 = storeProduct7;
                                        c588913.L$3 = purchaseResult;
                                        c588913.L$4 = superwallOptionsMakeSuperwallOptions;
                                        c588913.label = 5;
                                        Object objMakeTriggers2 = factory2.makeTriggers(c588913);
                                        if (objMakeTriggers2 != coroutine_suspended) {
                                            purchaseResult2 = purchaseResult;
                                            objHandlePurchase = objMakeTriggers2;
                                            storeProduct3 = storeProduct7;
                                            purchaseSource4 = purchaseSource7;
                                            transactionManager3 = transactionManager8;
                                            boolean zContains2 = ((Set) objHandlePurchase).contains(SuperwallEvents.TransactionFail.getRawName());
                                            if (superwallOptionsMakeSuperwallOptions.getPaywalls().getShouldShowPurchaseFailureAlert() || zContains2) {
                                                transactionManager3.updateState.invoke(((PurchaseSource.Internal) purchaseSource4).getPaywallInfo().getCacheKey(), new PaywallViewState.Updates.ToggleSpinner(true));
                                                return purchaseResult2;
                                            }
                                            Error error2 = new Error(((PurchaseResult.Failed) purchaseResult2).getErrorMessage());
                                            PaywallViewState state2 = ((PurchaseSource.Internal) purchaseSource4).getState();
                                            c588913.L$0 = purchaseResult2;
                                            c588913.L$1 = null;
                                            c588913.L$2 = null;
                                            c588913.L$3 = null;
                                            c588913.L$4 = null;
                                            c588913.label = 6;
                                            if (transactionManager3.presentAlert(error2, storeProduct3, state2, c588913) != coroutine_suspended) {
                                                return purchaseResult2;
                                            }
                                        }
                                    }
                                    return purchaseResult;
                                }
                                if (purchaseResult instanceof PurchaseResult.Cancelled) {
                                    c588913.L$0 = purchaseResult;
                                    c588913.L$1 = null;
                                    c588913.L$2 = null;
                                    c588913.label = 7;
                                    if (transactionManager8.trackCancelled(storeProduct7, purchaseSource7, c588913) != coroutine_suspended) {
                                        return purchaseResult;
                                    }
                                } else {
                                    if (!(purchaseResult instanceof PurchaseResult.Pending)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    c588913.L$0 = purchaseResult;
                                    c588913.L$1 = null;
                                    c588913.L$2 = null;
                                    c588913.label = 8;
                                    if (transactionManager8.handlePendingTransaction(purchaseSource7, c588913) == coroutine_suspended) {
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                z3 = c588913.Z$0;
                storeProduct2 = (StoreProduct) c588913.L$2;
                purchaseSource3 = (PurchaseSource) c588913.L$1;
                transactionManager2 = (TransactionManager) c588913.L$0;
                ResultKt.throwOnFailure(objHandlePurchase);
                c588913.L$0 = transactionManager2;
                c588913.L$1 = purchaseSource3;
                c588913.L$2 = storeProduct2;
                c588913.Z$0 = z3;
                c588913.label = 2;
                objHandlePurchase = transactionManager2.testModeTransactionHandler.handlePurchase(storeProduct2, purchaseSource3, c588913);
                if (objHandlePurchase != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                z3 = c588913.Z$0;
                storeProduct2 = (StoreProduct) c588913.L$2;
                purchaseSource3 = (PurchaseSource) c588913.L$1;
                transactionManager2 = (TransactionManager) c588913.L$0;
                ResultKt.throwOnFailure(objHandlePurchase);
                TransactionManager transactionManager82 = transactionManager2;
                StoreProduct storeProduct72 = storeProduct2;
                PurchaseSource purchaseSource72 = purchaseSource3;
                purchaseResult = (PurchaseResult) objHandlePurchase;
                if (!(purchaseResult instanceof PurchaseResult.Purchased)) {
                }
                return coroutine_suspended;
            case 3:
                z3 = c588913.Z$0;
                purchaseResult3 = (PurchaseResult) c588913.L$3;
                storeProduct4 = (StoreProduct) c588913.L$2;
                purchaseSource5 = (PurchaseSource) c588913.L$1;
                transactionManager4 = (TransactionManager) c588913.L$0;
                ResultKt.throwOnFailure(objHandlePurchase);
                if (z3) {
                    function3 = transactionManager4.dismiss;
                    cacheKey = ((PurchaseSource.Internal) purchaseSource5).getPaywallInfo().getCacheKey();
                    purchased = new PaywallResult.Purchased(storeProduct4.getFullIdentifier());
                    c588913.L$0 = purchaseResult3;
                    c588913.L$1 = null;
                    c588913.L$2 = null;
                    c588913.L$3 = null;
                    c588913.label = 4;
                    if (function3.invoke(cacheKey, purchased, c588913) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return purchaseResult3;
            case 4:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
                PurchaseResult purchaseResult6 = (PurchaseResult) c588913.L$0;
                ResultKt.throwOnFailure(objHandlePurchase);
                return purchaseResult6;
            case 5:
                superwallOptionsMakeSuperwallOptions = (SuperwallOptions) c588913.L$4;
                purchaseResult2 = (PurchaseResult) c588913.L$3;
                storeProduct3 = (StoreProduct) c588913.L$2;
                purchaseSource4 = (PurchaseSource) c588913.L$1;
                transactionManager3 = (TransactionManager) c588913.L$0;
                ResultKt.throwOnFailure(objHandlePurchase);
                boolean zContains22 = ((Set) objHandlePurchase).contains(SuperwallEvents.TransactionFail.getRawName());
                if (superwallOptionsMakeSuperwallOptions.getPaywalls().getShouldShowPurchaseFailureAlert()) {
                }
                transactionManager3.updateState.invoke(((PurchaseSource.Internal) purchaseSource4).getPaywallInfo().getCacheKey(), new PaywallViewState.Updates.ToggleSpinner(true));
                return purchaseResult2;
            case 9:
                z2 = c588913.Z$0;
                currentActivity = (Activity) c588913.L$5;
                ProductDetails productDetails2 = (ProductDetails) c588913.L$4;
                RawStoreProduct rawStoreProduct3 = (RawStoreProduct) c588913.L$3;
                StoreProduct storeProduct8 = (StoreProduct) c588913.L$2;
                PurchaseSource purchaseSource8 = (PurchaseSource) c588913.L$1;
                TransactionManager transactionManager9 = (TransactionManager) c588913.L$0;
                ResultKt.throwOnFailure(objHandlePurchase);
                rawStoreProduct = rawStoreProduct3;
                storeProduct = storeProduct8;
                transactionManager = transactionManager9;
                purchaseSource2 = purchaseSource8;
                productDetails = productDetails2;
                Activity activity2 = currentActivity;
                InternalPurchaseController purchaseController2 = transactionManager.storeManager.getPurchaseController();
                String offerId$superwall_release2 = rawStoreProduct.getOfferId$superwall_release();
                String basePlanId2 = rawStoreProduct.getBasePlanId();
                c588913.L$0 = transactionManager;
                c588913.L$1 = purchaseSource2;
                c588913.L$2 = storeProduct;
                c588913.L$3 = rawStoreProduct;
                c588913.L$4 = null;
                c588913.L$5 = null;
                c588913.Z$0 = z2;
                c588913.label = 10;
                c588912 = c588913;
                objPurchase = purchaseController2.purchase(activity2, productDetails, basePlanId2, offerId$superwall_release2, c588912);
                if (objPurchase != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 10:
                z2 = c588913.Z$0;
                rawStoreProduct2 = (RawStoreProduct) c588913.L$3;
                storeProduct5 = (StoreProduct) c588913.L$2;
                purchaseSource6 = (PurchaseSource) c588913.L$1;
                transactionManager5 = (TransactionManager) c588913.L$0;
                ResultKt.throwOnFailure(objHandlePurchase);
                c588912 = c588913;
                purchaseResult4 = (PurchaseResult) objHandlePurchase;
                if (purchaseSource6 instanceof PurchaseSource.ExternalPurchase) {
                    if (rawStoreProduct2.getSelectedOffer() == null) {
                    }
                    if (purchaseResult4 instanceof PurchaseResult.Purchased) {
                    }
                }
                return coroutine_suspended;
            case 12:
                shouldShowPurchaseFailureAlert = c588913.Z$0;
                purchaseResult5 = (PurchaseResult) c588913.L$3;
                storeProduct5 = (StoreProduct) c588913.L$2;
                purchaseSource6 = (PurchaseSource) c588913.L$1;
                transactionManager6 = (TransactionManager) c588913.L$0;
                ResultKt.throwOnFailure(objHandlePurchase);
                c588912 = c588913;
                boolean zContains3 = ((Set) objHandlePurchase).contains(SuperwallEvents.TransactionFail.getRawName());
                if (shouldShowPurchaseFailureAlert) {
                    transactionManager6.trackFailure(((PurchaseResult.Failed) purchaseResult5).getErrorMessage(), storeProduct5, purchaseSource6);
                    if (purchaseSource6 instanceof PurchaseSource.Internal) {
                    }
                }
                return purchaseResult5;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x012f, code lost:
    
        if (r2.invoke(r1, r5, r3) == r4) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object didRestore(StoreProduct storeProduct, PurchaseSource purchaseSource, Continuation<? super Unit> continuation) {
        C58851 c58851;
        PurchaseSource purchaseSource2;
        RestoreType.ViaRestore viaPurchase;
        TransactionManager transactionManager;
        InternalSuperwallEvent.Transaction.TransactionSource transactionSource;
        InternalSuperwallEvent.Transaction transaction;
        Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function2;
        TransactionManager transactionManager2;
        PurchaseSource purchaseSource3;
        StoreProduct storeProduct2 = storeProduct;
        if (continuation instanceof C58851) {
            c58851 = (C58851) continuation;
            if ((c58851.label & Integer.MIN_VALUE) != 0) {
                c58851.label -= Integer.MIN_VALUE;
            } else {
                c58851 = new C58851(continuation);
            }
        }
        Object latestTransaction = c58851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c58851.label;
        if (i == 0) {
            ResultKt.throwOnFailure(latestTransaction);
            GoogleBillingWrapper googleBillingWrapperMakeTransactionVerifier = this.factory.makeTransactionVerifier();
            if (storeProduct2 != null) {
                Factory factory = this.factory;
                c58851.L$0 = this;
                c58851.L$1 = storeProduct2;
                purchaseSource2 = purchaseSource;
                c58851.L$2 = purchaseSource2;
                c58851.label = 1;
                latestTransaction = googleBillingWrapperMakeTransactionVerifier.getLatestTransaction(factory, c58851);
                if (latestTransaction != coroutine_suspended) {
                    transactionManager = this;
                }
                return coroutine_suspended;
            }
            purchaseSource2 = purchaseSource;
            viaPurchase = RestoreType.ViaRestore.INSTANCE;
            transactionManager = this;
            InternalSuperwallEvent.Transaction.State.Restore restore = new InternalSuperwallEvent.Transaction.State.Restore(viaPurchase);
            boolean z = purchaseSource2 instanceof PurchaseSource.Internal;
            PaywallInfo paywallInfo = !z ? ((PurchaseSource.Internal) purchaseSource2).getPaywallInfo() : PaywallInfo.INSTANCE.empty();
            boolean shouldObservePurchases = transactionManager.factory.makeSuperwallOptions().getShouldObservePurchases();
            if (!(purchaseSource2 instanceof PurchaseSource.ExternalPurchase)) {
                transactionSource = InternalSuperwallEvent.Transaction.TransactionSource.EXTERNAL;
            } else if (z) {
                transactionSource = InternalSuperwallEvent.Transaction.TransactionSource.INTERNAL;
            } else {
                if (!(purchaseSource2 instanceof PurchaseSource.ObserverMode)) {
                    throw new NoWhenBranchMatchedException();
                }
                transactionSource = InternalSuperwallEvent.Transaction.TransactionSource.OBSERVER;
            }
            transaction = new InternalSuperwallEvent.Transaction(restore, paywallInfo, storeProduct2, null, transactionSource, shouldObservePurchases, transactionManager.factory.demandScore(), transactionManager.factory.demandTier(), null, null, null, 1792, null);
            function2 = transactionManager.track;
            c58851.L$0 = transactionManager;
            c58851.L$1 = purchaseSource2;
            c58851.L$2 = null;
            c58851.label = 2;
            if (function2.invoke(transaction, c58851) != coroutine_suspended) {
                transactionManager2 = transactionManager;
                purchaseSource3 = purchaseSource2;
                if (transactionManager2.factory.makeSuperwallOptions().getPaywalls().getAutomaticallyDismiss()) {
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            PurchaseSource purchaseSource4 = (PurchaseSource) c58851.L$2;
            StoreProduct storeProduct3 = (StoreProduct) c58851.L$1;
            transactionManager = (TransactionManager) c58851.L$0;
            ResultKt.throwOnFailure(latestTransaction);
            purchaseSource2 = purchaseSource4;
            storeProduct2 = storeProduct3;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(latestTransaction);
                return Unit.INSTANCE;
            }
            purchaseSource3 = (PurchaseSource) c58851.L$1;
            transactionManager2 = (TransactionManager) c58851.L$0;
            ResultKt.throwOnFailure(latestTransaction);
            if (transactionManager2.factory.makeSuperwallOptions().getPaywalls().getAutomaticallyDismiss() || !(purchaseSource3 instanceof PurchaseSource.Internal)) {
                return Unit.INSTANCE;
            }
            Function3<String, PaywallResult, Continuation<? super Unit>, Object> function3 = transactionManager2.dismiss;
            String cacheKey = ((PurchaseSource.Internal) purchaseSource3).getPaywallInfo().getCacheKey();
            PaywallResult.Restored restored = new PaywallResult.Restored();
            c58851.L$0 = null;
            c58851.L$1 = null;
            c58851.label = 3;
        }
        viaPurchase = new RestoreType.ViaPurchase((StoreTransaction) latestTransaction);
        InternalSuperwallEvent.Transaction.State.Restore restore2 = new InternalSuperwallEvent.Transaction.State.Restore(viaPurchase);
        boolean z2 = purchaseSource2 instanceof PurchaseSource.Internal;
        PaywallInfo paywallInfo2 = !z2 ? ((PurchaseSource.Internal) purchaseSource2).getPaywallInfo() : PaywallInfo.INSTANCE.empty();
        boolean shouldObservePurchases2 = transactionManager.factory.makeSuperwallOptions().getShouldObservePurchases();
        if (!(purchaseSource2 instanceof PurchaseSource.ExternalPurchase)) {
        }
        transaction = new InternalSuperwallEvent.Transaction(restore2, paywallInfo2, storeProduct2, null, transactionSource, shouldObservePurchases2, transactionManager.factory.demandScore(), transactionManager.factory.demandTier(), null, null, null, 1792, null);
        function2 = transactionManager.track;
        c58851.L$0 = transactionManager;
        c58851.L$1 = purchaseSource2;
        c58851.L$2 = null;
        c58851.label = 2;
        if (function2.invoke(transaction, c58851) != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    static /* synthetic */ Object didRestore$default(TransactionManager transactionManager, StoreProduct storeProduct, PurchaseSource purchaseSource, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            storeProduct = null;
        }
        return transactionManager.didRestore(storeProduct, purchaseSource, continuation);
    }

    private final void trackFailure(String errorMessage, StoreProduct product, PurchaseSource purchaseSource) {
        if (purchaseSource instanceof PurchaseSource.Internal) {
            log$default(this, null, "Transaction Error: " + errorMessage, MapsKt.mapOf(TuplesKt.to(DiagnosticsTracker.PRODUCT_ID_KEY, product.getFullIdentifier()), TuplesKt.to("paywall_state", ((PurchaseSource.Internal) purchaseSource).getState())), null, 9, null);
            ScopesKt.launchWithTracking(this.ioScope, new C58931(purchaseSource, errorMessage, product, this, null));
        } else {
            if (!(purchaseSource instanceof PurchaseSource.ExternalPurchase) && !(purchaseSource instanceof PurchaseSource.ObserverMode)) {
                throw new NoWhenBranchMatchedException();
            }
            log$default(this, null, "Transaction Error: " + errorMessage, MapsKt.mapOf(TuplesKt.to(DiagnosticsTracker.PRODUCT_ID_KEY, product.getFullIdentifier())), new Error(errorMessage), 1, null);
            BuildersKt__Builders_commonKt.launch$default(this.ioScope, null, null, new C58942(errorMessage, product, purchaseSource, this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$trackFailure$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager$trackFailure$1", f = "TransactionManager.kt", i = {}, l = {520}, m = "invokeSuspend", n = {}, s = {})
    static final class C58931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $errorMessage;
        final /* synthetic */ StoreProduct $product;
        final /* synthetic */ PurchaseSource $purchaseSource;
        int label;
        final /* synthetic */ TransactionManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C58931(PurchaseSource purchaseSource, String str, StoreProduct storeProduct, TransactionManager transactionManager, Continuation<? super C58931> continuation) {
            super(2, continuation);
            this.$purchaseSource = purchaseSource;
            this.$errorMessage = str;
            this.$product = storeProduct;
            this.this$0 = transactionManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C58931(this.$purchaseSource, this.$errorMessage, this.$product, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C58931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PaywallInfo paywallInfo = ((PurchaseSource.Internal) this.$purchaseSource).getPaywallInfo();
                InternalSuperwallEvent.Transaction.State.Fail fail = new InternalSuperwallEvent.Transaction.State.Fail(new TransactionError.Failure(this.$errorMessage, this.$product));
                boolean shouldObservePurchases = this.this$0.factory.makeSuperwallOptions().getShouldObservePurchases();
                InternalSuperwallEvent.Transaction transaction = new InternalSuperwallEvent.Transaction(fail, paywallInfo, this.$product, null, InternalSuperwallEvent.Transaction.TransactionSource.INTERNAL, shouldObservePurchases, this.this$0.factory.demandScore(), this.this$0.factory.demandTier(), null, null, null, 1792, null);
                InternalSuperwallEvent.Transaction.State state = transaction.getState();
                Intrinsics.checkNotNull(state, "null cannot be cast to non-null type com.superwall.sdk.analytics.internal.trackable.InternalSuperwallEvent.Transaction.State.Fail");
                Function2 function2 = this.this$0.track;
                this.label = 1;
                if (function2.invoke(transaction, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$trackFailure$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager$trackFailure$2", f = "TransactionManager.kt", i = {}, l = {548}, m = "invokeSuspend", n = {}, s = {})
    static final class C58942 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $errorMessage;
        final /* synthetic */ StoreProduct $product;
        final /* synthetic */ PurchaseSource $purchaseSource;
        int label;
        final /* synthetic */ TransactionManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C58942(String str, StoreProduct storeProduct, PurchaseSource purchaseSource, TransactionManager transactionManager, Continuation<? super C58942> continuation) {
            super(2, continuation);
            this.$errorMessage = str;
            this.$product = storeProduct;
            this.$purchaseSource = purchaseSource;
            this.this$0 = transactionManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C58942(this.$errorMessage, this.$product, this.$purchaseSource, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C58942) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InternalSuperwallEvent.Transaction.State.Fail fail = new InternalSuperwallEvent.Transaction.State.Fail(new TransactionError.Failure(this.$errorMessage, this.$product));
                PaywallInfo paywallInfoEmpty = PaywallInfo.INSTANCE.empty();
                boolean z = this.$purchaseSource instanceof PurchaseSource.ObserverMode;
                InternalSuperwallEvent.Transaction transaction = new InternalSuperwallEvent.Transaction(fail, paywallInfoEmpty, this.$product, null, InternalSuperwallEvent.Transaction.TransactionSource.EXTERNAL, z, this.this$0.factory.demandScore(), this.this$0.factory.demandTier(), null, null, null, 1792, null);
                Function2 function2 = this.this$0.track;
                this.label = 1;
                if (function2.invoke(transaction, this) == coroutine_suspended) {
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

    public final Object prepareToPurchase$superwall_release(StoreProduct storeProduct, PurchaseSource purchaseSource, Continuation<? super Unit> continuation) {
        boolean z = purchaseSource instanceof PurchaseSource.ObserverMode;
        if (purchaseSource instanceof PurchaseSource.Internal) {
            BuildersKt__Builders_commonKt.launch$default(this.ioScope, null, null, new TransactionManager$prepareToPurchase$2(this, purchaseSource, null), 3, null);
            StoreProduct storeProduct2 = storeProduct;
            Object objInvoke = this.track.invoke(new InternalSuperwallEvent.Transaction(new InternalSuperwallEvent.Transaction.State.Start(storeProduct2), ((PurchaseSource.Internal) purchaseSource).getPaywallInfo(), storeProduct2, null, InternalSuperwallEvent.Transaction.TransactionSource.INTERNAL, z, this.factory.demandScore(), this.factory.demandTier(), null, null, null, 1792, null), continuation);
            return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
        }
        if (!(purchaseSource instanceof PurchaseSource.ExternalPurchase) && !z) {
            throw new NoWhenBranchMatchedException();
        }
        if (z && storeProduct.getRawStoreProduct() != null) {
            ConcurrentHashMap<String, ProductDetails> concurrentHashMap = this.transactionsInProgress;
            String fullIdentifier = storeProduct.getFullIdentifier();
            RawStoreProduct rawStoreProduct = storeProduct.getRawStoreProduct();
            Intrinsics.checkNotNull(rawStoreProduct);
            concurrentHashMap.put(fullIdentifier, rawStoreProduct.getUnderlyingProductDetails());
        }
        if (!this.storeManager.hasCached(storeProduct.getFullIdentifier())) {
            this.storeManager.cacheProduct(storeProduct.getFullIdentifier(), storeProduct);
        }
        if (this.factory.makeHasExternalPurchaseController() && !this.factory.makeHasInternalPurchaseController()) {
            return Unit.INSTANCE;
        }
        if (this.factory.makeSuperwallOptions().getShouldObservePurchases() || !this.factory.makeHasExternalPurchaseController()) {
            BuildersKt__Builders_commonKt.launch$default(this.ioScope, null, null, new TransactionManager$prepareToPurchase$3(this, null), 3, null);
            StoreProduct storeProduct3 = storeProduct;
            Object objInvoke2 = this.track.invoke(new InternalSuperwallEvent.Transaction(new InternalSuperwallEvent.Transaction.State.Start(storeProduct3), PaywallInfo.INSTANCE.empty(), storeProduct3, null, InternalSuperwallEvent.Transaction.TransactionSource.EXTERNAL, z, this.factory.demandScore(), this.factory.demandTier(), null, null, null, 1792, null), continuation);
            return objInvoke2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke2 : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x01aa, code lost:
    
        if (r1.invoke(r2, r3, r12) == r10) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x02a0, code lost:
    
        if (r7.trackTransactionDidSucceed(r4, r6, r5, r3, r12) != r10) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0176 A[PHI: r3 r4 r5 r6 r12
      0x0176: PHI (r3v10 boolean) = (r3v8 boolean), (r3v13 boolean) binds: [B:32:0x0172, B:18:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r4v11 com.superwall.sdk.store.transactions.TransactionManager$PurchaseSource) = 
      (r4v9 com.superwall.sdk.store.transactions.TransactionManager$PurchaseSource)
      (r4v19 com.superwall.sdk.store.transactions.TransactionManager$PurchaseSource)
     binds: [B:32:0x0172, B:18:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r5v12 com.superwall.sdk.store.abstractions.product.StoreProduct) = 
      (r5v9 com.superwall.sdk.store.abstractions.product.StoreProduct)
      (r5v14 com.superwall.sdk.store.abstractions.product.StoreProduct)
     binds: [B:32:0x0172, B:18:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r6v12 com.superwall.sdk.store.transactions.TransactionManager) = 
      (r6v9 com.superwall.sdk.store.transactions.TransactionManager)
      (r6v14 com.superwall.sdk.store.transactions.TransactionManager)
     binds: [B:32:0x0172, B:18:0x00a1] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r12v5 com.superwall.sdk.store.transactions.TransactionManager$didPurchase$1) = 
      (r12v4 com.superwall.sdk.store.transactions.TransactionManager$didPurchase$1)
      (r12v6 com.superwall.sdk.store.transactions.TransactionManager$didPurchase$1)
     binds: [B:32:0x0172, B:18:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object didPurchase(StoreProduct storeProduct, PurchaseSource purchaseSource, boolean z, Purchase purchase, boolean z2, Continuation<? super Unit> continuation) {
        C58841 c58841;
        C58841 c588412;
        GoogleBillingWrapper googleBillingWrapperMakeTransactionVerifier;
        TransactionManager transactionManager;
        StoreProduct storeProduct2;
        PurchaseSource purchaseSource2;
        StoreTransaction storeTransaction;
        Purchase purchase2;
        PurchaseSource purchaseSource3;
        TransactionManager transactionManager2;
        boolean z3;
        StoreProduct storeProduct3;
        PurchaseSource purchaseSource4;
        TransactionManager transactionManager3;
        StoreManager storeManager;
        Map<String, Set<Entitlement>> mapInvoke;
        StoreProduct storeProduct4;
        boolean z4;
        PurchaseSource purchaseSource5;
        StoreTransaction storeTransaction2;
        Object objTrackTransactionDidSucceed;
        TransactionManager transactionManager4;
        StoreProduct storeProduct5;
        PurchaseSource purchaseSource6;
        C58841 c588413;
        StoreManager storeManager2;
        Map<String, Set<Entitlement>> mapInvoke2;
        TransactionManager transactionManager5;
        boolean z5;
        StoreProduct storeProduct6;
        PurchaseSource purchaseSource7;
        StoreTransaction storeTransaction3;
        StoreProduct storeProduct7 = storeProduct;
        boolean z6 = z;
        if (continuation instanceof C58841) {
            c58841 = (C58841) continuation;
            if ((c58841.label & Integer.MIN_VALUE) != 0) {
                c58841.label -= Integer.MIN_VALUE;
            } else {
                c58841 = new C58841(continuation);
            }
        }
        Object latestTransaction = c58841.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c58841.label) {
            case 0:
                ResultKt.throwOnFailure(latestTransaction);
                if (purchaseSource instanceof PurchaseSource.Internal) {
                    BuildersKt__Builders_commonKt.launch$default(this.ioScope, null, null, new AnonymousClass2(storeProduct7, purchaseSource, null), 3, null);
                    GoogleBillingWrapper googleBillingWrapperMakeTransactionVerifier2 = this.factory.makeTransactionVerifier();
                    Factory factory = this.factory;
                    c58841.L$0 = this;
                    c58841.L$1 = storeProduct7;
                    c58841.L$2 = purchaseSource;
                    c58841.Z$0 = z6;
                    c58841.Z$1 = z2;
                    c58841.label = 1;
                    latestTransaction = googleBillingWrapperMakeTransactionVerifier2.getLatestTransaction(factory, c58841);
                    if (latestTransaction != coroutine_suspended) {
                        z3 = z2;
                        storeProduct3 = storeProduct7;
                        purchaseSource4 = purchaseSource;
                        transactionManager3 = this;
                        StoreTransaction storeTransaction4 = (StoreTransaction) latestTransaction;
                        storeManager = transactionManager3.storeManager;
                        mapInvoke = transactionManager3.allEntitlementsByProductId.invoke();
                        c58841.L$0 = transactionManager3;
                        c58841.L$1 = storeProduct3;
                        c58841.L$2 = purchaseSource4;
                        c58841.L$3 = storeTransaction4;
                        c58841.Z$0 = z6;
                        c58841.Z$1 = z3;
                        c58841.label = 2;
                        if (storeManager.loadPurchasedProducts(mapInvoke, c58841) != coroutine_suspended) {
                            storeProduct4 = storeProduct3;
                            z4 = z6;
                            purchaseSource5 = purchaseSource4;
                            storeTransaction2 = storeTransaction4;
                            c58841.L$0 = transactionManager3;
                            c58841.L$1 = storeProduct4;
                            c58841.L$2 = purchaseSource5;
                            c58841.L$3 = null;
                            c58841.Z$0 = z3;
                            c58841.label = 3;
                            C58841 c588414 = c58841;
                            PurchaseSource purchaseSource8 = purchaseSource5;
                            StoreProduct storeProduct8 = storeProduct4;
                            TransactionManager transactionManager6 = transactionManager3;
                            objTrackTransactionDidSucceed = transactionManager6.trackTransactionDidSucceed(storeTransaction2, storeProduct8, purchaseSource8, z4, c588414);
                            transactionManager4 = transactionManager6;
                            storeProduct5 = storeProduct8;
                            purchaseSource6 = purchaseSource8;
                            c588413 = c588414;
                            if (objTrackTransactionDidSucceed != coroutine_suspended) {
                                if (!z3 && transactionManager4.factory.makeSuperwallOptions().getPaywalls().getAutomaticallyDismiss()) {
                                    Function3<String, PaywallResult, Continuation<? super Unit>, Object> function3 = transactionManager4.dismiss;
                                    String cacheKey = ((PurchaseSource.Internal) purchaseSource6).getPaywallInfo().getCacheKey();
                                    PaywallResult.Purchased purchased = new PaywallResult.Purchased(storeProduct5.getFullIdentifier());
                                    c588413.L$0 = null;
                                    c588413.L$1 = null;
                                    c588413.L$2 = null;
                                    c588413.label = 4;
                                } else {
                                    transactionManager4.updateState.invoke(((PurchaseSource.Internal) purchaseSource6).getPaywallInfo().getCacheKey(), new PaywallViewState.Updates.SetLoadingState(PaywallLoadingState.Ready.INSTANCE));
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                    }
                    break;
                } else {
                    c588412 = c58841;
                    boolean z7 = purchaseSource instanceof PurchaseSource.ExternalPurchase;
                    if (!z7 && !(purchaseSource instanceof PurchaseSource.ObserverMode)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    log$default(this, null, "Transaction Succeeded", MapsKt.mapOf(TuplesKt.to(DiagnosticsTracker.PRODUCT_ID_KEY, storeProduct7.getFullIdentifier())), null, 9, null);
                    googleBillingWrapperMakeTransactionVerifier = this.factory.makeTransactionVerifier();
                    if (z7) {
                        Factory factory2 = this.factory;
                        c588412.L$0 = this;
                        c588412.L$1 = storeProduct7;
                        c588412.L$2 = purchaseSource;
                        purchase2 = purchase;
                        c588412.L$3 = purchase2;
                        c588412.L$4 = googleBillingWrapperMakeTransactionVerifier;
                        c588412.Z$0 = z6;
                        c588412.label = 5;
                        if (googleBillingWrapperMakeTransactionVerifier.getLatestTransaction(factory2, c588412) != coroutine_suspended) {
                            purchaseSource3 = purchaseSource;
                            transactionManager2 = this;
                            if (purchase2 == null) {
                                Factory factory3 = transactionManager2.factory;
                                c588412.L$0 = transactionManager2;
                                c588412.L$1 = storeProduct7;
                                c588412.L$2 = purchaseSource3;
                                c588412.L$3 = null;
                                c588412.L$4 = null;
                                c588412.Z$0 = z6;
                                c588412.label = 6;
                                latestTransaction = factory3.makeStoreTransaction(purchase2, c588412);
                                if (latestTransaction != coroutine_suspended) {
                                    purchaseSource2 = purchaseSource3;
                                    storeProduct2 = storeProduct7;
                                    transactionManager = transactionManager2;
                                    storeTransaction = (StoreTransaction) latestTransaction;
                                    storeManager2 = transactionManager.storeManager;
                                    mapInvoke2 = transactionManager.allEntitlementsByProductId.invoke();
                                    c588412.L$0 = transactionManager;
                                    c588412.L$1 = storeProduct2;
                                    c588412.L$2 = purchaseSource2;
                                    c588412.L$3 = storeTransaction;
                                    c588412.Z$0 = z6;
                                    c588412.label = 8;
                                    if (storeManager2.loadPurchasedProducts(mapInvoke2, c588412) != coroutine_suspended) {
                                        transactionManager5 = transactionManager;
                                        z5 = z6;
                                        storeProduct6 = storeProduct2;
                                        purchaseSource7 = purchaseSource2;
                                        storeTransaction3 = storeTransaction;
                                        c588412.L$0 = null;
                                        c588412.L$1 = null;
                                        c588412.L$2 = null;
                                        c588412.L$3 = null;
                                        c588412.label = 9;
                                    }
                                }
                                break;
                            } else {
                                Factory factory4 = transactionManager2.factory;
                                c588412.L$0 = transactionManager2;
                                c588412.L$1 = storeProduct7;
                                c588412.L$2 = purchaseSource3;
                                c588412.L$3 = null;
                                c588412.L$4 = null;
                                c588412.Z$0 = z6;
                                c588412.label = 7;
                                latestTransaction = googleBillingWrapperMakeTransactionVerifier.getLatestTransaction(factory4, c588412);
                                if (latestTransaction != coroutine_suspended) {
                                    purchaseSource2 = purchaseSource3;
                                    storeProduct2 = storeProduct7;
                                    transactionManager = transactionManager2;
                                    storeTransaction = (StoreTransaction) latestTransaction;
                                    storeManager2 = transactionManager.storeManager;
                                    mapInvoke2 = transactionManager.allEntitlementsByProductId.invoke();
                                    c588412.L$0 = transactionManager;
                                    c588412.L$1 = storeProduct2;
                                    c588412.L$2 = purchaseSource2;
                                    c588412.L$3 = storeTransaction;
                                    c588412.Z$0 = z6;
                                    c588412.label = 8;
                                    if (storeManager2.loadPurchasedProducts(mapInvoke2, c588412) != coroutine_suspended) {
                                    }
                                }
                            }
                        }
                    } else {
                        transactionManager = this;
                        storeProduct2 = storeProduct7;
                        purchaseSource2 = purchaseSource;
                        storeTransaction = null;
                        storeManager2 = transactionManager.storeManager;
                        mapInvoke2 = transactionManager.allEntitlementsByProductId.invoke();
                        c588412.L$0 = transactionManager;
                        c588412.L$1 = storeProduct2;
                        c588412.L$2 = purchaseSource2;
                        c588412.L$3 = storeTransaction;
                        c588412.Z$0 = z6;
                        c588412.label = 8;
                        if (storeManager2.loadPurchasedProducts(mapInvoke2, c588412) != coroutine_suspended) {
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                z3 = c58841.Z$1;
                boolean z8 = c58841.Z$0;
                purchaseSource4 = (PurchaseSource) c58841.L$2;
                storeProduct3 = (StoreProduct) c58841.L$1;
                TransactionManager transactionManager7 = (TransactionManager) c58841.L$0;
                ResultKt.throwOnFailure(latestTransaction);
                z6 = z8;
                transactionManager3 = transactionManager7;
                StoreTransaction storeTransaction42 = (StoreTransaction) latestTransaction;
                storeManager = transactionManager3.storeManager;
                mapInvoke = transactionManager3.allEntitlementsByProductId.invoke();
                c58841.L$0 = transactionManager3;
                c58841.L$1 = storeProduct3;
                c58841.L$2 = purchaseSource4;
                c58841.L$3 = storeTransaction42;
                c58841.Z$0 = z6;
                c58841.Z$1 = z3;
                c58841.label = 2;
                if (storeManager.loadPurchasedProducts(mapInvoke, c58841) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                z3 = c58841.Z$1;
                z4 = c58841.Z$0;
                storeTransaction2 = (StoreTransaction) c58841.L$3;
                purchaseSource5 = (PurchaseSource) c58841.L$2;
                storeProduct4 = (StoreProduct) c58841.L$1;
                transactionManager3 = (TransactionManager) c58841.L$0;
                ResultKt.throwOnFailure(latestTransaction);
                c58841.L$0 = transactionManager3;
                c58841.L$1 = storeProduct4;
                c58841.L$2 = purchaseSource5;
                c58841.L$3 = null;
                c58841.Z$0 = z3;
                c58841.label = 3;
                C58841 c5884142 = c58841;
                PurchaseSource purchaseSource82 = purchaseSource5;
                StoreProduct storeProduct82 = storeProduct4;
                TransactionManager transactionManager62 = transactionManager3;
                objTrackTransactionDidSucceed = transactionManager62.trackTransactionDidSucceed(storeTransaction2, storeProduct82, purchaseSource82, z4, c5884142);
                transactionManager4 = transactionManager62;
                storeProduct5 = storeProduct82;
                purchaseSource6 = purchaseSource82;
                c588413 = c5884142;
                if (objTrackTransactionDidSucceed != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 3:
                z3 = c58841.Z$0;
                purchaseSource6 = (PurchaseSource) c58841.L$2;
                storeProduct5 = (StoreProduct) c58841.L$1;
                transactionManager4 = (TransactionManager) c58841.L$0;
                ResultKt.throwOnFailure(latestTransaction);
                c588413 = c58841;
                if (!z3) {
                    break;
                }
                transactionManager4.updateState.invoke(((PurchaseSource.Internal) purchaseSource6).getPaywallInfo().getCacheKey(), new PaywallViewState.Updates.SetLoadingState(PaywallLoadingState.Ready.INSTANCE));
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure(latestTransaction);
                return Unit.INSTANCE;
            case 5:
                boolean z9 = c58841.Z$0;
                googleBillingWrapperMakeTransactionVerifier = (GoogleBillingWrapper) c58841.L$4;
                Purchase purchase3 = (Purchase) c58841.L$3;
                purchaseSource3 = (PurchaseSource) c58841.L$2;
                storeProduct7 = (StoreProduct) c58841.L$1;
                transactionManager2 = (TransactionManager) c58841.L$0;
                ResultKt.throwOnFailure(latestTransaction);
                c588412 = c58841;
                z6 = z9;
                purchase2 = purchase3;
                if (purchase2 == null) {
                }
                return coroutine_suspended;
            case 6:
                boolean z10 = c58841.Z$0;
                purchaseSource2 = (PurchaseSource) c58841.L$2;
                storeProduct2 = (StoreProduct) c58841.L$1;
                transactionManager = (TransactionManager) c58841.L$0;
                ResultKt.throwOnFailure(latestTransaction);
                c588412 = c58841;
                z6 = z10;
                storeTransaction = (StoreTransaction) latestTransaction;
                storeManager2 = transactionManager.storeManager;
                mapInvoke2 = transactionManager.allEntitlementsByProductId.invoke();
                c588412.L$0 = transactionManager;
                c588412.L$1 = storeProduct2;
                c588412.L$2 = purchaseSource2;
                c588412.L$3 = storeTransaction;
                c588412.Z$0 = z6;
                c588412.label = 8;
                if (storeManager2.loadPurchasedProducts(mapInvoke2, c588412) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 7:
                boolean z11 = c58841.Z$0;
                purchaseSource2 = (PurchaseSource) c58841.L$2;
                storeProduct2 = (StoreProduct) c58841.L$1;
                transactionManager = (TransactionManager) c58841.L$0;
                ResultKt.throwOnFailure(latestTransaction);
                c588412 = c58841;
                z6 = z11;
                storeTransaction = (StoreTransaction) latestTransaction;
                storeManager2 = transactionManager.storeManager;
                mapInvoke2 = transactionManager.allEntitlementsByProductId.invoke();
                c588412.L$0 = transactionManager;
                c588412.L$1 = storeProduct2;
                c588412.L$2 = purchaseSource2;
                c588412.L$3 = storeTransaction;
                c588412.Z$0 = z6;
                c588412.label = 8;
                if (storeManager2.loadPurchasedProducts(mapInvoke2, c588412) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 8:
                z5 = c58841.Z$0;
                storeTransaction3 = (StoreTransaction) c58841.L$3;
                purchaseSource7 = (PurchaseSource) c58841.L$2;
                storeProduct6 = (StoreProduct) c58841.L$1;
                transactionManager5 = (TransactionManager) c58841.L$0;
                ResultKt.throwOnFailure(latestTransaction);
                c588412 = c58841;
                c588412.L$0 = null;
                c588412.L$1 = null;
                c588412.L$2 = null;
                c588412.L$3 = null;
                c588412.label = 9;
                break;
            case 9:
                ResultKt.throwOnFailure(latestTransaction);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static /* synthetic */ Object didPurchase$default(TransactionManager transactionManager, StoreProduct storeProduct, PurchaseSource purchaseSource, boolean z, Purchase purchase, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            purchase = null;
        }
        return transactionManager.didPurchase(storeProduct, purchaseSource, z, purchase, z2, continuation);
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$didPurchase$2, reason: invalid class name */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager$didPurchase$2", f = "TransactionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StoreProduct $product;
        final /* synthetic */ PurchaseSource $purchaseSource;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(StoreProduct storeProduct, PurchaseSource purchaseSource, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$product = storeProduct;
            this.$purchaseSource = purchaseSource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionManager.this.new AnonymousClass2(this.$product, this.$purchaseSource, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TransactionManager.log$default(TransactionManager.this, null, "Transaction Succeeded", MapsKt.mapOf(TuplesKt.to(DiagnosticsTracker.PRODUCT_ID_KEY, this.$product.getFullIdentifier()), TuplesKt.to("paywall_state", ((PurchaseSource.Internal) this.$purchaseSource).getState())), null, 9, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00cf, code lost:
    
        if (r3.invoke(r6, r4) != r5) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0144, code lost:
    
        if (r1.invoke(r9, r4) == r5) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object trackCancelled(StoreProduct storeProduct, PurchaseSource purchaseSource, Continuation<? super Unit> continuation) {
        C58901 c58901;
        TransactionManager transactionManager;
        PaywallInfo paywallInfo;
        if (continuation instanceof C58901) {
            c58901 = (C58901) continuation;
            if ((c58901.label & Integer.MIN_VALUE) != 0) {
                c58901.label -= Integer.MIN_VALUE;
            } else {
                c58901 = new C58901(continuation);
            }
        }
        Object obj = c58901.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c58901.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = purchaseSource instanceof PurchaseSource.ObserverMode;
            if (purchaseSource instanceof PurchaseSource.Internal) {
                BuildersKt__Builders_commonKt.launch$default(this.ioScope, null, null, new C58912(storeProduct, purchaseSource, null), 3, null);
                PaywallInfo paywallInfo2 = ((PurchaseSource.Internal) purchaseSource).getPaywallInfo();
                StoreProduct storeProduct2 = storeProduct;
                InternalSuperwallEvent.Transaction transaction = new InternalSuperwallEvent.Transaction(new InternalSuperwallEvent.Transaction.State.Abandon(storeProduct2), paywallInfo2, storeProduct2, null, InternalSuperwallEvent.Transaction.TransactionSource.INTERNAL, z, this.factory.demandScore(), this.factory.demandTier(), null, null, null, 1792, null);
                Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function2 = this.track;
                c58901.L$0 = this;
                c58901.L$1 = paywallInfo2;
                c58901.label = 1;
                if (function2.invoke(transaction, c58901) != coroutine_suspended) {
                    transactionManager = this;
                    paywallInfo = paywallInfo2;
                    Function2<String, Continuation<? super Unit>, Object> function22 = transactionManager.notifyOfTransactionAbandon;
                    String cacheKey = paywallInfo.getCacheKey();
                    c58901.L$0 = transactionManager;
                    c58901.L$1 = paywallInfo;
                    c58901.label = 2;
                }
            } else if ((purchaseSource instanceof PurchaseSource.ExternalPurchase) || z) {
                BuildersKt__Builders_commonKt.launch$default(this.ioScope, null, null, new C58923(storeProduct, null), 3, null);
                StoreProduct storeProduct3 = storeProduct;
                InternalSuperwallEvent.Transaction transaction2 = new InternalSuperwallEvent.Transaction(new InternalSuperwallEvent.Transaction.State.Abandon(storeProduct3), PaywallInfo.INSTANCE.empty(), storeProduct3, null, InternalSuperwallEvent.Transaction.TransactionSource.EXTERNAL, z, this.factory.demandScore(), this.factory.demandTier(), null, null, null, 1792, null);
                Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function23 = this.track;
                c58901.label = 3;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            paywallInfo = (PaywallInfo) c58901.L$1;
            transactionManager = (TransactionManager) c58901.L$0;
            ResultKt.throwOnFailure(obj);
            transactionManager.updateState.invoke(paywallInfo.getCacheKey(), new PaywallViewState.Updates.SetLoadingState(PaywallLoadingState.Ready.INSTANCE));
            return Unit.INSTANCE;
        }
        paywallInfo = (PaywallInfo) c58901.L$1;
        transactionManager = (TransactionManager) c58901.L$0;
        ResultKt.throwOnFailure(obj);
        Function2<String, Continuation<? super Unit>, Object> function222 = transactionManager.notifyOfTransactionAbandon;
        String cacheKey2 = paywallInfo.getCacheKey();
        c58901.L$0 = transactionManager;
        c58901.L$1 = paywallInfo;
        c58901.label = 2;
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$trackCancelled$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager$trackCancelled$2", f = "TransactionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C58912 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StoreProduct $product;
        final /* synthetic */ PurchaseSource $purchaseSource;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C58912(StoreProduct storeProduct, PurchaseSource purchaseSource, Continuation<? super C58912> continuation) {
            super(2, continuation);
            this.$product = storeProduct;
            this.$purchaseSource = purchaseSource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionManager.this.new C58912(this.$product, this.$purchaseSource, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C58912) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TransactionManager.log$default(TransactionManager.this, null, "Transaction Abandoned", MapsKt.mapOf(TuplesKt.to(DiagnosticsTracker.PRODUCT_ID_KEY, this.$product.getFullIdentifier()), TuplesKt.to("paywall_state", ((PurchaseSource.Internal) this.$purchaseSource).getState())), null, 9, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$trackCancelled$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager$trackCancelled$3", f = "TransactionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C58923 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StoreProduct $product;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C58923(StoreProduct storeProduct, Continuation<? super C58923> continuation) {
            super(2, continuation);
            this.$product = storeProduct;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionManager.this.new C58923(this.$product, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C58923) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TransactionManager.log$default(TransactionManager.this, null, "Transaction Abandoned", MapsKt.mapOf(TuplesKt.to(DiagnosticsTracker.PRODUCT_ID_KEY, this.$product.getFullIdentifier())), null, 9, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0127, code lost:
    
        if (r1.invoke(r7, r3) == r4) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handlePendingTransaction(PurchaseSource purchaseSource, Continuation<? super Unit> continuation) {
        C58861 c58861;
        TransactionManager transactionManager;
        if (continuation instanceof C58861) {
            c58861 = (C58861) continuation;
            if ((c58861.label & Integer.MIN_VALUE) != 0) {
                c58861.label -= Integer.MIN_VALUE;
            } else {
                c58861 = new C58861(continuation);
            }
        }
        Object obj = c58861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c58861.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            transactionManager = (TransactionManager) c58861.L$0;
            ResultKt.throwOnFailure(obj);
            transactionManager.showAlert.invoke(new AlertControllerFactory.AlertProps("Waiting for Approval", "Thank you! This purchase is pending approval from your parent. Please try again once it is approved.", null, null, null, null, 60, null));
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        boolean z = purchaseSource instanceof PurchaseSource.ObserverMode;
        if (purchaseSource instanceof PurchaseSource.Internal) {
            BuildersKt__Builders_commonKt.launch$default(this.ioScope, null, null, new C58872(purchaseSource, null), 3, null);
            PaywallInfo paywallInfo = ((PurchaseSource.Internal) purchaseSource).getPaywallInfo();
            InternalSuperwallEvent.Transaction transaction = new InternalSuperwallEvent.Transaction(new InternalSuperwallEvent.Transaction.State.Fail(new TransactionError.Pending("Needs parental approval")), paywallInfo, null, null, InternalSuperwallEvent.Transaction.TransactionSource.INTERNAL, this.factory.makeSuperwallOptions().getShouldObservePurchases(), this.factory.demandScore(), this.factory.demandTier(), null, null, null, 1792, null);
            Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function2 = this.track;
            c58861.L$0 = this;
            c58861.label = 1;
            if (function2.invoke(transaction, c58861) != coroutine_suspended) {
                transactionManager = this;
                transactionManager.showAlert.invoke(new AlertControllerFactory.AlertProps("Waiting for Approval", "Thank you! This purchase is pending approval from your parent. Please try again once it is approved.", null, null, null, null, 60, null));
                return Unit.INSTANCE;
            }
        } else if ((purchaseSource instanceof PurchaseSource.ExternalPurchase) || z) {
            BuildersKt__Builders_commonKt.launch$default(this.ioScope, null, null, new AnonymousClass3(null), 3, null);
            InternalSuperwallEvent.Transaction transaction2 = new InternalSuperwallEvent.Transaction(new InternalSuperwallEvent.Transaction.State.Fail(new TransactionError.Pending("Needs parental approval")), PaywallInfo.INSTANCE.empty(), null, null, InternalSuperwallEvent.Transaction.TransactionSource.EXTERNAL, z, this.factory.demandScore(), this.factory.demandTier(), null, null, null, 1792, null);
            Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function22 = this.track;
            c58861.label = 2;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return coroutine_suspended;
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$handlePendingTransaction$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager$handlePendingTransaction$2", f = "TransactionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C58872 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PurchaseSource $purchaseSource;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C58872(PurchaseSource purchaseSource, Continuation<? super C58872> continuation) {
            super(2, continuation);
            this.$purchaseSource = purchaseSource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionManager.this.new C58872(this.$purchaseSource, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C58872) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TransactionManager.log$default(TransactionManager.this, null, "Transaction Pending", MapsKt.mapOf(TuplesKt.to("paywall", ((PurchaseSource.Internal) this.$purchaseSource).getPaywallInfo())), null, 9, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$handlePendingTransaction$3, reason: invalid class name */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager$handlePendingTransaction$3", f = "TransactionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionManager.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TransactionManager.log$default(TransactionManager.this, null, "Transaction Pending", null, null, 13, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0132 A[PHI: r1 r2 r3
      0x0132: PHI (r1v18 java.lang.Object) = (r1v17 java.lang.Object), (r1v1 java.lang.Object) binds: [B:49:0x012e, B:17:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r2v17 com.superwall.sdk.paywall.view.PaywallView) = (r2v14 com.superwall.sdk.paywall.view.PaywallView), (r2v20 com.superwall.sdk.paywall.view.PaywallView) binds: [B:49:0x012e, B:17:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0132: PHI (r3v11 com.superwall.sdk.store.transactions.TransactionManager) = 
      (r3v8 com.superwall.sdk.store.transactions.TransactionManager)
      (r3v14 com.superwall.sdk.store.transactions.TransactionManager)
     binds: [B:49:0x012e, B:17:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object tryToRestorePurchases(PaywallView paywallView, Continuation<? super RestorationResult> continuation) {
        C58961 c58961;
        PaywallInfo paywallInfoEmpty;
        TransactionManager transactionManager;
        PaywallView paywallView2;
        PaywallViewState state;
        TestModeTransactionHandler testModeTransactionHandler;
        TransactionManager transactionManager2;
        RestorationResult restorationResult;
        RestorationResult restorationResult2;
        SubscriptionStatus subscriptionStatusInvoke;
        Set<Entitlement> setInvoke;
        StoreManager storeManager;
        Map<String, Set<Entitlement>> mapInvoke;
        TransactionManager transactionManager3;
        int i;
        PaywallView paywallView3;
        int i2;
        List listEmptyList;
        SubscriptionStatus.Active active;
        String str;
        Throwable error;
        Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function2;
        InternalSuperwallEvent.Restore restore;
        RestorationResult restorationResult3;
        boolean z;
        TransactionManager transactionManager4;
        PaywallViewState state2;
        PaywallInfo paywallInfoEmpty2;
        RestorationResult restorationResult4;
        PaywallView paywallView4;
        TransactionManager transactionManager5;
        PaywallViewState state3;
        PaywallViewState state4;
        Paywall paywall;
        List<String> productIds;
        if (continuation instanceof C58961) {
            c58961 = (C58961) continuation;
            if ((c58961.label & Integer.MIN_VALUE) != 0) {
                c58961.label -= Integer.MIN_VALUE;
            } else {
                c58961 = new C58961(continuation);
            }
        }
        C58961 c589612 = c58961;
        Object objHandleRestore = c589612.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = 1;
        switch (c589612.label) {
            case 0:
                ResultKt.throwOnFailure(objHandleRestore);
                log$default(this, null, "Attempting Restore", null, null, 13, null);
                TestMode testMode = this.testMode;
                if (testMode != null && testMode.isTestMode() && (testModeTransactionHandler = this.testModeTransactionHandler) != null) {
                    c589612.L$0 = this;
                    c589612.label = 1;
                    objHandleRestore = testModeTransactionHandler.handleRestore(c589612);
                    if (objHandleRestore != coroutine_suspended) {
                        transactionManager2 = this;
                        restorationResult = (RestorationResult) objHandleRestore;
                        if (restorationResult instanceof RestorationResult.Restored) {
                            SubscriptionStatus subscriptionStatusBuildSubscriptionStatus = transactionManager2.testMode.buildSubscriptionStatus();
                            Function1<SubscriptionStatus, Unit> function1 = transactionManager2.setSubscriptionStatus;
                            if (function1 != null) {
                                function1.invoke(subscriptionStatusBuildSubscriptionStatus);
                            }
                        }
                        return restorationResult;
                    }
                } else {
                    if (paywallView == null || (state = paywallView.getState()) == null || (paywallInfoEmpty = state.getInfo()) == null) {
                        paywallInfoEmpty = PaywallInfo.INSTANCE.empty();
                    }
                    if (paywallView != null) {
                        paywallView.updateState(new PaywallViewState.Updates.SetLoadingState(PaywallLoadingState.LoadingPurchase.INSTANCE));
                    }
                    Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function22 = this.track;
                    InternalSuperwallEvent.Restore restore2 = new InternalSuperwallEvent.Restore(InternalSuperwallEvent.Restore.State.Start.INSTANCE, paywallInfoEmpty);
                    c589612.L$0 = this;
                    c589612.L$1 = paywallView;
                    c589612.label = 2;
                    if (function22.invoke(restore2, c589612) != coroutine_suspended) {
                        transactionManager = this;
                        paywallView2 = paywallView;
                        PurchaseController purchaseController = transactionManager.purchaseController;
                        c589612.L$0 = transactionManager;
                        c589612.L$1 = paywallView2;
                        c589612.label = 3;
                        objHandleRestore = purchaseController.restorePurchases(c589612);
                        if (objHandleRestore != coroutine_suspended) {
                            restorationResult2 = (RestorationResult) objHandleRestore;
                            boolean z2 = restorationResult2 instanceof RestorationResult.Restored;
                            subscriptionStatusInvoke = transactionManager.subscriptionStatus.invoke();
                            setInvoke = transactionManager.webEntitlements.invoke();
                            if (!(subscriptionStatusInvoke instanceof SubscriptionStatus.Active) && setInvoke.isEmpty()) {
                                i3 = 0;
                            }
                            storeManager = transactionManager.storeManager;
                            mapInvoke = transactionManager.allEntitlementsByProductId.invoke();
                            c589612.L$0 = transactionManager;
                            c589612.L$1 = paywallView2;
                            c589612.L$2 = restorationResult2;
                            c589612.L$3 = subscriptionStatusInvoke;
                            c589612.L$4 = setInvoke;
                            c589612.I$0 = z2 ? 1 : 0;
                            c589612.I$1 = i3;
                            c589612.label = 4;
                            if (storeManager.loadPurchasedProducts(mapInvoke, c589612) != coroutine_suspended) {
                                transactionManager3 = transactionManager;
                                i = z2 ? 1 : 0;
                                paywallView3 = paywallView2;
                                i2 = i3;
                                boolean zIsWebToAppEnabled = transactionManager3.factory.isWebToAppEnabled();
                                if (paywallView3 == null && (state4 = paywallView3.getState()) != null && (paywall = state4.getPaywall()) != null && (productIds = paywall.getProductIds()) != null) {
                                    List<String> list = productIds;
                                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                                    Iterator<T> it = list.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(transactionManager3.entitlementsById.invoke((String) it.next()));
                                    }
                                    listEmptyList = CollectionsKt.flatten(arrayList);
                                    if (listEmptyList == null) {
                                    }
                                    if (subscriptionStatusInvoke instanceof SubscriptionStatus.Active) {
                                    }
                                    if (active == null) {
                                        Set<Entitlement> setEmptySet = SetsKt.emptySet();
                                        Set setPlus = SetsKt.plus((Set) setEmptySet, (Iterable) setInvoke);
                                        if (i == 0) {
                                        }
                                        if (i == 0) {
                                        }
                                        str = " Original restoration error message: " + (((restorationResult2 instanceof RestorationResult.Failed) || (error = ((RestorationResult.Failed) restorationResult2).getError()) == null) ? null : error.getLocalizedMessage());
                                        String str2 = "Transactions Failed to Restore." + str;
                                        log$default(transactionManager3, null, str2, null, null, 13, null);
                                        function2 = transactionManager3.track;
                                        InternalSuperwallEvent.Restore.State.Failure failure = new InternalSuperwallEvent.Restore.State.Failure(str2);
                                        if (paywallView3 != null) {
                                        }
                                        PaywallInfo paywallInfoEmpty3 = PaywallInfo.INSTANCE.empty();
                                        restore = new InternalSuperwallEvent.Restore(failure, paywallInfoEmpty3);
                                        c589612.L$0 = transactionManager3;
                                        c589612.L$1 = paywallView3;
                                        c589612.L$2 = restorationResult2;
                                        c589612.L$3 = null;
                                        c589612.L$4 = null;
                                        c589612.Z$0 = zIsWebToAppEnabled;
                                        c589612.label = 7;
                                        if (function2.invoke(restore, c589612) != coroutine_suspended) {
                                        }
                                    }
                                } else {
                                    listEmptyList = CollectionsKt.emptyList();
                                    active = subscriptionStatusInvoke instanceof SubscriptionStatus.Active ? (SubscriptionStatus.Active) subscriptionStatusInvoke : null;
                                    if (active == null || (setEmptySet = active.getEntitlements()) == null) {
                                        Set<Entitlement> setEmptySet2 = SetsKt.emptySet();
                                    }
                                    Set setPlus2 = SetsKt.plus((Set) setEmptySet2, (Iterable) setInvoke);
                                    if (i == 0 && i2 != 0) {
                                        if (setPlus2.containsAll(listEmptyList) || !zIsWebToAppEnabled) {
                                            log$default(transactionManager3, null, "Transactions Restored", null, null, 13, null);
                                            Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function23 = transactionManager3.track;
                                            InternalSuperwallEvent.Restore.State.Complete complete = InternalSuperwallEvent.Restore.State.Complete.INSTANCE;
                                            if (paywallView3 == null || (state3 = paywallView3.getState()) == null || (paywallInfoEmpty2 = state3.getInfo()) == null) {
                                                paywallInfoEmpty2 = PaywallInfo.INSTANCE.empty();
                                            }
                                            InternalSuperwallEvent.Restore restore3 = new InternalSuperwallEvent.Restore(complete, paywallInfoEmpty2);
                                            c589612.L$0 = transactionManager3;
                                            c589612.L$1 = paywallView3;
                                            c589612.L$2 = restorationResult2;
                                            c589612.L$3 = null;
                                            c589612.L$4 = null;
                                            c589612.label = 5;
                                            if (function23.invoke(restore3, c589612) != coroutine_suspended) {
                                                restorationResult4 = restorationResult2;
                                                paywallView4 = paywallView3;
                                                transactionManager5 = transactionManager3;
                                                if (paywallView4 != null) {
                                                    PurchaseSource.Internal internal = new PurchaseSource.Internal("", paywallView4.getState());
                                                    c589612.L$0 = restorationResult4;
                                                    c589612.L$1 = null;
                                                    c589612.L$2 = null;
                                                    c589612.label = 6;
                                                    if (transactionManager5.didRestore(null, internal, c589612) == coroutine_suspended) {
                                                    }
                                                }
                                                return restorationResult4;
                                            }
                                        } else {
                                            if (paywallView3 != null) {
                                                paywallView3.updateState(new PaywallViewState.Updates.SetLoadingState(PaywallLoadingState.Ready.INSTANCE));
                                            }
                                            transactionManager3.askToRestoreFromWeb();
                                            return restorationResult2;
                                        }
                                    } else {
                                        if (i == 0 && i2 == 0) {
                                            str = " The user's subscription status is \"inactive\", but the restoration result is \"restored\". Ensure the subscription status is active before confirming successful restoration.";
                                        } else {
                                            str = " Original restoration error message: " + (((restorationResult2 instanceof RestorationResult.Failed) || (error = ((RestorationResult.Failed) restorationResult2).getError()) == null) ? null : error.getLocalizedMessage());
                                        }
                                        String str22 = "Transactions Failed to Restore." + str;
                                        log$default(transactionManager3, null, str22, null, null, 13, null);
                                        function2 = transactionManager3.track;
                                        InternalSuperwallEvent.Restore.State.Failure failure2 = new InternalSuperwallEvent.Restore.State.Failure(str22);
                                        if (paywallView3 != null || (state2 = paywallView3.getState()) == null || (paywallInfoEmpty3 = state2.getInfo()) == null) {
                                            PaywallInfo paywallInfoEmpty32 = PaywallInfo.INSTANCE.empty();
                                        }
                                        restore = new InternalSuperwallEvent.Restore(failure2, paywallInfoEmpty32);
                                        c589612.L$0 = transactionManager3;
                                        c589612.L$1 = paywallView3;
                                        c589612.L$2 = restorationResult2;
                                        c589612.L$3 = null;
                                        c589612.L$4 = null;
                                        c589612.Z$0 = zIsWebToAppEnabled;
                                        c589612.label = 7;
                                        if (function2.invoke(restore, c589612) != coroutine_suspended) {
                                            restorationResult3 = restorationResult2;
                                            z = zIsWebToAppEnabled;
                                            transactionManager4 = transactionManager3;
                                            if (!z) {
                                                transactionManager4.askToRestoreFromWeb();
                                                return restorationResult3;
                                            }
                                            if (paywallView3 != null) {
                                                PaywallView.showAlert$default(paywallView3, transactionManager4.factory.makeSuperwallOptions().getPaywalls().getRestoreFailed().getTitle(), transactionManager4.factory.makeSuperwallOptions().getPaywalls().getRestoreFailed().getMessage(), null, transactionManager4.factory.makeSuperwallOptions().getPaywalls().getRestoreFailed().getCloseButtonTitle(), null, null, 52, null);
                                            }
                                            return restorationResult3;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                transactionManager2 = (TransactionManager) c589612.L$0;
                ResultKt.throwOnFailure(objHandleRestore);
                restorationResult = (RestorationResult) objHandleRestore;
                if (restorationResult instanceof RestorationResult.Restored) {
                }
                return restorationResult;
            case 2:
                paywallView2 = (PaywallView) c589612.L$1;
                transactionManager = (TransactionManager) c589612.L$0;
                ResultKt.throwOnFailure(objHandleRestore);
                PurchaseController purchaseController2 = transactionManager.purchaseController;
                c589612.L$0 = transactionManager;
                c589612.L$1 = paywallView2;
                c589612.label = 3;
                objHandleRestore = purchaseController2.restorePurchases(c589612);
                if (objHandleRestore != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 3:
                paywallView2 = (PaywallView) c589612.L$1;
                transactionManager = (TransactionManager) c589612.L$0;
                ResultKt.throwOnFailure(objHandleRestore);
                restorationResult2 = (RestorationResult) objHandleRestore;
                boolean z22 = restorationResult2 instanceof RestorationResult.Restored;
                subscriptionStatusInvoke = transactionManager.subscriptionStatus.invoke();
                setInvoke = transactionManager.webEntitlements.invoke();
                if (!(subscriptionStatusInvoke instanceof SubscriptionStatus.Active)) {
                    i3 = 0;
                }
                storeManager = transactionManager.storeManager;
                mapInvoke = transactionManager.allEntitlementsByProductId.invoke();
                c589612.L$0 = transactionManager;
                c589612.L$1 = paywallView2;
                c589612.L$2 = restorationResult2;
                c589612.L$3 = subscriptionStatusInvoke;
                c589612.L$4 = setInvoke;
                c589612.I$0 = z22 ? 1 : 0;
                c589612.I$1 = i3;
                c589612.label = 4;
                if (storeManager.loadPurchasedProducts(mapInvoke, c589612) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 4:
                i2 = c589612.I$1;
                i = c589612.I$0;
                Set<Entitlement> set = (Set) c589612.L$4;
                subscriptionStatusInvoke = (SubscriptionStatus) c589612.L$3;
                RestorationResult restorationResult5 = (RestorationResult) c589612.L$2;
                PaywallView paywallView5 = (PaywallView) c589612.L$1;
                TransactionManager transactionManager6 = (TransactionManager) c589612.L$0;
                ResultKt.throwOnFailure(objHandleRestore);
                restorationResult2 = restorationResult5;
                transactionManager3 = transactionManager6;
                setInvoke = set;
                paywallView3 = paywallView5;
                boolean zIsWebToAppEnabled2 = transactionManager3.factory.isWebToAppEnabled();
                if (paywallView3 == null) {
                    listEmptyList = CollectionsKt.emptyList();
                    if (subscriptionStatusInvoke instanceof SubscriptionStatus.Active) {
                    }
                    if (active == null) {
                    }
                }
                return coroutine_suspended;
            case 5:
                restorationResult4 = (RestorationResult) c589612.L$2;
                paywallView4 = (PaywallView) c589612.L$1;
                transactionManager5 = (TransactionManager) c589612.L$0;
                ResultKt.throwOnFailure(objHandleRestore);
                if (paywallView4 != null) {
                }
                return restorationResult4;
            case 6:
                RestorationResult restorationResult6 = (RestorationResult) c589612.L$0;
                ResultKt.throwOnFailure(objHandleRestore);
                return restorationResult6;
            case 7:
                z = c589612.Z$0;
                restorationResult3 = (RestorationResult) c589612.L$2;
                paywallView3 = (PaywallView) c589612.L$1;
                transactionManager4 = (TransactionManager) c589612.L$0;
                ResultKt.throwOnFailure(objHandleRestore);
                if (!z) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void askToRestoreFromWeb() {
        boolean zIsEmpty = Superwall.INSTANCE.getInstance().getEntitlements().getActiveDeviceEntitlements$superwall_release().isEmpty();
        this.showAlert.invoke(new AlertControllerFactory.AlertProps(!zIsEmpty ? "Restore via the web?" : "No Subscription Found", !zIsEmpty ? "Your Play Store subscriptions were restored. Would you like to check for more on the web?" : "No Play Store subscription found, would you like to check on the web?", "Yes", "Close", new Function0() { // from class: com.superwall.sdk.store.transactions.TransactionManager$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TransactionManager.askToRestoreFromWeb$lambda$16();
            }
        }, null, 32, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit askToRestoreFromWeb$lambda$16() {
        OpenWebRestoreKt.openRestoreOnWeb(Superwall.INSTANCE.getInstance());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.superwall.sdk.store.transactions.TransactionManager$presentAlert$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TransactionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.store.transactions.TransactionManager$presentAlert$2", f = "TransactionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C58882 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Error $error;
        final /* synthetic */ StoreProduct $product;
        final /* synthetic */ PaywallViewState $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C58882(StoreProduct storeProduct, PaywallViewState paywallViewState, Error error, Continuation<? super C58882> continuation) {
            super(2, continuation);
            this.$product = storeProduct;
            this.$state = paywallViewState;
            this.$error = error;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TransactionManager.this.new C58882(this.$product, this.$state, this.$error, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C58882) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TransactionManager.log$default(TransactionManager.this, null, "Transaction Error", MapsKt.mapOf(TuplesKt.to(DiagnosticsTracker.PRODUCT_ID_KEY, this.$product.getFullIdentifier()), TuplesKt.to("paywall_state", this.$state)), this.$error, 1, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object presentAlert(Error error, StoreProduct storeProduct, PaywallViewState paywallViewState, Continuation<? super Unit> continuation) {
        BuildersKt__Builders_commonKt.launch$default(this.ioScope, null, null, new C58882(storeProduct, paywallViewState, error, null), 3, null);
        Function1<AlertControllerFactory.AlertProps, Unit> function1 = this.showAlert;
        String message = error.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        function1.invoke(new AlertControllerFactory.AlertProps("An error occurred", message, null, null, null, null, 60, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x017a, code lost:
    
        if (r2.invoke(r1, r5) == r6) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01be, code lost:
    
        if (r2.invoke(r1, r5) == r6) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01d9, code lost:
    
        if (r2.invoke(r1, r5) == r6) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0279, code lost:
    
        if (r2.invoke(r1, r5) == r6) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x029a, code lost:
    
        if (r2.invoke(r1, r5) == r6) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x02b9, code lost:
    
        if (r2.invoke(r1, r5) == r6) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object trackTransactionDidSucceed(StoreTransaction storeTransaction, StoreProduct storeProduct, PurchaseSource purchaseSource, boolean z, Continuation<? super Unit> continuation) {
        C58951 c58951;
        TransactionManager transactionManager;
        PaywallInfo paywallInfo;
        TransactionManager transactionManager2;
        StoreProduct storeProduct2;
        boolean z2;
        Long l;
        EventsQueue eventsQueue;
        PurchaseSource purchaseSource2;
        Long l2;
        StoreProduct storeProduct3;
        TransactionManager transactionManager3;
        PaywallInfo paywallInfo2;
        EventsQueue eventsQueue2;
        StoreProduct storeProduct4;
        boolean z3;
        TransactionManager transactionManager4;
        StoreProduct storeProduct5 = storeProduct;
        PurchaseSource purchaseSource3 = purchaseSource;
        boolean z4 = z;
        if (continuation instanceof C58951) {
            c58951 = (C58951) continuation;
            if ((c58951.label & Integer.MIN_VALUE) != 0) {
                c58951.label -= Integer.MIN_VALUE;
            } else {
                c58951 = new C58951(continuation);
            }
        }
        Object obj = c58951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c58951.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                boolean z5 = purchaseSource3 instanceof PurchaseSource.ObserverMode;
                if (!(purchaseSource3 instanceof PurchaseSource.Internal)) {
                    if (!(purchaseSource3 instanceof PurchaseSource.ExternalPurchase) && !z5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    StoreProduct storeProduct6 = storeProduct5;
                    InternalSuperwallEvent.Transaction transaction = new InternalSuperwallEvent.Transaction(new InternalSuperwallEvent.Transaction.State.Complete(storeProduct6, storeTransaction), PaywallInfo.INSTANCE.empty(), storeProduct6, storeTransaction, InternalSuperwallEvent.Transaction.TransactionSource.EXTERNAL, z5, this.factory.demandScore(), this.factory.demandTier(), this.factory.getCurrentUserAttributes(), null, this.storeManager.getStorefrontCountryCode(), 512, null);
                    Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function2 = this.track;
                    c58951.L$0 = this;
                    c58951.L$1 = storeProduct5;
                    c58951.Z$0 = z4;
                    c58951.label = 7;
                    if (function2.invoke(transaction, c58951) != coroutine_suspended) {
                        transactionManager = this;
                        eventsQueue2 = transactionManager.eventsQueue;
                        c58951.L$0 = transactionManager;
                        c58951.L$1 = storeProduct5;
                        c58951.Z$0 = z4;
                        c58951.label = 8;
                        if (EventsQueue.flushInternal$default(eventsQueue2, 0, c58951, 1, null) != coroutine_suspended) {
                            TransactionManager transactionManager5 = transactionManager;
                            storeProduct4 = storeProduct5;
                            z3 = z4;
                            transactionManager4 = transactionManager5;
                            if (storeProduct4.getSubscriptionPeriod() != null) {
                                InternalSuperwallEvent.NonRecurringProductPurchase nonRecurringProductPurchase = new InternalSuperwallEvent.NonRecurringProductPurchase(PaywallInfo.INSTANCE.empty(), storeProduct4);
                                Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function22 = transactionManager4.track;
                                c58951.L$0 = null;
                                c58951.L$1 = null;
                                c58951.label = 9;
                            } else if (!z3) {
                                InternalSuperwallEvent.SubscriptionStart subscriptionStart = new InternalSuperwallEvent.SubscriptionStart(PaywallInfo.INSTANCE.empty(), storeProduct4);
                                Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function23 = transactionManager4.track;
                                c58951.L$0 = null;
                                c58951.L$1 = null;
                                c58951.label = 11;
                            } else {
                                InternalSuperwallEvent.FreeTrialStart freeTrialStart = new InternalSuperwallEvent.FreeTrialStart(PaywallInfo.INSTANCE.empty(), storeProduct4);
                                Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function24 = transactionManager4.track;
                                c58951.L$0 = null;
                                c58951.L$1 = null;
                                c58951.label = 10;
                            }
                        }
                    }
                    break;
                } else {
                    Date trialPeriodEndDate = storeProduct5.getTrialPeriodEndDate();
                    Long lBoxLong = trialPeriodEndDate != null ? Boxing.boxLong(trialPeriodEndDate.getTime()) : null;
                    paywallInfo = ((PurchaseSource.Internal) purchaseSource3).getPaywallInfo();
                    StoreProduct storeProduct7 = storeProduct5;
                    InternalSuperwallEvent.Transaction transaction2 = new InternalSuperwallEvent.Transaction(new InternalSuperwallEvent.Transaction.State.Complete(storeProduct7, storeTransaction), paywallInfo, storeProduct7, storeTransaction, InternalSuperwallEvent.Transaction.TransactionSource.INTERNAL, false, this.factory.demandScore(), this.factory.demandTier(), this.factory.getCurrentUserAttributes(), null, this.storeManager.getStorefrontCountryCode(), 512, null);
                    Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function25 = this.track;
                    c58951.L$0 = this;
                    c58951.L$1 = storeProduct5;
                    c58951.L$2 = purchaseSource3;
                    c58951.L$3 = lBoxLong;
                    c58951.L$4 = paywallInfo;
                    c58951.Z$0 = z4;
                    c58951.label = 1;
                    if (function25.invoke(transaction2, c58951) != coroutine_suspended) {
                        transactionManager2 = this;
                        storeProduct2 = storeProduct5;
                        z2 = z4;
                        l = lBoxLong;
                        eventsQueue = transactionManager2.eventsQueue;
                        c58951.L$0 = transactionManager2;
                        c58951.L$1 = storeProduct2;
                        c58951.L$2 = purchaseSource3;
                        c58951.L$3 = l;
                        c58951.L$4 = paywallInfo;
                        c58951.Z$0 = z2;
                        c58951.label = 2;
                        if (EventsQueue.flushInternal$default(eventsQueue, 0, c58951, 1, null) != coroutine_suspended) {
                            purchaseSource2 = purchaseSource3;
                            l2 = l;
                            storeProduct3 = storeProduct2;
                            transactionManager3 = transactionManager2;
                            paywallInfo2 = paywallInfo;
                            if (storeProduct3.getSubscriptionPeriod() == null) {
                                Function4<String, Long, String, Continuation<? super Unit>, Object> function4 = transactionManager3.notifyOfTransactionComplete;
                                String cacheKey = ((PurchaseSource.Internal) purchaseSource2).getPaywallInfo().getCacheKey();
                                String fullIdentifier = storeProduct3.getFullIdentifier();
                                c58951.L$0 = transactionManager3;
                                c58951.L$1 = storeProduct3;
                                c58951.L$2 = paywallInfo2;
                                c58951.L$3 = null;
                                c58951.L$4 = null;
                                c58951.Z$0 = z2;
                                c58951.label = 4;
                                if (function4.invoke(cacheKey, l2, fullIdentifier, c58951) != coroutine_suspended) {
                                    if (!z2) {
                                        InternalSuperwallEvent.FreeTrialStart freeTrialStart2 = new InternalSuperwallEvent.FreeTrialStart(paywallInfo2, storeProduct3);
                                        Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function26 = transactionManager3.track;
                                        c58951.L$0 = null;
                                        c58951.L$1 = null;
                                        c58951.L$2 = null;
                                        c58951.label = 5;
                                    } else {
                                        InternalSuperwallEvent.SubscriptionStart subscriptionStart2 = new InternalSuperwallEvent.SubscriptionStart(paywallInfo2, storeProduct3);
                                        Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function27 = transactionManager3.track;
                                        c58951.L$0 = null;
                                        c58951.L$1 = null;
                                        c58951.L$2 = null;
                                        c58951.label = 6;
                                    }
                                }
                            } else {
                                InternalSuperwallEvent.NonRecurringProductPurchase nonRecurringProductPurchase2 = new InternalSuperwallEvent.NonRecurringProductPurchase(paywallInfo2, storeProduct3);
                                Function2<TrackableSuperwallEvent, Continuation<? super Unit>, Object> function28 = transactionManager3.track;
                                c58951.L$0 = null;
                                c58951.L$1 = null;
                                c58951.L$2 = null;
                                c58951.L$3 = null;
                                c58951.L$4 = null;
                                c58951.label = 3;
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 1:
                z2 = c58951.Z$0;
                PaywallInfo paywallInfo3 = (PaywallInfo) c58951.L$4;
                l = (Long) c58951.L$3;
                PurchaseSource purchaseSource4 = (PurchaseSource) c58951.L$2;
                storeProduct2 = (StoreProduct) c58951.L$1;
                transactionManager2 = (TransactionManager) c58951.L$0;
                ResultKt.throwOnFailure(obj);
                paywallInfo = paywallInfo3;
                purchaseSource3 = purchaseSource4;
                eventsQueue = transactionManager2.eventsQueue;
                c58951.L$0 = transactionManager2;
                c58951.L$1 = storeProduct2;
                c58951.L$2 = purchaseSource3;
                c58951.L$3 = l;
                c58951.L$4 = paywallInfo;
                c58951.Z$0 = z2;
                c58951.label = 2;
                if (EventsQueue.flushInternal$default(eventsQueue, 0, c58951, 1, null) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                z2 = c58951.Z$0;
                paywallInfo2 = (PaywallInfo) c58951.L$4;
                Long l3 = (Long) c58951.L$3;
                PurchaseSource purchaseSource5 = (PurchaseSource) c58951.L$2;
                StoreProduct storeProduct8 = (StoreProduct) c58951.L$1;
                TransactionManager transactionManager6 = (TransactionManager) c58951.L$0;
                ResultKt.throwOnFailure(obj);
                l2 = l3;
                storeProduct3 = storeProduct8;
                purchaseSource2 = purchaseSource5;
                transactionManager3 = transactionManager6;
                if (storeProduct3.getSubscriptionPeriod() == null) {
                }
                return coroutine_suspended;
            case 3:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 4:
                z2 = c58951.Z$0;
                paywallInfo2 = (PaywallInfo) c58951.L$2;
                storeProduct3 = (StoreProduct) c58951.L$1;
                transactionManager3 = (TransactionManager) c58951.L$0;
                ResultKt.throwOnFailure(obj);
                if (!z2) {
                }
                return coroutine_suspended;
            case 5:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 7:
                boolean z6 = c58951.Z$0;
                StoreProduct storeProduct9 = (StoreProduct) c58951.L$1;
                TransactionManager transactionManager7 = (TransactionManager) c58951.L$0;
                ResultKt.throwOnFailure(obj);
                z4 = z6;
                storeProduct5 = storeProduct9;
                transactionManager = transactionManager7;
                eventsQueue2 = transactionManager.eventsQueue;
                c58951.L$0 = transactionManager;
                c58951.L$1 = storeProduct5;
                c58951.Z$0 = z4;
                c58951.label = 8;
                if (EventsQueue.flushInternal$default(eventsQueue2, 0, c58951, 1, null) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 8:
                z3 = c58951.Z$0;
                storeProduct4 = (StoreProduct) c58951.L$1;
                transactionManager4 = (TransactionManager) c58951.L$0;
                ResultKt.throwOnFailure(obj);
                if (storeProduct4.getSubscriptionPeriod() != null) {
                }
                return coroutine_suspended;
            case 9:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 10:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 11:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void log$default(TransactionManager transactionManager, LogLevel logLevel, String str, Map map, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            logLevel = LogLevel.debug;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 8) != 0) {
            th = null;
        }
        transactionManager.log(logLevel, str, map, th);
    }

    private final void log(LogLevel logLevel, String message, Map<String, ? extends Object> info, Throwable error) {
        Logger.INSTANCE.debug(logLevel, LogScope.paywallTransactions, message, info, error);
    }
}
