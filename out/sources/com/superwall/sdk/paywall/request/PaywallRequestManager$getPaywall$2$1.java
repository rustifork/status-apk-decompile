package com.superwall.sdk.paywall.request;

import com.moloco.sdk.BidRequest;
import com.superwall.sdk.models.paywall.Paywall;
import com.superwall.sdk.network.device.DeviceInfo;
import com.superwall.sdk.store.abstractions.product.StoreProduct;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: PaywallRequestManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/superwall/sdk/models/paywall/Paywall;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.superwall.sdk.paywall.request.PaywallRequestManager$getPaywall$2$1", f = "PaywallRequestManager.kt", i = {0, 0, 2, 2, 3, 3, 4, 4}, l = {101, 106, BidRequest.SdkBidRequest.Imp.Native.NativeRequest.EventTrackers.EventType.CUSTOM_ACTION_15_VALUE, 117, 435, 168}, m = "invokeSuspend", n = {"requestHash", "paywall", "requestHash", "paywall", "requestHash", "paywall", "requestHash", "paywall"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
final class PaywallRequestManager$getPaywall$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Paywall>, Object> {
    final /* synthetic */ boolean $isPreloading;
    final /* synthetic */ PaywallRequest $request;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    final /* synthetic */ PaywallRequestManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaywallRequestManager$getPaywall$2$1(PaywallRequestManager paywallRequestManager, PaywallRequest paywallRequest, boolean z, Continuation<? super PaywallRequestManager$getPaywall$2$1> continuation) {
        super(2, continuation);
        this.this$0 = paywallRequestManager;
        this.$request = paywallRequest;
        this.$isPreloading = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaywallRequestManager$getPaywall$2$1(this.this$0, this.$request, this.$isPreloading, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Paywall> continuation) {
        return ((PaywallRequestManager$getPaywall$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x02c4, code lost:
    
        if (r2 == r0) goto L99;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0294  */
    /* JADX WARN: Type inference failed for: r2v19, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String strRequestHash;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Object result;
        Ref.ObjectRef objectRef3;
        T t;
        Paywall paywall;
        Object objUpdatePaywall;
        String str;
        Ref.ObjectRef objectRef4;
        boolean z;
        Ref.ObjectRef objectRef5;
        Collection<StoreProduct> collectionValues;
        List listSortedWith;
        Object objUpdatePaywall2;
        T t2;
        T t3;
        Object objUpdatePaywall3;
        T t4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                DeviceInfo deviceInfoMakeDeviceInfo = this.this$0.factory.makeDeviceInfo();
                Map<String, StoreProduct> products = this.$request.getOverrides().getProducts();
                strRequestHash = PaywallLogic.INSTANCE.requestHash(this.$request.getResponseIdentifiers().getPaywallId(), this.$request.getEventData(), deviceInfoMakeDeviceInfo.getLocale(), (products == null || (collectionValues = products.values()) == null || (listSortedWith = CollectionsKt.sortedWith(collectionValues, new Comparator() { // from class: com.superwall.sdk.paywall.request.PaywallRequestManager$getPaywall$2$1$invokeSuspend$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t5, T t6) {
                        return ComparisonsKt.compareValues(((StoreProduct) t5).getProductIdentifier(), ((StoreProduct) t6).getProductIdentifier());
                    }
                })) == null) ? null : CollectionsKt.joinToString$default(listSortedWith, "", null, null, 0, null, new Function1() { // from class: com.superwall.sdk.paywall.request.PaywallRequestManager$getPaywall$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PaywallRequestManager$getPaywall$2$1.invokeSuspend$lambda$1((StoreProduct) obj2);
                    }
                }, 30, null));
                objectRef = new Ref.ObjectRef();
                objectRef.element = this.this$0.paywallsByHash.get(strRequestHash);
                if (objectRef.element == 0 || this.$request.isDebuggerLaunched()) {
                    Deferred deferred = (Deferred) this.this$0.activeTasks.get(strRequestHash);
                    if (deferred == null) {
                        objectRef2 = objectRef;
                        final String str2 = strRequestHash;
                        final PaywallRequestManager paywallRequestManager = this.this$0;
                        PaywallRequest paywallRequest = this.$request;
                        boolean z2 = this.$isPreloading;
                        this.L$0 = str2;
                        this.L$1 = objectRef2;
                        this.L$2 = paywallRequestManager;
                        this.L$3 = paywallRequest;
                        this.L$4 = objectRef2;
                        this.Z$0 = z2;
                        this.label = 5;
                        PaywallRequestManager$getPaywall$2$1 paywallRequestManager$getPaywall$2$1 = this;
                        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(paywallRequestManager$getPaywall$2$1), 1);
                        cancellableContinuationImpl.initCancellability();
                        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                        final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                        paywallRequestManager.activeTasks.put(str2, completableDeferredCompletableDeferred$default);
                        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.superwall.sdk.paywall.request.PaywallRequestManager$getPaywall$2$1$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                invoke2(th);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Throwable th) {
                                paywallRequestManager.activeTasks.remove(str2);
                                Job.DefaultImpls.cancel$default((Job) completableDeferredCompletableDeferred$default, (CancellationException) null, 1, (Object) null);
                            }
                        });
                        BuildersKt__Builders_commonKt.launch$default(paywallRequestManager.ioScope, null, null, new PaywallRequestManager$getPaywall$2$1$1$2(paywallRequestManager, paywallRequest, z2, str2, completableDeferredCompletableDeferred$default, cancellableContinuationImpl2, null), 3, null);
                        result = cancellableContinuationImpl.getResult();
                        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(paywallRequestManager$getPaywall$2$1);
                        }
                        if (result != coroutine_suspended) {
                            objectRef3 = objectRef2;
                            t = result;
                            objectRef2.element = t;
                            paywall = (Paywall) objectRef3.element;
                            if (paywall != null) {
                                throw new IllegalStateException("Paywall should not be null");
                            }
                            if (this.$isPreloading && Intrinsics.areEqual(paywall.getIdentifier(), this.this$0.factory.activePaywallId())) {
                                return paywall;
                            }
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 6;
                            objUpdatePaywall = this.this$0.updatePaywall(paywall, this.$request, this);
                        }
                        break;
                    } else {
                        this.L$0 = strRequestHash;
                        this.L$1 = objectRef;
                        this.L$2 = objectRef;
                        this.label = 3;
                        Object objAwait = deferred.await(this);
                        if (objAwait != coroutine_suspended) {
                            str = strRequestHash;
                            objectRef4 = objectRef;
                            t3 = objAwait;
                            try {
                                objectRef.element = t3;
                                if (this.$isPreloading && Intrinsics.areEqual(((Paywall) objectRef4.element).getIdentifier(), this.this$0.factory.activePaywallId())) {
                                    objectRef = objectRef4;
                                    strRequestHash = str;
                                    return objectRef.element;
                                }
                                this.L$0 = str;
                                this.L$1 = objectRef4;
                                this.L$2 = objectRef4;
                                this.label = 4;
                                objUpdatePaywall3 = this.this$0.updatePaywall((Paywall) objectRef4.element, this.$request, this);
                                if (objUpdatePaywall3 != coroutine_suspended) {
                                    objectRef = objectRef4;
                                    t4 = objUpdatePaywall3;
                                    try {
                                        objectRef4.element = t4;
                                        strRequestHash = str;
                                        return objectRef.element;
                                    } catch (CancellationException unused) {
                                        strRequestHash = str;
                                        objectRef2 = objectRef;
                                        final String str22 = strRequestHash;
                                        final PaywallRequestManager paywallRequestManager2 = this.this$0;
                                        PaywallRequest paywallRequest2 = this.$request;
                                        boolean z22 = this.$isPreloading;
                                        this.L$0 = str22;
                                        this.L$1 = objectRef2;
                                        this.L$2 = paywallRequestManager2;
                                        this.L$3 = paywallRequest2;
                                        this.L$4 = objectRef2;
                                        this.Z$0 = z22;
                                        this.label = 5;
                                        PaywallRequestManager$getPaywall$2$1 paywallRequestManager$getPaywall$2$12 = this;
                                        CancellableContinuationImpl cancellableContinuationImpl3 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(paywallRequestManager$getPaywall$2$12), 1);
                                        cancellableContinuationImpl3.initCancellability();
                                        CancellableContinuationImpl cancellableContinuationImpl22 = cancellableContinuationImpl3;
                                        final CompletableDeferred<Paywall> completableDeferredCompletableDeferred$default2 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                                        paywallRequestManager2.activeTasks.put(str22, completableDeferredCompletableDeferred$default2);
                                        cancellableContinuationImpl22.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.superwall.sdk.paywall.request.PaywallRequestManager$getPaywall$2$1$1$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                                invoke2(th);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(Throwable th) {
                                                paywallRequestManager2.activeTasks.remove(str22);
                                                Job.DefaultImpls.cancel$default((Job) completableDeferredCompletableDeferred$default2, (CancellationException) null, 1, (Object) null);
                                            }
                                        });
                                        BuildersKt__Builders_commonKt.launch$default(paywallRequestManager2.ioScope, null, null, new PaywallRequestManager$getPaywall$2$1$1$2(paywallRequestManager2, paywallRequest2, z22, str22, completableDeferredCompletableDeferred$default2, cancellableContinuationImpl22, null), 3, null);
                                        result = cancellableContinuationImpl3.getResult();
                                        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                        }
                                        if (result != coroutine_suspended) {
                                        }
                                        return coroutine_suspended;
                                    }
                                }
                            } catch (CancellationException unused2) {
                                objectRef = objectRef4;
                                strRequestHash = str;
                                objectRef2 = objectRef;
                                final String str222 = strRequestHash;
                                final PaywallRequestManager paywallRequestManager22 = this.this$0;
                                PaywallRequest paywallRequest22 = this.$request;
                                boolean z222 = this.$isPreloading;
                                this.L$0 = str222;
                                this.L$1 = objectRef2;
                                this.L$2 = paywallRequestManager22;
                                this.L$3 = paywallRequest22;
                                this.L$4 = objectRef2;
                                this.Z$0 = z222;
                                this.label = 5;
                                PaywallRequestManager$getPaywall$2$1 paywallRequestManager$getPaywall$2$122 = this;
                                CancellableContinuationImpl cancellableContinuationImpl32 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(paywallRequestManager$getPaywall$2$122), 1);
                                cancellableContinuationImpl32.initCancellability();
                                CancellableContinuationImpl cancellableContinuationImpl222 = cancellableContinuationImpl32;
                                final CompletableDeferred<Paywall> completableDeferredCompletableDeferred$default22 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                                paywallRequestManager22.activeTasks.put(str222, completableDeferredCompletableDeferred$default22);
                                cancellableContinuationImpl222.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.superwall.sdk.paywall.request.PaywallRequestManager$getPaywall$2$1$1$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                        invoke2(th);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(Throwable th) {
                                        paywallRequestManager22.activeTasks.remove(str222);
                                        Job.DefaultImpls.cancel$default((Job) completableDeferredCompletableDeferred$default22, (CancellationException) null, 1, (Object) null);
                                    }
                                });
                                BuildersKt__Builders_commonKt.launch$default(paywallRequestManager22.ioScope, null, null, new PaywallRequestManager$getPaywall$2$1$1$2(paywallRequestManager22, paywallRequest22, z222, str222, completableDeferredCompletableDeferred$default22, cancellableContinuationImpl222, null), 3, null);
                                result = cancellableContinuationImpl32.getResult();
                                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                }
                                if (result != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            }
                        }
                    }
                } else {
                    if (this.$isPreloading && Intrinsics.areEqual(((Paywall) objectRef.element).getIdentifier(), this.this$0.factory.activePaywallId())) {
                        return objectRef.element;
                    }
                    synchronized (((Paywall) objectRef.element).getProductsLoadingInfo()) {
                        if (((Paywall) objectRef.element).getProductsLoadingInfo().getFailAt() == null || ((Paywall) objectRef.element).getProductIds().isEmpty()) {
                            z = false;
                        } else {
                            ((Paywall) objectRef.element).getProductsLoadingInfo().setFailAt(null);
                            z = true;
                        }
                    }
                    if (z) {
                        this.L$0 = strRequestHash;
                        this.L$1 = objectRef;
                        this.L$2 = objectRef;
                        this.label = 1;
                        Object objAddProducts = this.this$0.addProducts((Paywall) objectRef.element, this.$request, this);
                        if (objAddProducts != coroutine_suspended) {
                            objectRef5 = objectRef;
                            t2 = objAddProducts;
                            objectRef.element = t2;
                            if (((Paywall) objectRef5.element).getProductsLoadingInfo().getFailAt() == null) {
                                this.this$0.paywallsByHash.put(strRequestHash, objectRef5.element);
                            }
                            objectRef = objectRef5;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 2;
                            objUpdatePaywall2 = this.this$0.updatePaywall((Paywall) objectRef.element, this.$request, this);
                            if (objUpdatePaywall2 != coroutine_suspended) {
                                return objUpdatePaywall2;
                            }
                        }
                    } else {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 2;
                        objUpdatePaywall2 = this.this$0.updatePaywall((Paywall) objectRef.element, this.$request, this);
                        if (objUpdatePaywall2 != coroutine_suspended) {
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                Ref.ObjectRef objectRef6 = (Ref.ObjectRef) this.L$2;
                objectRef5 = (Ref.ObjectRef) this.L$1;
                String str3 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                strRequestHash = str3;
                objectRef = objectRef6;
                t2 = obj;
                objectRef.element = t2;
                if (((Paywall) objectRef5.element).getProductsLoadingInfo().getFailAt() == null) {
                }
                objectRef = objectRef5;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                objUpdatePaywall2 = this.this$0.updatePaywall((Paywall) objectRef.element, this.$request, this);
                if (objUpdatePaywall2 != coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 2:
                ResultKt.throwOnFailure(obj);
                return obj;
            case 3:
                Ref.ObjectRef objectRef7 = (Ref.ObjectRef) this.L$2;
                Ref.ObjectRef objectRef8 = (Ref.ObjectRef) this.L$1;
                String str4 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str = str4;
                objectRef4 = objectRef8;
                objectRef = objectRef7;
                t3 = obj;
                objectRef.element = t3;
                if (this.$isPreloading) {
                    objectRef = objectRef4;
                    strRequestHash = str;
                    return objectRef.element;
                }
                this.L$0 = str;
                this.L$1 = objectRef4;
                this.L$2 = objectRef4;
                this.label = 4;
                objUpdatePaywall3 = this.this$0.updatePaywall((Paywall) objectRef4.element, this.$request, this);
                if (objUpdatePaywall3 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 4:
                Ref.ObjectRef objectRef9 = (Ref.ObjectRef) this.L$2;
                objectRef = (Ref.ObjectRef) this.L$1;
                String str5 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str = str5;
                objectRef4 = objectRef9;
                t4 = obj;
                objectRef4.element = t4;
                strRequestHash = str;
                return objectRef.element;
            case 5:
                objectRef2 = (Ref.ObjectRef) this.L$4;
                Ref.ObjectRef objectRef10 = (Ref.ObjectRef) this.L$1;
                ResultKt.throwOnFailure(obj);
                objectRef3 = objectRef10;
                t = obj;
                objectRef2.element = t;
                paywall = (Paywall) objectRef3.element;
                if (paywall != null) {
                }
                break;
            case 6:
                ResultKt.throwOnFailure(obj);
                objUpdatePaywall = obj;
                return (Paywall) objUpdatePaywall;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$1(StoreProduct storeProduct) {
        return storeProduct.getProductIdentifier();
    }
}
