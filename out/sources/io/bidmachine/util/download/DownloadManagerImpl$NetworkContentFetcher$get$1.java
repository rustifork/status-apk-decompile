package io.bidmachine.util.download;

import io.bidmachine.util.download.DownloadManagerImpl;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DownloadManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher", f = "DownloadManagerImpl.kt", i = {0, 0, 0, 0}, l = {258}, m = "get-WS52aQU", n = {"this", "url", "outputFile", "timeout"}, s = {"L$0", "L$1", "L$2", "L$3"})
final class DownloadManagerImpl$NetworkContentFetcher$get$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadManagerImpl.NetworkContentFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$NetworkContentFetcher$get$1(DownloadManagerImpl.NetworkContentFetcher networkContentFetcher, Continuation<? super DownloadManagerImpl$NetworkContentFetcher$get$1> continuation) {
        super(continuation);
        this.this$0 = networkContentFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo14760getWS52aQU = this.this$0.mo14760getWS52aQU(null, null, null, this);
        return objMo14760getWS52aQU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo14760getWS52aQU : Result.m15023boximpl(objMo14760getWS52aQU);
    }
}
