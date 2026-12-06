package io.bidmachine.util.download;

import io.bidmachine.util.download.DownloadManager;
import io.bidmachine.util.download.DownloadManagerImpl;
import java.io.File;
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

/* JADX INFO: compiled from: DownloadManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lio/bidmachine/util/download/DownloadManager$DownloadData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "io.bidmachine.util.download.DownloadManagerImpl$runDownload$1", f = "DownloadManagerImpl.kt", i = {}, l = {118, 120}, m = "invokeSuspend", n = {}, s = {})
final class DownloadManagerImpl$runDownload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends DownloadManager.DownloadData>>, Object> {
    final /* synthetic */ DownloadManagerImpl.DownloadKey $downloadKey;
    final /* synthetic */ File $outputFile;
    final /* synthetic */ Duration $timeout;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$runDownload$1(DownloadManagerImpl downloadManagerImpl, String str, File file, Duration duration, DownloadManagerImpl.DownloadKey downloadKey, Continuation<? super DownloadManagerImpl$runDownload$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadManagerImpl;
        this.$url = str;
        this.$outputFile = file;
        this.$timeout = duration;
        this.$downloadKey = downloadKey;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadManagerImpl$runDownload$1(this.this$0, this.$url, this.$outputFile, this.$timeout, this.$downloadKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends DownloadManager.DownloadData>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<DownloadManager.DownloadData>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<DownloadManager.DownloadData>> continuation) {
        return ((DownloadManagerImpl$runDownload$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        if (r7 == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objMo14760getWS52aQU;
        Object objM15024constructorimpl;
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
            objMo14760getWS52aQU = ((Result) obj).getValue();
            DownloadManager.DownloadData downloadData = (DownloadManager.DownloadData) (Result.m15030isFailureimpl(objMo14760getWS52aQU) ? null : objMo14760getWS52aQU);
            Object obj2 = this.this$0.activeDownloadsLock;
            DownloadManagerImpl downloadManagerImpl = this.this$0;
            DownloadManagerImpl.DownloadKey downloadKey = this.$downloadKey;
            synchronized (obj2) {
            }
            if (downloadData != null) {
                Result.Companion companion = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(downloadData);
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(new Exception("Failed to download content from url (" + this.$url + ')', Result.m15027exceptionOrNullimpl(objMo14760getWS52aQU))));
            }
            return Result.m15023boximpl(objM15024constructorimpl);
        }
        ResultKt.throwOnFailure(obj);
        this.label = 2;
        objMo14760getWS52aQU = this.this$0.getContentFetcher().mo14760getWS52aQU(this.$url, this.$outputFile, this.$timeout, this);
    }
}
