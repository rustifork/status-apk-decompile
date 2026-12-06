package io.ktor.utils.io;

import com.appsflyer.AppsFlyerProperties;
import io.bidmachine.displays.NativePlacementBuilder;
import io.ktor.utils.io.ByteReadChannel;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.io.Buffer;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import kotlinx.io.bytestring.ByteString;
import kotlinx.io.bytestring.ByteStringKt;

/* JADX INFO: compiled from: ByteChannelScanner.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0080@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010!R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lio/ktor/utils/io/ByteChannelScanner;", "", "Lio/ktor/utils/io/ByteReadChannel;", AppsFlyerProperties.CHANNEL, "Lkotlinx/io/bytestring/ByteString;", "matchString", "Lio/ktor/utils/io/ByteWriteChannel;", "writeChannel", "", "limit", "<init>", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlinx/io/bytestring/ByteString;Lio/ktor/utils/io/ByteWriteChannel;J)V", "", "ignoreMissing", "findNext$ktor_io", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findNext", "", "buildPartialMatchTable", "()[I", "", "advanceToNextPotentialMatch", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkFullMatch", "extra", "checkBounds", "(J)V", "", "toSingleLineString", "(Lkotlinx/io/bytestring/ByteString;)Ljava/lang/String;", "Lio/ktor/utils/io/ByteReadChannel;", "Lkotlinx/io/bytestring/ByteString;", "Lio/ktor/utils/io/ByteWriteChannel;", "J", "Lkotlinx/io/Source;", "input", "Lkotlinx/io/Source;", "partialMatchTable", "[I", "Lkotlinx/io/Buffer;", "partialMatchBuffer", "Lkotlinx/io/Buffer;", "bytesRead", "", "matchIndex", "I", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ByteChannelScanner {
    private long bytesRead;
    private final ByteReadChannel channel;
    private final Source input;
    private final long limit;
    private int matchIndex;
    private final ByteString matchString;
    private final Buffer partialMatchBuffer;
    private final int[] partialMatchTable;
    private final ByteWriteChannel writeChannel;

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteChannelScanner$advanceToNextPotentialMatch$1, reason: invalid class name */
    /* JADX INFO: compiled from: ByteChannelScanner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteChannelScanner", f = "ByteChannelScanner.kt", i = {}, l = {99, 105, 110}, m = "advanceToNextPotentialMatch", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteChannelScanner.this.advanceToNextPotentialMatch(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteChannelScanner$checkFullMatch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteChannelScanner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.utils.io.ByteChannelScanner", f = "ByteChannelScanner.kt", i = {}, l = {NativePlacementBuilder.ICON_ASSET_ID, 142}, m = "checkFullMatch", n = {}, s = {})
    static final class C63331 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C63331(Continuation<? super C63331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ByteChannelScanner.this.checkFullMatch(this);
        }
    }

    public ByteChannelScanner(ByteReadChannel channel, ByteString matchString, ByteWriteChannel writeChannel, long j) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(matchString, "matchString");
        Intrinsics.checkNotNullParameter(writeChannel, "writeChannel");
        this.channel = channel;
        this.matchString = matchString;
        this.writeChannel = writeChannel;
        this.limit = j;
        if (matchString.getSize() <= 0) {
            throw new IllegalArgumentException("Empty match string not permitted for scanning".toString());
        }
        this.input = channel.getReadBuffer();
        this.partialMatchTable = buildPartialMatchTable();
        this.partialMatchBuffer = new Buffer();
    }

    public /* synthetic */ ByteChannelScanner(ByteReadChannel byteReadChannel, ByteString byteString, ByteWriteChannel byteWriteChannel, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteReadChannel, byteString, byteWriteChannel, (i & 8) != 0 ? Long.MAX_VALUE : j);
    }

    public static /* synthetic */ Object findNext$ktor_io$default(ByteChannelScanner byteChannelScanner, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return byteChannelScanner.findNext$ktor_io(z, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0093, code lost:
    
        if (r10.flush(r0) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d1, code lost:
    
        if (r11 != r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00be A[PHI: r10
      0x00be: PHI (r10v2 boolean) = (r10v3 boolean), (r10v9 boolean) binds: [B:27:0x0073, B:22:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d1 -> B:43:0x00d4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object findNext$ktor_io(boolean z, Continuation<? super Long> continuation) throws IOException {
        ByteChannelScanner$findNext$1 byteChannelScanner$findNext$1;
        if (continuation instanceof ByteChannelScanner$findNext$1) {
            byteChannelScanner$findNext$1 = (ByteChannelScanner$findNext$1) continuation;
            if ((byteChannelScanner$findNext$1.label & Integer.MIN_VALUE) != 0) {
                byteChannelScanner$findNext$1.label -= Integer.MIN_VALUE;
            } else {
                byteChannelScanner$findNext$1 = new ByteChannelScanner$findNext$1(this, continuation);
            }
        }
        Object objCheckFullMatch = byteChannelScanner$findNext$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = byteChannelScanner$findNext$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCheckFullMatch);
            this.bytesRead = 0L;
            if (!this.input.exhausted()) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            z = byteChannelScanner$findNext$1.Z$0;
            ResultKt.throwOnFailure(objCheckFullMatch);
            if (!((Boolean) objCheckFullMatch).booleanValue()) {
            }
            return coroutine_suspended;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objCheckFullMatch);
                return Boxing.boxLong(this.bytesRead);
            }
            z = byteChannelScanner$findNext$1.Z$0;
            ResultKt.throwOnFailure(objCheckFullMatch);
            if (((Boolean) objCheckFullMatch).booleanValue()) {
                return Boxing.boxLong(this.bytesRead);
            }
            if (!this.input.exhausted()) {
                ByteReadChannel byteReadChannel = this.channel;
                byteChannelScanner$findNext$1.Z$0 = z;
                byteChannelScanner$findNext$1.label = 1;
                objCheckFullMatch = ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, byteChannelScanner$findNext$1, 1, null);
                if (objCheckFullMatch != coroutine_suspended) {
                    if (!((Boolean) objCheckFullMatch).booleanValue()) {
                        byteChannelScanner$findNext$1.Z$0 = z;
                        byteChannelScanner$findNext$1.label = 2;
                        if (advanceToNextPotentialMatch(byteChannelScanner$findNext$1) != coroutine_suspended) {
                            byteChannelScanner$findNext$1.Z$0 = z;
                            byteChannelScanner$findNext$1.label = 3;
                            objCheckFullMatch = checkFullMatch(byteChannelScanner$findNext$1);
                        }
                    } else {
                        if (!z) {
                            throw new IOException("Expected \"" + toSingleLineString(this.matchString) + "\" but encountered end of input");
                        }
                        this.bytesRead += this.partialMatchBuffer.transferTo(this.writeChannel.getWriteBuffer());
                        ByteWriteChannel byteWriteChannel = this.writeChannel;
                        byteChannelScanner$findNext$1.label = 4;
                    }
                }
            }
            return coroutine_suspended;
        }
        z = byteChannelScanner$findNext$1.Z$0;
        ResultKt.throwOnFailure(objCheckFullMatch);
        byteChannelScanner$findNext$1.Z$0 = z;
        byteChannelScanner$findNext$1.label = 3;
        objCheckFullMatch = checkFullMatch(byteChannelScanner$findNext$1);
    }

    private final int[] buildPartialMatchTable() {
        int[] iArr = new int[this.matchString.getSize()];
        int size = this.matchString.getSize();
        int i = 0;
        for (int i2 = 1; i2 < size; i2++) {
            while (i > 0 && this.matchString.get(i2) != this.matchString.get(i)) {
                i = iArr[i - 1];
            }
            if (this.matchString.get(i2) == this.matchString.get(i)) {
                i++;
            }
            iArr[i2] = i;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r1 == r3) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d0, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelKt.flushIfNeeded(r1, r2) == r3) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ac -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object advanceToNextPotentialMatch(Continuation<? super Unit> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objAwaitContent$default = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objAwaitContent$default);
                if (!((Boolean) objAwaitContent$default).booleanValue()) {
                    return Unit.INSTANCE;
                }
                long jIndexOf$default = SourcesKt.indexOf$default(this.input, this.matchString.get(0), 0L, 0L, 6, null);
                if (jIndexOf$default != -1) {
                    Source source = this.input;
                    Intrinsics.checkNotNull(source, "null cannot be cast to non-null type kotlinx.io.Buffer");
                    checkBounds(((Buffer) source).getSizeMut());
                    this.bytesRead += ((Buffer) this.input).transferTo(this.writeChannel.getWriteBuffer());
                    ByteWriteChannel byteWriteChannel = this.writeChannel;
                    anonymousClass1.label = 2;
                    if (ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, anonymousClass1) != coroutine_suspended) {
                        if (this.input.exhausted()) {
                            long jIndexOf$default2 = SourcesKt.indexOf$default(this.input, this.matchString.get(0), 0L, 0L, 6, null);
                            if (jIndexOf$default2 != -1) {
                                checkBounds(jIndexOf$default2);
                                long j = this.bytesRead;
                                Source source2 = this.input;
                                Sink writeBuffer = this.writeChannel.getWriteBuffer();
                                Intrinsics.checkNotNull(writeBuffer, "null cannot be cast to non-null type kotlinx.io.Buffer");
                                this.bytesRead = j + source2.readAtMostTo((Buffer) writeBuffer, jIndexOf$default2);
                                ByteWriteChannel byteWriteChannel2 = this.writeChannel;
                                anonymousClass1.label = 3;
                            }
                        } else {
                            ByteReadChannel byteReadChannel = this.channel;
                            anonymousClass1.label = 1;
                            objAwaitContent$default = ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, anonymousClass1, 1, null);
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwaitContent$default);
                return Unit.INSTANCE;
            }
        }
        ResultKt.throwOnFailure(objAwaitContent$default);
        if (this.input.exhausted()) {
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r13 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00be, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeByte(r12.writeChannel, r13, r0) != r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0044 -> B:27:0x0060). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004f -> B:22:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkFullMatch(Continuation<? super Boolean> continuation) throws IOException {
        C63331 c63331;
        int i;
        int i2;
        if (continuation instanceof C63331) {
            c63331 = (C63331) continuation;
            if ((c63331.label & Integer.MIN_VALUE) != 0) {
                c63331.label -= Integer.MIN_VALUE;
            } else {
                c63331 = new C63331(continuation);
            }
        }
        Object objAwaitContent$default = c63331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c63331.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objAwaitContent$default);
            if (this.input.exhausted()) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwaitContent$default);
            this.bytesRead++;
            return Boxing.boxBoolean(false);
        }
        ResultKt.throwOnFailure(objAwaitContent$default);
        if (!((Boolean) objAwaitContent$default).booleanValue()) {
            return Boxing.boxBoolean(false);
        }
        byte b = this.input.readByte();
        int i4 = this.matchIndex;
        if (i4 > 0 && b != this.matchString.get(i4)) {
            int i5 = this.matchIndex;
            while (true) {
                i = this.matchIndex;
                if (i <= 0 || b == this.matchString.get(i)) {
                    break;
                }
                this.matchIndex = this.partialMatchTable[this.matchIndex - 1];
            }
            long j = i5 - this.matchIndex;
            checkBounds(j);
            long j2 = this.bytesRead;
            Buffer buffer = this.partialMatchBuffer;
            Sink writeBuffer = this.writeChannel.getWriteBuffer();
            Intrinsics.checkNotNull(writeBuffer, "null cannot be cast to non-null type kotlinx.io.Buffer");
            this.bytesRead = j2 + buffer.readAtMostTo((Buffer) writeBuffer, j);
            i2 = this.matchIndex;
            if (i2 == 0 && b != this.matchString.get(i2)) {
                c63331.label = 2;
            }
        }
        int i6 = this.matchIndex + 1;
        this.matchIndex = i6;
        if (i6 != this.matchString.getSize()) {
            return Boxing.boxBoolean(true);
        }
        this.partialMatchBuffer.writeByte(b);
        if (this.input.exhausted()) {
            byte b2 = this.input.readByte();
            int i42 = this.matchIndex;
            if (i42 > 0) {
                int i52 = this.matchIndex;
                while (true) {
                    i = this.matchIndex;
                    if (i <= 0) {
                        break;
                    }
                    break;
                    break;
                    this.matchIndex = this.partialMatchTable[this.matchIndex - 1];
                }
                long j3 = i52 - this.matchIndex;
                checkBounds(j3);
                long j22 = this.bytesRead;
                Buffer buffer2 = this.partialMatchBuffer;
                Sink writeBuffer2 = this.writeChannel.getWriteBuffer();
                Intrinsics.checkNotNull(writeBuffer2, "null cannot be cast to non-null type kotlinx.io.Buffer");
                this.bytesRead = j22 + buffer2.readAtMostTo((Buffer) writeBuffer2, j3);
                i2 = this.matchIndex;
                if (i2 == 0) {
                    c63331.label = 2;
                }
            }
            int i62 = this.matchIndex + 1;
            this.matchIndex = i62;
            if (i62 != this.matchString.getSize()) {
            }
        } else {
            ByteReadChannel byteReadChannel = this.channel;
            c63331.label = 1;
            objAwaitContent$default = ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c63331, 1, null);
        }
        return coroutine_suspended;
    }

    private final void checkBounds(long extra) throws IOException {
        if (this.bytesRead + extra > this.limit) {
            throw new IOException("Limit of " + this.limit + " bytes exceeded while searching for \"" + toSingleLineString(this.matchString) + '\"');
        }
    }

    private final String toSingleLineString(ByteString byteString) {
        return StringsKt.replace$default(ByteStringKt.decodeToString(byteString), "\n", "\\n", false, 4, (Object) null);
    }
}
