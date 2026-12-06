package io.bidmachine.util.cache;

import io.bidmachine.util.MimeTypes;
import io.bidmachine.util.cache.MediaFileCacheManager;
import io.bidmachine.util.download.DownloadManager;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MediaFileCacheManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2", f = "MediaFileCacheManager.kt", i = {1, 2}, l = {227, 232, 235, 251}, m = "invokeSuspend", n = {"configuration", "configuration"}, s = {"L$0", "L$0"})
final class MediaFileCacheManager$getMediaFileInternal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends File>>, Object> {
    final /* synthetic */ List<String> $mediaUrlList;
    Object L$0;
    int label;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$getMediaFileInternal$2(List<String> list, MediaFileCacheManager mediaFileCacheManager, Continuation<? super MediaFileCacheManager$getMediaFileInternal$2> continuation) {
        super(2, continuation);
        this.$mediaUrlList = list;
        this.this$0 = mediaFileCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaFileCacheManager$getMediaFileInternal$2(this.$mediaUrlList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends File>> continuation) {
        return ((MediaFileCacheManager$getMediaFileInternal$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0110, code lost:
    
        if (r15 == r0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01b1, code lost:
    
        if (r15 == r0) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013d A[PHI: r1 r15
      0x013d: PHI (r1v13 io.bidmachine.util.cache.MediaFileCacheManager$Configuration) = 
      (r1v12 io.bidmachine.util.cache.MediaFileCacheManager$Configuration)
      (r1v22 io.bidmachine.util.cache.MediaFileCacheManager$Configuration)
     binds: [B:51:0x013a, B:11:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r15v22 java.lang.Object) = (r15v21 java.lang.Object), (r15v0 java.lang.Object) binds: [B:51:0x013a, B:11:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0185  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object next;
        MediaFileCacheManager.Configuration configuration;
        Object objM14731awaitDownloadTask0E7RQCE$default;
        String next2;
        File resourceCacheFile$bidmachine_android_sdk_bd_3_7_1;
        File resourceCacheFile$bidmachine_android_sdk_bd_3_7_12;
        Object objM14730awaitDownloadTask0E7RQCE;
        File parentFile;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$mediaUrlList.isEmpty()) {
                MediaFileCacheManager.Configuration configuration2 = this.this$0.configuration;
                Sequence sequenceAsSequence = CollectionsKt.asSequence(this.$mediaUrlList);
                final MediaFileCacheManager mediaFileCacheManager = this.this$0;
                Iterator it = SequencesKt.mapNotNull(sequenceAsSequence, new Function1<String, Pair<? extends String, ? extends File>>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2$cachedMediaFile$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Pair<String, File> invoke(String mediaUrl) {
                        Intrinsics.checkNotNullParameter(mediaUrl, "mediaUrl");
                        File resourceCacheFile$bidmachine_android_sdk_bd_3_7_13 = mediaFileCacheManager.getResourceCacheFile$bidmachine_android_sdk_bd_3_7_1(mediaUrl);
                        if (resourceCacheFile$bidmachine_android_sdk_bd_3_7_13 != null) {
                            return new Pair<>(mediaUrl, resourceCacheFile$bidmachine_android_sdk_bd_3_7_13);
                        }
                        return null;
                    }
                }).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Pair pair = (Pair) next;
                    if (((File) pair.getSecond()).exists() && ((File) pair.getSecond()).length() > 0) {
                        break;
                    }
                }
                final Pair pair2 = (Pair) next;
                if (pair2 != null) {
                    this.this$0.logger.d("MediaFileCacheManager", new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            return "Return from cache: " + pair2.getFirst();
                        }
                    });
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m15023boximpl(Result.m15024constructorimpl(pair2.getSecond()));
                }
                Iterator<String> it2 = this.$mediaUrlList.iterator();
                DownloadManager.DownloadTask activeDownloadTask = null;
                while (it2.hasNext() && ((resourceCacheFile$bidmachine_android_sdk_bd_3_7_1 = this.this$0.getResourceCacheFile$bidmachine_android_sdk_bd_3_7_1((next2 = it2.next()))) == null || (activeDownloadTask = this.this$0.downloadManager.getActiveDownloadTask(next2, resourceCacheFile$bidmachine_android_sdk_bd_3_7_1)) == null)) {
                }
                DownloadManager.DownloadTask downloadTask = activeDownloadTask;
                if (downloadTask == null) {
                    this.L$0 = configuration2;
                    this.label = 2;
                    if (this.this$0.onCachingStart(this) != coroutine_suspended) {
                        configuration = configuration2;
                        this.L$0 = configuration;
                        this.label = 3;
                        obj = this.this$0.pickRemoteMediaFile(configuration, this.$mediaUrlList, this);
                        if (obj != coroutine_suspended) {
                        }
                    }
                } else {
                    this.label = 1;
                    objM14731awaitDownloadTask0E7RQCE$default = MediaFileCacheManager.m14731awaitDownloadTask0E7RQCE$default(this.this$0, downloadTask, null, this, 2, null);
                }
                return coroutine_suspended;
            }
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15023boximpl(Result.m15024constructorimpl(ResultKt.createFailure(new Exception("Url list is empty"))));
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            objM14731awaitDownloadTask0E7RQCE$default = ((Result) obj).getValue();
            return Result.m15023boximpl(objM14731awaitDownloadTask0E7RQCE$default);
        }
        if (i == 2) {
            configuration = (MediaFileCacheManager.Configuration) this.L$0;
            ResultKt.throwOnFailure(obj);
            this.L$0 = configuration;
            this.label = 3;
            obj = this.this$0.pickRemoteMediaFile(configuration, this.$mediaUrlList, this);
            if (obj != coroutine_suspended) {
                MediaFileCacheManager.RemoteMediaFileInfo remoteMediaFileInfo = (MediaFileCacheManager.RemoteMediaFileInfo) obj;
                String url = remoteMediaFileInfo.getUrl();
                resourceCacheFile$bidmachine_android_sdk_bd_3_7_12 = this.this$0.getResourceCacheFile$bidmachine_android_sdk_bd_3_7_1(url);
                if (resourceCacheFile$bidmachine_android_sdk_bd_3_7_12 != null) {
                    Boxing.boxBoolean(parentFile.mkdirs());
                }
                if (resourceCacheFile$bidmachine_android_sdk_bd_3_7_12 != null) {
                }
            }
            return coroutine_suspended;
        }
        if (i != 3) {
            if (i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM14730awaitDownloadTask0E7RQCE = ((Result) obj).getValue();
            return Result.m15023boximpl(objM14730awaitDownloadTask0E7RQCE);
        }
        configuration = (MediaFileCacheManager.Configuration) this.L$0;
        ResultKt.throwOnFailure(obj);
        MediaFileCacheManager.RemoteMediaFileInfo remoteMediaFileInfo2 = (MediaFileCacheManager.RemoteMediaFileInfo) obj;
        String url2 = remoteMediaFileInfo2.getUrl();
        resourceCacheFile$bidmachine_android_sdk_bd_3_7_12 = this.this$0.getResourceCacheFile$bidmachine_android_sdk_bd_3_7_1(url2);
        if (resourceCacheFile$bidmachine_android_sdk_bd_3_7_12 != null && (parentFile = resourceCacheFile$bidmachine_android_sdk_bd_3_7_12.getParentFile()) != null) {
            Boxing.boxBoolean(parentFile.mkdirs());
        }
        if (resourceCacheFile$bidmachine_android_sdk_bd_3_7_12 != null) {
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m15023boximpl(Result.m15024constructorimpl(ResultKt.createFailure(new Exception("Can't create file for media file by url (" + url2 + ')'))));
        }
        DownloadManager.DownloadTask downloadTaskMo14749downloadmoChb0s = this.this$0.downloadManager.mo14749downloadmoChb0s(url2, resourceCacheFile$bidmachine_android_sdk_bd_3_7_12, Duration.m16389boximpl(configuration.getConnectionConfiguration().getDownloadRequestTimeout()));
        this.L$0 = null;
        this.label = 4;
        objM14730awaitDownloadTask0E7RQCE = this.this$0.m14730awaitDownloadTask0E7RQCE(downloadTaskMo14749downloadmoChb0s, new AnonymousClass2(this.this$0, remoteMediaFileInfo2, null), this);
    }

    /* JADX INFO: renamed from: io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: MediaFileCacheManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "downloadData", "Lio/bidmachine/util/download/DownloadManager$DownloadData;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFileInternal$2$2", f = "MediaFileCacheManager.kt", i = {0}, l = {252}, m = "invokeSuspend", n = {"downloadData"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<DownloadManager.DownloadData, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaFileCacheManager.RemoteMediaFileInfo $remoteMediaFile;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MediaFileCacheManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MediaFileCacheManager mediaFileCacheManager, MediaFileCacheManager.RemoteMediaFileInfo remoteMediaFileInfo, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = mediaFileCacheManager;
            this.$remoteMediaFile = remoteMediaFileInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$remoteMediaFile, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(DownloadManager.DownloadData downloadData, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(downloadData, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object mediaFileMetadata;
            DownloadManager.DownloadData downloadData;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DownloadManager.DownloadData downloadData2 = (DownloadManager.DownloadData) this.L$0;
                this.L$0 = downloadData2;
                this.label = 1;
                mediaFileMetadata = this.this$0.getMediaFileMetadataManager().getMediaFileMetadata(downloadData2.getOutput(), this);
                if (mediaFileMetadata == coroutine_suspended) {
                    return coroutine_suspended;
                }
                downloadData = downloadData2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                downloadData = (DownloadManager.DownloadData) this.L$0;
                ResultKt.throwOnFailure(obj);
                mediaFileMetadata = obj;
            }
            MediaFileMetadata mediaFileMetadata2 = (MediaFileMetadata) mediaFileMetadata;
            if (mediaFileMetadata2 == null) {
                return Unit.INSTANCE;
            }
            String mimeType = mediaFileMetadata2.getMimeType();
            if (!MimeTypes.INSTANCE.isVisual(mimeType)) {
                mimeType = MimeTypes.INSTANCE.isVisual(this.$remoteMediaFile.getContentType()) ? this.$remoteMediaFile.getContentType() : MimeTypes.INSTANCE.getMimeTypeFromContent(downloadData.getOutput());
            }
            this.this$0.getMediaFileMetadataManager().saveMediaFileMetadata(MediaFileMetadata.m14741copy77cDFVw$default(mediaFileMetadata2, null, mimeType, 0L, 0L, this.$remoteMediaFile.m14740getPingTimeUwyO8pc(), downloadData.m14758getExecutionTimeUwyO8pc(), null, null, 205, null));
            return Unit.INSTANCE;
        }
    }
}
