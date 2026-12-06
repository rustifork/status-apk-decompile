package io.ktor.client.plugins;

import app.notifee.core.event.LogEvent;
import com.facebook.imagepipeline.transcoder.JpegTranscoderUtils;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.UtilsKt;
import io.ktor.client.plugins.DefaultTransformKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.cio.CIOMultipartDataBase;
import io.ktor.http.content.MultiPartData;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.TextContent;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelKt;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.DeprecationKt;
import io.ktor.utils.io.WriterJob;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.io.Source;
import org.slf4j.Logger;

/* JADX INFO: compiled from: DefaultTransform.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/ktor/client/HttpClient;", "", "defaultTransformers", "(Lio/ktor/client/HttpClient;)V", "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "LOGGER", "Lorg/slf4j/Logger;", "ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DefaultTransformKt {
    private static final Logger LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.defaultTransformers");

    /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1, reason: invalid class name */
    /* JADX INFO: compiled from: DefaultTransform.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "body"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1", f = "DefaultTransform.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = pipelineContext;
            anonymousClass1.L$1 = obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OutgoingContent.ReadChannelContent readChannelContentPlatformRequestDefaultTransform;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final PipelineContext pipelineContext = (PipelineContext) this.L$0;
                final Object obj2 = this.L$1;
                if (((HttpRequestBuilder) pipelineContext.getContext()).getHeaders().get(HttpHeaders.INSTANCE.getAccept()) == null) {
                    ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders().append(HttpHeaders.INSTANCE.getAccept(), "*/*");
                }
                final ContentType contentType = HttpMessagePropertiesKt.contentType((HttpMessageBuilder) pipelineContext.getContext());
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    if (contentType == null) {
                        contentType = ContentType.Text.INSTANCE.getPlain();
                    }
                    readChannelContentPlatformRequestDefaultTransform = new TextContent(str, contentType, null, 4, null);
                } else if (obj2 instanceof byte[]) {
                    readChannelContentPlatformRequestDefaultTransform = new OutgoingContent.ByteArrayContent(contentType, obj2) { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$content$1
                        final /* synthetic */ Object $body;
                        private final long contentLength;
                        private final ContentType contentType;

                        {
                            this.$body = obj2;
                            this.contentType = contentType == null ? ContentType.Application.INSTANCE.getOctetStream() : contentType;
                            this.contentLength = ((byte[]) obj2).length;
                        }

                        @Override // io.ktor.http.content.OutgoingContent
                        public ContentType getContentType() {
                            return this.contentType;
                        }

                        @Override // io.ktor.http.content.OutgoingContent
                        public Long getContentLength() {
                            return Long.valueOf(this.contentLength);
                        }

                        @Override // io.ktor.http.content.OutgoingContent.ByteArrayContent
                        /* JADX INFO: renamed from: bytes */
                        public byte[] getContent() {
                            return (byte[]) this.$body;
                        }
                    };
                } else if (obj2 instanceof ByteReadChannel) {
                    readChannelContentPlatformRequestDefaultTransform = new OutgoingContent.ReadChannelContent(pipelineContext, contentType, obj2) { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$content$2
                        final /* synthetic */ Object $body;
                        private final Long contentLength;
                        private final ContentType contentType;

                        {
                            this.$body = obj2;
                            String str2 = pipelineContext.getContext().getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
                            this.contentLength = str2 != null ? Long.valueOf(Long.parseLong(str2)) : null;
                            this.contentType = contentType == null ? ContentType.Application.INSTANCE.getOctetStream() : contentType;
                        }

                        @Override // io.ktor.http.content.OutgoingContent
                        public Long getContentLength() {
                            return this.contentLength;
                        }

                        @Override // io.ktor.http.content.OutgoingContent
                        public ContentType getContentType() {
                            return this.contentType;
                        }

                        @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
                        public ByteReadChannel readFrom() {
                            return (ByteReadChannel) this.$body;
                        }
                    };
                } else {
                    readChannelContentPlatformRequestDefaultTransform = obj2 instanceof OutgoingContent ? (OutgoingContent) obj2 : DefaultTransformersJvmKt.platformRequestDefaultTransform(contentType, (HttpRequestBuilder) pipelineContext.getContext(), obj2);
                }
                if ((readChannelContentPlatformRequestDefaultTransform != null ? readChannelContentPlatformRequestDefaultTransform.getContentType() : null) != null) {
                    ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders().remove(HttpHeaders.INSTANCE.getContentType());
                    DefaultTransformKt.LOGGER.trace("Transformed with default transformers request body for " + ((HttpRequestBuilder) pipelineContext.getContext()).getUrl() + " from " + Reflection.getOrCreateKotlinClass(obj2.getClass()));
                    this.L$0 = null;
                    this.label = 1;
                    if (pipelineContext.proceedWith(readChannelContentPlatformRequestDefaultTransform, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public static final void defaultTransformers(HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(httpClient, "<this>");
        httpClient.getRequestPipeline().intercept(HttpRequestPipeline.INSTANCE.getRender(), new AnonymousClass1(null));
        httpClient.getResponsePipeline().intercept(HttpResponsePipeline.INSTANCE.getParse(), new AnonymousClass2(httpClient, null));
        DefaultTransformersJvmKt.platformResponseDefaultTransformers(httpClient);
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2, reason: invalid class name */
    /* JADX INFO: compiled from: DefaultTransform.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "<destruct>"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2", f = "DefaultTransform.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9}, l = {72, 76, 76, 81, 81, JpegTranscoderUtils.DEFAULT_JPEG_QUALITY, 92, 116, 121, 137}, m = "invokeSuspend", n = {"$this$intercept", LogEvent.LEVEL_INFO, "$this$intercept", LogEvent.LEVEL_INFO, "$this$intercept", LogEvent.LEVEL_INFO, "$this$intercept", LogEvent.LEVEL_INFO, "$this$intercept", LogEvent.LEVEL_INFO, "$this$intercept", LogEvent.LEVEL_INFO, "$this$intercept", LogEvent.LEVEL_INFO, "$this$intercept", LogEvent.LEVEL_INFO, "$this$intercept", LogEvent.LEVEL_INFO, "$this$intercept", LogEvent.LEVEL_INFO}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<PipelineContext<HttpResponseContainer, HttpClientCall>, HttpResponseContainer, Continuation<? super Unit>, Object> {
        final /* synthetic */ HttpClient $this_defaultTransformers;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(HttpClient httpClient, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$this_defaultTransformers = httpClient;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_defaultTransformers, continuation);
            anonymousClass2.L$0 = pipelineContext;
            anonymousClass2.L$1 = httpResponseContainer;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0166  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x01e6  */
        /* JADX WARN: Removed duplicated region for block: B:95:0x0364  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x036c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            PipelineContext pipelineContext;
            TypeInfo expectedType;
            Object remaining;
            PipelineContext pipelineContext2;
            PipelineContext pipelineContext3;
            TypeInfo typeInfo;
            Object objProceedWith;
            TypeInfo typeInfo2;
            Object objProceedWith2;
            Object objProceedWith3;
            Object byteArray;
            PipelineContext pipelineContext4;
            TypeInfo typeInfo3;
            Object remaining2;
            PipelineContext pipelineContext5;
            TypeInfo typeInfo4;
            Object objProceedWith4;
            Object objProceedWith5;
            TypeInfo typeInfo5;
            Object objProceedWith6;
            Object objProceedWith7;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    pipelineContext = (PipelineContext) this.L$0;
                    HttpResponseContainer httpResponseContainer = (HttpResponseContainer) this.L$1;
                    expectedType = httpResponseContainer.getExpectedType();
                    Object response = httpResponseContainer.getResponse();
                    if (!(response instanceof ByteReadChannel)) {
                        return Unit.INSTANCE;
                    }
                    HttpResponse response2 = ((HttpClientCall) pipelineContext.getContext()).getResponse();
                    KClass<?> type = expectedType.getType();
                    if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Unit.class))) {
                        ByteReadChannelKt.cancel((ByteReadChannel) response);
                        this.L$0 = pipelineContext;
                        this.L$1 = expectedType;
                        this.label = 1;
                        objProceedWith4 = pipelineContext.proceedWith(new HttpResponseContainer(expectedType, Unit.INSTANCE), this);
                        if (objProceedWith4 != coroutine_suspended) {
                            typeInfo2 = expectedType;
                            objBoxLong = (HttpResponseContainer) objProceedWith4;
                            expectedType = typeInfo2;
                            if (objBoxLong != null) {
                                DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                            }
                            return Unit.INSTANCE;
                        }
                    } else if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                        this.L$0 = pipelineContext;
                        this.L$1 = expectedType;
                        this.L$2 = pipelineContext;
                        this.L$3 = expectedType;
                        this.label = 2;
                        remaining2 = ByteReadChannelOperationsKt.readRemaining((ByteReadChannel) response, this);
                        if (remaining2 != coroutine_suspended) {
                            pipelineContext2 = pipelineContext;
                            pipelineContext5 = pipelineContext2;
                            typeInfo4 = expectedType;
                            this.L$0 = pipelineContext2;
                            this.L$1 = expectedType;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 3;
                            objProceedWith5 = pipelineContext5.proceedWith(new HttpResponseContainer(typeInfo4, Boxing.boxInt(Integer.parseInt(DeprecationKt.readText((Source) remaining2)))), this);
                            if (objProceedWith5 != coroutine_suspended) {
                                typeInfo5 = expectedType;
                                objBoxLong = (HttpResponseContainer) objProceedWith5;
                                expectedType = typeInfo5;
                                pipelineContext = pipelineContext2;
                                if (objBoxLong != null) {
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    } else if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Source.class)) || Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Source.class))) {
                        this.L$0 = pipelineContext;
                        this.L$1 = expectedType;
                        this.L$2 = pipelineContext;
                        this.L$3 = expectedType;
                        this.label = 4;
                        remaining = ByteReadChannelOperationsKt.readRemaining((ByteReadChannel) response, this);
                        if (remaining != coroutine_suspended) {
                            pipelineContext2 = pipelineContext;
                            pipelineContext3 = pipelineContext2;
                            typeInfo = expectedType;
                            this.L$0 = pipelineContext2;
                            this.L$1 = expectedType;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 5;
                            objProceedWith6 = pipelineContext3.proceedWith(new HttpResponseContainer(typeInfo, remaining), this);
                            if (objProceedWith6 != coroutine_suspended) {
                                typeInfo5 = expectedType;
                                objBoxLong = (HttpResponseContainer) objProceedWith6;
                                expectedType = typeInfo5;
                                pipelineContext = pipelineContext2;
                                if (objBoxLong != null) {
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    } else if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(byte[].class))) {
                        this.L$0 = pipelineContext;
                        this.L$1 = expectedType;
                        this.label = 6;
                        byteArray = ByteReadChannelOperationsKt.toByteArray((ByteReadChannel) response, this);
                        if (byteArray != coroutine_suspended) {
                            pipelineContext4 = pipelineContext;
                            typeInfo3 = expectedType;
                            UtilsKt.checkContentLength(HttpMessagePropertiesKt.contentLength(((HttpClientCall) pipelineContext4.getContext()).getResponse()), r3.length, ((HttpClientCall) pipelineContext4.getContext()).getRequest().getMethod());
                            this.L$0 = pipelineContext4;
                            this.L$1 = typeInfo3;
                            this.label = 7;
                            objProceedWith7 = pipelineContext4.proceedWith(new HttpResponseContainer(typeInfo3, (byte[]) byteArray), this);
                            if (objProceedWith7 != coroutine_suspended) {
                                typeInfo2 = typeInfo3;
                                pipelineContext = pipelineContext4;
                                objBoxLong = (HttpResponseContainer) objProceedWith7;
                                expectedType = typeInfo2;
                                if (objBoxLong != null) {
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    } else if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(ByteReadChannel.class))) {
                        final CompletableJob completableJobJob = JobKt.Job((Job) response2.getCoroutineContext().get(Job.INSTANCE));
                        WriterJob writerJobWriter$default = ByteWriteChannelOperationsKt.writer$default((CoroutineScope) pipelineContext, this.$this_defaultTransformers.getCoroutineContext(), false, (Function2) new DefaultTransformKt$defaultTransformers$2$result$channel$1(response, response2, null), 2, (Object) null);
                        ByteWriteChannelOperationsKt.invokeOnCompletion(writerJobWriter$default, (Function1<? super Throwable, Unit>) new Function1() { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return DefaultTransformKt.AnonymousClass2.invokeSuspend$lambda$1$lambda$0(completableJobJob, (Throwable) obj2);
                            }
                        });
                        this.L$0 = pipelineContext;
                        this.L$1 = expectedType;
                        this.label = 8;
                        objProceedWith3 = pipelineContext.proceedWith(new HttpResponseContainer(expectedType, writerJobWriter$default.getChannel()), this);
                        if (objProceedWith3 != coroutine_suspended) {
                            typeInfo2 = expectedType;
                            objBoxLong = (HttpResponseContainer) objProceedWith3;
                            expectedType = typeInfo2;
                            if (objBoxLong != null) {
                            }
                            return Unit.INSTANCE;
                        }
                    } else {
                        if (!Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(HttpStatusCode.class))) {
                            if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(MultiPartData.class))) {
                                String str = ((HttpClientCall) pipelineContext.getContext()).getResponse().getHeaders().get(HttpHeaders.INSTANCE.getContentType());
                                if (str == null) {
                                    throw new IllegalStateException("No content type provided for multipart".toString());
                                }
                                ContentType contentType = ContentType.INSTANCE.parse(str);
                                if (!contentType.match(ContentType.MultiPart.INSTANCE.getFormData())) {
                                    throw new IllegalStateException(("Expected multipart/form-data, got " + contentType).toString());
                                }
                                String str2 = ((HttpClientCall) pipelineContext.getContext()).getResponse().getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
                                objBoxLong = str2 != null ? Boxing.boxLong(Long.parseLong(str2)) : null;
                                this.L$0 = pipelineContext;
                                this.L$1 = expectedType;
                                this.label = 10;
                                objProceedWith = pipelineContext.proceedWith(new HttpResponseContainer(expectedType, new CIOMultipartDataBase(pipelineContext.getCoroutineContext(), (ByteReadChannel) response, str, objBoxLong, 0L, 16, null)), this);
                                if (objProceedWith != coroutine_suspended) {
                                    typeInfo2 = expectedType;
                                    objBoxLong = (HttpResponseContainer) objProceedWith;
                                    expectedType = typeInfo2;
                                }
                            }
                            if (objBoxLong != null) {
                            }
                            return Unit.INSTANCE;
                        }
                        ByteReadChannelKt.cancel((ByteReadChannel) response);
                        this.L$0 = pipelineContext;
                        this.L$1 = expectedType;
                        this.label = 9;
                        objProceedWith2 = pipelineContext.proceedWith(new HttpResponseContainer(expectedType, response2.getStatus()), this);
                        if (objProceedWith2 != coroutine_suspended) {
                            typeInfo2 = expectedType;
                            objBoxLong = (HttpResponseContainer) objProceedWith2;
                            expectedType = typeInfo2;
                            if (objBoxLong != null) {
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    typeInfo2 = (TypeInfo) this.L$1;
                    pipelineContext = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objProceedWith4 = obj;
                    objBoxLong = (HttpResponseContainer) objProceedWith4;
                    expectedType = typeInfo2;
                    if (objBoxLong != null) {
                    }
                    return Unit.INSTANCE;
                case 2:
                    typeInfo4 = (TypeInfo) this.L$3;
                    PipelineContext pipelineContext6 = (PipelineContext) this.L$2;
                    expectedType = (TypeInfo) this.L$1;
                    pipelineContext2 = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    pipelineContext5 = pipelineContext6;
                    remaining2 = obj;
                    this.L$0 = pipelineContext2;
                    this.L$1 = expectedType;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 3;
                    objProceedWith5 = pipelineContext5.proceedWith(new HttpResponseContainer(typeInfo4, Boxing.boxInt(Integer.parseInt(DeprecationKt.readText((Source) remaining2)))), this);
                    if (objProceedWith5 != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 3:
                    typeInfo5 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext7 = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    pipelineContext2 = pipelineContext7;
                    objProceedWith5 = obj;
                    objBoxLong = (HttpResponseContainer) objProceedWith5;
                    expectedType = typeInfo5;
                    pipelineContext = pipelineContext2;
                    if (objBoxLong != null) {
                    }
                    return Unit.INSTANCE;
                case 4:
                    typeInfo = (TypeInfo) this.L$3;
                    PipelineContext pipelineContext8 = (PipelineContext) this.L$2;
                    expectedType = (TypeInfo) this.L$1;
                    pipelineContext2 = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    pipelineContext3 = pipelineContext8;
                    remaining = obj;
                    this.L$0 = pipelineContext2;
                    this.L$1 = expectedType;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 5;
                    objProceedWith6 = pipelineContext3.proceedWith(new HttpResponseContainer(typeInfo, remaining), this);
                    if (objProceedWith6 != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 5:
                    typeInfo5 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext9 = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    pipelineContext2 = pipelineContext9;
                    objProceedWith6 = obj;
                    objBoxLong = (HttpResponseContainer) objProceedWith6;
                    expectedType = typeInfo5;
                    pipelineContext = pipelineContext2;
                    if (objBoxLong != null) {
                    }
                    return Unit.INSTANCE;
                case 6:
                    typeInfo3 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext10 = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    pipelineContext4 = pipelineContext10;
                    byteArray = obj;
                    UtilsKt.checkContentLength(HttpMessagePropertiesKt.contentLength(((HttpClientCall) pipelineContext4.getContext()).getResponse()), r3.length, ((HttpClientCall) pipelineContext4.getContext()).getRequest().getMethod());
                    this.L$0 = pipelineContext4;
                    this.L$1 = typeInfo3;
                    this.label = 7;
                    objProceedWith7 = pipelineContext4.proceedWith(new HttpResponseContainer(typeInfo3, (byte[]) byteArray), this);
                    if (objProceedWith7 != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 7:
                    typeInfo2 = (TypeInfo) this.L$1;
                    pipelineContext = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objProceedWith7 = obj;
                    objBoxLong = (HttpResponseContainer) objProceedWith7;
                    expectedType = typeInfo2;
                    if (objBoxLong != null) {
                    }
                    return Unit.INSTANCE;
                case 8:
                    typeInfo2 = (TypeInfo) this.L$1;
                    pipelineContext = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objProceedWith3 = obj;
                    objBoxLong = (HttpResponseContainer) objProceedWith3;
                    expectedType = typeInfo2;
                    if (objBoxLong != null) {
                    }
                    return Unit.INSTANCE;
                case 9:
                    typeInfo2 = (TypeInfo) this.L$1;
                    pipelineContext = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objProceedWith2 = obj;
                    objBoxLong = (HttpResponseContainer) objProceedWith2;
                    expectedType = typeInfo2;
                    if (objBoxLong != null) {
                    }
                    return Unit.INSTANCE;
                case 10:
                    typeInfo2 = (TypeInfo) this.L$1;
                    pipelineContext = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objProceedWith = obj;
                    objBoxLong = (HttpResponseContainer) objProceedWith;
                    expectedType = typeInfo2;
                    if (objBoxLong != null) {
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$lambda$0(CompletableJob completableJob, Throwable th) {
            completableJob.complete();
            return Unit.INSTANCE;
        }
    }
}
