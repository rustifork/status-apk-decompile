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
@DebugMetadata(c = "io.bidmachine.util.cache.MediaFileCacheManager", f = "MediaFileCacheManager.kt", i = {}, l = {163}, m = "getMediaFile-gIAlu-s", n = {}, s = {})
final class MediaFileCacheManager$getMediaFile$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$getMediaFile$1(MediaFileCacheManager mediaFileCacheManager, Continuation<? super MediaFileCacheManager$getMediaFile$1> continuation) {
        super(continuation);
        this.this$0 = mediaFileCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM14733getMediaFilegIAlus = this.this$0.m14733getMediaFilegIAlus((String) null, this);
        return objM14733getMediaFilegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM14733getMediaFilegIAlus : Result.m15023boximpl(objM14733getMediaFilegIAlus);
    }
}
