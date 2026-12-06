package io.ktor.utils.io;

import com.applovin.sdk.AppLovinMediationProvider;
import com.appsflyer.AppsFlyerProperties;
import com.explorestack.protobuf.openrtb.LossReason;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import io.bidmachine.protobuf.EventTypeExtended;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.core.BuffersKt;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.core.InputKt;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.io.Buffer;
import kotlinx.io.ByteStringsKt;
import kotlinx.io.Segment;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import kotlinx.io.Utf8Kt;
import kotlinx.io.bytestring.ByteString;
import kotlinx.io.unsafe.UnsafeBufferOperations;

/* JADX INFO: compiled from: ByteReadChannelOperations.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0014\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0014\u0010\t\u001a\u00020\b*\u00020\u0000H\u0086@¢\u0006\u0004\b\t\u0010\u0003\u001a\u0014\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0086@¢\u0006\u0004\b\u000b\u0010\u0003\u001a\u0014\u0010\r\u001a\u00020\f*\u00020\u0000H\u0086@¢\u0006\u0004\b\r\u0010\u0003\u001a\u0014\u0010\u000f\u001a\u00020\u000e*\u00020\u0000H\u0086@¢\u0006\u0004\b\u000f\u0010\u0003\u001a\u0014\u0010\u0011\u001a\u00020\u0010*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0011\u0010\u0003\u001a\u001c\u0010\u0014\u001a\u00020\u0013*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0014\u0010\u0017\u001a\u00020\u0016*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0017\u0010\u0003\u001a\u001c\u0010\u0017\u001a\u00020\u0016*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0017\u0010\u0015\u001a\u001c\u0010\u001b\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001b\u0010\u001c\u001a \u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001e\u0010\u0015\u001a\u001c\u0010\u001f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001f\u0010\u001c\u001a$\u0010\u001f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u001f\u0010!\u001a\u001c\u0010#\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\"\u001a\u00020\nH\u0086@¢\u0006\u0004\b#\u0010\u0015\u001a\u0014\u0010%\u001a\u00020$*\u00020\u0000H\u0086@¢\u0006\u0004\b%\u0010\u0003\u001a\u001c\u0010%\u001a\u00020$*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b%\u0010&\u001a0\u0010*\u001a\u00020\n*\u00020\u00002\u0006\u0010'\u001a\u00020\u00042\b\b\u0002\u0010(\u001a\u00020\n2\b\b\u0002\u0010)\u001a\u00020\nH\u0086@¢\u0006\u0004\b*\u0010+\u001a-\u0010*\u001a\u00020\n*\u00020\u00002\u0006\u0010,\u001a\u00020\n2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n0-¢\u0006\u0004\b*\u0010/\u001aN\u0010:\u001a\u000209*\u0002002\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00103\u001a\u00020\u00012'\u0010.\u001a#\b\u0001\u0012\u0004\u0012\u000205\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001306\u0012\u0006\u0012\u0004\u0018\u00010704¢\u0006\u0002\b8¢\u0006\u0004\b:\u0010;\u001aJ\u0010:\u001a\u000209*\u0002002\u0006\u00102\u001a\u0002012\u0006\u0010\u001a\u001a\u00020<2'\u0010.\u001a#\b\u0001\u0012\u0004\u0012\u000205\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001306\u0012\u0006\u0012\u0004\u0018\u00010704¢\u0006\u0002\b8¢\u0006\u0004\b:\u0010=\u001a\u001c\u0010?\u001a\u00020$*\u00020\u00002\u0006\u0010>\u001a\u00020\nH\u0086@¢\u0006\u0004\b?\u0010\u0015\u001a\u001c\u0010A\u001a\u00020\u0013*\u00020\u00002\u0006\u0010@\u001a\u00020\u000eH\u0086@¢\u0006\u0004\bA\u0010&\u001a\u001e\u0010B\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u000eH\u0086@¢\u0006\u0004\bB\u0010&\u001a*\u0010F\u001a\u00020\u0001*\u00020\u00002\n\u0010E\u001a\u00060Cj\u0002`D2\b\b\u0002\u0010\u0018\u001a\u00020\nH\u0086@¢\u0006\u0004\bF\u0010G\u001a4\u0010F\u001a\u00020\u0001*\u00020\u00002\n\u0010E\u001a\u00060Cj\u0002`D2\b\b\u0002\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010I\u001a\u00020HH\u0087@¢\u0006\u0004\bJ\u0010K\u001aF\u0010M\u001a\u00020\n*\u00020\u000020\b\u0004\u0010.\u001a*\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n06\u0012\u0006\u0012\u0004\u0018\u0001070LH\u0086H¢\u0006\u0004\bM\u0010N\u001a0\u0010Q\u001a\u00020\u0013*\u00020\u00002\u0006\u0010E\u001a\u00020\u00042\b\b\u0002\u0010O\u001a\u00020\n2\b\b\u0002\u0010P\u001a\u00020\nH\u0086@¢\u0006\u0004\bQ\u0010+\u001a\u0013\u0010R\u001a\u00020\u0013*\u00020\u0000H\u0007¢\u0006\u0004\bR\u0010S\u001a\u0013\u0010R\u001a\u00020\u0013*\u00020\u0019H\u0007¢\u0006\u0004\bR\u0010T\u001a\u0013\u0010R\u001a\u00020\u0013*\u00020<H\u0007¢\u0006\u0004\bR\u0010U\u001a8\u0010Z\u001a\u00020\u000e*\u00020\u00002\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020\u00192\b\b\u0002\u0010 \u001a\u00020\u000e2\b\b\u0002\u0010Y\u001a\u00020\u0001H\u0086@¢\u0006\u0004\bZ\u0010[\u001a\u001c\u0010]\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\\\u001a\u00020VH\u0086@¢\u0006\u0004\b]\u0010^\u001a\u001e\u0010_\u001a\u0004\u0018\u00010V*\u00020\u00002\u0006\u0010\"\u001a\u00020\nH\u0086@¢\u0006\u0004\b_\u0010\u0015\"\u001b\u0010c\u001a\u00020\n*\u00020\u00198F¢\u0006\f\u0012\u0004\bb\u0010T\u001a\u0004\b`\u0010a\"\u0014\u0010d\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bd\u0010e\"\u0014\u0010f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bf\u0010e\"\u001b\u0010j\u001a\u00020\n*\u00020\u00008F¢\u0006\f\u0012\u0004\bi\u0010S\u001a\u0004\bg\u0010h¨\u0006k"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "", "exhausted", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toByteArray", "", "readByte", "", "readShort", "", "readInt", "", "readFloat", "", "readLong", "", "readDouble", "numberOfBytes", "", "awaitUntilReadable", "(Lio/ktor/utils/io/ByteReadChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/io/Buffer;", "readBuffer", AppLovinMediationProvider.MAX, "Lio/ktor/utils/io/ByteWriteChannel;", AppsFlyerProperties.CHANNEL, "copyAndClose", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "readUTF8Line", "copyTo", "limit", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "count", "readByteArray", "Lkotlinx/io/Source;", "readRemaining", "(Lio/ktor/utils/io/ByteReadChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buffer", "offset", "length", "readAvailable", "(Lio/ktor/utils/io/ByteReadChannel;[BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "min", "Lkotlin/Function1;", "block", "(Lio/ktor/utils/io/ByteReadChannel;ILkotlin/jvm/functions/Function1;)I", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "autoFlush", "Lkotlin/Function2;", "Lio/ktor/utils/io/ReaderScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "Lio/ktor/utils/io/ReaderJob;", "reader", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;ZLkotlin/jvm/functions/Function2;)Lio/ktor/utils/io/ReaderJob;", "Lio/ktor/utils/io/ByteChannel;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lio/ktor/utils/io/ByteChannel;Lkotlin/jvm/functions/Function2;)Lio/ktor/utils/io/ReaderJob;", "packet", "readPacket", "value", "discardExact", "discard", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "out", "readUTF8LineTo", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/Appendable;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/LineEndingMode;", "lineEnding", "readUTF8LineTo-RRvyBJ8", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/Appendable;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "read", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "end", "readFully", "rethrowCloseCauseIfNeeded", "(Lio/ktor/utils/io/ByteReadChannel;)V", "(Lio/ktor/utils/io/ByteWriteChannel;)V", "(Lio/ktor/utils/io/ByteChannel;)V", "Lkotlinx/io/bytestring/ByteString;", "matchString", "writeChannel", "ignoreMissing", "readUntil", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlinx/io/bytestring/ByteString;Lio/ktor/utils/io/ByteWriteChannel;JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "byteString", "skipIfFound", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlinx/io/bytestring/ByteString;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "peek", "getAvailableForWrite", "(Lio/ktor/utils/io/ByteWriteChannel;)I", "getAvailableForWrite$annotations", "availableForWrite", "CR", "B", "LF", "getAvailableForRead", "(Lio/ktor/utils/io/ByteReadChannel;)I", "getAvailableForRead$annotations", "availableForRead", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteReadChannelOperationsKt {
    private static final byte CR = 13;
    private static final byte LF = 10;

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$awaitUntilReadable$1, reason: invalid class name */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {}, l = {92}, m = "awaitUntilReadable", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.awaitUntilReadable(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$copyAndClose$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 0, 1, 1, 1, 2}, l = {132, 133, 142, 142}, m = "copyAndClose", n = {"$this$copyAndClose", AppsFlyerProperties.CHANNEL, "result", "$this$copyAndClose", AppsFlyerProperties.CHANNEL, "result", "result"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "J$0"})
    static final class C63341 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63341(Continuation<? super C63341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.copyAndClose(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$copyTo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 0, 1, 1, 1, 2}, l = {171, 172, 179, 179}, m = "copyTo", n = {"$this$copyTo", AppsFlyerProperties.CHANNEL, "result", "$this$copyTo", AppsFlyerProperties.CHANNEL, "result", "result"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "J$0"})
    static final class C63351 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63351(Continuation<? super C63351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.copyTo(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$copyTo$2, reason: invalid class name */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2}, l = {FacebookRequestErrorClassification.EC_INVALID_TOKEN, 194, 201, 201}, m = "copyTo", n = {"$this$copyTo", AppsFlyerProperties.CHANNEL, "limit", "remaining", "$this$copyTo", AppsFlyerProperties.CHANNEL, "limit", "remaining", "limit", "remaining"}, s = {"L$0", "L$1", "J$0", "J$1", "L$0", "L$1", "J$0", "J$1", "J$0", "J$1"})
    static final class AnonymousClass2 extends ContinuationImpl {
        long J$0;
        long J$1;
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
            return ByteReadChannelOperationsKt.copyTo(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$discard$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 0}, l = {393}, m = "discard", n = {"$this$discard", AppLovinMediationProvider.MAX, "remaining"}, s = {"L$0", "J$0", "J$1"})
    static final class C63361 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63361(Continuation<? super C63361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.discard(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$discardExact$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0}, l = {385}, m = "discardExact", n = {"value"}, s = {"J$0"})
    static final class C63371 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        C63371(Continuation<? super C63371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.discardExact(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$exhausted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0}, l = {34}, m = "exhausted", n = {"$this$exhausted"}, s = {"L$0"})
    static final class C63381 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63381(Continuation<? super C63381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.exhausted(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$peek$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_OPEN_VALUE}, m = "peek", n = {"$this$peek", "count"}, s = {"L$0", "I$0"})
    static final class C63391 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63391(Continuation<? super C63391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.peek(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 1, 1, 1}, l = {499, 504}, m = "read", n = {"$this$read", "block", "result", "buffer$iv", "head$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C63401 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C63401(Continuation<? super C63401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.read(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readAvailable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 0, 0}, l = {259}, m = "readAvailable", n = {"$this$readAvailable", "buffer", "offset", "length"}, s = {"L$0", "L$1", "I$0", "I$1"})
    static final class C63411 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63411(Continuation<? super C63411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readAvailable(null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readBuffer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0}, l = {102}, m = "readBuffer", n = {"$this$readBuffer", "result"}, s = {"L$0", "L$1"})
    static final class C63421 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63421(Continuation<? super C63421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readBuffer(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readBuffer$3, reason: invalid class name */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 0}, l = {116}, m = "readBuffer", n = {"$this$readBuffer", "result", "remaining"}, s = {"L$0", "L$1", "I$0"})
    static final class AnonymousClass3 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readBuffer(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readByte$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0}, l = {45}, m = "readByte", n = {"currentBuffer"}, s = {"L$0"})
    static final class C63431 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63431(Continuation<? super C63431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readByte(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readByteArray$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 0, 0}, l = {LossReason.LOSS_REASON_CREATIVE_FILTERED_CREATIVE_ATTRIBUTE_EXCLUSIONS_VALUE}, m = "readByteArray", n = {"$this$readByteArray", "builder$iv", "$this$readByteArray_u24lambda_u242", "count"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class C63441 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C63441(Continuation<? super C63441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readByteArray(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readDouble$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0}, l = {87}, m = "readDouble", n = {"$this$readDouble"}, s = {"L$0"})
    static final class C63451 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63451(Continuation<? super C63451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readDouble(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readFloat$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0}, l = {70}, m = "readFloat", n = {"$this$readFloat"}, s = {"L$0"})
    static final class C63461 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63461(Continuation<? super C63461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readFloat(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 0, 0}, l = {533}, m = "readFully", n = {"$this$readFully", "out", "end", "offset"}, s = {"L$0", "L$1", "I$0", "I$1"})
    static final class C63471 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63471(Continuation<? super C63471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readFully(null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readInt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0}, l = {59}, m = "readInt", n = {"$this$readInt"}, s = {"L$0"})
    static final class C63481 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63481(Continuation<? super C63481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readInt(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readLong$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0}, l = {76}, m = "readLong", n = {"$this$readLong"}, s = {"L$0"})
    static final class C63491 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63491(Continuation<? super C63491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readLong(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 0}, l = {368}, m = "readPacket", n = {"$this$readPacket", "result", "packet"}, s = {"L$0", "L$1", "I$0"})
    static final class C63501 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63501(Continuation<? super C63501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readPacket(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readRemaining$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0}, l = {219}, m = "readRemaining", n = {"$this$readRemaining", "result"}, s = {"L$0", "L$1"})
    static final class C63511 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63511(Continuation<? super C63511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readRemaining(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readRemaining$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 0}, l = {239}, m = "readRemaining", n = {"$this$readRemaining", "result", "remaining"}, s = {"L$0", "L$1", "J$0"})
    static final class C63522 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63522(Continuation<? super C63522> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readRemaining(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readShort$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0}, l = {53}, m = "readShort", n = {"$this$readShort"}, s = {"L$0"})
    static final class C63531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63531(Continuation<? super C63531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readShort(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readUTF8Line$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0}, l = {161}, m = "readUTF8Line", n = {"result"}, s = {"L$0"})
    static final class C63541 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C63541(Continuation<? super C63541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.readUTF8Line(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readUTF8LineTo$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {446, 461, 485}, m = "readUTF8LineTo-RRvyBJ8", n = {"$this$readUTF8LineTo_u2dRRvyBJ8", "out", AppLovinMediationProvider.MAX, "lineEnding", "$this$readUTF8LineTo_u2dRRvyBJ8", "out", "lineBuffer", "lineEnding", "$this$readUTF8LineTo_u2dRRvyBJ8", "out", "lineBuffer", AppLovinMediationProvider.MAX, "lineEnding"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "L$3", "I$0", "L$0", "L$1", "L$3", "I$0", "I$1"})
    static final class C63552 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C63552(Continuation<? super C63552> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.m14991readUTF8LineToRRvyBJ8(null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {0, 0}, l = {598, CommonGatewayClient.CODE_599}, m = "skipIfFound", n = {"$this$skipIfFound", "byteString"}, s = {"L$0", "L$1"})
    static final class C63571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63571(Continuation<? super C63571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.skipIfFound(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$toByteArray$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", i = {}, l = {39}, m = "toByteArray", n = {}, s = {})
    static final class C63581 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C63581(Continuation<? super C63581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteReadChannelOperationsKt.toByteArray(null, this);
        }
    }

    public static /* synthetic */ void getAvailableForRead$annotations(ByteReadChannel byteReadChannel) {
    }

    public static /* synthetic */ void getAvailableForWrite$annotations(ByteWriteChannel byteWriteChannel) {
    }

    public static final int getAvailableForWrite(ByteWriteChannel byteWriteChannel) {
        Intrinsics.checkNotNullParameter(byteWriteChannel, "<this>");
        return 1048576 - BytePacketBuilderKt.getSize(byteWriteChannel.getWriteBuffer());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object exhausted(ByteReadChannel byteReadChannel, Continuation<? super Boolean> continuation) {
        C63381 c63381;
        if (continuation instanceof C63381) {
            c63381 = (C63381) continuation;
            if ((c63381.label & Integer.MIN_VALUE) != 0) {
                c63381.label -= Integer.MIN_VALUE;
            } else {
                c63381 = new C63381(continuation);
            }
        }
        Object obj = c63381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63381.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (byteReadChannel.getReadBuffer().exhausted()) {
                c63381.L$0 = byteReadChannel;
                c63381.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c63381, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteReadChannel = (ByteReadChannel) c63381.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(byteReadChannel.getReadBuffer().exhausted());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object toByteArray(ByteReadChannel byteReadChannel, Continuation<? super byte[]> continuation) throws Throwable {
        C63581 c63581;
        if (continuation instanceof C63581) {
            c63581 = (C63581) continuation;
            if ((c63581.label & Integer.MIN_VALUE) != 0) {
                c63581.label -= Integer.MIN_VALUE;
            } else {
                c63581 = new C63581(continuation);
            }
        }
        Object buffer = c63581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63581.label;
        if (i == 0) {
            ResultKt.throwOnFailure(buffer);
            c63581.label = 1;
            buffer = readBuffer(byteReadChannel, c63581);
            if (buffer == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(buffer);
        }
        return BuffersKt.readBytes$default((Buffer) buffer, 0, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readByte(ByteReadChannel byteReadChannel, Continuation<? super Byte> continuation) throws EOFException {
        C63431 c63431;
        Source readBuffer;
        Source source;
        if (continuation instanceof C63431) {
            c63431 = (C63431) continuation;
            if ((c63431.label & Integer.MIN_VALUE) != 0) {
                c63431.label -= Integer.MIN_VALUE;
            } else {
                c63431 = new C63431(continuation);
            }
        }
        Object obj = c63431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63431.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            readBuffer = byteReadChannel.getReadBuffer();
            if (readBuffer.exhausted()) {
                c63431.L$0 = readBuffer;
                c63431.label = 1;
                Object objAwaitContent$default = ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c63431, 1, null);
                if (objAwaitContent$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objAwaitContent$default;
                source = readBuffer;
            }
            return Boxing.boxByte(readBuffer.readByte());
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        source = (Source) c63431.L$0;
        ResultKt.throwOnFailure(obj);
        if (!((Boolean) obj).booleanValue()) {
            throw new EOFException("Not enough data available");
        }
        readBuffer = source;
        return Boxing.boxByte(readBuffer.readByte());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readShort(ByteReadChannel byteReadChannel, Continuation<? super Short> continuation) {
        C63531 c63531;
        if (continuation instanceof C63531) {
            c63531 = (C63531) continuation;
            if ((c63531.label & Integer.MIN_VALUE) != 0) {
                c63531.label -= Integer.MIN_VALUE;
            } else {
                c63531 = new C63531(continuation);
            }
        }
        Object obj = c63531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63531.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c63531.L$0 = byteReadChannel;
            c63531.label = 1;
            if (awaitUntilReadable(byteReadChannel, 2, c63531) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteReadChannel = (ByteReadChannel) c63531.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxShort(byteReadChannel.getReadBuffer().readShort());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readInt(ByteReadChannel byteReadChannel, Continuation<? super Integer> continuation) {
        C63481 c63481;
        if (continuation instanceof C63481) {
            c63481 = (C63481) continuation;
            if ((c63481.label & Integer.MIN_VALUE) != 0) {
                c63481.label -= Integer.MIN_VALUE;
            } else {
                c63481 = new C63481(continuation);
            }
        }
        Object obj = c63481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63481.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c63481.L$0 = byteReadChannel;
            c63481.label = 1;
            if (awaitUntilReadable(byteReadChannel, 4, c63481) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteReadChannel = (ByteReadChannel) c63481.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxInt(byteReadChannel.getReadBuffer().readInt());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readFloat(ByteReadChannel byteReadChannel, Continuation<? super Float> continuation) {
        C63461 c63461;
        if (continuation instanceof C63461) {
            c63461 = (C63461) continuation;
            if ((c63461.label & Integer.MIN_VALUE) != 0) {
                c63461.label -= Integer.MIN_VALUE;
            } else {
                c63461 = new C63461(continuation);
            }
        }
        Object obj = c63461.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63461.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c63461.L$0 = byteReadChannel;
            c63461.label = 1;
            if (awaitUntilReadable(byteReadChannel, 4, c63461) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteReadChannel = (ByteReadChannel) c63461.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxFloat(SourcesKt.readFloat(byteReadChannel.getReadBuffer()));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readLong(ByteReadChannel byteReadChannel, Continuation<? super Long> continuation) {
        C63491 c63491;
        if (continuation instanceof C63491) {
            c63491 = (C63491) continuation;
            if ((c63491.label & Integer.MIN_VALUE) != 0) {
                c63491.label -= Integer.MIN_VALUE;
            } else {
                c63491 = new C63491(continuation);
            }
        }
        Object obj = c63491.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63491.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c63491.L$0 = byteReadChannel;
            c63491.label = 1;
            if (awaitUntilReadable(byteReadChannel, 8, c63491) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteReadChannel = (ByteReadChannel) c63491.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxLong(byteReadChannel.getReadBuffer().readLong());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readDouble(ByteReadChannel byteReadChannel, Continuation<? super Double> continuation) {
        C63451 c63451;
        if (continuation instanceof C63451) {
            c63451 = (C63451) continuation;
            if ((c63451.label & Integer.MIN_VALUE) != 0) {
                c63451.label -= Integer.MIN_VALUE;
            } else {
                c63451 = new C63451(continuation);
            }
        }
        Object obj = c63451.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63451.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c63451.L$0 = byteReadChannel;
            c63451.label = 1;
            if (awaitUntilReadable(byteReadChannel, 8, c63451) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteReadChannel = (ByteReadChannel) c63451.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxDouble(SourcesKt.readDouble(byteReadChannel.getReadBuffer()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitUntilReadable(ByteReadChannel byteReadChannel, int i, Continuation<? super Unit> continuation) throws EOFException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objAwaitContent = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwaitContent);
            anonymousClass1.label = 1;
            objAwaitContent = byteReadChannel.awaitContent(i, anonymousClass1);
            if (objAwaitContent == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwaitContent);
        }
        if (!((Boolean) objAwaitContent).booleanValue()) {
            throw new EOFException("Not enough data available");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readBuffer(ByteReadChannel byteReadChannel, Continuation<? super Buffer> continuation) throws Throwable {
        C63421 c63421;
        Buffer buffer;
        if (continuation instanceof C63421) {
            c63421 = (C63421) continuation;
            if ((c63421.label & Integer.MIN_VALUE) != 0) {
                c63421.label -= Integer.MIN_VALUE;
            } else {
                c63421 = new C63421(continuation);
            }
        }
        Object obj = c63421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63421.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            buffer = new Buffer();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Buffer buffer2 = (Buffer) c63421.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c63421.L$0;
            ResultKt.throwOnFailure(obj);
            buffer = buffer2;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.isClosedForRead()) {
            buffer.transferFrom(byteReadChannel.getReadBuffer());
            c63421.L$0 = byteReadChannel;
            c63421.L$1 = buffer;
            c63421.label = 1;
            if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c63421, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Throwable closedCause = byteReadChannel.getClosedCause();
        if (closedCause == null) {
            return buffer;
        }
        throw closedCause;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0054 -> B:25:0x006d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0067 -> B:24:0x006a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readBuffer(ByteReadChannel byteReadChannel, int i, Continuation<? super Buffer> continuation) {
        AnonymousClass3 anonymousClass3;
        Buffer buffer;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            if ((anonymousClass3.label & Integer.MIN_VALUE) != 0) {
                anonymousClass3.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        }
        Object obj = anonymousClass3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass3.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            buffer = new Buffer();
            if (i > 0) {
            }
            return buffer;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i3 = anonymousClass3.I$0;
        Buffer buffer2 = (Buffer) anonymousClass3.L$1;
        ByteReadChannel byteReadChannel2 = (ByteReadChannel) anonymousClass3.L$0;
        ResultKt.throwOnFailure(obj);
        buffer = buffer2;
        i = i3;
        byteReadChannel = byteReadChannel2;
        long jMin = Math.min(i, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
        byteReadChannel.getReadBuffer().readTo(buffer, jMin);
        i -= (int) jMin;
        if (i > 0 || byteReadChannel.isClosedForRead()) {
            return buffer;
        }
        if (byteReadChannel.getReadBuffer().exhausted()) {
            anonymousClass3.L$0 = byteReadChannel;
            anonymousClass3.L$1 = buffer;
            anonymousClass3.I$0 = i;
            anonymousClass3.label = 1;
            if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, anonymousClass3, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            byteReadChannel2 = byteReadChannel;
            i3 = i;
            buffer2 = buffer;
            buffer = buffer2;
            i = i3;
            byteReadChannel = byteReadChannel2;
        }
        long jMin2 = Math.min(i, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
        byteReadChannel.getReadBuffer().readTo(buffer, jMin2);
        i -= (int) jMin2;
        if (i > 0) {
        }
        return buffer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a9, code lost:
    
        if (r0 != r2) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a A[Catch: all -> 0x00c8, TRY_LEAVE, TryCatch #1 {all -> 0x00c8, blocks: (B:27:0x0074, B:29:0x007a, B:36:0x00ac, B:44:0x00c7), top: B:57:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac A[Catch: all -> 0x00c8, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00c8, blocks: (B:27:0x0074, B:29:0x007a, B:36:0x00ac, B:44:0x00c7), top: B:57:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r14v0, types: [io.ktor.utils.io.ByteReadChannel] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v6, types: [io.ktor.utils.io.ByteReadChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.ByteReadChannel] */
    /* JADX WARN: Type inference failed for: r3v4, types: [io.ktor.utils.io.ByteReadChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a9 -> B:20:0x0057). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object copyAndClose(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, Continuation<? super Long> continuation) throws Throwable {
        C63341 c63341;
        long jTransferTo;
        C63341 c633412;
        ?? r1;
        ?? r14;
        long j;
        ?? r142;
        ?? r3;
        if (continuation instanceof C63341) {
            c63341 = (C63341) continuation;
            if ((c63341.label & Integer.MIN_VALUE) != 0) {
                c63341.label -= Integer.MIN_VALUE;
            } else {
                c63341 = new C63341(continuation);
            }
        }
        Object obj = c63341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r32 = c63341.label;
        try {
            if (r32 == 0) {
                ResultKt.throwOnFailure(obj);
                jTransferTo = 0;
                c633412 = c63341;
                r1 = byteWriteChannel;
                r14 = byteReadChannel;
                if (r14.isClosedForRead()) {
                }
                return coroutine_suspended;
            }
            if (r32 == 1) {
                jTransferTo = c63341.J$0;
                ByteWriteChannel byteWriteChannel2 = (ByteWriteChannel) c63341.L$1;
                ByteReadChannel byteReadChannel2 = (ByteReadChannel) c63341.L$0;
                ResultKt.throwOnFailure(obj);
                r32 = byteReadChannel2;
                byteReadChannel = byteWriteChannel2;
                c63341.L$0 = r32;
                c63341.L$1 = byteReadChannel;
                c63341.J$0 = jTransferTo;
                c63341.label = 2;
                Object objAwaitContent$default = ByteReadChannel.DefaultImpls.awaitContent$default(r32, 0, c63341, 1, null);
                r3 = r32;
                r142 = byteReadChannel;
            } else {
                if (r32 != 2) {
                    if (r32 == 3) {
                        j = c63341.J$0;
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxLong(j);
                    }
                    if (r32 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th = (Throwable) c63341.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw th;
                }
                jTransferTo = c63341.J$0;
                ByteWriteChannel byteWriteChannel3 = (ByteWriteChannel) c63341.L$1;
                ByteReadChannel byteReadChannel3 = (ByteReadChannel) c63341.L$0;
                ResultKt.throwOnFailure(obj);
                r3 = byteReadChannel3;
                r142 = byteWriteChannel3;
                C63341 c633413 = c63341;
                r1 = r142;
                r14 = r3;
                c633412 = c633413;
                try {
                    if (r14.isClosedForRead()) {
                        jTransferTo += r14.getReadBuffer().transferTo(r1.getWriteBuffer());
                        c633412.L$0 = r14;
                        c633412.L$1 = r1;
                        c633412.J$0 = jTransferTo;
                        c633412.label = 1;
                        if (r1.flush(c633412) != coroutine_suspended) {
                            C63341 c633414 = c633412;
                            r32 = r14;
                            byteReadChannel = r1;
                            c63341 = c633414;
                            c63341.L$0 = r32;
                            c63341.L$1 = byteReadChannel;
                            c63341.J$0 = jTransferTo;
                            c63341.label = 2;
                            Object objAwaitContent$default2 = ByteReadChannel.DefaultImpls.awaitContent$default(r32, 0, c63341, 1, null);
                            r3 = r32;
                            r142 = byteReadChannel;
                        }
                    } else {
                        Throwable closedCause = r14.getClosedCause();
                        if (closedCause != null) {
                            throw closedCause;
                        }
                        c633412.L$0 = null;
                        c633412.L$1 = null;
                        c633412.J$0 = jTransferTo;
                        c633412.label = 3;
                        if (r1.flushAndClose(c633412) != coroutine_suspended) {
                            j = jTransferTo;
                            return Boxing.boxLong(j);
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    C63341 c633415 = c633412;
                    r32 = r14;
                    byteReadChannel = r1;
                    c63341 = c633415;
                    try {
                        r32.cancel(th);
                        ByteWriteChannelOperationsKt.close(byteReadChannel, th);
                        throw th;
                    } catch (Throwable th3) {
                        c63341.L$0 = th3;
                        c63341.L$1 = null;
                        c63341.label = 4;
                        if (byteReadChannel.flushAndClose(c63341) != coroutine_suspended) {
                            throw th3;
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readUTF8Line(ByteReadChannel byteReadChannel, int i, Continuation<? super String> continuation) {
        C63541 c63541;
        StringBuilder sb;
        if (continuation instanceof C63541) {
            c63541 = (C63541) continuation;
            if ((c63541.label & Integer.MIN_VALUE) != 0) {
                c63541.label -= Integer.MIN_VALUE;
            } else {
                c63541 = new C63541(continuation);
            }
        }
        Object obj = c63541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c63541.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb2 = new StringBuilder();
            c63541.L$0 = sb2;
            c63541.label = 1;
            Object uTF8LineTo = readUTF8LineTo(byteReadChannel, sb2, i, c63541);
            if (uTF8LineTo == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = uTF8LineTo;
            sb = sb2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sb = (StringBuilder) c63541.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return sb.toString();
        }
        return null;
    }

    public static /* synthetic */ Object readUTF8Line$default(ByteReadChannel byteReadChannel, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readUTF8Line(byteReadChannel, i, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ac, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r11, 0, r1, 1, null) != r2) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #0 {all -> 0x00c4, blocks: (B:27:0x0077, B:29:0x007d), top: B:52:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ac -> B:20:0x0057). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object copyTo(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, Continuation<? super Long> continuation) throws Throwable {
        C63351 c63351;
        ByteReadChannel byteReadChannel2;
        long j;
        C63351 c633512;
        ByteReadChannel byteReadChannel3;
        long j2;
        long j3;
        ?? r3;
        if (continuation instanceof C63351) {
            c63351 = (C63351) continuation;
            if ((c63351.label & Integer.MIN_VALUE) != 0) {
                c63351.label -= Integer.MIN_VALUE;
            } else {
                c63351 = new C63351(continuation);
            }
        }
        Object obj = c63351.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r32 = c63351.label;
        try {
            if (r32 == 0) {
                ResultKt.throwOnFailure(obj);
                r32 = byteWriteChannel;
                j = 0;
                c633512 = c63351;
                byteReadChannel3 = byteReadChannel;
                if (byteReadChannel3.isClosedForRead()) {
                }
                return coroutine_suspended;
            }
            if (r32 == 1) {
                j2 = c63351.J$0;
                ByteWriteChannel byteWriteChannel2 = (ByteWriteChannel) c63351.L$1;
                byteReadChannel2 = (ByteReadChannel) c63351.L$0;
                ResultKt.throwOnFailure(obj);
                r32 = byteWriteChannel2;
                c63351.L$0 = byteReadChannel2;
                c63351.L$1 = r32;
                c63351.J$0 = j2;
                c63351.label = 2;
                r3 = r32;
            } else {
                if (r32 != 2) {
                    if (r32 == 3) {
                        j3 = c63351.J$0;
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxLong(j3);
                    }
                    if (r32 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th = (Throwable) c63351.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw th;
                }
                j2 = c63351.J$0;
                ByteWriteChannel byteWriteChannel3 = (ByteWriteChannel) c63351.L$1;
                byteReadChannel2 = (ByteReadChannel) c63351.L$0;
                ResultKt.throwOnFailure(obj);
                r3 = byteWriteChannel3;
                long j4 = j2;
                c633512 = c63351;
                byteReadChannel3 = byteReadChannel2;
                j = j4;
                r32 = r3;
                try {
                    if (byteReadChannel3.isClosedForRead()) {
                        long jTransferTo = j + byteReadChannel3.getReadBuffer().transferTo(r32.getWriteBuffer());
                        c633512.L$0 = byteReadChannel3;
                        c633512.L$1 = r32;
                        c633512.J$0 = jTransferTo;
                        c633512.label = 1;
                        if (r32.flush(c633512) != coroutine_suspended) {
                            byteReadChannel2 = byteReadChannel3;
                            c63351 = c633512;
                            j2 = jTransferTo;
                            r32 = r32;
                            c63351.L$0 = byteReadChannel2;
                            c63351.L$1 = r32;
                            c63351.J$0 = j2;
                            c63351.label = 2;
                            r3 = r32;
                        }
                    } else {
                        c633512.L$0 = null;
                        c633512.L$1 = null;
                        c633512.J$0 = j;
                        c633512.label = 3;
                        if (r32.flush(c633512) != coroutine_suspended) {
                            j3 = j;
                            return Boxing.boxLong(j3);
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    byteReadChannel2 = byteReadChannel3;
                    c63351 = c633512;
                    try {
                        byteReadChannel2.cancel(th);
                        ByteWriteChannelOperationsKt.close(r32, th);
                        throw th;
                    } catch (Throwable th3) {
                        c63351.L$0 = th3;
                        c63351.L$1 = null;
                        c63351.label = 4;
                        if (r32.flush(c63351) != coroutine_suspended) {
                            throw th3;
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a5, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r1, 0, r13, r7, null) == r2) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d7, code lost:
    
        if (r0 != r2) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00d7 -> B:20:0x005b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object copyTo(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j, Continuation<? super Long> continuation) throws Throwable {
        AnonymousClass2 anonymousClass2;
        ByteReadChannel byteReadChannel2;
        long j2;
        long j3;
        AnonymousClass2 anonymousClass22;
        ByteReadChannel byteReadChannel3;
        long j4;
        long j5;
        ?? r3;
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
        ?? r32 = anonymousClass2.label;
        int i = 1;
        try {
            if (r32 == 0) {
                ResultKt.throwOnFailure(obj);
                r32 = byteWriteChannel;
                j2 = j;
                j3 = j2;
                anonymousClass22 = anonymousClass2;
                byteReadChannel3 = byteReadChannel;
                if (byteReadChannel3.isClosedForRead()) {
                }
                anonymousClass22.L$0 = null;
                anonymousClass22.L$1 = null;
                anonymousClass22.J$0 = j3;
                anonymousClass22.J$1 = j2;
                anonymousClass22.label = 3;
                if (r32.flush(anonymousClass22) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (r32 == 1) {
                j2 = anonymousClass2.J$1;
                j3 = anonymousClass2.J$0;
                ByteWriteChannel byteWriteChannel2 = (ByteWriteChannel) anonymousClass2.L$1;
                byteReadChannel2 = (ByteReadChannel) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                r32 = byteWriteChannel2;
                long jMin = Math.min(j2, ByteReadPacketKt.getRemaining(byteReadChannel2.getReadBuffer()));
                byteReadChannel2.getReadBuffer().readTo(r32.getWriteBuffer(), jMin);
                j2 -= jMin;
                anonymousClass2.L$0 = byteReadChannel2;
                anonymousClass2.L$1 = r32;
                anonymousClass2.J$0 = j3;
                anonymousClass2.J$1 = j2;
                anonymousClass2.label = 2;
                Object objFlush = r32.flush(anonymousClass2);
                r3 = r32;
            } else {
                if (r32 != 2) {
                    if (r32 == 3) {
                        j4 = anonymousClass2.J$1;
                        j5 = anonymousClass2.J$0;
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxLong(j5 - j4);
                    }
                    if (r32 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th = (Throwable) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw th;
                }
                j2 = anonymousClass2.J$1;
                j3 = anonymousClass2.J$0;
                ByteWriteChannel byteWriteChannel3 = (ByteWriteChannel) anonymousClass2.L$1;
                byteReadChannel2 = (ByteReadChannel) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                r3 = byteWriteChannel3;
                try {
                    ByteReadChannel byteReadChannel4 = byteReadChannel2;
                    anonymousClass22 = anonymousClass2;
                    byteReadChannel3 = byteReadChannel4;
                    if (byteReadChannel3.isClosedForRead() && j2 > 0) {
                        if (byteReadChannel3.getReadBuffer().exhausted()) {
                            anonymousClass22.L$0 = byteReadChannel3;
                            anonymousClass22.L$1 = r32;
                            anonymousClass22.J$0 = j3;
                            anonymousClass22.J$1 = j2;
                            anonymousClass22.label = i;
                        }
                        AnonymousClass2 anonymousClass23 = anonymousClass22;
                        byteReadChannel2 = byteReadChannel3;
                        anonymousClass2 = anonymousClass23;
                        r32 = r32;
                        long jMin2 = Math.min(j2, ByteReadPacketKt.getRemaining(byteReadChannel2.getReadBuffer()));
                        byteReadChannel2.getReadBuffer().readTo(r32.getWriteBuffer(), jMin2);
                        j2 -= jMin2;
                        anonymousClass2.L$0 = byteReadChannel2;
                        anonymousClass2.L$1 = r32;
                        anonymousClass2.J$0 = j3;
                        anonymousClass2.J$1 = j2;
                        anonymousClass2.label = 2;
                        Object objFlush2 = r32.flush(anonymousClass2);
                        r3 = r32;
                    } else {
                        anonymousClass22.L$0 = null;
                        anonymousClass22.L$1 = null;
                        anonymousClass22.J$0 = j3;
                        anonymousClass22.J$1 = j2;
                        anonymousClass22.label = 3;
                        if (r32.flush(anonymousClass22) != coroutine_suspended) {
                            j4 = j2;
                            j5 = j3;
                            return Boxing.boxLong(j5 - j4);
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    AnonymousClass2 anonymousClass24 = anonymousClass22;
                    byteReadChannel2 = byteReadChannel3;
                    anonymousClass2 = anonymousClass24;
                    try {
                        byteReadChannel2.cancel(th);
                        ByteWriteChannelOperationsKt.close(r32, th);
                        throw th;
                    } catch (Throwable th3) {
                        anonymousClass2.L$0 = th3;
                        anonymousClass2.L$1 = null;
                        anonymousClass2.label = 4;
                        if (r32.flush(anonymousClass2) != coroutine_suspended) {
                            throw th3;
                        }
                    }
                }
                i = 1;
                r32 = r3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0071 -> B:12:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readByteArray(ByteReadChannel byteReadChannel, int i, Continuation<? super byte[]> continuation) throws EOFException {
        C63441 c63441;
        int i2;
        Sink sink;
        Buffer buffer;
        if (continuation instanceof C63441) {
            c63441 = (C63441) continuation;
            if ((c63441.label & Integer.MIN_VALUE) != 0) {
                c63441.label -= Integer.MIN_VALUE;
            } else {
                c63441 = new C63441(continuation);
            }
        }
        Object obj = c63441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c63441.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Buffer buffer2 = new Buffer();
            Buffer buffer3 = buffer2;
            i2 = i;
            sink = buffer3;
            buffer = buffer2;
            if (BytePacketBuilderKt.getSize(sink) < i2) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = c63441.I$0;
            sink = (Sink) c63441.L$2;
            buffer = (Buffer) c63441.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c63441.L$0;
            ResultKt.throwOnFailure(obj);
            C63441 c634412 = c63441;
            int i5 = i4;
            byteReadChannel = byteReadChannel2;
            Buffer buffer4 = buffer;
            C63441 c634413 = c634412;
            BytePacketBuilderKt.writePacket(sink, (Source) obj);
            i2 = i5;
            c63441 = c634413;
            buffer = buffer4;
            if (BytePacketBuilderKt.getSize(sink) < i2) {
                int size = i2 - BytePacketBuilderKt.getSize(sink);
                c63441.L$0 = byteReadChannel;
                c63441.L$1 = buffer;
                c63441.L$2 = sink;
                c63441.I$0 = i2;
                c63441.label = 1;
                Object packet = readPacket(byteReadChannel, size, c63441);
                if (packet == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c634412 = c63441;
                i5 = i2;
                obj = packet;
                Buffer buffer42 = buffer;
                C63441 c6344132 = c634412;
                BytePacketBuilderKt.writePacket(sink, (Source) obj);
                i2 = i5;
                c63441 = c6344132;
                buffer = buffer42;
                if (BytePacketBuilderKt.getSize(sink) < i2) {
                    return SourcesKt.readByteArray(buffer);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readRemaining(ByteReadChannel byteReadChannel, Continuation<? super Source> continuation) throws Throwable {
        C63511 c63511;
        Sink sinkBytePacketBuilder;
        if (continuation instanceof C63511) {
            c63511 = (C63511) continuation;
            if ((c63511.label & Integer.MIN_VALUE) != 0) {
                c63511.label -= Integer.MIN_VALUE;
            } else {
                c63511 = new C63511(continuation);
            }
        }
        Object obj = c63511.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63511.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            sinkBytePacketBuilder = BytePacketBuilderKt.BytePacketBuilder();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Sink sink = (Sink) c63511.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c63511.L$0;
            ResultKt.throwOnFailure(obj);
            sinkBytePacketBuilder = sink;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.isClosedForRead()) {
            sinkBytePacketBuilder.transferFrom(byteReadChannel.getReadBuffer());
            c63511.L$0 = byteReadChannel;
            c63511.L$1 = sinkBytePacketBuilder;
            c63511.label = 1;
            if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c63511, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        rethrowCloseCauseIfNeeded(byteReadChannel);
        return sinkBytePacketBuilder.getBufferField();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readRemaining(ByteReadChannel byteReadChannel, long j, Continuation<? super Source> continuation) {
        C63522 c63522;
        Sink sinkBytePacketBuilder;
        if (continuation instanceof C63522) {
            c63522 = (C63522) continuation;
            if ((c63522.label & Integer.MIN_VALUE) != 0) {
                c63522.label -= Integer.MIN_VALUE;
            } else {
                c63522 = new C63522(continuation);
            }
        }
        Object obj = c63522.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63522.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            sinkBytePacketBuilder = BytePacketBuilderKt.BytePacketBuilder();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = c63522.J$0;
            Sink sink = (Sink) c63522.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c63522.L$0;
            ResultKt.throwOnFailure(obj);
            sinkBytePacketBuilder = sink;
            j = j2;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.isClosedForRead()) {
            long remaining = 0;
            if (j <= 0) {
                break;
            }
            if (j >= ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer())) {
                remaining = j - ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer());
                Boxing.boxLong(byteReadChannel.getReadBuffer().transferTo(sinkBytePacketBuilder));
            } else {
                byteReadChannel.getReadBuffer().readTo(sinkBytePacketBuilder, j);
            }
            c63522.L$0 = byteReadChannel;
            c63522.L$1 = sinkBytePacketBuilder;
            c63522.J$0 = remaining;
            c63522.label = 1;
            if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c63522, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = remaining;
        }
        return sinkBytePacketBuilder.getBufferField();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readAvailable(ByteReadChannel byteReadChannel, byte[] bArr, int i, int i2, Continuation<? super Integer> continuation) {
        C63411 c63411;
        if (continuation instanceof C63411) {
            c63411 = (C63411) continuation;
            if ((c63411.label & Integer.MIN_VALUE) != 0) {
                c63411.label -= Integer.MIN_VALUE;
            } else {
                c63411 = new C63411(continuation);
            }
        }
        Object obj = c63411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c63411.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (byteReadChannel.isClosedForRead()) {
                return Boxing.boxInt(-1);
            }
            if (byteReadChannel.getReadBuffer().exhausted()) {
                c63411.L$0 = byteReadChannel;
                c63411.L$1 = bArr;
                c63411.I$0 = i;
                c63411.I$1 = i2;
                c63411.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c63411, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = c63411.I$1;
            int i5 = c63411.I$0;
            byte[] bArr2 = (byte[]) c63411.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c63411.L$0;
            ResultKt.throwOnFailure(obj);
            i2 = i4;
            byteReadChannel = byteReadChannel2;
            i = i5;
            bArr = bArr2;
        }
        return byteReadChannel.isClosedForRead() ? Boxing.boxInt(-1) : Boxing.boxInt(InputKt.readAvailable(byteReadChannel.getReadBuffer(), bArr, i, i2));
    }

    public static /* synthetic */ Object readAvailable$default(ByteReadChannel byteReadChannel, byte[] bArr, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        return readAvailable(byteReadChannel, bArr, i, i2, continuation);
    }

    public static final int readAvailable(ByteReadChannel byteReadChannel, int i, Function1<? super Buffer, Integer> block) {
        Intrinsics.checkNotNullParameter(byteReadChannel, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (i <= 0) {
            throw new IllegalArgumentException("min should be positive".toString());
        }
        if (i > 1048576) {
            throw new IllegalArgumentException(("Min(" + i + ") shouldn't be greater than 1048576").toString());
        }
        if (getAvailableForRead(byteReadChannel) < i) {
            return -1;
        }
        return block.invoke(byteReadChannel.getReadBuffer().getBufferField()).intValue();
    }

    public static /* synthetic */ ReaderJob reader$default(CoroutineScope coroutineScope, CoroutineContext coroutineContext, boolean z, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return reader(coroutineScope, coroutineContext, z, (Function2<? super ReaderScope, ? super Continuation<? super Unit>, ? extends Object>) function2);
    }

    public static final ReaderJob reader(CoroutineScope coroutineScope, CoroutineContext coroutineContext, boolean z, Function2<? super ReaderScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(block, "block");
        return reader(coroutineScope, coroutineContext, new ByteChannel(false, 1, null), block);
    }

    public static final ReaderJob reader(CoroutineScope coroutineScope, CoroutineContext coroutineContext, final ByteChannel channel, Function2<? super ReaderScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(block, "block");
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, coroutineContext, null, new ByteReadChannelOperationsKt$reader$job$1(block, channel, null), 2, null);
        jobLaunch$default.invokeOnCompletion(new Function1() { // from class: io.ktor.utils.io.ByteReadChannelOperationsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ByteReadChannelOperationsKt.reader$lambda$6$lambda$5(channel, (Throwable) obj);
            }
        });
        return new ReaderJob(CloseHookByteWriteChannelKt.onClose(channel, new C63561(jobLaunch$default, null)), jobLaunch$default);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reader$lambda$6$lambda$5(ByteChannel byteChannel, Throwable th) {
        if (th != null && !byteChannel.isClosedForRead()) {
            byteChannel.cancel(th);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$reader$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteReadChannelOperations.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteReadChannelOperationsKt$reader$1", f = "ByteReadChannelOperations.kt", i = {}, l = {353}, m = "invokeSuspend", n = {}, s = {})
    static final class C63561 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Job $job;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C63561(Job job, Continuation<? super C63561> continuation) {
            super(1, continuation);
            this.$job = job;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C63561(this.$job, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C63561) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$job.join(this) == coroutine_suspended) {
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

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0058 -> B:24:0x006f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x006b -> B:23:0x006d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readPacket(ByteReadChannel byteReadChannel, int i, Continuation<? super Source> continuation) throws EOFException {
        C63501 c63501;
        int i2;
        Buffer buffer;
        if (continuation instanceof C63501) {
            c63501 = (C63501) continuation;
            if ((c63501.label & Integer.MIN_VALUE) != 0) {
                c63501.label -= Integer.MIN_VALUE;
            } else {
                c63501 = new C63501(continuation);
            }
        }
        Object obj = c63501.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c63501.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = c63501.I$0;
            buffer = (Buffer) c63501.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c63501.L$0;
            ResultKt.throwOnFailure(obj);
            i2 = i4;
            byteReadChannel = byteReadChannel2;
            if (!byteReadChannel.isClosedForRead()) {
                long j = i2;
                if (ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()) > j - buffer.getSizeMut()) {
                    byteReadChannel.getReadBuffer().readTo(buffer, j - buffer.getSizeMut());
                } else {
                    Boxing.boxLong(byteReadChannel.getReadBuffer().transferTo(buffer));
                }
                if (buffer.getSizeMut() < i2) {
                    if (byteReadChannel.getReadBuffer().exhausted()) {
                        c63501.L$0 = byteReadChannel;
                        c63501.L$1 = buffer;
                        c63501.I$0 = i2;
                        c63501.label = 1;
                        if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c63501, 1, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        byteReadChannel2 = byteReadChannel;
                        i4 = i2;
                        i2 = i4;
                        byteReadChannel = byteReadChannel2;
                    }
                    if (!byteReadChannel.isClosedForRead()) {
                    }
                }
            }
            if (buffer.getSizeMut() < i2) {
                return buffer;
            }
            throw new EOFException("Not enough data available, required " + i2 + " bytes but only " + buffer.getSizeMut() + " available");
        }
        ResultKt.throwOnFailure(obj);
        i2 = i;
        buffer = new Buffer();
        if (buffer.getSizeMut() < i2) {
        }
        if (buffer.getSizeMut() < i2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object discardExact(ByteReadChannel byteReadChannel, long j, Continuation<? super Unit> continuation) throws EOFException {
        C63371 c63371;
        if (continuation instanceof C63371) {
            c63371 = (C63371) continuation;
            if ((c63371.label & Integer.MIN_VALUE) != 0) {
                c63371.label -= Integer.MIN_VALUE;
            } else {
                c63371 = new C63371(continuation);
            }
        }
        Object objDiscard = c63371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63371.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDiscard);
            c63371.J$0 = j;
            c63371.label = 1;
            objDiscard = discard(byteReadChannel, j, c63371);
            if (objDiscard == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c63371.J$0;
            ResultKt.throwOnFailure(objDiscard);
        }
        if (((Number) objDiscard).longValue() < j) {
            throw new EOFException("Unable to discard " + j + " bytes");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004e -> B:26:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0061 -> B:25:0x0064). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object discard(ByteReadChannel byteReadChannel, long j, Continuation<? super Long> continuation) throws EOFException {
        C63361 c63361;
        long j2;
        if (continuation instanceof C63361) {
            c63361 = (C63361) continuation;
            if ((c63361.label & Integer.MIN_VALUE) != 0) {
                c63361.label -= Integer.MIN_VALUE;
            } else {
                c63361 = new C63361(continuation);
            }
        }
        Object obj = c63361.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63361.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            j2 = j;
            if (j <= 0) {
            }
            return Boxing.boxLong(j2 - j);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        long j3 = c63361.J$1;
        j2 = c63361.J$0;
        ByteReadChannel byteReadChannel2 = (ByteReadChannel) c63361.L$0;
        ResultKt.throwOnFailure(obj);
        long j4 = j3;
        byteReadChannel = byteReadChannel2;
        j = j4;
        long jMin = Math.min(j, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
        ByteReadPacketKt.discard(byteReadChannel.getReadBuffer(), jMin);
        j -= jMin;
        if (j <= 0 && !byteReadChannel.isClosedForRead()) {
            if (getAvailableForRead(byteReadChannel) == 0) {
                c63361.L$0 = byteReadChannel;
                c63361.J$0 = j2;
                c63361.J$1 = j;
                c63361.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c63361, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteReadChannel2 = byteReadChannel;
                j3 = j;
                long j42 = j3;
                byteReadChannel = byteReadChannel2;
                j = j42;
            }
            long jMin2 = Math.min(j, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
            ByteReadPacketKt.discard(byteReadChannel.getReadBuffer(), jMin2);
            j -= jMin2;
            if (j <= 0) {
            }
            return Boxing.boxLong(j2 - j);
        }
        return Boxing.boxLong(j2 - j);
    }

    public static /* synthetic */ Object discard$default(ByteReadChannel byteReadChannel, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = Long.MAX_VALUE;
        }
        return discard(byteReadChannel, j, continuation);
    }

    public static /* synthetic */ Object readUTF8LineTo$default(ByteReadChannel byteReadChannel, Appendable appendable, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readUTF8LineTo(byteReadChannel, appendable, i, continuation);
    }

    public static final Object readUTF8LineTo(ByteReadChannel byteReadChannel, Appendable appendable, int i, Continuation<? super Boolean> continuation) {
        return m14991readUTF8LineToRRvyBJ8(byteReadChannel, appendable, i, LineEndingMode.INSTANCE.m15005getAnyf0jXZW8(), continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a3, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r20, 0, r2, 1, null) == r3) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x017c, code lost:
    
        if (r13.getSizeMut() >= r4) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x017e, code lost:
    
        r2.L$0 = r8;
        r2.L$1 = r15;
        r2.L$2 = r14;
        r2.L$3 = r13;
        r2.I$0 = r4;
        r2.I$1 = r0;
        r2.label = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0191, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r8, 0, r2, 1, null) != r3) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0193, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01b2, code lost:
    
        throw new io.ktor.utils.io.charsets.TooLongLineException("Line exceeds limit of " + r4 + " characters");
     */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x01d7: INVOKE (r14 I:java.lang.AutoCloseable), (r1 I:java.lang.Throwable) STATIC call: kotlin.jdk7.AutoCloseableKt.closeFinally(java.lang.AutoCloseable, java.lang.Throwable):void A[MD:(java.lang.AutoCloseable, java.lang.Throwable):void throws java.lang.Exception (m)], block:B:81:0x01d7 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d0 A[Catch: all -> 0x006d, LOOP:1: B:39:0x00d0->B:63:0x016e, LOOP_START, TryCatch #1 {all -> 0x006d, blocks: (B:14:0x0046, B:37:0x00ca, B:39:0x00d0, B:41:0x00da, B:43:0x00e6, B:45:0x00f0, B:50:0x010c, B:52:0x011e, B:54:0x013e, B:53:0x0135, B:59:0x0153, B:63:0x016e, B:64:0x0173, B:66:0x017e, B:69:0x0194, B:70:0x01b2, B:71:0x01b3, B:74:0x01be, B:76:0x01c8, B:19:0x0068, B:36:0x00c2), top: B:85:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011e A[Catch: all -> 0x006d, TryCatch #1 {all -> 0x006d, blocks: (B:14:0x0046, B:37:0x00ca, B:39:0x00d0, B:41:0x00da, B:43:0x00e6, B:45:0x00f0, B:50:0x010c, B:52:0x011e, B:54:0x013e, B:53:0x0135, B:59:0x0153, B:63:0x016e, B:64:0x0173, B:66:0x017e, B:69:0x0194, B:70:0x01b2, B:71:0x01b3, B:74:0x01be, B:76:0x01c8, B:19:0x0068, B:36:0x00c2), top: B:85:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0135 A[Catch: all -> 0x006d, TryCatch #1 {all -> 0x006d, blocks: (B:14:0x0046, B:37:0x00ca, B:39:0x00d0, B:41:0x00da, B:43:0x00e6, B:45:0x00f0, B:50:0x010c, B:52:0x011e, B:54:0x013e, B:53:0x0135, B:59:0x0153, B:63:0x016e, B:64:0x0173, B:66:0x017e, B:69:0x0194, B:70:0x01b2, B:71:0x01b3, B:74:0x01be, B:76:0x01c8, B:19:0x0068, B:36:0x00c2), top: B:85:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c8 A[Catch: all -> 0x006d, TRY_LEAVE, TryCatch #1 {all -> 0x006d, blocks: (B:14:0x0046, B:37:0x00ca, B:39:0x00d0, B:41:0x00da, B:43:0x00e6, B:45:0x00f0, B:50:0x010c, B:52:0x011e, B:54:0x013e, B:53:0x0135, B:59:0x0153, B:63:0x016e, B:64:0x0173, B:66:0x017e, B:69:0x0194, B:70:0x01b2, B:71:0x01b3, B:74:0x01be, B:76:0x01c8, B:19:0x0068, B:36:0x00c2), top: B:85:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX INFO: renamed from: readUTF8LineTo-RRvyBJ8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m14991readUTF8LineToRRvyBJ8(ByteReadChannel byteReadChannel, Appendable appendable, int i, int i2, Continuation<? super Boolean> continuation) throws Exception {
        C63552 c63552;
        Appendable appendable2;
        int i3;
        int i4;
        ByteReadChannel byteReadChannel2;
        int i5;
        Buffer buffer;
        Buffer buffer2;
        ByteReadChannel byteReadChannel3;
        Appendable appendable3;
        Throwable th;
        Appendable appendable4;
        Buffer buffer3;
        ByteReadChannel byteReadChannel4;
        Boolean boolBoxBoolean;
        if (continuation instanceof C63552) {
            c63552 = (C63552) continuation;
            if ((c63552.label & Integer.MIN_VALUE) != 0) {
                c63552.label -= Integer.MIN_VALUE;
            } else {
                c63552 = new C63552(continuation);
            }
        }
        Object obj = c63552.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = c63552.label;
        Throwable th2 = null;
        try {
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (byteReadChannel.getReadBuffer().exhausted()) {
                    c63552.L$0 = byteReadChannel;
                    appendable2 = appendable;
                    c63552.L$1 = appendable2;
                    i3 = i;
                    c63552.I$0 = i3;
                    i4 = i2;
                    c63552.I$1 = i4;
                    c63552.label = 1;
                } else {
                    appendable2 = appendable;
                    i3 = i;
                    i4 = i2;
                }
                byteReadChannel2 = byteReadChannel;
                i5 = i4;
            } else {
                if (i6 != 1) {
                    if (i6 == 2) {
                        i5 = c63552.I$0;
                        buffer3 = (Buffer) c63552.L$3;
                        buffer = (AutoCloseable) c63552.L$2;
                        appendable4 = (Appendable) c63552.L$1;
                        byteReadChannel4 = (ByteReadChannel) c63552.L$0;
                        ResultKt.throwOnFailure(obj);
                        byteReadChannel3 = byteReadChannel4;
                        buffer2 = buffer3;
                        appendable3 = appendable4;
                        th = th2;
                        if (byteReadChannel3.getReadBuffer().getBufferField().get(0L) != 10) {
                        }
                        appendable3.append(Utf8Kt.readString(buffer2));
                        Boolean boolBoxBoolean2 = Boxing.boxBoolean(true);
                        AutoCloseableKt.closeFinally(buffer, th);
                        return boolBoxBoolean2;
                    }
                    if (i6 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i5 = c63552.I$1;
                    i3 = c63552.I$0;
                    buffer2 = (Buffer) c63552.L$3;
                    buffer = (AutoCloseable) c63552.L$2;
                    appendable3 = (Appendable) c63552.L$1;
                    byteReadChannel3 = (ByteReadChannel) c63552.L$0;
                    ResultKt.throwOnFailure(obj);
                    th = null;
                    while (!byteReadChannel3.isClosedForRead()) {
                        while (true) {
                            if (byteReadChannel3.getReadBuffer().exhausted()) {
                                break;
                            }
                            byte b = byteReadChannel3.getReadBuffer().readByte();
                            if (b == 13) {
                                if (byteReadChannel3.getReadBuffer().exhausted()) {
                                    c63552.L$0 = byteReadChannel3;
                                    c63552.L$1 = appendable3;
                                    c63552.L$2 = buffer;
                                    c63552.L$3 = buffer2;
                                    c63552.I$0 = i5;
                                    c63552.label = 2;
                                    if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel3, 0, c63552, 1, null) != coroutine_suspended) {
                                        th2 = th;
                                        byteReadChannel4 = byteReadChannel3;
                                        buffer3 = buffer2;
                                        appendable4 = appendable3;
                                    }
                                }
                            } else {
                                if (b == 10) {
                                    readUTF8LineTo_RRvyBJ8$checkLineEndingAllowed(i5, LineEndingMode.INSTANCE.m15008getLFf0jXZW8());
                                    appendable3.append(Utf8Kt.readString(buffer2));
                                    Boolean boolBoxBoolean3 = Boxing.boxBoolean(true);
                                    AutoCloseableKt.closeFinally(buffer, th);
                                    return boolBoxBoolean3;
                                }
                                buffer2.writeByte(b);
                            }
                        }
                        if (byteReadChannel3.getReadBuffer().getBufferField().get(0L) != 10) {
                            readUTF8LineTo_RRvyBJ8$checkLineEndingAllowed(i5, LineEndingMode.INSTANCE.m15007getCRLFf0jXZW8());
                            Boxing.boxLong(ByteReadPacketKt.discard(byteReadChannel3.getReadBuffer(), 1L));
                        } else {
                            readUTF8LineTo_RRvyBJ8$checkLineEndingAllowed(i5, LineEndingMode.INSTANCE.m15006getCRf0jXZW8());
                        }
                        appendable3.append(Utf8Kt.readString(buffer2));
                        Boolean boolBoxBoolean22 = Boxing.boxBoolean(true);
                        AutoCloseableKt.closeFinally(buffer, th);
                        return boolBoxBoolean22;
                    }
                    boolBoxBoolean = Boxing.boxBoolean(buffer2.getSizeMut() > 0);
                    if (boolBoxBoolean.booleanValue()) {
                        appendable3.append(Utf8Kt.readString(buffer2));
                    }
                    AutoCloseableKt.closeFinally(buffer, th);
                    return boolBoxBoolean;
                }
                i5 = c63552.I$1;
                i3 = c63552.I$0;
                Appendable appendable5 = (Appendable) c63552.L$1;
                byteReadChannel2 = (ByteReadChannel) c63552.L$0;
                ResultKt.throwOnFailure(obj);
                appendable2 = appendable5;
            }
            if (byteReadChannel2.isClosedForRead()) {
                return Boxing.boxBoolean(false);
            }
            buffer = new Buffer();
            ByteReadChannel byteReadChannel5 = byteReadChannel2;
            buffer2 = buffer;
            byteReadChannel3 = byteReadChannel5;
            appendable3 = appendable2;
            th = null;
            while (!byteReadChannel3.isClosedForRead()) {
            }
            boolBoxBoolean = Boxing.boxBoolean(buffer2.getSizeMut() > 0);
            if (boolBoxBoolean.booleanValue()) {
            }
            AutoCloseableKt.closeFinally(buffer, th);
            return boolBoxBoolean;
        } finally {
        }
    }

    /* JADX INFO: renamed from: readUTF8LineTo-RRvyBJ8$default, reason: not valid java name */
    public static /* synthetic */ Object m14992readUTF8LineToRRvyBJ8$default(ByteReadChannel byteReadChannel, Appendable appendable, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i3 & 4) != 0) {
            i2 = LineEndingMode.INSTANCE.m15005getAnyf0jXZW8();
        }
        return m14991readUTF8LineToRRvyBJ8(byteReadChannel, appendable, i, i2, continuation);
    }

    private static final void readUTF8LineTo_RRvyBJ8$checkLineEndingAllowed(int i, int i2) throws IOException {
        if (!LineEndingMode.m14998containslTjpP64(i, i2)) {
            throw new IOException("Unexpected line ending " + ((Object) LineEndingMode.m15003toStringimpl(i2)) + ", while expected " + ((Object) LineEndingMode.m15003toStringimpl(i)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object read(ByteReadChannel byteReadChannel, Function4<? super byte[], ? super Integer, ? super Integer, ? super Continuation<? super Integer>, ? extends Object> function4, Continuation<? super Integer> continuation) throws EOFException {
        C63401 c63401;
        Buffer buffer;
        Ref.IntRef intRef;
        Ref.IntRef intRef2;
        Segment segment;
        int i;
        if (continuation instanceof C63401) {
            c63401 = (C63401) continuation;
            if ((c63401.label & Integer.MIN_VALUE) != 0) {
                c63401.label -= Integer.MIN_VALUE;
            } else {
                c63401 = new C63401(continuation);
            }
        }
        Object obj = c63401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c63401.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (byteReadChannel.isClosedForRead()) {
                return Boxing.boxInt(-1);
            }
            if (byteReadChannel.getReadBuffer().exhausted()) {
                c63401.L$0 = byteReadChannel;
                c63401.L$1 = function4;
                c63401.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c63401, 1, null) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                intRef = (Ref.IntRef) c63401.L$3;
                segment = (Segment) c63401.L$2;
                buffer = (Buffer) c63401.L$1;
                intRef2 = (Ref.IntRef) c63401.L$0;
                ResultKt.throwOnFailure(obj);
                intRef.element = ((Number) obj).intValue();
                i = intRef2.element;
                if (i != 0) {
                    if (i < 0) {
                        throw new IllegalStateException("Returned negative read bytes count");
                    }
                    if (i > segment.getSize()) {
                        throw new IllegalStateException("Returned too many bytes");
                    }
                    buffer.skip(i);
                }
                return Boxing.boxInt(intRef2.element);
            }
            function4 = (Function4) c63401.L$1;
            byteReadChannel = (ByteReadChannel) c63401.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (byteReadChannel.isClosedForRead()) {
            return Boxing.boxInt(-1);
        }
        Ref.IntRef intRef3 = new Ref.IntRef();
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.INSTANCE;
        Buffer bufferField = byteReadChannel.getReadBuffer().getBufferField();
        if (bufferField.exhausted()) {
            throw new IllegalArgumentException("Buffer is empty".toString());
        }
        Segment head = bufferField.getHead();
        Intrinsics.checkNotNull(head);
        byte[] bArrDataAsByteArray = head.dataAsByteArray(true);
        int pos = head.getPos();
        int limit = head.getLimit();
        Integer numBoxInt = Boxing.boxInt(pos);
        Integer numBoxInt2 = Boxing.boxInt(limit);
        c63401.L$0 = intRef3;
        c63401.L$1 = bufferField;
        c63401.L$2 = head;
        c63401.L$3 = intRef3;
        c63401.label = 2;
        Object objInvoke = function4.invoke(bArrDataAsByteArray, numBoxInt, numBoxInt2, c63401);
        if (objInvoke != coroutine_suspended) {
            buffer = bufferField;
            intRef = intRef3;
            intRef2 = intRef;
            obj = objInvoke;
            segment = head;
            intRef.element = ((Number) obj).intValue();
            i = intRef2.element;
            if (i != 0) {
            }
            return Boxing.boxInt(intRef2.element);
        }
        return coroutine_suspended;
    }

    private static final Object read$$forInline(ByteReadChannel byteReadChannel, Function4<? super byte[], ? super Integer, ? super Integer, ? super Continuation<? super Integer>, ? extends Object> function4, Continuation<? super Integer> continuation) throws EOFException {
        if (byteReadChannel.isClosedForRead()) {
            return -1;
        }
        if (byteReadChannel.getReadBuffer().exhausted()) {
            ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, continuation, 1, null);
        }
        if (byteReadChannel.isClosedForRead()) {
            return -1;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.INSTANCE;
        Buffer bufferField = byteReadChannel.getReadBuffer().getBufferField();
        if (bufferField.exhausted()) {
            throw new IllegalArgumentException("Buffer is empty".toString());
        }
        Segment head = bufferField.getHead();
        Intrinsics.checkNotNull(head);
        intRef.element = ((Number) function4.invoke(head.dataAsByteArray(true), Integer.valueOf(Integer.valueOf(head.getPos()).intValue()), Integer.valueOf(Integer.valueOf(head.getLimit()).intValue()), null)).intValue();
        int iIntValue = Integer.valueOf(intRef.element).intValue();
        if (iIntValue != 0) {
            if (iIntValue < 0) {
                throw new IllegalStateException("Returned negative read bytes count");
            }
            if (iIntValue > head.getSize()) {
                throw new IllegalStateException("Returned too many bytes");
            }
            bufferField.skip(iIntValue);
        }
        return Integer.valueOf(intRef.element);
    }

    public static final int getAvailableForRead(ByteReadChannel byteReadChannel) {
        Intrinsics.checkNotNullParameter(byteReadChannel, "<this>");
        return (int) byteReadChannel.getReadBuffer().getBufferField().getSizeMut();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005c -> B:29:0x007b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0071 -> B:28:0x0076). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readFully(ByteReadChannel byteReadChannel, byte[] bArr, int i, int i2, Continuation<? super Unit> continuation) throws EOFException {
        C63471 c63471;
        if (continuation instanceof C63471) {
            c63471 = (C63471) continuation;
            if ((c63471.label & Integer.MIN_VALUE) != 0) {
                c63471.label -= Integer.MIN_VALUE;
            } else {
                c63471 = new C63471(continuation);
            }
        }
        Object obj = c63471.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c63471.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (i2 > i && byteReadChannel.isClosedForRead()) {
                throw new EOFException("Channel is already closed");
            }
            if (i < i2) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = c63471.I$1;
            int i5 = c63471.I$0;
            byte[] bArr2 = (byte[]) c63471.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c63471.L$0;
            ResultKt.throwOnFailure(obj);
            byte[] bArr3 = bArr2;
            i = i4;
            byteReadChannel = byteReadChannel2;
            i2 = i5;
            bArr = bArr3;
            if (byteReadChannel.isClosedForRead()) {
                int iMin = Math.min(i2 - i, (int) ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer())) + i;
                SourcesKt.readTo(byteReadChannel.getReadBuffer(), bArr, i, iMin);
                i = iMin;
                if (i < i2) {
                    if (byteReadChannel.getReadBuffer().exhausted()) {
                        c63471.L$0 = byteReadChannel;
                        c63471.L$1 = bArr;
                        c63471.I$0 = i2;
                        c63471.I$1 = i;
                        c63471.label = 1;
                        if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c63471, 1, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        int i6 = i2;
                        byteReadChannel2 = byteReadChannel;
                        i4 = i;
                        bArr2 = bArr;
                        i5 = i6;
                        byte[] bArr32 = bArr2;
                        i = i4;
                        byteReadChannel = byteReadChannel2;
                        i2 = i5;
                        bArr = bArr32;
                    }
                    if (byteReadChannel.isClosedForRead()) {
                        throw new EOFException("Channel is already closed");
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
        }
    }

    public static /* synthetic */ Object readFully$default(ByteReadChannel byteReadChannel, byte[] bArr, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return readFully(byteReadChannel, bArr, i, i2, continuation);
    }

    public static final void rethrowCloseCauseIfNeeded(ByteReadChannel byteReadChannel) throws Throwable {
        Intrinsics.checkNotNullParameter(byteReadChannel, "<this>");
        Throwable closedCause = byteReadChannel.getClosedCause();
        if (closedCause != null) {
            throw closedCause;
        }
    }

    public static final void rethrowCloseCauseIfNeeded(ByteWriteChannel byteWriteChannel) throws Throwable {
        Intrinsics.checkNotNullParameter(byteWriteChannel, "<this>");
        Throwable closedCause = byteWriteChannel.getClosedCause();
        if (closedCause != null) {
            throw closedCause;
        }
    }

    public static final void rethrowCloseCauseIfNeeded(ByteChannel byteChannel) {
        Intrinsics.checkNotNullParameter(byteChannel, "<this>");
        Throwable closedCause = byteChannel.getClosedCause();
        if (closedCause != null) {
            throw closedCause;
        }
    }

    public static /* synthetic */ Object readUntil$default(ByteReadChannel byteReadChannel, ByteString byteString, ByteWriteChannel byteWriteChannel, long j, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            j = Long.MAX_VALUE;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            z = false;
        }
        return readUntil(byteReadChannel, byteString, byteWriteChannel, j2, z, continuation);
    }

    public static final Object readUntil(ByteReadChannel byteReadChannel, ByteString byteString, ByteWriteChannel byteWriteChannel, long j, boolean z, Continuation<? super Long> continuation) {
        return new ByteChannelScanner(byteReadChannel, byteString, byteWriteChannel, j).findNext$ktor_io(z, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
        if (discard(r5, r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object skipIfFound(ByteReadChannel byteReadChannel, ByteString byteString, Continuation<? super Boolean> continuation) {
        C63571 c63571;
        if (continuation instanceof C63571) {
            c63571 = (C63571) continuation;
            if ((c63571.label & Integer.MIN_VALUE) != 0) {
                c63571.label -= Integer.MIN_VALUE;
            } else {
                c63571 = new C63571(continuation);
            }
        }
        Object objPeek = c63571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63571.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPeek);
            int size = byteString.getSize();
            c63571.L$0 = byteReadChannel;
            c63571.L$1 = byteString;
            c63571.label = 1;
            objPeek = peek(byteReadChannel, size, c63571);
            if (objPeek != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objPeek);
            return Boxing.boxBoolean(true);
        }
        byteString = (ByteString) c63571.L$1;
        byteReadChannel = (ByteReadChannel) c63571.L$0;
        ResultKt.throwOnFailure(objPeek);
        if (Intrinsics.areEqual(objPeek, byteString)) {
            long size2 = byteString.getSize();
            c63571.L$0 = null;
            c63571.L$1 = null;
            c63571.label = 2;
        } else {
            return Boxing.boxBoolean(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object peek(ByteReadChannel byteReadChannel, int i, Continuation<? super ByteString> continuation) {
        C63391 c63391;
        if (continuation instanceof C63391) {
            c63391 = (C63391) continuation;
            if ((c63391.label & Integer.MIN_VALUE) != 0) {
                c63391.label -= Integer.MIN_VALUE;
            } else {
                c63391 = new C63391(continuation);
            }
        }
        Object objAwaitContent = c63391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c63391.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwaitContent);
            if (byteReadChannel.isClosedForRead()) {
                return null;
            }
            c63391.L$0 = byteReadChannel;
            c63391.I$0 = i;
            c63391.label = 1;
            objAwaitContent = byteReadChannel.awaitContent(i, c63391);
            if (objAwaitContent == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c63391.I$0;
            byteReadChannel = (ByteReadChannel) c63391.L$0;
            ResultKt.throwOnFailure(objAwaitContent);
        }
        if (((Boolean) objAwaitContent).booleanValue()) {
            return ByteStringsKt.readByteString(byteReadChannel.getReadBuffer().peek(), i);
        }
        return null;
    }
}
