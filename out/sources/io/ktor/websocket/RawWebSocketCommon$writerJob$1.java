package io.ktor.websocket;

import io.ktor.util.cio.ChannelWriteException;
import io.ktor.websocket.Frame;
import io.ktor.websocket.RawWebSocketCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: RawWebSocketCommon.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.websocket.RawWebSocketCommon$writerJob$1", f = "RawWebSocketCommon.kt", i = {1, 2}, l = {62, 64, 65, 84, 84, 84, 84}, m = "invokeSuspend", n = {"message", "message"}, s = {"L$0", "L$0"})
final class RawWebSocketCommon$writerJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ RawWebSocketCommon this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RawWebSocketCommon$writerJob$1(RawWebSocketCommon rawWebSocketCommon, Continuation<? super RawWebSocketCommon$writerJob$1> continuation) {
        super(2, continuation);
        this.this$0 = rawWebSocketCommon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RawWebSocketCommon$writerJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RawWebSocketCommon$writerJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bb, code lost:
    
        if (r9.this$0.output.flushAndClose(r9) == r0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0111, code lost:
    
        if (r9.this$0.output.flushAndClose(r9) != r0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0149, code lost:
    
        if (r9.this$0.output.flushAndClose(r9) != r0) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c A[Catch: all -> 0x0033, ChannelWriteException -> 0x0036, TRY_ENTER, TryCatch #3 {ChannelWriteException -> 0x0036, all -> 0x0033, blocks: (B:9:0x0025, B:32:0x008b, B:20:0x003c, B:23:0x0051, B:25:0x0055, B:29:0x0075, B:38:0x00bf, B:40:0x00c3, B:41:0x00ce, B:42:0x00e6, B:34:0x008f, B:12:0x002b, B:13:0x002f), top: B:67:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051 A[Catch: all -> 0x0033, ChannelWriteException -> 0x0036, PHI: r10
      0x0051: PHI (r10v27 java.lang.Object) = (r10v0 java.lang.Object), (r10v34 java.lang.Object) binds: [B:13:0x002f, B:21:0x004d] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {ChannelWriteException -> 0x0036, all -> 0x0033, blocks: (B:9:0x0025, B:32:0x008b, B:20:0x003c, B:23:0x0051, B:25:0x0055, B:29:0x0075, B:38:0x00bf, B:40:0x00c3, B:41:0x00ce, B:42:0x00e6, B:34:0x008f, B:12:0x002b, B:13:0x002f), top: B:67:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055 A[Catch: all -> 0x0033, ChannelWriteException -> 0x0036, TryCatch #3 {ChannelWriteException -> 0x0036, all -> 0x0033, blocks: (B:9:0x0025, B:32:0x008b, B:20:0x003c, B:23:0x0051, B:25:0x0055, B:29:0x0075, B:38:0x00bf, B:40:0x00c3, B:41:0x00ce, B:42:0x00e6, B:34:0x008f, B:12:0x002b, B:13:0x002f), top: B:67:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b A[Catch: all -> 0x0033, ChannelWriteException -> 0x0036, PHI: r1
      0x008b: PHI (r1v29 java.lang.Object) = (r1v19 java.lang.Object), (r1v34 java.lang.Object) binds: [B:30:0x0087, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {ChannelWriteException -> 0x0036, all -> 0x0033, blocks: (B:9:0x0025, B:32:0x008b, B:20:0x003c, B:23:0x0051, B:25:0x0055, B:29:0x0075, B:38:0x00bf, B:40:0x00c3, B:41:0x00ce, B:42:0x00e6, B:34:0x008f, B:12:0x002b, B:13:0x002f), top: B:67:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008f A[Catch: all -> 0x0033, ChannelWriteException -> 0x0036, TRY_LEAVE, TryCatch #3 {ChannelWriteException -> 0x0036, all -> 0x0033, blocks: (B:9:0x0025, B:32:0x008b, B:20:0x003c, B:23:0x0051, B:25:0x0055, B:29:0x0075, B:38:0x00bf, B:40:0x00c3, B:41:0x00ce, B:42:0x00e6, B:34:0x008f, B:12:0x002b, B:13:0x002f), top: B:67:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf A[Catch: all -> 0x0033, ChannelWriteException -> 0x0036, TRY_ENTER, TryCatch #3 {ChannelWriteException -> 0x0036, all -> 0x0033, blocks: (B:9:0x0025, B:32:0x008b, B:20:0x003c, B:23:0x0051, B:25:0x0055, B:29:0x0075, B:38:0x00bf, B:40:0x00c3, B:41:0x00ce, B:42:0x00e6, B:34:0x008f, B:12:0x002b, B:13:0x002f), top: B:67:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0087 -> B:32:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00c3 -> B:20:0x003c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x014c -> B:51:0x014c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
        } catch (ChannelWriteException e) {
            this.this$0._outgoing.close(ExceptionsKt.CancellationException("Failed to write to WebSocket.", e));
            this.this$0._outgoing.close(ExceptionsKt.CancellationException("WebSocket closed.", null));
            this.L$0 = null;
            this.label = 5;
            coroutine_suspended = coroutine_suspended;
            obj2 = coroutine_suspended;
        } catch (Throwable th) {
            this.this$0._outgoing.close(th);
            this.this$0._outgoing.close(ExceptionsKt.CancellationException("WebSocket closed.", null));
            this.L$0 = null;
            this.label = 6;
            coroutine_suspended = coroutine_suspended;
            obj2 = coroutine_suspended;
        }
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.label = 1;
                obj = this.this$0._outgoing.receive(this);
                if (obj == coroutine_suspended) {
                    obj2 = coroutine_suspended;
                } else if (obj instanceof Frame) {
                    this.L$0 = obj;
                    this.label = 2;
                    if (RawWebSocketCommonKt.writeFrame(this.this$0.output, (Frame) obj, this.this$0.getMasking(), this) == coroutine_suspended) {
                        obj2 = coroutine_suspended;
                    } else {
                        obj3 = obj;
                        this.L$0 = obj3;
                        this.label = 3;
                        if (this.this$0.output.flush(this) != coroutine_suspended) {
                            obj2 = coroutine_suspended;
                        } else if (!(obj3 instanceof Frame.Close)) {
                            SendChannel.DefaultImpls.close$default(this.this$0._outgoing, null, 1, null);
                            this.this$0._outgoing.close(ExceptionsKt.CancellationException("WebSocket closed.", null));
                            this.L$0 = null;
                            this.label = 4;
                            obj2 = coroutine_suspended;
                            break;
                        } else {
                            this.L$0 = null;
                            this.label = 1;
                            obj = this.this$0._outgoing.receive(this);
                            if (obj == coroutine_suspended) {
                            }
                        }
                    }
                } else {
                    if (!(obj instanceof RawWebSocketCommon.FlushRequest)) {
                        throw new IllegalArgumentException("unknown message " + obj);
                    }
                    Boxing.boxBoolean(((RawWebSocketCommon.FlushRequest) obj).complete());
                    this.L$0 = null;
                    this.label = 1;
                    obj = this.this$0._outgoing.receive(this);
                    if (obj == coroutine_suspended) {
                    }
                }
                return obj2;
            case 1:
                ResultKt.throwOnFailure(obj);
                if (obj instanceof Frame) {
                }
                break;
            case 2:
                obj3 = this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = obj3;
                this.label = 3;
                if (this.this$0.output.flush(this) != coroutine_suspended) {
                }
                return obj2;
            case 3:
                obj3 = this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    if (!(obj3 instanceof Frame.Close)) {
                    }
                } catch (Throwable th2) {
                    this.this$0._outgoing.close(ExceptionsKt.CancellationException("WebSocket closed.", null));
                    this.L$0 = th2;
                    this.label = 7;
                    obj2 = coroutine_suspended;
                    if (this.this$0.output.flushAndClose(this) != coroutine_suspended) {
                        throw th2;
                    }
                }
                return obj2;
            case 4:
            case 5:
            case 6:
                ResultKt.throwOnFailure(obj);
                Object objM16569getOrNullimpl = ChannelResult.m16569getOrNullimpl(this.this$0._outgoing.mo16557tryReceivePtdJZtk());
                if (objM16569getOrNullimpl != null) {
                    return Unit.INSTANCE;
                }
                boolean z = objM16569getOrNullimpl instanceof RawWebSocketCommon.FlushRequest;
                coroutine_suspended = z;
                if (z) {
                    Boxing.boxBoolean(((RawWebSocketCommon.FlushRequest) objM16569getOrNullimpl).complete());
                    coroutine_suspended = z;
                }
                Object objM16569getOrNullimpl2 = ChannelResult.m16569getOrNullimpl(this.this$0._outgoing.mo16557tryReceivePtdJZtk());
                if (objM16569getOrNullimpl2 != null) {
                }
                break;
            case 7:
                Throwable th3 = (Throwable) this.L$0;
                ResultKt.throwOnFailure(obj);
                throw th3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
