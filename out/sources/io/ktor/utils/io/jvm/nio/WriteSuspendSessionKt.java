package io.ktor.utils.io.jvm.nio;

import io.ktor.utils.io.ByteWriteChannel;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.io.Buffer;
import kotlinx.io.Segment;
import kotlinx.io.SegmentKt;
import kotlinx.io.unsafe.UnsafeBufferOperations;

/* JADX INFO: compiled from: WriteSuspendSession.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a=\u0010\b\u001a\u00020\u0004*\u00020\u00002'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0087@¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\r\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0086H¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/ktor/utils/io/ByteWriteChannel;", "Lkotlin/Function2;", "Lio/ktor/utils/io/jvm/nio/WriteSuspendSession;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "writeSuspendSession", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Ljava/nio/ByteBuffer;", "", "writeWhile", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WriteSuspendSessionKt {

    /* JADX INFO: renamed from: io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt$writeSuspendSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: WriteSuspendSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt", f = "WriteSuspendSession.kt", i = {0}, l = {43, 45, 45}, m = "writeSuspendSession", n = {"$this$writeSuspendSession"}, s = {"L$0"})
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
            return WriteSuspendSessionKt.writeSuspendSession(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt$writeWhile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WriteSuspendSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @DebugMetadata(c = "io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt", f = "WriteSuspendSession.kt", i = {0, 0, 0}, l = {59}, m = "writeWhile", n = {"$this$writeWhile", "block", "done"}, s = {"L$0", "L$1", "L$2"})
    static final class C63661 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C63661(Continuation<? super C63661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WriteSuspendSessionKt.writeWhile(null, null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        if (r7 == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Type inference failed for: r7v0, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    @Deprecated(level = DeprecationLevel.WARNING, message = "writeSuspendSession deprecated, use writeWhile instead", replaceWith = @ReplaceWith(expression = "writeWhile { buffer -> }", imports = {}))
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object writeSuspendSession(ByteWriteChannel byteWriteChannel, Function2<? super WriteSuspendSession, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ?? r7;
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
        try {
        } catch (Throwable th) {
            anonymousClass1.L$0 = th;
            anonymousClass1.label = 3;
            if (byteWriteChannel.flush(anonymousClass1) != coroutine_suspended) {
                throw th;
            }
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WriteSuspendSession writeSuspendSession = new WriteSuspendSession(byteWriteChannel);
            anonymousClass1.L$0 = byteWriteChannel;
            anonymousClass1.label = 1;
            r7 = byteWriteChannel;
            if (function2.invoke(writeSuspendSession, anonymousClass1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Throwable th2 = (Throwable) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            throw th2;
        }
        ByteWriteChannel byteWriteChannel2 = (ByteWriteChannel) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        r7 = byteWriteChannel2;
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        byteWriteChannel = r7.flush(anonymousClass1);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object writeWhile(ByteWriteChannel byteWriteChannel, Function1<? super ByteBuffer, Boolean> function1, Continuation<? super Unit> continuation) {
        C63661 c63661;
        ByteWriteChannel byteWriteChannel2;
        Ref.BooleanRef booleanRef;
        Function1<? super ByteBuffer, Boolean> function12;
        if (continuation instanceof C63661) {
            c63661 = (C63661) continuation;
            if ((c63661.label & Integer.MIN_VALUE) != 0) {
                c63661.label -= Integer.MIN_VALUE;
            } else {
                c63661 = new C63661(continuation);
            }
        }
        Object obj = c63661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63661.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            byteWriteChannel2 = byteWriteChannel;
            booleanRef = new Ref.BooleanRef();
            function12 = function1;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) c63661.L$2;
            Function1<? super ByteBuffer, Boolean> function13 = (Function1) c63661.L$1;
            ByteWriteChannel byteWriteChannel3 = (ByteWriteChannel) c63661.L$0;
            ResultKt.throwOnFailure(obj);
            function12 = function13;
            byteWriteChannel2 = byteWriteChannel3;
        }
        while (!booleanRef.element) {
            UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.INSTANCE;
            Buffer bufferField = byteWriteChannel2.getWriteBuffer().getBufferField();
            Segment segmentWritableSegment = bufferField.writableSegment(1);
            byte[] bArrDataAsByteArray = segmentWritableSegment.dataAsByteArray(false);
            int limit = segmentWritableSegment.getLimit();
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDataAsByteArray, limit, bArrDataAsByteArray.length - limit);
            Intrinsics.checkNotNull(byteBufferWrap);
            booleanRef.element = !function12.invoke(byteBufferWrap).booleanValue();
            int iPosition = byteBufferWrap.position() - limit;
            if (iPosition == 1) {
                segmentWritableSegment.writeBackData(bArrDataAsByteArray, iPosition);
                segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iPosition);
                bufferField.setSizeMut(bufferField.getSizeMut() + ((long) iPosition));
            } else {
                if (iPosition < 0 || iPosition > segmentWritableSegment.getRemainingCapacity()) {
                    throw new IllegalStateException(("Invalid number of bytes written: " + iPosition + ". Should be in 0.." + segmentWritableSegment.getRemainingCapacity()).toString());
                }
                if (iPosition != 0) {
                    segmentWritableSegment.writeBackData(bArrDataAsByteArray, iPosition);
                    segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iPosition);
                    bufferField.setSizeMut(bufferField.getSizeMut() + ((long) iPosition));
                } else if (SegmentKt.isEmpty(segmentWritableSegment)) {
                    bufferField.recycleTail();
                }
            }
            c63661.L$0 = byteWriteChannel2;
            c63661.L$1 = function12;
            c63661.L$2 = booleanRef;
            c63661.label = 1;
            if (byteWriteChannel2.flush(c63661) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    private static final Object writeWhile$$forInline(ByteWriteChannel byteWriteChannel, Function1<? super ByteBuffer, Boolean> function1, Continuation<? super Unit> continuation) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        while (!booleanRef.element) {
            UnsafeBufferOperations unsafeBufferOperations = UnsafeBufferOperations.INSTANCE;
            Buffer bufferField = byteWriteChannel.getWriteBuffer().getBufferField();
            Segment segmentWritableSegment = bufferField.writableSegment(1);
            byte[] bArrDataAsByteArray = segmentWritableSegment.dataAsByteArray(false);
            Integer numValueOf = Integer.valueOf(segmentWritableSegment.getLimit());
            int iIntValue = Integer.valueOf(bArrDataAsByteArray.length).intValue();
            int iIntValue2 = numValueOf.intValue();
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDataAsByteArray, iIntValue2, iIntValue - iIntValue2);
            Intrinsics.checkNotNull(byteBufferWrap);
            booleanRef.element = !function1.invoke(byteBufferWrap).booleanValue();
            int iIntValue3 = Integer.valueOf(byteBufferWrap.position() - iIntValue2).intValue();
            if (iIntValue3 == 1) {
                segmentWritableSegment.writeBackData(bArrDataAsByteArray, iIntValue3);
                segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iIntValue3);
                bufferField.setSizeMut(bufferField.getSizeMut() + ((long) iIntValue3));
            } else {
                if (iIntValue3 < 0 || iIntValue3 > segmentWritableSegment.getRemainingCapacity()) {
                    throw new IllegalStateException(("Invalid number of bytes written: " + iIntValue3 + ". Should be in 0.." + segmentWritableSegment.getRemainingCapacity()).toString());
                }
                if (iIntValue3 != 0) {
                    segmentWritableSegment.writeBackData(bArrDataAsByteArray, iIntValue3);
                    segmentWritableSegment.setLimit(segmentWritableSegment.getLimit() + iIntValue3);
                    bufferField.setSizeMut(bufferField.getSizeMut() + ((long) iIntValue3));
                } else if (SegmentKt.isEmpty(segmentWritableSegment)) {
                    bufferField.recycleTail();
                }
            }
            byteWriteChannel.flush(continuation);
        }
        return Unit.INSTANCE;
    }
}
