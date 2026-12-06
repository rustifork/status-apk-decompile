package io.ktor.util;

import com.appsflyer.AppsFlyerProperties;
import io.bidmachine.displays.NativePlacementBuilder;
import io.ktor.util.cio.ByteBufferPoolKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteReadChannelOperations_jvmKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperations_jvmKt;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.pool.ObjectPool;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.CRC32;
import java.util.zip.Checksum;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.Metadata;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.io.Source;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: EncodersJvm.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0082\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a,\u0010\u0013\u001a\u00020\u0000*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0015\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, d2 = {"", "flag", "", "has", "(II)Z", "Lio/ktor/utils/io/ByteReadChannel;", "source", "gzip", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "inflate", "(Lio/ktor/utils/io/ByteReadChannel;ZLkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ByteReadChannel;", "Ljava/util/zip/Inflater;", "Lio/ktor/utils/io/ByteWriteChannel;", AppsFlyerProperties.CHANNEL, "Ljava/nio/ByteBuffer;", "buffer", "Ljava/util/zip/Checksum;", "checksum", "inflateTo", "(Ljava/util/zip/Inflater;Lio/ktor/utils/io/ByteWriteChannel;Ljava/nio/ByteBuffer;Ljava/util/zip/Checksum;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GZIP_HEADER_SIZE", "I", "Lio/ktor/util/Encoder;", "Deflate", "Lio/ktor/util/Encoder;", "getDeflate", "()Lio/ktor/util/Encoder;", "GZip", "getGZip", "ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EncodersJvmKt {
    private static final int GZIP_HEADER_SIZE = 10;
    private static final Encoder Deflate = new Encoder() { // from class: io.ktor.util.EncodersJvmKt$Deflate$1
        @Override // io.ktor.util.Encoder
        public ByteReadChannel encode(ByteReadChannel source, CoroutineContext coroutineContext) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
            return DeflaterKt.deflated$default(source, false, (ObjectPool) null, coroutineContext, 2, (Object) null);
        }

        @Override // io.ktor.util.Encoder
        public ByteWriteChannel encode(ByteWriteChannel source, CoroutineContext coroutineContext) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
            return DeflaterKt.deflated$default(source, false, (ObjectPool) null, coroutineContext, 2, (Object) null);
        }

        @Override // io.ktor.util.Encoder
        public ByteReadChannel decode(ByteReadChannel source, CoroutineContext coroutineContext) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
            return EncodersJvmKt.inflate(source, false, coroutineContext);
        }
    };
    private static final Encoder GZip = new Encoder() { // from class: io.ktor.util.EncodersJvmKt$GZip$1
        @Override // io.ktor.util.Encoder
        public ByteReadChannel encode(ByteReadChannel source, CoroutineContext coroutineContext) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
            return DeflaterKt.deflated$default(source, true, (ObjectPool) null, coroutineContext, 2, (Object) null);
        }

        @Override // io.ktor.util.Encoder
        public ByteWriteChannel encode(ByteWriteChannel source, CoroutineContext coroutineContext) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
            return DeflaterKt.deflated$default(source, true, (ObjectPool) null, coroutineContext, 2, (Object) null);
        }

        @Override // io.ktor.util.Encoder
        public ByteReadChannel decode(ByteReadChannel source, CoroutineContext coroutineContext) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
            return EncodersJvmKt.inflate$default(source, false, coroutineContext, 2, null);
        }
    };

    /* JADX INFO: renamed from: io.ktor.util.EncodersJvmKt$inflateTo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EncodersJvm.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.EncodersJvmKt", f = "EncodersJvm.kt", i = {0}, l = {171}, m = "inflateTo", n = {"inflated"}, s = {"I$0"})
    static final class C63271 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        C63271(Continuation<? super C63271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EncodersJvmKt.inflateTo(null, null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean has(int i, int i2) {
        return (i & i2) != 0;
    }

    public static final Encoder getDeflate() {
        return Deflate;
    }

    public static final Encoder getGZip() {
        return GZip;
    }

    static /* synthetic */ ByteReadChannel inflate$default(ByteReadChannel byteReadChannel, boolean z, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return inflate(byteReadChannel, z, coroutineContext);
    }

    /* JADX INFO: renamed from: io.ktor.util.EncodersJvmKt$inflate$1, reason: invalid class name */
    /* JADX INFO: compiled from: EncodersJvm.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.EncodersJvmKt$inflate$1", f = "EncodersJvm.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6}, l = {EACTags.HISTORICAL_BYTES, 99, 100, 110, 117, NativePlacementBuilder.TITLE_ASSET_ID, 135}, m = "invokeSuspend", n = {"$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "magic", "format", "flags", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "magic", "format", "flags", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "totalSize", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "totalSize", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "totalSize"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "S$0", "B$0", "B$1", "L$0", "L$1", "L$2", "L$3", "L$4", "S$0", "B$0", "B$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $gzip;
        final /* synthetic */ ByteReadChannel $source;
        byte B$0;
        byte B$1;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        short S$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, ByteReadChannel byteReadChannel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$gzip = z;
            this.$source = byteReadChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$gzip, this.$source, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x01a6, code lost:
        
            if (io.ktor.utils.io.ByteReadChannelOperationsKt.discardExact(r17.$source, r5, r17) != r0) goto L35;
         */
        /* JADX WARN: Removed duplicated region for block: B:28:0x015c  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x01b3  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x01b9  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x022d  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0257 A[Catch: all -> 0x03ee, TryCatch #2 {all -> 0x03ee, blocks: (B:7:0x0034, B:91:0x0327, B:85:0x02fa, B:87:0x0300, B:92:0x033e, B:94:0x0342, B:96:0x034a, B:98:0x036a, B:101:0x036f, B:102:0x0397, B:103:0x0398, B:104:0x03a3, B:105:0x03a4, B:106:0x03ca, B:107:0x03cb, B:111:0x03e5, B:112:0x03ec, B:71:0x0290, B:73:0x0296, B:75:0x029c, B:81:0x02e7, B:63:0x024f, B:65:0x0257, B:68:0x0276, B:70:0x027e, B:82:0x02ec, B:84:0x02f4, B:113:0x03ed, B:15:0x0083, B:62:0x0246), top: B:123:0x000b }] */
        /* JADX WARN: Removed duplicated region for block: B:70:0x027e A[Catch: all -> 0x03ee, TryCatch #2 {all -> 0x03ee, blocks: (B:7:0x0034, B:91:0x0327, B:85:0x02fa, B:87:0x0300, B:92:0x033e, B:94:0x0342, B:96:0x034a, B:98:0x036a, B:101:0x036f, B:102:0x0397, B:103:0x0398, B:104:0x03a3, B:105:0x03a4, B:106:0x03ca, B:107:0x03cb, B:111:0x03e5, B:112:0x03ec, B:71:0x0290, B:73:0x0296, B:75:0x029c, B:81:0x02e7, B:63:0x024f, B:65:0x0257, B:68:0x0276, B:70:0x027e, B:82:0x02ec, B:84:0x02f4, B:113:0x03ed, B:15:0x0083, B:62:0x0246), top: B:123:0x000b }] */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0296 A[Catch: all -> 0x03ee, TryCatch #2 {all -> 0x03ee, blocks: (B:7:0x0034, B:91:0x0327, B:85:0x02fa, B:87:0x0300, B:92:0x033e, B:94:0x0342, B:96:0x034a, B:98:0x036a, B:101:0x036f, B:102:0x0397, B:103:0x0398, B:104:0x03a3, B:105:0x03a4, B:106:0x03ca, B:107:0x03cb, B:111:0x03e5, B:112:0x03ec, B:71:0x0290, B:73:0x0296, B:75:0x029c, B:81:0x02e7, B:63:0x024f, B:65:0x0257, B:68:0x0276, B:70:0x027e, B:82:0x02ec, B:84:0x02f4, B:113:0x03ed, B:15:0x0083, B:62:0x0246), top: B:123:0x000b }] */
        /* JADX WARN: Removed duplicated region for block: B:82:0x02ec A[Catch: all -> 0x03ee, TryCatch #2 {all -> 0x03ee, blocks: (B:7:0x0034, B:91:0x0327, B:85:0x02fa, B:87:0x0300, B:92:0x033e, B:94:0x0342, B:96:0x034a, B:98:0x036a, B:101:0x036f, B:102:0x0397, B:103:0x0398, B:104:0x03a3, B:105:0x03a4, B:106:0x03ca, B:107:0x03cb, B:111:0x03e5, B:112:0x03ec, B:71:0x0290, B:73:0x0296, B:75:0x029c, B:81:0x02e7, B:63:0x024f, B:65:0x0257, B:68:0x0276, B:70:0x027e, B:82:0x02ec, B:84:0x02f4, B:113:0x03ed, B:15:0x0083, B:62:0x0246), top: B:123:0x000b }] */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0300 A[Catch: all -> 0x03ee, TryCatch #2 {all -> 0x03ee, blocks: (B:7:0x0034, B:91:0x0327, B:85:0x02fa, B:87:0x0300, B:92:0x033e, B:94:0x0342, B:96:0x034a, B:98:0x036a, B:101:0x036f, B:102:0x0397, B:103:0x0398, B:104:0x03a3, B:105:0x03a4, B:106:0x03ca, B:107:0x03cb, B:111:0x03e5, B:112:0x03ec, B:71:0x0290, B:73:0x0296, B:75:0x029c, B:81:0x02e7, B:63:0x024f, B:65:0x0257, B:68:0x0276, B:70:0x027e, B:82:0x02ec, B:84:0x02f4, B:113:0x03ed, B:15:0x0083, B:62:0x0246), top: B:123:0x000b }] */
        /* JADX WARN: Removed duplicated region for block: B:92:0x033e A[Catch: all -> 0x03ee, TryCatch #2 {all -> 0x03ee, blocks: (B:7:0x0034, B:91:0x0327, B:85:0x02fa, B:87:0x0300, B:92:0x033e, B:94:0x0342, B:96:0x034a, B:98:0x036a, B:101:0x036f, B:102:0x0397, B:103:0x0398, B:104:0x03a3, B:105:0x03a4, B:106:0x03ca, B:107:0x03cb, B:111:0x03e5, B:112:0x03ec, B:71:0x0290, B:73:0x0296, B:75:0x029c, B:81:0x02e7, B:63:0x024f, B:65:0x0257, B:68:0x0276, B:70:0x027e, B:82:0x02ec, B:84:0x02f4, B:113:0x03ed, B:15:0x0083, B:62:0x0246), top: B:123:0x000b }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x027c -> B:63:0x024f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x027e -> B:71:0x0290). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x02c3 -> B:79:0x02cb). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x0326 -> B:91:0x0327). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws EOFException {
            WriterScope writerScope;
            ByteBuffer byteBufferBorrow;
            ByteBuffer byteBufferBorrow2;
            Inflater inflater;
            CRC32 crc32;
            Object packet;
            short shortLittleEndian;
            byte b;
            byte b2;
            ByteBuffer byteBuffer;
            WriterScope writerScope2;
            Object obj2;
            ByteBuffer byteBuffer2;
            byte b3;
            Inflater inflater2;
            short s;
            WriterScope writerScope3;
            ByteBuffer byteBuffer3;
            CRC32 crc322;
            byte b4;
            Inflater inflater3;
            ByteBuffer byteBuffer4;
            CRC32 crc323;
            Ref.IntRef intRef;
            WriterScope writerScope4;
            Object available;
            ByteBuffer byteBuffer5;
            ByteBuffer byteBuffer6;
            Inflater inflater4;
            WriterScope writerScope5;
            CRC32 crc324;
            Ref.IntRef intRef2;
            Object objInflateTo;
            WriterScope writerScope6;
            Ref.IntRef intRef3;
            int i;
            CRC32 crc325;
            Ref.IntRef intRef4;
            int i2;
            Object objInflateTo2;
            Ref.IntRef intRef5;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        writerScope = (WriterScope) this.L$0;
                        byteBufferBorrow = ByteBufferPoolKt.getKtorDefaultPool().borrow();
                        byteBufferBorrow2 = ByteBufferPoolKt.getKtorDefaultPool().borrow();
                        inflater = new Inflater(true);
                        crc32 = new CRC32();
                        if (this.$gzip) {
                            this.L$0 = writerScope;
                            this.L$1 = byteBufferBorrow;
                            this.L$2 = byteBufferBorrow2;
                            this.L$3 = inflater;
                            this.L$4 = crc32;
                            this.label = 1;
                            packet = ByteReadChannelOperationsKt.readPacket(this.$source, 10, this);
                            if (packet != coroutine_suspended) {
                                Source source = (Source) packet;
                                shortLittleEndian = ByteReadPacketKt.readShortLittleEndian(source);
                                b = source.readByte();
                                b2 = source.readByte();
                                ByteReadPacketKt.discard$default(source, 0L, 1, null);
                                if ((b2 & 4) == 0) {
                                    this.L$0 = writerScope;
                                    this.L$1 = byteBufferBorrow;
                                    this.L$2 = byteBufferBorrow2;
                                    this.L$3 = inflater;
                                    this.L$4 = crc32;
                                    this.S$0 = shortLittleEndian;
                                    this.B$0 = b;
                                    this.B$1 = b2;
                                    this.label = 2;
                                    obj2 = ByteReadChannelOperationsKt.readShort(this.$source, this);
                                    if (obj2 != coroutine_suspended) {
                                        byteBuffer2 = byteBufferBorrow;
                                        b3 = b;
                                        inflater2 = inflater;
                                        s = shortLittleEndian;
                                        writerScope3 = writerScope;
                                        byteBuffer3 = byteBufferBorrow2;
                                        crc322 = crc32;
                                        b4 = b2;
                                        long jShortValue = ((Number) obj2).shortValue();
                                        this.L$0 = writerScope3;
                                        this.L$1 = byteBuffer2;
                                        this.L$2 = byteBuffer3;
                                        this.L$3 = inflater2;
                                        this.L$4 = crc322;
                                        this.S$0 = s;
                                        this.B$0 = b3;
                                        this.B$1 = b4;
                                        this.label = 3;
                                    }
                                    break;
                                } else {
                                    byteBuffer = byteBufferBorrow2;
                                    writerScope2 = writerScope;
                                    if (shortLittleEndian == -29921) {
                                        throw new IllegalStateException(("GZIP magic invalid: " + ((int) shortLittleEndian)).toString());
                                    }
                                    if (b == 8) {
                                        if (!EncodersJvmKt.has(b2, 8)) {
                                            if (!EncodersJvmKt.has(b2, 16)) {
                                                if (EncodersJvmKt.has(b2, 2)) {
                                                    this.L$0 = writerScope2;
                                                    this.L$1 = byteBufferBorrow;
                                                    this.L$2 = byteBuffer;
                                                    this.L$3 = inflater;
                                                    this.L$4 = crc32;
                                                    this.label = 4;
                                                    if (ByteReadChannelOperationsKt.discardExact(this.$source, 2L, this) != coroutine_suspended) {
                                                        inflater3 = inflater;
                                                        byteBuffer4 = byteBufferBorrow;
                                                        byteBufferBorrow = byteBuffer4;
                                                        writerScope = writerScope2;
                                                        inflater = inflater3;
                                                        byteBufferBorrow2 = byteBuffer;
                                                    }
                                                } else {
                                                    writerScope = writerScope2;
                                                    byteBufferBorrow2 = byteBuffer;
                                                }
                                            } else {
                                                throw new IllegalStateException("Gzip file comment not supported".toString());
                                            }
                                        } else {
                                            throw new IllegalStateException("Gzip file name not supported".toString());
                                        }
                                    } else {
                                        throw new IllegalStateException(("Deflater method unsupported: " + ((int) b) + '.').toString());
                                    }
                                }
                            }
                            return coroutine_suspended;
                        }
                        crc323 = crc32;
                        intRef = new Ref.IntRef();
                        writerScope4 = writerScope;
                        if (!this.$source.isClosedForRead()) {
                            this.L$0 = writerScope4;
                            this.L$1 = byteBufferBorrow;
                            this.L$2 = byteBufferBorrow2;
                            this.L$3 = inflater;
                            this.L$4 = crc323;
                            this.L$5 = intRef;
                            this.L$6 = null;
                            this.label = 5;
                            available = ByteReadChannelOperations_jvmKt.readAvailable(this.$source, byteBufferBorrow, this);
                            if (available == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (((Number) available).intValue() > 0) {
                                byteBufferBorrow.flip();
                                inflater.setInput(byteBufferBorrow.array(), byteBufferBorrow.position(), byteBufferBorrow.remaining());
                                if (inflater.needsInput() && !inflater.finished()) {
                                    int i3 = intRef.element;
                                    this.L$0 = writerScope4;
                                    this.L$1 = byteBufferBorrow;
                                    this.L$2 = byteBufferBorrow2;
                                    this.L$3 = inflater;
                                    this.L$4 = crc323;
                                    this.L$5 = intRef;
                                    this.L$6 = intRef;
                                    this.I$0 = i3;
                                    this.label = 6;
                                    objInflateTo = EncodersJvmKt.inflateTo(inflater, writerScope4.getChannel(), byteBufferBorrow2, crc323, this);
                                    if (objInflateTo != coroutine_suspended) {
                                        writerScope6 = writerScope4;
                                        byteBuffer5 = byteBufferBorrow;
                                        intRef3 = intRef;
                                        byteBuffer6 = byteBufferBorrow2;
                                        i = i3;
                                        inflater4 = inflater;
                                        crc325 = crc323;
                                        intRef4 = intRef3;
                                        intRef4.element = i + ((Number) objInflateTo).intValue();
                                        byteBuffer5.position(byteBuffer5.limit() - inflater4.getRemaining());
                                        intRef = intRef3;
                                        crc323 = crc325;
                                        inflater = inflater4;
                                        byteBufferBorrow2 = byteBuffer6;
                                        byteBufferBorrow = byteBuffer5;
                                        writerScope4 = writerScope6;
                                        if (inflater.needsInput()) {
                                        }
                                        byteBufferBorrow.compact();
                                    }
                                    return coroutine_suspended;
                                }
                                byteBufferBorrow.compact();
                            }
                            if (!this.$source.isClosedForRead()) {
                                Throwable closedCause = this.$source.getClosedCause();
                                if (closedCause != null) {
                                    throw closedCause;
                                }
                                byteBufferBorrow.flip();
                                writerScope5 = writerScope4;
                                crc324 = crc323;
                                intRef2 = intRef;
                                if (!inflater.finished()) {
                                    i2 = intRef2.element;
                                    this.L$0 = writerScope5;
                                    this.L$1 = byteBufferBorrow;
                                    this.L$2 = byteBufferBorrow2;
                                    this.L$3 = inflater;
                                    this.L$4 = crc324;
                                    this.L$5 = intRef2;
                                    this.L$6 = intRef2;
                                    this.I$0 = i2;
                                    this.label = 7;
                                    objInflateTo2 = EncodersJvmKt.inflateTo(inflater, writerScope5.getChannel(), byteBufferBorrow2, crc324, this);
                                    if (objInflateTo2 != coroutine_suspended) {
                                        intRef5 = intRef2;
                                        intRef2.element = i2 + ((Number) objInflateTo2).intValue();
                                        byteBufferBorrow.position(byteBufferBorrow.limit() - inflater.getRemaining());
                                        intRef2 = intRef5;
                                        if (!inflater.finished()) {
                                            if (this.$gzip) {
                                                if (byteBufferBorrow.remaining() != 8) {
                                                    throw new IllegalStateException(("Expected 8 bytes in the trailer. Actual: " + byteBufferBorrow.remaining() + " $").toString());
                                                }
                                                byteBufferBorrow.order(ByteOrder.LITTLE_ENDIAN);
                                                int i4 = byteBufferBorrow.getInt(byteBufferBorrow.position());
                                                int i5 = byteBufferBorrow.getInt(byteBufferBorrow.position() + 4);
                                                if (((int) crc324.getValue()) != i4) {
                                                    throw new IllegalStateException("Gzip checksum invalid.".toString());
                                                }
                                                if (intRef2.element != i5) {
                                                    throw new IllegalStateException(("Gzip size invalid. Expected " + i5 + ", actual " + intRef2.element).toString());
                                                }
                                            } else if (byteBufferBorrow.hasRemaining()) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            inflater.end();
                                            ByteBufferPoolKt.getKtorDefaultPool().recycle(byteBufferBorrow);
                                            ByteBufferPoolKt.getKtorDefaultPool().recycle(byteBufferBorrow2);
                                            return Unit.INSTANCE;
                                        }
                                    }
                                    return coroutine_suspended;
                                }
                            }
                        }
                        break;
                    case 1:
                        crc32 = (CRC32) this.L$4;
                        inflater = (Inflater) this.L$3;
                        byteBufferBorrow2 = (ByteBuffer) this.L$2;
                        byteBufferBorrow = (ByteBuffer) this.L$1;
                        writerScope = (WriterScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        packet = obj;
                        Source source2 = (Source) packet;
                        shortLittleEndian = ByteReadPacketKt.readShortLittleEndian(source2);
                        b = source2.readByte();
                        b2 = source2.readByte();
                        ByteReadPacketKt.discard$default(source2, 0L, 1, null);
                        if ((b2 & 4) == 0) {
                        }
                        break;
                    case 2:
                        b4 = this.B$1;
                        b3 = this.B$0;
                        s = this.S$0;
                        crc322 = (CRC32) this.L$4;
                        inflater2 = (Inflater) this.L$3;
                        byteBuffer3 = (ByteBuffer) this.L$2;
                        byteBuffer2 = (ByteBuffer) this.L$1;
                        writerScope3 = (WriterScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        obj2 = obj;
                        long jShortValue2 = ((Number) obj2).shortValue();
                        this.L$0 = writerScope3;
                        this.L$1 = byteBuffer2;
                        this.L$2 = byteBuffer3;
                        this.L$3 = inflater2;
                        this.L$4 = crc322;
                        this.S$0 = s;
                        this.B$0 = b3;
                        this.B$1 = b4;
                        this.label = 3;
                        break;
                    case 3:
                        b4 = this.B$1;
                        b3 = this.B$0;
                        s = this.S$0;
                        crc322 = (CRC32) this.L$4;
                        inflater2 = (Inflater) this.L$3;
                        byteBuffer3 = (ByteBuffer) this.L$2;
                        byteBuffer2 = (ByteBuffer) this.L$1;
                        writerScope3 = (WriterScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        b2 = b4;
                        b = b3;
                        crc32 = crc322;
                        byteBuffer = byteBuffer3;
                        writerScope2 = writerScope3;
                        shortLittleEndian = s;
                        inflater = inflater2;
                        byteBufferBorrow = byteBuffer2;
                        if (shortLittleEndian == -29921) {
                        }
                        break;
                    case 4:
                        crc32 = (CRC32) this.L$4;
                        inflater3 = (Inflater) this.L$3;
                        byteBuffer = (ByteBuffer) this.L$2;
                        byteBuffer4 = (ByteBuffer) this.L$1;
                        writerScope2 = (WriterScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        byteBufferBorrow = byteBuffer4;
                        writerScope = writerScope2;
                        inflater = inflater3;
                        byteBufferBorrow2 = byteBuffer;
                        crc323 = crc32;
                        intRef = new Ref.IntRef();
                        writerScope4 = writerScope;
                        if (!this.$source.isClosedForRead()) {
                        }
                        break;
                    case 5:
                        intRef = (Ref.IntRef) this.L$5;
                        crc323 = (CRC32) this.L$4;
                        inflater = (Inflater) this.L$3;
                        byteBufferBorrow2 = (ByteBuffer) this.L$2;
                        byteBufferBorrow = (ByteBuffer) this.L$1;
                        writerScope4 = (WriterScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        available = obj;
                        if (((Number) available).intValue() > 0) {
                        }
                        if (!this.$source.isClosedForRead()) {
                        }
                        break;
                    case 6:
                        i = this.I$0;
                        intRef4 = (Ref.IntRef) this.L$6;
                        intRef3 = (Ref.IntRef) this.L$5;
                        crc325 = (CRC32) this.L$4;
                        inflater4 = (Inflater) this.L$3;
                        byteBuffer6 = (ByteBuffer) this.L$2;
                        byteBuffer5 = (ByteBuffer) this.L$1;
                        writerScope6 = (WriterScope) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objInflateTo = obj;
                            intRef4.element = i + ((Number) objInflateTo).intValue();
                            byteBuffer5.position(byteBuffer5.limit() - inflater4.getRemaining());
                            intRef = intRef3;
                            crc323 = crc325;
                            inflater = inflater4;
                            byteBufferBorrow2 = byteBuffer6;
                            byteBufferBorrow = byteBuffer5;
                            writerScope4 = writerScope6;
                            if (inflater.needsInput()) {
                            }
                            byteBufferBorrow.compact();
                            if (!this.$source.isClosedForRead()) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            Inflater inflater5 = inflater4;
                            ByteBuffer byteBuffer7 = byteBuffer6;
                            ByteBuffer byteBuffer8 = byteBuffer5;
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                inflater5.end();
                                ByteBufferPoolKt.getKtorDefaultPool().recycle(byteBuffer8);
                                ByteBufferPoolKt.getKtorDefaultPool().recycle(byteBuffer7);
                                throw th2;
                            }
                        }
                        break;
                    case 7:
                        i2 = this.I$0;
                        intRef2 = (Ref.IntRef) this.L$6;
                        Ref.IntRef intRef6 = (Ref.IntRef) this.L$5;
                        crc324 = (CRC32) this.L$4;
                        inflater = (Inflater) this.L$3;
                        byteBufferBorrow2 = (ByteBuffer) this.L$2;
                        byteBufferBorrow = (ByteBuffer) this.L$1;
                        writerScope5 = (WriterScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        intRef5 = intRef6;
                        objInflateTo2 = obj;
                        intRef2.element = i2 + ((Number) objInflateTo2).intValue();
                        byteBufferBorrow.position(byteBufferBorrow.limit() - inflater.getRemaining());
                        intRef2 = intRef5;
                        if (!inflater.finished()) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel inflate(ByteReadChannel byteReadChannel, boolean z, CoroutineContext coroutineContext) {
        return ByteWriteChannelOperationsKt.writer$default((CoroutineScope) GlobalScope.INSTANCE, coroutineContext, false, (Function2) new AnonymousClass1(z, byteReadChannel, null), 2, (Object) null).getChannel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object inflateTo(Inflater inflater, ByteWriteChannel byteWriteChannel, ByteBuffer byteBuffer, Checksum checksum, Continuation<? super Integer> continuation) throws DataFormatException {
        C63271 c63271;
        int iInflate;
        if (continuation instanceof C63271) {
            c63271 = (C63271) continuation;
            if ((c63271.label & Integer.MIN_VALUE) != 0) {
                c63271.label -= Integer.MIN_VALUE;
            } else {
                c63271 = new C63271(continuation);
            }
        }
        Object obj = c63271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63271.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            byteBuffer.clear();
            iInflate = inflater.inflate(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.position() + iInflate);
            byteBuffer.flip();
            DeflaterKt.updateKeepPosition(checksum, byteBuffer);
            c63271.I$0 = iInflate;
            c63271.label = 1;
            if (ByteWriteChannelOperations_jvmKt.writeFully(byteWriteChannel, byteBuffer, c63271) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iInflate = c63271.I$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxInt(iInflate);
    }
}
