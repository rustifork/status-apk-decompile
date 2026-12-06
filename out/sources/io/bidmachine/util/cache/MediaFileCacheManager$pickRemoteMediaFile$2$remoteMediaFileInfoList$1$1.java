package io.bidmachine.util.cache;

import io.bidmachine.util.download.DownloadManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MediaFileCacheManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lio/bidmachine/util/download/DownloadManager$CallData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1", f = "MediaFileCacheManager.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
final class MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends DownloadManager.CallData>>, Object> {
    final /* synthetic */ long $headRequestTimeout;
    final /* synthetic */ String $mediaUrl;
    int label;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1(MediaFileCacheManager mediaFileCacheManager, String str, long j, Continuation<? super MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaFileCacheManager;
        this.$mediaUrl = str;
        this.$headRequestTimeout = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1(this.this$0, this.$mediaUrl, this.$headRequestTimeout, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends DownloadManager.CallData>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<DownloadManager.CallData>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<DownloadManager.CallData>> continuation) {
        return ((MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objMo14750getHeadCallData2Ivn440;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            objMo14750getHeadCallData2Ivn440 = this.this$0.downloadManager.mo14750getHeadCallData2Ivn440(this.$mediaUrl, Duration.m16389boximpl(this.$headRequestTimeout), this);
            if (objMo14750getHeadCallData2Ivn440 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo14750getHeadCallData2Ivn440 = ((Result) obj).getValue();
        }
        return Result.m15023boximpl(objMo14750getHeadCallData2Ivn440);
    }
}
