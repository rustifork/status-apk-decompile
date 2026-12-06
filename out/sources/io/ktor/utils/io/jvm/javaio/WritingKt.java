package io.ktor.utils.io.jvm.javaio;

import io.ktor.utils.io.ByteReadChannel;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.io.BuffersJvmKt;

/* JADX INFO: compiled from: Writing.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a&\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Ljava/io/OutputStream;", "out", "", "limit", "copyTo", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/io/OutputStream;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WritingKt {

    /* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.WritingKt$copyTo$1, reason: invalid class name */
    /* JADX INFO: compiled from: Writing.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.jvm.javaio.WritingKt", f = "Writing.kt", i = {0, 0, 0}, l = {25}, m = "copyTo", n = {"$this$copyTo", "out", "result"}, s = {"L$0", "L$1", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WritingKt.copyTo(null, null, 0L, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006e -> B:25:0x0072). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0077 -> B:27:0x0078). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object copyTo(ByteReadChannel byteReadChannel, OutputStream outputStream, long j, Continuation<? super Long> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        long j2;
        ByteReadChannel byteReadChannel2;
        OutputStream outputStream2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            j2 = 0;
            if (j < 0) {
                throw new IllegalArgumentException(("Limit shouldn't be negative: " + j).toString());
            }
            byteReadChannel2 = byteReadChannel;
            outputStream2 = outputStream;
            if (!byteReadChannel2.isClosedForRead()) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = anonymousClass1.J$0;
            OutputStream outputStream3 = (OutputStream) anonymousClass1.L$1;
            ByteReadChannel byteReadChannel3 = (ByteReadChannel) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            long j4 = j3;
            byteReadChannel2 = byteReadChannel3;
            j2 = j4;
            OutputStream outputStream4 = outputStream3;
            long sizeMut = byteReadChannel2.getReadBuffer().getBufferField().getSizeMut() + j2;
            BuffersJvmKt.readTo$default(byteReadChannel2.getReadBuffer().getBufferField(), outputStream4, 0L, 2, null);
            j2 = sizeMut;
            outputStream2 = outputStream4;
            if (!byteReadChannel2.isClosedForRead()) {
                if (byteReadChannel2.getReadBuffer().exhausted()) {
                    anonymousClass1.L$0 = byteReadChannel2;
                    anonymousClass1.L$1 = outputStream2;
                    anonymousClass1.J$0 = j2;
                    anonymousClass1.label = 1;
                    if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel2, 0, anonymousClass1, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    outputStream3 = outputStream2;
                    long j5 = j2;
                    byteReadChannel3 = byteReadChannel2;
                    j3 = j5;
                    long j42 = j3;
                    byteReadChannel2 = byteReadChannel3;
                    j2 = j42;
                    OutputStream outputStream42 = outputStream3;
                    long sizeMut2 = byteReadChannel2.getReadBuffer().getBufferField().getSizeMut() + j2;
                    BuffersJvmKt.readTo$default(byteReadChannel2.getReadBuffer().getBufferField(), outputStream42, 0L, 2, null);
                    j2 = sizeMut2;
                    outputStream2 = outputStream42;
                    if (!byteReadChannel2.isClosedForRead()) {
                    }
                } else {
                    outputStream42 = outputStream2;
                    long sizeMut22 = byteReadChannel2.getReadBuffer().getBufferField().getSizeMut() + j2;
                    BuffersJvmKt.readTo$default(byteReadChannel2.getReadBuffer().getBufferField(), outputStream42, 0L, 2, null);
                    j2 = sizeMut22;
                    outputStream2 = outputStream42;
                    if (!byteReadChannel2.isClosedForRead()) {
                    }
                }
            } else {
                return Boxing.boxLong(j2);
            }
        }
    }

    public static /* synthetic */ Object copyTo$default(ByteReadChannel byteReadChannel, OutputStream outputStream, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = Long.MAX_VALUE;
        }
        return copyTo(byteReadChannel, outputStream, j, continuation);
    }
}
