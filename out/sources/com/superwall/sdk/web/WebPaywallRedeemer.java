package com.superwall.sdk.web;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.a.a.o.b;
import com.amazon.a.a.o.b.f;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.explorestack.protobuf.openrtb.LossReason;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.revenuecat.purchases.common.responses.CustomerInfoResponseJsonKeys;
import com.superwall.sdk.Superwall;
import com.superwall.sdk.analytics.internal.trackable.InternalSuperwallEvent;
import com.superwall.sdk.analytics.internal.trackable.Trackable;
import com.superwall.sdk.customer.CustomerInfoManager;
import com.superwall.sdk.logger.LogLevel;
import com.superwall.sdk.logger.LogScope;
import com.superwall.sdk.logger.Logger;
import com.superwall.sdk.misc.Either;
import com.superwall.sdk.misc.IOScope;
import com.superwall.sdk.models.customer.CustomerInfo;
import com.superwall.sdk.models.entitlements.Entitlement;
import com.superwall.sdk.models.entitlements.Redeemable;
import com.superwall.sdk.models.entitlements.SubscriptionStatus;
import com.superwall.sdk.models.entitlements.TransactionReceipt;
import com.superwall.sdk.models.entitlements.WebEntitlements;
import com.superwall.sdk.models.internal.DeviceVendorId;
import com.superwall.sdk.models.internal.ErrorInfo;
import com.superwall.sdk.models.internal.RedemptionOwnership;
import com.superwall.sdk.models.internal.RedemptionOwnershipType;
import com.superwall.sdk.models.internal.RedemptionResult;
import com.superwall.sdk.models.internal.WebRedemptionResponse;
import com.superwall.sdk.network.Network;
import com.superwall.sdk.network.NetworkError;
import com.superwall.sdk.network.SuperwallAPI;
import com.superwall.sdk.paywall.presentation.PaywallInfo;
import com.superwall.sdk.storage.LastWebEntitlementsFetchDate;
import com.superwall.sdk.storage.LatestRedemptionResponse;
import com.superwall.sdk.storage.LatestWebCustomerInfo;
import com.superwall.sdk.storage.Storage;
import com.superwall.sdk.utilities.ErrorTrackingKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: WebPaywallRedeemer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u000289B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0002J\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020#0\"H\u0086@¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'H\u0086@¢\u0006\u0002\u0010(J4\u0010)\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*\u0012\u0004\u0012\u00020#0\"2\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020/H\u0086@¢\u0006\u0004\b0\u00101J\u000e\u00102\u001a\u00020\u001a2\u0006\u00103\u001a\u000204J\u0012\u00105\u001a\u00020\u001a2\b\b\u0002\u00106\u001a\u000207H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/superwall/sdk/web/WebPaywallRedeemer;", "", "context", "Landroid/content/Context;", "ioScope", "Lcom/superwall/sdk/misc/IOScope;", "deepLinkReferrer", "Lcom/superwall/sdk/web/CheckForReferral;", "network", "Lcom/superwall/sdk/network/Network;", "storage", "Lcom/superwall/sdk/storage/Storage;", "customerInfoManager", "Lcom/superwall/sdk/customer/CustomerInfoManager;", "factory", "Lcom/superwall/sdk/web/WebPaywallRedeemer$Factory;", "<init>", "(Landroid/content/Context;Lcom/superwall/sdk/misc/IOScope;Lcom/superwall/sdk/web/CheckForReferral;Lcom/superwall/sdk/network/Network;Lcom/superwall/sdk/storage/Storage;Lcom/superwall/sdk/customer/CustomerInfoManager;Lcom/superwall/sdk/web/WebPaywallRedeemer$Factory;)V", "getDeepLinkReferrer$superwall_release", "()Lcom/superwall/sdk/web/CheckForReferral;", "getCustomerInfoManager$superwall_release", "()Lcom/superwall/sdk/customer/CustomerInfoManager;", "pollingJob", "Lkotlinx/coroutines/Job;", "redemptionJob", "track", "", "event", "Lcom/superwall/sdk/analytics/internal/trackable/Trackable;", "(Lcom/superwall/sdk/analytics/internal/trackable/Trackable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "convertToJsonElement", "Lkotlinx/serialization/json/JsonElement;", "value", "checkForRefferal", "Lcom/superwall/sdk/misc/Either;", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "redeem", "redemption", "Lcom/superwall/sdk/web/WebPaywallRedeemer$RedeemType;", "(Lcom/superwall/sdk/web/WebPaywallRedeemer$RedeemType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkForWebEntitlements", "", "Lcom/superwall/sdk/models/entitlements/Entitlement;", "userId", "Lcom/superwall/sdk/models/internal/UserId;", "deviceId", "Lcom/superwall/sdk/models/internal/DeviceVendorId;", "checkForWebEntitlements-AKGx8qU", "(Ljava/lang/String;Lcom/superwall/sdk/models/internal/DeviceVendorId;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "ownership", "Lcom/superwall/sdk/models/internal/RedemptionOwnershipType;", "startPolling", "maxAge", "", "Factory", "RedeemType", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebPaywallRedeemer {
    private final Context context;
    private final CustomerInfoManager customerInfoManager;
    private final CheckForReferral deepLinkReferrer;
    private final Factory factory;
    private final IOScope ioScope;
    private final Network network;
    private Job pollingJob;
    private Job redemptionJob;
    private final Storage storage;

    /* JADX INFO: compiled from: WebPaywallRedeemer.kt */
    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&J\u0011\u0010\f\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0011H&J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\u0016\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH&J\u000e\u0010\u001b\u001a\u00020\u001cH¦@¢\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u001dJ\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&J\b\u0010 \u001a\u00020!H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0013H&J\b\u0010$\u001a\u00020\u001cH&J\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&H¦@¢\u0006\u0002\u0010\u001dJ\b\u0010(\u001a\u00020\u0013H&J\u0014\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010*H&J\b\u0010+\u001a\u00020\u0003H&J\b\u0010,\u001a\u00020\u001cH&¨\u0006-"}, d2 = {"Lcom/superwall/sdk/web/WebPaywallRedeemer$Factory;", "", "willRedeemLink", "", "didRedeemLink", "redemptionResult", "Lcom/superwall/sdk/models/internal/RedemptionResult;", "maxAge", "", "getActiveDeviceEntitlements", "", "Lcom/superwall/sdk/models/entitlements/Entitlement;", "getUserId", "Lcom/superwall/sdk/models/internal/UserId;", "getUserId-P5Wmf0A", "()Ljava/lang/String;", "getDeviceId", "Lcom/superwall/sdk/models/internal/DeviceVendorId;", "getAliasId", "", "track", "event", "Lcom/superwall/sdk/analytics/internal/trackable/Trackable;", "(Lcom/superwall/sdk/analytics/internal/trackable/Trackable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "internallySetSubscriptionStatus", "status", "Lcom/superwall/sdk/models/entitlements/SubscriptionStatus;", "isPaywallVisible", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "triggerRestoreInPaywall", "currentPaywallEntitlements", "getPaywallInfo", "Lcom/superwall/sdk/paywall/presentation/PaywallInfo;", "trackRestorationFailed", "message", "isWebToAppEnabled", b.G, "", "Lcom/superwall/sdk/models/entitlements/TransactionReceipt;", "getExternalAccountId", "getIntegrationProps", "", "closePaywallIfExists", "isPaymentSheetOpen", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Factory {
        void closePaywallIfExists();

        Set<Entitlement> currentPaywallEntitlements();

        void didRedeemLink(RedemptionResult redemptionResult);

        Set<Entitlement> getActiveDeviceEntitlements();

        String getAliasId();

        DeviceVendorId getDeviceId();

        String getExternalAccountId();

        Map<String, Object> getIntegrationProps();

        PaywallInfo getPaywallInfo();

        /* JADX INFO: renamed from: getUserId-P5Wmf0A */
        String mo13604getUserIdP5Wmf0A();

        void internallySetSubscriptionStatus(SubscriptionStatus status);

        boolean isPaymentSheetOpen();

        Object isPaywallVisible(Continuation<? super Boolean> continuation);

        boolean isWebToAppEnabled();

        long maxAge();

        Object receipts(Continuation<? super List<TransactionReceipt>> continuation);

        Object track(Trackable trackable, Continuation<? super Unit> continuation);

        void trackRestorationFailed(String message);

        Object triggerRestoreInPaywall(Continuation<? super Unit> continuation);

        void willRedeemLink();
    }

    /* JADX INFO: compiled from: WebPaywallRedeemer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RedemptionOwnershipType.values().length];
            try {
                iArr[RedemptionOwnershipType.AppUser.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RedemptionOwnershipType.Device.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.web.WebPaywallRedeemer$checkForRefferal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebPaywallRedeemer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.web.WebPaywallRedeemer", f = "WebPaywallRedeemer.kt", i = {0}, l = {137, 140}, m = "checkForRefferal", n = {"this"}, s = {"L$0"})
    static final class C58971 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C58971(Continuation<? super C58971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebPaywallRedeemer.this.checkForRefferal(this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.web.WebPaywallRedeemer$redeem$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebPaywallRedeemer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.web.WebPaywallRedeemer", f = "WebPaywallRedeemer.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 7, 8, 8, 8, 9, 9}, l = {193, 194, 202, LossReason.LOSS_REASON_CREATIVE_FILTERED_CREATIVE_ATTRIBUTE_EXCLUSIONS_VALUE, 204, 220, 257, 262, 296, 323}, m = "redeem", n = {"this", "redemption", "allCodes", "this", "redemption", "allCodes", "this", "redemption", "allCodes", "this", "redemption", "this", "redemption", "this", "redemption", "it", "this", "redemption", "it", "this", "redemption", "it", "this", "redemption", "it", "this", "errorMessage"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C58991 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C58991(Continuation<? super C58991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebPaywallRedeemer.this.redeem(null, this);
        }
    }

    public WebPaywallRedeemer(Context context, IOScope ioScope, CheckForReferral deepLinkReferrer, Network network, Storage storage, CustomerInfoManager customerInfoManager, Factory factory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        Intrinsics.checkNotNullParameter(deepLinkReferrer, "deepLinkReferrer");
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(customerInfoManager, "customerInfoManager");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.context = context;
        this.ioScope = ioScope;
        this.deepLinkReferrer = deepLinkReferrer;
        this.network = network;
        this.storage = storage;
        this.customerInfoManager = customerInfoManager;
        this.factory = factory;
        BuildersKt__Builders_commonKt.launch$default(ioScope, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: getDeepLinkReferrer$superwall_release, reason: from getter */
    public final CheckForReferral getDeepLinkReferrer() {
        return this.deepLinkReferrer;
    }

    /* JADX INFO: renamed from: getCustomerInfoManager$superwall_release, reason: from getter */
    public final CustomerInfoManager getCustomerInfoManager() {
        return this.customerInfoManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object track(Trackable trackable, Continuation<? super Unit> continuation) {
        Object objTrack = this.factory.track(trackable, continuation);
        return objTrack == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objTrack : Unit.INSTANCE;
    }

    private final JsonElement convertToJsonElement(Object value) {
        JsonElement jsonElementConvertToJsonElement;
        if (value == null) {
            return null;
        }
        if (value instanceof String) {
            return JsonElementKt.JsonPrimitive((String) value);
        }
        if (value instanceof Number) {
            return JsonElementKt.JsonPrimitive((Number) value);
        }
        if (value instanceof Boolean) {
            return JsonElementKt.JsonPrimitive((Boolean) value);
        }
        if (!(value instanceof Map)) {
            if (!(value instanceof Collection)) {
                return JsonElementKt.JsonPrimitive(value.toString());
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) value).iterator();
            while (it.hasNext()) {
                JsonElement jsonElementConvertToJsonElement2 = convertToJsonElement(it.next());
                if (jsonElementConvertToJsonElement2 != null) {
                    arrayList.add(jsonElementConvertToJsonElement2);
                }
            }
            return new JsonArray(arrayList);
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        for (Map.Entry entry : ((Map) value).entrySet()) {
            Object key = entry.getKey();
            Object value2 = entry.getValue();
            if ((key instanceof String) && value2 != null && (jsonElementConvertToJsonElement = convertToJsonElement(value2)) != null) {
                jsonObjectBuilder.put((String) key, jsonElementConvertToJsonElement);
            }
        }
        return jsonObjectBuilder.build();
    }

    /* JADX INFO: renamed from: com.superwall.sdk.web.WebPaywallRedeemer$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebPaywallRedeemer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.web.WebPaywallRedeemer$1", f = "WebPaywallRedeemer.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebPaywallRedeemer.this.new AnonymousClass1(continuation);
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
                if (WebPaywallRedeemer.this.factory.isWebToAppEnabled()) {
                    this.label = 1;
                    if (WebPaywallRedeemer.this.checkForRefferal(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006f, code lost:
    
        if (r2.redeem(r4, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkForRefferal(Continuation<? super Either<Unit, Throwable>> continuation) {
        C58971 c58971;
        Object objMo13793checkForReferralIoAF18A;
        WebPaywallRedeemer webPaywallRedeemer;
        if (continuation instanceof C58971) {
            c58971 = (C58971) continuation;
            if ((c58971.label & Integer.MIN_VALUE) != 0) {
                c58971.label -= Integer.MIN_VALUE;
            } else {
                c58971 = new C58971(continuation);
            }
        }
        Object obj = c58971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c58971.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CheckForReferral checkForReferral = this.deepLinkReferrer;
                c58971.L$0 = this;
                c58971.label = 1;
                objMo13793checkForReferralIoAF18A = checkForReferral.mo13793checkForReferralIoAF18A(c58971);
                if (objMo13793checkForReferralIoAF18A == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webPaywallRedeemer = this;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return new Either.Success(Unit.INSTANCE);
                }
                webPaywallRedeemer = (WebPaywallRedeemer) c58971.L$0;
                ResultKt.throwOnFailure(obj);
                objMo13793checkForReferralIoAF18A = ((Result) obj).getValue();
            }
            Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objMo13793checkForReferralIoAF18A);
            if (thM15027exceptionOrNullimpl == null) {
                RedeemType.Code code = new RedeemType.Code((String) objMo13793checkForReferralIoAF18A);
                c58971.L$0 = null;
                c58971.label = 2;
            } else {
                throw thM15027exceptionOrNullimpl;
            }
        } catch (Throwable th) {
            return new Either.Failure(th);
        }
    }

    /* JADX INFO: compiled from: WebPaywallRedeemer.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\b\t\nR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/superwall/sdk/web/WebPaywallRedeemer$RedeemType;", "", "description", "", "getDescription", "()Ljava/lang/String;", "code", "getCode", "Code", "Existing", "IntegrationAttributes", "Lcom/superwall/sdk/web/WebPaywallRedeemer$RedeemType$Code;", "Lcom/superwall/sdk/web/WebPaywallRedeemer$RedeemType$Existing;", "Lcom/superwall/sdk/web/WebPaywallRedeemer$RedeemType$IntegrationAttributes;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface RedeemType {
        String getCode();

        String getDescription();

        /* JADX INFO: compiled from: WebPaywallRedeemer.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/superwall/sdk/web/WebPaywallRedeemer$RedeemType$Code;", "Lcom/superwall/sdk/web/WebPaywallRedeemer$RedeemType;", "code", "", "<init>", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "description", "getDescription", "component1", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Code implements RedeemType {
            private final String code;
            private final String description;

            public static /* synthetic */ Code copy$default(Code code, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = code.code;
                }
                return code.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            public final Code copy(String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                return new Code(code);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Code) && Intrinsics.areEqual(this.code, ((Code) other).code);
            }

            public int hashCode() {
                return this.code.hashCode();
            }

            public String toString() {
                return "Code(code=" + this.code + ")";
            }

            public Code(String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                this.code = code;
                this.description = "CODE";
            }

            @Override // com.superwall.sdk.web.WebPaywallRedeemer.RedeemType
            public String getCode() {
                return this.code;
            }

            @Override // com.superwall.sdk.web.WebPaywallRedeemer.RedeemType
            public String getDescription() {
                return this.description;
            }
        }

        /* JADX INFO: compiled from: WebPaywallRedeemer.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/superwall/sdk/web/WebPaywallRedeemer$RedeemType$Existing;", "Lcom/superwall/sdk/web/WebPaywallRedeemer$RedeemType;", "<init>", "()V", "description", "", "getDescription", "()Ljava/lang/String;", "code", "getCode", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Existing implements RedeemType {
            private static final String code = null;
            public static final Existing INSTANCE = new Existing();
            private static final String description = "EXISTING_CODES";

            private Existing() {
            }

            @Override // com.superwall.sdk.web.WebPaywallRedeemer.RedeemType
            public String getDescription() {
                return description;
            }

            @Override // com.superwall.sdk.web.WebPaywallRedeemer.RedeemType
            public String getCode() {
                return code;
            }
        }

        /* JADX INFO: compiled from: WebPaywallRedeemer.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/superwall/sdk/web/WebPaywallRedeemer$RedeemType$IntegrationAttributes;", "Lcom/superwall/sdk/web/WebPaywallRedeemer$RedeemType;", "<init>", "()V", "code", "", "getCode", "()Ljava/lang/String;", "description", "getDescription", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class IntegrationAttributes implements RedeemType {
            public static final IntegrationAttributes INSTANCE = new IntegrationAttributes();
            private static final String description = "INTEGRATION_ATTRIBUTES";

            @Override // com.superwall.sdk.web.WebPaywallRedeemer.RedeemType
            public String getCode() {
                return null;
            }

            private IntegrationAttributes() {
            }

            @Override // com.superwall.sdk.web.WebPaywallRedeemer.RedeemType
            public String getDescription() {
                return description;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0499 A[LOOP:2: B:155:0x0493->B:157:0x0499, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04ca A[LOOP:3: B:159:0x04c4->B:161:0x04ca, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cd A[PHI: r1 r2 r4 r7 r8 r9 r10 r11
      0x00cd: PHI (r1v15 com.superwall.sdk.models.internal.DeviceVendorId) = (r1v12 com.superwall.sdk.models.internal.DeviceVendorId), (r1v27 com.superwall.sdk.models.internal.DeviceVendorId) binds: [B:67:0x026e, B:18:0x00ae] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r2v29 java.lang.Object) = (r2v28 java.lang.Object), (r2v1 java.lang.Object) binds: [B:67:0x026e, B:18:0x00ae] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r4v42 java.lang.String) = (r4v39 java.lang.String), (r4v47 java.lang.String) binds: [B:67:0x026e, B:18:0x00ae] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r7v18 java.lang.String) = (r7v15 java.lang.String), (r7v22 java.lang.String) binds: [B:67:0x026e, B:18:0x00ae] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r8v17 java.util.List<com.superwall.sdk.models.entitlements.Redeemable>) = 
      (r8v15 java.util.List<com.superwall.sdk.models.entitlements.Redeemable>)
      (r8v20 java.util.List<com.superwall.sdk.models.entitlements.Redeemable>)
     binds: [B:67:0x026e, B:18:0x00ae] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r9v3 com.superwall.sdk.network.Network) = (r9v2 com.superwall.sdk.network.Network), (r9v7 com.superwall.sdk.network.Network) binds: [B:67:0x026e, B:18:0x00ae] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r10v3 com.superwall.sdk.web.WebPaywallRedeemer$RedeemType) = 
      (r10v1 com.superwall.sdk.web.WebPaywallRedeemer$RedeemType)
      (r10v7 com.superwall.sdk.web.WebPaywallRedeemer$RedeemType)
     binds: [B:67:0x026e, B:18:0x00ae] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r11v1 com.superwall.sdk.web.WebPaywallRedeemer) = (r11v0 com.superwall.sdk.web.WebPaywallRedeemer), (r11v6 com.superwall.sdk.web.WebPaywallRedeemer) binds: [B:67:0x026e, B:18:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0448 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0223 A[PHI: r1 r2 r7
      0x0223: PHI (r1v5 com.superwall.sdk.web.WebPaywallRedeemer$RedeemType) = 
      (r1v0 com.superwall.sdk.web.WebPaywallRedeemer$RedeemType)
      (r1v1 com.superwall.sdk.web.WebPaywallRedeemer$RedeemType)
      (r1v1 com.superwall.sdk.web.WebPaywallRedeemer$RedeemType)
      (r1v1 com.superwall.sdk.web.WebPaywallRedeemer$RedeemType)
      (r1v8 com.superwall.sdk.web.WebPaywallRedeemer$RedeemType)
     binds: [B:61:0x0222, B:55:0x01f6, B:57:0x01fe, B:59:0x021e, B:22:0x00ea] A[DONT_GENERATE, DONT_INLINE]
      0x0223: PHI (r2v25 java.util.List<com.superwall.sdk.models.entitlements.Redeemable>) = 
      (r2v18 java.util.List<com.superwall.sdk.models.entitlements.Redeemable>)
      (r2v23 java.util.List<com.superwall.sdk.models.entitlements.Redeemable>)
      (r2v23 java.util.List<com.superwall.sdk.models.entitlements.Redeemable>)
      (r2v23 java.util.List<com.superwall.sdk.models.entitlements.Redeemable>)
      (r2v26 java.util.List<com.superwall.sdk.models.entitlements.Redeemable>)
     binds: [B:61:0x0222, B:55:0x01f6, B:57:0x01fe, B:59:0x021e, B:22:0x00ea] A[DONT_GENERATE, DONT_INLINE]
      0x0223: PHI (r7v11 com.superwall.sdk.web.WebPaywallRedeemer) = 
      (r7v2 com.superwall.sdk.web.WebPaywallRedeemer)
      (r7v8 com.superwall.sdk.web.WebPaywallRedeemer)
      (r7v8 com.superwall.sdk.web.WebPaywallRedeemer)
      (r7v8 com.superwall.sdk.web.WebPaywallRedeemer)
      (r7v13 com.superwall.sdk.web.WebPaywallRedeemer)
     binds: [B:61:0x0222, B:55:0x01f6, B:57:0x01fe, B:59:0x021e, B:22:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0364  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object redeem(RedeemType redeemType, Continuation<? super Unit> continuation) {
        C58991 c58991;
        String str;
        String str2;
        ArrayList arrayList;
        WebPaywallRedeemer webPaywallRedeemer;
        boolean z;
        Object objIsPaywallVisible;
        List<Redeemable> allCodes;
        InternalSuperwallEvent.Redemptions redemptions;
        RedeemType redeemType2;
        List<Redeemable> list;
        WebPaywallRedeemer webPaywallRedeemer2;
        Network network;
        String strMo13604getUserIdP5Wmf0A;
        String aliasId;
        DeviceVendorId deviceId;
        Map<String, Object> integrationProps;
        String str3;
        LinkedHashMap linkedHashMap;
        RedeemType.Code code;
        int i;
        Object objMo13674redeemTokenJf2YlNw;
        WebPaywallRedeemer webPaywallRedeemer3;
        RedeemType redeemType3;
        Either either;
        NetworkError networkError;
        WebRedemptionResponse webRedemptionResponse;
        boolean z2;
        String code2;
        int i2;
        List<RedemptionResult> listListOf;
        String code3;
        Iterator<T> it;
        Object next;
        Object objIsPaywallVisible2;
        CustomerInfo customerInfo;
        RedeemType redeemType4;
        WebPaywallRedeemer webPaywallRedeemer4;
        List<Entitlement> entitlements;
        Iterator<T> it2;
        Iterator<T> it3;
        Factory factory;
        CustomerInfo customerInfo2;
        Set setEmptySet;
        List<Entitlement> entitlements2;
        String localizedMessage;
        WebPaywallRedeemer webPaywallRedeemer5;
        RedeemType redeemType5 = redeemType;
        if (continuation instanceof C58991) {
            c58991 = (C58991) continuation;
            if ((c58991.label & Integer.MIN_VALUE) != 0) {
                c58991.label -= Integer.MIN_VALUE;
            } else {
                c58991 = new C58991(continuation);
            }
        }
        C58991 c589912 = c58991;
        Object objReceipts = c589912.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        str = "";
        boolean zContainsAll = false;
        switch (c589912.label) {
            case 0:
                ResultKt.throwOnFailure(objReceipts);
                Logger logger = Logger.INSTANCE;
                LogLevel logLevel = LogLevel.debug;
                LogScope logScope = LogScope.webEntitlements;
                if (redeemType5 instanceof RedeemType.Existing) {
                    str2 = "Existing";
                } else if (redeemType5 instanceof RedeemType.Code) {
                    str2 = "Code: " + ((RedeemType.Code) redeemType5).getCode();
                } else {
                    if (!(redeemType5 instanceof RedeemType.IntegrationAttributes)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str2 = "Integration attributes";
                }
                Logger.debug$default(logger, logLevel, logScope, "Starting redemption of type " + str2, null, null, 24, null);
                WebRedemptionResponse webRedemptionResponse2 = (WebRedemptionResponse) this.storage.read(LatestRedemptionResponse.INSTANCE);
                if (webRedemptionResponse2 == null || (allCodes = webRedemptionResponse2.getAllCodes()) == null || (arrayList = CollectionsKt.toMutableList((Collection) allCodes)) == null) {
                    arrayList = new ArrayList();
                }
                if (redeemType5 instanceof RedeemType.Code) {
                    this.factory.willRedeemLink();
                    if (arrayList.isEmpty()) {
                        z = true;
                    } else {
                        List<Redeemable> list2 = arrayList;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        Iterator it4 = list2.iterator();
                        while (it4.hasNext()) {
                            arrayList2.add(((Redeemable) it4.next()).getCode());
                        }
                        z = !arrayList2.contains(((RedeemType.Code) redeemType5).getCode());
                    }
                    arrayList.add(new Redeemable(((RedeemType.Code) redeemType5).getCode(), Boxing.boxBoolean(z)));
                    Factory factory2 = this.factory;
                    c589912.L$0 = this;
                    c589912.L$1 = redeemType5;
                    c589912.L$2 = arrayList;
                    c589912.label = 1;
                    objIsPaywallVisible = factory2.isPaywallVisible(c589912);
                    if (objIsPaywallVisible != coroutine_suspended) {
                        webPaywallRedeemer = this;
                        if (!((Boolean) objIsPaywallVisible).booleanValue() && !webPaywallRedeemer.factory.isPaymentSheetOpen()) {
                            InternalSuperwallEvent.Restore restore = new InternalSuperwallEvent.Restore(InternalSuperwallEvent.Restore.State.Start.INSTANCE, webPaywallRedeemer.factory.getPaywallInfo());
                            c589912.L$0 = webPaywallRedeemer;
                            c589912.L$1 = redeemType5;
                            c589912.L$2 = arrayList;
                            c589912.label = 2;
                            if (webPaywallRedeemer.track(restore, c589912) != coroutine_suspended) {
                            }
                        } else {
                            redemptions = new InternalSuperwallEvent.Redemptions(InternalSuperwallEvent.Redemptions.RedemptionState.Start.INSTANCE, redeemType5);
                            c589912.L$0 = webPaywallRedeemer;
                            c589912.L$1 = redeemType5;
                            c589912.L$2 = arrayList;
                            c589912.label = 3;
                            if (webPaywallRedeemer.track(redemptions, c589912) != coroutine_suspended) {
                                redeemType2 = redeemType5;
                                list = arrayList;
                                webPaywallRedeemer2 = webPaywallRedeemer;
                                network = webPaywallRedeemer2.network;
                                strMo13604getUserIdP5Wmf0A = webPaywallRedeemer2.factory.mo13604getUserIdP5Wmf0A();
                                aliasId = webPaywallRedeemer2.factory.getAliasId();
                                deviceId = webPaywallRedeemer2.factory.getDeviceId();
                                Factory factory3 = webPaywallRedeemer2.factory;
                                c589912.L$0 = webPaywallRedeemer2;
                                c589912.L$1 = redeemType2;
                                c589912.L$2 = network;
                                c589912.L$3 = list;
                                c589912.L$4 = strMo13604getUserIdP5Wmf0A;
                                c589912.L$5 = aliasId;
                                c589912.L$6 = deviceId;
                                c589912.label = 4;
                                objReceipts = factory3.receipts(c589912);
                                if (objReceipts != coroutine_suspended) {
                                    List<Redeemable> list3 = list;
                                    DeviceVendorId deviceVendorId = deviceId;
                                    String str4 = strMo13604getUserIdP5Wmf0A;
                                    String str5 = aliasId;
                                    SuperwallAPI superwallAPI = network;
                                    RedeemType redeemType6 = redeemType2;
                                    WebPaywallRedeemer webPaywallRedeemer6 = webPaywallRedeemer2;
                                    List<TransactionReceipt> list4 = (List) objReceipts;
                                    String externalAccountId = webPaywallRedeemer6.factory.getExternalAccountId();
                                    integrationProps = webPaywallRedeemer6.factory.getIntegrationProps();
                                    if (integrationProps.isEmpty()) {
                                        integrationProps = null;
                                    }
                                    if (integrationProps == null) {
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(integrationProps.size()));
                                        for (Iterator it5 = integrationProps.entrySet().iterator(); it5.hasNext(); it5 = it5) {
                                            Map.Entry entry = (Map.Entry) it5.next();
                                            linkedHashMap2.put(entry.getKey(), webPaywallRedeemer6.convertToJsonElement(entry.getValue()));
                                        }
                                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                                            if (((JsonElement) entry2.getValue()) != null) {
                                                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                                                str4 = str4;
                                            }
                                        }
                                        str3 = str4;
                                        LinkedHashMap linkedHashMap4 = linkedHashMap3;
                                        linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap4.size()));
                                        for (Map.Entry entry3 : linkedHashMap4.entrySet()) {
                                            Object key = entry3.getKey();
                                            JsonElement jsonElement = (JsonElement) entry3.getValue();
                                            Intrinsics.checkNotNull(jsonElement);
                                            linkedHashMap.put(key, jsonElement);
                                        }
                                    } else {
                                        str3 = str4;
                                        linkedHashMap = null;
                                    }
                                    c589912.L$0 = webPaywallRedeemer6;
                                    c589912.L$1 = redeemType6;
                                    c589912.L$2 = null;
                                    c589912.L$3 = null;
                                    c589912.L$4 = null;
                                    c589912.L$5 = null;
                                    c589912.L$6 = null;
                                    c589912.label = 5;
                                    LinkedHashMap linkedHashMap5 = linkedHashMap;
                                    code = null;
                                    i = 1;
                                    objMo13674redeemTokenJf2YlNw = superwallAPI.mo13674redeemTokenJf2YlNw(list3, str3, str5, deviceVendorId, list4, externalAccountId, linkedHashMap5, c589912);
                                    if (objMo13674redeemTokenJf2YlNw != coroutine_suspended) {
                                        webPaywallRedeemer3 = webPaywallRedeemer6;
                                        objReceipts = objMo13674redeemTokenJf2YlNw;
                                        redeemType3 = redeemType6;
                                        either = (Either) objReceipts;
                                        if (!(either instanceof Either.Success)) {
                                            webRedemptionResponse = (WebRedemptionResponse) ((Either.Success) either).getValue();
                                            webPaywallRedeemer3.storage.write(LatestRedemptionResponse.INSTANCE, webRedemptionResponse);
                                            InternalSuperwallEvent.Redemptions redemptions2 = new InternalSuperwallEvent.Redemptions(InternalSuperwallEvent.Redemptions.RedemptionState.Complete.INSTANCE, redeemType3);
                                            c589912.L$0 = webPaywallRedeemer3;
                                            c589912.L$1 = redeemType3;
                                            c589912.L$2 = webRedemptionResponse;
                                            c589912.label = 6;
                                            if (webPaywallRedeemer3.track(redemptions2, c589912) != coroutine_suspended) {
                                                z2 = redeemType3 instanceof RedeemType.Code;
                                                if (!z2) {
                                                    Logger logger2 = Logger.INSTANCE;
                                                    LogLevel logLevel2 = LogLevel.debug;
                                                    LogScope logScope2 = LogScope.webEntitlements;
                                                    RedeemType.Code code4 = z2 ? (RedeemType.Code) redeemType3 : code;
                                                    if (code4 == null || (code2 = code4.getCode()) == null) {
                                                        code2 = "";
                                                    }
                                                    Logger.debug$default(logger2, logLevel2, logScope2, "Entitlement redemption done", MapsKt.mapOf(TuplesKt.to("code", code2)), null, 16, null);
                                                    List<RedemptionResult> codes = webRedemptionResponse.getCodes();
                                                    if (!(codes instanceof Collection) || !codes.isEmpty()) {
                                                        Iterator<T> it6 = codes.iterator();
                                                        while (it6.hasNext()) {
                                                            if (Intrinsics.areEqual(((RedemptionResult) it6.next()).getCode(), ((RedeemType.Code) redeemType3).getCode())) {
                                                                i2 = i;
                                                                if (i2 != 0) {
                                                                    listListOf = webRedemptionResponse.getCodes();
                                                                } else {
                                                                    RedeemType.Code code5 = z2 ? (RedeemType.Code) redeemType3 : code;
                                                                    if (code5 != null && (code3 = code5.getCode()) != null) {
                                                                        str = code3;
                                                                    }
                                                                    listListOf = CollectionsKt.listOf(new RedemptionResult.Error(str, new ErrorInfo("Redemption failed, code not returned")));
                                                                }
                                                                it = listListOf.iterator();
                                                                while (true) {
                                                                    if (it.hasNext()) {
                                                                        next = it.next();
                                                                        if (Intrinsics.areEqual(((RedemptionResult) next).getCode(), ((RedeemType.Code) redeemType3).getCode())) {
                                                                        }
                                                                    } else {
                                                                        next = code;
                                                                    }
                                                                }
                                                                if (((RedemptionResult) next) != null) {
                                                                    Factory factory4 = webPaywallRedeemer3.factory;
                                                                    c589912.L$0 = webPaywallRedeemer3;
                                                                    c589912.L$1 = redeemType3;
                                                                    c589912.L$2 = webRedemptionResponse;
                                                                    c589912.label = 7;
                                                                    objIsPaywallVisible2 = factory4.isPaywallVisible(c589912);
                                                                    if (objIsPaywallVisible2 != coroutine_suspended) {
                                                                        if (((Boolean) objIsPaywallVisible2).booleanValue() && !webPaywallRedeemer3.factory.isPaymentSheetOpen()) {
                                                                            customerInfo = webRedemptionResponse.getCustomerInfo();
                                                                            if (customerInfo != null && (entitlements = customerInfo.getEntitlements()) != null) {
                                                                                List<Entitlement> list5 = entitlements;
                                                                                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                                                                                it2 = list5.iterator();
                                                                                while (it2.hasNext()) {
                                                                                    arrayList3.add(((Entitlement) it2.next()).getId());
                                                                                }
                                                                                ArrayList arrayList4 = arrayList3;
                                                                                Set<Entitlement> setCurrentPaywallEntitlements = webPaywallRedeemer3.factory.currentPaywallEntitlements();
                                                                                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(setCurrentPaywallEntitlements, 10));
                                                                                it3 = setCurrentPaywallEntitlements.iterator();
                                                                                while (it3.hasNext()) {
                                                                                    arrayList5.add(((Entitlement) it3.next()).getId());
                                                                                }
                                                                                zContainsAll = arrayList4.containsAll(arrayList5);
                                                                            }
                                                                            if (!zContainsAll) {
                                                                                Factory factory5 = webPaywallRedeemer3.factory;
                                                                                c589912.L$0 = webPaywallRedeemer3;
                                                                                c589912.L$1 = redeemType3;
                                                                                c589912.L$2 = webRedemptionResponse;
                                                                                c589912.label = 8;
                                                                                if (factory5.triggerRestoreInPaywall(c589912) != coroutine_suspended) {
                                                                                    redeemType4 = redeemType3;
                                                                                    webPaywallRedeemer4 = webPaywallRedeemer3;
                                                                                    webPaywallRedeemer3 = webPaywallRedeemer4;
                                                                                    redeemType3 = redeemType4;
                                                                                }
                                                                            } else {
                                                                                webPaywallRedeemer3.factory.trackRestorationFailed("Failed to restore subscriptions from the web");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        i2 = 0;
                                                        if (i2 != 0) {
                                                        }
                                                        it = listListOf.iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                            }
                                                        }
                                                        if (((RedemptionResult) next) != null) {
                                                        }
                                                    } else {
                                                        i2 = 0;
                                                        if (i2 != 0) {
                                                        }
                                                        it = listListOf.iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                            }
                                                        }
                                                        if (((RedemptionResult) next) != null) {
                                                        }
                                                    }
                                                } else if (!Intrinsics.areEqual(redeemType3, RedeemType.Existing.INSTANCE) && !Intrinsics.areEqual(redeemType3, RedeemType.IntegrationAttributes.INSTANCE)) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                factory = webPaywallRedeemer3.factory;
                                                customerInfo2 = webRedemptionResponse.getCustomerInfo();
                                                if (customerInfo2 != null || (entitlements2 = customerInfo2.getEntitlements()) == null) {
                                                    setEmptySet = SetsKt.emptySet();
                                                    factory.internallySetSubscriptionStatus(new SubscriptionStatus.Active(SetsKt.plus(setEmptySet, (Iterable) webPaywallRedeemer3.factory.getActiveDeviceEntitlements())));
                                                    if (redeemType3 instanceof RedeemType.Code) {
                                                        webPaywallRedeemer3.factory.closePaywallIfExists();
                                                        for (RedemptionResult redemptionResult : webRedemptionResponse.getCodes()) {
                                                            if (Intrinsics.areEqual(redemptionResult.getCode(), ((RedeemType.Code) redeemType3).getCode())) {
                                                                webPaywallRedeemer3.factory.didRedeemLink(redemptionResult);
                                                            }
                                                        }
                                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                                    }
                                                } else {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    for (Object obj : entitlements2) {
                                                        if (((Entitlement) obj).isActive()) {
                                                            arrayList6.add(obj);
                                                        }
                                                    }
                                                    setEmptySet = CollectionsKt.toSet(arrayList6);
                                                    if (setEmptySet == null) {
                                                    }
                                                    factory.internallySetSubscriptionStatus(new SubscriptionStatus.Active(SetsKt.plus(setEmptySet, (Iterable) webPaywallRedeemer3.factory.getActiveDeviceEntitlements())));
                                                    if (redeemType3 instanceof RedeemType.Code) {
                                                    }
                                                }
                                            }
                                        } else if (either instanceof Either.Failure) {
                                            networkError = (NetworkError) ((Either.Failure) either).getError();
                                            InternalSuperwallEvent.Redemptions redemptions3 = new InternalSuperwallEvent.Redemptions(InternalSuperwallEvent.Redemptions.RedemptionState.Fail.INSTANCE, redeemType3);
                                            c589912.L$0 = webPaywallRedeemer3;
                                            c589912.L$1 = redeemType3;
                                            c589912.L$2 = networkError;
                                            c589912.label = 9;
                                            if (webPaywallRedeemer3.track(redemptions3, c589912) != coroutine_suspended) {
                                                if (redeemType3 instanceof RedeemType.Code) {
                                                    localizedMessage = networkError.getLocalizedMessage();
                                                    if (localizedMessage == null && (localizedMessage = networkError.getMessage()) == null) {
                                                        localizedMessage = "Redemption failed, error unknown";
                                                    }
                                                    RedeemType.Code code6 = (RedeemType.Code) redeemType3;
                                                    Logger.INSTANCE.debug(LogLevel.error, LogScope.webEntitlements, "Failed to redeem purchase token", MapsKt.mapOf(TuplesKt.to("code", code6.getCode())), networkError);
                                                    Factory factory6 = webPaywallRedeemer3.factory;
                                                    String code7 = code6.getCode();
                                                    factory6.didRedeemLink(new RedemptionResult.Error(code7 != null ? code7 : "", new ErrorInfo(localizedMessage)));
                                                    Factory factory7 = webPaywallRedeemer3.factory;
                                                    c589912.L$0 = webPaywallRedeemer3;
                                                    c589912.L$1 = localizedMessage;
                                                    c589912.L$2 = code;
                                                    c589912.label = 10;
                                                    objReceipts = factory7.isPaywallVisible(c589912);
                                                    if (objReceipts != coroutine_suspended) {
                                                        webPaywallRedeemer5 = webPaywallRedeemer3;
                                                        if (((Boolean) objReceipts).booleanValue() && !webPaywallRedeemer5.factory.isPaymentSheetOpen()) {
                                                            webPaywallRedeemer5.factory.trackRestorationFailed(localizedMessage);
                                                        }
                                                        webPaywallRedeemer3 = webPaywallRedeemer5;
                                                    }
                                                }
                                            }
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                }
                            }
                        }
                        startPolling$default(webPaywallRedeemer3, 0L, i, code);
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                }
                webPaywallRedeemer = this;
                redemptions = new InternalSuperwallEvent.Redemptions(InternalSuperwallEvent.Redemptions.RedemptionState.Start.INSTANCE, redeemType5);
                c589912.L$0 = webPaywallRedeemer;
                c589912.L$1 = redeemType5;
                c589912.L$2 = arrayList;
                c589912.label = 3;
                if (webPaywallRedeemer.track(redemptions, c589912) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 1:
                List<Redeemable> list6 = (List) c589912.L$2;
                RedeemType redeemType7 = (RedeemType) c589912.L$1;
                webPaywallRedeemer = (WebPaywallRedeemer) c589912.L$0;
                ResultKt.throwOnFailure(objReceipts);
                arrayList = list6;
                redeemType5 = redeemType7;
                objIsPaywallVisible = objReceipts;
                if (!((Boolean) objIsPaywallVisible).booleanValue()) {
                    redemptions = new InternalSuperwallEvent.Redemptions(InternalSuperwallEvent.Redemptions.RedemptionState.Start.INSTANCE, redeemType5);
                    c589912.L$0 = webPaywallRedeemer;
                    c589912.L$1 = redeemType5;
                    c589912.L$2 = arrayList;
                    c589912.label = 3;
                    if (webPaywallRedeemer.track(redemptions, c589912) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                startPolling$default(webPaywallRedeemer3, 0L, i, code);
                return Unit.INSTANCE;
            case 2:
                List<Redeemable> list7 = (List) c589912.L$2;
                RedeemType redeemType8 = (RedeemType) c589912.L$1;
                webPaywallRedeemer = (WebPaywallRedeemer) c589912.L$0;
                ResultKt.throwOnFailure(objReceipts);
                arrayList = list7;
                redeemType5 = redeemType8;
                redemptions = new InternalSuperwallEvent.Redemptions(InternalSuperwallEvent.Redemptions.RedemptionState.Start.INSTANCE, redeemType5);
                c589912.L$0 = webPaywallRedeemer;
                c589912.L$1 = redeemType5;
                c589912.L$2 = arrayList;
                c589912.label = 3;
                if (webPaywallRedeemer.track(redemptions, c589912) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 3:
                List<Redeemable> list8 = (List) c589912.L$2;
                RedeemType redeemType9 = (RedeemType) c589912.L$1;
                webPaywallRedeemer = (WebPaywallRedeemer) c589912.L$0;
                ResultKt.throwOnFailure(objReceipts);
                list = list8;
                redeemType2 = redeemType9;
                webPaywallRedeemer2 = webPaywallRedeemer;
                network = webPaywallRedeemer2.network;
                strMo13604getUserIdP5Wmf0A = webPaywallRedeemer2.factory.mo13604getUserIdP5Wmf0A();
                aliasId = webPaywallRedeemer2.factory.getAliasId();
                deviceId = webPaywallRedeemer2.factory.getDeviceId();
                Factory factory32 = webPaywallRedeemer2.factory;
                c589912.L$0 = webPaywallRedeemer2;
                c589912.L$1 = redeemType2;
                c589912.L$2 = network;
                c589912.L$3 = list;
                c589912.L$4 = strMo13604getUserIdP5Wmf0A;
                c589912.L$5 = aliasId;
                c589912.L$6 = deviceId;
                c589912.label = 4;
                objReceipts = factory32.receipts(c589912);
                if (objReceipts != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 4:
                deviceId = (DeviceVendorId) c589912.L$6;
                aliasId = (String) c589912.L$5;
                strMo13604getUserIdP5Wmf0A = (String) c589912.L$4;
                list = (List) c589912.L$3;
                network = (Network) c589912.L$2;
                redeemType2 = (RedeemType) c589912.L$1;
                webPaywallRedeemer2 = (WebPaywallRedeemer) c589912.L$0;
                ResultKt.throwOnFailure(objReceipts);
                List<Redeemable> list32 = list;
                DeviceVendorId deviceVendorId2 = deviceId;
                String str42 = strMo13604getUserIdP5Wmf0A;
                String str52 = aliasId;
                SuperwallAPI superwallAPI2 = network;
                RedeemType redeemType62 = redeemType2;
                WebPaywallRedeemer webPaywallRedeemer62 = webPaywallRedeemer2;
                List<TransactionReceipt> list42 = (List) objReceipts;
                String externalAccountId2 = webPaywallRedeemer62.factory.getExternalAccountId();
                integrationProps = webPaywallRedeemer62.factory.getIntegrationProps();
                if (integrationProps.isEmpty()) {
                }
                if (integrationProps == null) {
                }
                c589912.L$0 = webPaywallRedeemer62;
                c589912.L$1 = redeemType62;
                c589912.L$2 = null;
                c589912.L$3 = null;
                c589912.L$4 = null;
                c589912.L$5 = null;
                c589912.L$6 = null;
                c589912.label = 5;
                LinkedHashMap linkedHashMap52 = linkedHashMap;
                code = null;
                i = 1;
                objMo13674redeemTokenJf2YlNw = superwallAPI2.mo13674redeemTokenJf2YlNw(list32, str3, str52, deviceVendorId2, list42, externalAccountId2, linkedHashMap52, c589912);
                if (objMo13674redeemTokenJf2YlNw != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 5:
                RedeemType redeemType10 = (RedeemType) c589912.L$1;
                WebPaywallRedeemer webPaywallRedeemer7 = (WebPaywallRedeemer) c589912.L$0;
                ResultKt.throwOnFailure(objReceipts);
                webPaywallRedeemer3 = webPaywallRedeemer7;
                i = 1;
                redeemType3 = redeemType10;
                code = null;
                either = (Either) objReceipts;
                if (!(either instanceof Either.Success)) {
                }
                return coroutine_suspended;
            case 6:
                WebRedemptionResponse webRedemptionResponse3 = (WebRedemptionResponse) c589912.L$2;
                redeemType3 = (RedeemType) c589912.L$1;
                webPaywallRedeemer3 = (WebPaywallRedeemer) c589912.L$0;
                ResultKt.throwOnFailure(objReceipts);
                webRedemptionResponse = webRedemptionResponse3;
                i = 1;
                code = null;
                z2 = redeemType3 instanceof RedeemType.Code;
                if (!z2) {
                }
                factory = webPaywallRedeemer3.factory;
                customerInfo2 = webRedemptionResponse.getCustomerInfo();
                if (customerInfo2 != null) {
                    setEmptySet = SetsKt.emptySet();
                    factory.internallySetSubscriptionStatus(new SubscriptionStatus.Active(SetsKt.plus(setEmptySet, (Iterable) webPaywallRedeemer3.factory.getActiveDeviceEntitlements())));
                    if (redeemType3 instanceof RedeemType.Code) {
                    }
                }
                startPolling$default(webPaywallRedeemer3, 0L, i, code);
                return Unit.INSTANCE;
            case 7:
                WebRedemptionResponse webRedemptionResponse4 = (WebRedemptionResponse) c589912.L$2;
                redeemType3 = (RedeemType) c589912.L$1;
                webPaywallRedeemer3 = (WebPaywallRedeemer) c589912.L$0;
                ResultKt.throwOnFailure(objReceipts);
                i = 1;
                objIsPaywallVisible2 = objReceipts;
                webRedemptionResponse = webRedemptionResponse4;
                code = null;
                if (((Boolean) objIsPaywallVisible2).booleanValue()) {
                    customerInfo = webRedemptionResponse.getCustomerInfo();
                    if (customerInfo != null) {
                        List<Entitlement> list52 = entitlements;
                        ArrayList arrayList32 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list52, 10));
                        it2 = list52.iterator();
                        while (it2.hasNext()) {
                        }
                        ArrayList arrayList42 = arrayList32;
                        Set<Entitlement> setCurrentPaywallEntitlements2 = webPaywallRedeemer3.factory.currentPaywallEntitlements();
                        ArrayList arrayList52 = new ArrayList(CollectionsKt.collectionSizeOrDefault(setCurrentPaywallEntitlements2, 10));
                        it3 = setCurrentPaywallEntitlements2.iterator();
                        while (it3.hasNext()) {
                        }
                        zContainsAll = arrayList42.containsAll(arrayList52);
                    }
                    if (!zContainsAll) {
                    }
                }
                factory = webPaywallRedeemer3.factory;
                customerInfo2 = webRedemptionResponse.getCustomerInfo();
                if (customerInfo2 != null) {
                }
                startPolling$default(webPaywallRedeemer3, 0L, i, code);
                return Unit.INSTANCE;
            case 8:
                WebRedemptionResponse webRedemptionResponse5 = (WebRedemptionResponse) c589912.L$2;
                redeemType4 = (RedeemType) c589912.L$1;
                webPaywallRedeemer4 = (WebPaywallRedeemer) c589912.L$0;
                ResultKt.throwOnFailure(objReceipts);
                webRedemptionResponse = webRedemptionResponse5;
                i = 1;
                code = null;
                webPaywallRedeemer3 = webPaywallRedeemer4;
                redeemType3 = redeemType4;
                factory = webPaywallRedeemer3.factory;
                customerInfo2 = webRedemptionResponse.getCustomerInfo();
                if (customerInfo2 != null) {
                }
                startPolling$default(webPaywallRedeemer3, 0L, i, code);
                return Unit.INSTANCE;
            case 9:
                NetworkError networkError2 = (NetworkError) c589912.L$2;
                redeemType3 = (RedeemType) c589912.L$1;
                webPaywallRedeemer3 = (WebPaywallRedeemer) c589912.L$0;
                ResultKt.throwOnFailure(objReceipts);
                networkError = networkError2;
                i = 1;
                code = null;
                if (redeemType3 instanceof RedeemType.Code) {
                }
                startPolling$default(webPaywallRedeemer3, 0L, i, code);
                return Unit.INSTANCE;
            case 10:
                String str6 = (String) c589912.L$1;
                webPaywallRedeemer5 = (WebPaywallRedeemer) c589912.L$0;
                ResultKt.throwOnFailure(objReceipts);
                i = 1;
                localizedMessage = str6;
                code = null;
                if (((Boolean) objReceipts).booleanValue()) {
                    webPaywallRedeemer5.factory.trackRestorationFailed(localizedMessage);
                }
                webPaywallRedeemer3 = webPaywallRedeemer5;
                startPolling$default(webPaywallRedeemer3, 0L, i, code);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /* JADX INFO: renamed from: checkForWebEntitlements-AKGx8qU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m13795checkForWebEntitlementsAKGx8qU(String str, DeviceVendorId deviceVendorId, Continuation<? super Either<? extends Set<Entitlement>, Throwable>> continuation) {
        WebPaywallRedeemer$checkForWebEntitlements$1 webPaywallRedeemer$checkForWebEntitlements$1;
        WebPaywallRedeemer webPaywallRedeemer;
        Either either;
        CustomerInfo customerInfo;
        String str2 = str;
        if (continuation instanceof WebPaywallRedeemer$checkForWebEntitlements$1) {
            webPaywallRedeemer$checkForWebEntitlements$1 = (WebPaywallRedeemer$checkForWebEntitlements$1) continuation;
            if ((webPaywallRedeemer$checkForWebEntitlements$1.label & Integer.MIN_VALUE) != 0) {
                webPaywallRedeemer$checkForWebEntitlements$1.label -= Integer.MIN_VALUE;
            } else {
                webPaywallRedeemer$checkForWebEntitlements$1 = new WebPaywallRedeemer$checkForWebEntitlements$1(this, continuation);
            }
        }
        Object objMo13675webEntitlementsByUserId5PBZuVg = webPaywallRedeemer$checkForWebEntitlements$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = webPaywallRedeemer$checkForWebEntitlements$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objMo13675webEntitlementsByUserId5PBZuVg);
                if (str2 == null) {
                    Network network = this.network;
                    webPaywallRedeemer$checkForWebEntitlements$1.L$0 = this;
                    webPaywallRedeemer$checkForWebEntitlements$1.L$1 = str2;
                    webPaywallRedeemer$checkForWebEntitlements$1.label = 1;
                    objMo13675webEntitlementsByUserId5PBZuVg = network.webEntitlementsByDeviceID(deviceVendorId, webPaywallRedeemer$checkForWebEntitlements$1);
                    if (objMo13675webEntitlementsByUserId5PBZuVg != coroutine_suspended) {
                        webPaywallRedeemer = this;
                        either = (Either) objMo13675webEntitlementsByUserId5PBZuVg;
                    }
                } else {
                    Network network2 = this.network;
                    webPaywallRedeemer$checkForWebEntitlements$1.L$0 = this;
                    webPaywallRedeemer$checkForWebEntitlements$1.L$1 = str2;
                    webPaywallRedeemer$checkForWebEntitlements$1.label = 2;
                    objMo13675webEntitlementsByUserId5PBZuVg = network2.mo13675webEntitlementsByUserId5PBZuVg(str2, deviceVendorId, webPaywallRedeemer$checkForWebEntitlements$1);
                    if (objMo13675webEntitlementsByUserId5PBZuVg != coroutine_suspended) {
                        webPaywallRedeemer = this;
                        either = (Either) objMo13675webEntitlementsByUserId5PBZuVg;
                    }
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                str2 = (String) webPaywallRedeemer$checkForWebEntitlements$1.L$1;
                webPaywallRedeemer = (WebPaywallRedeemer) webPaywallRedeemer$checkForWebEntitlements$1.L$0;
                ResultKt.throwOnFailure(objMo13675webEntitlementsByUserId5PBZuVg);
                either = (Either) objMo13675webEntitlementsByUserId5PBZuVg;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) webPaywallRedeemer$checkForWebEntitlements$1.L$1;
                webPaywallRedeemer = (WebPaywallRedeemer) webPaywallRedeemer$checkForWebEntitlements$1.L$0;
                ResultKt.throwOnFailure(objMo13675webEntitlementsByUserId5PBZuVg);
                either = (Either) objMo13675webEntitlementsByUserId5PBZuVg;
            }
            WebEntitlements webEntitlements = (WebEntitlements) either.getSuccess();
            if (webEntitlements == null || (customerInfo = webEntitlements.getCustomerInfo()) == null) {
                Logger.debug$default(Logger.INSTANCE, LogLevel.debug, LogScope.customerInfo, "Backend didn't return customerInfo, constructing from entitlements", null, null, 24, null);
                List listEmptyList = CollectionsKt.emptyList();
                List listEmptyList2 = CollectionsKt.emptyList();
                if (str2 == null) {
                    str2 = "";
                }
                customerInfo = new CustomerInfo(listEmptyList, listEmptyList2, str2, CollectionsKt.emptyList(), false);
            }
            Logger.debug$default(Logger.INSTANCE, LogLevel.debug, LogScope.customerInfo, "Fetched web CustomerInfo: " + customerInfo.getSubscriptions().size() + " subs, " + customerInfo.getNonSubscriptions().size() + " non-subs", null, null, 24, null);
            webPaywallRedeemer.storage.write(LatestWebCustomerInfo.INSTANCE, customerInfo);
            webPaywallRedeemer.storage.write(LastWebEntitlementsFetchDate.INSTANCE, Boxing.boxLong(System.currentTimeMillis()));
            return new Either.Success(CollectionsKt.toSet(customerInfo.getEntitlements()));
        } catch (Throwable th) {
            if (ErrorTrackingKt.shouldLog(th) && Superwall.INSTANCE.getInitialized()) {
                ErrorTrackingKt.trackError(Superwall.INSTANCE.getInstance(), th);
            }
            return new Either.Failure(th);
        }
    }

    public final void clear(RedemptionOwnershipType ownership) {
        ArrayList arrayList;
        WebRedemptionResponse webRedemptionResponseCopy$default;
        List<RedemptionResult> codes;
        boolean z;
        Intrinsics.checkNotNullParameter(ownership, "ownership");
        WebRedemptionResponse webRedemptionResponse = (WebRedemptionResponse) this.storage.read(LatestRedemptionResponse.INSTANCE);
        if (webRedemptionResponse == null || (codes = webRedemptionResponse.getCodes()) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : codes) {
                if (obj instanceof RedemptionResult.Success) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                RedemptionResult.Success success = (RedemptionResult.Success) obj2;
                int i = WhenMappings.$EnumSwitchMapping$0[ownership.ordinal()];
                if (i == 1) {
                    z = success.getRedemptionInfo().getOwnership() instanceof RedemptionOwnership.AppUser;
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    z = success.getRedemptionInfo().getOwnership() instanceof RedemptionOwnership.Device;
                }
                if (z) {
                    arrayList3.add(obj2);
                }
            }
            arrayList = arrayList3;
        }
        if (webRedemptionResponse != null) {
            List<RedemptionResult> codes2 = webRedemptionResponse.getCodes();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : codes2) {
                if (!CollectionsKt.contains(arrayList == null ? CollectionsKt.emptyList() : arrayList, (RedemptionResult) obj3)) {
                    arrayList4.add(obj3);
                }
            }
            webRedemptionResponseCopy$default = WebRedemptionResponse.copy$default(webRedemptionResponse, arrayList4, null, null, 6, null);
        } else {
            webRedemptionResponseCopy$default = null;
        }
        if (webRedemptionResponseCopy$default != null) {
            this.storage.write(LatestRedemptionResponse.INSTANCE, webRedemptionResponseCopy$default);
        }
        this.factory.internallySetSubscriptionStatus(new SubscriptionStatus.Active(this.factory.getActiveDeviceEntitlements()));
        Job job = this.redemptionJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.redemptionJob = BuildersKt__Builders_commonKt.launch$default(this.ioScope, null, null, new C58981(null), 3, null);
    }

    /* JADX INFO: renamed from: com.superwall.sdk.web.WebPaywallRedeemer$clear$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebPaywallRedeemer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.web.WebPaywallRedeemer$clear$1", f = "WebPaywallRedeemer.kt", i = {}, l = {TTAdConstant.VIDEO_INFO_CODE}, m = "invokeSuspend", n = {}, s = {})
    static final class C58981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C58981(Continuation<? super C58981> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebPaywallRedeemer.this.new C58981(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C58981) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (WebPaywallRedeemer.this.redeem(RedeemType.Existing.INSTANCE, this) == coroutine_suspended) {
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

    static /* synthetic */ void startPolling$default(WebPaywallRedeemer webPaywallRedeemer, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = webPaywallRedeemer.factory.maxAge();
        }
        webPaywallRedeemer.startPolling(j);
    }

    private final void startPolling(long maxAge) {
        Job job = this.pollingJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.pollingJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.plus(this.ioScope, Dispatchers.getIO()), null, null, new C59001(maxAge, null), 3, null);
    }

    /* JADX INFO: renamed from: com.superwall.sdk.web.WebPaywallRedeemer$startPolling$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebPaywallRedeemer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.web.WebPaywallRedeemer$startPolling$1", f = "WebPaywallRedeemer.kt", i = {}, l = {TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE, 475}, m = "invokeSuspend", n = {}, s = {})
    static final class C59001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $maxAge;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C59001(long j, Continuation<? super C59001> continuation) {
            super(2, continuation);
            this.$maxAge = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebPaywallRedeemer.this.new C59001(this.$maxAge, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C59001) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0043 A[PHI: r2
          0x0043: PHI (r2v3 java.lang.Object) = (r2v2 java.lang.Object), (r2v17 java.lang.Object) binds: [B:12:0x003f, B:9:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x01b7  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x01d2 -> B:11:0x0022). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM13795checkForWebEntitlementsAKGx8qU;
            Set setEmptySet;
            CustomerInfo customerInfoCopy$default;
            CustomerInfo customerInfo;
            List<Entitlement> entitlements;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objM13795checkForWebEntitlementsAKGx8qU = obj;
                    Either either = (Either) objM13795checkForWebEntitlementsAKGx8qU;
                    WebPaywallRedeemer webPaywallRedeemer = WebPaywallRedeemer.this;
                    if (either instanceof Either.Success) {
                        Set set = (Set) ((Either.Success) either).getValue();
                        Logger logger = Logger.INSTANCE;
                        LogLevel logLevel = LogLevel.debug;
                        LogScope logScope = LogScope.webEntitlements;
                        Set set2 = set;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
                        Iterator it = set2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((Entitlement) it.next()).getId());
                        }
                        Logger.debug$default(logger, logLevel, logScope, "Discovered web entitlements", MapsKt.mapOf(TuplesKt.to(CustomerInfoResponseJsonKeys.ENTITLEMENTS, CollectionsKt.joinToString$default(arrayList, f.f4369a, null, null, 0, null, null, 62, null))), null, 16, null);
                        WebRedemptionResponse webRedemptionResponse = (WebRedemptionResponse) webPaywallRedeemer.storage.read(LatestRedemptionResponse.INSTANCE);
                        if (webRedemptionResponse == null || (customerInfo = webRedemptionResponse.getCustomerInfo()) == null || (entitlements = customerInfo.getEntitlements()) == null || (setEmptySet = CollectionsKt.toSet(entitlements)) == null) {
                            setEmptySet = SetsKt.emptySet();
                        }
                        if (webRedemptionResponse != null) {
                            CustomerInfo customerInfo2 = webRedemptionResponse.getCustomerInfo();
                            webPaywallRedeemer.storage.write(LatestRedemptionResponse.INSTANCE, WebRedemptionResponse.copy$default(webRedemptionResponse, null, (customerInfo2 == null || (customerInfoCopy$default = CustomerInfo.copy$default(customerInfo2, null, null, null, CollectionsKt.toList(set2), false, 23, null)) == null) ? new CustomerInfo(CollectionsKt.emptyList(), CollectionsKt.emptyList(), "", CollectionsKt.toList(set2), false) : customerInfoCopy$default, null, 5, null));
                        }
                        webPaywallRedeemer.getCustomerInfoManager().updateMergedCustomerInfo();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : setEmptySet) {
                            if (((Entitlement) obj2).isActive()) {
                                arrayList2.add(obj2);
                            }
                        }
                        ArrayList arrayList3 = arrayList2;
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj3 : set2) {
                            if (((Entitlement) obj3).isActive()) {
                                arrayList4.add(obj3);
                            }
                        }
                        if (!Intrinsics.areEqual(arrayList3, arrayList4)) {
                            Factory factory = webPaywallRedeemer.factory;
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj4 : set2) {
                                if (((Entitlement) obj4).isActive()) {
                                    arrayList5.add(obj4);
                                }
                            }
                            factory.internallySetSubscriptionStatus(new SubscriptionStatus.Active(SetsKt.plus(CollectionsKt.toSet(arrayList5), (Iterable) webPaywallRedeemer.factory.getActiveDeviceEntitlements())));
                        }
                    } else {
                        if (!(either instanceof Either.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ((Either.Failure) either).getError().printStackTrace();
                    }
                    this.label = 2;
                    if (DelayKt.delay(this.$maxAge, this) != coroutine_suspended) {
                        WebPaywallRedeemer webPaywallRedeemer2 = WebPaywallRedeemer.this;
                        this.label = 1;
                        objM13795checkForWebEntitlementsAKGx8qU = webPaywallRedeemer2.m13795checkForWebEntitlementsAKGx8qU(webPaywallRedeemer2.factory.mo13604getUserIdP5Wmf0A(), WebPaywallRedeemer.this.factory.getDeviceId(), this);
                        if (objM13795checkForWebEntitlementsAKGx8qU != coroutine_suspended) {
                            Either either2 = (Either) objM13795checkForWebEntitlementsAKGx8qU;
                            WebPaywallRedeemer webPaywallRedeemer3 = WebPaywallRedeemer.this;
                            if (either2 instanceof Either.Success) {
                            }
                            this.label = 2;
                            if (DelayKt.delay(this.$maxAge, this) != coroutine_suspended) {
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            ResultKt.throwOnFailure(obj);
            WebPaywallRedeemer webPaywallRedeemer22 = WebPaywallRedeemer.this;
            this.label = 1;
            objM13795checkForWebEntitlementsAKGx8qU = webPaywallRedeemer22.m13795checkForWebEntitlementsAKGx8qU(webPaywallRedeemer22.factory.mo13604getUserIdP5Wmf0A(), WebPaywallRedeemer.this.factory.getDeviceId(), this);
            if (objM13795checkForWebEntitlementsAKGx8qU != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
    }
}
