package io.bidmachine.util.cache;

import io.bidmachine.util.file.FileUtilsKt;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MediaFileCacheManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$getMediaFile$4", f = "MediaFileCacheManager.kt", i = {1}, l = {181, 184}, m = "invokeSuspend", n = {"result"}, s = {"L$0"})
final class MediaFileCacheManager$getMediaFile$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends File>>, Object> {
    final /* synthetic */ List<String> $mediaUrlList;
    Object L$0;
    int label;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$getMediaFile$4(MediaFileCacheManager mediaFileCacheManager, List<String> list, Continuation<? super MediaFileCacheManager$getMediaFile$4> continuation) {
        super(2, continuation);
        this.this$0 = mediaFileCacheManager;
        this.$mediaUrlList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaFileCacheManager$getMediaFile$4(this.this$0, this.$mediaUrlList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends File>> continuation) {
        return ((MediaFileCacheManager$getMediaFile$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM14732getMediaFileInternalgIAlus;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            objM14732getMediaFileInternalgIAlus = this.this$0.m14732getMediaFileInternalgIAlus(this.$mediaUrlList, this);
            if (objM14732getMediaFileInternalgIAlus != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.L$0;
            ResultKt.throwOnFailure(obj);
            objM14732getMediaFileInternalgIAlus = obj2;
            return Result.m15023boximpl(objM14732getMediaFileInternalgIAlus);
        }
        ResultKt.throwOnFailure(obj);
        objM14732getMediaFileInternalgIAlus = ((Result) obj).getValue();
        File file = (File) (Result.m15030isFailureimpl(objM14732getMediaFileInternalgIAlus) ? null : objM14732getMediaFileInternalgIAlus);
        if (file != null) {
            MediaFileCacheManager mediaFileCacheManager = this.this$0;
            if (FileUtilsKt.existsSafely(file)) {
                MediaFileMetadataManager mediaFileMetadataManager = mediaFileCacheManager.getMediaFileMetadataManager();
                this.L$0 = objM14732getMediaFileInternalgIAlus;
                this.label = 2;
                Object objTrackUsage = mediaFileMetadataManager.trackUsage(file, this);
                if (objTrackUsage != coroutine_suspended) {
                    obj2 = objM14732getMediaFileInternalgIAlus;
                    obj = objTrackUsage;
                    objM14732getMediaFileInternalgIAlus = obj2;
                }
                return coroutine_suspended;
            }
            mediaFileCacheManager.getMediaFileMetadataManager().deleteMediaFileMetadata(file);
        }
        return Result.m15023boximpl(objM14732getMediaFileInternalgIAlus);
    }
}
