package io.bidmachine.util.cache;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: MediaFileCacheManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager", f = "MediaFileCacheManager.kt", i = {0, 0, 1}, l = {276, 286}, m = "awaitDownloadTask-0E7RQCE", n = {"postAction", "url", "downloadData"}, s = {"L$0", "L$1", "L$0"})
final class MediaFileCacheManager$awaitDownloadTask$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$awaitDownloadTask$1(MediaFileCacheManager mediaFileCacheManager, Continuation<? super MediaFileCacheManager$awaitDownloadTask$1> continuation) {
        super(continuation);
        this.this$0 = mediaFileCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM14730awaitDownloadTask0E7RQCE = this.this$0.m14730awaitDownloadTask0E7RQCE(null, null, this);
        return objM14730awaitDownloadTask0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM14730awaitDownloadTask0E7RQCE : Result.m15023boximpl(objM14730awaitDownloadTask0E7RQCE);
    }
}
