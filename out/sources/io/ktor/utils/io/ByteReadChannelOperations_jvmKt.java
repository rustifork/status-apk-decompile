package io.ktor.utils.io;

import com.appsflyer.AppsFlyerProperties;
import com.facebook.imageutils.JfifUtil;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.core.BytePacketBuilderExtensions_jvmKt;
import io.ktor.utils.io.core.ByteReadPacketExtensions_jvmKt;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectableChannel;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.SourcesJvmKt;
import kotlinx.io.bytestring.ByteString;
import kotlinx.io.unsafe.UnsafeBufferOperations;

/* JADX INFO: compiled from: ByteReadChannelOperations.jvm.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001c\u0010\u0007\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a&\u0010\u0010\u001a\u00020\u000e*\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u0014\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0014\u0010\b\u001a\u001c\u0010\u0014\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001c\u0010\u0016\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0016\u0010\b\u001a%\u0010\u0007\u001a\u00020\u0006*\u00020\u00022\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\u0004\b\u0007\u0010\u0019\u001a4\u0010\u001c\u001a\u00020\u0013*\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00062\u0014\b\b\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00130\u0017H\u0086H¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Ljava/nio/ByteBuffer;", "content", "Lio/ktor/utils/io/ByteReadChannel;", "ByteReadChannel", "(Ljava/nio/ByteBuffer;)Lio/ktor/utils/io/ByteReadChannel;", "buffer", "", "readAvailable", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/io/bytestring/ByteString;", "ByteString", "(Ljava/nio/ByteBuffer;)Lkotlinx/io/bytestring/ByteString;", "Ljava/nio/channels/WritableByteChannel;", AppsFlyerProperties.CHANNEL, "", "limit", "copyTo", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/channels/WritableByteChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delimiter", "", "skipDelimiter", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlinx/io/bytestring/ByteString;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readFully", "Lkotlin/Function1;", "block", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/jvm/functions/Function1;)I", "min", "consumer", "read", "(Lio/ktor/utils/io/ByteReadChannel;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteReadChannelOperations_jvmKt {

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$copyTo$1, reason: invalid class name */
    /* JADX INFO: compiled from: ByteReadChannelOperations.jvm.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {211, JfifUtil.MARKER_RST7}, m = "copyTo", n = {"$this$copyTo", "copied", "copy", "$this$read$iv", "limit", "min$iv", "$this$copyTo", "copied", "copy", "$this$read$iv", "limit"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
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
            return ByteReadChannelOperations_jvmKt.copyTo(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.jvm.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", i = {0, 0, 0, 1, 1}, l = {198, 202}, m = "read", n = {"$this$read", "consumer", "min", "$this$read", "consumer"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1"})
    static final class C63591 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63591(Continuation<? super C63591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperations_jvmKt.read(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$readAvailable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.jvm.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", i = {0, 0}, l = {40}, m = "readAvailable", n = {"$this$readAvailable", "buffer"}, s = {"L$0", "L$1"})
    static final class C63601 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63601(Continuation<? super C63601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperations_jvmKt.readAvailable(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$readFully$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.jvm.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", i = {0, 0}, l = {130}, m = "readFully", n = {"$this$readFully", "buffer"}, s = {"L$0", "L$1"})
    static final class C63611 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63611(Continuation<? super C63611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperations_jvmKt.readFully(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$skipDelimiter$2, reason: invalid class name */
    /* JADX INFO: compiled from: ByteReadChannelOperations.jvm.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", i = {0, 0, 0}, l = {114}, m = "skipDelimiter", n = {"$this$skipDelimiter", "delimiter", "i"}, s = {"L$0", "L$1", "I$0"})
    static final class AnonymousClass2 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperations_jvmKt.skipDelimiter((ByteReadChannel) null, (ByteString) null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readAvailable(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, Continuation<? super Integer> continuation) {
        C63601 c63601;
        if (continuation instanceof C63601) {
            c63601 = (C63601) continuation;
            if ((c63601.label & Integer.MIN_VALUE) != 0) {
                c63601.label -= Integer.MIN_VALUE;
            } else {
                c63601 = new C63601(continuation);
            }
        }
        Object obj = c63601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63601.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (byteReadChannel.isClosedForRead()) {
                return Boxing.boxInt(-1);
            }
            if (byteReadChannel.getReadBuffer().exhausted()) {
                c63601.L$0 = byteReadChannel;
                c63601.L$1 = byteBuffer;
                c63601.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c63601, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ByteBuffer byteBuffer2 = (ByteBuffer) c63601.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c63601.L$0;
            ResultKt.throwOnFailure(obj);
            byteBuffer = byteBuffer2;
            byteReadChannel = byteReadChannel2;
        }
        return byteReadChannel.isClosedForRead() ? Boxing.boxInt(-1) : Boxing.boxInt(SourcesJvmKt.readAtMostTo(byteReadChannel.getReadBuffer(), byteBuffer));
    }

    public static final ByteString ByteString(ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        byte[] bArr = new byte[buffer.remaining()];
        buffer.mark();
        buffer.get(bArr);
        buffer.reset();
        return new ByteString(bArr, 0, 0, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00f7 -> B:45:0x00fe). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object copyTo(ByteReadChannel byteReadChannel, final WritableByteChannel writableByteChannel, final long j, Continuation<? super Long> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        final Ref.LongRef longRef;
        Function1 function1;
        Throwable closedCause;
        ByteReadChannel byteReadChannel2;
        ByteReadChannel byteReadChannel3;
        Function1 function12;
        Ref.LongRef longRef2;
        long j2;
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
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (j < 0) {
                throw new IllegalArgumentException(("Limit shouldn't be negative: " + j).toString());
            }
            if ((writableByteChannel instanceof SelectableChannel) && !((SelectableChannel) writableByteChannel).isBlocking()) {
                throw new IllegalArgumentException("Non-blocking channels are not supported");
            }
            if (byteReadChannel.isClosedForRead()) {
                Throwable closedCause2 = byteReadChannel.getClosedCause();
                if (closedCause2 != null) {
                    throw closedCause2;
                }
                return Boxing.boxLong(0L);
            }
            longRef = new Ref.LongRef();
            function1 = new Function1() { // from class: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ByteReadChannelOperations_jvmKt.copyTo$lambda$3(j, longRef, writableByteChannel, (ByteBuffer) obj2);
                }
            };
        } else if (i == 1) {
            int i2 = anonymousClass1.I$0;
            long j3 = anonymousClass1.J$0;
            ByteReadChannel byteReadChannel4 = (ByteReadChannel) anonymousClass1.L$3;
            function1 = (Function1) anonymousClass1.L$2;
            Ref.LongRef longRef3 = (Ref.LongRef) anonymousClass1.L$1;
            ByteReadChannel byteReadChannel5 = (ByteReadChannel) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) obj).booleanValue()) {
                throw new EOFException("Not enough bytes available: required " + i2 + " but " + ByteReadChannelOperationsKt.getAvailableForRead(byteReadChannel4) + " available");
            }
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel4.getReadBuffer(), function1);
            j = j3;
            longRef = longRef3;
            byteReadChannel = byteReadChannel5;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = anonymousClass1.J$0;
            byteReadChannel3 = (ByteReadChannel) anonymousClass1.L$3;
            function12 = (Function1) anonymousClass1.L$2;
            longRef2 = (Ref.LongRef) anonymousClass1.L$1;
            byteReadChannel2 = (ByteReadChannel) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                ByteReadPacketExtensions_jvmKt.read(byteReadChannel3.getReadBuffer(), function12);
            }
            longRef = longRef2;
            function1 = function12;
            j = j2;
            byteReadChannel = byteReadChannel2;
        }
        if (longRef.element < j || byteReadChannel.isClosedForRead()) {
            closedCause = byteReadChannel.getClosedCause();
            if (closedCause == null) {
                throw closedCause;
            }
            return Boxing.boxLong(longRef.element);
        }
        anonymousClass1.L$0 = byteReadChannel;
        anonymousClass1.L$1 = longRef;
        anonymousClass1.L$2 = function1;
        anonymousClass1.L$3 = byteReadChannel;
        anonymousClass1.J$0 = j;
        anonymousClass1.label = 2;
        Object objAwaitContent$default = ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, anonymousClass1, 1, null);
        if (objAwaitContent$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        byteReadChannel2 = byteReadChannel;
        long j4 = j;
        byteReadChannel3 = byteReadChannel2;
        function12 = function1;
        longRef2 = longRef;
        obj = objAwaitContent$default;
        j2 = j4;
        if (((Boolean) obj).booleanValue()) {
        }
        longRef = longRef2;
        function1 = function12;
        j = j2;
        byteReadChannel = byteReadChannel2;
        if (longRef.element < j) {
        }
        closedCause = byteReadChannel.getClosedCause();
        if (closedCause == null) {
        }
    }

    public static /* synthetic */ Object copyTo$default(ByteReadChannel byteReadChannel, WritableByteChannel writableByteChannel, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = Long.MAX_VALUE;
        }
        return copyTo(byteReadChannel, writableByteChannel, j, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit copyTo$lambda$3(long j, Ref.LongRef longRef, WritableByteChannel writableByteChannel, ByteBuffer bb) throws IOException {
        Intrinsics.checkNotNullParameter(bb, "bb");
        long j2 = j - longRef.element;
        if (j2 < bb.remaining()) {
            int iLimit = bb.limit();
            bb.limit(bb.position() + ((int) j2));
            while (bb.hasRemaining()) {
                writableByteChannel.write(bb);
            }
            bb.limit(iLimit);
            longRef.element += j2;
        } else {
            long jWrite = 0;
            while (bb.hasRemaining()) {
                jWrite += (long) writableByteChannel.write(bb);
            }
            longRef.element += jWrite;
        }
        return Unit.INSTANCE;
    }

    public static final Object skipDelimiter(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, Continuation<? super Unit> continuation) throws EOFException {
        Object objSkipDelimiter = skipDelimiter(byteReadChannel, ByteString(byteBuffer), continuation);
        return objSkipDelimiter == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSkipDelimiter : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005d -> B:20:0x0062). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object skipDelimiter(ByteReadChannel byteReadChannel, ByteString byteString, Continuation<? super Unit> continuation) throws EOFException {
        AnonymousClass2 anonymousClass2;
        int i;
        ByteReadChannel byteReadChannel2;
        int i2;
        ByteString byteString2;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        }
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass2.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            int size = byteString.getSize();
            i = 0;
            byteReadChannel2 = byteReadChannel;
            i2 = size;
            byteString2 = byteString;
            if (i >= i2) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = anonymousClass2.I$1;
            int i4 = anonymousClass2.I$0;
            ByteString byteString3 = (ByteString) anonymousClass2.L$1;
            ByteReadChannel byteReadChannel3 = (ByteReadChannel) anonymousClass2.L$0;
            ResultKt.throwOnFailure(obj);
            if (((Number) obj).byteValue() != byteString3.get(i4)) {
                byteString2 = byteString3;
                i = i4 + 1;
                byteReadChannel2 = byteReadChannel3;
                if (i >= i2) {
                    anonymousClass2.L$0 = byteReadChannel2;
                    anonymousClass2.L$1 = byteString2;
                    anonymousClass2.I$0 = i;
                    anonymousClass2.I$1 = i2;
                    anonymousClass2.label = 1;
                    Object obj2 = ByteReadChannelOperationsKt.readByte(byteReadChannel2, anonymousClass2);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    byteReadChannel3 = byteReadChannel2;
                    i4 = i;
                    byteString3 = byteString2;
                    obj = obj2;
                    if (((Number) obj).byteValue() != byteString3.get(i4)) {
                        throw new IllegalStateException("Delimiter is not found");
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0052 -> B:20:0x0055). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readFully(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, Continuation<? super Unit> continuation) throws EOFException {
        C63611 c63611;
        if (continuation instanceof C63611) {
            c63611 = (C63611) continuation;
            if ((c63611.label & Integer.MIN_VALUE) != 0) {
                c63611.label -= Integer.MIN_VALUE;
            } else {
                c63611 = new C63611(continuation);
            }
        }
        Object objAwaitContent$default = c63611.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63611.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitContent$default);
            if (!byteBuffer.hasRemaining()) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ByteBuffer byteBuffer2 = (ByteBuffer) c63611.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c63611.L$0;
            ResultKt.throwOnFailure(objAwaitContent$default);
            byteBuffer = byteBuffer2;
            byteReadChannel = byteReadChannel2;
            if (!((Boolean) objAwaitContent$default).booleanValue()) {
                SourcesJvmKt.readAtMostTo(byteReadChannel.getReadBuffer(), byteBuffer);
                if (!byteBuffer.hasRemaining()) {
                    c63611.L$0 = byteReadChannel;
                    c63611.L$1 = byteBuffer;
                    c63611.label = 1;
                    objAwaitContent$default = ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c63611, 1, null);
                    if (objAwaitContent$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!((Boolean) objAwaitContent$default).booleanValue()) {
                        throw new EOFException("Not enough bytes available: expected " + byteBuffer.remaining() + " more bytes");
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
        }
    }

    public static final int readAvailable(ByteReadChannel byteReadChannel, Function1<? super ByteBuffer, Integer> block) throws EOFException {
        Intrinsics.checkNotNullParameter(byteReadChannel, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (byteReadChannel.isClosedForRead() || byteReadChannel.getReadBuffer().exhausted()) {
            return -1;
        }
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.INSTANCE;
        Buffer bufferField = byteReadChannel.getReadBuffer().getBufferField();
        if (bufferField.exhausted()) {
            throw new IllegalArgumentException("Buffer is empty".toString());
        }
        Segment head = bufferField.getHead();
        Intrinsics.checkNotNull(head);
        byte[] bArrDataAsByteArray = head.dataAsByteArray(true);
        int pos = head.getPos();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDataAsByteArray, pos, head.getLimit() - pos);
        Intrinsics.checkNotNull(byteBufferWrap);
        int iIntValue = block.invoke(byteBufferWrap).intValue();
        if (iIntValue == 0) {
            return iIntValue;
        }
        if (iIntValue < 0) {
            throw new IllegalStateException("Returned negative read bytes count");
        }
        if (iIntValue > head.getSize()) {
            throw new IllegalStateException("Returned too many bytes");
        }
        bufferField.skip(iIntValue);
        return iIntValue;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        if (r8 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a9, code lost:
    
        if (r8 == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object read(ByteReadChannel byteReadChannel, int i, Function1<? super ByteBuffer, Unit> function1, Continuation<? super Unit> continuation) throws EOFException {
        C63591 c63591;
        if (continuation instanceof C63591) {
            c63591 = (C63591) continuation;
            if ((c63591.label & Integer.MIN_VALUE) != 0) {
                c63591.label -= Integer.MIN_VALUE;
            } else {
                c63591 = new C63591(continuation);
            }
        }
        Object objAwaitContent$default = c63591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c63591.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwaitContent$default);
            if (i < 0) {
                throw new IllegalArgumentException("min should be positive or zero".toString());
            }
            if (i > 0) {
                c63591.L$0 = byteReadChannel;
                c63591.L$1 = function1;
                c63591.I$0 = i;
                c63591.label = 1;
                objAwaitContent$default = byteReadChannel.awaitContent(i, c63591);
            } else {
                c63591.L$0 = byteReadChannel;
                c63591.L$1 = function1;
                c63591.label = 2;
                objAwaitContent$default = ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c63591, 1, null);
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            i = c63591.I$0;
            function1 = (Function1) c63591.L$1;
            byteReadChannel = (ByteReadChannel) c63591.L$0;
            ResultKt.throwOnFailure(objAwaitContent$default);
            if (!((Boolean) objAwaitContent$default).booleanValue()) {
                throw new EOFException("Not enough bytes available: required " + i + " but " + ByteReadChannelOperationsKt.getAvailableForRead(byteReadChannel) + " available");
            }
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel.getReadBuffer(), function1);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) c63591.L$1;
            byteReadChannel = (ByteReadChannel) c63591.L$0;
            ResultKt.throwOnFailure(objAwaitContent$default);
            if (((Boolean) objAwaitContent$default).booleanValue()) {
                ByteReadPacketExtensions_jvmKt.read(byteReadChannel.getReadBuffer(), function1);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Object read$$forInline(ByteReadChannel byteReadChannel, int i, Function1<? super ByteBuffer, Unit> function1, Continuation<? super Unit> continuation) throws EOFException {
        if (i < 0) {
            throw new IllegalArgumentException("min should be positive or zero".toString());
        }
        if (i > 0) {
            if (!((Boolean) byteReadChannel.awaitContent(i, continuation)).booleanValue()) {
                throw new EOFException("Not enough bytes available: required " + i + " but " + ByteReadChannelOperationsKt.getAvailableForRead(byteReadChannel) + " available");
            }
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel.getReadBuffer(), function1);
        } else if (((Boolean) ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, continuation, 1, null)).booleanValue()) {
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel.getReadBuffer(), function1);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object read$default(ByteReadChannel byteReadChannel, int i, Function1 function1, Continuation continuation, int i2, Object obj) throws EOFException {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        if (i < 0) {
            throw new IllegalArgumentException("min should be positive or zero".toString());
        }
        if (i > 0) {
            if (!((Boolean) byteReadChannel.awaitContent(i, continuation)).booleanValue()) {
                throw new EOFException("Not enough bytes available: required " + i + " but " + ByteReadChannelOperationsKt.getAvailableForRead(byteReadChannel) + " available");
            }
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel.getReadBuffer(), function1);
        } else if (((Boolean) ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, continuation, 1, null)).booleanValue()) {
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel.getReadBuffer(), function1);
        }
        return Unit.INSTANCE;
    }

    public static final ByteReadChannel ByteReadChannel(ByteBuffer content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Buffer buffer = new Buffer();
        BytePacketBuilderExtensions_jvmKt.writeFully(buffer, content);
        return ByteChannelCtorKt.ByteReadChannel(buffer);
    }
}
