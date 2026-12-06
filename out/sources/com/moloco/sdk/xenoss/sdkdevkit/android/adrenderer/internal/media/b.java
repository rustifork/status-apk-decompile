package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.appsflyer.AppsFlyerProperties;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.u;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c;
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
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.util.cio.FileChannelsKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.core.PacketKt;
import java.io.File;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.io.Source;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: loaded from: classes14.dex */
public final class b implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a {
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f9206a;
    public final u b;
    public final com.moloco.sdk.internal.error.b c;
    public final HttpClient d;
    public final String e;

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.ChunkedMediaDownloaderImpl", f = "ChunkedMediaDownloader.kt", i = {0, 0, 0, 1, 1, 1}, l = {294, 294}, m = "downloadFullFile", n = {"this", "dstFile", "response", "this", "dstFile", "response"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9207a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return b.this.a((File) null, (HttpResponse) null, this);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$b, reason: collision with other inner class name */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.ChunkedMediaDownloaderImpl$downloadMedia$2", f = "ChunkedMediaDownloader.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {95, 106, 138, 149}, m = "invokeSuspend", n = {"previousEtag", "maxRange", "remainingBytes", "previousBytes", "chunk", "previousEtag", "maxRange", "remainingBytes", "previousBytes", "chunk", "previousEtag", "maxRange", "hasMoreData", "remainingBytes", "previousBytes", "chunk", "previousEtag", "maxRange", "remainingBytes", "previousBytes", "chunk"}, s = {"L$0", "I$0", "I$1", "J$0", "I$2", "L$0", "I$0", "I$1", "J$0", "I$2", "L$0", "I$0", "I$1", "I$2", "J$0", "I$3", "L$0", "I$0", "I$1", "J$0", "I$2"})
    public static final class C1557b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super i.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9208a;
        public int b;
        public int c;
        public int d;
        public long e;
        public Object f;
        public int g;
        public final /* synthetic */ String i;
        public final /* synthetic */ File j;
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a k;
        public final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1557b(String str, File file, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar, String str2, Continuation<? super C1557b> continuation) {
            super(2, continuation);
            this.i = str;
            this.j = file;
            this.k = aVar;
            this.l = str2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super i.a> continuation) {
            return ((C1557b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new C1557b(this.i, this.j, this.k, this.l, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0167 A[Catch: Exception -> 0x042b, TryCatch #0 {Exception -> 0x042b, blocks: (B:9:0x002d, B:46:0x0167, B:49:0x0185, B:51:0x018d, B:53:0x0191, B:54:0x019b, B:56:0x019e, B:60:0x01ea, B:63:0x01fb, B:65:0x025a, B:67:0x02b5, B:69:0x02bc, B:75:0x0303, B:79:0x033e, B:83:0x035f, B:85:0x0363, B:88:0x0381, B:89:0x0397, B:74:0x02e5, B:91:0x03b7, B:92:0x03bc, B:93:0x03bd, B:99:0x0420, B:14:0x0050, B:17:0x006f, B:20:0x0085, B:24:0x0093, B:25:0x00b5, B:27:0x00bf, B:29:0x00d3, B:31:0x00db, B:37:0x0100, B:39:0x0104, B:40:0x010d, B:42:0x0138, B:44:0x0156, B:35:0x00e3), top: B:106:0x0017, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x018d A[Catch: Exception -> 0x042b, TryCatch #0 {Exception -> 0x042b, blocks: (B:9:0x002d, B:46:0x0167, B:49:0x0185, B:51:0x018d, B:53:0x0191, B:54:0x019b, B:56:0x019e, B:60:0x01ea, B:63:0x01fb, B:65:0x025a, B:67:0x02b5, B:69:0x02bc, B:75:0x0303, B:79:0x033e, B:83:0x035f, B:85:0x0363, B:88:0x0381, B:89:0x0397, B:74:0x02e5, B:91:0x03b7, B:92:0x03bc, B:93:0x03bd, B:99:0x0420, B:14:0x0050, B:17:0x006f, B:20:0x0085, B:24:0x0093, B:25:0x00b5, B:27:0x00bf, B:29:0x00d3, B:31:0x00db, B:37:0x0100, B:39:0x0104, B:40:0x010d, B:42:0x0138, B:44:0x0156, B:35:0x00e3), top: B:106:0x0017, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:56:0x019e A[Catch: Exception -> 0x042b, TryCatch #0 {Exception -> 0x042b, blocks: (B:9:0x002d, B:46:0x0167, B:49:0x0185, B:51:0x018d, B:53:0x0191, B:54:0x019b, B:56:0x019e, B:60:0x01ea, B:63:0x01fb, B:65:0x025a, B:67:0x02b5, B:69:0x02bc, B:75:0x0303, B:79:0x033e, B:83:0x035f, B:85:0x0363, B:88:0x0381, B:89:0x0397, B:74:0x02e5, B:91:0x03b7, B:92:0x03bc, B:93:0x03bd, B:99:0x0420, B:14:0x0050, B:17:0x006f, B:20:0x0085, B:24:0x0093, B:25:0x00b5, B:27:0x00bf, B:29:0x00d3, B:31:0x00db, B:37:0x0100, B:39:0x0104, B:40:0x010d, B:42:0x0138, B:44:0x0156, B:35:0x00e3), top: B:106:0x0017, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x01fa A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x01fb A[Catch: Exception -> 0x042b, TryCatch #0 {Exception -> 0x042b, blocks: (B:9:0x002d, B:46:0x0167, B:49:0x0185, B:51:0x018d, B:53:0x0191, B:54:0x019b, B:56:0x019e, B:60:0x01ea, B:63:0x01fb, B:65:0x025a, B:67:0x02b5, B:69:0x02bc, B:75:0x0303, B:79:0x033e, B:83:0x035f, B:85:0x0363, B:88:0x0381, B:89:0x0397, B:74:0x02e5, B:91:0x03b7, B:92:0x03bc, B:93:0x03bd, B:99:0x0420, B:14:0x0050, B:17:0x006f, B:20:0x0085, B:24:0x0093, B:25:0x00b5, B:27:0x00bf, B:29:0x00d3, B:31:0x00db, B:37:0x0100, B:39:0x0104, B:40:0x010d, B:42:0x0138, B:44:0x0156, B:35:0x00e3), top: B:106:0x0017, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0363 A[Catch: Exception -> 0x042b, TryCatch #0 {Exception -> 0x042b, blocks: (B:9:0x002d, B:46:0x0167, B:49:0x0185, B:51:0x018d, B:53:0x0191, B:54:0x019b, B:56:0x019e, B:60:0x01ea, B:63:0x01fb, B:65:0x025a, B:67:0x02b5, B:69:0x02bc, B:75:0x0303, B:79:0x033e, B:83:0x035f, B:85:0x0363, B:88:0x0381, B:89:0x0397, B:74:0x02e5, B:91:0x03b7, B:92:0x03bc, B:93:0x03bd, B:99:0x0420, B:14:0x0050, B:17:0x006f, B:20:0x0085, B:24:0x0093, B:25:0x00b5, B:27:0x00bf, B:29:0x00d3, B:31:0x00db, B:37:0x0100, B:39:0x0104, B:40:0x010d, B:42:0x0138, B:44:0x0156, B:35:0x00e3), top: B:106:0x0017, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x037a  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0381 A[Catch: Exception -> 0x042b, TryCatch #0 {Exception -> 0x042b, blocks: (B:9:0x002d, B:46:0x0167, B:49:0x0185, B:51:0x018d, B:53:0x0191, B:54:0x019b, B:56:0x019e, B:60:0x01ea, B:63:0x01fb, B:65:0x025a, B:67:0x02b5, B:69:0x02bc, B:75:0x0303, B:79:0x033e, B:83:0x035f, B:85:0x0363, B:88:0x0381, B:89:0x0397, B:74:0x02e5, B:91:0x03b7, B:92:0x03bc, B:93:0x03bd, B:99:0x0420, B:14:0x0050, B:17:0x006f, B:20:0x0085, B:24:0x0093, B:25:0x00b5, B:27:0x00bf, B:29:0x00d3, B:31:0x00db, B:37:0x0100, B:39:0x0104, B:40:0x010d, B:42:0x0138, B:44:0x0156, B:35:0x00e3), top: B:106:0x0017, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0397 A[Catch: Exception -> 0x042b, TryCatch #0 {Exception -> 0x042b, blocks: (B:9:0x002d, B:46:0x0167, B:49:0x0185, B:51:0x018d, B:53:0x0191, B:54:0x019b, B:56:0x019e, B:60:0x01ea, B:63:0x01fb, B:65:0x025a, B:67:0x02b5, B:69:0x02bc, B:75:0x0303, B:79:0x033e, B:83:0x035f, B:85:0x0363, B:88:0x0381, B:89:0x0397, B:74:0x02e5, B:91:0x03b7, B:92:0x03bc, B:93:0x03bd, B:99:0x0420, B:14:0x0050, B:17:0x006f, B:20:0x0085, B:24:0x0093, B:25:0x00b5, B:27:0x00bf, B:29:0x00d3, B:31:0x00db, B:37:0x0100, B:39:0x0104, B:40:0x010d, B:42:0x0138, B:44:0x0156, B:35:0x00e3), top: B:106:0x0017, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:99:0x0420 A[Catch: Exception -> 0x042b, TRY_LEAVE, TryCatch #0 {Exception -> 0x042b, blocks: (B:9:0x002d, B:46:0x0167, B:49:0x0185, B:51:0x018d, B:53:0x0191, B:54:0x019b, B:56:0x019e, B:60:0x01ea, B:63:0x01fb, B:65:0x025a, B:67:0x02b5, B:69:0x02bc, B:75:0x0303, B:79:0x033e, B:83:0x035f, B:85:0x0363, B:88:0x0381, B:89:0x0397, B:74:0x02e5, B:91:0x03b7, B:92:0x03bc, B:93:0x03bd, B:99:0x0420, B:14:0x0050, B:17:0x006f, B:20:0x0085, B:24:0x0093, B:25:0x00b5, B:27:0x00bf, B:29:0x00d3, B:31:0x00db, B:37:0x0100, B:39:0x0104, B:40:0x010d, B:42:0x0138, B:44:0x0156, B:35:0x00e3), top: B:106:0x0017, inners: #1 }] */
        /* JADX WARN: Type inference failed for: r10v13 */
        /* JADX WARN: Type inference failed for: r10v14 */
        /* JADX WARN: Type inference failed for: r10v19 */
        /* JADX WARN: Type inference failed for: r10v2 */
        /* JADX WARN: Type inference failed for: r10v21 */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v5 */
        /* JADX WARN: Type inference failed for: r10v9 */
        /* JADX WARN: Type inference failed for: r14v0 */
        /* JADX WARN: Type inference failed for: r14v13 */
        /* JADX WARN: Type inference failed for: r14v14 */
        /* JADX WARN: Type inference failed for: r14v15 */
        /* JADX WARN: Type inference failed for: r14v16 */
        /* JADX WARN: Type inference failed for: r14v17 */
        /* JADX WARN: Type inference failed for: r14v18 */
        /* JADX WARN: Type inference failed for: r14v19 */
        /* JADX WARN: Type inference failed for: r14v20 */
        /* JADX WARN: Type inference failed for: r14v21 */
        /* JADX WARN: Type inference failed for: r14v3 */
        /* JADX WARN: Type inference failed for: r14v4 */
        /* JADX WARN: Type inference failed for: r14v7, types: [boolean] */
        /* JADX WARN: Type inference failed for: r18v11 */
        /* JADX WARN: Type inference failed for: r18v12 */
        /* JADX WARN: Type inference failed for: r18v13 */
        /* JADX WARN: Type inference failed for: r18v16 */
        /* JADX WARN: Type inference failed for: r18v17 */
        /* JADX WARN: Type inference failed for: r18v5 */
        /* JADX WARN: Type inference failed for: r18v6 */
        /* JADX WARN: Type inference failed for: r18v7 */
        /* JADX WARN: Type inference failed for: r18v8 */
        /* JADX WARN: Type inference failed for: r18v9 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x0414 -> B:97:0x0415). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String strD;
            long j;
            int i;
            ?? r10;
            int i2;
            int i3;
            String strE;
            List listSplit$default;
            String str;
            int i4;
            ?? r18;
            String str2;
            int i5;
            ?? r102;
            int i6;
            long j2;
            int i7;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar;
            int i8;
            long j3;
            int i9;
            int i10;
            Object objA;
            i.a aVarA;
            int i11;
            ?? r182;
            Object objA2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i12 = this.g;
            String str3 = DomExceptionUtils.SEPARATOR;
            int i13 = 2;
            ?? r14 = 0;
            ?? r142 = 0;
            ?? r143 = 0;
            int i14 = 1;
            try {
                if (i12 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, b.this.e, "Fetching asset from network: " + this.i, null, false, 12, null);
                    try {
                        strE = b.this.e(this.j);
                    } catch (NumberFormatException e) {
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, b.this.e, "Failed to read range file", e, false, 8, null);
                        b.this.h(this.j);
                    }
                    int i15 = (strE == null || (listSplit$default = StringsKt.split$default((CharSequence) strE, new String[]{DomExceptionUtils.SEPARATOR}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt.last(listSplit$default)) == null) ? Integer.MAX_VALUE : Integer.parseInt(str);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar2 = this.k;
                    if (aVar2 != null) {
                        aVar2.a(this.j, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d.a());
                    }
                    long length = this.j.length();
                    b bVar = b.this;
                    MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                    MolocoLogger.info$default(molocoLogger, bVar.e, "Previous tmpfile bytes: " + length, null, false, 12, null);
                    if (i15 == length) {
                        MolocoLogger.info$default(molocoLogger, b.this.e, "File already downloaded, skipping download", null, false, 12, null);
                        return b.this.a(this.j, this.k);
                    }
                    strD = b.this.d(this.j);
                    j = length;
                    i = -1;
                    r10 = 1;
                    i2 = i15;
                    i3 = 0;
                    if (r10 != 0) {
                    }
                } else if (i12 == 1) {
                    i3 = this.c;
                    j = this.e;
                    i = this.b;
                    i2 = this.f9208a;
                    strD = (String) this.f;
                    ResultKt.throwOnFailure(obj);
                    objA2 = obj;
                    str2 = DomExceptionUtils.SEPARATOR;
                    int i16 = i;
                    long j4 = j;
                    if (((Boolean) objA2).booleanValue()) {
                    }
                } else if (i12 == 2) {
                    int i17 = this.c;
                    j = this.e;
                    i = this.b;
                    i2 = this.f9208a;
                    strD = (String) this.f;
                    ResultKt.throwOnFailure(obj);
                    i10 = i17;
                    str2 = DomExceptionUtils.SEPARATOR;
                    objA = obj;
                    HttpResponse httpResponse = (HttpResponse) objA;
                    aVarA = b.this.a(this.j, httpResponse, this.k);
                    if (!(aVarA instanceof i.a.AbstractC1558a)) {
                    }
                } else if (i12 == 3) {
                    i7 = this.d;
                    j2 = this.e;
                    i6 = this.c;
                    int i18 = this.b;
                    int i19 = this.f9208a;
                    String str4 = (String) this.f;
                    ResultKt.throwOnFailure(obj);
                    r102 = i18;
                    i2 = i19;
                    strD = str4;
                    str2 = DomExceptionUtils.SEPARATOR;
                    r18 = 0;
                    i4 = 1;
                    i5 = 2;
                    aVar = this.k;
                    if (aVar == null) {
                    }
                    if (r102 == 0) {
                    }
                    i14 = i4;
                    r10 = r102;
                    r14 = ;
                    if (r10 != 0) {
                    }
                } else {
                    if (i12 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = this.c;
                    j = this.e;
                    i = this.b;
                    i2 = this.f9208a;
                    strD = (String) this.f;
                    ResultKt.throwOnFailure(obj);
                    str2 = DomExceptionUtils.SEPARATOR;
                    ?? r183 = 0;
                    i4 = 1;
                    int i20 = 2;
                    i13 = i20;
                    str3 = str2;
                    r102 = r183;
                    ?? r144 = r102 == true ? 1 : 0;
                    i14 = i4;
                    r10 = r102;
                    r14 = r144;
                    if (r10 != 0) {
                        u uVar = b.this.b;
                        this.f = strD;
                        this.f9208a = i2;
                        this.b = i;
                        this.e = j;
                        this.c = i3;
                        this.g = i14;
                        str2 = str3;
                        objA2 = uVar.a(5000L, this);
                        r143 = r14;
                        if (objA2 != coroutine_suspended) {
                            int i162 = i;
                            long j42 = j;
                            if (((Boolean) objA2).booleanValue()) {
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar3 = this.k;
                                if (aVar3 != null) {
                                    aVar3.a(new c.b(i.a.AbstractC1558a.n.c));
                                }
                                return i.a.AbstractC1558a.n.c;
                            }
                            i10 = i3 + 1;
                            MolocoLogger.info$default(MolocoLogger.INSTANCE, b.this.e, "Making request to fetch chunk: " + i10 + " for remainingBytes: " + i162, null, false, 12, null);
                            b bVar2 = b.this;
                            String str5 = this.i;
                            this.f = strD;
                            this.f9208a = i2;
                            this.b = i162;
                            this.e = j42;
                            this.c = i10;
                            this.g = i13;
                            objA = bVar2.a(str5, j42, i2, strD, this);
                            if (objA != coroutine_suspended) {
                                j = j42;
                                i = i162;
                                r142 = r143;
                                HttpResponse httpResponse2 = (HttpResponse) objA;
                                aVarA = b.this.a(this.j, httpResponse2, this.k);
                                if (!(aVarA instanceof i.a.AbstractC1558a)) {
                                    return aVarA;
                                }
                                b.this.a(this.j, httpResponse2);
                                MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                                String str6 = b.this.e;
                                StringBuilder sbAppend = new StringBuilder().append("ResponseCode: ").append(httpResponse2.getStatus().getValue()).append(", ");
                                HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
                                MolocoLogger.info$default(molocoLogger2, str6, sbAppend.append(httpHeaders.getContentLength()).append(": ").append(HttpMessagePropertiesKt.contentLength(httpResponse2)).toString(), null, false, 12, null);
                                String str7 = httpResponse2.getHeaders().get(httpHeaders.getContentRange());
                                if (str7 != null) {
                                    MolocoLogger.info$default(molocoLogger2, b.this.e, "Content range header is available, " + httpHeaders.getContentRange() + ": " + str7, null, false, 12, null);
                                    b.this.a(this.j, str7);
                                    String[] strArr = new String[i14];
                                    strArr[r142] = str2;
                                    int i21 = Integer.parseInt((String) CollectionsKt.last(StringsKt.split$default((CharSequence) str7, strArr, false, 0, 6, (Object) null)));
                                    Long lContentLength = HttpMessagePropertiesKt.contentLength(httpResponse2);
                                    long jLongValue = lContentLength != null ? lContentLength.longValue() : 0L;
                                    String[] strArr2 = new String[i14];
                                    strArr2[r142] = str2;
                                    String str8 = (String) CollectionsKt.first(StringsKt.split$default((CharSequence) str7, strArr2, false, 0, 6, (Object) null));
                                    i5 = 2;
                                    boolean zContains$default = StringsKt.contains$default(str8, "-", (boolean) r142, 2, (Object) null);
                                    if (zContains$default) {
                                        ?? r184 = r142;
                                        if (!zContains$default) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        String[] strArr3 = new String[1];
                                        strArr3[r184 == true ? 1 : 0] = "-";
                                        i11 = Integer.parseInt((String) CollectionsKt.last(StringsKt.split$default((CharSequence) str8, strArr3, false, 0, 6, (Object) null)));
                                        r182 = r184;
                                    } else {
                                        i11 = i21;
                                        r182 = r142;
                                    }
                                    i4 = 1;
                                    int i22 = (i21 - i11) - 1;
                                    MolocoLogger.info$default(molocoLogger2, b.this.e, "maxRange: " + i21 + ", Response contentLength: " + jLongValue, null, false, 12, null);
                                    int i23 = i22 > 0 ? 1 : r182 == true ? 1 : 0;
                                    j2 = j + jLongValue;
                                    b bVar3 = b.this;
                                    File file = this.j;
                                    this.f = strD;
                                    this.f9208a = i21;
                                    this.b = i23;
                                    this.c = i22;
                                    this.e = j2;
                                    this.d = i10;
                                    this.g = 3;
                                    if (bVar3.b(file, httpResponse2, this) != coroutine_suspended) {
                                        i2 = i21;
                                        i6 = i22;
                                        i7 = i10;
                                        r102 = i23;
                                        r18 = r182;
                                        aVar = this.k;
                                        if (aVar == null) {
                                            i8 = i7;
                                            j3 = j2;
                                            i9 = i6;
                                            aVar.a(this.j, new c.d(this.j.length(), i2));
                                        } else {
                                            i8 = i7;
                                            j3 = j2;
                                            i9 = i6;
                                        }
                                        if (r102 == 0) {
                                            MolocoLogger.info$default(MolocoLogger.INSTANCE, b.this.e, "Server has more data", null, false, 12, null);
                                            i3 = i8;
                                            i = i9;
                                            i13 = i5;
                                            str3 = str2;
                                            r144 = r18;
                                            j = j3;
                                        } else {
                                            MolocoLogger.info$default(MolocoLogger.INSTANCE, b.this.e, "Server does not have more data to send", null, false, 12, null);
                                            i3 = i8;
                                            i = i9;
                                            i13 = i5;
                                            str3 = str2;
                                            r144 = r18;
                                            j = j3;
                                        }
                                        i14 = i4;
                                        r10 = r102;
                                        r14 = r144;
                                        if (r10 != 0) {
                                            return b.this.a(this.j, this.k);
                                        }
                                    }
                                } else {
                                    r183 = r142;
                                    i4 = i14;
                                    i20 = 2;
                                    MolocoLogger.warn$default(molocoLogger2, b.this.e, httpHeaders.getContentRange() + " is not available", null, false, 12, null);
                                    b.this.c.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c.c, new com.moloco.sdk.internal.error.a(this.l));
                                    b bVar4 = b.this;
                                    File file2 = this.j;
                                    this.f = strD;
                                    this.f9208a = i2;
                                    this.b = i;
                                    this.e = j;
                                    this.c = i10;
                                    this.g = 4;
                                    if (bVar4.a(file2, httpResponse2, this) != coroutine_suspended) {
                                        i3 = i10;
                                        i13 = i20;
                                        str3 = str2;
                                        r102 = r183;
                                        ?? r1442 = r102 == true ? 1 : 0;
                                        i14 = i4;
                                        r10 = r102;
                                        r14 = r1442;
                                        if (r10 != 0) {
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    }
                }
            } catch (Exception e2) {
                i.a.AbstractC1558a abstractC1558aA = o.a(e2);
                MolocoLogger.error$default(MolocoLogger.INSTANCE, b.this.e, "Failed to fetch media from url: " + this.i + " due to error: " + abstractC1558aA, e2, false, 8, null);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar4 = this.k;
                if (aVar4 == null) {
                    return abstractC1558aA;
                }
                aVar4.a(new c.b(abstractC1558aA));
                return abstractC1558aA;
            }
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.ChunkedMediaDownloaderImpl", f = "ChunkedMediaDownloader.kt", i = {0, 0, 1, 1, 1}, l = {276, 278}, m = "writeChunkToFile", n = {"this", "dstFile", "this", "dstFile", AppsFlyerProperties.CHANNEL}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9209a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return b.this.b(null, null, this);
        }
    }

    public b(l mediaConfig, u connectivityService, com.moloco.sdk.internal.error.b errorReportingService, HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(mediaConfig, "mediaConfig");
        Intrinsics.checkNotNullParameter(connectivityService, "connectivityService");
        Intrinsics.checkNotNullParameter(errorReportingService, "errorReportingService");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.f9206a = mediaConfig;
        this.b = connectivityService;
        this.c = errorReportingService;
        this.d = httpClient;
        this.e = "ChunkedMediaDownloader";
    }

    public static final long a(HttpRetryDelayContext delayMillis, int i) {
        Intrinsics.checkNotNullParameter(delayMillis, "$this$delayMillis");
        return 100L;
    }

    public final String d(File file) {
        File fileC = c(file);
        if (fileC.exists()) {
            return FilesKt.readText$default(fileC, null, 1, null);
        }
        return null;
    }

    public final String e(File file) {
        File fileF = f(file);
        if (fileF.exists()) {
            return FilesKt.readText$default(fileF, null, 1, null);
        }
        return null;
    }

    public final File f(File file) {
        return new File(file.getParent(), file.getName() + ".range");
    }

    public final void g(File file) {
        c(file).delete();
    }

    public final void h(File file) {
        f(file).delete();
    }

    public final File c(File file) {
        return new File(file.getParent(), file.getName() + ".etag");
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a
    public boolean b(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return file.exists() && !f(file).exists();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
    
        if (r15 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007e -> B:26:0x0081). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(File file, HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        c cVar;
        b bVar;
        b bVar2;
        File file2;
        ByteReadChannel byteReadChannel;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.f = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object objBodyAsChannel = cVar.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.f;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objBodyAsChannel);
            cVar.f9209a = this;
            cVar.b = file;
            cVar.f = 1;
            objBodyAsChannel = HttpResponseKt.bodyAsChannel(httpResponse, cVar);
            if (objBodyAsChannel != coroutine_suspended) {
                bVar = this;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            file = (File) cVar.b;
            bVar = (b) cVar.f9209a;
            ResultKt.throwOnFailure(objBodyAsChannel);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byteReadChannel = (ByteReadChannel) cVar.c;
            file2 = (File) cVar.b;
            bVar2 = (b) cVar.f9209a;
            ResultKt.throwOnFailure(objBodyAsChannel);
            Source source = (Source) objBodyAsChannel;
            while (!PacketKt.isEmpty(source)) {
                FilesKt.appendBytes(file2, io.ktor.utils.io.core.StringsKt.readBytes(source));
                MolocoLogger.info$default(MolocoLogger.INSTANCE, bVar2.e, "dst file length: " + file2.length() + " bytes", null, false, 12, null);
            }
            if (byteReadChannel.isClosedForRead()) {
                long jE = ((long) bVar2.f9206a.e()) * 2;
                cVar.f9209a = bVar2;
                cVar.b = file2;
                cVar.c = byteReadChannel;
                cVar.f = 2;
                objBodyAsChannel = ByteReadChannelOperationsKt.readRemaining(byteReadChannel, jE, cVar);
            } else {
                return Unit.INSTANCE;
            }
        }
        bVar2 = bVar;
        file2 = file;
        byteReadChannel = (ByteReadChannel) objBodyAsChannel;
        if (byteReadChannel.isClosedForRead()) {
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a
    public boolean a(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return file.exists() && f(file).exists();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a
    public Object a(String str, File file, String str2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar, Continuation<? super i.a> continuation) {
        return BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getIo(), new C1557b(str, file, aVar, str2, null), continuation);
    }

    public final i.a a(File file, HttpResponse httpResponse, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar) {
        int value = httpResponse.getStatus().getValue();
        if (400 <= value && value < 500) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.e, "Failed to fetch media from url: " + HttpResponseKt.getRequest(httpResponse).getUrl() + ", status: " + httpResponse.getStatus(), null, false, 12, null);
            if (aVar != null) {
                aVar.a(new c.b(i.a.AbstractC1558a.e.c));
            }
            return i.a.AbstractC1558a.e.c;
        }
        if (500 <= value && value < 600) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, this.e, "Failed to fetch media from url: " + HttpResponseKt.getRequest(httpResponse).getUrl() + ", status: " + httpResponse.getStatus(), null, false, 12, null);
            if (aVar != null) {
                aVar.a(new c.b(i.a.AbstractC1558a.h.c));
            }
            return i.a.AbstractC1558a.h.c;
        }
        return new i.a.b(file);
    }

    public final i.a a(File file, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.a aVar) {
        g(file);
        h(file);
        if (aVar != null) {
            aVar.a(new c.a(file));
        }
        return new i.a.b(file);
    }

    public final Object a(String str, final long j, final int i, final String str2, Continuation<? super HttpResponse> continuation) {
        HttpClient httpClient = this.d;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url(httpRequestBuilder, str);
        HttpRequestRetryKt.retry(httpRequestBuilder, new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return b.a(this.f$0, (HttpRequestRetryConfig) obj);
            }
        });
        HttpRequestKt.headers(httpRequestBuilder, new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return b.a(j, this, i, str2, (HeadersBuilder) obj);
            }
        });
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        return new HttpStatement(httpRequestBuilder, httpClient).execute(continuation);
    }

    public static final Unit a(final b bVar, HttpRequestRetryConfig retry) {
        Intrinsics.checkNotNullParameter(retry, "$this$retry");
        retry.setMaxRetries(10);
        HttpRequestRetryConfig.delayMillis$default(retry, false, new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Long.valueOf(b.a((HttpRetryDelayContext) obj, ((Integer) obj2).intValue()));
            }
        }, 1, null);
        retry.retryOnException(10, true);
        retry.retryOnServerErrors(10);
        retry.modifyRequest(new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return b.a(this.f$0, (HttpRetryModifyRequestContext) obj, (HttpRequestBuilder) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit a(b bVar, HttpRetryModifyRequestContext modifyRequest, HttpRequestBuilder it) {
        Intrinsics.checkNotNullParameter(modifyRequest, "$this$modifyRequest");
        Intrinsics.checkNotNullParameter(it, "it");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, bVar.e, "Retry attempt #" + modifyRequest.getRetryCount() + " for " + modifyRequest.getRequest().getUrl(), null, false, 12, null);
        return Unit.INSTANCE;
    }

    public static final Unit a(long j, b bVar, int i, String str, HeadersBuilder headers) {
        Intrinsics.checkNotNullParameter(headers, "$this$headers");
        String str2 = "bytes=" + j + Soundex.SILENT_MARKER + Math.min(j + ((long) bVar.f9206a.e()), i);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        String str3 = bVar.e;
        StringBuilder sb = new StringBuilder("Adding ");
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        MolocoLogger.info$default(molocoLogger, str3, sb.append(httpHeaders.getRange()).append(" header: ").append(str2).toString(), null, false, 12, null);
        headers.append(httpHeaders.getRange(), str2);
        if (str != null) {
            MolocoLogger.info$default(molocoLogger, bVar.e, "Adding " + httpHeaders.getIfRange() + " header: " + str, null, false, 12, null);
            headers.append(httpHeaders.getIfRange(), str);
            MolocoLogger.info$default(molocoLogger, bVar.e, "Adding " + httpHeaders.getETag() + " header: " + str, null, false, 12, null);
            headers.append(httpHeaders.getETag(), str);
        }
        return Unit.INSTANCE;
    }

    public final void a(File file, String str) {
        FilesKt.writeText$default(f(file), str, null, 2, null);
    }

    public final void a(File file, HttpResponse httpResponse) {
        Headers headers = httpResponse.getHeaders();
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        String str = headers.get(httpHeaders.getETag());
        if (str != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, this.e, httpHeaders.getETag() + ": " + str, null, false, 12, null);
            FilesKt.writeText$default(c(file), str, null, 2, null);
        } else {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, this.e, "No " + httpHeaders.getETag() + " in header", null, false, 12, null);
            g(file);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(File file, HttpResponse httpResponse, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        b bVar;
        File file2;
        HttpResponse httpResponse2;
        b bVar2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.f = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objBodyAsChannel = aVar.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.f;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objBodyAsChannel);
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, this.e, "Range header not supported, downloading full file", null, false, 12, null);
            if (file.exists()) {
                MolocoLogger.info$default(molocoLogger, this.e, "Deleting existing file and fully re-downloading it", null, false, 12, null);
                file.delete();
            }
            aVar.f9207a = this;
            aVar.b = file;
            aVar.c = httpResponse;
            aVar.f = 1;
            objBodyAsChannel = HttpResponseKt.bodyAsChannel(httpResponse, aVar);
            if (objBodyAsChannel != coroutine_suspended) {
                bVar = this;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            httpResponse2 = (HttpResponse) aVar.c;
            file2 = (File) aVar.b;
            bVar2 = (b) aVar.f9207a;
            ResultKt.throwOnFailure(objBodyAsChannel);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, bVar2.e, "Downloaded full response: " + HttpMessagePropertiesKt.contentLength(httpResponse2) + " and saved to disk: " + ((Number) objBodyAsChannel).longValue() + " bytes, file size: " + file2.length(), null, false, 12, null);
            return Unit.INSTANCE;
        }
        httpResponse = (HttpResponse) aVar.c;
        file = (File) aVar.b;
        bVar = (b) aVar.f9207a;
        ResultKt.throwOnFailure(objBodyAsChannel);
        ByteWriteChannel byteWriteChannelWriteChannel$default = FileChannelsKt.writeChannel$default(file, null, 1, null);
        aVar.f9207a = bVar;
        aVar.b = file;
        aVar.c = httpResponse;
        aVar.f = 2;
        objBodyAsChannel = ByteReadChannelOperationsKt.copyAndClose((ByteReadChannel) objBodyAsChannel, byteWriteChannelWriteChannel$default, aVar);
        if (objBodyAsChannel != coroutine_suspended) {
            HttpResponse httpResponse3 = httpResponse;
            file2 = file;
            httpResponse2 = httpResponse3;
            bVar2 = bVar;
            MolocoLogger.info$default(MolocoLogger.INSTANCE, bVar2.e, "Downloaded full response: " + HttpMessagePropertiesKt.contentLength(httpResponse2) + " and saved to disk: " + ((Number) objBodyAsChannel).longValue() + " bytes, file size: " + file2.length(), null, false, 12, null);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
