package io.ktor.network.sockets;

import com.appsflyer.AppsFlyerProperties;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.selector.SelectInterest;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.network.sockets.SocketOptions;
import io.ktor.network.util.Timeout;
import io.ktor.network.util.UtilsKt;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperations_jvmKt;
import io.ktor.utils.io.WriterJob;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.pool.ObjectPool;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SocketChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: CIOReader.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aM\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a?\u0010\u0011\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001c\u0010\u0015\u001a\u00020\u0014*\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016\u001a \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteChannel;", AppsFlyerProperties.CHANNEL, "Ljava/nio/channels/ReadableByteChannel;", "nioChannel", "Lio/ktor/network/selector/Selectable;", "selectable", "Lio/ktor/network/selector/SelectorManager;", "selector", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "pool", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "socketOptions", "Lio/ktor/utils/io/WriterJob;", "attachForReadingImpl", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteChannel;Ljava/nio/channels/ReadableByteChannel;Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lio/ktor/utils/io/pool/ObjectPool;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;)Lio/ktor/utils/io/WriterJob;", "attachForReadingDirectImpl", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteChannel;Ljava/nio/channels/ReadableByteChannel;Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;)Lio/ktor/utils/io/WriterJob;", "Lio/ktor/utils/io/ByteWriteChannel;", "", "readFrom", "(Lio/ktor/utils/io/ByteWriteChannel;Ljava/nio/channels/ReadableByteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "selectForRead", "(Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-network"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CIOReaderKt {

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOReaderKt$readFrom$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CIOReader.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.network.sockets.CIOReaderKt", f = "CIOReader.kt", i = {0}, l = {133}, m = "readFrom", n = {"count"}, s = {"L$0"})
    static final class C63201 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63201(Continuation<? super C63201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CIOReaderKt.readFrom(null, null, this);
        }
    }

    public static /* synthetic */ WriterJob attachForReadingImpl$default(CoroutineScope coroutineScope, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, Selectable selectable, SelectorManager selectorManager, ObjectPool objectPool, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, Object obj) {
        if ((i & 32) != 0) {
            tCPClientSocketOptions = null;
        }
        return attachForReadingImpl(coroutineScope, byteChannel, readableByteChannel, selectable, selectorManager, objectPool, tCPClientSocketOptions);
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOReaderKt$attachForReadingImpl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CIOReader.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingImpl$1", f = "CIOReader.kt", i = {0, 0, 1, 1, 2, 2, 2, 3, 3, 3, 4}, l = {42, 44, 42, 44, 55}, m = "invokeSuspend", n = {"timeout", DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, "timeout", DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, "timeout", DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, "$this$withTimeout$iv", "timeout", DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, "$this$withTimeout$iv", "timeout"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0"})
    static final class C63191 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteBuffer $buffer;
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ ReadableByteChannel $nioChannel;
        final /* synthetic */ ObjectPool<ByteBuffer> $pool;
        final /* synthetic */ Selectable $selectable;
        final /* synthetic */ SelectorManager $selector;
        final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C63191(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, Selectable selectable, ByteBuffer byteBuffer, ObjectPool<ByteBuffer> objectPool, ReadableByteChannel readableByteChannel, SelectorManager selectorManager, Continuation<? super C63191> continuation) {
            super(2, continuation);
            this.$socketOptions = tCPClientSocketOptions;
            this.$channel = byteChannel;
            this.$selectable = selectable;
            this.$buffer = byteBuffer;
            this.$pool = objectPool;
            this.$nioChannel = readableByteChannel;
            this.$selector = selectorManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C63191 c63191 = new C63191(this.$socketOptions, this.$channel, this.$selectable, this.$buffer, this.$pool, this.$nioChannel, this.$selector, continuation);
            c63191.L$0 = obj;
            return c63191;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((C63191) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:55:0x0177 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:53:0x016d, B:55:0x0177, B:59:0x01a0, B:63:0x01d0, B:65:0x01d4, B:15:0x004b, B:18:0x0070), top: B:96:0x000e, outer: #2 }] */
        /* JADX WARN: Removed duplicated region for block: B:65:0x01d4 A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #0 {all -> 0x0075, blocks: (B:53:0x016d, B:55:0x0177, B:59:0x01a0, B:63:0x01d0, B:65:0x01d4, B:15:0x004b, B:18:0x0070), top: B:96:0x000e, outer: #2 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0163 -> B:38:0x0102). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01d2 -> B:53:0x016d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x023d -> B:83:0x0240). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 628
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOReaderKt.C63191.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final WriterJob attachForReadingImpl(CoroutineScope coroutineScope, ByteChannel channel, ReadableByteChannel nioChannel, Selectable selectable, SelectorManager selector, ObjectPool<ByteBuffer> pool, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(nioChannel, "nioChannel");
        Intrinsics.checkNotNullParameter(selectable, "selectable");
        Intrinsics.checkNotNullParameter(selector, "selector");
        Intrinsics.checkNotNullParameter(pool, "pool");
        return ByteWriteChannelOperationsKt.writer(coroutineScope, Dispatchers.getIO().plus(new CoroutineName("cio-from-nio-reader")), channel, new C63191(tCPClientSocketOptions, channel, selectable, pool.borrow(), pool, nioChannel, selector, null));
    }

    public static /* synthetic */ WriterJob attachForReadingDirectImpl$default(CoroutineScope coroutineScope, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, Selectable selectable, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, Object obj) {
        if ((i & 16) != 0) {
            tCPClientSocketOptions = null;
        }
        return attachForReadingDirectImpl(coroutineScope, byteChannel, readableByteChannel, selectable, selectorManager, tCPClientSocketOptions);
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: CIOReader.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1", f = "CIOReader.kt", i = {0, 1, 2, 3, 4, 4, 5, 5, 6, 6, 7, 7}, l = {96, 105, 108, 109, 96, 105, 108, 109}, m = "invokeSuspend", n = {"timeout", "timeout", "timeout", "timeout", "timeout", "$this$withTimeout$iv", "timeout", "$this$withTimeout$iv", "timeout", "$this$withTimeout$iv", "timeout", "$this$withTimeout$iv"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ ReadableByteChannel $nioChannel;
        final /* synthetic */ Selectable $selectable;
        final /* synthetic */ SelectorManager $selector;
        final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Selectable selectable, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, SelectorManager selectorManager, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$selectable = selectable;
            this.$socketOptions = tCPClientSocketOptions;
            this.$channel = byteChannel;
            this.$nioChannel = readableByteChannel;
            this.$selector = selectorManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$selectable, this.$socketOptions, this.$channel, this.$nioChannel, this.$selector, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:81:0x022d, code lost:
        
            if (r14 != r0) goto L83;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0236, code lost:
        
            if (((java.lang.Number) r14).intValue() != 0) goto L85;
         */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0135 A[Catch: all -> 0x0279, TryCatch #3 {all -> 0x0279, blocks: (B:86:0x023a, B:41:0x012d, B:43:0x0135, B:45:0x013f, B:49:0x015f, B:51:0x0167, B:53:0x016d, B:56:0x0182, B:59:0x0197, B:62:0x01af, B:65:0x01b9, B:90:0x0246, B:91:0x0249, B:93:0x0251, B:102:0x0278, B:87:0x0240, B:88:0x0243, B:21:0x009f, B:24:0x00b8, B:27:0x00d1, B:30:0x00ea, B:33:0x00f6, B:35:0x0102, B:38:0x010e, B:7:0x002b, B:83:0x0230, B:77:0x0200, B:80:0x0216, B:85:0x0238, B:66:0x01bc, B:70:0x01dc, B:72:0x01e4, B:74:0x01ea, B:10:0x0048, B:13:0x0065, B:16:0x0082), top: B:116:0x0008, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0167 A[Catch: all -> 0x0279, TryCatch #3 {all -> 0x0279, blocks: (B:86:0x023a, B:41:0x012d, B:43:0x0135, B:45:0x013f, B:49:0x015f, B:51:0x0167, B:53:0x016d, B:56:0x0182, B:59:0x0197, B:62:0x01af, B:65:0x01b9, B:90:0x0246, B:91:0x0249, B:93:0x0251, B:102:0x0278, B:87:0x0240, B:88:0x0243, B:21:0x009f, B:24:0x00b8, B:27:0x00d1, B:30:0x00ea, B:33:0x00f6, B:35:0x0102, B:38:0x010e, B:7:0x002b, B:83:0x0230, B:77:0x0200, B:80:0x0216, B:85:0x0238, B:66:0x01bc, B:70:0x01dc, B:72:0x01e4, B:74:0x01ea, B:10:0x0048, B:13:0x0065, B:16:0x0082), top: B:116:0x0008, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x016b  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0195  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0197 A[Catch: all -> 0x0279, PHI: r1 r4 r5 r6 r7
          0x0197: PHI (r1v23 io.ktor.network.selector.SelectorManager) = (r1v12 io.ktor.network.selector.SelectorManager), (r1v24 io.ktor.network.selector.SelectorManager) binds: [B:24:0x00b8, B:57:0x0193] A[DONT_GENERATE, DONT_INLINE]
          0x0197: PHI (r4v20 io.ktor.network.selector.Selectable) = (r4v9 io.ktor.network.selector.Selectable), (r4v21 io.ktor.network.selector.Selectable) binds: [B:24:0x00b8, B:57:0x0193] A[DONT_GENERATE, DONT_INLINE]
          0x0197: PHI (r5v18 java.nio.channels.ReadableByteChannel) = (r5v7 java.nio.channels.ReadableByteChannel), (r5v19 java.nio.channels.ReadableByteChannel) binds: [B:24:0x00b8, B:57:0x0193] A[DONT_GENERATE, DONT_INLINE]
          0x0197: PHI (r6v17 io.ktor.utils.io.ByteChannel) = (r6v6 io.ktor.utils.io.ByteChannel), (r6v18 io.ktor.utils.io.ByteChannel) binds: [B:24:0x00b8, B:57:0x0193] A[DONT_GENERATE, DONT_INLINE]
          0x0197: PHI (r7v18 io.ktor.network.util.Timeout) = (r7v7 io.ktor.network.util.Timeout), (r7v19 io.ktor.network.util.Timeout) binds: [B:24:0x00b8, B:57:0x0193] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0279, blocks: (B:86:0x023a, B:41:0x012d, B:43:0x0135, B:45:0x013f, B:49:0x015f, B:51:0x0167, B:53:0x016d, B:56:0x0182, B:59:0x0197, B:62:0x01af, B:65:0x01b9, B:90:0x0246, B:91:0x0249, B:93:0x0251, B:102:0x0278, B:87:0x0240, B:88:0x0243, B:21:0x009f, B:24:0x00b8, B:27:0x00d1, B:30:0x00ea, B:33:0x00f6, B:35:0x0102, B:38:0x010e, B:7:0x002b, B:83:0x0230, B:77:0x0200, B:80:0x0216, B:85:0x0238, B:66:0x01bc, B:70:0x01dc, B:72:0x01e4, B:74:0x01ea, B:10:0x0048, B:13:0x0065, B:16:0x0082), top: B:116:0x0008, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:61:0x01ad  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x01b7  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x01e4 A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:7:0x002b, B:83:0x0230, B:77:0x0200, B:80:0x0216, B:85:0x0238, B:66:0x01bc, B:70:0x01dc, B:72:0x01e4, B:74:0x01ea, B:10:0x0048, B:13:0x0065, B:16:0x0082), top: B:116:0x0008, outer: #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:73:0x01e8  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0215  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0216 A[Catch: all -> 0x0087, PHI: r1 r4 r5 r6 r7 r8
          0x0216: PHI (r1v29 io.ktor.network.selector.SelectorManager) = (r1v20 io.ktor.network.selector.SelectorManager), (r1v30 io.ktor.network.selector.SelectorManager) binds: [B:10:0x0048, B:78:0x0213] A[DONT_GENERATE, DONT_INLINE]
          0x0216: PHI (r4v24 io.ktor.network.selector.Selectable) = (r4v17 io.ktor.network.selector.Selectable), (r4v25 io.ktor.network.selector.Selectable) binds: [B:10:0x0048, B:78:0x0213] A[DONT_GENERATE, DONT_INLINE]
          0x0216: PHI (r5v24 java.nio.channels.ReadableByteChannel) = (r5v15 java.nio.channels.ReadableByteChannel), (r5v25 java.nio.channels.ReadableByteChannel) binds: [B:10:0x0048, B:78:0x0213] A[DONT_GENERATE, DONT_INLINE]
          0x0216: PHI (r6v28 io.ktor.utils.io.ByteChannel) = (r6v14 io.ktor.utils.io.ByteChannel), (r6v29 io.ktor.utils.io.ByteChannel) binds: [B:10:0x0048, B:78:0x0213] A[DONT_GENERATE, DONT_INLINE]
          0x0216: PHI (r7v24 io.ktor.network.util.Timeout) = (r7v15 io.ktor.network.util.Timeout), (r7v25 io.ktor.network.util.Timeout) binds: [B:10:0x0048, B:78:0x0213] A[DONT_GENERATE, DONT_INLINE]
          0x0216: PHI (r8v15 io.ktor.network.util.Timeout) = (r8v6 io.ktor.network.util.Timeout), (r8v16 io.ktor.network.util.Timeout) binds: [B:10:0x0048, B:78:0x0213] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0087, blocks: (B:7:0x002b, B:83:0x0230, B:77:0x0200, B:80:0x0216, B:85:0x0238, B:66:0x01bc, B:70:0x01dc, B:72:0x01e4, B:74:0x01ea, B:10:0x0048, B:13:0x0065, B:16:0x0082), top: B:116:0x0008, outer: #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0244  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0167 -> B:41:0x012d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x016b -> B:41:0x012d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x01b5 -> B:56:0x0182). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01b7 -> B:41:0x012d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01e4 -> B:85:0x0238). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x01e8 -> B:85:0x0238). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x022d -> B:83:0x0230). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws IOException {
            Timeout timeoutCreateTimeout$default;
            SelectorManager selectorManager;
            Selectable selectable;
            ReadableByteChannel readableByteChannel;
            ByteChannel byteChannel;
            SelectorManager selectorManager2;
            ReadableByteChannel readableByteChannel2;
            ByteChannel byteChannel2;
            Timeout timeout;
            int iIntValue;
            int iIntValue2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            WriterScope writerScope = (WriterScope) this.L$0;
                            this.$selectable.interestOp(SelectInterest.READ, false);
                            SocketOptions.TCPClientSocketOptions tCPClientSocketOptions = this.$socketOptions;
                            timeoutCreateTimeout$default = (tCPClientSocketOptions != null ? Boxing.boxLong(tCPClientSocketOptions.getSocketTimeout()) : null) != null ? UtilsKt.createTimeout$default(writerScope, "reading-direct", this.$socketOptions.getSocketTimeout(), null, new CIOReaderKt$attachForReadingDirectImpl$1$timeout$1(this.$channel, null), 4, null) : null;
                            if (!this.$channel.isClosedForWrite()) {
                                ByteChannel byteChannel3 = this.$channel;
                                ReadableByteChannel readableByteChannel3 = this.$nioChannel;
                                selectable = this.$selectable;
                                SelectorManager selectorManager3 = this.$selector;
                                if (timeoutCreateTimeout$default == null) {
                                    this.L$0 = timeoutCreateTimeout$default;
                                    this.L$1 = byteChannel3;
                                    this.L$2 = readableByteChannel3;
                                    this.L$3 = selectable;
                                    this.L$4 = selectorManager3;
                                    this.L$5 = null;
                                    this.label = 1;
                                    Object from = CIOReaderKt.readFrom(byteChannel3, readableByteChannel3, this);
                                    if (from != coroutine_suspended) {
                                        byteChannel = byteChannel3;
                                        obj = from;
                                        readableByteChannel = readableByteChannel3;
                                        selectorManager = selectorManager3;
                                        iIntValue2 = ((Number) obj).intValue();
                                        if (iIntValue2 == -1) {
                                            byteChannel.close();
                                        } else if (iIntValue2 <= 0) {
                                            this.L$0 = timeoutCreateTimeout$default;
                                            this.L$1 = byteChannel;
                                            this.L$2 = readableByteChannel;
                                            this.L$3 = selectable;
                                            this.L$4 = selectorManager;
                                            this.label = 2;
                                            if (byteChannel.flush(this) != coroutine_suspended) {
                                                this.L$0 = timeoutCreateTimeout$default;
                                                this.L$1 = byteChannel;
                                                this.L$2 = readableByteChannel;
                                                this.L$3 = selectable;
                                                this.L$4 = selectorManager;
                                                this.label = 3;
                                                if (CIOReaderKt.selectForRead(selectable, selectorManager, this) != coroutine_suspended) {
                                                    this.L$0 = timeoutCreateTimeout$default;
                                                    this.L$1 = byteChannel;
                                                    this.L$2 = readableByteChannel;
                                                    this.L$3 = selectable;
                                                    this.L$4 = selectorManager;
                                                    this.label = 4;
                                                    obj = CIOReaderKt.readFrom(byteChannel, readableByteChannel, this);
                                                    if (obj == coroutine_suspended) {
                                                    }
                                                    if (((Number) obj).intValue() != 0) {
                                                    }
                                                    this.L$0 = timeoutCreateTimeout$default;
                                                    this.L$1 = byteChannel;
                                                    this.L$2 = readableByteChannel;
                                                    this.L$3 = selectable;
                                                    this.L$4 = selectorManager;
                                                    this.label = 3;
                                                    if (CIOReaderKt.selectForRead(selectable, selectorManager, this) != coroutine_suspended) {
                                                    }
                                                }
                                            }
                                        }
                                        if (!this.$channel.isClosedForWrite()) {
                                            if (timeoutCreateTimeout$default != null) {
                                                timeoutCreateTimeout$default.finish();
                                            }
                                            Throwable closedCause = this.$channel.getClosedCause();
                                            if (closedCause != null) {
                                                throw closedCause;
                                            }
                                            this.$channel.close();
                                            if (this.$nioChannel instanceof SocketChannel) {
                                                try {
                                                    if (JavaSocketOptionsKt.getJava7NetworkApisAvailable()) {
                                                        ((SocketChannel) this.$nioChannel).shutdownInput();
                                                    } else {
                                                        ((SocketChannel) this.$nioChannel).socket().shutdownInput();
                                                    }
                                                    break;
                                                } catch (ClosedChannelException unused) {
                                                }
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                } else {
                                    timeoutCreateTimeout$default.start();
                                    this.L$0 = timeoutCreateTimeout$default;
                                    this.L$1 = timeoutCreateTimeout$default;
                                    this.L$2 = byteChannel3;
                                    this.L$3 = readableByteChannel3;
                                    this.L$4 = selectable;
                                    this.L$5 = selectorManager3;
                                    this.label = 5;
                                    Object from2 = CIOReaderKt.readFrom(byteChannel3, readableByteChannel3, this);
                                    if (from2 != coroutine_suspended) {
                                        byteChannel2 = byteChannel3;
                                        obj = from2;
                                        readableByteChannel2 = readableByteChannel3;
                                        selectorManager2 = selectorManager3;
                                        timeout = timeoutCreateTimeout$default;
                                        iIntValue = ((Number) obj).intValue();
                                        if (iIntValue == -1) {
                                            byteChannel2.close();
                                        } else if (iIntValue <= 0) {
                                            this.L$0 = timeout;
                                            this.L$1 = timeoutCreateTimeout$default;
                                            this.L$2 = byteChannel2;
                                            this.L$3 = readableByteChannel2;
                                            this.L$4 = selectable;
                                            this.L$5 = selectorManager2;
                                            this.label = 6;
                                            if (byteChannel2.flush(this) != coroutine_suspended) {
                                                this.L$0 = timeout;
                                                this.L$1 = timeoutCreateTimeout$default;
                                                this.L$2 = byteChannel2;
                                                this.L$3 = readableByteChannel2;
                                                this.L$4 = selectable;
                                                this.L$5 = selectorManager2;
                                                this.label = 7;
                                                if (CIOReaderKt.selectForRead(selectable, selectorManager2, this) == coroutine_suspended) {
                                                    this.L$0 = timeout;
                                                    this.L$1 = timeoutCreateTimeout$default;
                                                    this.L$2 = byteChannel2;
                                                    this.L$3 = readableByteChannel2;
                                                    this.L$4 = selectable;
                                                    this.L$5 = selectorManager2;
                                                    this.label = 8;
                                                    obj = CIOReaderKt.readFrom(byteChannel2, readableByteChannel2, this);
                                                    break;
                                                }
                                            }
                                        }
                                        Unit unit = Unit.INSTANCE;
                                        timeoutCreateTimeout$default.stop();
                                        timeoutCreateTimeout$default = timeout;
                                        if (!this.$channel.isClosedForWrite()) {
                                        }
                                    }
                                }
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            selectorManager = (SelectorManager) this.L$4;
                            selectable = (Selectable) this.L$3;
                            readableByteChannel = (ReadableByteChannel) this.L$2;
                            byteChannel = (ByteChannel) this.L$1;
                            timeoutCreateTimeout$default = (Timeout) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            iIntValue2 = ((Number) obj).intValue();
                            if (iIntValue2 == -1) {
                            }
                            if (!this.$channel.isClosedForWrite()) {
                            }
                            break;
                        case 2:
                            selectorManager = (SelectorManager) this.L$4;
                            selectable = (Selectable) this.L$3;
                            readableByteChannel = (ReadableByteChannel) this.L$2;
                            byteChannel = (ByteChannel) this.L$1;
                            timeoutCreateTimeout$default = (Timeout) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            this.L$0 = timeoutCreateTimeout$default;
                            this.L$1 = byteChannel;
                            this.L$2 = readableByteChannel;
                            this.L$3 = selectable;
                            this.L$4 = selectorManager;
                            this.label = 3;
                            if (CIOReaderKt.selectForRead(selectable, selectorManager, this) != coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        case 3:
                            selectorManager = (SelectorManager) this.L$4;
                            selectable = (Selectable) this.L$3;
                            readableByteChannel = (ReadableByteChannel) this.L$2;
                            byteChannel = (ByteChannel) this.L$1;
                            timeoutCreateTimeout$default = (Timeout) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            this.L$0 = timeoutCreateTimeout$default;
                            this.L$1 = byteChannel;
                            this.L$2 = readableByteChannel;
                            this.L$3 = selectable;
                            this.L$4 = selectorManager;
                            this.label = 4;
                            obj = CIOReaderKt.readFrom(byteChannel, readableByteChannel, this);
                            if (obj == coroutine_suspended) {
                            }
                            if (((Number) obj).intValue() != 0) {
                            }
                            this.L$0 = timeoutCreateTimeout$default;
                            this.L$1 = byteChannel;
                            this.L$2 = readableByteChannel;
                            this.L$3 = selectable;
                            this.L$4 = selectorManager;
                            this.label = 3;
                            if (CIOReaderKt.selectForRead(selectable, selectorManager, this) != coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        case 4:
                            selectorManager = (SelectorManager) this.L$4;
                            selectable = (Selectable) this.L$3;
                            readableByteChannel = (ReadableByteChannel) this.L$2;
                            byteChannel = (ByteChannel) this.L$1;
                            timeoutCreateTimeout$default = (Timeout) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            if (((Number) obj).intValue() != 0) {
                            }
                            this.L$0 = timeoutCreateTimeout$default;
                            this.L$1 = byteChannel;
                            this.L$2 = readableByteChannel;
                            this.L$3 = selectable;
                            this.L$4 = selectorManager;
                            this.label = 3;
                            if (CIOReaderKt.selectForRead(selectable, selectorManager, this) != coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        case 5:
                            selectorManager2 = (SelectorManager) this.L$5;
                            selectable = (Selectable) this.L$4;
                            readableByteChannel2 = (ReadableByteChannel) this.L$3;
                            byteChannel2 = (ByteChannel) this.L$2;
                            timeoutCreateTimeout$default = (Timeout) this.L$1;
                            timeout = (Timeout) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            iIntValue = ((Number) obj).intValue();
                            if (iIntValue == -1) {
                            }
                            Unit unit2 = Unit.INSTANCE;
                            timeoutCreateTimeout$default.stop();
                            timeoutCreateTimeout$default = timeout;
                            if (!this.$channel.isClosedForWrite()) {
                            }
                            break;
                        case 6:
                            selectorManager2 = (SelectorManager) this.L$5;
                            selectable = (Selectable) this.L$4;
                            readableByteChannel2 = (ReadableByteChannel) this.L$3;
                            byteChannel2 = (ByteChannel) this.L$2;
                            timeoutCreateTimeout$default = (Timeout) this.L$1;
                            timeout = (Timeout) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            this.L$0 = timeout;
                            this.L$1 = timeoutCreateTimeout$default;
                            this.L$2 = byteChannel2;
                            this.L$3 = readableByteChannel2;
                            this.L$4 = selectable;
                            this.L$5 = selectorManager2;
                            this.label = 7;
                            if (CIOReaderKt.selectForRead(selectable, selectorManager2, this) == coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        case 7:
                            selectorManager2 = (SelectorManager) this.L$5;
                            selectable = (Selectable) this.L$4;
                            readableByteChannel2 = (ReadableByteChannel) this.L$3;
                            byteChannel2 = (ByteChannel) this.L$2;
                            timeoutCreateTimeout$default = (Timeout) this.L$1;
                            timeout = (Timeout) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            this.L$0 = timeout;
                            this.L$1 = timeoutCreateTimeout$default;
                            this.L$2 = byteChannel2;
                            this.L$3 = readableByteChannel2;
                            this.L$4 = selectable;
                            this.L$5 = selectorManager2;
                            this.label = 8;
                            obj = CIOReaderKt.readFrom(byteChannel2, readableByteChannel2, this);
                            break;
                        case 8:
                            selectorManager2 = (SelectorManager) this.L$5;
                            selectable = (Selectable) this.L$4;
                            readableByteChannel2 = (ReadableByteChannel) this.L$3;
                            byteChannel2 = (ByteChannel) this.L$2;
                            timeoutCreateTimeout$default = (Timeout) this.L$1;
                            timeout = (Timeout) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th) {
                    timeoutCreateTimeout$default.stop();
                    throw th;
                }
            } finally {
            }
        }
    }

    public static final WriterJob attachForReadingDirectImpl(CoroutineScope coroutineScope, ByteChannel channel, ReadableByteChannel nioChannel, Selectable selectable, SelectorManager selector, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(nioChannel, "nioChannel");
        Intrinsics.checkNotNullParameter(selectable, "selectable");
        Intrinsics.checkNotNullParameter(selector, "selector");
        return ByteWriteChannelOperationsKt.writer(coroutineScope, Dispatchers.getIO().plus(new CoroutineName("cio-from-nio-reader")), channel, new AnonymousClass1(selectable, tCPClientSocketOptions, channel, nioChannel, selector, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readFrom(ByteWriteChannel byteWriteChannel, final ReadableByteChannel readableByteChannel, Continuation<? super Integer> continuation) {
        C63201 c63201;
        Ref.IntRef intRef;
        if (continuation instanceof C63201) {
            c63201 = (C63201) continuation;
            if ((c63201.label & Integer.MIN_VALUE) != 0) {
                c63201.label -= Integer.MIN_VALUE;
            } else {
                c63201 = new C63201(continuation);
            }
        }
        C63201 c632012 = c63201;
        Object obj = c632012.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c632012.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final Ref.IntRef intRef2 = new Ref.IntRef();
            Function1 function1 = new Function1() { // from class: io.ktor.network.sockets.CIOReaderKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CIOReaderKt.readFrom$lambda$0(intRef2, readableByteChannel, (ByteBuffer) obj2);
                }
            };
            c632012.L$0 = intRef2;
            c632012.label = 1;
            if (ByteWriteChannelOperations_jvmKt.write$default(byteWriteChannel, 0, function1, c632012, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            intRef = intRef2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) c632012.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxInt(intRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit readFrom$lambda$0(Ref.IntRef intRef, ReadableByteChannel readableByteChannel, ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        intRef.element = readableByteChannel.read(buffer);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object selectForRead(Selectable selectable, SelectorManager selectorManager, Continuation<? super Unit> continuation) {
        selectable.interestOp(SelectInterest.READ, true);
        Object objSelect = selectorManager.select(selectable, SelectInterest.READ, continuation);
        return objSelect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSelect : Unit.INSTANCE;
    }
}
