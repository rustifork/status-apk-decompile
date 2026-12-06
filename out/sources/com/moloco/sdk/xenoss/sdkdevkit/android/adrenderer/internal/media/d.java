package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.error.b;
import com.moloco.sdk.internal.services.u;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpRequestRetryConfig;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.plugins.HttpRetryDelayContext;
import io.ktor.client.plugins.HttpRetryModifyRequestContext;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.util.cio.FileChannelsKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: loaded from: classes14.dex */
public final class d implements n {
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f9211a;
    public final com.moloco.sdk.internal.error.b b;
    public final HttpClient c;
    public final String d;

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.LegacyMediaDownloader$downloadMedia$2", f = "LegacyMediaDownloader.kt", i = {0, 1, 2, 2, 3, 3}, l = {42, 52, 63, 63}, m = "invokeSuspend", n = {"httpRequestComplete", "httpRequestComplete", "response", "httpRequestComplete", "response", "httpRequestComplete"}, s = {"I$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super i.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9212a;
        public Object b;
        public int c;
        public final /* synthetic */ String e;
        public final /* synthetic */ File f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, File file, Continuation<? super a> continuation) {
            super(2, continuation);
            this.e = str;
            this.f = file;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super i.a> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new a(this.e, this.f, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:53:0x015a  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0171  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x01f1  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x01fb  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x021e  */
        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r2v14 */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v25 */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v30 */
        /* JADX WARN: Type inference failed for: r2v38 */
        /* JADX WARN: Type inference failed for: r2v39 */
        /* JADX WARN: Type inference failed for: r2v7 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objA;
            int i;
            Object objA2;
            HttpResponse httpResponse;
            int value;
            int value2;
            Object objBodyAsChannel;
            HttpResponse httpResponse2;
            int i2;
            Object objCopyAndClose;
            HttpResponse httpResponse3;
            ?? r2 = "Fetching asset from network: ";
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.c;
            try {
                try {
                    try {
                        if (i3 == 0) {
                            ResultKt.throwOnFailure(obj);
                            try {
                                MolocoLogger.info$default(MolocoLogger.INSTANCE, d.this.d, "Fetching asset from network: " + this.e, null, false, 12, null);
                                u uVar = d.this.f9211a;
                                this.f9212a = 0;
                                this.c = 1;
                                objA = uVar.a(5000L, this);
                                if (objA != coroutine_suspended) {
                                    i = 0;
                                }
                                return coroutine_suspended;
                            } catch (TimeoutCancellationException unused) {
                                r2 = 0;
                                b.a.a(d.this.b, d.this.a(r2 != 0), null, 2, null);
                                if (r2 != 0) {
                                }
                                throw new p();
                            }
                        }
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    if (i3 != 4) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    int i4 = this.f9212a;
                                    httpResponse3 = (HttpResponse) this.b;
                                    ResultKt.throwOnFailure(obj);
                                    objCopyAndClose = obj;
                                    r2 = i4;
                                    MolocoLogger.info$default(MolocoLogger.INSTANCE, d.this.d, "Downloaded full response: " + HttpMessagePropertiesKt.contentLength(httpResponse3) + " and saved to disk: " + ((Number) objCopyAndClose).longValue() + " bytes, file size: " + this.f.length(), null, false, 12, null);
                                    return new i.a.b(this.f);
                                }
                                int i5 = this.f9212a;
                                HttpResponse httpResponse4 = (HttpResponse) this.b;
                                ResultKt.throwOnFailure(obj);
                                httpResponse2 = httpResponse4;
                                objBodyAsChannel = obj;
                                i2 = i5;
                                ByteWriteChannel byteWriteChannelWriteChannel$default = FileChannelsKt.writeChannel$default(this.f, null, 1, null);
                                this.b = httpResponse2;
                                this.f9212a = i2;
                                this.c = 4;
                                objCopyAndClose = ByteReadChannelOperationsKt.copyAndClose((ByteReadChannel) objBodyAsChannel, byteWriteChannelWriteChannel$default, this);
                                if (objCopyAndClose != coroutine_suspended) {
                                    httpResponse3 = httpResponse2;
                                    r2 = i2;
                                    MolocoLogger.info$default(MolocoLogger.INSTANCE, d.this.d, "Downloaded full response: " + HttpMessagePropertiesKt.contentLength(httpResponse3) + " and saved to disk: " + ((Number) objCopyAndClose).longValue() + " bytes, file size: " + this.f.length(), null, false, 12, null);
                                    return new i.a.b(this.f);
                                }
                                return coroutine_suspended;
                            }
                            int i6 = this.f9212a;
                            ResultKt.throwOnFailure(obj);
                            objA2 = obj;
                            httpResponse = (HttpResponse) objA2;
                            try {
                                value = httpResponse.getStatus().getValue();
                                if (400 > value && value < 500) {
                                    MolocoLogger.error$default(MolocoLogger.INSTANCE, d.this.d, "Failed to fetch media from url: " + this.e + ", status: " + httpResponse.getStatus(), null, false, 12, null);
                                    return i.a.AbstractC1558a.e.c;
                                }
                                value2 = httpResponse.getStatus().getValue();
                                if (500 > value2 && value2 < 600) {
                                    MolocoLogger.error$default(MolocoLogger.INSTANCE, d.this.d, "Failed to fetch media from url: " + this.e + ", status: " + httpResponse.getStatus(), null, false, 12, null);
                                    return i.a.AbstractC1558a.h.c;
                                }
                                this.b = httpResponse;
                                this.f9212a = 1;
                                this.c = 3;
                                objBodyAsChannel = HttpResponseKt.bodyAsChannel(httpResponse, this);
                                if (objBodyAsChannel != coroutine_suspended) {
                                    httpResponse2 = httpResponse;
                                    i2 = 1;
                                    ByteWriteChannel byteWriteChannelWriteChannel$default2 = FileChannelsKt.writeChannel$default(this.f, null, 1, null);
                                    this.b = httpResponse2;
                                    this.f9212a = i2;
                                    this.c = 4;
                                    objCopyAndClose = ByteReadChannelOperationsKt.copyAndClose((ByteReadChannel) objBodyAsChannel, byteWriteChannelWriteChannel$default2, this);
                                    if (objCopyAndClose != coroutine_suspended) {
                                    }
                                }
                                return coroutine_suspended;
                            } catch (TimeoutCancellationException unused2) {
                                r2 = 1;
                                b.a.a(d.this.b, d.this.a(r2 != 0), null, 2, null);
                                if (r2 != 0) {
                                }
                                throw new p();
                            }
                        }
                        int i7 = this.f9212a;
                        ResultKt.throwOnFailure(obj);
                        i = i7;
                        objA = obj;
                        if (!((Boolean) objA).booleanValue()) {
                            return i.a.AbstractC1558a.n.c;
                        }
                        if (this.f.exists()) {
                            MolocoLogger.info$default(MolocoLogger.INSTANCE, d.this.d, "Deleting existing file and re-downloading it", null, false, 12, null);
                            this.f.delete();
                        }
                        d dVar = d.this;
                        String str = this.e;
                        this.f9212a = i;
                        this.c = 2;
                        objA2 = dVar.a(str, this);
                        if (objA2 != coroutine_suspended) {
                            httpResponse = (HttpResponse) objA2;
                            value = httpResponse.getStatus().getValue();
                            if (400 > value) {
                            }
                            value2 = httpResponse.getStatus().getValue();
                            if (500 > value2) {
                            }
                            this.b = httpResponse;
                            this.f9212a = 1;
                            this.c = 3;
                            objBodyAsChannel = HttpResponseKt.bodyAsChannel(httpResponse, this);
                            if (objBodyAsChannel != coroutine_suspended) {
                            }
                        }
                        return coroutine_suspended;
                    } catch (TimeoutCancellationException unused3) {
                        r2 = i;
                        b.a.a(d.this.b, d.this.a(r2 != 0), null, 2, null);
                        if (r2 != 0) {
                            MolocoLogger.error$default(MolocoLogger.INSTANCE, d.this.d, "Timeout occurred after request had completed: " + this.e, null, false, 12, null);
                        } else {
                            MolocoLogger.error$default(MolocoLogger.INSTANCE, d.this.d, "Timeout occurred when still waiting for request to complete: " + this.e, null, false, 12, null);
                        }
                        throw new p();
                    }
                } catch (TimeoutCancellationException unused4) {
                }
            } catch (Exception e) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, d.this.d, "Failed to fetch media from url: " + this.e, e, false, 8, null);
                return o.a(e);
            }
        }
    }

    public d(u connectivityService, com.moloco.sdk.internal.error.b errorReportingService, HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(connectivityService, "connectivityService");
        Intrinsics.checkNotNullParameter(errorReportingService, "errorReportingService");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.f9211a = connectivityService;
        this.b = errorReportingService;
        this.c = httpClient;
        this.d = "LegacyMediaDownloader";
    }

    public static final long a(HttpRetryDelayContext delayMillis, int i) {
        Intrinsics.checkNotNullParameter(delayMillis, "$this$delayMillis");
        return 100L;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.n
    public Object a(String str, File file, Continuation<? super i.a> continuation) {
        return BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getIo(), new a(str, file, null), continuation);
    }

    public final Object a(String str, Continuation<? super HttpResponse> continuation) {
        HttpClient httpClient = this.c;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url(httpRequestBuilder, str);
        HttpRequestRetryKt.retry(httpRequestBuilder, new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d.a(this.f$0, (HttpRequestRetryConfig) obj);
            }
        });
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, httpClient).execute(continuation);
    }

    public static final Unit a(final d dVar, HttpRequestRetryConfig retry) {
        Intrinsics.checkNotNullParameter(retry, "$this$retry");
        retry.setMaxRetries(10);
        HttpRequestRetryConfig.delayMillis$default(retry, false, new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Long.valueOf(d.a((HttpRetryDelayContext) obj, ((Integer) obj2).intValue()));
            }
        }, 1, null);
        retry.retryOnException(10, true);
        retry.retryOnServerErrors(10);
        retry.modifyRequest(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return d.a(this.f$0, (HttpRetryModifyRequestContext) obj, (HttpRequestBuilder) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit a(d dVar, HttpRetryModifyRequestContext modifyRequest, HttpRequestBuilder it) {
        Intrinsics.checkNotNullParameter(modifyRequest, "$this$modifyRequest");
        Intrinsics.checkNotNullParameter(it, "it");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, dVar.d, "Retry attempt #" + modifyRequest.getRetryCount() + " for " + modifyRequest.getRequest().getUrl(), null, false, 12, null);
        return Unit.INSTANCE;
    }

    public final String a(boolean z) {
        if (z) {
            return e.f9213a;
        }
        return e.b;
    }
}
