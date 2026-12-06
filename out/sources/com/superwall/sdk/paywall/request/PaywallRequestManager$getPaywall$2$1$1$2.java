package com.superwall.sdk.paywall.request;

import com.superwall.sdk.misc.Either;
import com.superwall.sdk.misc.EitherKt;
import com.superwall.sdk.models.paywall.Paywall;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PaywallRequestManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.superwall.sdk.paywall.request.PaywallRequestManager$getPaywall$2$1$1$2", f = "PaywallRequestManager.kt", i = {}, l = {142, 144}, m = "invokeSuspend", n = {}, s = {})
final class PaywallRequestManager$getPaywall$2$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CancellableContinuation<Paywall> $continuation;
    final /* synthetic */ CompletableDeferred<Paywall> $deferredTask;
    final /* synthetic */ boolean $isPreloading;
    final /* synthetic */ PaywallRequest $request;
    final /* synthetic */ String $requestHash;
    int label;
    final /* synthetic */ PaywallRequestManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PaywallRequestManager$getPaywall$2$1$1$2(PaywallRequestManager paywallRequestManager, PaywallRequest paywallRequest, boolean z, String str, CompletableDeferred<Paywall> completableDeferred, CancellableContinuation<? super Paywall> cancellableContinuation, Continuation<? super PaywallRequestManager$getPaywall$2$1$1$2> continuation) {
        super(2, continuation);
        this.this$0 = paywallRequestManager;
        this.$request = paywallRequest;
        this.$isPreloading = z;
        this.$requestHash = str;
        this.$deferredTask = completableDeferred;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaywallRequestManager$getPaywall$2$1$1$2(this.this$0, this.$request, this.$isPreloading, this.$requestHash, this.$deferredTask, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaywallRequestManager$getPaywall$2$1$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r11 == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            this.this$0.activeTasks.remove(this.$requestHash);
            this.$deferredTask.completeExceptionally(th);
            CancellableContinuation<Paywall> cancellableContinuation = this.$continuation;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m15024constructorimpl(ResultKt.createFailure(th)));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getRawPaywall(this.$request, this.$isPreloading, this);
            if (obj == coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final PaywallRequestManager paywallRequestManager = this.this$0;
            final String str = this.$requestHash;
            final CompletableDeferred<Paywall> completableDeferred = this.$deferredTask;
            final CancellableContinuation<Paywall> cancellableContinuation2 = this.$continuation;
            EitherKt.onError((Either) obj, new Function1<?, Unit>() { // from class: com.superwall.sdk.paywall.request.PaywallRequestManager$getPaywall$2$1$1$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object obj2) {
                    invoke((Throwable) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(Throwable error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    paywallRequestManager.activeTasks.remove(str);
                    completableDeferred.completeExceptionally(error);
                    CancellableContinuation<Paywall> cancellableContinuation3 = cancellableContinuation2;
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuation3.resumeWith(Result.m15024constructorimpl(ResultKt.createFailure(error)));
                }
            });
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 2;
        obj = EitherKt.then((Either) obj, new AnonymousClass1(this.this$0, this.$request, this.$requestHash, this.$deferredTask, this.$continuation, null), this);
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.request.PaywallRequestManager$getPaywall$2$1$1$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaywallRequestManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/superwall/sdk/models/paywall/Paywall;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.request.PaywallRequestManager$getPaywall$2$1$1$2$1", f = "PaywallRequestManager.kt", i = {1}, l = {145, 146}, m = "invokeSuspend", n = {"finalPaywall"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Paywall, Continuation<? super Unit>, Object> {
        final /* synthetic */ CancellableContinuation<Paywall> $continuation;
        final /* synthetic */ CompletableDeferred<Paywall> $deferredTask;
        final /* synthetic */ PaywallRequest $request;
        final /* synthetic */ String $requestHash;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PaywallRequestManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(PaywallRequestManager paywallRequestManager, PaywallRequest paywallRequest, String str, CompletableDeferred<Paywall> completableDeferred, CancellableContinuation<? super Paywall> cancellableContinuation, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = paywallRequestManager;
            this.$request = paywallRequest;
            this.$requestHash = str;
            this.$deferredTask = completableDeferred;
            this.$continuation = cancellableContinuation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$request, this.$requestHash, this.$deferredTask, this.$continuation, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Paywall paywall, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(paywall, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Paywall paywall;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Paywall paywall2 = (Paywall) this.L$0;
                this.label = 1;
                obj = this.this$0.addProducts(paywall2, this.$request, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                paywall = (Paywall) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.$deferredTask.complete(paywall);
                CancellableContinuation<Paywall> cancellableContinuation = this.$continuation;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m15024constructorimpl(paywall));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Paywall paywall3 = (Paywall) obj;
            this.L$0 = paywall3;
            this.label = 2;
            if (this.this$0.saveRequestHash(this.$requestHash, paywall3, this.$request.isDebuggerLaunched(), this) != coroutine_suspended) {
                paywall = paywall3;
                this.$deferredTask.complete(paywall);
                CancellableContinuation<Paywall> cancellableContinuation2 = this.$continuation;
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuation2.resumeWith(Result.m15024constructorimpl(paywall));
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }
}
