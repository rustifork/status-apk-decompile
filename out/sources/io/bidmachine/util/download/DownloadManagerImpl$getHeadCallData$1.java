package io.bidmachine.util.download;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DownloadManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "io.bidmachine.util.download.DownloadManagerImpl", f = "DownloadManagerImpl.kt", i = {}, l = {76}, m = "getHeadCallData-2Ivn440", n = {}, s = {})
final class DownloadManagerImpl$getHeadCallData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$getHeadCallData$1(DownloadManagerImpl downloadManagerImpl, Continuation<? super DownloadManagerImpl$getHeadCallData$1> continuation) {
        super(continuation);
        this.this$0 = downloadManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo14750getHeadCallData2Ivn440 = this.this$0.mo14750getHeadCallData2Ivn440(null, null, this);
        return objMo14750getHeadCallData2Ivn440 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo14750getHeadCallData2Ivn440 : Result.m15023boximpl(objMo14750getHeadCallData2Ivn440);
    }
}
