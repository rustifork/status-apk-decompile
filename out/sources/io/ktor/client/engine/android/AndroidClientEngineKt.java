package io.ktor.client.engine.android;

import io.ktor.client.call.UnsupportedContentTypeException;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.jvm.javaio.WritingKt;
import java.io.Closeable;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: AndroidClientEngine.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a$\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/ktor/http/content/OutgoingContent;", "Ljava/io/OutputStream;", "stream", "Lkotlin/coroutines/CoroutineContext;", "callContext", "", "writeTo", "(Lio/ktor/http/content/OutgoingContent;Ljava/io/OutputStream;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-client-android"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AndroidClientEngineKt {

    /* JADX INFO: renamed from: io.ktor.client.engine.android.AndroidClientEngineKt$writeTo$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidClientEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.engine.android.AndroidClientEngineKt", f = "AndroidClientEngine.kt", i = {}, l = {120, 128, 134}, m = "writeTo", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidClientEngineKt.writeTo(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object writeTo(OutgoingContent outgoingContent, OutputStream outputStream, CoroutineContext coroutineContext, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        ?? r2;
        ?? r1;
        ?? r12;
        ?? r13 = outputStream;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object obj = anonymousClass12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass12.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r2 = (Closeable) r13;
                try {
                    OutputStream outputStream2 = (OutputStream) r2;
                    if (!(outgoingContent instanceof OutgoingContent.ByteArrayContent)) {
                        if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
                            ByteReadChannel from = ((OutgoingContent.ReadChannelContent) outgoingContent).readFrom();
                            anonymousClass12.L$0 = r2;
                            anonymousClass12.label = 1;
                            if (WritingKt.copyTo$default(from, outputStream2, 0L, anonymousClass12, 2, null) != coroutine_suspended) {
                                r12 = r2;
                                Unit unit = Unit.INSTANCE;
                                r13 = r12;
                            }
                        } else if (outgoingContent instanceof OutgoingContent.WriteChannelContent) {
                            ByteReadChannel channel = ByteWriteChannelOperationsKt.writer$default((CoroutineScope) GlobalScope.INSTANCE, coroutineContext, false, (Function2) new AndroidClientEngineKt$writeTo$2$channel$1(outgoingContent, null), 2, (Object) null).getChannel();
                            anonymousClass12.L$0 = r2;
                            anonymousClass12.label = 2;
                            if (WritingKt.copyTo$default(channel, outputStream2, 0L, anonymousClass12, 2, null) == coroutine_suspended) {
                            }
                        } else if (outgoingContent instanceof OutgoingContent.NoContent) {
                            Unit unit2 = Unit.INSTANCE;
                        } else {
                            if (!(outgoingContent instanceof OutgoingContent.ContentWrapper)) {
                                if (outgoingContent instanceof OutgoingContent.ProtocolUpgrade) {
                                    throw new UnsupportedContentTypeException(outgoingContent);
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            OutgoingContent delegate = ((OutgoingContent.ContentWrapper) outgoingContent).getDelegate();
                            anonymousClass12.L$0 = r2;
                            anonymousClass12.label = 3;
                            if (writeTo(delegate, r13, coroutineContext, anonymousClass12) != coroutine_suspended) {
                                r1 = r2;
                                Unit unit3 = Unit.INSTANCE;
                                r13 = r1;
                            }
                        }
                        return coroutine_suspended;
                    }
                    outputStream2.write(((OutgoingContent.ByteArrayContent) outgoingContent).getBytes());
                    Unit unit4 = Unit.INSTANCE;
                    r13 = r2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(r2, th2);
                        throw th3;
                    }
                }
            } else if (i == 1) {
                Closeable closeable = (Closeable) anonymousClass12.L$0;
                ResultKt.throwOnFailure(obj);
                r12 = closeable;
                Unit unit5 = Unit.INSTANCE;
                r13 = r12;
            } else if (i == 2) {
                Closeable closeable2 = (Closeable) anonymousClass12.L$0;
                ResultKt.throwOnFailure(obj);
                r13 = closeable2;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Closeable closeable3 = (Closeable) anonymousClass12.L$0;
                ResultKt.throwOnFailure(obj);
                r1 = closeable3;
                Unit unit32 = Unit.INSTANCE;
                r13 = r1;
            }
            Unit unit6 = Unit.INSTANCE;
            CloseableKt.closeFinally(r13, null);
            return Unit.INSTANCE;
        } catch (Throwable th4) {
            th = th4;
            r2 = r13;
        }
    }
}
