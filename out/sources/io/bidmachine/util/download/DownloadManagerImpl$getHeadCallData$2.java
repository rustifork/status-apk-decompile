package io.bidmachine.util.download;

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
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: DownloadManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lio/bidmachine/util/download/DownloadManager$CallData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "io.bidmachine.util.download.DownloadManagerImpl$getHeadCallData$2", f = "DownloadManagerImpl.kt", i = {}, l = {EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID, 78}, m = "invokeSuspend", n = {}, s = {})
final class DownloadManagerImpl$getHeadCallData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends DownloadManager.CallData>>, Object> {
    final /* synthetic */ Duration $timeout;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$getHeadCallData$2(DownloadManagerImpl downloadManagerImpl, String str, Duration duration, Continuation<? super DownloadManagerImpl$getHeadCallData$2> continuation) {
        super(2, continuation);
        this.this$0 = downloadManagerImpl;
        this.$url = str;
        this.$timeout = duration;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadManagerImpl$getHeadCallData$2(this.this$0, this.$url, this.$timeout, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends DownloadManager.CallData>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<DownloadManager.CallData>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<DownloadManager.CallData>> continuation) {
        return ((DownloadManagerImpl$getHeadCallData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        if (r6 == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objMo14761head2Ivn440;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.this$0.ensureCleanupCompleted$bidmachine_android_sdk_bd_3_7_1(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo14761head2Ivn440 = ((Result) obj).getValue();
            return Result.m15023boximpl(objMo14761head2Ivn440);
        }
        ResultKt.throwOnFailure(obj);
        this.label = 2;
        objMo14761head2Ivn440 = this.this$0.getContentFetcher().mo14761head2Ivn440(this.$url, this.$timeout, this);
    }
}
