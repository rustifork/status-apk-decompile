package io.ktor.websocket;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import io.ktor.http.ContentDisposition;
import io.ktor.util.cio.ChannelIOException;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import io.ktor.websocket.CloseReason;
import io.ktor.websocket.DefaultWebSocketSession;
import io.ktor.websocket.Frame;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.io.Sink;
import kotlinx.io.SourcesKt;
import org.slf4j.Logger;

/* JADX INFO: compiled from: DefaultWebSocketSession.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 e2\u00020\u00012\u00020\u0002:\u0001eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\f2\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u001f\u0010\u0014J&\u0010$\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0082@¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010\u0016J\"\u0010.\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010-\u001a\u00020,H\u0082@¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b2\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020 048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020,078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020,078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00109R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001e\u0010?\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020,0A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020,0\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u001e\u0010J\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u001a\u0010L\u001a\u00020K8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR$\u0010T\u001a\u00020&2\u0006\u0010P\u001a\u00020&8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bQ\u0010(\"\u0004\bR\u0010SR$\u0010Y\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR*\u0010\u0005\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010[\u001a\u0004\b\\\u0010V\"\u0004\b]\u0010XR*\u0010\u0006\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010[\u001a\u0004\b^\u0010V\"\u0004\b_\u0010XR\"\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d¨\u0006f"}, d2 = {"Lio/ktor/websocket/DefaultWebSocketSessionImpl;", "Lio/ktor/websocket/DefaultWebSocketSession;", "Lio/ktor/websocket/WebSocketSession;", "raw", "", "pingIntervalMillis", "timeoutMillis", "<init>", "(Lio/ktor/websocket/WebSocketSession;JJ)V", "", "Lio/ktor/websocket/WebSocketExtension;", "negotiatedExtensions", "", "start", "(Ljava/util/List;)V", "", "message", "goingAway", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flush", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "terminate", "()V", "Lkotlinx/coroutines/channels/SendChannel;", "Lio/ktor/websocket/Frame$Ping;", "ponger", "Lkotlinx/coroutines/Job;", "runIncomingProcessor", "(Lkotlinx/coroutines/channels/SendChannel;)Lkotlinx/coroutines/Job;", "runOutgoingProcessor", "()Lkotlinx/coroutines/Job;", "outgoingProcessorLoop", "Lio/ktor/websocket/CloseReason;", "reason", "", "exception", "sendCloseSequence", "(Lio/ktor/websocket/CloseReason;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "tryClose", "()Z", "runOrCancelPinger", "Lkotlinx/io/Sink;", "packet", "Lio/ktor/websocket/Frame;", TypedValues.AttributesType.S_FRAME, "checkMaxFrameSize", "(Lkotlinx/io/Sink;Lio/ktor/websocket/Frame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processIncomingExtensions", "(Lio/ktor/websocket/Frame;)Lio/ktor/websocket/Frame;", "processOutgoingExtensions", "Lio/ktor/websocket/WebSocketSession;", "Lkotlinx/coroutines/CompletableDeferred;", "closeReasonRef", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/coroutines/channels/Channel;", "filtered", "Lkotlinx/coroutines/channels/Channel;", "outgoingToBeProcessed", "Lkotlinx/coroutines/CompletableJob;", "context", "Lkotlinx/coroutines/CompletableJob;", "", "_extensions", "Ljava/util/List;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "getIncoming", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "incoming", "getOutgoing", "()Lkotlinx/coroutines/channels/SendChannel;", "outgoing", "getExtensions", "()Ljava/util/List;", "extensions", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "value", "getMasking", "setMasking", "(Z)V", "masking", "getMaxFrameSize", "()J", "setMaxFrameSize", "(J)V", "maxFrameSize", "newValue", "J", "getPingIntervalMillis", "setPingIntervalMillis", "getTimeoutMillis", "setTimeoutMillis", "Lkotlinx/coroutines/Deferred;", "closeReason", "Lkotlinx/coroutines/Deferred;", "getCloseReason", "()Lkotlinx/coroutines/Deferred;", "Companion", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultWebSocketSessionImpl implements DefaultWebSocketSession, WebSocketSession {
    private final List<WebSocketExtension<?>> _extensions;
    private final Deferred<CloseReason> closeReason;
    private final CompletableDeferred<CloseReason> closeReasonRef;
    private volatile /* synthetic */ int closed;
    private final CompletableJob context;
    private final CoroutineContext coroutineContext;
    private final Channel<Frame> filtered;
    private final Channel<Frame> outgoingToBeProcessed;
    private long pingIntervalMillis;
    volatile /* synthetic */ Object pinger;
    private final WebSocketSession raw;
    private volatile /* synthetic */ int started;
    private long timeoutMillis;
    private static final Frame.Pong EmptyPong = new Frame.Pong(new byte[0], NonDisposableHandle.INSTANCE);
    static final /* synthetic */ AtomicReferenceFieldUpdater pinger$FU = AtomicReferenceFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, Object.class, "pinger");
    private static final /* synthetic */ AtomicIntegerFieldUpdater closed$FU = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "closed");
    private static final /* synthetic */ AtomicIntegerFieldUpdater started$FU = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "started");

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1, reason: invalid class name */
    /* JADX INFO: compiled from: DefaultWebSocketSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.DefaultWebSocketSessionImpl", f = "DefaultWebSocketSession.kt", i = {0}, l = {361}, m = "checkMaxFrameSize", n = {ContentDisposition.Parameters.Size}, s = {"I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultWebSocketSessionImpl.this.checkMaxFrameSize(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DefaultWebSocketSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.DefaultWebSocketSessionImpl", f = "DefaultWebSocketSession.kt", i = {}, l = {286, 290, 300}, m = "outgoingProcessorLoop", n = {}, s = {})
    static final class C63671 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63671(Continuation<? super C63671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultWebSocketSessionImpl.this.outgoingProcessorLoop(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$sendCloseSequence$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DefaultWebSocketSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.DefaultWebSocketSessionImpl", f = "DefaultWebSocketSession.kt", i = {0, 0}, l = {315}, m = "sendCloseSequence", n = {"exception", "reasonToSend"}, s = {"L$0", "L$1"})
    static final class C63701 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63701(Continuation<? super C63701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultWebSocketSessionImpl.this.sendCloseSequence(null, null, this);
        }
    }

    public DefaultWebSocketSessionImpl(WebSocketSession raw, long j, long j2) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        this.raw = raw;
        this.pinger = null;
        CompletableDeferred<CloseReason> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.closeReasonRef = completableDeferredCompletableDeferred$default;
        this.filtered = ChannelKt.Channel$default(8, null, null, 6, null);
        this.outgoingToBeProcessed = ChannelKt.Channel$default(UtilsKt.getOUTGOING_CHANNEL_CAPACITY(), null, null, 6, null);
        this.closed = 0;
        CompletableJob completableJobJob = JobKt.Job((Job) raw.getCoroutineContext().get(Job.INSTANCE));
        this.context = completableJobJob;
        this._extensions = new ArrayList();
        this.started = 0;
        this.coroutineContext = raw.getCoroutineContext().plus(completableJobJob).plus(new CoroutineName("ws-default"));
        this.pingIntervalMillis = j;
        this.timeoutMillis = j2;
        this.closeReason = completableDeferredCompletableDeferred$default;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public Object send(Frame frame, Continuation<? super Unit> continuation) {
        return DefaultWebSocketSession.DefaultImpls.send(this, frame, continuation);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public ReceiveChannel<Frame> getIncoming() {
        return this.filtered;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public SendChannel<Frame> getOutgoing() {
        return this.outgoingToBeProcessed;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public List<WebSocketExtension<?>> getExtensions() {
        return this._extensions;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public boolean getMasking() {
        return this.raw.getMasking();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMasking(boolean z) {
        this.raw.setMasking(z);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public long getMaxFrameSize() {
        return this.raw.getMaxFrameSize();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMaxFrameSize(long j) {
        this.raw.setMaxFrameSize(j);
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public long getPingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void setPingIntervalMillis(long j) {
        this.pingIntervalMillis = j;
        runOrCancelPinger();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public long getTimeoutMillis() {
        return this.timeoutMillis;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void setTimeoutMillis(long j) {
        this.timeoutMillis = j;
        runOrCancelPinger();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public Deferred<CloseReason> getCloseReason() {
        return this.closeReason;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void start(List<? extends WebSocketExtension<?>> negotiatedExtensions) {
        Intrinsics.checkNotNullParameter(negotiatedExtensions, "negotiatedExtensions");
        if (!started$FU.compareAndSet(this, 0, 1)) {
            throw new IllegalStateException(("WebSocket session " + this + " is already started.").toString());
        }
        Logger logger = DefaultWebSocketSessionKt.getLOGGER();
        if (LoggerJvmKt.isTraceEnabled(logger)) {
            logger.trace("Starting default WebSocketSession(" + this + ") with negotiated extensions: " + CollectionsKt.joinToString$default(negotiatedExtensions, null, null, null, 0, null, null, 63, null));
        }
        this._extensions.addAll(negotiatedExtensions);
        runOrCancelPinger();
        DefaultWebSocketSessionImpl defaultWebSocketSessionImpl = this;
        BuildersKt__Builders_commonKt.launch$default(defaultWebSocketSessionImpl, null, null, new AnonymousClass2(runIncomingProcessor(PingPongKt.ponger(defaultWebSocketSessionImpl, getOutgoing())), runOutgoingProcessor(), this, null), 3, null);
    }

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: DefaultWebSocketSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.DefaultWebSocketSessionImpl$start$2", f = "DefaultWebSocketSession.kt", i = {}, l = {165, 166}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Job $incomingJob;
        final /* synthetic */ Job $outgoingJob;
        int label;
        final /* synthetic */ DefaultWebSocketSessionImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Job job, Job job2, DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$incomingJob = job;
            this.$outgoingJob = job2;
            this.this$0 = defaultWebSocketSessionImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$incomingJob, this.$outgoingJob, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
        
            if (r4.$outgoingJob.join(r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$incomingJob.join(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Job.DefaultImpls.cancel$default((Job) this.this$0.context, (CancellationException) null, 1, (Object) null);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 2;
        }
    }

    public static /* synthetic */ Object goingAway$default(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "Server is going down";
        }
        return defaultWebSocketSessionImpl.goingAway(str, continuation);
    }

    public final Object goingAway(String str, Continuation<? super Unit> continuation) {
        Object objSendCloseSequence$default = sendCloseSequence$default(this, new CloseReason(CloseReason.Codes.GOING_AWAY, str), null, continuation, 2, null);
        return objSendCloseSequence$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendCloseSequence$default : Unit.INSTANCE;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public Object flush(Continuation<? super Unit> continuation) {
        Object objFlush = this.raw.flush(continuation);
        return objFlush == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFlush : Unit.INSTANCE;
    }

    @Override // io.ktor.websocket.WebSocketSession
    @Deprecated(level = DeprecationLevel.ERROR, message = "Use cancel() instead.", replaceWith = @ReplaceWith(expression = "cancel()", imports = {"kotlinx.coroutines.cancel"}))
    public void terminate() {
        Job.DefaultImpls.cancel$default((Job) this.context, (CancellationException) null, 1, (Object) null);
        CoroutineScopeKt.cancel$default(this.raw, null, 1, null);
    }

    private final Job runIncomingProcessor(SendChannel<? super Frame.Ping> ponger) {
        return BuildersKt__Builders_commonKt.launch$default(this, DefaultWebSocketSessionKt.IncomingProcessorCoroutineName.plus(Dispatchers.getUnconfined()), null, new C63681(ponger, null), 2, null);
    }

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DefaultWebSocketSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1", f = "DefaultWebSocketSession.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7}, l = {TTAdConstant.LANDING_PAGE_TYPE_CODE, 207, 260, 213, 214, JfifUtil.MARKER_SOI, 231, 246, 260, 260, 260, 260}, m = "invokeSuspend", n = {"$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", TypedValues.AttributesType.S_FRAME, "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$6", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$6", "L$0", "L$1", "L$2", "L$3", "L$6", "L$0", "L$1", "L$2", "L$3", "L$6", "L$8", "L$0", "L$1", "L$2", "L$3", "L$6", "L$0", "L$1", "L$2", "L$3", "L$6"})
    static final class C63681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SendChannel<Frame.Ping> $ponger;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C63681(SendChannel<? super Frame.Ping> sendChannel, Continuation<? super C63681> continuation) {
            super(2, continuation);
            this.$ponger = sendChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C63681 c63681 = DefaultWebSocketSessionImpl.this.new C63681(this.$ponger, continuation);
            c63681.L$0 = obj;
            return c63681;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C63681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:118:0x0424, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close(r31.this$0, new io.ktor.websocket.CloseReason(io.ktor.websocket.CloseReason.Codes.CLOSED_ABNORMALLY, "Connection was closed without close frame"), r31) == r2) goto L153;
         */
        /* JADX WARN: Code restructure failed: missing block: B:134:0x0489, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close(r31.this$0, new io.ktor.websocket.CloseReason(io.ktor.websocket.CloseReason.Codes.CLOSED_ABNORMALLY, "Connection was closed without close frame"), r31) == r2) goto L153;
         */
        /* JADX WARN: Code restructure failed: missing block: B:152:0x0524, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close(r31.this$0, new io.ktor.websocket.CloseReason(io.ktor.websocket.CloseReason.Codes.CLOSED_ABNORMALLY, "Connection was closed without close frame"), r31) == r2) goto L153;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:110:0x03d8 A[Catch: all -> 0x0130, TRY_LEAVE, TryCatch #0 {all -> 0x0130, blocks: (B:9:0x0045, B:107:0x03c7, B:42:0x0184, B:44:0x018c, B:46:0x019c, B:47:0x01bc, B:49:0x01c0, B:51:0x01ca, B:53:0x01d8, B:54:0x01dc, B:57:0x01fb, B:68:0x024d, B:70:0x0251, B:72:0x0257, B:75:0x0272, B:76:0x0276, B:78:0x027a, B:81:0x0295, B:82:0x0299, B:110:0x03d8, B:12:0x006b, B:20:0x00c0, B:23:0x00e6, B:28:0x0103, B:31:0x0129), top: B:156:0x000c }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0179  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x018c A[Catch: all -> 0x0130, TryCatch #0 {all -> 0x0130, blocks: (B:9:0x0045, B:107:0x03c7, B:42:0x0184, B:44:0x018c, B:46:0x019c, B:47:0x01bc, B:49:0x01c0, B:51:0x01ca, B:53:0x01d8, B:54:0x01dc, B:57:0x01fb, B:68:0x024d, B:70:0x0251, B:72:0x0257, B:75:0x0272, B:76:0x0276, B:78:0x027a, B:81:0x0295, B:82:0x0299, B:110:0x03d8, B:12:0x006b, B:20:0x00c0, B:23:0x00e6, B:28:0x0103, B:31:0x0129), top: B:156:0x000c }] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x01fb A[Catch: all -> 0x0130, PHI: r6 r9 r10 r13
          0x01fb: PHI (r6v24 kotlinx.coroutines.channels.ReceiveChannel<io.ktor.websocket.Frame>) = 
          (r6v7 kotlinx.coroutines.channels.ReceiveChannel<io.ktor.websocket.Frame>)
          (r6v27 kotlinx.coroutines.channels.ReceiveChannel<io.ktor.websocket.Frame>)
          (r6v27 kotlinx.coroutines.channels.ReceiveChannel<io.ktor.websocket.Frame>)
         binds: [B:29:0x0106, B:50:0x01c8, B:55:0x01f7] A[DONT_GENERATE, DONT_INLINE]
          0x01fb: PHI (r9v23 kotlin.jvm.internal.Ref$BooleanRef) = 
          (r9v7 kotlin.jvm.internal.Ref$BooleanRef)
          (r9v24 kotlin.jvm.internal.Ref$BooleanRef)
          (r9v24 kotlin.jvm.internal.Ref$BooleanRef)
         binds: [B:29:0x0106, B:50:0x01c8, B:55:0x01f7] A[DONT_GENERATE, DONT_INLINE]
          0x01fb: PHI (r10v24 kotlin.jvm.internal.Ref$ObjectRef) = 
          (r10v7 kotlin.jvm.internal.Ref$ObjectRef)
          (r10v25 kotlin.jvm.internal.Ref$ObjectRef)
          (r10v25 kotlin.jvm.internal.Ref$ObjectRef)
         binds: [B:29:0x0106, B:50:0x01c8, B:55:0x01f7] A[DONT_GENERATE, DONT_INLINE]
          0x01fb: PHI (r13v12 java.lang.Throwable) = (r13v2 java.lang.Throwable), (r13v13 java.lang.Throwable), (r13v13 java.lang.Throwable) binds: [B:29:0x0106, B:50:0x01c8, B:55:0x01f7] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0130, blocks: (B:9:0x0045, B:107:0x03c7, B:42:0x0184, B:44:0x018c, B:46:0x019c, B:47:0x01bc, B:49:0x01c0, B:51:0x01ca, B:53:0x01d8, B:54:0x01dc, B:57:0x01fb, B:68:0x024d, B:70:0x0251, B:72:0x0257, B:75:0x0272, B:76:0x0276, B:78:0x027a, B:81:0x0295, B:82:0x0299, B:110:0x03d8, B:12:0x006b, B:20:0x00c0, B:23:0x00e6, B:28:0x0103, B:31:0x0129), top: B:156:0x000c }] */
        /* JADX WARN: Removed duplicated region for block: B:61:0x020f  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0223  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x02ca A[Catch: all -> 0x0099, TryCatch #3 {all -> 0x0099, blocks: (B:86:0x02c4, B:88:0x02ca, B:90:0x02ce, B:91:0x02d0, B:93:0x02d4, B:94:0x02da, B:95:0x02fc, B:97:0x0300, B:103:0x0338, B:15:0x0094), top: B:159:0x0094 }] */
        /* JADX WARN: Removed duplicated region for block: B:95:0x02fc A[Catch: all -> 0x0099, TryCatch #3 {all -> 0x0099, blocks: (B:86:0x02c4, B:88:0x02ca, B:90:0x02ce, B:91:0x02d0, B:93:0x02d4, B:94:0x02da, B:95:0x02fc, B:97:0x0300, B:103:0x0338, B:15:0x0094), top: B:159:0x0094 }] */
        /* JADX WARN: Type inference failed for: r0v101 */
        /* JADX WARN: Type inference failed for: r0v49, types: [T, io.ktor.websocket.Frame] */
        /* JADX WARN: Type inference failed for: r0v85 */
        /* JADX WARN: Type inference failed for: r4v31, types: [T, kotlinx.io.Sink] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x03bd -> B:10:0x0048). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0255 -> B:108:0x03c9). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            Ref.ObjectRef objectRef;
            Ref.BooleanRef booleanRef;
            ReceiveChannel<Frame> receiveChannel;
            CoroutineScope coroutineScope;
            Ref.ObjectRef objectRef2;
            ReceiveChannel<Frame> incoming;
            DefaultWebSocketSessionImpl defaultWebSocketSessionImpl;
            SendChannel sendChannel;
            ChannelIterator<Frame> it;
            Throwable th2;
            ChannelIterator<Frame> channelIterator;
            ReceiveChannel<Frame> receiveChannel2;
            SendChannel sendChannel2;
            Ref.ObjectRef objectRef3;
            CoroutineScope coroutineScope2;
            Object objHasNext;
            ChannelIterator<Frame> channelIterator2;
            SendChannel sendChannel3;
            DefaultWebSocketSessionImpl defaultWebSocketSessionImpl2;
            Ref.BooleanRef booleanRef2;
            Ref.ObjectRef objectRef4;
            Ref.ObjectRef objectRef5;
            CoroutineScope coroutineScope3;
            ChannelIterator<Frame> channelIterator3;
            ReceiveChannel<Frame> receiveChannel3;
            SendChannel sendChannel4;
            Ref.ObjectRef objectRef6;
            CoroutineScope coroutineScope4;
            ?? r0;
            Sink sink;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = 1;
            Throwable th3 = null;
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        coroutineScope = (CoroutineScope) this.L$0;
                        objectRef2 = new Ref.ObjectRef();
                        objectRef = new Ref.ObjectRef();
                        booleanRef = new Ref.BooleanRef();
                        try {
                            incoming = DefaultWebSocketSessionImpl.this.raw.getIncoming();
                            defaultWebSocketSessionImpl = DefaultWebSocketSessionImpl.this;
                            sendChannel = this.$ponger;
                            try {
                                it = incoming.iterator();
                                th2 = null;
                                this.L$0 = coroutineScope;
                                this.L$1 = objectRef2;
                                this.L$2 = objectRef;
                                this.L$3 = booleanRef;
                                this.L$4 = defaultWebSocketSessionImpl;
                                this.L$5 = sendChannel;
                                this.L$6 = incoming;
                                this.L$7 = it;
                                this.L$8 = th3;
                                this.label = i;
                                objHasNext = it.hasNext(this);
                                break;
                            } catch (Throwable th4) {
                                th = th4;
                                receiveChannel = incoming;
                                try {
                                    throw th;
                                } catch (Throwable th5) {
                                    ChannelsKt.cancelConsumed(receiveChannel, th);
                                    throw th5;
                                }
                            }
                        } catch (ClosedSendChannelException unused) {
                            SendChannel.DefaultImpls.close$default(this.$ponger, null, 1, null);
                            Sink sink2 = (Sink) objectRef.element;
                            if (sink2 != null) {
                                sink2.close();
                                Unit unit = Unit.INSTANCE;
                            }
                            SendChannel.DefaultImpls.close$default(DefaultWebSocketSessionImpl.this.filtered, null, 1, null);
                            if (!booleanRef.element) {
                                this.L$0 = null;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.L$8 = null;
                                this.label = 10;
                            }
                            break;
                        } catch (Throwable th6) {
                            try {
                                SendChannel.DefaultImpls.close$default(this.$ponger, null, 1, null);
                                DefaultWebSocketSessionImpl.this.filtered.close(th6);
                                SendChannel.DefaultImpls.close$default(this.$ponger, null, 1, null);
                                Sink sink3 = (Sink) objectRef.element;
                                if (sink3 != null) {
                                    sink3.close();
                                    Unit unit2 = Unit.INSTANCE;
                                }
                                SendChannel.DefaultImpls.close$default(DefaultWebSocketSessionImpl.this.filtered, null, 1, null);
                                if (!booleanRef.element) {
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.L$8 = null;
                                    this.label = 11;
                                }
                            } catch (Throwable th7) {
                                SendChannel.DefaultImpls.close$default(this.$ponger, null, 1, null);
                                Sink sink4 = (Sink) objectRef.element;
                                if (sink4 != null) {
                                    sink4.close();
                                    Unit unit3 = Unit.INSTANCE;
                                }
                                SendChannel.DefaultImpls.close$default(DefaultWebSocketSessionImpl.this.filtered, null, 1, null);
                                if (booleanRef.element) {
                                    throw th7;
                                }
                                this.L$0 = th7;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.L$8 = null;
                                this.label = 12;
                                if (WebSocketSessionKt.close(DefaultWebSocketSessionImpl.this, new CloseReason(CloseReason.Codes.CLOSED_ABNORMALLY, "Connection was closed without close frame"), this) != coroutine_suspended) {
                                    throw th7;
                                }
                            }
                            break;
                        }
                        if (objHasNext != coroutine_suspended) {
                            ChannelIterator<Frame> channelIterator4 = it;
                            coroutineScope2 = coroutineScope;
                            channelIterator = channelIterator4;
                            SendChannel sendChannel5 = sendChannel;
                            objectRef3 = objectRef2;
                            receiveChannel2 = incoming;
                            sendChannel2 = sendChannel5;
                            if (((Boolean) objHasNext).booleanValue()) {
                                Unit unit4 = Unit.INSTANCE;
                                ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                SendChannel.DefaultImpls.close$default(this.$ponger, null, 1, null);
                                Sink sink5 = (Sink) objectRef.element;
                                if (sink5 != null) {
                                    sink5.close();
                                    Unit unit5 = Unit.INSTANCE;
                                }
                                SendChannel.DefaultImpls.close$default(DefaultWebSocketSessionImpl.this.filtered, null, 1, null);
                                if (!booleanRef.element) {
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.L$7 = null;
                                    this.label = 9;
                                    break;
                                }
                                return Unit.INSTANCE;
                            }
                            Frame next = channelIterator.next();
                            Logger logger = DefaultWebSocketSessionKt.getLOGGER();
                            if (LoggerJvmKt.isTraceEnabled(logger)) {
                                logger.trace("WebSocketSession(" + coroutineScope2 + ") receiving frame " + next);
                            }
                            if (!(next instanceof Frame.Close)) {
                                if (next instanceof Frame.Pong) {
                                    SendChannel sendChannel6 = (SendChannel) defaultWebSocketSessionImpl.pinger;
                                    if (sendChannel6 != null) {
                                        this.L$0 = coroutineScope2;
                                        this.L$1 = objectRef3;
                                        this.L$2 = objectRef;
                                        this.L$3 = booleanRef;
                                        this.L$4 = defaultWebSocketSessionImpl;
                                        this.L$5 = sendChannel2;
                                        this.L$6 = receiveChannel2;
                                        this.L$7 = channelIterator;
                                        this.label = 4;
                                        if (sendChannel6.send(next, this) != coroutine_suspended) {
                                            Unit unit6 = Unit.INSTANCE;
                                        }
                                    }
                                    CoroutineScope coroutineScope5 = coroutineScope2;
                                    it = channelIterator;
                                    coroutineScope = coroutineScope5;
                                    SendChannel sendChannel7 = sendChannel2;
                                    incoming = receiveChannel2;
                                    objectRef2 = objectRef3;
                                    sendChannel = sendChannel7;
                                } else if (next instanceof Frame.Ping) {
                                    this.L$0 = coroutineScope2;
                                    this.L$1 = objectRef3;
                                    this.L$2 = objectRef;
                                    this.L$3 = booleanRef;
                                    this.L$4 = defaultWebSocketSessionImpl;
                                    this.L$5 = sendChannel2;
                                    this.L$6 = receiveChannel2;
                                    this.L$7 = channelIterator;
                                    this.label = 5;
                                    if (sendChannel2.send(next, this) != coroutine_suspended) {
                                        Unit unit7 = Unit.INSTANCE;
                                        CoroutineScope coroutineScope52 = coroutineScope2;
                                        it = channelIterator;
                                        coroutineScope = coroutineScope52;
                                        SendChannel sendChannel72 = sendChannel2;
                                        incoming = receiveChannel2;
                                        objectRef2 = objectRef3;
                                        sendChannel = sendChannel72;
                                    }
                                } else {
                                    Sink sink6 = (Sink) objectRef.element;
                                    this.L$0 = coroutineScope2;
                                    this.L$1 = objectRef3;
                                    this.L$2 = objectRef;
                                    this.L$3 = booleanRef;
                                    this.L$4 = defaultWebSocketSessionImpl;
                                    this.L$5 = sendChannel2;
                                    this.L$6 = receiveChannel2;
                                    this.L$7 = channelIterator;
                                    this.L$8 = next;
                                    this.label = 6;
                                    if (defaultWebSocketSessionImpl.checkMaxFrameSize(sink6, next, this) != coroutine_suspended) {
                                        th3 = th2;
                                        coroutineScope3 = coroutineScope2;
                                        objectRef5 = objectRef3;
                                        objectRef4 = objectRef;
                                        booleanRef2 = booleanRef;
                                        defaultWebSocketSessionImpl2 = defaultWebSocketSessionImpl;
                                        sendChannel3 = sendChannel2;
                                        incoming = receiveChannel2;
                                        channelIterator2 = channelIterator;
                                        r0 = next;
                                        if (!r0.getFin()) {
                                            if (objectRef5.element == 0) {
                                                objectRef5.element = r0;
                                            }
                                            if (objectRef4.element == 0) {
                                                objectRef4.element = BytePacketBuilderKt.BytePacketBuilder();
                                            }
                                            T t = objectRef4.element;
                                            Intrinsics.checkNotNull(t);
                                            BytePacketBuilderKt.writeFully$default((Sink) t, r0.getData(), 0, 0, 6, null);
                                            Ref.ObjectRef objectRef7 = objectRef5;
                                            it = channelIterator2;
                                            objectRef2 = objectRef7;
                                            Ref.ObjectRef objectRef8 = objectRef4;
                                            sendChannel = sendChannel3;
                                            defaultWebSocketSessionImpl = defaultWebSocketSessionImpl2;
                                            booleanRef = booleanRef2;
                                            objectRef = objectRef8;
                                            coroutineScope = coroutineScope3;
                                            th2 = th3;
                                        } else if (objectRef5.element == 0) {
                                            Channel channel = defaultWebSocketSessionImpl2.filtered;
                                            Frame frameProcessIncomingExtensions = defaultWebSocketSessionImpl2.processIncomingExtensions(r0);
                                            this.L$0 = coroutineScope3;
                                            this.L$1 = objectRef5;
                                            this.L$2 = objectRef4;
                                            this.L$3 = booleanRef2;
                                            this.L$4 = defaultWebSocketSessionImpl2;
                                            this.L$5 = sendChannel3;
                                            this.L$6 = incoming;
                                            this.L$7 = channelIterator2;
                                            this.L$8 = null;
                                            this.label = 7;
                                            if (channel.send(frameProcessIncomingExtensions, this) != coroutine_suspended) {
                                                channelIterator3 = channelIterator2;
                                                receiveChannel3 = incoming;
                                                sendChannel4 = sendChannel3;
                                                defaultWebSocketSessionImpl = defaultWebSocketSessionImpl2;
                                                booleanRef = booleanRef2;
                                                objectRef = objectRef4;
                                                objectRef6 = objectRef5;
                                                coroutineScope4 = coroutineScope3;
                                                CoroutineScope coroutineScope6 = coroutineScope4;
                                                it = channelIterator3;
                                                coroutineScope = coroutineScope6;
                                                SendChannel sendChannel8 = sendChannel4;
                                                incoming = receiveChannel3;
                                                objectRef2 = objectRef6;
                                                sendChannel = sendChannel8;
                                                th2 = th3;
                                            }
                                        } else {
                                            T t2 = objectRef4.element;
                                            Intrinsics.checkNotNull(t2);
                                            BytePacketBuilderKt.writeFully$default((Sink) t2, r0.getData(), 0, 0, 6, null);
                                            Frame.Companion companion = Frame.INSTANCE;
                                            T t3 = objectRef5.element;
                                            Intrinsics.checkNotNull(t3);
                                            FrameType frameType = ((Frame) t3).getFrameType();
                                            T t4 = objectRef4.element;
                                            Intrinsics.checkNotNull(t4);
                                            byte[] byteArray = SourcesKt.readByteArray(BytePacketBuilderKt.build((Sink) t4));
                                            T t5 = objectRef5.element;
                                            Intrinsics.checkNotNull(t5);
                                            boolean rsv1 = ((Frame) t5).getRsv1();
                                            T t6 = objectRef5.element;
                                            Intrinsics.checkNotNull(t6);
                                            boolean rsv2 = ((Frame) t6).getRsv2();
                                            T t7 = objectRef5.element;
                                            Intrinsics.checkNotNull(t7);
                                            Frame frameByType = companion.byType(true, frameType, byteArray, rsv1, rsv2, ((Frame) t7).getRsv3());
                                            objectRef5.element = null;
                                            Channel channel2 = defaultWebSocketSessionImpl2.filtered;
                                            Frame frameProcessIncomingExtensions2 = defaultWebSocketSessionImpl2.processIncomingExtensions(frameByType);
                                            this.L$0 = coroutineScope3;
                                            this.L$1 = objectRef5;
                                            this.L$2 = objectRef4;
                                            this.L$3 = booleanRef2;
                                            this.L$4 = defaultWebSocketSessionImpl2;
                                            this.L$5 = sendChannel3;
                                            this.L$6 = incoming;
                                            this.L$7 = channelIterator2;
                                            this.L$8 = null;
                                            this.label = 8;
                                            if (channel2.send(frameProcessIncomingExtensions2, this) != coroutine_suspended) {
                                                channelIterator = channelIterator2;
                                                receiveChannel2 = incoming;
                                                sendChannel2 = sendChannel3;
                                                defaultWebSocketSessionImpl = defaultWebSocketSessionImpl2;
                                                booleanRef = booleanRef2;
                                                objectRef = objectRef4;
                                                objectRef3 = objectRef5;
                                                coroutineScope2 = coroutineScope3;
                                                th2 = th3;
                                                Unit unit8 = Unit.INSTANCE;
                                                CoroutineScope coroutineScope522 = coroutineScope2;
                                                it = channelIterator;
                                                coroutineScope = coroutineScope522;
                                                SendChannel sendChannel722 = sendChannel2;
                                                incoming = receiveChannel2;
                                                objectRef2 = objectRef3;
                                                sendChannel = sendChannel722;
                                            }
                                        }
                                    }
                                }
                                i = 1;
                                th3 = null;
                                this.L$0 = coroutineScope;
                                this.L$1 = objectRef2;
                                this.L$2 = objectRef;
                                this.L$3 = booleanRef;
                                this.L$4 = defaultWebSocketSessionImpl;
                                this.L$5 = sendChannel;
                                this.L$6 = incoming;
                                this.L$7 = it;
                                this.L$8 = th3;
                                this.label = i;
                                objHasNext = it.hasNext(this);
                                if (objHasNext != coroutine_suspended) {
                                }
                            } else if (!defaultWebSocketSessionImpl.getOutgoing().isClosedForSend()) {
                                SendChannel<Frame> outgoing = defaultWebSocketSessionImpl.getOutgoing();
                                CloseReason reason = FrameCommonKt.readReason((Frame.Close) next);
                                if (reason == null) {
                                    reason = DefaultWebSocketSessionKt.NORMAL_CLOSE;
                                }
                                Frame.Close close = new Frame.Close(reason);
                                this.L$0 = objectRef;
                                this.L$1 = booleanRef;
                                this.L$2 = receiveChannel2;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.L$7 = null;
                                this.label = 2;
                                if (outgoing.send(close, this) != coroutine_suspended) {
                                    booleanRef.element = true;
                                    Unit unit9 = Unit.INSTANCE;
                                    ChannelsKt.cancelConsumed(receiveChannel2, th2);
                                    SendChannel.DefaultImpls.close$default(this.$ponger, null, 1, null);
                                    sink = (Sink) objectRef.element;
                                    if (sink != null) {
                                        sink.close();
                                        Unit unit10 = Unit.INSTANCE;
                                    }
                                    SendChannel.DefaultImpls.close$default(DefaultWebSocketSessionImpl.this.filtered, null, 1, null);
                                    if (!booleanRef.element) {
                                        this.L$0 = unit9;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.L$7 = null;
                                        this.label = 3;
                                        if (WebSocketSessionKt.close(DefaultWebSocketSessionImpl.this, new CloseReason(CloseReason.Codes.CLOSED_ABNORMALLY, "Connection was closed without close frame"), this) == coroutine_suspended) {
                                        }
                                    }
                                    return unit9;
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        channelIterator = (ChannelIterator) this.L$7;
                        receiveChannel2 = (ReceiveChannel) this.L$6;
                        sendChannel2 = (SendChannel) this.L$5;
                        defaultWebSocketSessionImpl = (DefaultWebSocketSessionImpl) this.L$4;
                        booleanRef = (Ref.BooleanRef) this.L$3;
                        objectRef = (Ref.ObjectRef) this.L$2;
                        objectRef3 = (Ref.ObjectRef) this.L$1;
                        coroutineScope2 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objHasNext = obj;
                        th2 = null;
                        if (((Boolean) objHasNext).booleanValue()) {
                        }
                        return coroutine_suspended;
                    case 2:
                        receiveChannel2 = (ReceiveChannel) this.L$2;
                        booleanRef = (Ref.BooleanRef) this.L$1;
                        objectRef = (Ref.ObjectRef) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        th2 = null;
                        booleanRef.element = true;
                        Unit unit92 = Unit.INSTANCE;
                        ChannelsKt.cancelConsumed(receiveChannel2, th2);
                        SendChannel.DefaultImpls.close$default(this.$ponger, null, 1, null);
                        sink = (Sink) objectRef.element;
                        if (sink != null) {
                        }
                        SendChannel.DefaultImpls.close$default(DefaultWebSocketSessionImpl.this.filtered, null, 1, null);
                        if (!booleanRef.element) {
                        }
                        return unit92;
                    case 3:
                        Unit unit11 = (Unit) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        return unit11;
                    case 4:
                        channelIterator = (ChannelIterator) this.L$7;
                        receiveChannel2 = (ReceiveChannel) this.L$6;
                        sendChannel2 = (SendChannel) this.L$5;
                        defaultWebSocketSessionImpl = (DefaultWebSocketSessionImpl) this.L$4;
                        booleanRef = (Ref.BooleanRef) this.L$3;
                        objectRef = (Ref.ObjectRef) this.L$2;
                        objectRef3 = (Ref.ObjectRef) this.L$1;
                        coroutineScope2 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        th2 = null;
                        Unit unit12 = Unit.INSTANCE;
                        CoroutineScope coroutineScope5222 = coroutineScope2;
                        it = channelIterator;
                        coroutineScope = coroutineScope5222;
                        SendChannel sendChannel7222 = sendChannel2;
                        incoming = receiveChannel2;
                        objectRef2 = objectRef3;
                        sendChannel = sendChannel7222;
                        i = 1;
                        th3 = null;
                        this.L$0 = coroutineScope;
                        this.L$1 = objectRef2;
                        this.L$2 = objectRef;
                        this.L$3 = booleanRef;
                        this.L$4 = defaultWebSocketSessionImpl;
                        this.L$5 = sendChannel;
                        this.L$6 = incoming;
                        this.L$7 = it;
                        this.L$8 = th3;
                        this.label = i;
                        objHasNext = it.hasNext(this);
                        if (objHasNext != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    case 5:
                        channelIterator = (ChannelIterator) this.L$7;
                        receiveChannel2 = (ReceiveChannel) this.L$6;
                        sendChannel2 = (SendChannel) this.L$5;
                        defaultWebSocketSessionImpl = (DefaultWebSocketSessionImpl) this.L$4;
                        booleanRef = (Ref.BooleanRef) this.L$3;
                        objectRef = (Ref.ObjectRef) this.L$2;
                        objectRef3 = (Ref.ObjectRef) this.L$1;
                        coroutineScope2 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        th2 = null;
                        Unit unit13 = Unit.INSTANCE;
                        CoroutineScope coroutineScope52222 = coroutineScope2;
                        it = channelIterator;
                        coroutineScope = coroutineScope52222;
                        SendChannel sendChannel72222 = sendChannel2;
                        incoming = receiveChannel2;
                        objectRef2 = objectRef3;
                        sendChannel = sendChannel72222;
                        i = 1;
                        th3 = null;
                        this.L$0 = coroutineScope;
                        this.L$1 = objectRef2;
                        this.L$2 = objectRef;
                        this.L$3 = booleanRef;
                        this.L$4 = defaultWebSocketSessionImpl;
                        this.L$5 = sendChannel;
                        this.L$6 = incoming;
                        this.L$7 = it;
                        this.L$8 = th3;
                        this.label = i;
                        objHasNext = it.hasNext(this);
                        if (objHasNext != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    case 6:
                        Frame frame = (Frame) this.L$8;
                        channelIterator2 = (ChannelIterator) this.L$7;
                        incoming = (ReceiveChannel) this.L$6;
                        sendChannel3 = (SendChannel) this.L$5;
                        defaultWebSocketSessionImpl2 = (DefaultWebSocketSessionImpl) this.L$4;
                        booleanRef2 = (Ref.BooleanRef) this.L$3;
                        objectRef4 = (Ref.ObjectRef) this.L$2;
                        objectRef5 = (Ref.ObjectRef) this.L$1;
                        coroutineScope3 = (CoroutineScope) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            r0 = frame;
                            if (!r0.getFin()) {
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            receiveChannel = incoming;
                            booleanRef = booleanRef2;
                            objectRef = objectRef4;
                            throw th;
                        }
                        break;
                    case 7:
                        channelIterator3 = (ChannelIterator) this.L$7;
                        receiveChannel3 = (ReceiveChannel) this.L$6;
                        sendChannel4 = (SendChannel) this.L$5;
                        defaultWebSocketSessionImpl = (DefaultWebSocketSessionImpl) this.L$4;
                        booleanRef = (Ref.BooleanRef) this.L$3;
                        objectRef = (Ref.ObjectRef) this.L$2;
                        objectRef6 = (Ref.ObjectRef) this.L$1;
                        coroutineScope4 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        CoroutineScope coroutineScope62 = coroutineScope4;
                        it = channelIterator3;
                        coroutineScope = coroutineScope62;
                        SendChannel sendChannel82 = sendChannel4;
                        incoming = receiveChannel3;
                        objectRef2 = objectRef6;
                        sendChannel = sendChannel82;
                        th2 = th3;
                        i = 1;
                        th3 = null;
                        this.L$0 = coroutineScope;
                        this.L$1 = objectRef2;
                        this.L$2 = objectRef;
                        this.L$3 = booleanRef;
                        this.L$4 = defaultWebSocketSessionImpl;
                        this.L$5 = sendChannel;
                        this.L$6 = incoming;
                        this.L$7 = it;
                        this.L$8 = th3;
                        this.label = i;
                        objHasNext = it.hasNext(this);
                        if (objHasNext != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    case 8:
                        channelIterator = (ChannelIterator) this.L$7;
                        receiveChannel2 = (ReceiveChannel) this.L$6;
                        sendChannel2 = (SendChannel) this.L$5;
                        defaultWebSocketSessionImpl = (DefaultWebSocketSessionImpl) this.L$4;
                        booleanRef = (Ref.BooleanRef) this.L$3;
                        objectRef = (Ref.ObjectRef) this.L$2;
                        objectRef3 = (Ref.ObjectRef) this.L$1;
                        coroutineScope2 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        th2 = th3;
                        Unit unit82 = Unit.INSTANCE;
                        CoroutineScope coroutineScope522222 = coroutineScope2;
                        it = channelIterator;
                        coroutineScope = coroutineScope522222;
                        SendChannel sendChannel722222 = sendChannel2;
                        incoming = receiveChannel2;
                        objectRef2 = objectRef3;
                        sendChannel = sendChannel722222;
                        i = 1;
                        th3 = null;
                        this.L$0 = coroutineScope;
                        this.L$1 = objectRef2;
                        this.L$2 = objectRef;
                        this.L$3 = booleanRef;
                        this.L$4 = defaultWebSocketSessionImpl;
                        this.L$5 = sendChannel;
                        this.L$6 = incoming;
                        this.L$7 = it;
                        this.L$8 = th3;
                        this.label = i;
                        objHasNext = it.hasNext(this);
                        if (objHasNext != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    case 9:
                    case 10:
                    case 11:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    case 12:
                        Throwable th9 = (Throwable) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        throw th9;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th10) {
                th = th10;
            }
        }
    }

    private final Job runOutgoingProcessor() {
        return BuildersKt.launch(this, DefaultWebSocketSessionKt.OutgoingProcessorCoroutineName.plus(Dispatchers.getUnconfined()), CoroutineStart.UNDISPATCHED, new C63691(null));
    }

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DefaultWebSocketSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1", f = "DefaultWebSocketSession.kt", i = {}, l = {RotationOptions.ROTATE_270, 281, 281, 281, TiffUtil.TIFF_TAG_ORIENTATION, 281, 281, 278, 281, 281}, m = "invokeSuspend", n = {}, s = {})
    static final class C63691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C63691(Continuation<? super C63691> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DefaultWebSocketSessionImpl.this.new C63691(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C63691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r10.this$0.raw, null, r10, 1, null) != r1) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00a6, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r10.this$0.raw, null, r10, 1, null) == r1) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00c5, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r10.this$0.raw, null, r10, 1, null) != r1) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0100, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r10.this$0.raw, null, r10, 1, null) != r1) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0140, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r10.this$0.raw, null, r10, 1, null) != r1) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x015e, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r10.this$0.raw, null, r10, 1, null) != r1) goto L49;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    try {
                    } catch (ClosedSendChannelException unused) {
                        ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) DefaultWebSocketSessionImpl.this.outgoingToBeProcessed, (CancellationException) null, 1, (Object) null);
                        this.label = 3;
                    } catch (Throwable th) {
                        DefaultWebSocketSessionImpl.this.outgoingToBeProcessed.cancel(ExceptionsKt.CancellationException("Failed to send frame", th));
                        this.label = 8;
                        if (WebSocketSessionKt.closeExceptionally(DefaultWebSocketSessionImpl.this.raw, th, this) != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                } catch (ChannelIOException unused2) {
                    ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) DefaultWebSocketSessionImpl.this.outgoingToBeProcessed, (CancellationException) null, 1, (Object) null);
                    this.label = 7;
                } catch (CancellationException unused3) {
                    this.label = 5;
                    if (DefaultWebSocketSessionImpl.sendCloseSequence$default(DefaultWebSocketSessionImpl.this, new CloseReason(CloseReason.Codes.NORMAL, ""), null, this, 2, null) != coroutine_suspended) {
                        ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) DefaultWebSocketSessionImpl.this.outgoingToBeProcessed, (CancellationException) null, 1, (Object) null);
                        this.label = 6;
                    }
                } catch (ClosedReceiveChannelException unused4) {
                    ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) DefaultWebSocketSessionImpl.this.outgoingToBeProcessed, (CancellationException) null, 1, (Object) null);
                    this.label = 4;
                }
            } catch (Throwable th2) {
                ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) DefaultWebSocketSessionImpl.this.outgoingToBeProcessed, (CancellationException) null, 1, (Object) null);
                this.L$0 = th2;
                this.label = 10;
                if (WebSocketSessionKt.close$default(DefaultWebSocketSessionImpl.this.raw, null, this, 1, null) != coroutine_suspended) {
                    throw th2;
                }
            }
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DefaultWebSocketSessionImpl.this.outgoingProcessorLoop(this) != coroutine_suspended) {
                        ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) DefaultWebSocketSessionImpl.this.outgoingToBeProcessed, (CancellationException) null, 1, (Object) null);
                        this.label = 2;
                        break;
                    }
                    return coroutine_suspended;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) DefaultWebSocketSessionImpl.this.outgoingToBeProcessed, (CancellationException) null, 1, (Object) null);
                    this.label = 2;
                    break;
                case 2:
                case 3:
                case 4:
                case 6:
                case 7:
                case 9:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 5:
                    ResultKt.throwOnFailure(obj);
                    ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) DefaultWebSocketSessionImpl.this.outgoingToBeProcessed, (CancellationException) null, 1, (Object) null);
                    this.label = 6;
                    break;
                case 8:
                    ResultKt.throwOnFailure(obj);
                    ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) DefaultWebSocketSessionImpl.this.outgoingToBeProcessed, (CancellationException) null, 1, (Object) null);
                    this.label = 9;
                    break;
                case 10:
                    Throwable th3 = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw th3;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b1, code lost:
    
        if (sendCloseSequence$default(r12, r7, null, r9, 2, null) == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00d2 -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object outgoingProcessorLoop(Continuation<? super Unit> continuation) {
        C63671 c63671;
        ChannelIterator<Frame> it;
        ChannelIterator<Frame> channelIterator;
        Object objHasNext;
        if (continuation instanceof C63671) {
            c63671 = (C63671) continuation;
            if ((c63671.label & Integer.MIN_VALUE) != 0) {
                c63671.label -= Integer.MIN_VALUE;
            } else {
                c63671 = new C63671(continuation);
            }
        }
        Object obj = c63671.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63671.label;
        if (i != 0) {
            if (i == 1) {
                channelIterator = (ChannelIterator) c63671.L$0;
                ResultKt.throwOnFailure(obj);
                C63671 c636712 = c63671;
                if (!((Boolean) obj).booleanValue()) {
                }
                return Unit.INSTANCE;
            }
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            channelIterator = (ChannelIterator) c63671.L$0;
            ResultKt.throwOnFailure(obj);
            it = channelIterator;
            c63671.L$0 = it;
            c63671.label = 1;
            objHasNext = it.hasNext(c63671);
            if (objHasNext == coroutine_suspended) {
                return coroutine_suspended;
            }
            channelIterator = it;
            obj = objHasNext;
            C63671 c6367122 = c63671;
            if (!((Boolean) obj).booleanValue()) {
                Frame next = channelIterator.next();
                Logger logger = DefaultWebSocketSessionKt.getLOGGER();
                if (LoggerJvmKt.isTraceEnabled(logger)) {
                    logger.trace("Sending " + next + " from session " + this);
                }
                if (next instanceof Frame.Close) {
                    CloseReason reason = FrameCommonKt.readReason((Frame.Close) next);
                    c6367122.L$0 = null;
                    c6367122.label = 2;
                } else {
                    if ((next instanceof Frame.Text) || (next instanceof Frame.Binary)) {
                        next = processOutgoingExtensions(next);
                    }
                    SendChannel<Frame> outgoing = this.raw.getOutgoing();
                    c6367122.L$0 = channelIterator;
                    c6367122.label = 3;
                    if (outgoing.send(next, c6367122) != coroutine_suspended) {
                        c63671 = c6367122;
                        it = channelIterator;
                        c63671.L$0 = it;
                        c63671.label = 1;
                        objHasNext = it.hasNext(c63671);
                        if (objHasNext == coroutine_suspended) {
                        }
                    }
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        it = this.outgoingToBeProcessed.iterator();
        c63671.L$0 = it;
        c63671.label = 1;
        objHasNext = it.hasNext(c63671);
        if (objHasNext == coroutine_suspended) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendCloseSequence(CloseReason closeReason, Throwable th, Continuation<? super Unit> continuation) {
        C63701 c63701;
        if (continuation instanceof C63701) {
            c63701 = (C63701) continuation;
            if ((c63701.label & Integer.MIN_VALUE) != 0) {
                c63701.label -= Integer.MIN_VALUE;
            } else {
                c63701 = new C63701(continuation);
            }
        }
        Object obj = c63701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63701.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!tryClose()) {
                    return Unit.INSTANCE;
                }
                Logger logger = DefaultWebSocketSessionKt.getLOGGER();
                if (LoggerJvmKt.isTraceEnabled(logger)) {
                    logger.trace("Sending Close Sequence for session " + this + " with reason " + closeReason + " and exception " + th);
                }
                this.context.complete();
                if (closeReason == null) {
                    closeReason = new CloseReason(CloseReason.Codes.NORMAL, "");
                }
                runOrCancelPinger();
                if (closeReason.getCode() != CloseReason.Codes.CLOSED_ABNORMALLY.getCode()) {
                    SendChannel<Frame> outgoing = this.raw.getOutgoing();
                    Frame.Close close = new Frame.Close(closeReason);
                    c63701.L$0 = th;
                    c63701.L$1 = closeReason;
                    c63701.label = 1;
                    if (outgoing.send(close, c63701) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeReason = (CloseReason) c63701.L$1;
                th = (Throwable) c63701.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (th != null) {
                this.outgoingToBeProcessed.close(th);
                this.filtered.close(th);
            }
            return Unit.INSTANCE;
        } finally {
            this.closeReasonRef.complete(closeReason);
            if (th != null) {
                this.outgoingToBeProcessed.close(th);
                this.filtered.close(th);
            }
        }
    }

    static /* synthetic */ Object sendCloseSequence$default(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, CloseReason closeReason, Throwable th, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        return defaultWebSocketSessionImpl.sendCloseSequence(closeReason, th, continuation);
    }

    private final boolean tryClose() {
        return closed$FU.compareAndSet(this, 0, 1);
    }

    private final void runOrCancelPinger() {
        long pingIntervalMillis = getPingIntervalMillis();
        SendChannel<Frame.Pong> sendChannelPinger = (this.closed == 0 && pingIntervalMillis > 0) ? PingPongKt.pinger(this, this.raw.getOutgoing(), pingIntervalMillis, getTimeoutMillis(), new DefaultWebSocketSessionImpl$runOrCancelPinger$newPinger$1(this, null)) : null;
        SendChannel sendChannel = (SendChannel) pinger$FU.getAndSet(this, sendChannelPinger);
        if (sendChannel != null) {
            SendChannel.DefaultImpls.close$default(sendChannel, null, 1, null);
        }
        if (sendChannelPinger != null) {
            ChannelResult.m16574isSuccessimpl(sendChannelPinger.mo14942trySendJP2dKIU(EmptyPong));
        }
        if (this.closed == 0 || sendChannelPinger == null) {
            return;
        }
        runOrCancelPinger();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkMaxFrameSize(Sink sink, Frame frame, Continuation<? super Unit> continuation) throws FrameTooBigException {
        AnonymousClass1 anonymousClass1;
        int i;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            int length = frame.getData().length + (sink != null ? BytePacketBuilderKt.getSize(sink) : 0);
            if (length > getMaxFrameSize()) {
                if (sink != null) {
                    sink.close();
                }
                CloseReason closeReason = new CloseReason(CloseReason.Codes.TOO_BIG, "Frame is too big: " + length + ". Max size is " + getMaxFrameSize());
                anonymousClass1.I$0 = length;
                anonymousClass1.label = 1;
                if (WebSocketSessionKt.close(this, closeReason, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = length;
            } else {
                return Unit.INSTANCE;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = anonymousClass1.I$0;
            ResultKt.throwOnFailure(obj);
        }
        throw new FrameTooBigException(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Frame processIncomingExtensions(Frame frame) {
        Iterator<T> it = getExtensions().iterator();
        while (it.hasNext()) {
            frame = ((WebSocketExtension) it.next()).processIncomingFrame(frame);
        }
        return frame;
    }

    private final Frame processOutgoingExtensions(Frame frame) {
        Iterator<T> it = getExtensions().iterator();
        while (it.hasNext()) {
            frame = ((WebSocketExtension) it.next()).processOutgoingFrame(frame);
        }
        return frame;
    }
}
