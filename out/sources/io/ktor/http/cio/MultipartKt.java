package io.ktor.http.cio;

import androidx.collection.SieveCacheKt;
import com.facebook.imageutils.JfifUtil;
import com.google.common.base.Ascii;
import io.ktor.http.ContentType;
import io.ktor.http.cio.MultipartEvent;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.http.cio.internals.UnsupportedMediaTypeExceptionCIO;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.CountedByteReadChannel;
import io.ktor.utils.io.CountedByteReadChannelKt;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.core.StringsKt;
import java.io.EOFException;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.io.Source;
import kotlinx.io.bytestring.ByteString;
import kotlinx.io.bytestring.ByteStringKt;

/* JADX INFO: compiled from: Multipart.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0004\u001a2\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\b\u0010\t\u001a\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u000b\u0010\f\u001a8\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001c\u0010\u0012\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0000H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019\u001a;\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u001d\u001a;\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\u00142\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u001f\u001a\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010$\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)\"\u0014\u0010*\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+\"\u0014\u0010-\u001a\u00020,8\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010.\"\u0014\u0010/\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010+¨\u00060"}, d2 = {"Lkotlinx/io/bytestring/ByteString;", "boundary", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/ByteWriteChannel;", "output", "", "limit", "parsePreambleImpl", "(Lkotlinx/io/bytestring/ByteString;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/cio/HttpHeadersMap;", "parsePartHeadersImpl", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "boundaryPrefixed", "headers", "parsePartBodyImpl", "(Lkotlinx/io/bytestring/ByteString;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/http/cio/HttpHeadersMap;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prefix", "skipIfFoundReadCount", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlinx/io/bytestring/ByteString;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", "maxPartSize", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lio/ktor/http/cio/MultipartEvent;", "parseMultipart", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/http/cio/HttpHeadersMap;J)Lkotlinx/coroutines/channels/ReceiveChannel;", "", "contentType", "contentLength", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/CharSequence;Ljava/lang/Long;J)Lkotlinx/coroutines/channels/ReceiveChannel;", "totalLength", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/io/bytestring/ByteString;Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/Long;J)Lkotlinx/coroutines/channels/ReceiveChannel;", "", "findBoundary", "(Ljava/lang/CharSequence;)I", "", "parseBoundaryInternal", "(Ljava/lang/CharSequence;)[B", "actual", "", "throwLimitExceeded", "(JJ)Ljava/lang/Void;", "CrLf", "Lkotlinx/io/bytestring/ByteString;", "", "PrefixChar", "B", "PrefixString", "ktor-http-cio"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MultipartKt {
    private static final ByteString CrLf = new ByteString(StringsKt.toByteArray$default("\r\n", null, 1, null), 0, 0, 6, null);
    private static final byte PrefixChar = 45;
    private static final ByteString PrefixString = ByteStringKt.ByteString(PrefixChar, PrefixChar);

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parsePartBodyImpl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Multipart.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.MultipartKt", f = "Multipart.kt", i = {0, 1, 1, 1, 2, 3}, l = {132, 133, 133, 136}, m = "parsePartBodyImpl", n = {"output", "boundaryPrefixed", "input", "output", "output", "byteCount"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "J$0"})
    static final class C63121 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C63121(Continuation<? super C63121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultipartKt.parsePartBodyImpl(null, null, null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parsePartHeadersImpl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Multipart.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.MultipartKt", f = "Multipart.kt", i = {0}, l = {113}, m = "parsePartHeadersImpl", n = {"builder"}, s = {"L$0"})
    static final class C63131 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63131(Continuation<? super C63131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultipartKt.parsePartHeadersImpl(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$skipIfFoundReadCount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Multipart.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.MultipartKt", f = "Multipart.kt", i = {0}, l = {143}, m = "skipIfFoundReadCount", n = {"prefix"}, s = {"L$0"})
    static final class C63141 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63141(Continuation<? super C63141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultipartKt.skipIfFoundReadCount(null, null, this);
        }
    }

    static /* synthetic */ Object parsePreambleImpl$default(ByteString byteString, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            j = Long.MAX_VALUE;
        }
        return parsePreambleImpl(byteString, byteReadChannel, byteWriteChannel, j, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object parsePreambleImpl(ByteString byteString, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j, Continuation<? super Long> continuation) {
        return ByteReadChannelOperationsKt.readUntil(byteReadChannel, byteString, byteWriteChannel, j, true, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object parsePartHeadersImpl(ByteReadChannel byteReadChannel, Continuation<? super HttpHeadersMap> continuation) throws Throwable {
        C63131 c63131;
        Throwable th;
        CharArrayBuilder charArrayBuilder;
        if (continuation instanceof C63131) {
            c63131 = (C63131) continuation;
            if ((c63131.label & Integer.MIN_VALUE) != 0) {
                c63131.label -= Integer.MIN_VALUE;
            } else {
                c63131 = new C63131(continuation);
            }
        }
        C63131 c631312 = c63131;
        Object headers$default = c631312.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c631312.label;
        if (i == 0) {
            ResultKt.throwOnFailure(headers$default);
            CharArrayBuilder charArrayBuilder2 = new CharArrayBuilder(null, 1, null);
            try {
                c631312.L$0 = charArrayBuilder2;
                c631312.label = 1;
                headers$default = HttpParserKt.parseHeaders$default(byteReadChannel, charArrayBuilder2, null, c631312, 4, null);
                if (headers$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                charArrayBuilder = charArrayBuilder2;
            } catch (Throwable th2) {
                th = th2;
                charArrayBuilder = charArrayBuilder2;
                charArrayBuilder.release();
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            charArrayBuilder = (CharArrayBuilder) c631312.L$0;
            try {
                ResultKt.throwOnFailure(headers$default);
            } catch (Throwable th3) {
                th = th3;
                charArrayBuilder.release();
                throw th;
            }
        }
        HttpHeadersMap httpHeadersMap = (HttpHeadersMap) headers$default;
        if (httpHeadersMap != null) {
            return httpHeadersMap;
        }
        throw new EOFException("Failed to parse multipart headers: unexpected end of stream");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f8, code lost:
    
        if (r3.flush(r6) != r7) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object parsePartBodyImpl(ByteString byteString, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, HttpHeadersMap httpHeadersMap, long j, Continuation<? super Long> continuation) throws Throwable {
        C63121 c63121;
        ByteReadChannel byteReadChannel2;
        ByteString byteString2;
        Object objCopyTo;
        ByteWriteChannel byteWriteChannel2;
        ByteWriteChannel byteWriteChannel3;
        long jLongValue;
        long j2;
        ByteWriteChannel byteWriteChannel4 = byteWriteChannel;
        if (continuation instanceof C63121) {
            c63121 = (C63121) continuation;
            if ((c63121.label & Integer.MIN_VALUE) != 0) {
                c63121.label -= Integer.MIN_VALUE;
            } else {
                c63121 = new C63121(continuation);
            }
        }
        C63121 c631212 = c63121;
        Object until = c631212.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c631212.label;
        if (i == 0) {
            ResultKt.throwOnFailure(until);
            CharSequence charSequence = httpHeadersMap.get("Content-Length");
            Long lBoxLong = charSequence != null ? Boxing.boxLong(CharsKt.parseDecLong(charSequence)) : null;
            if (lBoxLong == null) {
                c631212.L$0 = byteWriteChannel4;
                c631212.label = 1;
                until = ByteReadChannelOperationsKt.readUntil(byteReadChannel, byteString, byteWriteChannel4, j, true, c631212);
                if (until != coroutine_suspended) {
                    byteWriteChannel2 = byteWriteChannel4;
                    byteWriteChannel3 = byteWriteChannel2;
                    jLongValue = ((Number) until).longValue();
                    c631212.L$0 = null;
                    c631212.J$0 = jLongValue;
                    c631212.label = 4;
                }
            } else {
                byteReadChannel2 = byteReadChannel;
                if (!new LongRange(0L, j).contains(lBoxLong.longValue())) {
                    throwLimitExceeded(lBoxLong.longValue(), j);
                    throw new KotlinNothingValueException();
                }
                long jLongValue2 = lBoxLong.longValue();
                byteString2 = byteString;
                c631212.L$0 = byteString2;
                c631212.L$1 = byteReadChannel2;
                c631212.L$2 = byteWriteChannel4;
                c631212.label = 2;
                objCopyTo = ByteReadChannelOperationsKt.copyTo(byteReadChannel2, byteWriteChannel4, jLongValue2, c631212);
                if (objCopyTo != coroutine_suspended) {
                    long jLongValue3 = ((Number) objCopyTo).longValue();
                    c631212.L$0 = byteWriteChannel4;
                    c631212.L$1 = null;
                    c631212.L$2 = null;
                    c631212.J$0 = jLongValue3;
                    c631212.label = 3;
                    until = skipIfFoundReadCount(byteReadChannel2, byteString2, c631212);
                    if (until != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            byteWriteChannel2 = (ByteWriteChannel) c631212.L$0;
            ResultKt.throwOnFailure(until);
            byteWriteChannel3 = byteWriteChannel2;
            jLongValue = ((Number) until).longValue();
            c631212.L$0 = null;
            c631212.J$0 = jLongValue;
            c631212.label = 4;
        } else {
            if (i == 2) {
                ByteWriteChannel byteWriteChannel5 = (ByteWriteChannel) c631212.L$2;
                ByteReadChannel byteReadChannel3 = (ByteReadChannel) c631212.L$1;
                ByteString byteString3 = (ByteString) c631212.L$0;
                ResultKt.throwOnFailure(until);
                objCopyTo = until;
                byteString2 = byteString3;
                byteWriteChannel4 = byteWriteChannel5;
                byteReadChannel2 = byteReadChannel3;
                long jLongValue32 = ((Number) objCopyTo).longValue();
                c631212.L$0 = byteWriteChannel4;
                c631212.L$1 = null;
                c631212.L$2 = null;
                c631212.J$0 = jLongValue32;
                c631212.label = 3;
                until = skipIfFoundReadCount(byteReadChannel2, byteString2, c631212);
                if (until != coroutine_suspended) {
                    byteWriteChannel3 = byteWriteChannel4;
                    j2 = jLongValue32;
                    jLongValue = j2 + ((Number) until).longValue();
                    c631212.L$0 = null;
                    c631212.J$0 = jLongValue;
                    c631212.label = 4;
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jLongValue = c631212.J$0;
                ResultKt.throwOnFailure(until);
                return Boxing.boxLong(jLongValue);
            }
            j2 = c631212.J$0;
            byteWriteChannel3 = (ByteWriteChannel) c631212.L$0;
            ResultKt.throwOnFailure(until);
            jLongValue = j2 + ((Number) until).longValue();
            c631212.L$0 = null;
            c631212.J$0 = jLongValue;
            c631212.label = 4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object skipIfFoundReadCount(ByteReadChannel byteReadChannel, ByteString byteString, Continuation<? super Long> continuation) {
        C63141 c63141;
        if (continuation instanceof C63141) {
            c63141 = (C63141) continuation;
            if ((c63141.label & Integer.MIN_VALUE) != 0) {
                c63141.label -= Integer.MIN_VALUE;
            } else {
                c63141 = new C63141(continuation);
            }
        }
        Object objSkipIfFound = c63141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63141.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSkipIfFound);
            c63141.L$0 = byteString;
            c63141.label = 1;
            objSkipIfFound = ByteReadChannelOperationsKt.skipIfFound(byteReadChannel, byteString, c63141);
            if (objSkipIfFound == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteString = (ByteString) c63141.L$0;
            ResultKt.throwOnFailure(objSkipIfFound);
        }
        return Boxing.boxLong(((Boolean) objSkipIfFound).booleanValue() ? byteString.getSize() : 0L);
    }

    public static /* synthetic */ ReceiveChannel parseMultipart$default(CoroutineScope coroutineScope, ByteReadChannel byteReadChannel, HttpHeadersMap httpHeadersMap, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = Long.MAX_VALUE;
        }
        return parseMultipart(coroutineScope, byteReadChannel, httpHeadersMap, j);
    }

    public static final ReceiveChannel<MultipartEvent> parseMultipart(CoroutineScope coroutineScope, ByteReadChannel input, HttpHeadersMap headers, long j) throws UnsupportedMediaTypeExceptionCIO {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(headers, "headers");
        CharSequence charSequence = headers.get("Content-Type");
        if (charSequence == null) {
            throw new UnsupportedMediaTypeExceptionCIO("Failed to parse multipart: no Content-Type header");
        }
        CharSequence charSequence2 = headers.get("Content-Length");
        return parseMultipart(coroutineScope, input, charSequence, charSequence2 != null ? Long.valueOf(CharsKt.parseDecLong(charSequence2)) : null, j);
    }

    public static /* synthetic */ ReceiveChannel parseMultipart$default(CoroutineScope coroutineScope, ByteReadChannel byteReadChannel, CharSequence charSequence, Long l, long j, int i, Object obj) {
        if ((i & 8) != 0) {
            j = Long.MAX_VALUE;
        }
        return parseMultipart(coroutineScope, byteReadChannel, charSequence, l, j);
    }

    public static final ReceiveChannel<MultipartEvent> parseMultipart(CoroutineScope coroutineScope, ByteReadChannel input, CharSequence contentType, Long l, long j) throws UnsupportedMediaTypeExceptionCIO {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        if (!ContentType.MultiPart.INSTANCE.contains(contentType)) {
            throw new UnsupportedMediaTypeExceptionCIO("Failed to parse multipart: Content-Type should be multipart/* but it is " + ((Object) contentType));
        }
        return parseMultipart(coroutineScope, new ByteString(parseBoundaryInternal(contentType), 0, 0, 6, null), input, l, j);
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parseMultipart$1, reason: invalid class name */
    /* JADX INFO: compiled from: Multipart.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lio/ktor/http/cio/MultipartEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.MultipartKt$parseMultipart$1", f = "Multipart.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 9, 9, 9, 12}, l = {208, 211, 214, JfifUtil.MARKER_RST7, JfifUtil.MARKER_SOS, JfifUtil.MARKER_APP1, 229, 236, 248, 249, 256, 256, 259, 261}, m = "invokeSuspend", n = {"$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "body", "headers", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "body", "headers", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "body", "headers", "headersMap", "readBeforeParse", "$this$produce", "countedInput", "readBeforeParse", "$this$produce", "countedInput", "readBeforeParse", "$this$produce"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super MultipartEvent>, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteString $boundaryPrefixed;
        final /* synthetic */ ByteReadChannel $input;
        final /* synthetic */ long $maxPartSize;
        final /* synthetic */ Long $totalLength;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ByteReadChannel byteReadChannel, ByteString byteString, long j, Long l, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$input = byteReadChannel;
            this.$boundaryPrefixed = byteString;
            this.$maxPartSize = j;
            this.$totalLength = l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$input, this.$boundaryPrefixed, this.$maxPartSize, this.$totalLength, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super MultipartEvent> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:110:0x0383, code lost:
        
            if (r7.send(new io.ktor.http.cio.MultipartEvent.Epilogue((kotlinx.io.Source) r2), r27) != r0) goto L122;
         */
        /* JADX WARN: Code restructure failed: missing block: B:120:0x03bc, code lost:
        
            if (r7.send(new io.ktor.http.cio.MultipartEvent.Epilogue(r2), r27) == r0) goto L121;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x02c2, code lost:
        
            if (io.ktor.http.cio.MultipartKt.parsePartBodyImpl(r2, r19, r20, r21, r6, r24) == r0) goto L121;
         */
        /* JADX WARN: Removed duplicated region for block: B:100:0x033f A[PHI: r2 r5 r7 r16
          0x033f: PHI (r2v44 io.ktor.utils.io.CountedByteReadChannel) = (r2v41 io.ktor.utils.io.CountedByteReadChannel), (r2v51 io.ktor.utils.io.CountedByteReadChannel) binds: [B:98:0x033b, B:9:0x0036] A[DONT_GENERATE, DONT_INLINE]
          0x033f: PHI (r5v45 long) = (r5v43 long), (r5v50 long) binds: [B:98:0x033b, B:9:0x0036] A[DONT_GENERATE, DONT_INLINE]
          0x033f: PHI (r7v10 kotlinx.coroutines.channels.ProducerScope) = (r7v7 kotlinx.coroutines.channels.ProducerScope), (r7v12 kotlinx.coroutines.channels.ProducerScope) binds: [B:98:0x033b, B:9:0x0036] A[DONT_GENERATE, DONT_INLINE]
          0x033f: PHI (r16v13 long) = (r16v11 long), (r16v14 long) binds: [B:98:0x033b, B:9:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:102:0x0343  */
        /* JADX WARN: Removed duplicated region for block: B:114:0x038e  */
        /* JADX WARN: Removed duplicated region for block: B:119:0x03aa  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00e1 A[PHI: r2 r3 r5 r6 r7 r9 r11 r12
          0x00e1: PHI (r2v33 kotlinx.io.bytestring.ByteString) = (r2v15 kotlinx.io.bytestring.ByteString), (r2v35 kotlinx.io.bytestring.ByteString) binds: [B:23:0x00ce, B:52:0x0223] A[DONT_GENERATE, DONT_INLINE]
          0x00e1: PHI (r3v9 long) = (r3v0 long), (r3v15 long) binds: [B:23:0x00ce, B:52:0x0223] A[DONT_GENERATE, DONT_INLINE]
          0x00e1: PHI (r5v25 io.ktor.utils.io.CountedByteReadChannel) = (r5v12 io.ktor.utils.io.CountedByteReadChannel), (r5v28 io.ktor.utils.io.CountedByteReadChannel) binds: [B:23:0x00ce, B:52:0x0223] A[DONT_GENERATE, DONT_INLINE]
          0x00e1: PHI (r6v2 boolean) = (r6v0 boolean), (r6v3 boolean) binds: [B:23:0x00ce, B:52:0x0223] A[DONT_GENERATE, DONT_INLINE]
          0x00e1: PHI (r7v2 int) = (r7v0 int), (r7v3 int) binds: [B:23:0x00ce, B:52:0x0223] A[DONT_GENERATE, DONT_INLINE]
          0x00e1: PHI (r9v18 long) = (r9v12 long), (r9v21 long) binds: [B:23:0x00ce, B:52:0x0223] A[DONT_GENERATE, DONT_INLINE]
          0x00e1: PHI (r11v24 kotlinx.coroutines.channels.ProducerScope) = (r11v11 kotlinx.coroutines.channels.ProducerScope), (r11v26 kotlinx.coroutines.channels.ProducerScope) binds: [B:23:0x00ce, B:52:0x0223] A[DONT_GENERATE, DONT_INLINE]
          0x00e1: PHI (r12v19 java.lang.Object) = (r12v8 java.lang.Object), (r12v26 java.lang.Object) binds: [B:23:0x00ce, B:52:0x0223] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x019d  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x01bd A[PHI: r2 r3 r6 r7 r9 r10 r12
          0x01bd: PHI (r2v37 kotlinx.io.bytestring.ByteString) = 
          (r2v4 kotlinx.io.bytestring.ByteString)
          (r2v7 kotlinx.io.bytestring.ByteString)
          (r2v33 kotlinx.io.bytestring.ByteString)
          (r2v38 kotlinx.io.bytestring.ByteString)
         binds: [B:34:0x019b, B:39:0x01ba, B:56:0x022f, B:74:0x02c9] A[DONT_GENERATE, DONT_INLINE]
          0x01bd: PHI (r3v17 long) = (r3v0 long), (r3v0 long), (r3v9 long), (r3v19 long) binds: [B:34:0x019b, B:39:0x01ba, B:56:0x022f, B:74:0x02c9] A[DONT_GENERATE, DONT_INLINE]
          0x01bd: PHI (r6v5 boolean) = (r6v0 boolean), (r6v0 boolean), (r6v2 boolean), (r6v6 boolean) binds: [B:34:0x019b, B:39:0x01ba, B:56:0x022f, B:74:0x02c9] A[DONT_GENERATE, DONT_INLINE]
          0x01bd: PHI (r7v5 int) = (r7v0 int), (r7v0 int), (r7v2 int), (r7v6 int) binds: [B:34:0x019b, B:39:0x01ba, B:56:0x022f, B:74:0x02c9] A[DONT_GENERATE, DONT_INLINE]
          0x01bd: PHI (r9v24 io.ktor.utils.io.CountedByteReadChannel) = 
          (r9v2 io.ktor.utils.io.CountedByteReadChannel)
          (r9v7 io.ktor.utils.io.CountedByteReadChannel)
          (r9v19 io.ktor.utils.io.CountedByteReadChannel)
          (r9v26 io.ktor.utils.io.CountedByteReadChannel)
         binds: [B:34:0x019b, B:39:0x01ba, B:56:0x022f, B:74:0x02c9] A[DONT_GENERATE, DONT_INLINE]
          0x01bd: PHI (r10v8 long) = (r10v1 long), (r10v3 long), (r10v6 long), (r10v9 long) binds: [B:34:0x019b, B:39:0x01ba, B:56:0x022f, B:74:0x02c9] A[DONT_GENERATE, DONT_INLINE]
          0x01bd: PHI (r12v28 kotlinx.coroutines.channels.ProducerScope) = 
          (r12v3 kotlinx.coroutines.channels.ProducerScope)
          (r12v6 kotlinx.coroutines.channels.ProducerScope)
          (r12v23 kotlinx.coroutines.channels.ProducerScope)
          (r12v30 kotlinx.coroutines.channels.ProducerScope)
         binds: [B:34:0x019b, B:39:0x01ba, B:56:0x022f, B:74:0x02c9] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x01c3  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x01ee  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x022f  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0231  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0289  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0296 A[Catch: all -> 0x02e3, TRY_LEAVE, TryCatch #2 {all -> 0x02e3, blocks: (B:66:0x0290, B:68:0x0296), top: B:128:0x0290 }] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x02d4  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x02fa A[PHI: r3 r9 r10 r12
          0x02fa: PHI (r3v2 long) = (r3v16 long), (r3v17 long) binds: [B:46:0x01ec, B:41:0x01c1] A[DONT_GENERATE, DONT_INLINE]
          0x02fa: PHI (r9v15 io.ktor.utils.io.CountedByteReadChannel) = (r9v22 io.ktor.utils.io.CountedByteReadChannel), (r9v24 io.ktor.utils.io.CountedByteReadChannel) binds: [B:46:0x01ec, B:41:0x01c1] A[DONT_GENERATE, DONT_INLINE]
          0x02fa: PHI (r10v5 long) = (r10v7 long), (r10v8 long) binds: [B:46:0x01ec, B:41:0x01c1] A[DONT_GENERATE, DONT_INLINE]
          0x02fa: PHI (r12v15 kotlinx.coroutines.channels.ProducerScope) = (r12v27 kotlinx.coroutines.channels.ProducerScope), (r12v28 kotlinx.coroutines.channels.ProducerScope) binds: [B:46:0x01ec, B:41:0x01c1] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x022f -> B:40:0x01bd). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x02c2 -> B:14:0x0079). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            CountedByteReadChannel countedByteReadChannelCounted;
            long totalBytesRead;
            Object remaining;
            ProducerScope producerScope;
            ByteString byteString;
            Source source;
            CountedByteReadChannel countedByteReadChannel;
            long j;
            ProducerScope producerScope2;
            Object objSkipIfFound;
            long j2;
            CountedByteReadChannel countedByteReadChannel2;
            ProducerScope producerScope3;
            Object objSkipIfFound2;
            long j3;
            ByteString byteString2;
            ProducerScope producerScope4;
            CompletableDeferred completableDeferred;
            CountedByteReadChannel countedByteReadChannel3;
            ByteChannel byteChannel;
            long j4;
            ByteChannel byteChannel2;
            ProducerScope producerScope5;
            Object partHeadersImpl;
            CountedByteReadChannel countedByteReadChannel4;
            ByteString byteString3;
            long j5;
            ProducerScope producerScope6;
            CountedByteReadChannel countedByteReadChannel5;
            long j6;
            HttpHeadersMap httpHeadersMap;
            HttpHeadersMap httpHeadersMap2;
            Object remaining2;
            Object packet;
            Source source2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            long j7 = 0;
            boolean z = false;
            int i = 1;
            HttpHeadersMap httpHeadersMap3 = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ProducerScope producerScope7 = (ProducerScope) this.L$0;
                    countedByteReadChannelCounted = CountedByteReadChannelKt.counted(this.$input);
                    totalBytesRead = countedByteReadChannelCounted.getTotalBytesRead();
                    ByteString byteStringSubstring$default = ByteString.substring$default(this.$boundaryPrefixed, MultipartKt.PrefixString.getSize(), 0, 2, null);
                    this.L$0 = producerScope7;
                    this.L$1 = countedByteReadChannelCounted;
                    this.L$2 = byteStringSubstring$default;
                    this.J$0 = totalBytesRead;
                    this.label = 1;
                    remaining = ByteReadChannelOperationsKt.readRemaining(ByteWriteChannelOperationsKt.writer$default((CoroutineScope) producerScope7, (CoroutineContext) null, false, (Function2) new MultipartKt$parseMultipart$1$preambleData$1(byteStringSubstring$default, countedByteReadChannelCounted, null), 3, (Object) null).getChannel(), this);
                    if (remaining != coroutine_suspended) {
                        producerScope = producerScope7;
                        byteString = byteStringSubstring$default;
                        source = (Source) remaining;
                        if (ByteReadPacketKt.getRemaining(source) <= 0) {
                            this.L$0 = producerScope;
                            this.L$1 = countedByteReadChannelCounted;
                            this.L$2 = byteString;
                            this.J$0 = totalBytesRead;
                            this.label = 2;
                            if (producerScope.send(new MultipartEvent.Preamble(source), this) != coroutine_suspended) {
                                countedByteReadChannel = countedByteReadChannelCounted;
                                j = totalBytesRead;
                                producerScope2 = producerScope;
                                producerScope = producerScope2;
                                totalBytesRead = j;
                                countedByteReadChannelCounted = countedByteReadChannel;
                                if (!countedByteReadChannelCounted.isClosedForRead()) {
                                    this.L$0 = producerScope;
                                    this.L$1 = countedByteReadChannelCounted;
                                    this.L$2 = byteString;
                                    this.L$3 = null;
                                    this.L$4 = null;
                                    this.L$5 = null;
                                    this.J$0 = totalBytesRead;
                                    this.label = 3;
                                    objSkipIfFound = ByteReadChannelOperationsKt.skipIfFound(countedByteReadChannelCounted, MultipartKt.PrefixString, this);
                                    if (objSkipIfFound != coroutine_suspended) {
                                        if (((Boolean) objSkipIfFound).booleanValue()) {
                                            this.L$0 = producerScope;
                                            this.L$1 = countedByteReadChannelCounted;
                                            this.L$2 = byteString;
                                            this.J$0 = totalBytesRead;
                                            this.label = 4;
                                            if (ByteReadChannelOperationsKt.skipIfFound(countedByteReadChannelCounted, MultipartKt.CrLf, this) != coroutine_suspended) {
                                                countedByteReadChannel2 = countedByteReadChannelCounted;
                                                j2 = totalBytesRead;
                                                producerScope3 = producerScope;
                                                this.L$0 = producerScope3;
                                                this.L$1 = countedByteReadChannel2;
                                                this.L$2 = byteString;
                                                this.J$0 = j2;
                                                this.label = 5;
                                                objSkipIfFound2 = ByteReadChannelOperationsKt.skipIfFound(countedByteReadChannel2, byteString, this);
                                                if (objSkipIfFound2 != coroutine_suspended) {
                                                    long j8 = j2;
                                                    countedByteReadChannelCounted = countedByteReadChannel2;
                                                    ProducerScope producerScope8 = producerScope3;
                                                    totalBytesRead = j8;
                                                    if (((Boolean) objSkipIfFound2).booleanValue()) {
                                                        byteChannel = new ByteChannel(z, i, null);
                                                        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, i, null);
                                                        j4 = j7;
                                                        this.L$0 = producerScope8;
                                                        this.L$1 = countedByteReadChannelCounted;
                                                        this.L$2 = byteString;
                                                        this.L$3 = byteChannel;
                                                        this.L$4 = completableDeferredCompletableDeferred$default;
                                                        this.J$0 = totalBytesRead;
                                                        this.label = 6;
                                                        if (producerScope8.send(new MultipartEvent.MultipartPart(completableDeferredCompletableDeferred$default, byteChannel), this) != coroutine_suspended) {
                                                            byteString2 = byteString;
                                                            countedByteReadChannel3 = countedByteReadChannelCounted;
                                                            j3 = totalBytesRead;
                                                            producerScope4 = producerScope8;
                                                            completableDeferred = completableDeferredCompletableDeferred$default;
                                                            try {
                                                                this.L$0 = producerScope4;
                                                                this.L$1 = countedByteReadChannel3;
                                                                this.L$2 = byteString2;
                                                                this.L$3 = byteChannel;
                                                                this.L$4 = completableDeferred;
                                                                this.J$0 = j3;
                                                                this.label = 7;
                                                                partHeadersImpl = MultipartKt.parsePartHeadersImpl(countedByteReadChannel3, this);
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                byteChannel2 = byteChannel;
                                                            }
                                                            if (partHeadersImpl != coroutine_suspended) {
                                                                try {
                                                                    ByteChannel byteChannel3 = byteChannel;
                                                                    byteString3 = byteString2;
                                                                    byteChannel2 = byteChannel3;
                                                                    producerScope5 = producerScope4;
                                                                    countedByteReadChannel4 = countedByteReadChannel3;
                                                                    if (completableDeferred.complete(httpHeadersMap2)) {
                                                                        httpHeadersMap = httpHeadersMap2;
                                                                        httpHeadersMap.release();
                                                                        throw new CancellationException("Multipart processing has been cancelled");
                                                                    }
                                                                    try {
                                                                        ByteString byteString4 = this.$boundaryPrefixed;
                                                                        CountedByteReadChannel countedByteReadChannel6 = countedByteReadChannel4;
                                                                        ByteChannel byteChannel4 = byteChannel2;
                                                                        long j9 = this.$maxPartSize;
                                                                        AnonymousClass1 anonymousClass1 = this;
                                                                        this.L$0 = producerScope5;
                                                                        this.L$1 = countedByteReadChannel4;
                                                                        this.L$2 = byteString3;
                                                                        this.L$3 = byteChannel2;
                                                                        this.L$4 = completableDeferred;
                                                                        this.L$5 = httpHeadersMap2;
                                                                        this.J$0 = j3;
                                                                        this.label = 8;
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                    }
                                                                    httpHeadersMap = httpHeadersMap2;
                                                                    break;
                                                                    th = th2;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    httpHeadersMap = httpHeadersMap2;
                                                                }
                                                                httpHeadersMap2 = (HttpHeadersMap) partHeadersImpl;
                                                                httpHeadersMap3 = httpHeadersMap;
                                                                if (completableDeferred.completeExceptionally(th) && httpHeadersMap3 != null) {
                                                                    httpHeadersMap3.release();
                                                                }
                                                                ByteWriteChannelOperationsKt.close(byteChannel2, th);
                                                                throw th;
                                                            }
                                                        }
                                                        break;
                                                    } else {
                                                        producerScope = producerScope8;
                                                        if (!countedByteReadChannelCounted.isClosedForRead()) {
                                                            j5 = j7;
                                                            producerScope6 = producerScope;
                                                            this.L$0 = producerScope6;
                                                            this.L$1 = countedByteReadChannelCounted;
                                                            this.L$2 = null;
                                                            this.L$3 = null;
                                                            this.L$4 = null;
                                                            this.L$5 = null;
                                                            this.J$0 = totalBytesRead;
                                                            this.label = 9;
                                                            if (ByteReadChannelOperationsKt.skipIfFound(countedByteReadChannelCounted, MultipartKt.CrLf, this) != coroutine_suspended) {
                                                                countedByteReadChannel5 = countedByteReadChannelCounted;
                                                                j6 = totalBytesRead;
                                                                this.L$0 = producerScope6;
                                                                this.L$1 = countedByteReadChannel5;
                                                                this.J$0 = j6;
                                                                this.label = 10;
                                                                if (ByteReadChannelOperationsKt.skipIfFound(countedByteReadChannel5, MultipartKt.CrLf, this) != coroutine_suspended) {
                                                                    if (this.$totalLength == null) {
                                                                        long jLongValue = this.$totalLength.longValue() - (countedByteReadChannel5.getTotalBytesRead() - j6);
                                                                        if (jLongValue > SieveCacheKt.NodeLinkMask) {
                                                                            throw new IOException("Failed to parse multipart: prologue is too long");
                                                                        }
                                                                        if (jLongValue > j5) {
                                                                            this.L$0 = producerScope6;
                                                                            this.L$1 = null;
                                                                            this.label = 11;
                                                                            packet = ByteReadChannelOperationsKt.readPacket(countedByteReadChannel5, (int) jLongValue, this);
                                                                            if (packet != coroutine_suspended) {
                                                                                this.L$0 = null;
                                                                                this.label = 12;
                                                                            }
                                                                            break;
                                                                        }
                                                                        return Unit.INSTANCE;
                                                                    }
                                                                    this.L$0 = producerScope6;
                                                                    this.L$1 = null;
                                                                    this.label = 13;
                                                                    remaining2 = ByteReadChannelOperationsKt.readRemaining(countedByteReadChannel5, this);
                                                                    if (remaining2 != coroutine_suspended) {
                                                                        source2 = (Source) remaining2;
                                                                        if (!source2.exhausted()) {
                                                                            this.L$0 = null;
                                                                            this.label = 14;
                                                                            break;
                                                                        }
                                                                        return Unit.INSTANCE;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (!countedByteReadChannelCounted.isClosedForRead()) {
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    long j10 = this.J$0;
                    byteString = (ByteString) this.L$2;
                    CountedByteReadChannel countedByteReadChannel7 = (CountedByteReadChannel) this.L$1;
                    producerScope = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    countedByteReadChannelCounted = countedByteReadChannel7;
                    totalBytesRead = j10;
                    remaining = obj;
                    source = (Source) remaining;
                    if (ByteReadPacketKt.getRemaining(source) <= 0) {
                    }
                    return coroutine_suspended;
                case 2:
                    j = this.J$0;
                    byteString = (ByteString) this.L$2;
                    countedByteReadChannel = (CountedByteReadChannel) this.L$1;
                    producerScope2 = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    producerScope = producerScope2;
                    totalBytesRead = j;
                    countedByteReadChannelCounted = countedByteReadChannel;
                    if (!countedByteReadChannelCounted.isClosedForRead()) {
                    }
                    return coroutine_suspended;
                case 3:
                    long j11 = this.J$0;
                    byteString = (ByteString) this.L$2;
                    CountedByteReadChannel countedByteReadChannel8 = (CountedByteReadChannel) this.L$1;
                    ProducerScope producerScope9 = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    producerScope = producerScope9;
                    totalBytesRead = j11;
                    countedByteReadChannelCounted = countedByteReadChannel8;
                    objSkipIfFound = obj;
                    if (((Boolean) objSkipIfFound).booleanValue()) {
                    }
                    return coroutine_suspended;
                case 4:
                    j2 = this.J$0;
                    byteString = (ByteString) this.L$2;
                    countedByteReadChannel2 = (CountedByteReadChannel) this.L$1;
                    producerScope3 = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = producerScope3;
                    this.L$1 = countedByteReadChannel2;
                    this.L$2 = byteString;
                    this.J$0 = j2;
                    this.label = 5;
                    objSkipIfFound2 = ByteReadChannelOperationsKt.skipIfFound(countedByteReadChannel2, byteString, this);
                    if (objSkipIfFound2 != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 5:
                    j2 = this.J$0;
                    byteString = (ByteString) this.L$2;
                    countedByteReadChannel2 = (CountedByteReadChannel) this.L$1;
                    producerScope3 = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objSkipIfFound2 = obj;
                    long j82 = j2;
                    countedByteReadChannelCounted = countedByteReadChannel2;
                    ProducerScope producerScope82 = producerScope3;
                    totalBytesRead = j82;
                    if (((Boolean) objSkipIfFound2).booleanValue()) {
                    }
                    break;
                case 6:
                    j3 = this.J$0;
                    CompletableDeferred completableDeferred2 = (CompletableDeferred) this.L$4;
                    ByteChannel byteChannel5 = (ByteChannel) this.L$3;
                    byteString2 = (ByteString) this.L$2;
                    CountedByteReadChannel countedByteReadChannel9 = (CountedByteReadChannel) this.L$1;
                    producerScope4 = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    completableDeferred = completableDeferred2;
                    countedByteReadChannel3 = countedByteReadChannel9;
                    byteChannel = byteChannel5;
                    j4 = 0;
                    this.L$0 = producerScope4;
                    this.L$1 = countedByteReadChannel3;
                    this.L$2 = byteString2;
                    this.L$3 = byteChannel;
                    this.L$4 = completableDeferred;
                    this.J$0 = j3;
                    this.label = 7;
                    partHeadersImpl = MultipartKt.parsePartHeadersImpl(countedByteReadChannel3, this);
                    if (partHeadersImpl != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 7:
                    j3 = this.J$0;
                    completableDeferred = (CompletableDeferred) this.L$4;
                    byteChannel2 = (ByteChannel) this.L$3;
                    ByteString byteString5 = (ByteString) this.L$2;
                    CountedByteReadChannel countedByteReadChannel10 = (CountedByteReadChannel) this.L$1;
                    ProducerScope producerScope10 = (ProducerScope) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        j4 = 0;
                        producerScope5 = producerScope10;
                        partHeadersImpl = obj;
                        countedByteReadChannel4 = countedByteReadChannel10;
                        byteString3 = byteString5;
                        httpHeadersMap2 = (HttpHeadersMap) partHeadersImpl;
                        if (completableDeferred.complete(httpHeadersMap2)) {
                        }
                        th = th2;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    httpHeadersMap3 = httpHeadersMap;
                    if (completableDeferred.completeExceptionally(th)) {
                        httpHeadersMap3.release();
                    }
                    ByteWriteChannelOperationsKt.close(byteChannel2, th);
                    throw th;
                case 8:
                    j3 = this.J$0;
                    HttpHeadersMap httpHeadersMap4 = (HttpHeadersMap) this.L$5;
                    completableDeferred = (CompletableDeferred) this.L$4;
                    byteChannel2 = (ByteChannel) this.L$3;
                    byteString3 = (ByteString) this.L$2;
                    countedByteReadChannel4 = (CountedByteReadChannel) this.L$1;
                    producerScope5 = (ProducerScope) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        httpHeadersMap = httpHeadersMap4;
                        j4 = 0;
                        ByteChannel byteChannel6 = byteChannel2;
                        byteString = byteString3;
                        producerScope = producerScope5;
                        totalBytesRead = j3;
                        countedByteReadChannelCounted = countedByteReadChannel4;
                        try {
                            byteChannel6.close();
                            j7 = j4;
                            z = false;
                            i = 1;
                            if (!countedByteReadChannelCounted.isClosedForRead()) {
                            }
                            return coroutine_suspended;
                        } catch (Throwable th5) {
                            th = th5;
                            byteChannel2 = byteChannel6;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        httpHeadersMap3 = httpHeadersMap4;
                    }
                    break;
                case 9:
                    j6 = this.J$0;
                    countedByteReadChannel5 = (CountedByteReadChannel) this.L$1;
                    producerScope6 = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    j5 = 0;
                    this.L$0 = producerScope6;
                    this.L$1 = countedByteReadChannel5;
                    this.J$0 = j6;
                    this.label = 10;
                    if (ByteReadChannelOperationsKt.skipIfFound(countedByteReadChannel5, MultipartKt.CrLf, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 10:
                    j6 = this.J$0;
                    countedByteReadChannel5 = (CountedByteReadChannel) this.L$1;
                    producerScope6 = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    j5 = 0;
                    if (this.$totalLength == null) {
                    }
                    return coroutine_suspended;
                case 11:
                    ProducerScope producerScope11 = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    producerScope6 = producerScope11;
                    packet = obj;
                    this.L$0 = null;
                    this.label = 12;
                    break;
                case 12:
                case 14:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 13:
                    ProducerScope producerScope12 = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    producerScope6 = producerScope12;
                    remaining2 = obj;
                    source2 = (Source) remaining2;
                    if (!source2.exhausted()) {
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private static final ReceiveChannel<MultipartEvent> parseMultipart(CoroutineScope coroutineScope, ByteString byteString, ByteReadChannel byteReadChannel, Long l, long j) {
        return ProduceKt.produce$default(coroutineScope, null, 0, new AnonymousClass1(byteReadChannel, byteString, j, l, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final int findBoundary(CharSequence charSequence) {
        int length = charSequence.length();
        char c = 0;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = charSequence.charAt(i2);
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            if (c == 4) {
                                c = 3;
                            }
                        } else if (cCharAt == '\"') {
                            i = 0;
                            c = 1;
                        } else if (cCharAt == '\\') {
                            c = 4;
                        }
                    } else if (cCharAt != '\"') {
                        if (cCharAt == ',') {
                            c = 0;
                        } else if (cCharAt != ';') {
                        }
                    }
                } else if (cCharAt == '=') {
                    c = 2;
                } else if (cCharAt == ';') {
                    i = 0;
                } else if (cCharAt != ',') {
                    if (cCharAt == ' ') {
                        continue;
                    } else {
                        if (i == 0 && kotlin.text.StringsKt.startsWith(charSequence, (CharSequence) "boundary=", i2, true)) {
                            return i2;
                        }
                        i++;
                    }
                }
            } else if (cCharAt == ';') {
            }
        }
        return -1;
    }

    public static final byte[] parseBoundaryInternal(CharSequence contentType) throws IOException {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        int iFindBoundary = findBoundary(contentType);
        if (iFindBoundary == -1) {
            throw new IOException("Failed to parse multipart: Content-Type's boundary parameter is missing");
        }
        byte[] bArr = new byte[74];
        Ref.IntRef intRef = new Ref.IntRef();
        parseBoundaryInternal$put(intRef, bArr, Ascii.CR);
        parseBoundaryInternal$put(intRef, bArr, (byte) 10);
        parseBoundaryInternal$put(intRef, bArr, PrefixChar);
        parseBoundaryInternal$put(intRef, bArr, PrefixChar);
        int length = contentType.length();
        char c = 0;
        for (int i = iFindBoundary + 9; i < length; i++) {
            char cCharAt = contentType.charAt(i);
            int i2 = cCharAt & CharCompanionObject.MAX_VALUE;
            if ((65535 & cCharAt) > 127) {
                StringBuilder sb = new StringBuilder("Failed to parse multipart: wrong boundary byte 0x");
                String string = Integer.toString(i2, kotlin.text.CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                throw new IOException(sb.append(string).append(" - should be 7bit character").toString());
            }
            if (c != 0) {
                if (c == 1) {
                    if (cCharAt == ' ' || cCharAt == ',' || cCharAt == ';') {
                        break;
                    }
                    parseBoundaryInternal$put(intRef, bArr, (byte) i2);
                } else if (c == 2) {
                    if (cCharAt == '\"') {
                        break;
                    }
                    if (cCharAt != '\\') {
                        parseBoundaryInternal$put(intRef, bArr, (byte) i2);
                    } else {
                        c = 3;
                    }
                } else if (c == 3) {
                    parseBoundaryInternal$put(intRef, bArr, (byte) i2);
                    c = 2;
                }
            } else if (cCharAt == ' ') {
                continue;
            } else if (cCharAt == '\"') {
                c = 2;
            } else {
                if (cCharAt == ',' || cCharAt == ';') {
                    break;
                }
                parseBoundaryInternal$put(intRef, bArr, (byte) i2);
                c = 1;
            }
        }
        if (intRef.element == 4) {
            throw new IOException("Empty multipart boundary is not allowed");
        }
        return ArraysKt.copyOfRange(bArr, 0, intRef.element);
    }

    private static final void parseBoundaryInternal$put(Ref.IntRef intRef, byte[] bArr, byte b) throws IOException {
        if (intRef.element >= bArr.length) {
            throw new IOException("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
        }
        int i = intRef.element;
        intRef.element = i + 1;
        bArr[i] = b;
    }

    private static final Void throwLimitExceeded(long j, long j2) throws IOException {
        throw new IOException("Multipart content length exceeds limit " + j + " > " + j2 + "; limit is defined using 'formFieldLimit' argument");
    }
}
