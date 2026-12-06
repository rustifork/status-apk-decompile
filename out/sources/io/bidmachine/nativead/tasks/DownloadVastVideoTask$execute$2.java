package io.bidmachine.nativead.tasks;

import android.net.Uri;
import io.bidmachine.nativead.tasks.DownloadVideoTask;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
final class DownloadVastVideoTask$execute$2 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f10887a;
    int b;
    final /* synthetic */ DownloadVastVideoTask c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadVastVideoTask$execute$2(DownloadVastVideoTask downloadVastVideoTask, Continuation continuation) {
        super(2, continuation);
        this.c = downloadVastVideoTask;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DownloadVastVideoTask$execute$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DownloadVastVideoTask$execute$2(this.c, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM14670executeIoAF18A;
        Pair pair;
        Object objM15024constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.b;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object objM14668getVideoUrld1pmJ48 = this.c.m14668getVideoUrld1pmJ48();
            Pair pair2 = (Pair) (Result.m15030isFailureimpl(objM14668getVideoUrld1pmJ48) ? null : objM14668getVideoUrld1pmJ48);
            if (pair2 == null) {
                Result.Companion companion = Result.INSTANCE;
                Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM14668getVideoUrld1pmJ48);
                if (thM15027exceptionOrNullimpl == null) {
                    thM15027exceptionOrNullimpl = new Exception("Unknown error");
                }
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(thM15027exceptionOrNullimpl));
                return Result.m15023boximpl(objM15024constructorimpl);
            }
            DownloadVideoTask downloadVideoTask = new DownloadVideoTask(this.c.assetsHolder, this.c.repository, new DownloadVideoTask.OnLoadedListener() { // from class: io.bidmachine.nativead.tasks.DownloadVastVideoTask$execute$2$emptyListener$1
            }, (String) pair2.getFirst(), this.c.dispatchers);
            this.f10887a = pair2;
            this.b = 1;
            objM14670executeIoAF18A = downloadVideoTask.m14670executeIoAF18A(this);
            if (objM14670executeIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
            pair = pair2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pair = (Pair) this.f10887a;
            ResultKt.throwOnFailure(obj);
            objM14670executeIoAF18A = ((Result) obj).getValue();
        }
        Uri uri = (Uri) (Result.m15030isFailureimpl(objM14670executeIoAF18A) ? null : objM14670executeIoAF18A);
        if (uri != null) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(new Pair(uri, pair.getSecond()));
        } else {
            Result.Companion companion3 = Result.INSTANCE;
            Throwable thM15027exceptionOrNullimpl2 = Result.m15027exceptionOrNullimpl(objM14670executeIoAF18A);
            if (thM15027exceptionOrNullimpl2 == null) {
                thM15027exceptionOrNullimpl2 = new Exception("Unknown error");
            }
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(thM15027exceptionOrNullimpl2));
        }
        return Result.m15023boximpl(objM15024constructorimpl);
    }
}
