package com.superwall.sdk.network;

import com.amazon.a.a.o.b;
import com.superwall.sdk.analytics.internal.trackable.InternalSuperwallEvent;
import com.superwall.sdk.dependencies.ApiFactory;
import com.superwall.sdk.identity.Keys;
import com.superwall.sdk.logger.LogLevel;
import com.superwall.sdk.logger.LogScope;
import com.superwall.sdk.logger.Logger;
import com.superwall.sdk.misc.Either;
import com.superwall.sdk.misc.EitherKt;
import com.superwall.sdk.models.assignment.Assignment;
import com.superwall.sdk.models.assignment.AssignmentPostback;
import com.superwall.sdk.models.assignment.ConfirmedAssignmentResponse;
import com.superwall.sdk.models.config.Config;
import com.superwall.sdk.models.enrichment.Enrichment;
import com.superwall.sdk.models.enrichment.EnrichmentRequest;
import com.superwall.sdk.models.entitlements.Redeemable;
import com.superwall.sdk.models.entitlements.TransactionReceipt;
import com.superwall.sdk.models.entitlements.WebEntitlements;
import com.superwall.sdk.models.events.EventData;
import com.superwall.sdk.models.events.EventsRequest;
import com.superwall.sdk.models.events.EventsResponse;
import com.superwall.sdk.models.internal.DeviceVendorId;
import com.superwall.sdk.models.internal.WebRedemptionResponse;
import com.superwall.sdk.models.paywall.Paywall;
import com.superwall.sdk.models.paywall.Paywalls;
import com.superwall.sdk.store.testmode.models.SuperwallProductsResponse;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.serialization.json.JsonElement;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: Network.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J8\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00110\u000f2\u001c\u0010\u0017\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018H\u0096@¢\u0006\u0002\u0010\u001bJ\"\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ.\u0010 \u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00110\u000f2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096@¢\u0006\u0002\u0010&J(\u0010'\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0(\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010)\u001a\u00020*H\u0096@¢\u0006\u0002\u0010+J4\u0010,\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0096@¢\u0006\u0004\b4\u00105J \u00106\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002070(\u0012\u0004\u0012\u00020\u00110\u000fH\u0096@¢\u0006\u0002\u00108Jr\u00109\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020<0(2\b\u0010=\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010#2\u0006\u0010@\u001a\u00020A2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020C0(2\u0006\u0010D\u001a\u00020#2\u0014\u0010E\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020G\u0018\u00010FH\u0096@¢\u0006\u0004\bH\u0010IJ,\u0010J\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010=\u001a\u00020>2\u0006\u0010L\u001a\u00020AH\u0096@¢\u0006\u0004\bM\u0010NJ\"\u0010O\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010L\u001a\u00020AH\u0096@¢\u0006\u0002\u0010PJ\u001a\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020\u00110\u000fH\u0086@¢\u0006\u0002\u00108J\u000e\u0010S\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u00108JJ\u0010T\u001a\u000e\u0012\u0004\u0012\u0002HU\u0012\u0004\u0012\u00020\u00110\u000f\"\u0004\b\u0000\u0010U*\u000e\u0012\u0004\u0012\u0002HU\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010V\u001a\u00020#2\u0016\b\u0002\u0010W\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001a\u0018\u00010FH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/superwall/sdk/network/Network;", "Lcom/superwall/sdk/network/SuperwallAPI;", "baseHostService", "Lcom/superwall/sdk/network/BaseHostService;", "collectorService", "Lcom/superwall/sdk/network/CollectorService;", "enrichmentService", "Lcom/superwall/sdk/network/EnrichmentService;", "factory", "Lcom/superwall/sdk/dependencies/ApiFactory;", "subscriptionService", "Lcom/superwall/sdk/network/SubscriptionService;", "<init>", "(Lcom/superwall/sdk/network/BaseHostService;Lcom/superwall/sdk/network/CollectorService;Lcom/superwall/sdk/network/EnrichmentService;Lcom/superwall/sdk/dependencies/ApiFactory;Lcom/superwall/sdk/network/SubscriptionService;)V", "sendEvents", "Lcom/superwall/sdk/misc/Either;", "", "Lcom/superwall/sdk/network/NetworkError;", "events", "Lcom/superwall/sdk/models/events/EventsRequest;", "(Lcom/superwall/sdk/models/events/EventsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConfig", "Lcom/superwall/sdk/models/config/Config;", "isRetryingCallback", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmAssignments", "confirmableAssignments", "Lcom/superwall/sdk/models/assignment/AssignmentPostback;", "(Lcom/superwall/sdk/models/assignment/AssignmentPostback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPaywall", "Lcom/superwall/sdk/models/paywall/Paywall;", "identifier", "", "event", "Lcom/superwall/sdk/models/events/EventData;", "(Ljava/lang/String;Lcom/superwall/sdk/models/events/EventData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPaywalls", "", "isForDebugging", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEnrichment", "Lcom/superwall/sdk/models/enrichment/Enrichment;", "enrichmentRequest", "Lcom/superwall/sdk/models/enrichment/EnrichmentRequest;", "maxRetry", "", "timeout", "Lkotlin/time/Duration;", "getEnrichment-exY8QGI", "(Lcom/superwall/sdk/models/enrichment/EnrichmentRequest;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAssignments", "Lcom/superwall/sdk/models/assignment/Assignment;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "redeemToken", "Lcom/superwall/sdk/models/internal/WebRedemptionResponse;", "codes", "Lcom/superwall/sdk/models/entitlements/Redeemable;", "userId", "Lcom/superwall/sdk/models/internal/UserId;", Keys.ALIAS_ID, "vendorId", "Lcom/superwall/sdk/models/internal/DeviceVendorId;", b.G, "Lcom/superwall/sdk/models/entitlements/TransactionReceipt;", "externalAccountId", "attributionProps", "", "Lkotlinx/serialization/json/JsonElement;", "redeemToken-Jf2YlNw", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/superwall/sdk/models/internal/DeviceVendorId;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "webEntitlementsByUserId", "Lcom/superwall/sdk/models/entitlements/WebEntitlements;", "deviceId", "webEntitlementsByUserId-5PBZuVg", "(Ljava/lang/String;Lcom/superwall/sdk/models/internal/DeviceVendorId;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "webEntitlementsByDeviceID", "(Lcom/superwall/sdk/models/internal/DeviceVendorId;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSuperwallProducts", "Lcom/superwall/sdk/store/testmode/models/SuperwallProductsResponse;", "awaitUntilAppInForeground", "logError", "T", "url", "data", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class Network implements SuperwallAPI {
    private final BaseHostService baseHostService;
    private final CollectorService collectorService;
    private final EnrichmentService enrichmentService;
    private final ApiFactory factory;
    private final SubscriptionService subscriptionService;

    /* JADX INFO: renamed from: com.superwall.sdk.network.Network$confirmAssignments$1, reason: invalid class name */
    /* JADX INFO: compiled from: Network.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.network.Network", f = "Network.kt", i = {0}, l = {73}, m = "confirmAssignments$suspendImpl", n = {"confirmableAssignments"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Network.confirmAssignments$suspendImpl(Network.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.network.Network$getAssignments$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Network.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.network.Network", f = "Network.kt", i = {}, l = {126}, m = "getAssignments$suspendImpl", n = {}, s = {})
    static final class C57671 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C57671(Continuation<? super C57671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Network.getAssignments$suspendImpl(Network.this, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.network.Network$getConfig$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Network.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.network.Network", f = "Network.kt", i = {0, 0, 1}, l = {57, 62}, m = "getConfig$suspendImpl", n = {"$this", "isRetryingCallback", "requestId"}, s = {"L$0", "L$1", "L$0"})
    static final class C57681 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C57681(Continuation<? super C57681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Network.getConfig$suspendImpl(Network.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.network.Network$getPaywall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Network.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.network.Network", f = "Network.kt", i = {0, 0}, l = {EACTags.HISTORICAL_BYTES}, m = "getPaywall$suspendImpl", n = {"identifier", "event"}, s = {"L$0", "L$1"})
    static final class C57691 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C57691(Continuation<? super C57691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Network.getPaywall$suspendImpl(Network.this, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.network.Network$getPaywalls$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Network.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.network.Network", f = "Network.kt", i = {}, l = {97}, m = "getPaywalls$suspendImpl", n = {}, s = {})
    static final class C57701 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C57701(Continuation<? super C57701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Network.getPaywalls$suspendImpl(Network.this, false, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.network.Network$getSuperwallProducts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Network.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.network.Network", f = "Network.kt", i = {}, l = {158}, m = "getSuperwallProducts", n = {}, s = {})
    static final class C57711 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C57711(Continuation<? super C57711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Network.this.getSuperwallProducts(this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.network.Network$sendEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Network.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.network.Network", f = "Network.kt", i = {0}, l = {43}, m = "sendEvents$suspendImpl", n = {"events"}, s = {"L$0"})
    static final class C57721 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C57721(Continuation<? super C57721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Network.sendEvents$suspendImpl(Network.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.network.Network$webEntitlementsByDeviceID$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Network.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.network.Network", f = "Network.kt", i = {}, l = {153}, m = "webEntitlementsByDeviceID$suspendImpl", n = {}, s = {})
    static final class C57731 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C57731(Continuation<? super C57731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Network.webEntitlementsByDeviceID$suspendImpl(Network.this, null, this);
        }
    }

    @Override // com.superwall.sdk.network.SuperwallAPI
    public Object confirmAssignments(AssignmentPostback assignmentPostback, Continuation<? super Either<Unit, NetworkError>> continuation) {
        return confirmAssignments$suspendImpl(this, assignmentPostback, continuation);
    }

    @Override // com.superwall.sdk.network.SuperwallAPI
    public Object getAssignments(Continuation<? super Either<? extends List<Assignment>, NetworkError>> continuation) {
        return getAssignments$suspendImpl(this, continuation);
    }

    @Override // com.superwall.sdk.network.SuperwallAPI
    public Object getConfig(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Either<Config, NetworkError>> continuation) {
        return getConfig$suspendImpl(this, function1, continuation);
    }

    @Override // com.superwall.sdk.network.SuperwallAPI
    /* JADX INFO: renamed from: getEnrichment-exY8QGI, reason: not valid java name */
    public Object mo13673getEnrichmentexY8QGI(EnrichmentRequest enrichmentRequest, int i, long j, Continuation<? super Either<Enrichment, NetworkError>> continuation) {
        return m13670getEnrichmentexY8QGI$suspendImpl(this, enrichmentRequest, i, j, continuation);
    }

    @Override // com.superwall.sdk.network.SuperwallAPI
    public Object getPaywall(String str, EventData eventData, Continuation<? super Either<Paywall, NetworkError>> continuation) {
        return getPaywall$suspendImpl(this, str, eventData, continuation);
    }

    @Override // com.superwall.sdk.network.SuperwallAPI
    public Object getPaywalls(boolean z, Continuation<? super Either<? extends List<Paywall>, NetworkError>> continuation) {
        return getPaywalls$suspendImpl(this, z, continuation);
    }

    @Override // com.superwall.sdk.network.SuperwallAPI
    /* JADX INFO: renamed from: redeemToken-Jf2YlNw, reason: not valid java name */
    public Object mo13674redeemTokenJf2YlNw(List<Redeemable> list, String str, String str2, DeviceVendorId deviceVendorId, List<TransactionReceipt> list2, String str3, Map<String, ? extends JsonElement> map, Continuation<? super Either<WebRedemptionResponse, NetworkError>> continuation) {
        return m13671redeemTokenJf2YlNw$suspendImpl(this, list, str, str2, deviceVendorId, list2, str3, map, continuation);
    }

    @Override // com.superwall.sdk.network.SuperwallAPI
    public Object sendEvents(EventsRequest eventsRequest, Continuation<? super Either<Unit, NetworkError>> continuation) {
        return sendEvents$suspendImpl(this, eventsRequest, continuation);
    }

    @Override // com.superwall.sdk.network.SuperwallAPI
    public Object webEntitlementsByDeviceID(DeviceVendorId deviceVendorId, Continuation<? super Either<WebEntitlements, NetworkError>> continuation) {
        return webEntitlementsByDeviceID$suspendImpl(this, deviceVendorId, continuation);
    }

    @Override // com.superwall.sdk.network.SuperwallAPI
    /* JADX INFO: renamed from: webEntitlementsByUserId-5PBZuVg, reason: not valid java name */
    public Object mo13675webEntitlementsByUserId5PBZuVg(String str, DeviceVendorId deviceVendorId, Continuation<? super Either<WebEntitlements, NetworkError>> continuation) {
        return m13672webEntitlementsByUserId5PBZuVg$suspendImpl(this, str, deviceVendorId, continuation);
    }

    public Network(BaseHostService baseHostService, CollectorService collectorService, EnrichmentService enrichmentService, ApiFactory factory, SubscriptionService subscriptionService) {
        Intrinsics.checkNotNullParameter(baseHostService, "baseHostService");
        Intrinsics.checkNotNullParameter(collectorService, "collectorService");
        Intrinsics.checkNotNullParameter(enrichmentService, "enrichmentService");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(subscriptionService, "subscriptionService");
        this.baseHostService = baseHostService;
        this.collectorService = collectorService;
        this.enrichmentService = enrichmentService;
        this.factory = factory;
        this.subscriptionService = subscriptionService;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object sendEvents$suspendImpl(Network network, EventsRequest eventsRequest, Continuation<? super Either<Unit, NetworkError>> continuation) {
        C57721 c57721;
        if (continuation instanceof C57721) {
            c57721 = (C57721) continuation;
            if ((c57721.label & Integer.MIN_VALUE) != 0) {
                c57721.label -= Integer.MIN_VALUE;
            } else {
                c57721 = network.new C57721(continuation);
            }
        }
        Object objEvents = c57721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c57721.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objEvents);
            CollectorService collectorService = network.collectorService;
            c57721.L$0 = eventsRequest;
            c57721.L$1 = network;
            c57721.label = 1;
            objEvents = collectorService.events(eventsRequest, c57721);
            if (objEvents == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            network = (Network) c57721.L$1;
            eventsRequest = (EventsRequest) c57721.L$0;
            ResultKt.throwOnFailure(objEvents);
        }
        return network.logError(EitherKt.map((Either) objEvents, new Function1() { // from class: com.superwall.sdk.network.Network$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Network.sendEvents$lambda$0((EventsResponse) obj);
            }
        }), "/events", MapsKt.mapOf(TuplesKt.to("payload", eventsRequest)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendEvents$lambda$0(EventsResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getStatus() == EventsResponse.Status.PARTIAL_SUCCESS) {
            Logger.debug$default(Logger.INSTANCE, LogLevel.warn, LogScope.network, "Request had partial success: /events", null, null, 24, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object getConfig$suspendImpl(Network network, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Either<Config, NetworkError>> continuation) {
        C57681 c57681;
        final String str;
        if (continuation instanceof C57681) {
            c57681 = (C57681) continuation;
            if ((c57681.label & Integer.MIN_VALUE) != 0) {
                c57681.label -= Integer.MIN_VALUE;
            } else {
                c57681 = network.new C57681(continuation);
            }
        }
        Object obj = c57681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c57681.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c57681.L$0 = network;
            c57681.L$1 = function1;
            c57681.label = 1;
            if (network.awaitUntilAppInForeground(c57681) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            network = (Network) c57681.L$1;
            str = (String) c57681.L$0;
            ResultKt.throwOnFailure(obj);
            return logError$default(network, EitherKt.map((Either) obj, new Function1() { // from class: com.superwall.sdk.network.Network$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Network.getConfig$lambda$1(str, (Config) obj2);
                }
            }), "/static_config", null, 2, null);
        }
        function1 = (Function1) c57681.L$1;
        network = (Network) c57681.L$0;
        ResultKt.throwOnFailure(obj);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        BaseHostService baseHostService = network.baseHostService;
        c57681.L$0 = string;
        c57681.L$1 = network;
        c57681.label = 2;
        Object objConfig = baseHostService.config(string, function1, c57681);
        if (objConfig != coroutine_suspended) {
            obj = objConfig;
            str = string;
            return logError$default(network, EitherKt.map((Either) obj, new Function1() { // from class: com.superwall.sdk.network.Network$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Network.getConfig$lambda$1(str, (Config) obj2);
                }
            }), "/static_config", null, 2, null);
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Config getConfig$lambda$1(String str, Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setRequestId(str);
        return config;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object confirmAssignments$suspendImpl(Network network, AssignmentPostback assignmentPostback, Continuation<? super Either<Unit, NetworkError>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = network.new AnonymousClass1(continuation);
            }
        }
        Object objConfirmAssignments = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objConfirmAssignments);
            BaseHostService baseHostService = network.baseHostService;
            anonymousClass1.L$0 = assignmentPostback;
            anonymousClass1.L$1 = network;
            anonymousClass1.label = 1;
            objConfirmAssignments = baseHostService.confirmAssignments(assignmentPostback, anonymousClass1);
            if (objConfirmAssignments == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            network = (Network) anonymousClass1.L$1;
            assignmentPostback = (AssignmentPostback) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objConfirmAssignments);
        }
        return network.logError(EitherKt.map((Either) objConfirmAssignments, new Function1() { // from class: com.superwall.sdk.network.Network$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Network.confirmAssignments$lambda$2((ConfirmedAssignmentResponse) obj);
            }
        }), "/confirm_assignments", MapsKt.mapOf(TuplesKt.to("assignments", assignmentPostback)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit confirmAssignments$lambda$2(ConfirmedAssignmentResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object getPaywall$suspendImpl(Network network, String str, EventData eventData, Continuation<? super Either<Paywall, NetworkError>> continuation) {
        C57691 c57691;
        String str2;
        Map<String, ? extends Object> mapMapOf;
        String name;
        if (continuation instanceof C57691) {
            c57691 = (C57691) continuation;
            if ((c57691.label & Integer.MIN_VALUE) != 0) {
                c57691.label -= Integer.MIN_VALUE;
            } else {
                c57691 = network.new C57691(continuation);
            }
        }
        Object objPaywall = c57691.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c57691.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPaywall);
            BaseHostService baseHostService = network.baseHostService;
            c57691.L$0 = str;
            c57691.L$1 = eventData;
            c57691.L$2 = network;
            c57691.label = 1;
            objPaywall = baseHostService.paywall(str, c57691);
            if (objPaywall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            network = (Network) c57691.L$2;
            eventData = (EventData) c57691.L$1;
            str = (String) c57691.L$0;
            ResultKt.throwOnFailure(objPaywall);
        }
        Either either = (Either) objPaywall;
        String str3 = "";
        if (str == null || (str2 = "/:" + str) == null) {
            str2 = "";
        }
        String str4 = "/paywall" + str2;
        if (str == null) {
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("identifier", "none");
            if (eventData != null && (name = eventData.getName()) != null) {
                str3 = name;
            }
            pairArr[1] = TuplesKt.to("event", str3);
            mapMapOf = MapsKt.mapOf(pairArr);
        } else {
            mapMapOf = null;
        }
        return network.logError(either, str4, mapMapOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object getPaywalls$suspendImpl(Network network, boolean z, Continuation<? super Either<? extends List<Paywall>, NetworkError>> continuation) {
        C57701 c57701;
        if (continuation instanceof C57701) {
            c57701 = (C57701) continuation;
            if ((c57701.label & Integer.MIN_VALUE) != 0) {
                c57701.label -= Integer.MIN_VALUE;
            } else {
                c57701 = network.new C57701(continuation);
            }
        }
        Object objPaywalls = c57701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c57701.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPaywalls);
            BaseHostService baseHostService = network.baseHostService;
            c57701.L$0 = network;
            c57701.label = 1;
            objPaywalls = baseHostService.paywalls(z, c57701);
            if (objPaywalls == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            network = (Network) c57701.L$0;
            ResultKt.throwOnFailure(objPaywalls);
        }
        return logError$default(network, EitherKt.map((Either) objPaywalls, new Function1() { // from class: com.superwall.sdk.network.Network$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Network.getPaywalls$lambda$4((Paywalls) obj);
            }
        }), "/paywalls", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getPaywalls$lambda$4(Paywalls it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPaywalls();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0102, code lost:
    
        if (r0 != r2) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ef A[PHI: r0 r3 r14
      0x00ef: PHI (r0v9 java.lang.Object) = (r0v8 java.lang.Object), (r0v1 java.lang.Object) binds: [B:36:0x00ec, B:19:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x00ef: PHI (r3v7 com.superwall.sdk.network.Network) = (r3v6 com.superwall.sdk.network.Network), (r3v17 com.superwall.sdk.network.Network) binds: [B:36:0x00ec, B:19:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x00ef: PHI (r14v7 com.superwall.sdk.network.Network) = (r14v6 com.superwall.sdk.network.Network), (r14v16 com.superwall.sdk.network.Network) binds: [B:36:0x00ec, B:19:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX INFO: renamed from: getEnrichment-exY8QGI$suspendImpl, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m13670getEnrichmentexY8QGI$suspendImpl(Network network, EnrichmentRequest enrichmentRequest, int i, long j, Continuation<? super Either<Enrichment, NetworkError>> continuation) {
        Network$getEnrichment$1 network$getEnrichment$1;
        int i2;
        long j2;
        EnrichmentRequest enrichmentRequest2;
        long j3;
        Network network2;
        int i3;
        EnrichmentRequest enrichmentRequest3;
        Network network3;
        Network network4;
        if (continuation instanceof Network$getEnrichment$1) {
            network$getEnrichment$1 = (Network$getEnrichment$1) continuation;
            if ((network$getEnrichment$1.label & Integer.MIN_VALUE) != 0) {
                network$getEnrichment$1.label -= Integer.MIN_VALUE;
            } else {
                network$getEnrichment$1 = new Network$getEnrichment$1(network, continuation);
            }
        }
        Object objM13664enrichmentexY8QGI = network$getEnrichment$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = network$getEnrichment$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objM13664enrichmentexY8QGI);
            network$getEnrichment$1.L$0 = network;
            network$getEnrichment$1.L$1 = enrichmentRequest;
            i2 = i;
            network$getEnrichment$1.I$0 = i2;
            j2 = j;
            network$getEnrichment$1.J$0 = j2;
            network$getEnrichment$1.label = 1;
            if (network.awaitUntilAppInForeground(network$getEnrichment$1) != coroutine_suspended) {
                enrichmentRequest2 = enrichmentRequest;
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            j2 = network$getEnrichment$1.J$0;
            int i5 = network$getEnrichment$1.I$0;
            EnrichmentRequest enrichmentRequest4 = (EnrichmentRequest) network$getEnrichment$1.L$1;
            Network network5 = (Network) network$getEnrichment$1.L$0;
            ResultKt.throwOnFailure(objM13664enrichmentexY8QGI);
            enrichmentRequest2 = enrichmentRequest4;
            i2 = i5;
            network = network5;
        } else {
            if (i4 == 2) {
                j3 = network$getEnrichment$1.J$0;
                i3 = network$getEnrichment$1.I$0;
                enrichmentRequest3 = (EnrichmentRequest) network$getEnrichment$1.L$1;
                network2 = (Network) network$getEnrichment$1.L$0;
                ResultKt.throwOnFailure(objM13664enrichmentexY8QGI);
                EnrichmentService enrichmentService = network2.enrichmentService;
                network$getEnrichment$1.L$0 = network2;
                network$getEnrichment$1.L$1 = network2;
                network$getEnrichment$1.label = 3;
                objM13664enrichmentexY8QGI = enrichmentService.m13664enrichmentexY8QGI(enrichmentRequest3, i3, j3, network$getEnrichment$1);
                if (objM13664enrichmentexY8QGI != coroutine_suspended) {
                    network3 = network2;
                    network4 = network3;
                    Network$getEnrichment$2 network$getEnrichment$2 = new Network$getEnrichment$2(network4, null);
                    network$getEnrichment$1.L$0 = network4;
                    network$getEnrichment$1.L$1 = network3;
                    network$getEnrichment$1.label = 4;
                    objM13664enrichmentexY8QGI = EitherKt.then((Either) objM13664enrichmentexY8QGI, network$getEnrichment$2, network$getEnrichment$1);
                    if (objM13664enrichmentexY8QGI != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i4 == 3) {
                network3 = (Network) network$getEnrichment$1.L$1;
                network4 = (Network) network$getEnrichment$1.L$0;
                ResultKt.throwOnFailure(objM13664enrichmentexY8QGI);
                Network$getEnrichment$2 network$getEnrichment$22 = new Network$getEnrichment$2(network4, null);
                network$getEnrichment$1.L$0 = network4;
                network$getEnrichment$1.L$1 = network3;
                network$getEnrichment$1.label = 4;
                objM13664enrichmentexY8QGI = EitherKt.then((Either) objM13664enrichmentexY8QGI, network$getEnrichment$22, network$getEnrichment$1);
                if (objM13664enrichmentexY8QGI != coroutine_suspended) {
                    Network$getEnrichment$3 network$getEnrichment$3 = new Network$getEnrichment$3(network4, null);
                    network$getEnrichment$1.L$0 = network3;
                    network$getEnrichment$1.L$1 = null;
                    network$getEnrichment$1.label = 5;
                    objM13664enrichmentexY8QGI = EitherKt.onErrorAsync((Either) objM13664enrichmentexY8QGI, network$getEnrichment$3, network$getEnrichment$1);
                }
                return coroutine_suspended;
            }
            if (i4 != 4) {
                if (i4 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                network3 = (Network) network$getEnrichment$1.L$0;
                ResultKt.throwOnFailure(objM13664enrichmentexY8QGI);
                return logError$default(network3, (Either) objM13664enrichmentexY8QGI, "/enrich", null, 2, null);
            }
            network3 = (Network) network$getEnrichment$1.L$1;
            network4 = (Network) network$getEnrichment$1.L$0;
            ResultKt.throwOnFailure(objM13664enrichmentexY8QGI);
            Network$getEnrichment$3 network$getEnrichment$32 = new Network$getEnrichment$3(network4, null);
            network$getEnrichment$1.L$0 = network3;
            network$getEnrichment$1.L$1 = null;
            network$getEnrichment$1.label = 5;
            objM13664enrichmentexY8QGI = EitherKt.onErrorAsync((Either) objM13664enrichmentexY8QGI, network$getEnrichment$32, network$getEnrichment$1);
        }
        ApiFactory apiFactory = network.factory;
        InternalSuperwallEvent.EnrichmentLoad enrichmentLoad = new InternalSuperwallEvent.EnrichmentLoad(InternalSuperwallEvent.EnrichmentLoad.State.Start.INSTANCE);
        network$getEnrichment$1.L$0 = network;
        network$getEnrichment$1.L$1 = enrichmentRequest2;
        network$getEnrichment$1.I$0 = i2;
        network$getEnrichment$1.J$0 = j2;
        network$getEnrichment$1.label = 2;
        if (apiFactory.track(enrichmentLoad, network$getEnrichment$1) != coroutine_suspended) {
            j3 = j2;
            network2 = network;
            i3 = i2;
            enrichmentRequest3 = enrichmentRequest2;
            EnrichmentService enrichmentService2 = network2.enrichmentService;
            network$getEnrichment$1.L$0 = network2;
            network$getEnrichment$1.L$1 = network2;
            network$getEnrichment$1.label = 3;
            objM13664enrichmentexY8QGI = enrichmentService2.m13664enrichmentexY8QGI(enrichmentRequest3, i3, j3, network$getEnrichment$1);
            if (objM13664enrichmentexY8QGI != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object getAssignments$suspendImpl(Network network, Continuation<? super Either<? extends List<Assignment>, NetworkError>> continuation) {
        C57671 c57671;
        if (continuation instanceof C57671) {
            c57671 = (C57671) continuation;
            if ((c57671.label & Integer.MIN_VALUE) != 0) {
                c57671.label -= Integer.MIN_VALUE;
            } else {
                c57671 = network.new C57671(continuation);
            }
        }
        Object objAssignments = c57671.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c57671.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAssignments);
            BaseHostService baseHostService = network.baseHostService;
            c57671.L$0 = network;
            c57671.label = 1;
            objAssignments = baseHostService.assignments(c57671);
            if (objAssignments == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            network = (Network) c57671.L$0;
            ResultKt.throwOnFailure(objAssignments);
        }
        return logError$default(network, EitherKt.map((Either) objAssignments, new Function1() { // from class: com.superwall.sdk.network.Network$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Network.getAssignments$lambda$5((ConfirmedAssignmentResponse) obj);
            }
        }), "/assignments", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAssignments$lambda$5(ConfirmedAssignmentResponse it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getAssignments();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX INFO: renamed from: redeemToken-Jf2YlNw$suspendImpl, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m13671redeemTokenJf2YlNw$suspendImpl(Network network, List<Redeemable> list, String str, String str2, DeviceVendorId deviceVendorId, List<TransactionReceipt> list2, String str3, Map<String, ? extends JsonElement> map, Continuation<? super Either<WebRedemptionResponse, NetworkError>> continuation) {
        Network$redeemToken$1 network$redeemToken$1;
        if (continuation instanceof Network$redeemToken$1) {
            network$redeemToken$1 = (Network$redeemToken$1) continuation;
            if ((network$redeemToken$1.label & Integer.MIN_VALUE) != 0) {
                network$redeemToken$1.label -= Integer.MIN_VALUE;
            } else {
                network$redeemToken$1 = new Network$redeemToken$1(network, continuation);
            }
        }
        Network$redeemToken$1 network$redeemToken$12 = network$redeemToken$1;
        Object objM13681redeemTokenJf2YlNw = network$redeemToken$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = network$redeemToken$12.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objM13681redeemTokenJf2YlNw);
            SubscriptionService subscriptionService = network.subscriptionService;
            network$redeemToken$12.L$0 = network;
            network$redeemToken$12.label = 1;
            objM13681redeemTokenJf2YlNw = subscriptionService.m13681redeemTokenJf2YlNw(list, str, str2, deviceVendorId, list2, str3, map, network$redeemToken$12);
            if (objM13681redeemTokenJf2YlNw == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            network = (Network) network$redeemToken$12.L$0;
            ResultKt.throwOnFailure(objM13681redeemTokenJf2YlNw);
        }
        return logError$default(network, (Either) objM13681redeemTokenJf2YlNw, "/redeem", null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX INFO: renamed from: webEntitlementsByUserId-5PBZuVg$suspendImpl, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m13672webEntitlementsByUserId5PBZuVg$suspendImpl(Network network, String str, DeviceVendorId deviceVendorId, Continuation<? super Either<WebEntitlements, NetworkError>> continuation) {
        Network$webEntitlementsByUserId$1 network$webEntitlementsByUserId$1;
        if (continuation instanceof Network$webEntitlementsByUserId$1) {
            network$webEntitlementsByUserId$1 = (Network$webEntitlementsByUserId$1) continuation;
            if ((network$webEntitlementsByUserId$1.label & Integer.MIN_VALUE) != 0) {
                network$webEntitlementsByUserId$1.label -= Integer.MIN_VALUE;
            } else {
                network$webEntitlementsByUserId$1 = new Network$webEntitlementsByUserId$1(network, continuation);
            }
        }
        Object objM13682webEntitlementsByUserIdAKGx8qU = network$webEntitlementsByUserId$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = network$webEntitlementsByUserId$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objM13682webEntitlementsByUserIdAKGx8qU);
            SubscriptionService subscriptionService = network.subscriptionService;
            network$webEntitlementsByUserId$1.L$0 = network;
            network$webEntitlementsByUserId$1.label = 1;
            objM13682webEntitlementsByUserIdAKGx8qU = subscriptionService.m13682webEntitlementsByUserIdAKGx8qU(str, deviceVendorId, network$webEntitlementsByUserId$1);
            if (objM13682webEntitlementsByUserIdAKGx8qU == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            network = (Network) network$webEntitlementsByUserId$1.L$0;
            ResultKt.throwOnFailure(objM13682webEntitlementsByUserIdAKGx8qU);
        }
        return logError$default(network, (Either) objM13682webEntitlementsByUserIdAKGx8qU, "/redeem", null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object webEntitlementsByDeviceID$suspendImpl(Network network, DeviceVendorId deviceVendorId, Continuation<? super Either<WebEntitlements, NetworkError>> continuation) {
        C57731 c57731;
        if (continuation instanceof C57731) {
            c57731 = (C57731) continuation;
            if ((c57731.label & Integer.MIN_VALUE) != 0) {
                c57731.label -= Integer.MIN_VALUE;
            } else {
                c57731 = network.new C57731(continuation);
            }
        }
        Object objWebEntitlementsByDeviceId = c57731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c57731.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWebEntitlementsByDeviceId);
            SubscriptionService subscriptionService = network.subscriptionService;
            c57731.L$0 = network;
            c57731.label = 1;
            objWebEntitlementsByDeviceId = subscriptionService.webEntitlementsByDeviceId(deviceVendorId, c57731);
            if (objWebEntitlementsByDeviceId == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            network = (Network) c57731.L$0;
            ResultKt.throwOnFailure(objWebEntitlementsByDeviceId);
        }
        return logError$default(network, (Either) objWebEntitlementsByDeviceId, "/redeem", null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getSuperwallProducts(Continuation<? super Either<SuperwallProductsResponse, NetworkError>> continuation) {
        C57711 c57711;
        Network network;
        if (continuation instanceof C57711) {
            c57711 = (C57711) continuation;
            if ((c57711.label & Integer.MIN_VALUE) != 0) {
                c57711.label -= Integer.MIN_VALUE;
            } else {
                c57711 = new C57711(continuation);
            }
        }
        Object products = c57711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c57711.label;
        if (i == 0) {
            ResultKt.throwOnFailure(products);
            SubscriptionService subscriptionService = this.subscriptionService;
            c57711.L$0 = this;
            c57711.label = 1;
            products = subscriptionService.getProducts(c57711);
            if (products == coroutine_suspended) {
                return coroutine_suspended;
            }
            network = this;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            network = (Network) c57711.L$0;
            ResultKt.throwOnFailure(products);
        }
        return logError$default(network, (Either) products, "/products", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitUntilAppInForeground(Continuation<? super Unit> continuation) {
        final StateFlow<Boolean> stateFlowIsInBackground = this.factory.getAppLifecycleObserver().isInBackground();
        Object objFirst = FlowKt.first(new Flow<Boolean>() { // from class: com.superwall.sdk.network.Network$awaitUntilAppInForeground$$inlined$filter$1

            /* JADX INFO: renamed from: com.superwall.sdk.network.Network$awaitUntilAppInForeground$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.superwall.sdk.network.Network$awaitUntilAppInForeground$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "com.superwall.sdk.network.Network$awaitUntilAppInForeground$$inlined$filter$1$2", f = "Network.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (!((Boolean) obj).booleanValue()) {
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation2) {
                Object objCollect = stateFlowIsInBackground.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, continuation);
        return objFirst == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFirst : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Either logError$default(Network network, Either either, String str, Map map, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logError");
        }
        if ((i & 2) != 0) {
            map = null;
        }
        return network.logError(either, str, map);
    }

    private final <T> Either<T, NetworkError> logError(Either<? extends T, NetworkError> either, final String str, final Map<String, ? extends Object> map) {
        return EitherKt.onError(either, new Function1() { // from class: com.superwall.sdk.network.Network$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Network.logError$lambda$7(str, map, (NetworkError) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit logError$lambda$7(String str, Map map, NetworkError it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Logger.INSTANCE.debug(LogLevel.error, LogScope.network, "Request Failed: " + str, map, it);
        return Unit.INSTANCE;
    }
}
