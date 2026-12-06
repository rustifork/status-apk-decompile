package io.ktor.websocket;

import io.ktor.websocket.CloseReason;
import io.ktor.websocket.Frame;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: RawWebSocketCommon.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.websocket.RawWebSocketCommon$readerJob$1", f = "RawWebSocketCommon.kt", i = {2, 3}, l = {98, 102, 105, 109}, m = "invokeSuspend", n = {"cause", "cause"}, s = {"L$0", "L$0"})
final class RawWebSocketCommon$readerJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ RawWebSocketCommon this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RawWebSocketCommon$readerJob$1(RawWebSocketCommon rawWebSocketCommon, Continuation<? super RawWebSocketCommon$readerJob$1> continuation) {
        super(2, continuation);
        this.this$0 = rawWebSocketCommon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RawWebSocketCommon$readerJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RawWebSocketCommon$readerJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067 A[Catch: all -> 0x003a, CancellationException -> 0x003c, ProtocolViolationException -> 0x003f, FrameTooBigException -> 0x0042, EOFException | ClosedReceiveChannelException -> 0x00a5, EOFException | ClosedReceiveChannelException -> 0x00a5, PHI: r11
      0x0067: PHI (r11v14 java.lang.Object) = (r11v19 java.lang.Object), (r11v0 java.lang.Object) binds: [B:31:0x0063, B:19:0x0036] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {EOFException | ClosedReceiveChannelException -> 0x00a5, blocks: (B:18:0x0032, B:30:0x0048, B:30:0x0048, B:33:0x0067, B:33:0x0067, B:35:0x0073, B:35:0x0073, B:39:0x0085, B:39:0x0085, B:38:0x007d, B:38:0x007d, B:40:0x0088, B:40:0x0088, B:19:0x0036), top: B:63:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073 A[Catch: all -> 0x003a, CancellationException -> 0x003c, ProtocolViolationException -> 0x003f, FrameTooBigException -> 0x0042, EOFException | ClosedReceiveChannelException -> 0x00a5, EOFException | ClosedReceiveChannelException -> 0x00a5, TryCatch #0 {EOFException | ClosedReceiveChannelException -> 0x00a5, blocks: (B:18:0x0032, B:30:0x0048, B:30:0x0048, B:33:0x0067, B:33:0x0067, B:35:0x0073, B:35:0x0073, B:39:0x0085, B:39:0x0085, B:38:0x007d, B:38:0x007d, B:40:0x0088, B:40:0x0088, B:19:0x0036), top: B:63:0x000b }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0097 -> B:30:0x0048). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ProtocolViolationException protocolViolationException;
        FrameTooBigException frameTooBigException;
        Frame frame;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                } catch (FrameTooBigException e) {
                    this.L$0 = e;
                    this.label = 3;
                    if (this.this$0.getOutgoing().send(new Frame.Close(new CloseReason(CloseReason.Codes.TOO_BIG, e.getMessage())), this) != coroutine_suspended) {
                        frameTooBigException = e;
                    }
                    return coroutine_suspended;
                } catch (CancellationException e2) {
                    this.this$0._incoming.cancel(e2);
                }
            } catch (ProtocolViolationException e3) {
                this.L$0 = e3;
                this.label = 4;
                if (this.this$0.getOutgoing().send(new Frame.Close(new CloseReason(CloseReason.Codes.PROTOCOL_ERROR, e3.getMessage())), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                protocolViolationException = e3;
            } catch (Throwable th) {
                this.this$0._incoming.close(th);
                throw th;
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    frame = (Frame) obj;
                    if (!frame.getFrameType().getControlFrame()) {
                        this.this$0.lastOpcode = frame.getFin() ? 0 : frame.getFrameType().getOpcode();
                    }
                    this.label = 2;
                    if (this.this$0._incoming.send(frame, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 2) {
                    if (i == 3) {
                        frameTooBigException = (FrameTooBigException) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        this.this$0._incoming.close(frameTooBigException);
                        return Unit.INSTANCE;
                    }
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    protocolViolationException = (ProtocolViolationException) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.this$0._incoming.close(protocolViolationException);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            this.label = 1;
            obj = RawWebSocketCommonKt.readFrame(this.this$0.input, this.this$0.getMaxFrameSize(), this.this$0.lastOpcode, this);
            if (obj == coroutine_suspended) {
                frame = (Frame) obj;
                if (!frame.getFrameType().getControlFrame()) {
                }
                this.label = 2;
                if (this.this$0._incoming.send(frame, this) != coroutine_suspended) {
                    this.label = 1;
                    obj = RawWebSocketCommonKt.readFrame(this.this$0.input, this.this$0.getMaxFrameSize(), this.this$0.lastOpcode, this);
                    if (obj == coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        } finally {
            SendChannel.DefaultImpls.close$default(this.this$0._incoming, null, 1, null);
        }
    }
}
