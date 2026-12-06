package com.superwall.sdk.paywall.manager;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import com.superwall.sdk.misc.ActivityProvider;
import com.superwall.sdk.network.device.DeviceHelper;
import com.superwall.sdk.paywall.view.LoadingView;
import com.superwall.sdk.paywall.view.PaywallPurchaseLoadingView;
import com.superwall.sdk.paywall.view.PaywallShimmerView;
import com.superwall.sdk.paywall.view.PaywallView;
import com.superwall.sdk.paywall.view.ShimmerView;
import com.superwall.sdk.paywall.view.ViewStorage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PaywallViewCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!J\u001a\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\"2\n\u0010/\u001a\u00060\u0013j\u0002`0J\u0006\u00101\u001a\u000202J\u0006\u00103\u001a\u000204J\u0010\u00105\u001a\u0004\u0018\u00010\"2\u0006\u00106\u001a\u00020\u0013J\u0012\u00107\u001a\u00020-2\n\u0010/\u001a\u00060\u0013j\u0002`0J\u0006\u00108\u001a\u00020-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u001a\u001a\u0018\u0012\t\u0012\u00070\u0013¢\u0006\u0002\b\u001c\u0012\t\u0012\u00070\u001d¢\u0006\u0002\b\u001c0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR(\u0010$\u001a\u0004\u0018\u00010\u00132\b\u0010#\u001a\u0004\u0018\u00010\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0013\u0010)\u001a\u0004\u0018\u00010\"8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u00069"}, d2 = {"Lcom/superwall/sdk/paywall/manager/PaywallViewCache;", "", "appCtx", "Landroid/content/Context;", ProductResponseJsonKeys.STORE, "Lcom/superwall/sdk/paywall/view/ViewStorage;", "activityProvider", "Lcom/superwall/sdk/misc/ActivityProvider;", "deviceHelper", "Lcom/superwall/sdk/network/device/DeviceHelper;", "loadingColor", "", "<init>", "(Landroid/content/Context;Lcom/superwall/sdk/paywall/view/ViewStorage;Lcom/superwall/sdk/misc/ActivityProvider;Lcom/superwall/sdk/network/device/DeviceHelper;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "ctx", "getCtx", "()Landroid/content/Context;", "_activePaywallVcKey", "", "loadingView", "Lcom/superwall/sdk/paywall/view/LoadingView;", "shimmerView", "Lcom/superwall/sdk/paywall/view/ShimmerView;", "singleThreadContext", "Lkotlinx/coroutines/CoroutineDispatcher;", "entries", "", "Lkotlin/jvm/internal/EnhancedNullability;", "Landroid/view/View;", "getEntries", "()Ljava/util/Map;", "getAllPaywallViews", "", "Lcom/superwall/sdk/paywall/view/PaywallView;", "value", "activePaywallVcKey", "getActivePaywallVcKey", "()Ljava/lang/String;", "setActivePaywallVcKey", "(Ljava/lang/String;)V", "activePaywallView", "getActivePaywallView", "()Lcom/superwall/sdk/paywall/view/PaywallView;", "save", "", "paywallView", "identifier", "Lcom/superwall/sdk/models/paywall/PaywallIdentifier;", "acquireLoadingView", "Lcom/superwall/sdk/paywall/view/PaywallPurchaseLoadingView;", "acquireShimmerView", "Lcom/superwall/sdk/paywall/view/PaywallShimmerView;", "getPaywallView", "key", "removePaywallView", "removeAll", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PaywallViewCache {
    private String _activePaywallVcKey;
    private final ActivityProvider activityProvider;
    private final Context appCtx;
    private final DeviceHelper deviceHelper;
    private final Map<String, View> entries;
    private final Integer loadingColor;
    private final LoadingView loadingView;
    private final ShimmerView shimmerView;
    private final CoroutineDispatcher singleThreadContext;
    private final ViewStorage store;

    public PaywallViewCache(Context appCtx, ViewStorage store, ActivityProvider activityProvider, DeviceHelper deviceHelper, Integer num) {
        Intrinsics.checkNotNullParameter(appCtx, "appCtx");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(activityProvider, "activityProvider");
        Intrinsics.checkNotNullParameter(deviceHelper, "deviceHelper");
        this.appCtx = appCtx;
        this.store = store;
        this.activityProvider = activityProvider;
        this.deviceHelper = deviceHelper;
        this.loadingColor = num;
        LoadingView loadingView = new LoadingView(getCtx(), null, 0, 0, num, 14, null);
        this.loadingView = loadingView;
        ShimmerView shimmerView = new ShimmerView(getCtx(), null, 2, null);
        this.shimmerView = shimmerView;
        store.storeView("LoadingView", loadingView);
        store.storeView(ShimmerView.TAG, shimmerView);
        this.singleThreadContext = Dispatchers.getIO();
        Set<Map.Entry<String, View>> setEntrySet = store.getViews().entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Set<Map.Entry<String, View>> set = setEntrySet;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = TuplesKt.to(entry.getKey(), entry.getValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        this.entries = linkedHashMap;
    }

    public /* synthetic */ PaywallViewCache(Context context, ViewStorage viewStorage, ActivityProvider activityProvider, DeviceHelper deviceHelper, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, viewStorage, activityProvider, deviceHelper, (i & 16) != 0 ? null : num);
    }

    private final Context getCtx() {
        Activity currentActivity = this.activityProvider.getCurrentActivity();
        return currentActivity != null ? currentActivity : this.appCtx;
    }

    public final Map<String, View> getEntries() {
        return this.entries;
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.manager.PaywallViewCache$getAllPaywallViews$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaywallViewCache.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\r\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lcom/superwall/sdk/paywall/view/PaywallView;", "Lkotlin/internal/NoInfer;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.manager.PaywallViewCache$getAllPaywallViews$1", f = "PaywallViewCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends PaywallView>>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaywallViewCache.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends PaywallView>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<PaywallView>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<PaywallView>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<View> listAll = PaywallViewCache.this.store.all();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listAll) {
                    if (obj2 instanceof PaywallView) {
                        arrayList.add(obj2);
                    }
                }
                return CollectionsKt.toList(arrayList);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final List<PaywallView> getAllPaywallViews() {
        return (List) BuildersKt.runBlocking(this.singleThreadContext, new AnonymousClass1(null));
    }

    public final String getActivePaywallVcKey() {
        return (String) BuildersKt.runBlocking(this.singleThreadContext, new PaywallViewCache$activePaywallVcKey$1(this, null));
    }

    public final void setActivePaywallVcKey(String str) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.singleThreadContext), null, null, new PaywallViewCache$activePaywallVcKey$2(this, str, null), 3, null);
    }

    public final PaywallView getActivePaywallView() {
        return (PaywallView) BuildersKt.runBlocking(this.singleThreadContext, new PaywallViewCache$activePaywallView$1(this, null));
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.manager.PaywallViewCache$save$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaywallViewCache.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.manager.PaywallViewCache$save$1", f = "PaywallViewCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C57821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $identifier;
        final /* synthetic */ PaywallView $paywallView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C57821(String str, PaywallView paywallView, Continuation<? super C57821> continuation) {
            super(2, continuation);
            this.$identifier = str;
            this.$paywallView = paywallView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaywallViewCache.this.new C57821(this.$identifier, this.$paywallView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C57821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PaywallViewCache.this.store.storeView(PaywallCacheLogic.INSTANCE.key(this.$identifier, PaywallViewCache.this.deviceHelper.getLocale()), this.$paywallView);
            return Unit.INSTANCE;
        }
    }

    public final void save(PaywallView paywallView, String identifier) {
        Intrinsics.checkNotNullParameter(paywallView, "paywallView");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.singleThreadContext), null, null, new C57821(identifier, paywallView, null), 3, null);
    }

    public final PaywallPurchaseLoadingView acquireLoadingView() {
        KeyEvent.Callback callbackRetrieveView = this.store.retrieveView("LoadingView");
        if (callbackRetrieveView != null) {
            return (PaywallPurchaseLoadingView) callbackRetrieveView;
        }
        LoadingView loadingView = new LoadingView(getCtx(), null, 0, 0, this.loadingColor, 14, null);
        this.store.storeView("LoadingView", loadingView);
        return loadingView;
    }

    public final PaywallShimmerView acquireShimmerView() {
        KeyEvent.Callback callbackRetrieveView = this.store.retrieveView(ShimmerView.TAG);
        if (callbackRetrieveView != null) {
            return (PaywallShimmerView) callbackRetrieveView;
        }
        ShimmerView shimmerView = new ShimmerView(getCtx(), null, 2, null);
        this.store.storeView(ShimmerView.TAG, shimmerView);
        return shimmerView;
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.manager.PaywallViewCache$getPaywallView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaywallViewCache.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/superwall/sdk/paywall/view/PaywallView;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.manager.PaywallViewCache$getPaywallView$1", f = "PaywallViewCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C57791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PaywallView>, Object> {
        final /* synthetic */ String $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C57791(String str, Continuation<? super C57791> continuation) {
            super(2, continuation);
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaywallViewCache.this.new C57791(this.$key, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PaywallView> continuation) {
            return ((C57791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    return (PaywallView) PaywallViewCache.this.store.retrieveView(this.$key);
                } catch (Throwable unused) {
                    return null;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final PaywallView getPaywallView(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (PaywallView) BuildersKt.runBlocking(this.singleThreadContext, new C57791(key, null));
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.manager.PaywallViewCache$removePaywallView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaywallViewCache.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.manager.PaywallViewCache$removePaywallView$1", f = "PaywallViewCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C57811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $identifier;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C57811(String str, Continuation<? super C57811> continuation) {
            super(2, continuation);
            this.$identifier = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaywallViewCache.this.new C57811(this.$identifier, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C57811) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PaywallViewCache.this.store.removeView(PaywallCacheLogic.INSTANCE.key(this.$identifier, PaywallViewCache.this.deviceHelper.getLocale()));
            return Unit.INSTANCE;
        }
    }

    public final void removePaywallView(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.singleThreadContext), null, null, new C57811(identifier, null), 3, null);
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.manager.PaywallViewCache$removeAll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaywallViewCache.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.manager.PaywallViewCache$removeAll$1", f = "PaywallViewCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C57801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C57801(Continuation<? super C57801> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaywallViewCache.this.new C57801(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C57801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Set<Map.Entry<String, View>> setEntrySet = PaywallViewCache.this.store.getViews().entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                PaywallViewCache paywallViewCache = PaywallViewCache.this;
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Object key = ((Map.Entry) it.next()).getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    String str = (String) key;
                    if (!Intrinsics.areEqual(str, paywallViewCache._activePaywallVcKey)) {
                        paywallViewCache.store.removeView(str);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void removeAll() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.singleThreadContext), null, null, new C57801(null), 3, null);
    }
}
