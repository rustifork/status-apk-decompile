package io.ktor.util;

import androidx.exifinterface.media.ExifInterface;
import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteReadChannelOperations_jvmKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperations_jvmKt;
import io.ktor.utils.io.ReaderScope;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.util.zip.CRC32;
import java.util.zip.Checksum;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: Deflater.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001b\u0010\t\u001a\u00020\u0003*\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0014\u0010\f\u001a\u00020\u0003*\u00020\u000bH\u0082@¢\u0006\u0004\b\f\u0010\r\u001a$\u0010\u0010\u001a\u00020\u0003*\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0000H\u0082@¢\u0006\u0004\b\u0010\u0010\u0011\u001a2\u0010\u0015\u001a\u00020\u0003*\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016\u001a6\u0010\u0004\u001a\u00020\u0003*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u00132\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u001aH\u0082@¢\u0006\u0004\b\u0004\u0010\u001c\u001a5\u0010\u001f\u001a\u00020\u0017*\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00132\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 \u001a5\u0010\u001f\u001a\u00020\u000b*\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u00132\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010!\"\u0014\u0010#\u001a\u00020\"8\u0000X\u0080T¢\u0006\u0006\n\u0004\b#\u0010$\"\u001a\u0010&\u001a\u00020%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Ljava/util/zip/Deflater;", "Ljava/nio/ByteBuffer;", "outBuffer", "", "deflateTo", "(Ljava/util/zip/Deflater;Ljava/nio/ByteBuffer;)V", "buffer", "setInputBuffer", "Ljava/util/zip/Checksum;", "updateKeepPosition", "(Ljava/util/zip/Checksum;Ljava/nio/ByteBuffer;)V", "Lio/ktor/utils/io/ByteWriteChannel;", "putGzipHeader", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "crc", "deflater", "putGzipTrailer", "(Lio/ktor/utils/io/ByteWriteChannel;Ljava/util/zip/Checksum;Ljava/util/zip/Deflater;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "", "predicate", "deflateWhile", "(Lio/ktor/utils/io/ByteWriteChannel;Ljava/util/zip/Deflater;Ljava/nio/ByteBuffer;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteReadChannel;", "destination", "gzip", "Lio/ktor/utils/io/pool/ObjectPool;", "pool", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;ZLio/ktor/utils/io/pool/ObjectPool;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "deflated", "(Lio/ktor/utils/io/ByteReadChannel;ZLio/ktor/utils/io/pool/ObjectPool;Lkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ByteReadChannel;", "(Lio/ktor/utils/io/ByteWriteChannel;ZLio/ktor/utils/io/pool/ObjectPool;Lkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ByteWriteChannel;", "", "GZIP_MAGIC", ExifInterface.LATITUDE_SOUTH, "", "GZIP_HEADER_PADDING", "[B", "getGZIP_HEADER_PADDING", "()[B", "ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeflaterKt {
    private static final byte[] GZIP_HEADER_PADDING = new byte[7];
    public static final short GZIP_MAGIC = -29921;

    /* JADX INFO: renamed from: io.ktor.util.DeflaterKt$deflateTo$1, reason: invalid class name */
    /* JADX INFO: compiled from: Deflater.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.DeflaterKt", f = "Deflater.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4}, l = {72, EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID, EACTags.HISTORICAL_BYTES, 88, 91}, m = "deflateTo", n = {"$this$deflateTo", "destination", "pool", "crc", "deflater", "input", "compressed", "gzip", "$this$deflateTo", "destination", "pool", "crc", "deflater", "input", "compressed", "gzip", "$this$deflateTo", "destination", "pool", "crc", "deflater", "input", "compressed", "gzip", "destination", "pool", "crc", "deflater", "input", "compressed", "gzip", "pool", "deflater", "input", "compressed"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeflaterKt.deflateTo(null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.DeflaterKt$deflateWhile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Deflater.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.DeflaterKt", f = "Deflater.kt", i = {0, 0, 0, 0}, l = {52}, m = "deflateWhile", n = {"$this$deflateWhile", "deflater", "buffer", "predicate"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C63231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C63231(Continuation<? super C63231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeflaterKt.deflateWhile(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.DeflaterKt$putGzipHeader$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Deflater.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.DeflaterKt", f = "Deflater.kt", i = {0, 1}, l = {37, 38, 39}, m = "putGzipHeader", n = {"$this$putGzipHeader", "$this$putGzipHeader"}, s = {"L$0", "L$0"})
    static final class C63251 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63251(Continuation<? super C63251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeflaterKt.putGzipHeader(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.DeflaterKt$putGzipTrailer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Deflater.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.DeflaterKt", f = "Deflater.kt", i = {0, 0}, l = {43, 44}, m = "putGzipTrailer", n = {"$this$putGzipTrailer", "deflater"}, s = {"L$0", "L$1"})
    static final class C63261 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63261(Continuation<? super C63261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeflaterKt.putGzipTrailer(null, null, null, this);
        }
    }

    public static final byte[] getGZIP_HEADER_PADDING() {
        return GZIP_HEADER_PADDING;
    }

    private static final void deflateTo(Deflater deflater, ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            byteBuffer.position(byteBuffer.position() + deflater.deflate(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining()));
        }
    }

    private static final void setInputBuffer(Deflater deflater, ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            throw new IllegalArgumentException("buffer need to be array-backed".toString());
        }
        deflater.setInput(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
    }

    public static final void updateKeepPosition(Checksum checksum, ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(checksum, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (!buffer.hasArray()) {
            throw new IllegalArgumentException("buffer need to be array-backed".toString());
        }
        checksum.update(buffer.array(), buffer.arrayOffset() + buffer.position(), buffer.remaining());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeFully$default(r1, r2, 0, 0, r5, 6, null) != r0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object putGzipHeader(ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) {
        C63251 c63251;
        if (continuation instanceof C63251) {
            c63251 = (C63251) continuation;
            if ((c63251.label & Integer.MIN_VALUE) != 0) {
                c63251.label -= Integer.MIN_VALUE;
            } else {
                c63251 = new C63251(continuation);
            }
        }
        C63251 c632512 = c63251;
        Object obj = c632512.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c632512.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            short sReverseBytes = Short.reverseBytes((short) (-29921));
            c632512.L$0 = byteWriteChannel;
            c632512.label = 1;
            if (ByteWriteChannelOperationsKt.writeShort(byteWriteChannel, sReverseBytes, c632512) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            byteWriteChannel = (ByteWriteChannel) c632512.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            byteWriteChannel = (ByteWriteChannel) c632512.L$0;
            ResultKt.throwOnFailure(obj);
            ByteWriteChannel byteWriteChannel2 = byteWriteChannel;
            byte[] bArr = GZIP_HEADER_PADDING;
            c632512.L$0 = null;
            c632512.label = 3;
        }
        c632512.L$0 = byteWriteChannel;
        c632512.label = 2;
        if (ByteWriteChannelOperationsKt.writeByte(byteWriteChannel, (byte) 8, c632512) != coroutine_suspended) {
            ByteWriteChannel byteWriteChannel22 = byteWriteChannel;
            byte[] bArr2 = GZIP_HEADER_PADDING;
            c632512.L$0 = null;
            c632512.label = 3;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeInt(r7, r8, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object putGzipTrailer(ByteWriteChannel byteWriteChannel, Checksum checksum, Deflater deflater, Continuation<? super Unit> continuation) {
        C63261 c63261;
        if (continuation instanceof C63261) {
            c63261 = (C63261) continuation;
            if ((c63261.label & Integer.MIN_VALUE) != 0) {
                c63261.label -= Integer.MIN_VALUE;
            } else {
                c63261 = new C63261(continuation);
            }
        }
        Object obj = c63261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63261.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iReverseBytes = Integer.reverseBytes((int) checksum.getValue());
            c63261.L$0 = byteWriteChannel;
            c63261.L$1 = deflater;
            c63261.label = 1;
            if (ByteWriteChannelOperationsKt.writeInt(byteWriteChannel, iReverseBytes, c63261) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        deflater = (Deflater) c63261.L$1;
        byteWriteChannel = (ByteWriteChannel) c63261.L$0;
        ResultKt.throwOnFailure(obj);
        int iReverseBytes2 = Integer.reverseBytes(deflater.getTotalIn());
        c63261.L$0 = null;
        c63261.L$1 = null;
        c63261.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object deflateWhile(ByteWriteChannel byteWriteChannel, Deflater deflater, ByteBuffer byteBuffer, Function0<Boolean> function0, Continuation<? super Unit> continuation) {
        C63231 c63231;
        if (continuation instanceof C63231) {
            c63231 = (C63231) continuation;
            if ((c63231.label & Integer.MIN_VALUE) != 0) {
                c63231.label -= Integer.MIN_VALUE;
            } else {
                c63231 = new C63231(continuation);
            }
        }
        Object obj = c63231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63231.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Function0<Boolean> function02 = (Function0) c63231.L$3;
            ByteBuffer byteBuffer2 = (ByteBuffer) c63231.L$2;
            Deflater deflater2 = (Deflater) c63231.L$1;
            ByteWriteChannel byteWriteChannel2 = (ByteWriteChannel) c63231.L$0;
            ResultKt.throwOnFailure(obj);
            function0 = function02;
            byteWriteChannel = byteWriteChannel2;
            byteBuffer = byteBuffer2;
            deflater = deflater2;
        }
        while (function0.invoke().booleanValue()) {
            byteBuffer.clear();
            deflateTo(deflater, byteBuffer);
            byteBuffer.flip();
            c63231.L$0 = byteWriteChannel;
            c63231.L$1 = deflater;
            c63231.L$2 = byteBuffer;
            c63231.L$3 = function0;
            c63231.label = 1;
            if (ByteWriteChannelOperations_jvmKt.writeFully(byteWriteChannel, byteBuffer, c63231) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0134, code lost:
    
        if (putGzipHeader(r0, r3) == r4) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01b0, code lost:
    
        r2 = r3;
        r3 = r5;
        r5 = r11;
        r11 = r12;
        r12 = r13;
        r13 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0150 A[Catch: all -> 0x0210, TRY_LEAVE, TryCatch #0 {all -> 0x0210, blocks: (B:51:0x014a, B:53:0x0150, B:66:0x01b8, B:68:0x01be, B:80:0x020f), top: B:85:0x014a }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0180 A[Catch: all -> 0x01b2, TRY_LEAVE, TryCatch #2 {all -> 0x01b2, blocks: (B:57:0x0178, B:59:0x0180), top: B:88:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b8 A[Catch: all -> 0x0210, TRY_ENTER, TryCatch #0 {all -> 0x0210, blocks: (B:51:0x014a, B:53:0x0150, B:66:0x01b8, B:68:0x01be, B:80:0x020f), top: B:85:0x014a }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e6 A[Catch: all -> 0x00f9, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x00f9, blocks: (B:73:0x01e6, B:32:0x00f1, B:29:0x00c3), top: B:94:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Object, java.util.zip.Deflater] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.util.zip.Deflater] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object, java.util.zip.Deflater] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, java.util.zip.Deflater] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object, java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.zip.Deflater] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object deflateTo(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, boolean z, ObjectPool<ByteBuffer> objectPool, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ObjectPool objectPool2;
        ?? r4;
        ?? r5;
        ?? r1;
        CRC32 crc32;
        ByteReadChannel byteReadChannel2;
        ObjectPool<ByteBuffer> objectPool3;
        ByteBuffer byteBuffer;
        ByteReadChannel byteReadChannel3;
        ?? r12;
        ?? r52;
        ?? r11;
        ?? r13;
        ByteWriteChannel byteWriteChannel2;
        boolean z2;
        CRC32 crc322;
        ?? r42;
        ?? r53;
        ObjectPool objectPool4;
        boolean z3;
        ByteBuffer byteBuffer2;
        ByteWriteChannel byteWriteChannel3;
        ByteWriteChannel byteWriteChannel4 = byteWriteChannel;
        ?? r14 = z;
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
        ?? r54 = anonymousClass1.label;
        final ?? r112 = 1;
        try {
            if (r54 == 0) {
                ResultKt.throwOnFailure(obj);
                crc32 = new CRC32();
                Deflater deflater = new Deflater(-1, true);
                ByteBuffer byteBufferBorrow = objectPool.borrow();
                ByteBuffer byteBufferBorrow2 = objectPool.borrow();
                if (r14 != 0) {
                    byteReadChannel2 = byteReadChannel;
                    try {
                        anonymousClass1.L$0 = byteReadChannel2;
                        anonymousClass1.L$1 = byteWriteChannel4;
                        objectPool3 = objectPool;
                        try {
                            anonymousClass1.L$2 = objectPool3;
                            anonymousClass1.L$3 = crc32;
                            anonymousClass1.L$4 = deflater;
                            anonymousClass1.L$5 = byteBufferBorrow;
                            anonymousClass1.L$6 = byteBufferBorrow2;
                            anonymousClass1.Z$0 = r14;
                            anonymousClass1.label = 1;
                        } catch (Throwable th) {
                            th = th;
                            r4 = byteBufferBorrow;
                            r1 = byteBufferBorrow2;
                            objectPool2 = objectPool3;
                            r5 = deflater;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        objectPool3 = objectPool;
                    }
                } else {
                    byteReadChannel2 = byteReadChannel;
                    objectPool3 = objectPool;
                }
                r112 = deflater;
                r54 = byteBufferBorrow;
                byteBuffer = byteBufferBorrow2;
                objectPool2 = objectPool3;
                r13 = r14;
                if (byteReadChannel2.isClosedForRead()) {
                }
                return coroutine_suspended;
            }
            try {
                if (r54 == 1) {
                    z3 = anonymousClass1.Z$0;
                    byteBuffer2 = (ByteBuffer) anonymousClass1.L$6;
                    ByteBuffer byteBuffer3 = (ByteBuffer) anonymousClass1.L$5;
                    Deflater deflater2 = (Deflater) anonymousClass1.L$4;
                    crc32 = (CRC32) anonymousClass1.L$3;
                    objectPool2 = (ObjectPool) anonymousClass1.L$2;
                    byteWriteChannel3 = (ByteWriteChannel) anonymousClass1.L$1;
                    byteReadChannel3 = (ByteReadChannel) anonymousClass1.L$0;
                    r52 = byteBuffer3;
                    r11 = deflater2;
                } else if (r54 == 2) {
                    boolean z4 = anonymousClass1.Z$0;
                    ByteBuffer byteBuffer4 = (ByteBuffer) anonymousClass1.L$6;
                    ByteBuffer byteBuffer5 = (ByteBuffer) anonymousClass1.L$5;
                    Deflater deflater3 = (Deflater) anonymousClass1.L$4;
                    CRC32 crc323 = (CRC32) anonymousClass1.L$3;
                    ObjectPool objectPool5 = (ObjectPool) anonymousClass1.L$2;
                    ByteWriteChannel byteWriteChannel5 = (ByteWriteChannel) anonymousClass1.L$1;
                    byteReadChannel3 = (ByteReadChannel) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj);
                    r12 = z4;
                    byteWriteChannel4 = byteWriteChannel5;
                    ObjectPool objectPool6 = objectPool5;
                    CRC32 crc324 = crc323;
                    final ?? r122 = deflater3;
                    ?? r113 = byteBuffer5;
                    AnonymousClass1 anonymousClass12 = anonymousClass1;
                    ByteBuffer byteBuffer6 = byteBuffer4;
                    try {
                        if (((Number) obj).intValue() <= 0) {
                            r113.flip();
                            updateKeepPosition(crc324, r113);
                            setInputBuffer(r122, r113);
                            Function0 function0 = new Function0() { // from class: io.ktor.util.DeflaterKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(DeflaterKt.deflateTo$lambda$2(r122));
                                }
                            };
                            anonymousClass12.L$0 = byteReadChannel3;
                            anonymousClass12.L$1 = byteWriteChannel4;
                            anonymousClass12.L$2 = objectPool6;
                            anonymousClass12.L$3 = crc324;
                            anonymousClass12.L$4 = r122;
                            anonymousClass12.L$5 = r113;
                            anonymousClass12.L$6 = byteBuffer6;
                            anonymousClass12.Z$0 = r12;
                            anonymousClass12.label = 3;
                            if (deflateWhile(byteWriteChannel4, r122, byteBuffer6, function0, anonymousClass12) != coroutine_suspended) {
                                byteBuffer = byteBuffer6;
                                anonymousClass1 = anonymousClass12;
                                r52 = r113;
                                r11 = r122;
                                crc32 = crc324;
                                objectPool2 = objectPool6;
                            }
                            return coroutine_suspended;
                        }
                        byteReadChannel2 = byteReadChannel3;
                        r13 = r12;
                        r54 = r52;
                        r112 = r11;
                        if (byteReadChannel2.isClosedForRead()) {
                            r54.clear();
                            anonymousClass1.L$0 = byteReadChannel2;
                            anonymousClass1.L$1 = byteWriteChannel4;
                            anonymousClass1.L$2 = objectPool2;
                            anonymousClass1.L$3 = crc32;
                            anonymousClass1.L$4 = r112;
                            anonymousClass1.L$5 = r54;
                            anonymousClass1.L$6 = byteBuffer;
                            anonymousClass1.Z$0 = r13;
                            anonymousClass1.label = 2;
                            Object available = ByteReadChannelOperations_jvmKt.readAvailable(byteReadChannel2, r54, anonymousClass1);
                            if (available != coroutine_suspended) {
                                AnonymousClass1 anonymousClass13 = anonymousClass1;
                                byteBuffer6 = byteBuffer;
                                obj = available;
                                byteReadChannel3 = byteReadChannel2;
                                objectPool6 = objectPool2;
                                crc324 = crc32;
                                r122 = r112;
                                r113 = r54;
                                anonymousClass12 = anonymousClass13;
                                r12 = r13;
                                if (((Number) obj).intValue() <= 0) {
                                }
                                byteReadChannel2 = byteReadChannel3;
                                r13 = r12;
                                r54 = r52;
                                r112 = r11;
                                if (byteReadChannel2.isClosedForRead()) {
                                    Throwable closedCause = byteReadChannel2.getClosedCause();
                                    if (closedCause != null) {
                                        throw closedCause;
                                    }
                                    r112.finish();
                                    Function0 function02 = new Function0() { // from class: io.ktor.util.DeflaterKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Boolean.valueOf(DeflaterKt.deflateTo$lambda$4(r112));
                                        }
                                    };
                                    anonymousClass1.L$0 = byteWriteChannel4;
                                    anonymousClass1.L$1 = objectPool2;
                                    anonymousClass1.L$2 = crc32;
                                    anonymousClass1.L$3 = r112;
                                    anonymousClass1.L$4 = r54;
                                    anonymousClass1.L$5 = byteBuffer;
                                    anonymousClass1.L$6 = null;
                                    anonymousClass1.Z$0 = r13;
                                    anonymousClass1.label = 4;
                                    if (deflateWhile(byteWriteChannel4, r112, byteBuffer, function02, anonymousClass1) != coroutine_suspended) {
                                        ByteBuffer byteBuffer7 = byteBuffer;
                                        byteWriteChannel2 = byteWriteChannel4;
                                        z2 = r13 == true ? 1 : 0;
                                        r14 = byteBuffer7;
                                        crc322 = crc32;
                                        r54 = r54;
                                        r112 = r112;
                                        if (z2) {
                                        }
                                        r112.end();
                                        objectPool2.recycle(r54);
                                        objectPool2.recycle(r14);
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th = th3;
                        r1 = byteBuffer6;
                        r4 = r113;
                        r5 = r122;
                        objectPool2 = objectPool6;
                    }
                } else if (r54 == 3) {
                    z3 = anonymousClass1.Z$0;
                    byteBuffer2 = (ByteBuffer) anonymousClass1.L$6;
                    ByteBuffer byteBuffer8 = (ByteBuffer) anonymousClass1.L$5;
                    Deflater deflater4 = (Deflater) anonymousClass1.L$4;
                    crc32 = (CRC32) anonymousClass1.L$3;
                    objectPool2 = (ObjectPool) anonymousClass1.L$2;
                    byteWriteChannel3 = (ByteWriteChannel) anonymousClass1.L$1;
                    byteReadChannel3 = (ByteReadChannel) anonymousClass1.L$0;
                    r52 = byteBuffer8;
                    r11 = deflater4;
                } else if (r54 == 4) {
                    z2 = anonymousClass1.Z$0;
                    ByteBuffer byteBuffer9 = (ByteBuffer) anonymousClass1.L$5;
                    ByteBuffer byteBuffer10 = (ByteBuffer) anonymousClass1.L$4;
                    Deflater deflater5 = (Deflater) anonymousClass1.L$3;
                    crc322 = (CRC32) anonymousClass1.L$2;
                    ObjectPool objectPool7 = (ObjectPool) anonymousClass1.L$1;
                    ByteWriteChannel byteWriteChannel6 = (ByteWriteChannel) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objectPool2 = objectPool7;
                        byteWriteChannel2 = byteWriteChannel6;
                        r112 = deflater5;
                        r14 = byteBuffer9;
                        r54 = byteBuffer10;
                        if (z2) {
                            anonymousClass1.L$0 = objectPool2;
                            anonymousClass1.L$1 = r112;
                            anonymousClass1.L$2 = r54;
                            anonymousClass1.L$3 = r14;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.label = 5;
                            if (putGzipTrailer(byteWriteChannel2, crc322, r112, anonymousClass1) != coroutine_suspended) {
                                r42 = r54;
                                r53 = r112;
                                objectPool4 = objectPool2;
                                r14 = r14;
                                objectPool2 = objectPool4;
                                r112 = r53;
                                r54 = r42;
                            }
                            return coroutine_suspended;
                        }
                        r112.end();
                        objectPool2.recycle(r54);
                        objectPool2.recycle(r14);
                        return Unit.INSTANCE;
                    } catch (Throwable th4) {
                        th = th4;
                        r4 = byteBuffer10;
                        r5 = deflater5;
                        objectPool2 = objectPool7;
                        r1 = byteBuffer9;
                    }
                } else {
                    if (r54 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ByteBuffer byteBuffer11 = (ByteBuffer) anonymousClass1.L$3;
                    ByteBuffer byteBuffer12 = (ByteBuffer) anonymousClass1.L$2;
                    Deflater deflater6 = (Deflater) anonymousClass1.L$1;
                    objectPool4 = (ObjectPool) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        r14 = byteBuffer11;
                        r42 = byteBuffer12;
                        r53 = deflater6;
                        objectPool2 = objectPool4;
                        r112 = r53;
                        r54 = r42;
                        r112.end();
                        objectPool2.recycle(r54);
                        objectPool2.recycle(r14);
                        return Unit.INSTANCE;
                    } catch (Throwable th5) {
                        th = th5;
                        objectPool2 = objectPool4;
                        r1 = byteBuffer11;
                        r4 = byteBuffer12;
                        r5 = deflater6;
                    }
                }
                if (byteReadChannel2.isClosedForRead()) {
                }
                return coroutine_suspended;
            } catch (Throwable th6) {
                th = th6;
                r14 = byteBuffer;
                r4 = r54;
                r5 = r112;
                r1 = r14;
            }
            ResultKt.throwOnFailure(obj);
            byteBuffer = byteBuffer2;
            r12 = z3;
            byteWriteChannel4 = byteWriteChannel3;
            byteReadChannel2 = byteReadChannel3;
            r13 = r12;
            r54 = r52;
            r112 = r11;
        } catch (Throwable th7) {
            th = th7;
        }
        r5.end();
        objectPool2.recycle(r4);
        objectPool2.recycle(r1);
        throw th;
    }

    static /* synthetic */ Object deflateTo$default(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, boolean z, ObjectPool objectPool, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            objectPool = ByteBufferPoolKt.getKtorDefaultPool();
        }
        return deflateTo(byteReadChannel, byteWriteChannel, z, objectPool, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deflateTo$lambda$2(Deflater deflater) {
        return !deflater.needsInput();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deflateTo$lambda$4(Deflater deflater) {
        return !deflater.finished();
    }

    public static /* synthetic */ ByteReadChannel deflated$default(ByteReadChannel byteReadChannel, boolean z, ObjectPool objectPool, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            objectPool = ByteBufferPoolKt.getKtorDefaultPool();
        }
        if ((i & 4) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return deflated(byteReadChannel, z, (ObjectPool<ByteBuffer>) objectPool, coroutineContext);
    }

    /* JADX INFO: renamed from: io.ktor.util.DeflaterKt$deflated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Deflater.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.DeflaterKt$deflated$1", f = "Deflater.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    static final class C63241 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $gzip;
        final /* synthetic */ ObjectPool<ByteBuffer> $pool;
        final /* synthetic */ ByteReadChannel $this_deflated;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C63241(ByteReadChannel byteReadChannel, boolean z, ObjectPool<ByteBuffer> objectPool, Continuation<? super C63241> continuation) {
            super(2, continuation);
            this.$this_deflated = byteReadChannel;
            this.$gzip = z;
            this.$pool = objectPool;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C63241 c63241 = new C63241(this.$this_deflated, this.$gzip, this.$pool, continuation);
            c63241.L$0 = obj;
            return c63241;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((C63241) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WriterScope writerScope = (WriterScope) this.L$0;
                this.label = 1;
                if (DeflaterKt.deflateTo(this.$this_deflated, writerScope.getChannel(), this.$gzip, this.$pool, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static final ByteReadChannel deflated(ByteReadChannel byteReadChannel, boolean z, ObjectPool<ByteBuffer> pool, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(byteReadChannel, "<this>");
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        return ByteWriteChannelOperationsKt.writer((CoroutineScope) GlobalScope.INSTANCE, coroutineContext, true, (Function2<? super WriterScope, ? super Continuation<? super Unit>, ? extends Object>) new C63241(byteReadChannel, z, pool, null)).getChannel();
    }

    public static /* synthetic */ ByteWriteChannel deflated$default(ByteWriteChannel byteWriteChannel, boolean z, ObjectPool objectPool, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            objectPool = ByteBufferPoolKt.getKtorDefaultPool();
        }
        if ((i & 4) != 0) {
            coroutineContext = Dispatchers.getUnconfined();
        }
        return deflated(byteWriteChannel, z, (ObjectPool<ByteBuffer>) objectPool, coroutineContext);
    }

    /* JADX INFO: renamed from: io.ktor.util.DeflaterKt$deflated$2, reason: invalid class name */
    /* JADX INFO: compiled from: Deflater.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.DeflaterKt$deflated$2", f = "Deflater.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $gzip;
        final /* synthetic */ ObjectPool<ByteBuffer> $pool;
        final /* synthetic */ ByteWriteChannel $this_deflated;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ByteWriteChannel byteWriteChannel, boolean z, ObjectPool<ByteBuffer> objectPool, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_deflated = byteWriteChannel;
            this.$gzip = z;
            this.$pool = objectPool;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_deflated, this.$gzip, this.$pool, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReaderScope readerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(readerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DeflaterKt.deflateTo(((ReaderScope) this.L$0).getChannel(), this.$this_deflated, this.$gzip, this.$pool, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static final ByteWriteChannel deflated(ByteWriteChannel byteWriteChannel, boolean z, ObjectPool<ByteBuffer> pool, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(byteWriteChannel, "<this>");
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        return ByteReadChannelOperationsKt.reader((CoroutineScope) GlobalScope.INSTANCE, coroutineContext, true, (Function2<? super ReaderScope, ? super Continuation<? super Unit>, ? extends Object>) new AnonymousClass2(byteWriteChannel, z, pool, null)).getChannel();
    }
}
