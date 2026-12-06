package io.ktor.client.plugins.sse;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.util.reflect.TypeInfo;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: builders.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.sse.BuildersKt$processSession$2", f = "builders.kt", i = {0, 1, 1}, l = {1121, 1124, 1136, 1136}, m = "invokeSuspend", n = {"this_$iv", "this_$iv", "response$iv"}, s = {"L$0", "L$0", "L$2"})
public final class BuildersKt$processSession$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CompletableDeferred<T> $sessionDeferred;
    final /* synthetic */ HttpStatement $statement;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildersKt$processSession$2(HttpStatement httpStatement, CompletableDeferred<T> completableDeferred, Continuation<? super BuildersKt$processSession$2> continuation) {
        super(2, continuation);
        this.$statement = httpStatement;
        this.$sessionDeferred = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BuildersKt$processSession$2(this.$statement, this.$sessionDeferred, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BuildersKt$processSession$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:(1:64)|(1:(1:(1:(1:(2:8|9)(3:10|11|67))(4:13|14|58|59))(8:16|62|17|42|43|(2:45|49)|58|59))(2:21|22))(4:26|27|28|(2:30|49)(1:31))|32|65|33|34|60|35|38|(6:41|42|43|(0)|58|59)|49) */
    /* JADX WARN: Can't wrap try/catch for region: R(11:64|(1:(1:(1:(1:(2:8|9)(3:10|11|67))(4:13|14|58|59))(8:16|62|17|42|43|(2:45|49)|58|59))(2:21|22))(4:26|27|28|(2:30|49)(1:31))|32|65|33|34|60|35|38|(6:41|42|43|(0)|58|59)|49) */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0081, code lost:
    
        r11 = (kotlin.reflect.KType) null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b9, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CompletableDeferred completableDeferred;
        HttpStatement httpStatement;
        HttpResponse httpResponse;
        HttpResponse httpResponse2;
        CompletableDeferred completableDeferred2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                } catch (Throwable th) {
                    this.$sessionDeferred.completeExceptionally(BuildersKt.mapToSSEException(null, th));
                }
            } catch (CancellationException e) {
                this.$sessionDeferred.cancel(e);
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HttpStatement httpStatement2 = this.$statement;
                completableDeferred = this.$sessionDeferred;
                this.L$0 = httpStatement2;
                this.L$1 = completableDeferred;
                this.label = 1;
                Object objFetchStreamingResponse = httpStatement2.fetchStreamingResponse(this);
                if (objFetchStreamingResponse == coroutine_suspended) {
                    return coroutine_suspended;
                }
                httpStatement = httpStatement2;
                obj = objFetchStreamingResponse;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th2 = (Throwable) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        throw th2;
                    }
                    httpResponse2 = (HttpResponse) this.L$2;
                    completableDeferred2 = (CompletableDeferred) this.L$1;
                    httpStatement = (HttpStatement) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Intrinsics.reifiedOperationMarker(1, "T");
                        BuildersKt$processSession$2 buildersKt$processSession$2 = this;
                        completableDeferred2.complete(obj);
                        this.L$0 = Unit.INSTANCE;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                    } catch (Throwable th3) {
                        HttpResponse httpResponse3 = httpResponse2;
                        th = th3;
                        httpResponse = httpResponse3;
                        this.L$0 = th;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                        if (httpStatement.cleanup(httpResponse, this) != coroutine_suspended) {
                            throw th;
                        }
                    }
                    if (httpStatement.cleanup(httpResponse2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                completableDeferred = (CompletableDeferred) this.L$1;
                httpStatement = (HttpStatement) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            httpResponse = (HttpResponse) obj;
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.reifiedOperationMarker(4, "T");
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
            Intrinsics.reifiedOperationMarker(6, "T");
            TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, null);
            this.L$0 = httpStatement;
            this.L$1 = completableDeferred;
            this.L$2 = httpResponse;
            this.label = 2;
            Object objBodyNullable = call.bodyNullable(typeInfo, this);
            if (objBodyNullable != coroutine_suspended) {
                CompletableDeferred completableDeferred3 = completableDeferred;
                httpResponse2 = httpResponse;
                obj = objBodyNullable;
                completableDeferred2 = completableDeferred3;
                Intrinsics.reifiedOperationMarker(1, "T");
                BuildersKt$processSession$2 buildersKt$processSession$22 = this;
                completableDeferred2.complete(obj);
                this.L$0 = Unit.INSTANCE;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 3;
                if (httpStatement.cleanup(httpResponse2, this) == coroutine_suspended) {
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (CancellationException e2) {
            throw ExceptionUtilsJvmKt.unwrapCancellationException(e2);
        }
    }
}
