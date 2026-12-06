package io.ktor.http.cio;

import com.appsflyer.AppsFlyerProperties;
import com.google.common.net.HttpHeaders;
import io.ktor.http.ContentDisposition;
import io.ktor.http.cio.MultipartEvent;
import io.ktor.http.content.MultiPartData;
import io.ktor.http.content.PartData;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.DeprecationKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.io.Source;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: CIOMultipartDataBase.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0010J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lio/ktor/http/cio/CIOMultipartDataBase;", "Lio/ktor/http/content/MultiPartData;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/utils/io/ByteReadChannel;", AppsFlyerProperties.CHANNEL, "", "contentType", "", "contentLength", "formFieldLimit", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/CharSequence;Ljava/lang/Long;J)V", "Lio/ktor/http/content/PartData;", "readPart", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readPartSuspend", "Lio/ktor/http/cio/MultipartEvent;", "event", "eventToData", "(Lio/ktor/http/cio/MultipartEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/cio/MultipartEvent$MultipartPart;", "part", "partToData", "(Lio/ktor/http/cio/MultipartEvent$MultipartPart;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "previousPart", "Lio/ktor/http/content/PartData;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "events", "Lkotlinx/coroutines/channels/ReceiveChannel;", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CIOMultipartDataBase implements MultiPartData, CoroutineScope {
    private final CoroutineContext coroutineContext;
    private final ReceiveChannel<MultipartEvent> events;
    private PartData previousPart;

    /* JADX INFO: renamed from: io.ktor.http.cio.CIOMultipartDataBase$eventToData$1, reason: invalid class name */
    /* JADX INFO: compiled from: CIOMultipartDataBase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.CIOMultipartDataBase", f = "CIOMultipartDataBase.kt", i = {0}, l = {62}, m = "eventToData", n = {"event"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CIOMultipartDataBase.this.eventToData(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.CIOMultipartDataBase$partToData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CIOMultipartDataBase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.CIOMultipartDataBase", f = "CIOMultipartDataBase.kt", i = {0, 1, 1}, l = {75, EACTags.HISTORICAL_BYTES}, m = "partToData", n = {"part", "part", "headers"}, s = {"L$0", "L$0", "L$1"})
    static final class C63041 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C63041(Continuation<? super C63041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CIOMultipartDataBase.this.partToData(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.CIOMultipartDataBase$readPart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CIOMultipartDataBase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.CIOMultipartDataBase", f = "CIOMultipartDataBase.kt", i = {}, l = {39, 45}, m = "readPart", n = {}, s = {})
    static final class C63051 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C63051(Continuation<? super C63051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CIOMultipartDataBase.this.readPart(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CIOMultipartDataBase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.CIOMultipartDataBase", f = "CIOMultipartDataBase.kt", i = {}, l = {51, 52}, m = "readPartSuspend", n = {}, s = {})
    static final class C63061 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C63061(Continuation<? super C63061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CIOMultipartDataBase.this.readPartSuspend(this);
        }
    }

    public CIOMultipartDataBase(CoroutineContext coroutineContext, ByteReadChannel channel, CharSequence contentType, Long l, long j) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.coroutineContext = coroutineContext;
        this.events = MultipartKt.parseMultipart(this, channel, contentType, l, j);
    }

    public /* synthetic */ CIOMultipartDataBase(CoroutineContext coroutineContext, ByteReadChannel byteReadChannel, CharSequence charSequence, Long l, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineContext, byteReadChannel, charSequence, l, (i & 16) != 0 ? 65536L : j);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        if (r6 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0067 -> B:31:0x006a). Please report as a decompilation issue!!! */
    @Override // io.ktor.http.content.MultiPartData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object readPart(Continuation<? super PartData> continuation) {
        C63051 c63051;
        Function0<Unit> dispose;
        MultipartEvent multipartEvent;
        if (continuation instanceof C63051) {
            c63051 = (C63051) continuation;
            if ((c63051.label & Integer.MIN_VALUE) != 0) {
                c63051.label -= Integer.MIN_VALUE;
            } else {
                c63051 = new C63051(continuation);
            }
        }
        Object objEventToData = c63051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63051.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objEventToData);
            PartData partData = this.previousPart;
            if (partData != null && (dispose = partData.getDispose()) != null) {
                dispose.invoke();
            }
            multipartEvent = (MultipartEvent) ChannelResult.m16569getOrNullimpl(this.events.mo16557tryReceivePtdJZtk());
            if (multipartEvent == null) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEventToData);
            return objEventToData;
        }
        ResultKt.throwOnFailure(objEventToData);
        PartData partData2 = (PartData) objEventToData;
        if (partData2 != null) {
            this.previousPart = partData2;
            return partData2;
        }
        multipartEvent = (MultipartEvent) ChannelResult.m16569getOrNullimpl(this.events.mo16557tryReceivePtdJZtk());
        if (multipartEvent == null) {
            c63051.label = 1;
            objEventToData = eventToData(multipartEvent, c63051);
        } else {
            c63051.label = 2;
            Object partSuspend = readPartSuspend(c63051);
            if (partSuspend != coroutine_suspended) {
                return partSuspend;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
    
        if (r6 != r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047 A[Catch: ClosedReceiveChannelException -> 0x0057, PHI: r6
      0x0047: PHI (r6v3 java.lang.Object) = (r6v7 java.lang.Object), (r6v1 java.lang.Object) binds: [B:20:0x0044, B:16:0x0035] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {ClosedReceiveChannelException -> 0x0057, blocks: (B:12:0x0029, B:25:0x0052, B:19:0x003c, B:22:0x0047, B:16:0x0035), top: B:30:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x004f -> B:25:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readPartSuspend(Continuation<? super PartData> continuation) {
        C63061 c63061;
        if (continuation instanceof C63061) {
            c63061 = (C63061) continuation;
            if ((c63061.label & Integer.MIN_VALUE) != 0) {
                c63061.label -= Integer.MIN_VALUE;
            } else {
                c63061 = new C63061(continuation);
            }
        }
        Object objEventToData = c63061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63061.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objEventToData);
                ReceiveChannel<MultipartEvent> receiveChannel = this.events;
                c63061.label = 1;
                objEventToData = receiveChannel.receive(c63061);
                if (objEventToData == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objEventToData);
                PartData partData = (PartData) objEventToData;
                if (partData != null) {
                    return partData;
                }
                ReceiveChannel<MultipartEvent> receiveChannel2 = this.events;
                c63061.label = 1;
                objEventToData = receiveChannel2.receive(c63061);
                if (objEventToData == coroutine_suspended) {
                    c63061.label = 2;
                    objEventToData = eventToData((MultipartEvent) objEventToData, c63061);
                }
                return coroutine_suspended;
            }
            ResultKt.throwOnFailure(objEventToData);
            c63061.label = 2;
            objEventToData = eventToData((MultipartEvent) objEventToData, c63061);
        } catch (ClosedReceiveChannelException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object eventToData(MultipartEvent multipartEvent, Continuation<? super PartData> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objPartToData = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objPartToData);
                if (!(multipartEvent instanceof MultipartEvent.MultipartPart)) {
                    return null;
                }
                anonymousClass1.L$0 = multipartEvent;
                anonymousClass1.label = 1;
                objPartToData = partToData((MultipartEvent.MultipartPart) multipartEvent, anonymousClass1);
                if (objPartToData == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objPartToData);
            }
            return (PartData) objPartToData;
        } finally {
            multipartEvent.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object partToData(final MultipartEvent.MultipartPart multipartPart, Continuation<? super PartData> continuation) throws Exception {
        C63041 c63041;
        final MultipartEvent.MultipartPart multipartPart2;
        HttpHeadersMap httpHeadersMap;
        if (continuation instanceof C63041) {
            c63041 = (C63041) continuation;
            if ((c63041.label & Integer.MIN_VALUE) != 0) {
                c63041.label -= Integer.MIN_VALUE;
            } else {
                c63041 = new C63041(continuation);
            }
        }
        Object objAwait = c63041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63041.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwait);
            Deferred<HttpHeadersMap> headers = multipartPart.getHeaders();
            c63041.L$0 = multipartPart;
            c63041.label = 1;
            objAwait = headers.await(c63041);
            if (objAwait != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            multipartPart = (MultipartEvent.MultipartPart) c63041.L$0;
            ResultKt.throwOnFailure(objAwait);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            httpHeadersMap = (HttpHeadersMap) c63041.L$1;
            multipartPart2 = (MultipartEvent.MultipartPart) c63041.L$0;
            ResultKt.throwOnFailure(objAwait);
            Source source = (Source) objAwait;
            try {
                PartData.FormItem formItem = new PartData.FormItem(DeprecationKt.readText(source), new Function0() { // from class: io.ktor.http.cio.CIOMultipartDataBase$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CIOMultipartDataBase.partToData$lambda$4$lambda$3(multipartPart2);
                    }
                }, new CIOHeaders(httpHeadersMap));
                AutoCloseableKt.closeFinally(source, null);
                return formItem;
            } finally {
            }
        }
        HttpHeadersMap httpHeadersMap2 = (HttpHeadersMap) objAwait;
        CharSequence charSequence = httpHeadersMap2.get(HttpHeaders.CONTENT_DISPOSITION);
        ContentDisposition contentDisposition = charSequence != null ? ContentDisposition.INSTANCE.parse(charSequence.toString()) : null;
        String strParameter = contentDisposition != null ? contentDisposition.parameter(ContentDisposition.Parameters.FileName) : null;
        ByteReadChannel body = multipartPart.getBody();
        if (strParameter == null) {
            c63041.L$0 = multipartPart;
            c63041.L$1 = httpHeadersMap2;
            c63041.label = 2;
            Object remaining = ByteReadChannelOperationsKt.readRemaining(body, c63041);
            if (remaining != coroutine_suspended) {
                multipartPart2 = multipartPart;
                httpHeadersMap = httpHeadersMap2;
                objAwait = remaining;
                Source source2 = (Source) objAwait;
                PartData.FormItem formItem2 = new PartData.FormItem(DeprecationKt.readText(source2), new Function0() { // from class: io.ktor.http.cio.CIOMultipartDataBase$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CIOMultipartDataBase.partToData$lambda$4$lambda$3(multipartPart2);
                    }
                }, new CIOHeaders(httpHeadersMap));
                AutoCloseableKt.closeFinally(source2, null);
                return formItem2;
            }
            return coroutine_suspended;
        }
        return new PartData.FileItem(new Function0() { // from class: io.ktor.http.cio.CIOMultipartDataBase$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return multipartPart.getBody();
            }
        }, new Function0() { // from class: io.ktor.http.cio.CIOMultipartDataBase$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CIOMultipartDataBase.partToData$lambda$6(multipartPart);
            }
        }, new CIOHeaders(httpHeadersMap2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit partToData$lambda$4$lambda$3(MultipartEvent.MultipartPart multipartPart) throws InterruptedException {
        multipartPart.release();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit partToData$lambda$6(MultipartEvent.MultipartPart multipartPart) throws InterruptedException {
        multipartPart.release();
        return Unit.INSTANCE;
    }
}
