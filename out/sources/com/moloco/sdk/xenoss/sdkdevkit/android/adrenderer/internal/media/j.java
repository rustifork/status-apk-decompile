package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.I;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c;
import java.io.File;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes14.dex */
public final class j implements i {
    public static final a k = new a(null);
    public static final int l = 8;
    public static final String m = "MediaCacheRepository";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f9217n = "TEMP";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f9218a;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a c;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f d;
    public final CoroutineScope e;
    public final ConcurrentHashMap<String, Mutex> f;
    public final HashSet<String> g;
    public final ConcurrentHashMap<String, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b> h;
    public final CoroutineScope i;
    public Job j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        public final String a(String str) {
            return str + j.f9217n;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$getMediaFile$2", f = "MediaCacheRepository.kt", i = {0, 1, 1, 1}, l = {372, 160}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "dstFile", "tmpFile"}, s = {"L$0", "L$0", "L$2", "L$3"})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super i.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9219a;
        public Object b;
        public Object c;
        public Object d;
        public int e;
        public final /* synthetic */ String f;
        public final /* synthetic */ j g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, j jVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f = str;
            this.g = jVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super i.a> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f, this.g, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:59:0x01a2 A[Catch: all -> 0x0034, Exception -> 0x0037, TryCatch #1 {all -> 0x0034, blocks: (B:7:0x002b, B:57:0x019c, B:59:0x01a2, B:61:0x01b9, B:64:0x01df, B:77:0x01f9), top: B:83:0x0015 }] */
        /* JADX WARN: Removed duplicated region for block: B:67:0x01e8  */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v1, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r11v8 */
        /* JADX WARN: Type inference failed for: r11v9 */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v3, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r6v4, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r6v7 */
        /* JADX WARN: Type inference failed for: r6v8 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r11;
            j jVar;
            String str;
            Object objPutIfAbsent;
            ?? r6;
            File file;
            File file2;
            Object objA;
            ?? r62;
            Object obj2;
            i.a aVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.e;
            try {
            } catch (Throwable th) {
                th = th;
                r11 = coroutine_suspended;
            }
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.f.length() == 0) {
                        return i.a.AbstractC1558a.k.c;
                    }
                    ConcurrentHashMap concurrentHashMap = this.g.f;
                    String str2 = this.f;
                    Object objMutex$default = concurrentHashMap.get(str2);
                    if (objMutex$default == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str2, (objMutex$default = MutexKt.Mutex$default(false, 1, null)))) != null) {
                        objMutex$default = objPutIfAbsent;
                    }
                    Mutex mutex = (Mutex) objMutex$default;
                    Intrinsics.checkNotNull(mutex);
                    j jVar2 = this.g;
                    String str3 = this.f;
                    this.f9219a = mutex;
                    this.b = jVar2;
                    this.c = str3;
                    this.e = 1;
                    if (mutex.lock(null, this) != coroutine_suspended) {
                        jVar = jVar2;
                        str = str3;
                        r11 = mutex;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    File file3 = (File) this.d;
                    File file4 = (File) this.c;
                    String str4 = (String) this.b;
                    Mutex mutex2 = (Mutex) this.f9219a;
                    try {
                        ResultKt.throwOnFailure(obj);
                        file = file4;
                        file2 = file3;
                        objA = obj;
                        r62 = mutex2;
                        aVar = (i.a) objA;
                        if (aVar instanceof i.a.b) {
                            r62.unlock(null);
                            return aVar;
                        }
                        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                        MolocoLogger.debug$default(molocoLogger, j.m, "Renaming tmp file to dst file", false, 4, null);
                        if (file2.renameTo(file)) {
                            i.a.b bVar = new i.a.b(file);
                            r62.unlock(null);
                            return bVar;
                        }
                        MolocoLogger.info$default(molocoLogger, j.m, "Renaming to dst file failed, dstFile exists: " + file.exists(), null, false, 12, null);
                        i.a.AbstractC1558a.p pVar = i.a.AbstractC1558a.p.c;
                        r62.unlock(null);
                        return pVar;
                    } catch (Exception e) {
                        e = e;
                        str = str4;
                        r6 = mutex2;
                        Exception exc = e;
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, j.m, "Failed to fetch media from url: " + str, exc, false, 8, null);
                        i.a.AbstractC1558a abstractC1558aA = o.a(exc);
                        r6.unlock(null);
                        return abstractC1558aA;
                    }
                }
                str = (String) this.c;
                jVar = (j) this.b;
                Mutex mutex3 = (Mutex) this.f9219a;
                ResultKt.throwOnFailure(obj);
                r11 = mutex3;
                x<File, com.moloco.sdk.internal.m> xVarD = jVar.d();
                if (xVarD instanceof x.a) {
                    MolocoLogger.warn$default(MolocoLogger.INSTANCE, j.m, "Failed to retrieve storageDir with error code: " + ((com.moloco.sdk.internal.m) ((x.a) xVarD).a()).b(), null, false, 12, null);
                    switch (((com.moloco.sdk.internal.m) ((x.a) xVarD).a()).b()) {
                        case 100:
                            obj2 = i.a.AbstractC1558a.c.c;
                            break;
                        case 101:
                            obj2 = i.a.AbstractC1558a.b.c;
                            break;
                        case 102:
                            obj2 = i.a.AbstractC1558a.C1559a.c;
                            break;
                        default:
                            obj2 = i.a.AbstractC1558a.d.c;
                            break;
                    }
                    r11.unlock(null);
                    return obj2;
                }
                if (!(xVarD instanceof x.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                File file5 = (File) ((x.b) xVarD).a();
                String strB = I.b(str);
                file = new File(file5, strB);
                if (file.exists()) {
                    if (!jVar.c.a(file)) {
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, j.m, "Found asset in cache: " + str, null, false, 12, null);
                        i.a.b bVar2 = new i.a.b(file);
                        r11.unlock(null);
                        return bVar2;
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, j.m, "Media file was partially downloaded by ChunkedMediaDownloader. Deleting the file and redownloading", null, false, 12, null);
                    file.delete();
                }
                file2 = new File(file5, j.k.a(strB));
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, j.m, "Asset not found in cache. Downloading to tmp file[already exists == " + file2.exists() + AbstractJsonLexerKt.END_LIST, false, 4, null);
                if (file2.exists()) {
                    file2.delete();
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d dVar = jVar.b;
                this.f9219a = r11;
                this.b = str;
                this.c = file;
                this.d = file2;
                this.e = 2;
                objA = dVar.a(str, file2, this);
                if (objA != coroutine_suspended) {
                    r62 = r11;
                    aVar = (i.a) objA;
                    if (aVar instanceof i.a.b) {
                    }
                }
                return coroutine_suspended;
            } catch (Exception e2) {
                e = e2;
                r6 = r11;
                Exception exc2 = e;
                MolocoLogger.error$default(MolocoLogger.INSTANCE, j.m, "Failed to fetch media from url: " + str, exc2, false, 8, null);
                i.a.AbstractC1558a abstractC1558aA2 = o.a(exc2);
                r6.unlock(null);
                return abstractC1558aA2;
            } catch (Throwable th2) {
                th = th2;
                r11.unlock(null);
                throw th;
            }
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$streamMediaFile$2", f = "MediaCacheRepository.kt", i = {0}, l = {372}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f9220a;
        public Object b;
        public Object c;
        public Object d;
        public int e;
        public final /* synthetic */ String f;
        public final /* synthetic */ j g;
        public final /* synthetic */ String h;

        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$streamMediaFile$2$1$1", f = "MediaCacheRepository.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f9221a;
            public final /* synthetic */ j b;
            public final /* synthetic */ String c;
            public final /* synthetic */ File d;
            public final /* synthetic */ String e;
            public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(j jVar, String str, File file, String str2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b bVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.b = jVar;
                this.c = str;
                this.d = file;
                this.e = str2;
                this.f = bVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.b, this.c, this.d, this.e, this.f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                a aVar;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f9221a;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a aVar2 = this.b.c;
                    String str = this.c;
                    File file = this.d;
                    String str2 = this.e;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b bVar = this.f;
                    this.f9221a = 1;
                    aVar = this;
                    if (aVar2.a(str, file, str2, bVar, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    aVar = this;
                }
                aVar.b.g.remove(aVar.c);
                aVar.b.h.remove(aVar.c);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, j jVar, String str2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f = str;
            this.g = jVar;
            this.h = str2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f, this.g, this.h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            j jVar;
            String str;
            String str2;
            Object objPutIfAbsent;
            Object objPutIfAbsent2;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c c1561c;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.e;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, j.m, "Streaming media for: " + this.f, null, false, 12, null);
                if (this.f.length() == 0) {
                    return new c.b(i.a.AbstractC1558a.k.c);
                }
                ConcurrentHashMap concurrentHashMap = this.g.f;
                String str3 = this.f;
                Object objMutex$default = concurrentHashMap.get(str3);
                if (objMutex$default == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str3, (objMutex$default = MutexKt.Mutex$default(false, 1, null)))) != null) {
                    objMutex$default = objPutIfAbsent;
                }
                mutex = (Mutex) objMutex$default;
                Intrinsics.checkNotNull(mutex);
                j jVar2 = this.g;
                String str4 = this.f;
                String str5 = this.h;
                this.f9220a = mutex;
                this.b = jVar2;
                this.c = str4;
                this.d = str5;
                this.e = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jVar = jVar2;
                str = str4;
                str2 = str5;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str6 = (String) this.d;
                String str7 = (String) this.c;
                j jVar3 = (j) this.b;
                mutex = (Mutex) this.f9220a;
                ResultKt.throwOnFailure(obj);
                str2 = str6;
                str = str7;
                jVar = jVar3;
            }
            try {
                x xVarC = jVar.c();
                if (xVarC instanceof x.a) {
                    return ((x.a) xVarC).a();
                }
                if (!(xVarC instanceof x.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                File fileA = jVar.a(str, (File) ((x.b) xVarC).a());
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, j.m, "Going to download the media file to location: " + fileA.getAbsolutePath(), null, false, 12, null);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b bVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b) jVar.h.get(str);
                if (jVar.g.contains(str)) {
                    MolocoLogger.info$default(molocoLogger, j.m, "Media file is already being downloaded, so returning in progress status for url: " + str, null, false, 12, null);
                    if (bVar == null || (c1561c = bVar.a()) == null) {
                        c1561c = new c.C1561c(fileA, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d.a());
                    }
                    return c1561c;
                }
                if (jVar.c.b(fileA)) {
                    return new c.a(fileA);
                }
                MolocoLogger.info$default(molocoLogger, j.m, "Media file needs to be downloaded: " + str, null, false, 12, null);
                jVar.g.add(str);
                ConcurrentHashMap concurrentHashMap2 = jVar.h;
                Object bVar2 = concurrentHashMap2.get(str);
                if (bVar2 == null && (objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(str, (bVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b(new c.C1561c(fileA, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d.a()))))) != null) {
                    bVar2 = objPutIfAbsent2;
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b bVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b) bVar2;
                BuildersKt__Builders_commonKt.launch$default(jVar.e, null, null, new a(jVar, str, fileA, str2, bVar3, null), 3, null);
                return bVar3.a();
            } finally {
                mutex.unlock(null);
            }
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$streamMediaFileStatus$1", f = "MediaCacheRepository.kt", i = {}, l = {248}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<FlowCollector<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9222a;
        public /* synthetic */ Object b;
        public final /* synthetic */ File c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(File file, Continuation<? super d> continuation) {
            super(2, continuation);
            this.c = file;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(FlowCollector<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c> flowCollector, Continuation<? super Unit> continuation) {
            return ((d) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.c, continuation);
            dVar.b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f9222a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.b;
                c.a aVar = new c.a(this.c);
                this.f9222a = 1;
                if (flowCollector.emit(aVar, this) == coroutine_suspended) {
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

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$streamMediaFileStatus$cacheDir$1", f = "MediaCacheRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements Function2<FlowCollector<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9223a;
        public final /* synthetic */ x<File, c.b> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(x<File, c.b> xVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.b = xVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(FlowCollector<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c> flowCollector, Continuation<? super Unit> continuation) {
            return ((e) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f9223a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((x.a) this.b).a();
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$tryCleanup$newCleanUpJob$1", f = "MediaCacheRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9224a;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j.this.new f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f9224a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            x<File, com.moloco.sdk.internal.m> xVarA = j.this.d.a();
            if (xVarA instanceof x.b) {
                j.this.a((File) ((x.b) xVarA).a());
            } else {
                if (!(xVarA instanceof x.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                MolocoLogger.error$default(MolocoLogger.INSTANCE, j.m, "Failed to cleanup external cache directory", null, false, 12, null);
            }
            x<File, com.moloco.sdk.internal.m> xVarB = j.this.d.b();
            if (xVarB instanceof x.b) {
                j.this.a((File) ((x.b) xVarB).a());
            } else {
                if (!(xVarB instanceof x.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                MolocoLogger.error$default(MolocoLogger.INSTANCE, j.m, "Failed to cleanup internal cache directory", null, false, 12, null);
            }
            return Unit.INSTANCE;
        }
    }

    public j(l mediaConfig, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d legacyMediaDownloader, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.a chunkedMediaDownloader, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f mediaCacheLocationProvider) {
        Intrinsics.checkNotNullParameter(mediaConfig, "mediaConfig");
        Intrinsics.checkNotNullParameter(legacyMediaDownloader, "legacyMediaDownloader");
        Intrinsics.checkNotNullParameter(chunkedMediaDownloader, "chunkedMediaDownloader");
        Intrinsics.checkNotNullParameter(mediaCacheLocationProvider, "mediaCacheLocationProvider");
        this.f9218a = mediaConfig;
        this.b = legacyMediaDownloader;
        this.c = chunkedMediaDownloader;
        this.d = mediaCacheLocationProvider;
        this.e = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getIo());
        this.f = new ConcurrentHashMap<>();
        this.g = new HashSet<>();
        this.h = new ConcurrentHashMap<>();
        this.i = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getIo());
    }

    public final x<File, c.b> c() {
        x<File, com.moloco.sdk.internal.m> xVarD = d();
        if (!(xVarD instanceof x.a)) {
            if (xVarD instanceof x.b) {
                return new x.b(((x.b) xVarD).a());
            }
            throw new NoWhenBranchMatchedException();
        }
        x.a aVar = (x.a) xVarD;
        MolocoLogger.warn$default(MolocoLogger.INSTANCE, m, "Failed to retrieve storageDir with error code: " + ((com.moloco.sdk.internal.m) aVar.a()).b(), null, false, 12, null);
        switch (((com.moloco.sdk.internal.m) aVar.a()).b()) {
            case 100:
                return new x.a(new c.b(i.a.AbstractC1558a.c.c));
            case 101:
                return new x.a(new c.b(i.a.AbstractC1558a.b.c));
            case 102:
                return new x.a(new c.b(i.a.AbstractC1558a.C1559a.c));
            default:
                return new x.a(new c.b(i.a.AbstractC1558a.d.c));
        }
    }

    public final x<File, com.moloco.sdk.internal.m> d() {
        x<File, com.moloco.sdk.internal.m> xVarA = this.d.a();
        if (xVarA instanceof x.a) {
            return this.d.b();
        }
        if (xVarA instanceof x.b) {
            return xVarA;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i
    public Flow<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c> b(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        x<File, c.b> xVarC = c();
        if (xVarC instanceof x.a) {
            return FlowKt.flow(new e(xVarC, null));
        }
        if (xVarC instanceof x.b) {
            File file = (File) ((x.b) xVarC).a();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            String str = m;
            MolocoLogger.info$default(molocoLogger, str, "Collecting status for media file: " + url, null, false, 12, null);
            File fileA = a(url, file);
            if (fileA.exists() && this.c.b(fileA)) {
                return FlowKt.flow(new d(fileA, null));
            }
            MolocoLogger.info$default(molocoLogger, str, "Media file needs to be downloaded: " + url, null, false, 12, null);
            ConcurrentHashMap<String, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b> concurrentHashMap = this.h;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b bVar = concurrentHashMap.get(url);
            if (bVar == null) {
                MolocoLogger.info$default(molocoLogger, str, "Download has not yet started for: " + url, null, false, 12, null);
                bVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b(new c.C1561c(fileA, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d.a()));
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b bVarPutIfAbsent = concurrentHashMap.putIfAbsent(url, bVar);
                if (bVarPutIfAbsent != null) {
                    bVar = bVarPutIfAbsent;
                }
            }
            return bVar.b();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i
    public Object a(String str, Continuation<? super i.a> continuation) {
        return BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getIo(), new b(str, this, null), continuation);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i
    public Object a(String str, String str2, Continuation<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c> continuation) {
        return BuildersKt.withContext(com.moloco.sdk.internal.scheduling.b.a().getIo(), new c(str, this, str2, null), continuation);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c a(String url) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVarA;
        Intrinsics.checkNotNullParameter(url, "url");
        x<File, c.b> xVarC = c();
        if (xVarC instanceof x.a) {
            return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c) ((x.a) xVarC).a();
        }
        if (xVarC instanceof x.b) {
            File fileA = a(url, (File) ((x.b) xVarC).a());
            if (fileA.exists() && this.c.b(fileA)) {
                return new c.a(fileA);
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.b bVar = this.h.get(url);
            return (bVar == null || (cVarA = bVar.a()) == null) ? new c.C1561c(fileA, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d.a()) : cVarA;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final File a(String str, File file) {
        return new File(file, I.b(str));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i
    public Job a() {
        Job job = this.j;
        if (job != null && job.isActive()) {
            return job;
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.i, null, null, new f(null), 3, null);
        this.j = jobLaunch$default;
        return jobLaunch$default;
    }

    public final void a(File file) {
        try {
            if (SequencesKt.sumOfLong(SequencesKt.map(FilesKt.walkTopDown(file), new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Long.valueOf(j.b((File) obj));
                }
            })) < this.f9218a.f()) {
                return;
            }
            try {
                FilesKt.deleteRecursively(file);
            } catch (Exception e2) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, m, e2.toString(), e2, false, 8, null);
            }
        } catch (Exception e3) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, m, e3.toString(), e3, false, 8, null);
        }
    }

    public static final long b(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length();
    }
}
