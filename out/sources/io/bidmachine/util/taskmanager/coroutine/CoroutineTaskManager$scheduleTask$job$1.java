package io.bidmachine.util.taskmanager.coroutine;

import io.bidmachine.util.taskmanager.SuspendCancellableTask;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: CoroutineTaskManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager$scheduleTask$job$1", f = "CoroutineTaskManager.kt", i = {0, 1}, l = {25, 29}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
final class CoroutineTaskManager$scheduleTask$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delayMs;
    final /* synthetic */ Runnable $task;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CoroutineTaskManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoroutineTaskManager$scheduleTask$job$1(long j, Runnable runnable, CoroutineTaskManager coroutineTaskManager, Continuation<? super CoroutineTaskManager$scheduleTask$job$1> continuation) {
        super(2, continuation);
        this.$delayMs = j;
        this.$task = runnable;
        this.this$0 = coroutineTaskManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoroutineTaskManager$scheduleTask$job$1 coroutineTaskManager$scheduleTask$job$1 = new CoroutineTaskManager$scheduleTask$job$1(this.$delayMs, this.$task, this.this$0, continuation);
        coroutineTaskManager$scheduleTask$job$1.L$0 = obj;
        return coroutineTaskManager$scheduleTask$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CoroutineTaskManager$scheduleTask$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:39|(1:(1:(8:6|7|27|28|43|29|30|31)(2:9|10))(2:11|12))(8:14|15|(3:17|(1:19)|25)|28|43|29|30|31)|20|21|(1:23)(1:26)|27|28|43|29|30|31) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (((io.bidmachine.util.taskmanager.SuspendCancellableTask) r9).runSuspend(r3, r8) == r0) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, kotlinx.coroutines.CoroutineScope] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r1 = this.label;
        try {
            if (r1 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                long j = this.$delayMs;
                r1 = coroutineScope;
                if (j > 0) {
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    r1 = coroutineScope;
                    if (DelayKt.delay(j, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                this.this$0.cancelTask(this.$task);
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            }
            if (r1 != 1) {
                if (r1 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Unit unit2 = Unit.INSTANCE;
                this.this$0.cancelTask(this.$task);
                Unit unit3 = Unit.INSTANCE;
                return Unit.INSTANCE;
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            r1 = coroutineScope2;
            Runnable runnable = this.$task;
            if (runnable instanceof SuspendCancellableTask) {
                CoroutineContext coroutineContext = r1.getCoroutineContext();
                this.L$0 = r1;
                this.label = 2;
            } else {
                runnable.run();
            }
            Unit unit22 = Unit.INSTANCE;
            this.this$0.cancelTask(this.$task);
            Unit unit32 = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            try {
                this.this$0.cancelTask(this.$task);
                Unit unit4 = Unit.INSTANCE;
            } catch (Throwable unused) {
            }
        }
    }
}
