package com.revenuecat.purchases.google.history;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.android.vending.billing.IInAppBillingService;
import com.revenuecat.purchases.LogHandler;
import com.revenuecat.purchases.LogLevel;
import com.revenuecat.purchases.ProductType;
import com.revenuecat.purchases.common.Config;
import com.revenuecat.purchases.common.LogWrapperKt;
import com.revenuecat.purchases.google.ErrorsKt;
import com.revenuecat.purchases.google.history.PurchaseData;
import com.revenuecat.purchases.models.StoreTransaction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: PurchaseHistoryManager.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0001,B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0016J|\u0010\u0018\u001a\u0002H\u0019\"\u0004\b\u0000\u0010\u00192\u0016\b\u0004\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\u0019\u0018\u00010\b0\u001b2\u001c\b\u0004\u0010\u001c\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u0002H\u0019\u0018\u00010\b\u0012\u0004\u0012\u00020\u00140\u001d2\u0006\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\t2\u001e\b\u0004\u0010 \u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00190!\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dH\u0082H¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010(\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010)J\u001e\u0010*\u001a\u00020$2\b\b\u0002\u0010(\u001a\u00020\u000e2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000eH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/revenuecat/purchases/google/history/PurchaseHistoryManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "billingService", "Lcom/android/vending/billing/IInAppBillingService;", "connectDeferred", "Lkotlinx/coroutines/CompletableDeferred;", "", "operationsMutex", "Lkotlinx/coroutines/sync/Mutex;", "queryDeferreds", "", "", "", "Lcom/revenuecat/purchases/models/StoreTransaction;", "serviceConnection", "Landroid/content/ServiceConnection;", "cleanup", "", "connect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disconnect", "getOrExecute", "T", "getDeferred", "Lkotlin/Function0;", "setDeferred", "Lkotlin/Function1;", "debugMessage", "clearOnCompletion", "operation", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseResponse", "Lcom/revenuecat/purchases/google/history/PurchaseHistoryResult;", "response", "Landroid/os/Bundle;", "queryAllPurchaseHistory", "type", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryPurchaseHistory", "continuationToken", "Companion", "purchases_defaultsBc8Release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PurchaseHistoryManager {
    private static final int MAX_PAGINATION_PAGES = 50;
    private IInAppBillingService billingService;
    private CompletableDeferred<Boolean> connectDeferred;
    private final Context context;
    private final Mutex operationsMutex;
    private final Map<String, CompletableDeferred<List<StoreTransaction>>> queryDeferreds;
    private ServiceConnection serviceConnection;

    /* JADX INFO: renamed from: com.revenuecat.purchases.google.history.PurchaseHistoryManager$connect$1, reason: invalid class name */
    /* JADX INFO: compiled from: PurchaseHistoryManager.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.google.history.PurchaseHistoryManager", f = "PurchaseHistoryManager.kt", i = {0, 0, 0, 0, 0, 2, 2, 2, 2, 2, 3, 3, 4, 4}, l = {347, 374, 379, 347, 347}, m = "connect", n = {"this", "this_$iv", "debugMessage$iv", "$this$withLock_u24default$iv$iv", "clearOnCompletion$iv", "this", "this_$iv", "deferred$iv", "$completion$iv", "clearOnCompletion$iv", "this", "$this$withLock_u24default$iv$iv", "this", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$2", "L$0", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PurchaseHistoryManager.this.connect(this);
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.google.history.PurchaseHistoryManager$disconnect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PurchaseHistoryManager.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.google.history.PurchaseHistoryManager", f = "PurchaseHistoryManager.kt", i = {0, 0}, l = {346}, m = "disconnect", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class C53071 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C53071(Continuation<? super C53071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PurchaseHistoryManager.this.disconnect(this);
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.google.history.PurchaseHistoryManager$queryAllPurchaseHistory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PurchaseHistoryManager.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.google.history.PurchaseHistoryManager", f = "PurchaseHistoryManager.kt", i = {0, 0, 0, 0, 0, 2, 2, 2, 3, 3, 3}, l = {355, 382, 355, 355}, m = "queryAllPurchaseHistory", n = {"this", "type", "debugMessage$iv", "$this$withLock_u24default$iv$iv", "clearOnCompletion$iv", "this", "type", "$this$withLock_u24default$iv$iv", "this", "type", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$3", "L$0", "L$1", "L$3"})
    static final class C53081 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C53081(Continuation<? super C53081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PurchaseHistoryManager.this.queryAllPurchaseHistory(null, this);
        }
    }

    public PurchaseHistoryManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.operationsMutex = MutexKt.Mutex$default(false, 1, null);
        this.queryDeferreds = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> Object getOrExecute(Function0<? extends CompletableDeferred<T>> function0, Function1<? super CompletableDeferred<T>, Unit> function1, String str, boolean z, Function1<? super Continuation<? super T>, ? extends Object> function12, Continuation<? super T> continuation) {
        Pair pair;
        Mutex mutex = this.operationsMutex;
        mutex.lock(null, continuation);
        try {
            CompletableDeferred<T> completableDeferredInvoke = function0.invoke();
            if (completableDeferredInvoke != null) {
                CompletableDeferred<T> completableDeferred = completableDeferredInvoke;
                if (completableDeferredInvoke.isCompleted()) {
                    LogLevel logLevel = LogLevel.DEBUG;
                    LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                        String str2 = "[Purchases] - " + logLevel.name();
                        String str3 = str + " (already completed)";
                        currentLogHandler.d(str2, str3);
                        Unit unit = Unit.INSTANCE;
                    }
                } else {
                    LogLevel logLevel2 = LogLevel.DEBUG;
                    LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                        String str4 = "[Purchases] - " + logLevel2.name();
                        currentLogHandler2.d(str4, str);
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
                pair = TuplesKt.to(completableDeferredInvoke, false);
            } else {
                CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                function1.invoke(completableDeferredCompletableDeferred$default);
                pair = TuplesKt.to(completableDeferredCompletableDeferred$default, true);
            }
            mutex.unlock(null);
            CompletableDeferred completableDeferred2 = (CompletableDeferred) pair.component1();
            try {
                if (!((Boolean) pair.component2()).booleanValue()) {
                    return completableDeferred2.await(continuation);
                }
                try {
                    try {
                        Object objInvoke = function12.invoke(continuation);
                        completableDeferred2.complete(objInvoke);
                        if (z) {
                            this.operationsMutex.lock(null, continuation);
                            try {
                                function1.invoke(null);
                                Unit unit3 = Unit.INSTANCE;
                            } finally {
                            }
                        }
                        return objInvoke;
                    } catch (CancellationException e) {
                        Job.DefaultImpls.cancel$default((Job) completableDeferred2, (CancellationException) null, 1, (Object) null);
                        throw e;
                    }
                } catch (Throwable th) {
                    completableDeferred2.completeExceptionally(th);
                    throw th;
                }
            } catch (Throwable th2) {
                if (z) {
                    this.operationsMutex.lock(null, continuation);
                    try {
                        function1.invoke(null);
                        Unit unit4 = Unit.INSTANCE;
                    } finally {
                    }
                }
                throw th2;
            }
        } finally {
        }
    }

    static /* synthetic */ Object getOrExecute$default(PurchaseHistoryManager purchaseHistoryManager, Function0 function0, Function1 function1, String str, boolean z, Function1 function12, Continuation continuation, int i, Object obj) {
        Pair pair;
        if ((i & 8) != 0) {
            z = true;
        }
        Mutex mutex = purchaseHistoryManager.operationsMutex;
        mutex.lock(null, continuation);
        try {
            CompletableDeferred completableDeferred = (CompletableDeferred) function0.invoke();
            if (completableDeferred != null) {
                if (completableDeferred.isCompleted()) {
                    LogLevel logLevel = LogLevel.DEBUG;
                    LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                        currentLogHandler.d("[Purchases] - " + logLevel.name(), str + " (already completed)");
                    }
                } else {
                    LogLevel logLevel2 = LogLevel.DEBUG;
                    LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                        currentLogHandler2.d("[Purchases] - " + logLevel2.name(), str);
                    }
                }
                pair = TuplesKt.to(completableDeferred, false);
            } else {
                CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                function1.invoke(completableDeferredCompletableDeferred$default);
                pair = TuplesKt.to(completableDeferredCompletableDeferred$default, true);
            }
            mutex.unlock(null);
            CompletableDeferred completableDeferred2 = (CompletableDeferred) pair.component1();
            try {
                if (!((Boolean) pair.component2()).booleanValue()) {
                    return completableDeferred2.await(continuation);
                }
                try {
                    try {
                        Object objInvoke = function12.invoke(continuation);
                        completableDeferred2.complete(objInvoke);
                        if (z) {
                            purchaseHistoryManager.operationsMutex.lock(null, continuation);
                            try {
                                function1.invoke(null);
                                Unit unit = Unit.INSTANCE;
                            } finally {
                            }
                        }
                        return objInvoke;
                    } catch (CancellationException e) {
                        Job.DefaultImpls.cancel$default((Job) completableDeferred2, (CancellationException) null, 1, (Object) null);
                        throw e;
                    }
                } catch (Throwable th) {
                    completableDeferred2.completeExceptionally(th);
                    throw th;
                }
            } catch (Throwable th2) {
                if (z) {
                    purchaseHistoryManager.operationsMutex.lock(null, continuation);
                    try {
                        function1.invoke(null);
                        Unit unit2 = Unit.INSTANCE;
                    } finally {
                    }
                }
                throw th2;
            }
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0237 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object connect(Continuation<? super Boolean> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        Throwable th;
        PurchaseHistoryManager purchaseHistoryManager;
        Mutex mutex2;
        String str;
        final PurchaseHistoryManager purchaseHistoryManager2;
        PurchaseHistoryManager purchaseHistoryManager3;
        int i;
        Pair pair;
        CompletableDeferred completableDeferred;
        int i2;
        PurchaseHistoryManager purchaseHistoryManager4;
        Mutex mutex3;
        Object obj;
        PurchaseHistoryManager purchaseHistoryManager5;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        try {
        } catch (Throwable th2) {
            if ("[Purchases] - ERROR" == 0) {
                throw th2;
            }
            mutex = null.operationsMutex;
            anonymousClass1.L$0 = 3;
            anonymousClass1.L$1 = th2;
            anonymousClass1.L$2 = mutex;
            anonymousClass1.L$3 = null;
            anonymousClass1.label = 5;
            if (mutex.lock(null, anonymousClass1) != coroutine_suspended) {
                th = th2;
                purchaseHistoryManager = 3;
            }
            return coroutine_suspended;
        }
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(result);
                mutex2 = this.operationsMutex;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = this;
                str = "Connection already in progress or completed, hooking into existing operation";
                anonymousClass1.L$2 = "Connection already in progress or completed, hooking into existing operation";
                anonymousClass1.L$3 = mutex2;
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                if (mutex2.lock(null, anonymousClass1) != coroutine_suspended) {
                    purchaseHistoryManager2 = this;
                    purchaseHistoryManager3 = purchaseHistoryManager2;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 == 2) {
                    ResultKt.throwOnFailure(result);
                    return result;
                }
                if (i3 != 3) {
                    if (i3 == 4) {
                        mutex3 = (Mutex) anonymousClass1.L$2;
                        obj = anonymousClass1.L$1;
                        purchaseHistoryManager5 = (PurchaseHistoryManager) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(result);
                        try {
                            purchaseHistoryManager5.connectDeferred = null;
                            Unit unit = Unit.INSTANCE;
                            mutex3.unlock(null);
                            return obj;
                        } finally {
                        }
                    }
                    if (i3 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex = (Mutex) anonymousClass1.L$2;
                    th = (Throwable) anonymousClass1.L$1;
                    PurchaseHistoryManager purchaseHistoryManager6 = (PurchaseHistoryManager) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(result);
                    purchaseHistoryManager = purchaseHistoryManager6;
                    try {
                        purchaseHistoryManager.connectDeferred = null;
                        Unit unit2 = Unit.INSTANCE;
                        mutex.unlock(null);
                        throw th;
                    } finally {
                    }
                }
                i2 = anonymousClass1.I$0;
                completableDeferred = (CompletableDeferred) anonymousClass1.L$2;
                purchaseHistoryManager4 = (PurchaseHistoryManager) anonymousClass1.L$1;
                PurchaseHistoryManager purchaseHistoryManager7 = (PurchaseHistoryManager) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(result);
                    purchaseHistoryManager2 = purchaseHistoryManager7;
                    try {
                        completableDeferred.complete(result);
                        if (i2 != 0) {
                            return result;
                        }
                        mutex3 = purchaseHistoryManager4.operationsMutex;
                        anonymousClass1.L$0 = purchaseHistoryManager2;
                        anonymousClass1.L$1 = result;
                        anonymousClass1.L$2 = mutex3;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 4;
                        if (mutex3.lock(null, anonymousClass1) != coroutine_suspended) {
                            obj = result;
                            purchaseHistoryManager5 = purchaseHistoryManager2;
                            purchaseHistoryManager5.connectDeferred = null;
                            Unit unit3 = Unit.INSTANCE;
                            mutex3.unlock(null);
                            return obj;
                        }
                        return coroutine_suspended;
                    } catch (CancellationException e) {
                        e = e;
                        Job.DefaultImpls.cancel$default((Job) completableDeferred, (CancellationException) null, 1, (Object) null);
                        throw e;
                    } catch (Throwable th3) {
                        th = th3;
                        completableDeferred.completeExceptionally(th);
                        throw th;
                    }
                } catch (CancellationException e2) {
                    e = e2;
                    Job.DefaultImpls.cancel$default((Job) completableDeferred, (CancellationException) null, 1, (Object) null);
                    throw e;
                } catch (Throwable th4) {
                    th = th4;
                    completableDeferred.completeExceptionally(th);
                    throw th;
                }
            }
            i = anonymousClass1.I$0;
            mutex2 = (Mutex) anonymousClass1.L$3;
            str = (String) anonymousClass1.L$2;
            purchaseHistoryManager3 = (PurchaseHistoryManager) anonymousClass1.L$1;
            purchaseHistoryManager2 = (PurchaseHistoryManager) anonymousClass1.L$0;
            ResultKt.throwOnFailure(result);
            CompletableDeferred completableDeferred2 = purchaseHistoryManager2.connectDeferred;
            if (completableDeferred2 != null) {
                if (completableDeferred2.isCompleted()) {
                    LogLevel logLevel = LogLevel.DEBUG;
                    LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                        currentLogHandler.d("[Purchases] - " + logLevel.name(), str + " (already completed)");
                    }
                } else {
                    LogLevel logLevel2 = LogLevel.DEBUG;
                    LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                        currentLogHandler2.d("[Purchases] - " + logLevel2.name(), str);
                    }
                }
                pair = TuplesKt.to(completableDeferred2, Boxing.boxBoolean(false));
            } else {
                CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                purchaseHistoryManager2.connectDeferred = completableDeferredCompletableDeferred$default;
                pair = TuplesKt.to(completableDeferredCompletableDeferred$default, Boxing.boxBoolean(true));
            }
            mutex2.unlock(null);
            CompletableDeferred completableDeferred3 = (CompletableDeferred) pair.component1();
            if (!((Boolean) pair.component2()).booleanValue()) {
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 2;
                Object objAwait = completableDeferred3.await(anonymousClass1);
                if (objAwait != coroutine_suspended) {
                    return objAwait;
                }
            } else {
                try {
                    anonymousClass1.L$0 = purchaseHistoryManager2;
                    anonymousClass1.L$1 = purchaseHistoryManager3;
                    anonymousClass1.L$2 = completableDeferred3;
                    anonymousClass1.L$3 = anonymousClass1;
                    anonymousClass1.I$0 = i;
                    anonymousClass1.label = 3;
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass1), 1);
                    cancellableContinuationImpl.initCancellability();
                    final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                    ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.revenuecat.purchases.google.history.PurchaseHistoryManager$connect$4$1$connection$1
                        @Override // android.content.ServiceConnection
                        public void onServiceConnected(ComponentName name, IBinder service) {
                            LogLevel logLevel3 = LogLevel.DEBUG;
                            LogHandler currentLogHandler3 = LogWrapperKt.getCurrentLogHandler();
                            if (Config.INSTANCE.getLogLevel().compareTo(logLevel3) <= 0) {
                                currentLogHandler3.d("[Purchases] - " + logLevel3.name(), "AIDL Billing service connected");
                            }
                            if (cancellableContinuationImpl2.isActive()) {
                                purchaseHistoryManager2.billingService = IInAppBillingService.Stub.asInterface(service);
                                purchaseHistoryManager2.serviceConnection = this;
                                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl2;
                                Result.Companion companion = Result.INSTANCE;
                                cancellableContinuation.resumeWith(Result.m15024constructorimpl(true));
                                return;
                            }
                            LogLevel logLevel4 = LogLevel.DEBUG;
                            LogHandler currentLogHandler4 = LogWrapperKt.getCurrentLogHandler();
                            if (Config.INSTANCE.getLogLevel().compareTo(logLevel4) <= 0) {
                                currentLogHandler4.d("[Purchases] - " + logLevel4.name(), "AIDL Billing service connected after cancellation, cleaning up");
                            }
                            purchaseHistoryManager2.cleanup();
                        }

                        @Override // android.content.ServiceConnection
                        public void onServiceDisconnected(ComponentName name) {
                            LogLevel logLevel3 = LogLevel.DEBUG;
                            LogHandler currentLogHandler3 = LogWrapperKt.getCurrentLogHandler();
                            if (Config.INSTANCE.getLogLevel().compareTo(logLevel3) <= 0) {
                                currentLogHandler3.d("[Purchases] - " + logLevel3.name(), "AIDL Billing service disconnected");
                            }
                            purchaseHistoryManager2.cleanup();
                        }
                    };
                    cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.revenuecat.purchases.google.history.PurchaseHistoryManager$connect$4$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th5) {
                            invoke2(th5);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Throwable th5) {
                            LogLevel logLevel3 = LogLevel.DEBUG;
                            LogHandler currentLogHandler3 = LogWrapperKt.getCurrentLogHandler();
                            if (Config.INSTANCE.getLogLevel().compareTo(logLevel3) <= 0) {
                                currentLogHandler3.d("[Purchases] - " + logLevel3.name(), "Connection cancelled, cleaning up service if needed");
                            }
                            this.this$0.cleanup();
                        }
                    });
                    try {
                        Intent intent = new Intent(BillingConstants.BILLING_SERVICE_ACTION);
                        intent.setPackage("com.android.vending");
                        if (!purchaseHistoryManager2.context.bindService(intent, serviceConnection, 1)) {
                            LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Failed to bind to AIDL billing service", null);
                            Result.Companion companion = Result.INSTANCE;
                            cancellableContinuationImpl2.resumeWith(Result.m15024constructorimpl(ResultKt.createFailure(new Exception("Failed to bind to Google Play billing service"))));
                        }
                    } catch (Throwable th5) {
                        LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Error binding to AIDL billing service", th5);
                        Result.Companion companion2 = Result.INSTANCE;
                        cancellableContinuationImpl2.resumeWith(Result.m15024constructorimpl(ResultKt.createFailure(th5)));
                    }
                    result = cancellableContinuationImpl.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
                    }
                    if (result != coroutine_suspended) {
                        i2 = i;
                        completableDeferred = completableDeferred3;
                        purchaseHistoryManager4 = purchaseHistoryManager3;
                        completableDeferred.complete(result);
                        if (i2 != 0) {
                        }
                    }
                } catch (CancellationException e3) {
                    e = e3;
                    completableDeferred = completableDeferred3;
                    Job.DefaultImpls.cancel$default((Job) completableDeferred, (CancellationException) null, 1, (Object) null);
                    throw e;
                } catch (Throwable th6) {
                    th = th6;
                    completableDeferred = completableDeferred3;
                    completableDeferred.completeExceptionally(th);
                    throw th;
                }
            }
            return coroutine_suspended;
        } finally {
        }
    }

    static /* synthetic */ PurchaseHistoryResult queryPurchaseHistory$default(PurchaseHistoryManager purchaseHistoryManager, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "inapp";
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return purchaseHistoryManager.queryPurchaseHistory(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PurchaseHistoryResult queryPurchaseHistory(String type, String continuationToken) {
        if (this.billingService == null) {
            return new PurchaseHistoryResult(2, CollectionsKt.emptyList(), null);
        }
        try {
            Bundle bundle = new Bundle();
            LogLevel logLevel = LogLevel.DEBUG;
            LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
            if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                currentLogHandler.d("[Purchases] - " + logLevel.name(), "Calling getPurchaseHistory via AIDL with API version 7, type=" + type);
            }
            IInAppBillingService iInAppBillingService = this.billingService;
            Intrinsics.checkNotNull(iInAppBillingService);
            Bundle response = iInAppBillingService.getPurchaseHistory(7, this.context.getPackageName(), type, continuationToken, bundle);
            Intrinsics.checkNotNullExpressionValue(response, "response");
            return parseResponse(response);
        } catch (Throwable th) {
            LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Error querying purchase history via AIDL", th);
            return new PurchaseHistoryResult(6, CollectionsKt.emptyList(), null);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(1:(1:(1:(1:(2:14|15)(5:16|118|102|103|127))(5:17|120|83|84|85))(2:18|19))(1:20))(3:21|(1:24)|100)|114|25|26|112|(3:28|(2:30|(1:32))(2:33|(1:35))|36)(3:40|(1:42)(1:44)|45)|46|113|(2:48|(0)(1:51))(10:116|52|(2:53|(3:124|55|(1:57)(0))(2:58|(2:125|60)(3:61|(1:63)|(1:68)(1:122))))|69|(1:71)(1:72)|73|(2:76|74)|126|77|(2:79|(5:82|120|83|84|85))(1:89))|100) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x030b, code lost:
    
        r4 = r0;
        r3 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0320, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02f1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02f2, code lost:
    
        if (r2 != 0) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02f4, code lost:
    
        r2 = r13.operationsMutex;
        r3.L$0 = r13;
        r3.L$1 = r12;
        r3.L$2 = r0;
        r3.L$3 = r2;
        r3.label = 4;
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0308, code lost:
    
        if (r2.lock(null, r3) != r4) goto L101;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object queryAllPurchaseHistory(String str, Continuation<? super List<StoreTransaction>> continuation) throws Throwable {
        C53081 c53081;
        String str2;
        Mutex mutex;
        String str3;
        PurchaseHistoryManager purchaseHistoryManager;
        int i;
        Mutex mutex2;
        Object obj;
        CompletableDeferred completableDeferred;
        Pair pair;
        ProductType productType;
        Mutex mutex3;
        Object obj2;
        List list;
        PurchaseHistoryManager purchaseHistoryManager2;
        if (continuation instanceof C53081) {
            c53081 = (C53081) continuation;
            if ((c53081.label & Integer.MIN_VALUE) != 0) {
                c53081.label -= Integer.MIN_VALUE;
            } else {
                c53081 = new C53081(continuation);
            }
        }
        Object obj3 = c53081.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c53081.label;
        int i3 = 1;
        Throwable th = null;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj3);
                    str2 = "Query for type " + str + " already in progress, hooking into existing operation";
                    mutex = this.operationsMutex;
                    c53081.L$0 = this;
                    c53081.L$1 = str;
                    c53081.L$2 = str2;
                    c53081.L$3 = mutex;
                    c53081.I$0 = 1;
                    c53081.label = 1;
                    if (mutex.lock(null, c53081) != coroutine_suspended) {
                        str3 = str;
                        purchaseHistoryManager = this;
                        i = 1;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        ResultKt.throwOnFailure(obj3);
                        return obj3;
                    }
                    if (i2 == 3) {
                        Mutex mutex4 = (Mutex) c53081.L$3;
                        list = (List) c53081.L$2;
                        String str4 = (String) c53081.L$1;
                        purchaseHistoryManager2 = (PurchaseHistoryManager) c53081.L$0;
                        ResultKt.throwOnFailure(obj3);
                        mutex3 = mutex4;
                        str3 = str4;
                        obj2 = null;
                        try {
                            purchaseHistoryManager2.queryDeferreds.remove(str3);
                            Unit unit = Unit.INSTANCE;
                            return list;
                        } finally {
                        }
                    }
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Mutex mutex5 = (Mutex) c53081.L$3;
                    Throwable th2 = (Throwable) c53081.L$2;
                    String str5 = (String) c53081.L$1;
                    PurchaseHistoryManager purchaseHistoryManager3 = (PurchaseHistoryManager) c53081.L$0;
                    ResultKt.throwOnFailure(obj3);
                    mutex2 = mutex5;
                    str3 = str5;
                    Object obj4 = null;
                    try {
                        purchaseHistoryManager3.queryDeferreds.remove(str3);
                        Unit unit2 = Unit.INSTANCE;
                        mutex2.unlock(obj4);
                        throw th2;
                    } finally {
                    }
                }
                int i4 = c53081.I$0;
                mutex = (Mutex) c53081.L$3;
                str2 = (String) c53081.L$2;
                str3 = (String) c53081.L$1;
                purchaseHistoryManager = (PurchaseHistoryManager) c53081.L$0;
                ResultKt.throwOnFailure(obj3);
                i = i4;
                if (completableDeferred != null) {
                    if (completableDeferred.isCompleted()) {
                        LogLevel logLevel = LogLevel.DEBUG;
                        LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                        if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                            currentLogHandler.d("[Purchases] - " + logLevel.name(), str2 + " (already completed)");
                        }
                    } else {
                        LogLevel logLevel2 = LogLevel.DEBUG;
                        LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
                        if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                            currentLogHandler2.d("[Purchases] - " + logLevel2.name(), str2);
                        }
                    }
                    pair = TuplesKt.to(completableDeferred, Boxing.boxBoolean(false));
                } else {
                    CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    if (completableDeferredCompletableDeferred$default != null) {
                        purchaseHistoryManager.queryDeferreds.put(str3, completableDeferredCompletableDeferred$default);
                    } else {
                        purchaseHistoryManager.queryDeferreds.remove(str3);
                    }
                    pair = TuplesKt.to(completableDeferredCompletableDeferred$default, Boxing.boxBoolean(true));
                }
                mutex2.unlock(null);
                CompletableDeferred completableDeferred2 = (CompletableDeferred) pair.component1();
                if (!((Boolean) pair.component2()).booleanValue()) {
                    c53081.L$0 = null;
                    c53081.L$1 = null;
                    c53081.L$2 = null;
                    c53081.L$3 = null;
                    c53081.label = 2;
                    Object objAwait = completableDeferred2.await(c53081);
                    if (objAwait != coroutine_suspended) {
                        return objAwait;
                    }
                } else {
                    try {
                        try {
                            ArrayList arrayList = new ArrayList();
                            Ref.IntRef intRef = new Ref.IntRef();
                            String str6 = null;
                            while (true) {
                                if (intRef.element < 50) {
                                    PurchaseHistoryResult purchaseHistoryResultQueryPurchaseHistory = purchaseHistoryManager.queryPurchaseHistory(str3, str6);
                                    if (purchaseHistoryResultQueryPurchaseHistory.isSuccess()) {
                                        arrayList.addAll(purchaseHistoryResultQueryPurchaseHistory.getRecords());
                                        String continuationToken = purchaseHistoryResultQueryPurchaseHistory.getContinuationToken();
                                        intRef.element += i3;
                                        LogLevel logLevel3 = LogLevel.DEBUG;
                                        LogHandler currentLogHandler3 = LogWrapperKt.getCurrentLogHandler();
                                        if (Config.INSTANCE.getLogLevel().compareTo(logLevel3) <= 0) {
                                            currentLogHandler3.d("[Purchases] - " + logLevel3.name(), "Retrieved " + purchaseHistoryResultQueryPurchaseHistory.getRecords().size() + " records from AIDL queryPurchaseHistory (page " + intRef.element + ')');
                                        }
                                        if (continuationToken == null || !JobKt.isActive(c53081.get$context())) {
                                            break;
                                        }
                                        str6 = continuationToken;
                                        i3 = 1;
                                        th = null;
                                    } else {
                                        LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Error querying purchase history through AIDL: " + purchaseHistoryResultQueryPurchaseHistory.getResponseCodeString(), th);
                                        break;
                                    }
                                } else {
                                    LogLevel logLevel4 = LogLevel.WARN;
                                    LogHandler currentLogHandler4 = LogWrapperKt.getCurrentLogHandler();
                                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel4) <= 0) {
                                        currentLogHandler4.w("[Purchases] - " + logLevel4.name(), "Reached maximum pagination limit for AIDL purchase history (50 pages). Will stop querying further pages.");
                                    }
                                }
                            }
                            if (Intrinsics.areEqual(str3, "subs")) {
                                productType = ProductType.SUBS;
                            } else {
                                productType = ProductType.INAPP;
                            }
                            ArrayList arrayList2 = arrayList;
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                arrayList3.add(((PurchaseHistoryRecord) it.next()).toStoreTransaction(productType));
                            }
                            ArrayList arrayList4 = arrayList3;
                            completableDeferred2.complete(arrayList4);
                            if (i == 0) {
                                return arrayList4;
                            }
                            mutex3 = purchaseHistoryManager.operationsMutex;
                            c53081.L$0 = purchaseHistoryManager;
                            c53081.L$1 = str3;
                            c53081.L$2 = arrayList4;
                            c53081.L$3 = mutex3;
                            c53081.label = 3;
                            obj2 = null;
                            if (mutex3.lock(null, c53081) != coroutine_suspended) {
                                list = arrayList4;
                                purchaseHistoryManager2 = purchaseHistoryManager;
                                purchaseHistoryManager2.queryDeferreds.remove(str3);
                                Unit unit3 = Unit.INSTANCE;
                                return list;
                            }
                        } catch (Throwable th3) {
                            completableDeferred2.completeExceptionally(th3);
                            throw th3;
                        }
                    } catch (CancellationException e) {
                        Job.DefaultImpls.cancel$default((Job) completableDeferred2, (CancellationException) null, 1, (Object) null);
                        throw e;
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th4) {
                th = th4;
                obj = null;
                throw th;
            }
            completableDeferred = (CompletableDeferred) purchaseHistoryManager.queryDeferreds.get(str3);
        } catch (Throwable th5) {
            th = th5;
            obj = null;
        }
    }

    public static /* synthetic */ Object queryAllPurchaseHistory$default(PurchaseHistoryManager purchaseHistoryManager, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "inapp";
        }
        return purchaseHistoryManager.queryAllPurchaseHistory(str, continuation);
    }

    private final PurchaseHistoryResult parseResponse(Bundle response) {
        PurchaseHistoryRecord purchaseHistoryRecord;
        int i = response.getInt(BillingConstants.RESPONSE_CODE, -1);
        if (i == 0) {
            ArrayList<String> stringArrayList = response.getStringArrayList(BillingConstants.INAPP_PURCHASE_DATA_LIST);
            if (stringArrayList == null) {
                stringArrayList = new ArrayList<>();
            }
            ArrayList<String> stringArrayList2 = response.getStringArrayList(BillingConstants.INAPP_DATA_SIGNATURE_LIST);
            if (stringArrayList2 == null) {
                stringArrayList2 = new ArrayList<>();
            }
            String string = response.getString(BillingConstants.INAPP_CONTINUATION_TOKEN);
            List<Pair> listZip = CollectionsKt.zip(stringArrayList, stringArrayList2);
            ArrayList arrayList = new ArrayList();
            for (Pair pair : listZip) {
                String purchaseJson = (String) pair.component1();
                String signature = (String) pair.component2();
                PurchaseData.Companion companion = PurchaseData.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(purchaseJson, "purchaseJson");
                PurchaseData purchaseDataFromJson = companion.fromJson(purchaseJson);
                if (purchaseDataFromJson != null) {
                    Intrinsics.checkNotNullExpressionValue(signature, "signature");
                    purchaseHistoryRecord = new PurchaseHistoryRecord(purchaseDataFromJson, signature, purchaseJson);
                } else {
                    LogLevel logLevel = LogLevel.WARN;
                    LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                        currentLogHandler.w("[Purchases] - " + logLevel.name(), "Failed to parse purchase data: " + purchaseJson);
                    }
                    purchaseHistoryRecord = null;
                }
                if (purchaseHistoryRecord != null) {
                    arrayList.add(purchaseHistoryRecord);
                }
            }
            ArrayList arrayList2 = arrayList;
            LogLevel logLevel2 = LogLevel.DEBUG;
            LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
            if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                currentLogHandler2.d("[Purchases] - " + logLevel2.name(), "Parsed " + arrayList2.size() + " purchase history records from AIDL.");
            }
            return new PurchaseHistoryResult(i, arrayList2, string);
        }
        LogLevel logLevel3 = LogLevel.WARN;
        LogHandler currentLogHandler3 = LogWrapperKt.getCurrentLogHandler();
        if (Config.INSTANCE.getLogLevel().compareTo(logLevel3) <= 0) {
            currentLogHandler3.w("[Purchases] - " + logLevel3.name(), "Purchase history query returned non-OK response: " + ErrorsKt.getBillingResponseCodeName(i));
        }
        return new PurchaseHistoryResult(i, CollectionsKt.emptyList(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object disconnect(Continuation<? super Unit> continuation) {
        C53071 c53071;
        PurchaseHistoryManager purchaseHistoryManager;
        Mutex mutex;
        if (continuation instanceof C53071) {
            c53071 = (C53071) continuation;
            if ((c53071.label & Integer.MIN_VALUE) != 0) {
                c53071.label -= Integer.MIN_VALUE;
            } else {
                c53071 = new C53071(continuation);
            }
        }
        Object obj = c53071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c53071.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.operationsMutex;
            c53071.L$0 = this;
            c53071.L$1 = mutex2;
            c53071.label = 1;
            if (mutex2.lock(null, c53071) == coroutine_suspended) {
                return coroutine_suspended;
            }
            purchaseHistoryManager = this;
            mutex = mutex2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = (Mutex) c53071.L$1;
            purchaseHistoryManager = (PurchaseHistoryManager) c53071.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            purchaseHistoryManager.cleanup();
            Unit unit = Unit.INSTANCE;
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanup() {
        CompletableDeferred<Boolean> completableDeferred = this.connectDeferred;
        if (completableDeferred != null) {
            Job.DefaultImpls.cancel$default((Job) completableDeferred, (CancellationException) null, 1, (Object) null);
        }
        Iterator<Map.Entry<String, CompletableDeferred<List<StoreTransaction>>>> it = this.queryDeferreds.entrySet().iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default((Job) it.next().getValue(), (CancellationException) null, 1, (Object) null);
        }
        ServiceConnection serviceConnection = this.serviceConnection;
        if (serviceConnection != null) {
            try {
                this.context.unbindService(serviceConnection);
                LogLevel logLevel = LogLevel.DEBUG;
                LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                    currentLogHandler.d("[Purchases] - " + logLevel.name(), "AIDL Billing service disconnected");
                }
            } catch (Throwable th) {
                LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Error disconnecting from AIDL Billing service", th);
            }
        }
        this.billingService = null;
        this.serviceConnection = null;
        this.connectDeferred = null;
        this.queryDeferreds.clear();
    }
}
