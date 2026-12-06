package com.unity3d.ads.core.data.datasource;

import com.google.common.net.HttpHeaders;
import com.unity3d.ads.core.data.model.CacheError;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CacheSource;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.CreateFile;
import com.unity3d.ads.core.domain.GetFileExtensionFromUrl;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.HttpClientProvider;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.HttpResponseKt;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.TimeSource;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.BufferedSink;
import okio.Okio;
import okio.Sink;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: AndroidRemoteCacheDataSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0084\u0001\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00162H\u0010\u0018\u001aD\b\u0001\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010\u0019H\u0096@¢\u0006\u0002\u0010\"J\u0084\u0001\u0010#\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00162H\u0010\u0018\u001aD\b\u0001\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010\u0019H\u0082@¢\u0006\u0002\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidRemoteCacheDataSource;", "Lcom/unity3d/ads/core/data/datasource/CacheDataSource;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "createFile", "Lcom/unity3d/ads/core/domain/CreateFile;", "getFileExtensionFromUrl", "Lcom/unity3d/ads/core/domain/GetFileExtensionFromUrl;", "httpClientProvider", "Lcom/unity3d/ads/core/domain/HttpClientProvider;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;Lcom/unity3d/ads/core/domain/CreateFile;Lcom/unity3d/ads/core/domain/GetFileExtensionFromUrl;Lcom/unity3d/ads/core/domain/HttpClientProvider;Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "getFile", "Lcom/unity3d/ads/core/data/model/CacheResult;", "cachePath", "Ljava/io/File;", "fileName", "", "url", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", "intervalMs", "onProgress", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "bytesDownloaded", "totalBytes", "Lkotlin/coroutines/Continuation;", "", "", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFileInternal", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidRemoteCacheDataSource implements CacheDataSource {
    private final CreateFile createFile;
    private final GetFileExtensionFromUrl getFileExtensionFromUrl;
    private final HttpClientProvider httpClientProvider;
    private final CoroutineDispatcher ioDispatcher;
    private final SessionRepository sessionRepository;

    public AndroidRemoteCacheDataSource(CoroutineDispatcher ioDispatcher, CreateFile createFile, GetFileExtensionFromUrl getFileExtensionFromUrl, HttpClientProvider httpClientProvider, SessionRepository sessionRepository) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(createFile, "createFile");
        Intrinsics.checkNotNullParameter(getFileExtensionFromUrl, "getFileExtensionFromUrl");
        Intrinsics.checkNotNullParameter(httpClientProvider, "httpClientProvider");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        this.ioDispatcher = ioDispatcher;
        this.createFile = createFile;
        this.getFileExtensionFromUrl = getFileExtensionFromUrl;
        this.httpClientProvider = httpClientProvider;
        this.sessionRepository = sessionRepository;
    }

    @Override // com.unity3d.ads.core.data.datasource.CacheDataSource
    public Object getFile(File file, String str, String str2, Integer num, int i, Function3<? super Long, ? super Long, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super CacheResult> continuation) {
        return getFileInternal(file, str, str2, num, i, function3, continuation);
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$getFileInternal$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidRemoteCacheDataSource.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/unity3d/ads/core/data/model/CacheResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$getFileInternal$2", f = "AndroidRemoteCacheDataSource.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {78, 79, 132}, m = "invokeSuspend", n = {"$this$withContext", "file", "etagFile", "request", "fileSizeBefore", "$this$withContext", "file", "etagFile", "fileSizeBefore", "$this$withContext", "file", "etagFile", "response", "totalBytesRead", "nextProgressDeadline", "inputStream", "buffer", "bytesRead", "bufferedSink", "effectiveFileSizeBefore", "absoluteTotal"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$8", "L$9", "L$10", "L$13", "J$0", "J$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CacheResult>, Object> {
        final /* synthetic */ File $cachePath;
        final /* synthetic */ String $fileName;
        final /* synthetic */ int $intervalMs;
        final /* synthetic */ Function3<Long, Long, Continuation<? super Unit>, Object> $onProgress;
        final /* synthetic */ Integer $priority;
        final /* synthetic */ String $url;
        int I$0;
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        final /* synthetic */ AndroidRemoteCacheDataSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(String str, AndroidRemoteCacheDataSource androidRemoteCacheDataSource, File file, String str2, Integer num, int i, Function3<? super Long, ? super Long, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$url = str;
            this.this$0 = androidRemoteCacheDataSource;
            this.$cachePath = file;
            this.$fileName = str2;
            this.$priority = num;
            this.$intervalMs = i;
            this.$onProgress = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$url, this.this$0, this.$cachePath, this.$fileName, this.$priority, this.$intervalMs, this.$onProgress, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CacheResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:112:0x03bb, code lost:
        
            r12 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r22 + ((long) r2.element));
            r13 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r25);
            r47.L$0 = r8;
            r47.L$1 = r5;
            r47.L$2 = r4;
            r47.L$3 = r3;
            r47.L$4 = r2;
            r47.L$5 = r9;
            r47.L$6 = r7;
            r47.L$7 = r10;
            r47.L$8 = r14;
            r47.L$9 = r15;
            r47.L$10 = r11;
            r47.L$11 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:113:0x03e0, code lost:
        
            r29 = r2;
            r2 = r28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:114:0x03e4, code lost:
        
            r47.L$12 = r2;
            r47.L$13 = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:115:0x03e8, code lost:
        
            r28 = r3;
            r30 = r4;
            r3 = r22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:116:0x03ee, code lost:
        
            r47.J$0 = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:117:0x03f0, code lost:
        
            r22 = r3;
            r3 = r25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:118:0x03f4, code lost:
        
            r47.J$1 = r3;
            r0 = r21;
            r47.I$0 = r0;
            r21 = r0;
            r47.label = 3;
            r12 = r7.invoke(r12, r13, r47);
         */
        /* JADX WARN: Code restructure failed: missing block: B:119:0x0405, code lost:
        
            r13 = r27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:120:0x0407, code lost:
        
            if (r12 != r13) goto L122;
         */
        /* JADX WARN: Code restructure failed: missing block: B:122:0x040a, code lost:
        
            r3 = r28;
            r27 = r3;
            r18 = r15;
            r12 = r0;
            r4 = r30;
            r15 = r14;
            r14 = r2;
            r2 = r29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:142:0x0477, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:143:0x0478, code lost:
        
            r22 = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:144:0x047c, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:145:0x047d, code lost:
        
            r28 = r3;
            r30 = r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:151:0x04ba, code lost:
        
            r29 = r2;
            r30 = r4;
            r2 = r28;
            r28 = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:152:0x04c2, code lost:
        
            r0 = kotlin.Unit.INSTANCE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:154:0x04c6, code lost:
        
            kotlin.io.CloseableKt.closeFinally(r2, r24);
            r0 = kotlin.Unit.INSTANCE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:156:0x04cd, code lost:
        
            kotlin.io.CloseableKt.closeFinally(r6, r41);
            r0 = kotlin.Unit.INSTANCE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:158:0x04d4, code lost:
        
            kotlin.io.CloseableKt.closeFinally(r10, r42);
            r0 = kotlin.Result.m15024constructorimpl(kotlin.Unit.INSTANCE);
         */
        /* JADX WARN: Code restructure failed: missing block: B:159:0x04dd, code lost:
        
            r6 = r22;
            r3 = r28;
            r2 = r29;
            r4 = r30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:160:0x04e7, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:161:0x04e8, code lost:
        
            r10 = r22;
            r3 = r28;
            r6 = r29;
            r2 = r30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:162:0x04f2, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:163:0x04f3, code lost:
        
            r2 = r0;
            r4 = r10;
            r10 = r22;
            r3 = r28;
            r6 = r29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:164:0x04fc, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:165:0x04fd, code lost:
        
            r2 = r0;
            r12 = r6;
            r4 = r10;
            r10 = r22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:166:0x0503, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:203:0x0578, code lost:
        
            return new com.unity3d.ads.core.data.model.CacheResult.Failure(com.unity3d.ads.core.data.model.CacheError.NETWORK_ERROR, com.unity3d.ads.core.data.model.CacheSource.REMOTE, r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:205:0x057f, code lost:
        
            if (r3.getStatusCode() != 206) goto L209;
         */
        /* JADX WARN: Code restructure failed: missing block: B:216:0x05ae, code lost:
        
            r9 = new java.io.File(r47.$cachePath, r47.$fileName);
         */
        /* JADX WARN: Code restructure failed: missing block: B:217:0x05b7, code lost:
        
            r0 = kotlin.Result.INSTANCE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:218:0x05bd, code lost:
        
            if (r9.exists() != false) goto L219;
         */
        /* JADX WARN: Code restructure failed: missing block: B:223:0x05d1, code lost:
        
            throw new java.lang.IllegalStateException("Final file exists and could not be deleted before overwriting".toString());
         */
        /* JADX WARN: Code restructure failed: missing block: B:225:0x05d6, code lost:
        
            if (r5.renameTo(r9) != false) goto L226;
         */
        /* JADX WARN: Code restructure failed: missing block: B:227:0x05dc, code lost:
        
            if (r4.exists() != false) goto L228;
         */
        /* JADX WARN: Code restructure failed: missing block: B:232:0x05f0, code lost:
        
            throw new java.lang.IllegalStateException("Could not delete Etag file after successful download".toString());
         */
        /* JADX WARN: Code restructure failed: missing block: B:233:0x05f1, code lost:
        
            r0 = kotlin.Result.m15024constructorimpl(kotlin.Unit.INSTANCE);
         */
        /* JADX WARN: Code restructure failed: missing block: B:235:0x0603, code lost:
        
            throw new java.lang.IllegalStateException("Could not rename temporary file to final file".toString());
         */
        /* JADX WARN: Code restructure failed: missing block: B:236:0x0604, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:237:0x0605, code lost:
        
            r4 = kotlin.Result.INSTANCE;
            r0 = kotlin.Result.m15024constructorimpl(kotlin.ResultKt.createFailure(r0));
         */
        /* JADX WARN: Code restructure failed: missing block: B:238:0x060f, code lost:
        
            r0 = kotlin.Result.m15027exceptionOrNullimpl(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:239:0x0613, code lost:
        
            if (r0 != null) goto L240;
         */
        /* JADX WARN: Code restructure failed: missing block: B:241:0x061e, code lost:
        
            return new com.unity3d.ads.core.data.model.CacheResult.Failure(com.unity3d.ads.core.data.model.CacheError.FILE_STATE_WRONG, com.unity3d.ads.core.data.model.CacheSource.REMOTE, r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:242:0x061f, code lost:
        
            r7 = r47.$url;
            r8 = r47.$fileName;
            r0 = r47.this$0.getFileExtensionFromUrl.invoke(r47.$url);
         */
        /* JADX WARN: Code restructure failed: missing block: B:243:0x0631, code lost:
        
            if (r0 == null) goto L244;
         */
        /* JADX WARN: Code restructure failed: missing block: B:244:0x0633, code lost:
        
            r10 = r20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:245:0x0636, code lost:
        
            r10 = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:246:0x0637, code lost:
        
            r11 = r2.element;
            r13 = r3.getProtocol();
            r0 = r47.$priority;
         */
        /* JADX WARN: Code restructure failed: missing block: B:247:0x0640, code lost:
        
            if (r0 != null) goto L248;
         */
        /* JADX WARN: Code restructure failed: missing block: B:248:0x0642, code lost:
        
            r14 = r0.intValue();
         */
        /* JADX WARN: Code restructure failed: missing block: B:249:0x0648, code lost:
        
            r14 = Integer.MAX_VALUE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:251:0x0655, code lost:
        
            return new com.unity3d.ads.core.data.model.CacheResult.Success(new com.unity3d.ads.core.data.model.CachedFile(r7, r8, r9, r10, r11, r13, r14), com.unity3d.ads.core.data.model.CacheSource.REMOTE);
         */
        /* JADX WARN: Code restructure failed: missing block: B:253:0x0662, code lost:
        
            return new com.unity3d.ads.core.data.model.CacheResult.Failure(com.unity3d.ads.core.data.model.CacheError.NETWORK_ERROR, com.unity3d.ads.core.data.model.CacheSource.REMOTE, null, 4, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:308:?, code lost:
        
            return r13;
         */
        /* JADX WARN: Path cross not found for [B:73:0x02be, B:71:0x02b4], limit reached: 301 */
        /* JADX WARN: Removed duplicated region for block: B:202:0x056f  */
        /* JADX WARN: Removed duplicated region for block: B:204:0x0579  */
        /* JADX WARN: Removed duplicated region for block: B:277:0x039f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:303:0x04ba A[EDGE_INSN: B:303:0x04ba->B:151:0x04ba BREAK  A[LOOP:0: B:265:0x0394->B:148:0x049c], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:65:0x027a  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x029e  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x02c9  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x02cd  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x02ee  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x02f1  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x02f4  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0307  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x040a -> B:10:0x008c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws IOException {
            long j;
            int i;
            File fileInvoke;
            Object objInvoke;
            CoroutineScope coroutineScope;
            long j2;
            HttpRequest httpRequest;
            File file;
            Object objExecute;
            File file2;
            File file3;
            long j3;
            HttpResponse httpResponse;
            String strTrim;
            InputStream inputStream;
            long contentSize;
            Ref.IntRef intRef;
            Ref.LongRef longRef;
            File file4;
            String str;
            HttpResponse httpResponse2;
            InputStream inputStream2;
            Throwable th;
            InputStream inputStream3;
            byte[] bArr;
            Throwable th2;
            File file5;
            Closeable closeable;
            HttpResponse httpResponse3;
            Throwable th3;
            Closeable closeable2;
            Ref.IntRef intRef2;
            Closeable closeable3;
            BufferedSink bufferedSink;
            long j4;
            Object obj2;
            Closeable closeable4;
            Throwable th4;
            Throwable th5;
            Throwable th6;
            Function3<Long, Long, Continuation<? super Unit>, Object> function3;
            Ref.IntRef intRef3;
            Closeable closeable5;
            HttpResponse httpResponse4;
            int i2;
            Closeable closeable6;
            File file6;
            Ref.IntRef intRef4;
            long j5;
            String str2;
            Throwable thM15027exceptionOrNullimpl;
            Closeable closeable7;
            int i3;
            Ref.IntRef intRef5;
            File file7;
            Closeable closeable8;
            HttpResponse httpResponse5;
            long j6;
            BufferedSink bufferedSink2;
            Object obj3;
            HttpResponse httpResponse6;
            long j7;
            byte[] bArr2;
            File file8;
            InputStream inputStream4;
            Closeable closeable9;
            Ref.IntRef intRef6;
            Ref.IntRef intRef7;
            HttpResponse httpResponse7;
            File file9;
            File file10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = this.label;
            if (i4 == 0) {
                j = 0;
                i = 0;
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                String str3 = this.$url;
                if (str3 != null && str3.length() != 0) {
                    if (this.this$0.sessionRepository.getFeatureFlags().getEnsureCacheFolderExistences()) {
                        if (this.$cachePath.exists()) {
                            if (!this.$cachePath.isDirectory()) {
                                return new CacheResult.Failure(CacheError.FILE_IO_ERROR, CacheSource.REMOTE, null, 4, null);
                            }
                        } else if (!this.$cachePath.mkdirs() && !this.$cachePath.isDirectory()) {
                            return new CacheResult.Failure(CacheError.FILE_IO_ERROR, CacheSource.REMOTE, null, 4, null);
                        }
                    }
                    File fileInvoke2 = this.this$0.createFile.invoke(this.$cachePath, this.$fileName + ".part");
                    if (!fileInvoke2.exists()) {
                        fileInvoke2.createNewFile();
                    }
                    long length = fileInvoke2.length();
                    fileInvoke = this.this$0.createFile.invoke(this.$cachePath, this.$fileName + ".etag");
                    File file11 = fileInvoke.exists() ? fileInvoke : null;
                    String text$default = file11 != null ? FilesKt.readText$default(file11, null, 1, null) : null;
                    Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                    if (length > 0) {
                        mapCreateMapBuilder.put("Range", CollectionsKt.listOf("bytes=" + length + Soundex.SILENT_MARKER));
                    }
                    if (text$default != null) {
                        mapCreateMapBuilder.put(HttpHeaders.IF_RANGE, CollectionsKt.listOf("\"" + text$default + '\"'));
                    }
                    Map mapBuild = MapsKt.build(mapCreateMapBuilder);
                    Integer num = this.$priority;
                    HttpRequest httpRequest2 = new HttpRequest(this.$url, null, null, null, mapBuild, null, null, null, null, 0, 0, 0, 0, false, null, null, num != null ? num.intValue() : Integer.MAX_VALUE, 65518, null);
                    this.L$0 = coroutineScope2;
                    this.L$1 = fileInvoke2;
                    this.L$2 = fileInvoke;
                    this.L$3 = httpRequest2;
                    this.J$0 = length;
                    this.label = 1;
                    objInvoke = this.this$0.httpClientProvider.invoke(this);
                    if (objInvoke != coroutine_suspended) {
                        coroutineScope = coroutineScope2;
                        j2 = length;
                        httpRequest = httpRequest2;
                        file = fileInvoke2;
                    }
                    return coroutine_suspended;
                }
                return new CacheResult.Failure(CacheError.MALFORMED_URL, CacheSource.REMOTE, null, 4, null);
            }
            if (i4 == 1) {
                j = 0;
                i = 0;
                j2 = this.J$0;
                httpRequest = (HttpRequest) this.L$3;
                fileInvoke = (File) this.L$2;
                File file12 = (File) this.L$1;
                CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                file = file12;
                coroutineScope = coroutineScope3;
                objInvoke = obj;
            } else if (i4 == 2) {
                j = 0;
                i = 0;
                long j8 = this.J$0;
                File file13 = (File) this.L$2;
                file3 = (File) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                j3 = j8;
                file2 = file13;
                objExecute = obj;
                httpResponse = (HttpResponse) objExecute;
                if (HttpResponseKt.isSuccessful(httpResponse)) {
                    return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, new Exception("Request failed with status code " + httpResponse.getStatusCode()));
                }
                List<String> list = httpResponse.getHeaders().get("ETag");
                if (list != null && (str2 = (String) CollectionsKt.firstOrNull((List) list)) != null) {
                    char[] cArr = new char[1];
                    cArr[i] = '\"';
                    strTrim = StringsKt.trim(str2, cArr);
                    if (strTrim == null) {
                    }
                    if (strTrim.length() <= 0) {
                        strTrim = null;
                    }
                    if (strTrim != null) {
                        FilesKt.writeText$default(file2, strTrim, null, 2, null);
                        Unit unit = Unit.INSTANCE;
                    }
                    if (j3 > j && httpResponse.getStatusCode() == 200) {
                        file3.delete();
                        file3.createNewFile();
                        j3 = j;
                    }
                    Object body = httpResponse.getBody();
                    inputStream = !(body instanceof InputStream) ? (InputStream) body : null;
                    if (inputStream != null) {
                        return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, new Exception("Response body is not an InputStream"));
                    }
                    if (httpResponse.getStatusCode() == 206 && httpResponse.getContentSize() > j) {
                        contentSize = httpResponse.getContentSize() + j3;
                    } else {
                        contentSize = httpResponse.getContentSize();
                    }
                    intRef = new Ref.IntRef();
                    longRef = new Ref.LongRef();
                    long jM16506markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m16506markNowz9LOYto();
                    Duration.Companion companion = Duration.INSTANCE;
                    file4 = file2;
                    longRef.element = TimeSource.Monotonic.ValueTimeMark.m16520plusLRDsOJo(jM16506markNowz9LOYto, DurationKt.toDuration(this.$intervalMs, DurationUnit.MILLISECONDS));
                    Function3<Long, Long, Continuation<? super Unit>, Object> function32 = this.$onProgress;
                    int i5 = this.$intervalMs;
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        inputStream2 = inputStream;
                        try {
                            inputStream3 = inputStream2;
                            bArr = new byte[8192];
                            Ref.IntRef intRef8 = new Ref.IntRef();
                            Sink sinkAppendingSink = Okio.appendingSink(file3);
                            try {
                                BufferedSink bufferedSinkBuffer = Okio.buffer(sinkAppendingSink);
                                try {
                                    long j9 = contentSize;
                                    bufferedSink = bufferedSinkBuffer;
                                    j4 = j9;
                                    obj2 = coroutine_suspended;
                                    str = "";
                                    closeable4 = bufferedSinkBuffer;
                                    th4 = null;
                                    th5 = null;
                                    th6 = null;
                                    function3 = function32;
                                    intRef3 = intRef;
                                    closeable5 = sinkAppendingSink;
                                    httpResponse4 = httpResponse;
                                    i2 = i5;
                                    long j10 = j3;
                                    closeable6 = inputStream2;
                                    file6 = file4;
                                    intRef4 = intRef8;
                                    j5 = j10;
                                    while (true) {
                                        i3 = inputStream3.read(bArr);
                                        intRef4.element = i3;
                                        Closeable closeable10 = closeable4;
                                        if (i3 != -1) {
                                        }
                                        obj2 = obj2;
                                        bufferedSink = bufferedSink2;
                                        i = 0;
                                        closeable4 = closeable8;
                                        j4 = j6;
                                        httpResponse4 = httpResponse5;
                                        intRef3 = intRef5;
                                        file6 = file7;
                                    }
                                    closeable3 = closeable7;
                                    closeable = closeable5;
                                    closeable2 = closeable6;
                                    j3 = j5;
                                    th3 = th;
                                } catch (Throwable th7) {
                                    str = "";
                                    httpResponse3 = httpResponse;
                                    th3 = th7;
                                    closeable2 = inputStream2;
                                    intRef2 = intRef;
                                    file5 = file4;
                                    closeable = sinkAppendingSink;
                                    closeable3 = bufferedSinkBuffer;
                                }
                            } catch (Throwable th8) {
                                str = "";
                                httpResponse2 = httpResponse;
                                th2 = th8;
                                file5 = file4;
                                closeable = sinkAppendingSink;
                                throw th2;
                            }
                        } catch (Throwable th9) {
                            str = "";
                            httpResponse2 = httpResponse;
                            th = th9;
                            throw th;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        str = "";
                        httpResponse2 = httpResponse;
                        File file14 = file4;
                        Result.Companion companion3 = Result.INSTANCE;
                        Object objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
                        File file15 = file14;
                        Ref.IntRef intRef9 = intRef;
                        long j11 = j3;
                        thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
                        if (thM15027exceptionOrNullimpl != null) {
                        }
                    }
                    throw th3;
                }
                strTrim = "";
                if (strTrim.length() <= 0) {
                }
                if (strTrim != null) {
                }
                if (j3 > j) {
                    file3.delete();
                    file3.createNewFile();
                    j3 = j;
                }
                Object body2 = httpResponse.getBody();
                if (!(body2 instanceof InputStream)) {
                }
                if (inputStream != null) {
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i6 = this.I$0;
                long j12 = this.J$1;
                j = 0;
                j3 = this.J$0;
                BufferedSink bufferedSink3 = (BufferedSink) this.L$13;
                closeable3 = (Closeable) this.L$12;
                closeable = (Closeable) this.L$11;
                Ref.IntRef intRef10 = (Ref.IntRef) this.L$10;
                byte[] bArr3 = (byte[]) this.L$9;
                InputStream inputStream5 = (InputStream) this.L$8;
                closeable2 = (Closeable) this.L$7;
                Function3<Long, Long, Continuation<? super Unit>, Object> function33 = (Function3) this.L$6;
                int i7 = i6;
                Ref.LongRef longRef2 = (Ref.LongRef) this.L$5;
                Ref.IntRef intRef11 = (Ref.IntRef) this.L$4;
                HttpResponse httpResponse8 = (HttpResponse) this.L$3;
                File file16 = (File) this.L$2;
                File file17 = (File) this.L$1;
                CoroutineScope coroutineScope4 = (CoroutineScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    bufferedSink = bufferedSink3;
                    closeable5 = closeable;
                    str = "";
                    bArr2 = bArr3;
                    function3 = function33;
                    j7 = j12;
                    th5 = null;
                    th6 = null;
                    obj3 = coroutine_suspended;
                    coroutineScope = coroutineScope4;
                    inputStream4 = inputStream5;
                    closeable9 = closeable3;
                    longRef = longRef2;
                    intRef6 = intRef11;
                    file3 = file17;
                    j5 = j3;
                    closeable6 = closeable2;
                    intRef4 = intRef10;
                    httpResponse6 = httpResponse8;
                    file8 = file16;
                    th4 = null;
                } catch (Throwable th11) {
                    th3 = th11;
                    str = "";
                    intRef2 = intRef11;
                    httpResponse3 = httpResponse8;
                    file5 = file16;
                    file3 = file17;
                }
                try {
                    try {
                        try {
                            try {
                                int i8 = i7;
                                try {
                                    long jM16506markNowz9LOYto2 = TimeSource.Monotonic.INSTANCE.m16506markNowz9LOYto();
                                    Duration.Companion companion4 = Duration.INSTANCE;
                                    longRef.element = TimeSource.Monotonic.ValueTimeMark.m16520plusLRDsOJo(jM16506markNowz9LOYto2, DurationKt.toDuration(i8, DurationUnit.MILLISECONDS));
                                    intRef3 = intRef7;
                                    file6 = file9;
                                    httpResponse4 = httpResponse7;
                                    j4 = j7;
                                    file3 = file10;
                                    i = 0;
                                    i2 = i8;
                                    obj2 = obj3;
                                    closeable4 = closeable9;
                                    inputStream3 = inputStream4;
                                    bArr = bArr2;
                                    while (true) {
                                        try {
                                            i3 = inputStream3.read(bArr);
                                            intRef4.element = i3;
                                            Closeable closeable102 = closeable4;
                                            if (i3 != -1) {
                                                break;
                                            }
                                            try {
                                                bufferedSink.write(bArr, i, intRef4.element);
                                                bufferedSink.flush();
                                                intRef3.element += intRef4.element;
                                                if (function3 != null) {
                                                    BufferedSink bufferedSink4 = bufferedSink;
                                                    if (TimeSource.Monotonic.ValueTimeMark.m16515hasPassedNowimpl(longRef.element)) {
                                                        break;
                                                    }
                                                    intRef5 = intRef3;
                                                    file7 = file6;
                                                    closeable8 = closeable102;
                                                    httpResponse5 = httpResponse4;
                                                    j6 = j4;
                                                    bufferedSink2 = bufferedSink4;
                                                } else {
                                                    intRef5 = intRef3;
                                                    file7 = file6;
                                                    closeable8 = closeable102;
                                                    httpResponse5 = httpResponse4;
                                                    j6 = j4;
                                                    bufferedSink2 = bufferedSink;
                                                }
                                                obj2 = obj2;
                                                bufferedSink = bufferedSink2;
                                                i = 0;
                                                closeable4 = closeable8;
                                                j4 = j6;
                                                httpResponse4 = httpResponse5;
                                                intRef3 = intRef5;
                                                file6 = file7;
                                            } catch (Throwable th12) {
                                                th = th12;
                                                intRef2 = intRef3;
                                                file5 = file6;
                                                closeable7 = closeable102;
                                                httpResponse3 = httpResponse4;
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                            intRef2 = intRef3;
                                            httpResponse3 = httpResponse4;
                                            file5 = file6;
                                            closeable7 = closeable4;
                                        }
                                    }
                                    closeable3 = closeable7;
                                    closeable = closeable5;
                                    closeable2 = closeable6;
                                    j3 = j5;
                                    th3 = th;
                                } catch (Throwable th14) {
                                    th = th14;
                                    intRef7 = intRef6;
                                    httpResponse7 = httpResponse6;
                                }
                            } catch (Throwable th15) {
                                th3 = th15;
                                closeable = closeable5;
                                closeable2 = closeable6;
                                closeable3 = closeable9;
                                file5 = file9;
                                j3 = j5;
                                httpResponse3 = httpResponse7;
                                file3 = file10;
                                intRef2 = intRef7;
                                throw th3;
                            }
                            file10 = file3;
                        } catch (Throwable th16) {
                            th = th16;
                            th3 = th;
                            closeable = closeable5;
                            closeable2 = closeable6;
                            closeable3 = closeable9;
                            file5 = file9;
                            j3 = j5;
                            httpResponse3 = httpResponse7;
                            intRef2 = intRef7;
                            throw th3;
                        }
                        file9 = file8;
                    } catch (Throwable th17) {
                        th = th17;
                        file9 = file8;
                        th3 = th;
                        closeable = closeable5;
                        closeable2 = closeable6;
                        closeable3 = closeable9;
                        file5 = file9;
                        j3 = j5;
                        httpResponse3 = httpResponse7;
                        intRef2 = intRef7;
                        throw th3;
                    }
                    throw th3;
                } catch (Throwable th18) {
                    try {
                        CloseableKt.closeFinally(closeable3, th3);
                        throw th18;
                    } catch (Throwable th19) {
                        th2 = th19;
                        inputStream2 = closeable2;
                        httpResponse2 = httpResponse3;
                        intRef = intRef2;
                        try {
                            throw th2;
                        } catch (Throwable th20) {
                            try {
                                CloseableKt.closeFinally(closeable, th2);
                                throw th20;
                            } catch (Throwable th21) {
                                th = th21;
                                file4 = file5;
                                try {
                                    throw th;
                                } catch (Throwable th22) {
                                    try {
                                        CloseableKt.closeFinally(inputStream2, th);
                                        throw th22;
                                    } catch (Throwable th23) {
                                        th = th23;
                                        File file142 = file4;
                                        Result.Companion companion32 = Result.INSTANCE;
                                        Object objM15024constructorimpl2 = Result.m15024constructorimpl(ResultKt.createFailure(th));
                                        File file152 = file142;
                                        Ref.IntRef intRef92 = intRef;
                                        long j112 = j3;
                                        thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl2);
                                        if (thM15027exceptionOrNullimpl != null) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                intRef7 = intRef6;
                httpResponse7 = httpResponse6;
            }
            this.L$0 = coroutineScope;
            this.L$1 = file;
            this.L$2 = fileInvoke;
            this.L$3 = null;
            this.J$0 = j2;
            this.label = 2;
            objExecute = ((HttpClient) objInvoke).execute(httpRequest, true, this);
            if (objExecute != coroutine_suspended) {
                long j13 = j2;
                file2 = fileInvoke;
                file3 = file;
                j3 = j13;
                httpResponse = (HttpResponse) objExecute;
                if (HttpResponseKt.isSuccessful(httpResponse)) {
                }
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getFileInternal(File file, String str, String str2, Integer num, int i, Function3<? super Long, ? super Long, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super CacheResult> continuation) {
        return BuildersKt.withContext(this.ioDispatcher, new AnonymousClass2(str2, this, file, str, num, i, function3, null), continuation);
    }
}
