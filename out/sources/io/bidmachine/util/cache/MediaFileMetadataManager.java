package io.bidmachine.util.cache;

import io.bidmachine.util.SdkDispatchers;
import io.bidmachine.util.file.FileUtilsKt;
import io.bidmachine.util.log.EmptyLoggerInstance;
import io.bidmachine.util.log.LoggerInstance;
import java.io.File;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MediaFileMetadataManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 #2\u00020\u0001:\u0001#B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0006\u0010\u0019\u001a\u00020\u0013J\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\nJ\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\n\u0010\u001d\u001a\u00020\u001e*\u00020\u0015J\n\u0010\u001f\u001a\u00020\u0015*\u00020\u0015J\f\u0010 \u001a\u00020!*\u00020\nH\u0002J\u000e\u0010\"\u001a\u0004\u0018\u00010\n*\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lio/bidmachine/util/cache/MediaFileMetadataManager;", "", "dispatchers", "Lio/bidmachine/util/SdkDispatchers;", "logger", "Lio/bidmachine/util/log/LoggerInstance;", "(Lio/bidmachine/util/SdkDispatchers;Lio/bidmachine/util/log/LoggerInstance;)V", "mediaFileMetadataMap", "", "", "Lio/bidmachine/util/cache/MediaFileMetadata;", "mediaFileMetadataMapLock", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "scope$delegate", "Lkotlin/Lazy;", "deleteMediaFileMetadata", "", "mediaFile", "Ljava/io/File;", "getMediaFileMetadata", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadMediaFileMetadata", "resetMemoryCache", "saveMediaFileMetadata", "mediaFileMetadata", "trackUsage", "isMediaMetadataFile", "", "mediaMetadataFile", "toJSONObject", "Lorg/json/JSONObject;", "toMediaFileMetadata", "Companion", "bidmachine-android-sdk_bd_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MediaFileMetadataManager {
    private static final String EXT_META = "meta";
    private static final String KEY_CREATED_AT = "createdAt";
    private static final String KEY_DOWNLOAD_TIME = "downloadTime";
    private static final String KEY_FILE = "file";
    private static final String KEY_FREQUENCY = "frequency";
    private static final String KEY_LAST_USED = "lastUsed";
    private static final String KEY_MIME_TYPE = "mime";
    private static final String KEY_PING_TIME = "pingTime";
    private static final String KEY_SIZE = "size";
    private static final String TAG = "MediaFileMetadataManager";
    private final SdkDispatchers dispatchers;
    private final LoggerInstance logger;
    private final Map<String, MediaFileMetadata> mediaFileMetadataMap;
    private final Object mediaFileMetadataMapLock;

    /* JADX INFO: renamed from: scope$delegate, reason: from kotlin metadata */
    private final Lazy scope;

    /* JADX WARN: Multi-variable type inference failed */
    public MediaFileMetadataManager() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public MediaFileMetadataManager(SdkDispatchers dispatchers, LoggerInstance logger) {
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.dispatchers = dispatchers;
        this.logger = logger;
        this.mediaFileMetadataMapLock = new Object();
        this.mediaFileMetadataMap = new LinkedHashMap();
        this.scope = LazyKt.lazy(new Function0<CoroutineScope>() { // from class: io.bidmachine.util.cache.MediaFileMetadataManager$scope$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CoroutineScope invoke() {
                return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(this.this$0.dispatchers.getIo()));
            }
        });
    }

    public /* synthetic */ MediaFileMetadataManager(SdkDispatchers sdkDispatchers, LoggerInstance loggerInstance, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SdkDispatchers.INSTANCE.getDefault() : sdkDispatchers, (i & 2) != 0 ? EmptyLoggerInstance.INSTANCE.getINSTANCE() : loggerInstance);
    }

    private final CoroutineScope getScope() {
        return (CoroutineScope) this.scope.getValue();
    }

    public final void resetMemoryCache() {
        synchronized (this.mediaFileMetadataMapLock) {
            this.mediaFileMetadataMap.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileMetadataManager$trackUsage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaFileMetadataManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.cache.MediaFileMetadataManager$trackUsage$2", f = "MediaFileMetadataManager.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
    static final class C62422 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $mediaFile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C62422(File file, Continuation<? super C62422> continuation) {
            super(2, continuation);
            this.$mediaFile = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaFileMetadataManager.this.new C62422(this.$mediaFile, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C62422) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object mediaFileMetadata;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoggerInstance loggerInstance = MediaFileMetadataManager.this.logger;
                final File file = this.$mediaFile;
                loggerInstance.d(MediaFileMetadataManager.TAG, new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileMetadataManager.trackUsage.2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Track usage for " + file.getName();
                    }
                });
                this.label = 1;
                mediaFileMetadata = MediaFileMetadataManager.this.getMediaFileMetadata(this.$mediaFile, this);
                if (mediaFileMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                mediaFileMetadata = obj;
            }
            MediaFileMetadata mediaFileMetadata2 = (MediaFileMetadata) mediaFileMetadata;
            if (mediaFileMetadata2 == null) {
                return null;
            }
            MediaFileMetadataManager.this.saveMediaFileMetadata(MediaFileMetadata.m14741copy77cDFVw$default(mediaFileMetadata2, null, null, 0L, mediaFileMetadata2.getUsageFrequency() + 1, 0L, 0L, new Date(), null, 183, null));
            return Unit.INSTANCE;
        }
    }

    public final Object trackUsage(File file, Continuation<? super Unit> continuation) {
        return BuildersKt.withContext(this.dispatchers.getIo(), new C62422(file, null), continuation);
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileMetadataManager$getMediaFileMetadata$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaFileMetadataManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lio/bidmachine/util/cache/MediaFileMetadata;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.cache.MediaFileMetadataManager$getMediaFileMetadata$2", f = "MediaFileMetadataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C62402 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MediaFileMetadata>, Object> {
        final /* synthetic */ File $mediaFile;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MediaFileMetadataManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C62402(File file, MediaFileMetadataManager mediaFileMetadataManager, Continuation<? super C62402> continuation) {
            super(2, continuation);
            this.$mediaFile = file;
            this.this$0 = mediaFileMetadataManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C62402 c62402 = new C62402(this.$mediaFile, this.this$0, continuation);
            c62402.L$0 = obj;
            return c62402;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MediaFileMetadata> continuation) {
            return ((C62402) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object obj2;
            MediaFileMetadata mediaFileMetadata;
            MediaFileMetadata mediaFileMetadata2;
            long length;
            long duration;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$mediaFile.exists()) {
                return null;
            }
            Object obj3 = this.this$0.mediaFileMetadataMapLock;
            MediaFileMetadataManager mediaFileMetadataManager = this.this$0;
            File file = this.$mediaFile;
            synchronized (obj3) {
                try {
                    MediaFileMetadata mediaFileMetadata3 = (MediaFileMetadata) mediaFileMetadataManager.mediaFileMetadataMap.get(file.getName());
                    if (mediaFileMetadata3 != null) {
                        return mediaFileMetadata3;
                    }
                    MediaFileMetadata mediaFileMetadataLoadMediaFileMetadata = mediaFileMetadataManager.loadMediaFileMetadata(file);
                    if (mediaFileMetadataLoadMediaFileMetadata != null) {
                        Map map = mediaFileMetadataManager.mediaFileMetadataMap;
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "mediaFile.name");
                        map.put(name, mediaFileMetadataLoadMediaFileMetadata);
                        return mediaFileMetadataLoadMediaFileMetadata;
                    }
                    try {
                        length = file.length();
                        Duration.Companion companion = Duration.INSTANCE;
                        duration = DurationKt.toDuration(0, DurationUnit.MILLISECONDS);
                        Duration.Companion companion2 = Duration.INSTANCE;
                        obj2 = obj3;
                    } catch (Throwable unused) {
                        obj2 = obj3;
                    }
                    try {
                        mediaFileMetadata = new MediaFileMetadata(file, "", length, 0L, duration, DurationKt.toDuration(0, DurationUnit.MILLISECONDS), new Date(file.lastModified()), new Date(file.lastModified()), null);
                    } catch (Throwable unused2) {
                        mediaFileMetadata = null;
                    }
                    if (mediaFileMetadata != null) {
                        try {
                            mediaFileMetadataManager.saveMediaFileMetadata(mediaFileMetadata);
                            mediaFileMetadata2 = mediaFileMetadata;
                        } catch (Throwable th) {
                            th = th;
                        }
                    } else {
                        mediaFileMetadata2 = null;
                    }
                    return mediaFileMetadata2;
                } catch (Throwable th2) {
                    th = th2;
                    obj2 = obj3;
                }
                throw th;
            }
        }
    }

    public final Object getMediaFileMetadata(File file, Continuation<? super MediaFileMetadata> continuation) {
        return BuildersKt.withContext(this.dispatchers.getIo(), new C62402(file, this, null), continuation);
    }

    public final void deleteMediaFileMetadata(File mediaFile) {
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        synchronized (this.mediaFileMetadataMapLock) {
            this.mediaFileMetadataMap.remove(mediaFile.getName());
        }
        BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new AnonymousClass2(mediaFile, null), 3, null);
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileMetadataManager$deleteMediaFileMetadata$2, reason: invalid class name */
    /* JADX INFO: compiled from: MediaFileMetadataManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.cache.MediaFileMetadataManager$deleteMediaFileMetadata$2", f = "MediaFileMetadataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $mediaFile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(File file, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mediaFile = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$mediaFile, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FileUtilsKt.deleteFile(this.$mediaFile);
            return Unit.INSTANCE;
        }
    }

    public final void saveMediaFileMetadata(MediaFileMetadata mediaFileMetadata) {
        Intrinsics.checkNotNullParameter(mediaFileMetadata, "mediaFileMetadata");
        synchronized (this.mediaFileMetadataMapLock) {
            Map<String, MediaFileMetadata> map = this.mediaFileMetadataMap;
            String name = mediaFileMetadata.getFile().getName();
            Intrinsics.checkNotNullExpressionValue(name, "mediaFileMetadata.file.name");
            map.put(name, mediaFileMetadata);
            Unit unit = Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(getScope(), null, null, new C62412(mediaFileMetadata, null), 3, null);
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileMetadataManager$saveMediaFileMetadata$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaFileMetadataManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.cache.MediaFileMetadataManager$saveMediaFileMetadata$2", f = "MediaFileMetadataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C62412 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaFileMetadata $mediaFileMetadata;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C62412(MediaFileMetadata mediaFileMetadata, Continuation<? super C62412> continuation) {
            super(2, continuation);
            this.$mediaFileMetadata = mediaFileMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C62412 c62412 = MediaFileMetadataManager.this.new C62412(this.$mediaFileMetadata, continuation);
            c62412.L$0 = obj;
            return c62412;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C62412) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MediaFileMetadataManager mediaFileMetadataManager = MediaFileMetadataManager.this;
            MediaFileMetadata mediaFileMetadata = this.$mediaFileMetadata;
            try {
                File fileMediaMetadataFile = mediaFileMetadataManager.mediaMetadataFile(mediaFileMetadata.getFile());
                String string = mediaFileMetadataManager.toJSONObject(mediaFileMetadata).toString(2);
                Intrinsics.checkNotNullExpressionValue(string, "mediaFileMetadata.toJSONObject().toString(2)");
                FilesKt.writeText$default(fileMediaMetadataFile, string, null, 2, null);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable unused) {
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject toJSONObject(MediaFileMetadata mediaFileMetadata) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("file", mediaFileMetadata.getFile().getPath());
        jSONObject.put(KEY_MIME_TYPE, mediaFileMetadata.getMimeType());
        jSONObject.put("size", mediaFileMetadata.getSizeBytes());
        jSONObject.put(KEY_FREQUENCY, mediaFileMetadata.getUsageFrequency());
        jSONObject.put(KEY_PING_TIME, Duration.m16402getInWholeMillisecondsimpl(mediaFileMetadata.m14746getPingTimeUwyO8pc()));
        jSONObject.put(KEY_DOWNLOAD_TIME, Duration.m16402getInWholeMillisecondsimpl(mediaFileMetadata.m14745getDownloadTimeUwyO8pc()));
        jSONObject.put(KEY_LAST_USED, mediaFileMetadata.getLastUsedTime().getTime());
        jSONObject.put(KEY_CREATED_AT, mediaFileMetadata.getCreatedAt().getTime());
        return jSONObject;
    }

    private final MediaFileMetadata toMediaFileMetadata(JSONObject jSONObject) {
        try {
            File file = new File(jSONObject.getString("file"));
            String string = jSONObject.getString(KEY_MIME_TYPE);
            Intrinsics.checkNotNullExpressionValue(string, "getString(KEY_MIME_TYPE)");
            long j = jSONObject.getLong("size");
            long j2 = jSONObject.getLong(KEY_FREQUENCY);
            Duration.Companion companion = Duration.INSTANCE;
            long duration = DurationKt.toDuration(jSONObject.getLong(KEY_PING_TIME), DurationUnit.MILLISECONDS);
            Duration.Companion companion2 = Duration.INSTANCE;
            return new MediaFileMetadata(file, string, j, j2, duration, DurationKt.toDuration(jSONObject.getLong(KEY_DOWNLOAD_TIME), DurationUnit.MILLISECONDS), new Date(jSONObject.getLong(KEY_LAST_USED)), new Date(jSONObject.getLong(KEY_CREATED_AT)), null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final File mediaMetadataFile(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return isMediaMetadataFile(file) ? file : new File(file.getParentFile(), FilesKt.getNameWithoutExtension(file) + ".meta");
    }

    public final boolean isMediaMetadataFile(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return Intrinsics.areEqual(FilesKt.getExtension(file), EXT_META);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaFileMetadata loadMediaFileMetadata(File mediaFile) {
        try {
            MediaFileMetadataManager mediaFileMetadataManager = this;
            File fileMediaMetadataFile = mediaMetadataFile(mediaFile);
            if (fileMediaMetadataFile.exists() && fileMediaMetadataFile.length() != 0) {
                return toMediaFileMetadata(new JSONObject(FilesKt.readText$default(fileMediaMetadataFile, null, 1, null)));
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
