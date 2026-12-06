package io.ktor.http.cio;

import androidx.exifinterface.media.ExifInterface;
import io.ktor.http.ContentDisposition;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ReaderJob;
import io.ktor.utils.io.ReaderScope;
import io.ktor.utils.io.WriterJob;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.pool.DefaultPool;
import io.ktor.utils.io.pool.ObjectPool;
import java.io.EOFException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.unsafe.UnsafeBufferOperations;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: ChunkedTransferEncoding.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\b\u001a\u001f\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t\u001a \u0010\u0005\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0005\u0010\r\u001a!\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014\u001a \u0010\u0013\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0013\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\f*\u00020\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a,\u0010\u001d\u001a\u00020\u001a*\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010\u001f\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 \"\u0014\u0010!\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010 \"\u001e\u0010%\u001a\f\u0012\b\u0012\u00060#j\u0002`$0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&\"\u0014\u0010(\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)\"\u0014\u0010*\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+\"\u0014\u0010,\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010+*\n\u0010-\"\u00020\u00032\u00020\u0003*\n\u0010.\"\u00020\u00112\u00020\u0011¨\u0006/"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/WriterJob;", "Lio/ktor/http/cio/DecoderJob;", "decodeChunked", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteReadChannel;)Lio/ktor/utils/io/WriterJob;", "", "contentLength", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteReadChannel;J)Lio/ktor/utils/io/WriterJob;", "Lio/ktor/utils/io/ByteWriteChannel;", "out", "", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "output", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/utils/io/ReaderJob;", "Lio/ktor/http/cio/EncoderJob;", "encodeChunked", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ReaderJob;", "(Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rethrowCloseCause", "(Lio/ktor/utils/io/ByteReadChannel;)V", "", "memory", "", "startIndex", "endIndex", "writeChunk", "(Lio/ktor/utils/io/ByteWriteChannel;[BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "MAX_CHUNK_SIZE_LENGTH", "I", "CHUNK_BUFFER_POOL_SIZE", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "ChunkSizeBufferPool", "Lio/ktor/utils/io/pool/ObjectPool;", "", "CrLfShort", ExifInterface.LATITUDE_SOUTH, "CrLf", "[B", "LastChunkBytes", "DecoderJob", "EncoderJob", "ktor-http-cio"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChunkedTransferEncodingKt {
    private static final int CHUNK_BUFFER_POOL_SIZE = 2048;
    private static final short CrLfShort = 3338;
    private static final int MAX_CHUNK_SIZE_LENGTH = 128;
    private static final ObjectPool<StringBuilder> ChunkSizeBufferPool = new DefaultPool<StringBuilder>() { // from class: io.ktor.http.cio.ChunkedTransferEncodingKt$ChunkSizeBufferPool$1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.ktor.utils.io.pool.DefaultPool
        public StringBuilder produceInstance() {
            return new StringBuilder(128);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.ktor.utils.io.pool.DefaultPool
        public StringBuilder clearInstance(StringBuilder instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            StringsKt.clear(instance);
            return instance;
        }
    };
    private static final byte[] CrLf = io.ktor.utils.io.core.StringsKt.toByteArray$default("\r\n", null, 1, null);
    private static final byte[] LastChunkBytes = io.ktor.utils.io.core.StringsKt.toByteArray$default("0\r\n\r\n", null, 1, null);

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChunkedTransferEncoding.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {72, 81, EACTags.HISTORICAL_BYTES, 87, 101, 101}, m = "decodeChunked", n = {"input", "out", "chunkSizeBuffer", "totalBytesCopied", "input", "out", "chunkSizeBuffer", "totalBytesCopied", "chunkSize", "input", "out", "chunkSizeBuffer", "totalBytesCopied", "chunkSize", "input", "out", "chunkSizeBuffer", "totalBytesCopied", "chunkSize"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "J$1"})
    static final class AnonymousClass2 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.decodeChunked((ByteReadChannel) null, (ByteWriteChannel) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChunkedTransferEncoding.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2}, l = {175, 135, 140, 146, 146}, m = "encodeChunked", n = {"output", "input", "$this$read$iv", "output", "input", "result$iv", "buffer$iv$iv", "head$iv$iv", "output", "input"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1"})
    static final class C63082 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C63082(Continuation<? super C63082> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.encodeChunked(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$writeChunk$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChunkedTransferEncoding.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 3, 3, 4}, l = {164, 165, 167, 168, 169}, m = "writeChunk", n = {"$this$writeChunk", "memory", "startIndex", "endIndex", ContentDisposition.Parameters.Size, "$this$writeChunk", "memory", "startIndex", "endIndex", ContentDisposition.Parameters.Size, "$this$writeChunk", ContentDisposition.Parameters.Size, "$this$writeChunk", ContentDisposition.Parameters.Size, ContentDisposition.Parameters.Size}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "I$0", "L$0", "I$0", "I$0"})
    static final class C63091 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63091(Continuation<? super C63091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.writeChunk(null, null, 0, 0, this);
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Specify content length if known or pass -1L", replaceWith = @ReplaceWith(expression = "decodeChunked(input, -1L)", imports = {}))
    public static final WriterJob decodeChunked(CoroutineScope coroutineScope, ByteReadChannel input) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        return decodeChunked(coroutineScope, input, -1L);
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChunkedTransferEncoding.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$1", f = "ChunkedTransferEncoding.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteReadChannel $input;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ByteReadChannel byteReadChannel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$input = byteReadChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$input, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WriterScope writerScope = (WriterScope) this.L$0;
                this.label = 1;
                if (ChunkedTransferEncodingKt.decodeChunked(this.$input, writerScope.getChannel(), this) == coroutine_suspended) {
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

    public static final WriterJob decodeChunked(CoroutineScope coroutineScope, ByteReadChannel input, long j) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        return ByteWriteChannelOperationsKt.writer$default(coroutineScope, coroutineScope.getCoroutineContext(), false, (Function2) new AnonymousClass1(input, null), 2, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0129, code lost:
    
        if (r13.flush(r1) != r2) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01c3, code lost:
    
        if (r13.flushAndClose(r1) != r2) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d9 A[Catch: all -> 0x009b, TryCatch #3 {all -> 0x009b, blocks: (B:15:0x0051, B:34:0x00d1, B:36:0x00d9, B:38:0x00e2, B:40:0x00e8, B:46:0x00fe, B:50:0x0118, B:43:0x00f3, B:73:0x01a9, B:74:0x01b0, B:19:0x006e, B:22:0x0083, B:25:0x0097), top: B:95:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0169 A[Catch: all -> 0x01c9, TryCatch #2 {all -> 0x01c9, blocks: (B:59:0x0161, B:61:0x0169, B:30:0x00b0, B:67:0x017f, B:68:0x0186, B:69:0x0187, B:70:0x01a5), top: B:94:0x0161 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0187 A[Catch: all -> 0x01c9, TryCatch #2 {all -> 0x01c9, blocks: (B:59:0x0161, B:61:0x0169, B:30:0x00b0, B:67:0x017f, B:68:0x0186, B:69:0x0187, B:70:0x01a5), top: B:94:0x0161 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b1 A[PHI: r1 r3 r13
      0x01b1: PHI (r1v15 io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2) = 
      (r1v12 io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2)
      (r1v18 io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2)
     binds: [B:35:0x00d7, B:65:0x0176] A[DONT_GENERATE, DONT_INLINE]
      0x01b1: PHI (r3v18 ??) = (r3v25 ??), (r3v21 ??) binds: [B:35:0x00d7, B:65:0x0176] A[DONT_GENERATE, DONT_INLINE]
      0x01b1: PHI (r13v14 io.ktor.utils.io.ByteWriteChannel) = (r13v11 io.ktor.utils.io.ByteWriteChannel), (r13v16 io.ktor.utils.io.ByteWriteChannel) binds: [B:35:0x00d7, B:65:0x0176] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x015a -> B:17:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object decodeChunked(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass2 anonymousClass2;
        ByteWriteChannel byteWriteChannel2;
        AnonymousClass2 anonymousClass22;
        ByteWriteChannel byteWriteChannel3;
        long j;
        ByteReadChannel byteReadChannel2;
        long j2;
        long j3;
        ByteReadChannel byteReadChannel3;
        ByteWriteChannel byteWriteChannel4;
        long j4;
        ?? r16;
        ByteReadChannel byteReadChannel4;
        ?? r3;
        ?? r32;
        long j5;
        ?? r9;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        }
        Object objM14991readUTF8LineToRRvyBJ8 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r33 = anonymousClass2.label;
        int i = 1;
        try {
        } catch (Throwable th) {
            th = th;
        }
        switch (r33) {
            case 0:
                ResultKt.throwOnFailure(objM14991readUTF8LineToRRvyBJ8);
                ?? Borrow = ChunkSizeBufferPool.borrow();
                anonymousClass22 = anonymousClass2;
                long j6 = 0;
                ByteReadChannel byteReadChannel5 = byteReadChannel;
                byteWriteChannel3 = byteWriteChannel;
                int httpLineEndings = HttpParserKt.getHttpLineEndings();
                anonymousClass22.L$0 = byteReadChannel5;
                anonymousClass22.L$1 = byteWriteChannel3;
                anonymousClass22.L$2 = Borrow;
                anonymousClass22.J$0 = j6;
                anonymousClass22.label = i;
                Object objM14991readUTF8LineToRRvyBJ82 = ByteReadChannelOperationsKt.m14991readUTF8LineToRRvyBJ8(byteReadChannel5, (Appendable) Borrow, 128, httpLineEndings, anonymousClass22);
                if (objM14991readUTF8LineToRRvyBJ82 != coroutine_suspended) {
                    byteWriteChannel2 = byteWriteChannel3;
                    anonymousClass2 = anonymousClass22;
                    r33 = Borrow;
                    j = j6;
                    byteReadChannel2 = byteReadChannel5;
                    objM14991readUTF8LineToRRvyBJ8 = objM14991readUTF8LineToRRvyBJ82;
                    ?? r34 = r33;
                    if (((Boolean) objM14991readUTF8LineToRRvyBJ8).booleanValue()) {
                        if (((CharSequence) r33).length() == 0) {
                            throw new EOFException("Invalid chunk size: empty");
                        }
                        long hexLong = (r33.length() == i && r33.charAt(0) == '0') ? 0L : CharsKt.parseHexLong((CharSequence) r33);
                        if (hexLong > 0) {
                            anonymousClass2.L$0 = byteReadChannel2;
                            anonymousClass2.L$1 = byteWriteChannel2;
                            anonymousClass2.L$2 = r33;
                            anonymousClass2.J$0 = j;
                            anonymousClass2.J$1 = hexLong;
                            anonymousClass2.label = 2;
                            if (ByteReadChannelOperationsKt.copyTo(byteReadChannel2, byteWriteChannel2, hexLong, anonymousClass2) != coroutine_suspended) {
                                long j7 = hexLong;
                                byteReadChannel3 = byteReadChannel2;
                                j3 = j;
                                j2 = j7;
                                r32 = r33;
                                anonymousClass2.L$0 = byteReadChannel3;
                                anonymousClass2.L$1 = byteWriteChannel2;
                                anonymousClass2.L$2 = r32;
                                anonymousClass2.J$0 = j3;
                                anonymousClass2.J$1 = j2;
                                anonymousClass2.label = 3;
                                r3 = r32;
                                break;
                            }
                        } else {
                            long j8 = hexLong;
                            byteWriteChannel4 = byteWriteChannel2;
                            j4 = j;
                            j2 = j8;
                            r33 = r33;
                            try {
                                StringsKt.clear(r33);
                                int httpLineEndings2 = HttpParserKt.getHttpLineEndings();
                                anonymousClass2.L$0 = byteReadChannel2;
                                anonymousClass2.L$1 = byteWriteChannel4;
                                anonymousClass2.L$2 = r33;
                                anonymousClass2.J$0 = j4;
                                anonymousClass2.J$1 = j2;
                                anonymousClass2.label = 4;
                                objM14991readUTF8LineToRRvyBJ8 = ByteReadChannelOperationsKt.m14991readUTF8LineToRRvyBJ8(byteReadChannel2, (Appendable) r33, 2, httpLineEndings2, anonymousClass2);
                                if (objM14991readUTF8LineToRRvyBJ8 != coroutine_suspended) {
                                    try {
                                        r16 = r33;
                                        anonymousClass22 = anonymousClass2;
                                        byteWriteChannel3 = byteWriteChannel4;
                                        byteReadChannel4 = byteReadChannel2;
                                        if (!((Boolean) objM14991readUTF8LineToRRvyBJ8).booleanValue()) {
                                            throw new EOFException("Invalid chunk: content block of size " + j5 + " ended unexpectedly");
                                        }
                                        if (((CharSequence) r9).length() > 0) {
                                            throw new EOFException("Invalid chunk: content block should end with CR+LF");
                                        }
                                        if (j5 != 0) {
                                            j6 = j4;
                                            byteReadChannel5 = byteReadChannel4;
                                            i = 1;
                                            Borrow = r9;
                                            int httpLineEndings3 = HttpParserKt.getHttpLineEndings();
                                            anonymousClass22.L$0 = byteReadChannel5;
                                            anonymousClass22.L$1 = byteWriteChannel3;
                                            anonymousClass22.L$2 = Borrow;
                                            anonymousClass22.J$0 = j6;
                                            anonymousClass22.label = i;
                                            Object objM14991readUTF8LineToRRvyBJ822 = ByteReadChannelOperationsKt.m14991readUTF8LineToRRvyBJ8(byteReadChannel5, (Appendable) Borrow, 128, httpLineEndings3, anonymousClass22);
                                            if (objM14991readUTF8LineToRRvyBJ822 != coroutine_suspended) {
                                            }
                                        } else {
                                            byteWriteChannel2 = byteWriteChannel3;
                                            anonymousClass2 = anonymousClass22;
                                            r34 = r9;
                                            ChunkSizeBufferPool.recycle(r34);
                                            anonymousClass2.L$0 = null;
                                            anonymousClass2.L$1 = null;
                                            anonymousClass2.L$2 = null;
                                            anonymousClass2.label = 5;
                                            break;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        byteWriteChannel2 = byteWriteChannel3;
                                        anonymousClass2 = anonymousClass22;
                                        r33 = r9;
                                    }
                                    j5 = j2;
                                    r9 = r16;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                byteWriteChannel2 = byteWriteChannel4;
                            }
                        }
                        try {
                            ByteWriteChannelOperationsKt.close(byteWriteChannel2, th);
                            throw th;
                        } catch (Throwable th4) {
                            ChunkSizeBufferPool.recycle(r33);
                            anonymousClass2.L$0 = th4;
                            anonymousClass2.L$1 = null;
                            anonymousClass2.L$2 = null;
                            anonymousClass2.label = 6;
                            if (byteWriteChannel2.flushAndClose(anonymousClass2) != coroutine_suspended) {
                                throw th4;
                            }
                        }
                    } else {
                        ChunkSizeBufferPool.recycle(r34);
                        anonymousClass2.L$0 = null;
                        anonymousClass2.L$1 = null;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.label = 5;
                        break;
                    }
                }
                return coroutine_suspended;
            case 1:
                j = anonymousClass2.J$0;
                StringBuilder sb = (StringBuilder) anonymousClass2.L$2;
                byteWriteChannel2 = (ByteWriteChannel) anonymousClass2.L$1;
                byteReadChannel2 = (ByteReadChannel) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objM14991readUTF8LineToRRvyBJ8);
                r33 = sb;
                ?? r342 = r33;
                if (((Boolean) objM14991readUTF8LineToRRvyBJ8).booleanValue()) {
                }
                return coroutine_suspended;
            case 2:
                j2 = anonymousClass2.J$1;
                j3 = anonymousClass2.J$0;
                StringBuilder sb2 = (StringBuilder) anonymousClass2.L$2;
                byteWriteChannel2 = (ByteWriteChannel) anonymousClass2.L$1;
                byteReadChannel3 = (ByteReadChannel) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objM14991readUTF8LineToRRvyBJ8);
                r32 = sb2;
                anonymousClass2.L$0 = byteReadChannel3;
                anonymousClass2.L$1 = byteWriteChannel2;
                anonymousClass2.L$2 = r32;
                anonymousClass2.J$0 = j3;
                anonymousClass2.J$1 = j2;
                anonymousClass2.label = 3;
                r3 = r32;
                break;
            case 3:
                j2 = anonymousClass2.J$1;
                j3 = anonymousClass2.J$0;
                StringBuilder sb3 = (StringBuilder) anonymousClass2.L$2;
                byteWriteChannel2 = (ByteWriteChannel) anonymousClass2.L$1;
                byteReadChannel3 = (ByteReadChannel) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objM14991readUTF8LineToRRvyBJ8);
                r3 = sb3;
                ByteReadChannel byteReadChannel6 = byteReadChannel3;
                byteWriteChannel4 = byteWriteChannel2;
                j4 = j3 + j2;
                byteReadChannel2 = byteReadChannel6;
                r33 = r3;
                StringsKt.clear(r33);
                int httpLineEndings22 = HttpParserKt.getHttpLineEndings();
                anonymousClass2.L$0 = byteReadChannel2;
                anonymousClass2.L$1 = byteWriteChannel4;
                anonymousClass2.L$2 = r33;
                anonymousClass2.J$0 = j4;
                anonymousClass2.J$1 = j2;
                anonymousClass2.label = 4;
                objM14991readUTF8LineToRRvyBJ8 = ByteReadChannelOperationsKt.m14991readUTF8LineToRRvyBJ8(byteReadChannel2, (Appendable) r33, 2, httpLineEndings22, anonymousClass2);
                if (objM14991readUTF8LineToRRvyBJ8 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 4:
                j2 = anonymousClass2.J$1;
                long j9 = anonymousClass2.J$0;
                StringBuilder sb4 = (StringBuilder) anonymousClass2.L$2;
                ByteWriteChannel byteWriteChannel5 = (ByteWriteChannel) anonymousClass2.L$1;
                byteReadChannel4 = (ByteReadChannel) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objM14991readUTF8LineToRRvyBJ8);
                r16 = sb4;
                anonymousClass22 = anonymousClass2;
                byteWriteChannel3 = byteWriteChannel5;
                j4 = j9;
                j5 = j2;
                r9 = r16;
                if (!((Boolean) objM14991readUTF8LineToRRvyBJ8).booleanValue()) {
                }
                break;
            case 5:
                ResultKt.throwOnFailure(objM14991readUTF8LineToRRvyBJ8);
                return Unit.INSTANCE;
            case 6:
                Throwable th5 = (Throwable) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objM14991readUTF8LineToRRvyBJ8);
                throw th5;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChunkedTransferEncoding.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$1", f = "ChunkedTransferEncoding.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    static final class C63071 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteWriteChannel $output;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C63071(ByteWriteChannel byteWriteChannel, Continuation<? super C63071> continuation) {
            super(2, continuation);
            this.$output = byteWriteChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C63071 c63071 = new C63071(this.$output, continuation);
            c63071.L$0 = obj;
            return c63071;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReaderScope readerScope, Continuation<? super Unit> continuation) {
            return ((C63071) create(readerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReaderScope readerScope = (ReaderScope) this.L$0;
                this.label = 1;
                if (ChunkedTransferEncodingKt.encodeChunked(this.$output, readerScope.getChannel(), this) == coroutine_suspended) {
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

    public static final ReaderJob encodeChunked(ByteWriteChannel output, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        return ByteReadChannelOperationsKt.reader((CoroutineScope) GlobalScope.INSTANCE, coroutineContext, false, (Function2<? super ReaderScope, ? super Continuation<? super Unit>, ? extends Object>) new C63071(output, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b1, code lost:
    
        if (r1.getReadBuffer().exhausted() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b3, code lost:
    
        r3.L$0 = r13;
        r3.L$1 = r1;
        r3.L$2 = r1;
        r3.L$3 = null;
        r3.L$4 = null;
        r3.L$5 = null;
        r3.label = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c5, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r1, r4, r3, 1, null) != r2) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c9, code lost:
    
        r11 = r1;
        r12 = r13;
        r1 = r3;
        r3 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d2, code lost:
    
        r11 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0180, code lost:
    
        rethrowCloseCause(r1);
        r14 = io.ktor.http.cio.ChunkedTransferEncodingKt.LastChunkBytes;
        r3.L$0 = r13;
        r3.L$1 = r1;
        r3.L$2 = null;
        r3.L$3 = null;
        r3.L$4 = null;
        r3.L$5 = null;
        r3.label = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0193, code lost:
    
        r17 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01a0, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeFully$default(r13, r14, 0, 0, r17, 6, null) != r2) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a3, code lost:
    
        r4 = r13;
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01b0, code lost:
    
        if (r4.flush(r1) == r2) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01b6, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01bb, code lost:
    
        r3 = r1;
        r4 = r13;
        r1 = r17;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0180 A[EDGE_INSN: B:122:0x0180->B:81:0x0180 BREAK  A[LOOP:0: B:114:0x009d->B:125:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d9 A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:47:0x00d3, B:49:0x00d9, B:51:0x00ee, B:53:0x0109, B:54:0x0111, B:73:0x0167, B:74:0x0172), top: B:110:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0109 -> B:107:0x0132). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0127 -> B:58:0x012e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0173 -> B:114:0x009d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object encodeChunked(ByteWriteChannel byteWriteChannel, ByteReadChannel byteReadChannel, Continuation<? super Unit> continuation) throws Throwable {
        C63082 c63082;
        ByteWriteChannel byteWriteChannel2;
        C63082 c630822;
        ByteReadChannel byteReadChannel2;
        Throwable th;
        ByteReadChannel byteReadChannel3;
        ByteWriteChannel byteWriteChannel3;
        ByteReadChannel byteReadChannel4;
        if (continuation instanceof C63082) {
            c63082 = (C63082) continuation;
            if ((c63082.label & Integer.MIN_VALUE) != 0) {
                c63082.label -= Integer.MIN_VALUE;
            } else {
                c63082 = new C63082(continuation);
            }
        }
        Object obj = c63082.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63082.label;
        int i2 = 0;
        if (i != 0) {
            if (i == 1) {
                ByteReadChannel byteReadChannel5 = (ByteReadChannel) c63082.L$2;
                byteReadChannel4 = (ByteReadChannel) c63082.L$1;
                ByteWriteChannel byteWriteChannel4 = (ByteWriteChannel) c63082.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    ByteReadChannel byteReadChannel6 = byteReadChannel5;
                    c630822 = c63082;
                    byteReadChannel2 = byteReadChannel6;
                    byteWriteChannel2 = byteWriteChannel4;
                    if (byteReadChannel2.isClosedForRead()) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    byteReadChannel3 = byteReadChannel4;
                    byteWriteChannel3 = byteWriteChannel4;
                }
                byteWriteChannel3 = byteWriteChannel2;
            } else if (i == 2) {
                Ref.IntRef intRef = (Ref.IntRef) c63082.L$5;
                Segment segment = (Segment) c63082.L$4;
                Buffer bufferField = (Buffer) c63082.L$3;
                Ref.IntRef intRef2 = (Ref.IntRef) c63082.L$2;
                ByteReadChannel byteReadChannel7 = (ByteReadChannel) c63082.L$1;
                ByteWriteChannel byteWriteChannel5 = (ByteWriteChannel) c63082.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    int i3 = 0;
                    try {
                        Object objBoxInt = obj;
                        Ref.IntRef intRef3 = intRef;
                        c630822 = c63082;
                        Segment head = segment;
                        try {
                            intRef3.element = ((Number) objBoxInt).intValue();
                            int i4 = intRef2.element;
                            if (i4 != 0) {
                                if (i4 < 0) {
                                    throw new IllegalStateException("Returned negative read bytes count");
                                }
                                if (i4 > head.getSize()) {
                                    throw new IllegalStateException("Returned too many bytes");
                                }
                                bufferField.skip(i4);
                            }
                            int i5 = intRef2.element;
                            i2 = i3;
                            byteReadChannel2 = byteReadChannel7;
                            byteWriteChannel2 = byteWriteChannel5;
                            while (true) {
                                try {
                                    if (byteReadChannel2.isClosedForRead()) {
                                        break;
                                    }
                                    try {
                                        if (!byteReadChannel2.isClosedForRead()) {
                                            break;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        C63082 c630823 = c630822;
                                        byteReadChannel3 = byteReadChannel2;
                                        c63082 = c630823;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    C63082 c630824 = c630822;
                                }
                            }
                            if (byteReadChannel2.isClosedForRead()) {
                                intRef3 = new Ref.IntRef();
                                UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.INSTANCE;
                                bufferField = byteReadChannel2.getReadBuffer().getBufferField();
                                if (bufferField.exhausted()) {
                                    throw new IllegalArgumentException("Buffer is empty".toString());
                                }
                                head = bufferField.getHead();
                                Intrinsics.checkNotNull(head);
                                byte[] bArrDataAsByteArray = head.dataAsByteArray(true);
                                int pos = head.getPos();
                                i3 = i2;
                                int limit = head.getLimit();
                                if (limit == pos) {
                                    objBoxInt = Boxing.boxInt(i3);
                                    byteReadChannel7 = byteReadChannel4;
                                    byteWriteChannel5 = byteWriteChannel2;
                                    intRef2 = intRef3;
                                    intRef3.element = ((Number) objBoxInt).intValue();
                                    int i42 = intRef2.element;
                                    if (i42 != 0) {
                                    }
                                    int i52 = intRef2.element;
                                    i2 = i3;
                                    byteReadChannel2 = byteReadChannel7;
                                    byteWriteChannel2 = byteWriteChannel5;
                                    while (true) {
                                        if (byteReadChannel2.isClosedForRead()) {
                                        }
                                    }
                                    if (byteReadChannel2.isClosedForRead()) {
                                        byteReadChannel2 = byteReadChannel4;
                                        while (true) {
                                            if (byteReadChannel2.isClosedForRead()) {
                                            }
                                        }
                                        if (byteReadChannel2.isClosedForRead()) {
                                        }
                                    }
                                } else {
                                    c630822.L$0 = byteWriteChannel2;
                                    c630822.L$1 = byteReadChannel4;
                                    c630822.L$2 = intRef3;
                                    c630822.L$3 = bufferField;
                                    c630822.L$4 = head;
                                    c630822.L$5 = intRef3;
                                    c630822.label = 2;
                                    Object objWriteChunk = writeChunk(byteWriteChannel2, bArrDataAsByteArray, pos, limit, c630822);
                                    if (objWriteChunk != coroutine_suspended) {
                                        byteReadChannel7 = byteReadChannel4;
                                        byteWriteChannel5 = byteWriteChannel2;
                                        intRef2 = intRef3;
                                        segment = head;
                                        c63082 = c630822;
                                        intRef = intRef2;
                                        obj = objWriteChunk;
                                        Object objBoxInt2 = obj;
                                        Ref.IntRef intRef32 = intRef;
                                        c630822 = c63082;
                                        Segment head2 = segment;
                                        intRef32.element = ((Number) objBoxInt2).intValue();
                                        int i422 = intRef2.element;
                                        if (i422 != 0) {
                                        }
                                        int i522 = intRef2.element;
                                        i2 = i3;
                                        byteReadChannel2 = byteReadChannel7;
                                        byteWriteChannel2 = byteWriteChannel5;
                                        while (true) {
                                            if (byteReadChannel2.isClosedForRead()) {
                                            }
                                        }
                                        if (byteReadChannel2.isClosedForRead()) {
                                        }
                                    }
                                    return coroutine_suspended;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            c63082 = c630822;
                            byteReadChannel3 = byteReadChannel7;
                            byteWriteChannel3 = byteWriteChannel5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        c63082 = c630822;
                        byteReadChannel3 = byteReadChannel4;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    byteReadChannel3 = byteReadChannel7;
                    byteWriteChannel3 = byteWriteChannel5;
                    ByteWriteChannelOperationsKt.close(byteWriteChannel3, th);
                    byteReadChannel3.cancel(th);
                    throw th;
                }
                byteWriteChannel3 = byteWriteChannel2;
            } else {
                if (i != 3) {
                    if (i == 4) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th8 = (Throwable) c63082.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw th8;
                }
                byteReadChannel3 = (ByteReadChannel) c63082.L$1;
                byteWriteChannel3 = (ByteWriteChannel) c63082.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    c63082.L$0 = null;
                    c63082.L$1 = null;
                    c63082.label = 4;
                } catch (Throwable th9) {
                    th = th9;
                    ByteWriteChannelOperationsKt.close(byteWriteChannel3, th);
                    byteReadChannel3.cancel(th);
                    throw th;
                }
            }
            try {
                ByteWriteChannelOperationsKt.close(byteWriteChannel3, th);
                byteReadChannel3.cancel(th);
                throw th;
            } catch (Throwable th10) {
                c63082.L$0 = th10;
                c63082.L$1 = null;
                c63082.L$2 = null;
                c63082.L$3 = null;
                c63082.L$4 = null;
                c63082.L$5 = null;
                c63082.label = 5;
                if (byteWriteChannel3.flush(c63082) != coroutine_suspended) {
                    throw th10;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            byteWriteChannel2 = byteWriteChannel;
            c630822 = c63082;
            byteReadChannel2 = byteReadChannel;
            while (true) {
                if (byteReadChannel2.isClosedForRead()) {
                }
            }
            if (byteReadChannel2.isClosedForRead()) {
            }
            byteWriteChannel3 = byteWriteChannel2;
            ByteWriteChannelOperationsKt.close(byteWriteChannel3, th);
            byteReadChannel3.cancel(th);
            throw th;
        }
    }

    private static final void rethrowCloseCause(ByteReadChannel byteReadChannel) throws Throwable {
        Throwable closedCause = byteReadChannel instanceof ByteChannel ? ((ByteChannel) byteReadChannel).getClosedCause() : null;
        if (closedCause != null) {
            throw closedCause;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e2, code lost:
    
        if (r12.flush(r5) != r0) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057 A[PHI: r11 r12
      0x0057: PHI (r11v4 int) = (r11v3 int), (r11v11 int) binds: [B:31:0x00c1, B:19:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r12v4 io.ktor.utils.io.ByteWriteChannel) = (r12v3 io.ktor.utils.io.ByteWriteChannel), (r12v15 io.ktor.utils.io.ByteWriteChannel) binds: [B:31:0x00c1, B:19:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object writeChunk(ByteWriteChannel byteWriteChannel, byte[] bArr, int i, int i2, Continuation<? super Integer> continuation) {
        C63091 c63091;
        int i3;
        ByteWriteChannel byteWriteChannel2;
        int i4;
        byte[] bArr2;
        ByteWriteChannel byteWriteChannel3;
        byte[] bArr3;
        ByteWriteChannel byteWriteChannel4;
        if (continuation instanceof C63091) {
            c63091 = (C63091) continuation;
            if ((c63091.label & Integer.MIN_VALUE) != 0) {
                c63091.label -= Integer.MIN_VALUE;
            } else {
                c63091 = new C63091(continuation);
            }
        }
        C63091 c630912 = c63091;
        Object obj = c630912.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c630912.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            i3 = i2 - i;
            c630912.L$0 = byteWriteChannel;
            c630912.L$1 = bArr;
            c630912.I$0 = i;
            c630912.I$1 = i2;
            c630912.I$2 = i3;
            c630912.label = 1;
            if (CharsKt.writeIntHex(byteWriteChannel, i3, c630912) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i5 == 1) {
            int i6 = c630912.I$2;
            i2 = c630912.I$1;
            i = c630912.I$0;
            bArr = (byte[]) c630912.L$1;
            ByteWriteChannel byteWriteChannel5 = (ByteWriteChannel) c630912.L$0;
            ResultKt.throwOnFailure(obj);
            i3 = i6;
            byteWriteChannel = byteWriteChannel5;
        } else {
            if (i5 == 2) {
                i4 = c630912.I$2;
                int i7 = c630912.I$1;
                i = c630912.I$0;
                byte[] bArr4 = (byte[]) c630912.L$1;
                ByteWriteChannel byteWriteChannel6 = (ByteWriteChannel) c630912.L$0;
                ResultKt.throwOnFailure(obj);
                bArr2 = bArr4;
                i2 = i7;
                byteWriteChannel2 = byteWriteChannel6;
                c630912.L$0 = byteWriteChannel2;
                c630912.L$1 = null;
                c630912.I$0 = i4;
                c630912.label = 3;
                if (ByteWriteChannelOperationsKt.writeFully(byteWriteChannel2, bArr2, i, i2, c630912) != coroutine_suspended) {
                    byteWriteChannel3 = byteWriteChannel2;
                    bArr3 = CrLf;
                    c630912.L$0 = byteWriteChannel3;
                    c630912.I$0 = i4;
                    c630912.label = 4;
                    if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel3, bArr3, 0, 0, c630912, 6, null) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i5 == 3) {
                i4 = c630912.I$0;
                byteWriteChannel2 = (ByteWriteChannel) c630912.L$0;
                ResultKt.throwOnFailure(obj);
                byteWriteChannel3 = byteWriteChannel2;
                bArr3 = CrLf;
                c630912.L$0 = byteWriteChannel3;
                c630912.I$0 = i4;
                c630912.label = 4;
                if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel3, bArr3, 0, 0, c630912, 6, null) != coroutine_suspended) {
                    byteWriteChannel4 = byteWriteChannel3;
                    c630912.L$0 = null;
                    c630912.I$0 = i4;
                    c630912.label = 5;
                }
                return coroutine_suspended;
            }
            if (i5 != 4) {
                if (i5 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = c630912.I$0;
                ResultKt.throwOnFailure(obj);
                return Boxing.boxInt(i4);
            }
            i4 = c630912.I$0;
            byteWriteChannel4 = (ByteWriteChannel) c630912.L$0;
            ResultKt.throwOnFailure(obj);
            c630912.L$0 = null;
            c630912.I$0 = i4;
            c630912.label = 5;
        }
        c630912.L$0 = byteWriteChannel;
        c630912.L$1 = bArr;
        c630912.I$0 = i;
        c630912.I$1 = i2;
        c630912.I$2 = i3;
        c630912.label = 2;
        if (ByteWriteChannelOperationsKt.writeShort(byteWriteChannel, CrLfShort, c630912) != coroutine_suspended) {
            byte[] bArr5 = bArr;
            byteWriteChannel2 = byteWriteChannel;
            i4 = i3;
            bArr2 = bArr5;
            c630912.L$0 = byteWriteChannel2;
            c630912.L$1 = null;
            c630912.I$0 = i4;
            c630912.label = 3;
            if (ByteWriteChannelOperationsKt.writeFully(byteWriteChannel2, bArr2, i, i2, c630912) != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }
}
