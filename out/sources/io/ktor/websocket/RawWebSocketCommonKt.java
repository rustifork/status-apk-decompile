package io.ktor.websocket;

import androidx.collection.SieveCacheKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.solver.widgets.Optimizer;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.core.MemoryKt;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.io.Buffer;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;

/* JADX INFO: compiled from: RawWebSocketCommon.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a$\u0010\u000b\u001a\u00020\n*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0087@¢\u0006\u0004\b\u000b\u0010\f\u001a$\u0010\u0011\u001a\u00020\u0006*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0001H\u0087@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lkotlinx/io/Source;", "", "maskKey", "mask", "(Lkotlinx/io/Source;I)Lkotlinx/io/Source;", "Lio/ktor/utils/io/ByteWriteChannel;", "Lio/ktor/websocket/Frame;", TypedValues.AttributesType.S_FRAME, "", "masking", "", "writeFrame", "(Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/websocket/Frame;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteReadChannel;", "", "maxFrameSize", "lastOpcode", "readFrame", "(Lio/ktor/utils/io/ByteReadChannel;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-websockets"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RawWebSocketCommonKt {

    /* JADX INFO: renamed from: io.ktor.websocket.RawWebSocketCommonKt$readFrame$1, reason: invalid class name */
    /* JADX INFO: compiled from: RawWebSocketCommon.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.RawWebSocketCommonKt", f = "RawWebSocketCommon.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5}, l = {226, 227, 246, 247, 255, Optimizer.OPTIMIZATION_STANDARD}, m = "readFrame", n = {"$this$readFrame", "maxFrameSize", "lastOpcode", "$this$readFrame", "maxFrameSize", "lastOpcode", "flagsAndOpcode", "$this$readFrame", "frameType", "maxFrameSize", "flagsAndOpcode", "maskAndLength", "fin", "$this$readFrame", "frameType", "maxFrameSize", "flagsAndOpcode", "maskAndLength", "fin", "$this$readFrame", "frameType", "maxFrameSize", "flagsAndOpcode", "fin", "length", "frameType", "flagsAndOpcode", "fin", "maskKey"}, s = {"L$0", "J$0", "I$0", "L$0", "J$0", "I$0", "B$0", "L$0", "L$1", "J$0", "B$0", "B$1", "I$0", "L$0", "L$1", "J$0", "B$0", "B$1", "I$0", "L$0", "L$1", "J$0", "B$0", "I$0", "J$1", "L$0", "B$0", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        byte B$0;
        byte B$1;
        int I$0;
        int I$1;
        long J$0;
        long J$1;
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
            return RawWebSocketCommonKt.readFrame(null, 0L, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.RawWebSocketCommonKt$writeFrame$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RawWebSocketCommon.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.websocket.RawWebSocketCommonKt", f = "RawWebSocketCommon.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {183, 193, 196, 197, 205, 211}, m = "writeFrame", n = {"$this$writeFrame", TypedValues.AttributesType.S_FRAME, "masking", "length", "$this$writeFrame", TypedValues.AttributesType.S_FRAME, "masking", "length", "formattedLength", "$this$writeFrame", TypedValues.AttributesType.S_FRAME, "masking", "$this$writeFrame", TypedValues.AttributesType.S_FRAME, "masking", "$this$writeFrame", "data", "maskKey"}, s = {"L$0", "L$1", "Z$0", "I$0", "L$0", "L$1", "Z$0", "I$0", "I$1", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "I$0"})
    static final class C63721 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C63721(Continuation<? super C63721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RawWebSocketCommonKt.writeFrame(null, null, false, this);
        }
    }

    private static final Source mask(final Source source, final int i) {
        return (Source) MemoryKt.withMemory(4, new Function1() { // from class: io.ktor.websocket.RawWebSocketCommonKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RawWebSocketCommonKt.mask$lambda$2(i, source, (byte[]) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Source mask$lambda$2(int i, Source source, byte[] maskMemory) {
        Intrinsics.checkNotNullParameter(maskMemory, "maskMemory");
        MemoryKt.storeIntAt(maskMemory, 0, i);
        Buffer buffer = new Buffer();
        Buffer buffer2 = buffer;
        int remaining = (int) ByteReadPacketKt.getRemaining(source);
        for (int i2 = 0; i2 < remaining; i2++) {
            buffer2.writeByte((byte) (source.readByte() ^ maskMemory[i2 % 4]));
        }
        return buffer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0110, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeLong(r6, r13, r0) == r1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0121, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeShort(r6, (short) r13, r0) == r1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0124, code lost:
    
        r12 = r14;
        r13 = r2;
        r14 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015d, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writePacket(r6, r13, r0) == r1) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object writeFrame(ByteWriteChannel byteWriteChannel, Frame frame, boolean z, Continuation<? super Unit> continuation) {
        C63721 c63721;
        Frame frame2;
        int i;
        boolean z2;
        int i2;
        int i3;
        ByteWriteChannel byteWriteChannel2;
        int i4;
        Frame frame3;
        boolean z3;
        Source sourceByteReadPacket$default;
        int iNextInt;
        ByteWriteChannel byteWriteChannel3;
        if (continuation instanceof C63721) {
            c63721 = (C63721) continuation;
            if ((c63721.label & Integer.MIN_VALUE) != 0) {
                c63721.label -= Integer.MIN_VALUE;
            } else {
                c63721 = new C63721(continuation);
            }
        }
        Object obj = c63721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c63721.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                int length = frame.getData().length;
                byte opcode = (byte) ((frame.getFin() ? 128 : 0) | (frame.getRsv1() ? 64 : 0) | (frame.getRsv2() ? 32 : 0) | (frame.getRsv3() ? 16 : 0) | frame.getFrameType().getOpcode());
                c63721.L$0 = byteWriteChannel;
                c63721.L$1 = frame;
                c63721.Z$0 = z;
                c63721.I$0 = length;
                c63721.label = 1;
                if (ByteWriteChannelOperationsKt.writeByte(byteWriteChannel, opcode, c63721) != coroutine_suspended) {
                    frame2 = frame;
                    i = length;
                    z2 = z;
                    i2 = i >= 126 ? i : i <= 65535 ? 126 : 127;
                    i3 = z2 ? 128 : 0;
                    c63721.L$0 = byteWriteChannel;
                    c63721.L$1 = frame2;
                    c63721.Z$0 = z2;
                    c63721.I$0 = i;
                    c63721.I$1 = i2;
                    c63721.label = 2;
                    if (ByteWriteChannelOperationsKt.writeByte(byteWriteChannel, (byte) (i3 | i2), c63721) != coroutine_suspended) {
                        byteWriteChannel2 = byteWriteChannel;
                        i4 = i2;
                        frame3 = frame2;
                        z3 = z2;
                        if (i4 != 126) {
                            c63721.L$0 = byteWriteChannel2;
                            c63721.L$1 = frame3;
                            c63721.Z$0 = z3;
                            c63721.label = 3;
                        } else if (i4 == 127) {
                            c63721.L$0 = byteWriteChannel2;
                            c63721.L$1 = frame3;
                            c63721.Z$0 = z3;
                            c63721.label = 4;
                        } else {
                            sourceByteReadPacket$default = ByteReadPacketKt.ByteReadPacket$default(frame3.getData(), 0, 0, 6, null);
                            if (!z3) {
                                iNextInt = Random.INSTANCE.nextInt();
                                c63721.L$0 = byteWriteChannel2;
                                c63721.L$1 = sourceByteReadPacket$default;
                                c63721.I$0 = iNextInt;
                                c63721.label = 5;
                                if (ByteWriteChannelOperationsKt.writeInt(byteWriteChannel2, iNextInt, c63721) != coroutine_suspended) {
                                    byteWriteChannel3 = byteWriteChannel2;
                                    sourceByteReadPacket$default = mask(sourceByteReadPacket$default, iNextInt);
                                    byteWriteChannel2 = byteWriteChannel3;
                                    c63721.L$0 = null;
                                    c63721.L$1 = null;
                                    c63721.label = 6;
                                }
                            } else {
                                if (z3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                c63721.L$0 = null;
                                c63721.L$1 = null;
                                c63721.label = 6;
                            }
                        }
                        frame3 = frame;
                        byteWriteChannel2 = byteWriteChannel;
                        z3 = z;
                        sourceByteReadPacket$default = ByteReadPacketKt.ByteReadPacket$default(frame3.getData(), 0, 0, 6, null);
                        if (!z3) {
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 1:
                int i5 = c63721.I$0;
                boolean z4 = c63721.Z$0;
                Frame frame4 = (Frame) c63721.L$1;
                ByteWriteChannel byteWriteChannel4 = (ByteWriteChannel) c63721.L$0;
                ResultKt.throwOnFailure(obj);
                z2 = z4;
                frame2 = frame4;
                i = i5;
                byteWriteChannel = byteWriteChannel4;
                if (i >= 126) {
                }
                if (z2) {
                }
                c63721.L$0 = byteWriteChannel;
                c63721.L$1 = frame2;
                c63721.Z$0 = z2;
                c63721.I$0 = i;
                c63721.I$1 = i2;
                c63721.label = 2;
                if (ByteWriteChannelOperationsKt.writeByte(byteWriteChannel, (byte) (i3 | i2), c63721) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                i4 = c63721.I$1;
                i = c63721.I$0;
                z3 = c63721.Z$0;
                frame3 = (Frame) c63721.L$1;
                byteWriteChannel2 = (ByteWriteChannel) c63721.L$0;
                ResultKt.throwOnFailure(obj);
                if (i4 != 126) {
                }
                frame3 = frame;
                byteWriteChannel2 = byteWriteChannel;
                z3 = z;
                sourceByteReadPacket$default = ByteReadPacketKt.ByteReadPacket$default(frame3.getData(), 0, 0, 6, null);
                if (!z3) {
                }
                break;
            case 3:
            case 4:
                boolean z5 = c63721.Z$0;
                Frame frame5 = (Frame) c63721.L$1;
                ByteWriteChannel byteWriteChannel5 = (ByteWriteChannel) c63721.L$0;
                ResultKt.throwOnFailure(obj);
                frame3 = frame5;
                byteWriteChannel2 = byteWriteChannel5;
                z3 = z5;
                sourceByteReadPacket$default = ByteReadPacketKt.ByteReadPacket$default(frame3.getData(), 0, 0, 6, null);
                if (!z3) {
                }
                break;
            case 5:
                iNextInt = c63721.I$0;
                sourceByteReadPacket$default = (Source) c63721.L$1;
                byteWriteChannel3 = (ByteWriteChannel) c63721.L$0;
                ResultKt.throwOnFailure(obj);
                sourceByteReadPacket$default = mask(sourceByteReadPacket$default, iNextInt);
                byteWriteChannel2 = byteWriteChannel3;
                c63721.L$0 = null;
                c63721.L$1 = null;
                c63721.label = 6;
                break;
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object readFrame(ByteReadChannel byteReadChannel, long j, int i, Continuation<? super Frame> continuation) throws FrameTooBigException, ProtocolViolationException, EOFException {
        AnonymousClass1 anonymousClass1;
        long j2;
        int i2;
        Object obj;
        Object obj2;
        int i3;
        long j3;
        byte b;
        ByteReadChannel byteReadChannel2;
        byte bByteValue;
        int i4;
        FrameType frameType;
        int i5;
        byte b2;
        int i6;
        FrameType frameType2;
        ByteReadChannel byteReadChannel3;
        FrameType frameType3;
        byte b3;
        long j4;
        long j5;
        long jShortValue;
        boolean z;
        int i7;
        int i8;
        int i9;
        FrameType frameType4;
        ByteReadChannel byteReadChannel4 = byteReadChannel;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj3 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(obj3);
                anonymousClass1.L$0 = byteReadChannel4;
                j2 = j;
                anonymousClass1.J$0 = j2;
                i2 = i;
                anonymousClass1.I$0 = i2;
                anonymousClass1.label = 1;
                obj = ByteReadChannelOperationsKt.readByte(byteReadChannel4, anonymousClass1);
                if (obj != coroutine_suspended) {
                    byte bByteValue2 = ((Number) obj).byteValue();
                    anonymousClass1.L$0 = byteReadChannel4;
                    anonymousClass1.J$0 = j2;
                    anonymousClass1.I$0 = i2;
                    anonymousClass1.B$0 = bByteValue2;
                    anonymousClass1.label = 2;
                    obj2 = ByteReadChannelOperationsKt.readByte(byteReadChannel4, anonymousClass1);
                    if (obj2 != coroutine_suspended) {
                        i3 = i2;
                        obj3 = obj2;
                        j3 = j2;
                        b = bByteValue2;
                        byteReadChannel2 = byteReadChannel4;
                        bByteValue = ((Number) obj3).byteValue();
                        i4 = b & Ascii.SI;
                        if (i4 != 0 && i3 == 0) {
                            throw new ProtocolViolationException("Can't continue finished frames");
                        }
                        int i10 = i4 != 0 ? i3 : i4;
                        frameType = FrameType.INSTANCE.get(i10);
                        if (frameType != null) {
                            throw new ProtocolViolationException("Unsupported opcode: " + i10);
                        }
                        if (i4 != 0 && i3 != 0 && !frameType.getControlFrame()) {
                            throw new ProtocolViolationException("Can't start new data frame before finishing previous one");
                        }
                        i5 = (b & 128) != 0 ? 1 : 0;
                        if (frameType.getControlFrame() && i5 == 0) {
                            throw new ProtocolViolationException("control frames can't be fragmented");
                        }
                        int i11 = bByteValue & 127;
                        if (i11 == 126) {
                            anonymousClass1.L$0 = byteReadChannel2;
                            anonymousClass1.L$1 = frameType;
                            anonymousClass1.J$0 = j3;
                            anonymousClass1.B$0 = b;
                            anonymousClass1.B$1 = bByteValue;
                            anonymousClass1.I$0 = i5;
                            anonymousClass1.label = 3;
                            Object obj4 = ByteReadChannelOperationsKt.readShort(byteReadChannel2, anonymousClass1);
                            if (obj4 != coroutine_suspended) {
                                b2 = bByteValue;
                                i6 = i5;
                                obj3 = obj4;
                                frameType2 = frameType;
                                jShortValue = ((long) ((Number) obj3).shortValue()) & 65535;
                                i5 = i6;
                                bByteValue = b2;
                                b3 = b;
                                ByteReadChannel byteReadChannel5 = byteReadChannel2;
                                frameType3 = frameType2;
                                j4 = j3;
                                j5 = jShortValue;
                                byteReadChannel3 = byteReadChannel5;
                                if (!frameType3.getControlFrame()) {
                                }
                                if ((bByteValue & 128) != 0) {
                                }
                                if (!z) {
                                }
                            }
                        } else if (i11 == 127) {
                            anonymousClass1.L$0 = byteReadChannel2;
                            anonymousClass1.L$1 = frameType;
                            anonymousClass1.J$0 = j3;
                            anonymousClass1.B$0 = b;
                            anonymousClass1.B$1 = bByteValue;
                            anonymousClass1.I$0 = i5;
                            anonymousClass1.label = 4;
                            Object obj5 = ByteReadChannelOperationsKt.readLong(byteReadChannel2, anonymousClass1);
                            if (obj5 != coroutine_suspended) {
                                b2 = bByteValue;
                                i6 = i5;
                                obj3 = obj5;
                                frameType2 = frameType;
                                jShortValue = ((Number) obj3).longValue();
                                i5 = i6;
                                bByteValue = b2;
                                b3 = b;
                                ByteReadChannel byteReadChannel52 = byteReadChannel2;
                                frameType3 = frameType2;
                                j4 = j3;
                                j5 = jShortValue;
                                byteReadChannel3 = byteReadChannel52;
                                if (!frameType3.getControlFrame()) {
                                }
                                if ((bByteValue & 128) != 0) {
                                }
                                if (!z) {
                                }
                            }
                        } else {
                            long j6 = i11;
                            byteReadChannel3 = byteReadChannel2;
                            frameType3 = frameType;
                            b3 = b;
                            j4 = j3;
                            j5 = j6;
                            if (!frameType3.getControlFrame() && j5 > 125) {
                                throw new ProtocolViolationException("control frames can't be larger than 125 bytes");
                            }
                            z = (bByteValue & 128) != 0;
                            if (!z) {
                                if (z) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                i7 = -1;
                                if (j5 <= SieveCacheKt.NodeLinkMask) {
                                }
                                throw new FrameTooBigException(j5);
                            }
                            anonymousClass1.L$0 = byteReadChannel3;
                            anonymousClass1.L$1 = frameType3;
                            anonymousClass1.J$0 = j4;
                            anonymousClass1.B$0 = b3;
                            anonymousClass1.I$0 = i5;
                            anonymousClass1.J$1 = j5;
                            anonymousClass1.label = 5;
                            Object obj6 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass1);
                            if (obj6 != coroutine_suspended) {
                                int i12 = i5;
                                obj3 = obj6;
                                i8 = i12;
                                int iIntValue = ((Number) obj3).intValue();
                                i5 = i8;
                                i7 = iIntValue;
                                if (j5 <= SieveCacheKt.NodeLinkMask || j5 > j4) {
                                    throw new FrameTooBigException(j5);
                                }
                                anonymousClass1.L$0 = frameType3;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.B$0 = b3;
                                anonymousClass1.I$0 = i5;
                                anonymousClass1.I$1 = i7;
                                anonymousClass1.label = 6;
                                Object packet = ByteReadChannelOperationsKt.readPacket(byteReadChannel3, (int) j5, anonymousClass1);
                                if (packet != coroutine_suspended) {
                                    i9 = i5;
                                    obj3 = packet;
                                    frameType4 = frameType3;
                                    Source sourceMask = (Source) obj3;
                                    if (i7 != -1) {
                                        sourceMask = mask(sourceMask, i7);
                                    }
                                    return Frame.INSTANCE.byType(i9 == 0, frameType4, SourcesKt.readByteArray(sourceMask), (b3 & SignedBytes.MAX_POWER_OF_TWO) == 0, (b3 & 32) == 0, (b3 & Ascii.DLE) == 0);
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                int i13 = anonymousClass1.I$0;
                j2 = anonymousClass1.J$0;
                ByteReadChannel byteReadChannel6 = (ByteReadChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj3);
                i2 = i13;
                byteReadChannel4 = byteReadChannel6;
                obj = obj3;
                byte bByteValue22 = ((Number) obj).byteValue();
                anonymousClass1.L$0 = byteReadChannel4;
                anonymousClass1.J$0 = j2;
                anonymousClass1.I$0 = i2;
                anonymousClass1.B$0 = bByteValue22;
                anonymousClass1.label = 2;
                obj2 = ByteReadChannelOperationsKt.readByte(byteReadChannel4, anonymousClass1);
                if (obj2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                byte b4 = anonymousClass1.B$0;
                i3 = anonymousClass1.I$0;
                long j7 = anonymousClass1.J$0;
                ByteReadChannel byteReadChannel7 = (ByteReadChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj3);
                byteReadChannel2 = byteReadChannel7;
                j3 = j7;
                b = b4;
                bByteValue = ((Number) obj3).byteValue();
                i4 = b & Ascii.SI;
                if (i4 != 0) {
                }
                if (i4 != 0) {
                }
                frameType = FrameType.INSTANCE.get(i10);
                if (frameType != null) {
                }
                break;
            case 3:
                i6 = anonymousClass1.I$0;
                b2 = anonymousClass1.B$1;
                b = anonymousClass1.B$0;
                j3 = anonymousClass1.J$0;
                frameType2 = (FrameType) anonymousClass1.L$1;
                byteReadChannel2 = (ByteReadChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj3);
                jShortValue = ((long) ((Number) obj3).shortValue()) & 65535;
                i5 = i6;
                bByteValue = b2;
                b3 = b;
                ByteReadChannel byteReadChannel522 = byteReadChannel2;
                frameType3 = frameType2;
                j4 = j3;
                j5 = jShortValue;
                byteReadChannel3 = byteReadChannel522;
                if (!frameType3.getControlFrame()) {
                }
                if ((bByteValue & 128) != 0) {
                }
                if (!z) {
                }
                break;
            case 4:
                i6 = anonymousClass1.I$0;
                b2 = anonymousClass1.B$1;
                b = anonymousClass1.B$0;
                j3 = anonymousClass1.J$0;
                frameType2 = (FrameType) anonymousClass1.L$1;
                byteReadChannel2 = (ByteReadChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj3);
                jShortValue = ((Number) obj3).longValue();
                i5 = i6;
                bByteValue = b2;
                b3 = b;
                ByteReadChannel byteReadChannel5222 = byteReadChannel2;
                frameType3 = frameType2;
                j4 = j3;
                j5 = jShortValue;
                byteReadChannel3 = byteReadChannel5222;
                if (!frameType3.getControlFrame()) {
                }
                if ((bByteValue & 128) != 0) {
                }
                if (!z) {
                }
                break;
            case 5:
                j5 = anonymousClass1.J$1;
                i8 = anonymousClass1.I$0;
                b3 = anonymousClass1.B$0;
                j4 = anonymousClass1.J$0;
                frameType3 = (FrameType) anonymousClass1.L$1;
                byteReadChannel3 = (ByteReadChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj3);
                int iIntValue2 = ((Number) obj3).intValue();
                i5 = i8;
                i7 = iIntValue2;
                if (j5 <= SieveCacheKt.NodeLinkMask) {
                }
                throw new FrameTooBigException(j5);
            case 6:
                i7 = anonymousClass1.I$1;
                i9 = anonymousClass1.I$0;
                b3 = anonymousClass1.B$0;
                FrameType frameType5 = (FrameType) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj3);
                frameType4 = frameType5;
                Source sourceMask2 = (Source) obj3;
                if (i7 != -1) {
                }
                return Frame.INSTANCE.byType(i9 == 0, frameType4, SourcesKt.readByteArray(sourceMask2), (b3 & SignedBytes.MAX_POWER_OF_TWO) == 0, (b3 & 32) == 0, (b3 & Ascii.DLE) == 0);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
