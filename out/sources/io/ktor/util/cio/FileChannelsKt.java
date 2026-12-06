package io.ktor.util.cio;

import com.facebook.react.uimanager.ViewProps;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteReadChannelOperations_jvmKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ReaderScope;
import io.ktor.utils.io.WriterJob;
import io.ktor.utils.io.WriterScope;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.SegmentKt;
import kotlinx.io.unsafe.UnsafeBufferOperations;

/* JADX INFO: compiled from: FileChannels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a/\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a,\u0010\r\u001a\u00020\f*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0080@¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014²\u0006\f\u0010\u0013\u001a\u00020\u00128\nX\u008a\u0084\u0002"}, d2 = {"Ljava/io/File;", "", "start", "endInclusive", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/utils/io/ByteReadChannel;", "readChannel", "(Ljava/io/File;JJLkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ByteReadChannel;", "Ljava/nio/channels/SeekableByteChannel;", "Lio/ktor/utils/io/WriterScope;", "writerScope", "", "writeToScope", "(Ljava/nio/channels/SeekableByteChannel;Lio/ktor/utils/io/WriterScope;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteWriteChannel;", "writeChannel", "(Ljava/io/File;Lkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ByteWriteChannel;", "Ljava/io/RandomAccessFile;", "randomAccessFile", "ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FileChannelsKt {

    /* JADX INFO: renamed from: io.ktor.util.cio.FileChannelsKt$writeToScope$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileChannels.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.cio.FileChannelsKt", f = "FileChannels.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {144, 180}, m = "writeToScope", n = {"$this$writeToScope", "$this$writeWhile$iv", "done$iv", "$this$writeToScope", ViewProps.POSITION, "$this$writeWhile$iv", "done$iv", "endInclusive"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "J$0"})
    static final class C63281 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C63281(Continuation<? super C63281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileChannelsKt.writeToScope(null, null, 0L, 0L, this);
        }
    }

    public static /* synthetic */ ByteReadChannel readChannel$default(File file, long j, long j2, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = -1;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            coroutineContext = Dispatchers.getIO();
        }
        return readChannel(file, j3, j4, coroutineContext);
    }

    public static final ByteReadChannel readChannel(final File file, long j, long j2, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        long length = file.length();
        final Lazy lazy = LazyKt.lazy(new Function0() { // from class: io.ktor.util.cio.FileChannelsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FileChannelsKt.readChannel$lambda$0(file);
            }
        });
        WriterJob writerJobWriter = ByteWriteChannelOperationsKt.writer(CoroutineScopeKt.CoroutineScope(coroutineContext), new CoroutineName("file-reader").plus(coroutineContext), false, (Function2<? super WriterScope, ? super Continuation<? super Unit>, ? extends Object>) new FileChannelsKt$readChannel$writer$1(j, j2, length, lazy, null));
        ByteWriteChannelOperationsKt.invokeOnCompletion(writerJobWriter, (Function1<? super Throwable, Unit>) new Function1() { // from class: io.ktor.util.cio.FileChannelsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileChannelsKt.readChannel$lambda$2(lazy, (Throwable) obj);
            }
        });
        return writerJobWriter.getChannel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RandomAccessFile readChannel$lambda$0(File file) {
        return new RandomAccessFile(file, "r");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RandomAccessFile readChannel$lambda$1(Lazy<? extends RandomAccessFile> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit readChannel$lambda$2(Lazy lazy, Throwable th) throws IOException {
        readChannel$lambda$1(lazy).close();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x021c, code lost:
    
        if (r12.flush(r3) == r4) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0250  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x021c -> B:77:0x021f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object writeToScope(SeekableByteChannel seekableByteChannel, WriterScope writerScope, long j, long j2, Continuation<? super Unit> continuation) throws IOException {
        C63281 c63281;
        SeekableByteChannel seekableByteChannel2;
        ByteWriteChannel channel;
        Ref.LongRef longRef;
        Ref.BooleanRef booleanRef;
        long j3;
        ByteWriteChannel channel2;
        Ref.BooleanRef booleanRef2;
        int i;
        if (continuation instanceof C63281) {
            c63281 = (C63281) continuation;
            if ((c63281.label & Integer.MIN_VALUE) != 0) {
                c63281.label -= Integer.MIN_VALUE;
            } else {
                c63281 = new C63281(continuation);
            }
        }
        Object obj = c63281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c63281.label;
        String str = ". Should be in 0..";
        String str2 = "Invalid number of bytes written: ";
        boolean z = false;
        int i3 = 1;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (j > 0) {
                seekableByteChannel2 = seekableByteChannel;
                seekableByteChannel2.position(j);
            } else {
                seekableByteChannel2 = seekableByteChannel;
            }
            if (j2 == -1) {
                channel2 = writerScope.getChannel();
                booleanRef2 = new Ref.BooleanRef();
            } else {
                Ref.LongRef longRef2 = new Ref.LongRef();
                longRef2.element = j;
                channel = writerScope.getChannel();
                longRef = longRef2;
                booleanRef = new Ref.BooleanRef();
                j3 = j2;
                if (booleanRef.element) {
                }
            }
        } else if (i2 == 1) {
            booleanRef2 = (Ref.BooleanRef) c63281.L$2;
            channel2 = (ByteWriteChannel) c63281.L$1;
            SeekableByteChannel seekableByteChannel3 = (SeekableByteChannel) c63281.L$0;
            ResultKt.throwOnFailure(obj);
            seekableByteChannel2 = seekableByteChannel3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = c63281.J$0;
            booleanRef = (Ref.BooleanRef) c63281.L$3;
            channel = (ByteWriteChannel) c63281.L$2;
            longRef = (Ref.LongRef) c63281.L$1;
            SeekableByteChannel seekableByteChannel4 = (SeekableByteChannel) c63281.L$0;
            ResultKt.throwOnFailure(obj);
            String str3 = ". Should be in 0..";
            String str4 = "Invalid number of bytes written: ";
            char c = 2;
            int i4 = 1;
            seekableByteChannel2 = seekableByteChannel4;
            i3 = i4;
            str2 = str4;
            str = str3;
            z = false;
            if (booleanRef.element) {
                UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.INSTANCE;
                Buffer bufferField = channel.getWriteBuffer().getBufferField();
                Segment segmentWritableSegment = bufferField.writableSegment(i3);
                byte[] bArrDataAsByteArray = segmentWritableSegment.dataAsByteArray(z);
                int limit = segmentWritableSegment.getLimit();
                int i5 = i3;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDataAsByteArray, limit, bArrDataAsByteArray.length - limit);
                Intrinsics.checkNotNull(byteBufferWrap);
                long j4 = (j3 - longRef.element) + 1;
                str3 = str;
                str4 = str2;
                if (j4 < byteBufferWrap.remaining()) {
                    int iLimit = byteBufferWrap.limit();
                    byteBufferWrap.limit(byteBufferWrap.position() + ((int) j4));
                    i = seekableByteChannel2.read(byteBufferWrap);
                    byteBufferWrap.limit(iLimit);
                } else {
                    i = seekableByteChannel2.read(byteBufferWrap);
                }
                if (i > 0) {
                    longRef.element += (long) i;
                }
                booleanRef.element = ((i == -1 || longRef.element > j3) ? 0 : i5) ^ 1;
                int iPosition = byteBufferWrap.position() - limit;
                i4 = i5;
                if (iPosition == i4) {
                    segmentWritableSegment.writeBackData(bArrDataAsByteArray, iPosition);
                    segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iPosition);
                    bufferField.setSizeMut(bufferField.getSizeMut() + ((long) iPosition));
                } else {
                    if (iPosition < 0 || iPosition > segmentWritableSegment.getRemainingCapacity()) {
                        throw new IllegalStateException((str4 + iPosition + str3 + segmentWritableSegment.getRemainingCapacity()).toString());
                    }
                    if (iPosition != 0) {
                        segmentWritableSegment.writeBackData(bArrDataAsByteArray, iPosition);
                        segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iPosition);
                        bufferField.setSizeMut(bufferField.getSizeMut() + ((long) iPosition));
                    } else if (SegmentKt.isEmpty(segmentWritableSegment)) {
                        bufferField.recycleTail();
                    }
                }
                c63281.L$0 = seekableByteChannel2;
                c63281.L$1 = longRef;
                c63281.L$2 = channel;
                c63281.L$3 = booleanRef;
                c63281.J$0 = j3;
                c = 2;
                c63281.label = 2;
            } else {
                return Unit.INSTANCE;
            }
        }
        while (!booleanRef2.element) {
            UnsafeBufferOperations unsafeBufferOperations2 = UnsafeBufferOperations.INSTANCE;
            Buffer bufferField2 = channel2.getWriteBuffer().getBufferField();
            Segment segmentWritableSegment2 = bufferField2.writableSegment(1);
            byte[] bArrDataAsByteArray2 = segmentWritableSegment2.dataAsByteArray(false);
            int limit2 = segmentWritableSegment2.getLimit();
            ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArrDataAsByteArray2, limit2, bArrDataAsByteArray2.length - limit2);
            Intrinsics.checkNotNull(byteBufferWrap2);
            booleanRef2.element = !(seekableByteChannel2.read(byteBufferWrap2) != -1);
            int iPosition2 = byteBufferWrap2.position() - limit2;
            if (iPosition2 == 1) {
                segmentWritableSegment2.writeBackData(bArrDataAsByteArray2, iPosition2);
                segmentWritableSegment2.setLimit(segmentWritableSegment2.getLimit() + iPosition2);
                bufferField2.setSizeMut(bufferField2.getSizeMut() + ((long) iPosition2));
            } else {
                if (iPosition2 < 0 || iPosition2 > segmentWritableSegment2.getRemainingCapacity()) {
                    throw new IllegalStateException(("Invalid number of bytes written: " + iPosition2 + ". Should be in 0.." + segmentWritableSegment2.getRemainingCapacity()).toString());
                }
                if (iPosition2 != 0) {
                    segmentWritableSegment2.writeBackData(bArrDataAsByteArray2, iPosition2);
                    segmentWritableSegment2.setLimit(segmentWritableSegment2.getLimit() + iPosition2);
                    bufferField2.setSizeMut(bufferField2.getSizeMut() + ((long) iPosition2));
                } else if (SegmentKt.isEmpty(segmentWritableSegment2)) {
                    bufferField2.recycleTail();
                }
            }
            c63281.L$0 = seekableByteChannel2;
            c63281.L$1 = channel2;
            c63281.L$2 = booleanRef2;
            c63281.label = 1;
            if (channel2.flush(c63281) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: io.ktor.util.cio.FileChannelsKt$writeChannel$1, reason: invalid class name */
    /* JADX INFO: compiled from: FileChannels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.cio.FileChannelsKt$writeChannel$1", f = "FileChannels.kt", i = {0}, l = {106}, m = "invokeSuspend", n = {"file"}, s = {"L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $this_writeChannel;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(File file, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_writeChannel = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_writeChannel, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReaderScope readerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(readerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            RandomAccessFile randomAccessFile;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(obj);
                    ReaderScope readerScope = (ReaderScope) this.L$0;
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.$this_writeChannel, "rw");
                    RandomAccessFile randomAccessFile3 = randomAccessFile2;
                    ByteReadChannel channel = readerScope.getChannel();
                    FileChannel channel2 = randomAccessFile3.getChannel();
                    Intrinsics.checkNotNullExpressionValue(channel2, "getChannel(...)");
                    this.L$0 = randomAccessFile2;
                    this.L$1 = randomAccessFile3;
                    this.label = 1;
                    obj = ByteReadChannelOperations_jvmKt.copyTo$default(channel, channel2, 0L, this, 2, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    randomAccessFile = randomAccessFile3;
                    r1 = randomAccessFile2;
                } else {
                    if (r1 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    randomAccessFile = (RandomAccessFile) this.L$1;
                    Closeable closeable = (Closeable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    r1 = closeable;
                }
                randomAccessFile.setLength(((Number) obj).longValue());
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(r1, null);
                return Unit.INSTANCE;
            } finally {
            }
        }
    }

    public static /* synthetic */ ByteWriteChannel writeChannel$default(File file, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = Dispatchers.getIO();
        }
        return writeChannel(file, coroutineContext);
    }

    public static final ByteWriteChannel writeChannel(File file, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        return ByteReadChannelOperationsKt.reader((CoroutineScope) GlobalScope.INSTANCE, new CoroutineName("file-writer").plus(coroutineContext), true, (Function2<? super ReaderScope, ? super Continuation<? super Unit>, ? extends Object>) new AnonymousClass1(file, null)).getChannel();
    }
}
