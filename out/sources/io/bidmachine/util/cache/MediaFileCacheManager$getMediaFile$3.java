package io.bidmachine.util.cache;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: MediaFileCacheManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager", f = "MediaFileCacheManager.kt", i = {}, l = {180}, m = "getMediaFile-gIAlu-s", n = {}, s = {})
final class MediaFileCacheManager$getMediaFile$3 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$getMediaFile$3(MediaFileCacheManager mediaFileCacheManager, Continuation<? super MediaFileCacheManager$getMediaFile$3> continuation) {
        super(continuation);
        this.this$0 = mediaFileCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM14734getMediaFilegIAlus = this.this$0.m14734getMediaFilegIAlus((List<String>) null, this);
        return objM14734getMediaFilegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM14734getMediaFilegIAlus : Result.m15023boximpl(objM14734getMediaFilegIAlus);
    }
}
