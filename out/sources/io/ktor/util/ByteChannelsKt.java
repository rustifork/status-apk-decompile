package io.ktor.util;

import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.pool.ByteArrayPoolKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.io.Source;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: ByteChannels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a%\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlin/Pair;", "split", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlinx/coroutines/CoroutineScope;)Lkotlin/Pair;", "Lio/ktor/utils/io/ByteWriteChannel;", "first", "second", "", "copyToBoth", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/utils/io/ByteWriteChannel;)V", "", "CHUNK_BUFFER_SIZE", "J", "ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteChannelsKt {
    private static final long CHUNK_BUFFER_SIZE = 4096;

    public static final Pair<ByteReadChannel, ByteReadChannel> split(ByteReadChannel byteReadChannel, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(byteReadChannel, "<this>");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        final ByteChannel byteChannel = new ByteChannel(true);
        final ByteChannel byteChannel2 = new ByteChannel(true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C63221(byteReadChannel, byteChannel, byteChannel2, null), 3, null).invokeOnCompletion(new Function1() { // from class: io.ktor.util.ByteChannelsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ByteChannelsKt.split$lambda$0(byteChannel, byteChannel2, (Throwable) obj);
            }
        });
        return TuplesKt.to(byteChannel, byteChannel2);
    }

    /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$split$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ByteChannels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.ByteChannelsKt$split$1", f = "ByteChannels.kt", i = {0, 0, 1, 1}, l = {27, 32}, m = "invokeSuspend", n = {"$this$launch", "buffer", "$this$launch", "buffer"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C63221 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteChannel $first;
        final /* synthetic */ ByteChannel $second;
        final /* synthetic */ ByteReadChannel $this_split;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C63221(ByteReadChannel byteReadChannel, ByteChannel byteChannel, ByteChannel byteChannel2, Continuation<? super C63221> continuation) {
            super(2, continuation);
            this.$this_split = byteReadChannel;
            this.$first = byteChannel;
            this.$second = byteChannel2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C63221 c63221 = new C63221(this.$this_split, this.$first, this.$second, continuation);
            c63221.L$0 = obj;
            return c63221;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C63221) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x00ad, code lost:
        
            if (kotlinx.coroutines.AwaitKt.awaitAll(kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) r10), r12) == r0) goto L27;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:19:0x004d A[Catch: all -> 0x00ce, TRY_LEAVE, TryCatch #1 {all -> 0x00ce, blocks: (B:17:0x0045, B:19:0x004d, B:29:0x00b3, B:33:0x00cd), top: B:45:0x0045 }] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x006e A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #2 {all -> 0x002f, blocks: (B:7:0x0016, B:23:0x0066, B:25:0x006e, B:12:0x002b), top: B:47:0x0008 }] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00b3 A[Catch: all -> 0x00ce, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00ce, blocks: (B:17:0x0045, B:19:0x004d, B:29:0x00b3, B:33:0x00cd), top: B:45:0x0045 }] */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v6, types: [byte[], java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v8, types: [byte[], java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v9 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006c -> B:28:0x00b0). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00ad -> B:28:0x00b0). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            ?? r1;
            CoroutineScope coroutineScope;
            ?? Borrow;
            CoroutineScope coroutineScope2;
            int iIntValue;
            ?? r12;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r13 = this.label;
            try {
            } catch (Throwable th2) {
                th = th2;
                r1 = r13;
            }
            if (r13 == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                Borrow = ByteArrayPoolKt.getByteArrayPool().borrow();
                if (this.$this_split.isClosedForRead()) {
                }
                this.$first.close();
                this.$second.close();
                return Unit.INSTANCE;
            }
            if (r13 == 1) {
                byte[] bArr = (byte[]) this.L$1;
                coroutineScope2 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                r13 = bArr;
                iIntValue = ((Number) obj).intValue();
                r12 = r13;
                if (iIntValue > 0) {
                }
                Borrow = r12;
                coroutineScope = coroutineScope2;
                if (this.$this_split.isClosedForRead()) {
                }
                this.$first.close();
                this.$second.close();
                return Unit.INSTANCE;
            }
            if (r13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byte[] bArr2 = (byte[]) this.L$1;
            coroutineScope2 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            r12 = bArr2;
            Borrow = r12;
            coroutineScope = coroutineScope2;
            try {
                if (this.$this_split.isClosedForRead()) {
                    this.L$0 = coroutineScope;
                    this.L$1 = Borrow;
                    this.label = 1;
                    Object available$default = ByteReadChannelOperationsKt.readAvailable$default(this.$this_split, Borrow, 0, 0, this, 6, null);
                    if (available$default != coroutine_suspended) {
                        coroutineScope2 = coroutineScope;
                        obj = available$default;
                        r13 = Borrow;
                        iIntValue = ((Number) obj).intValue();
                        r12 = r13;
                        if (iIntValue > 0) {
                            Deferred[] deferredArr = {BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new C18481(this.$first, r13, iIntValue, null), 3, null), BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new AnonymousClass2(this.$second, r13, iIntValue, null), 3, null)};
                            this.L$0 = coroutineScope2;
                            this.L$1 = r13;
                            this.label = 2;
                            r12 = r13;
                        }
                        Borrow = r12;
                        coroutineScope = coroutineScope2;
                        if (this.$this_split.isClosedForRead()) {
                            Throwable closedCause = this.$this_split.getClosedCause();
                            if (closedCause != null) {
                                throw closedCause;
                            }
                            ByteArrayPoolKt.getByteArrayPool().recycle(Borrow);
                        }
                    }
                    return coroutine_suspended;
                }
            } catch (Throwable th3) {
                th = th3;
                r1 = Borrow;
                try {
                    this.$this_split.cancel(th);
                    this.$first.cancel(th);
                    this.$second.cancel(th);
                    ByteArrayPoolKt.getByteArrayPool().recycle(r1);
                } catch (Throwable th4) {
                    ByteArrayPoolKt.getByteArrayPool().recycle(r1);
                    this.$first.close();
                    this.$second.close();
                    throw th4;
                }
            }
            this.$first.close();
            this.$second.close();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$split$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ByteChannels.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "io.ktor.util.ByteChannelsKt$split$1$1", f = "ByteChannels.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
        static final class C18481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ byte[] $buffer;
            final /* synthetic */ ByteChannel $first;
            final /* synthetic */ int $read;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C18481(ByteChannel byteChannel, byte[] bArr, int i, Continuation<? super C18481> continuation) {
                super(2, continuation);
                this.$first = byteChannel;
                this.$buffer = bArr;
                this.$read = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C18481(this.$first, this.$buffer, this.$read, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C18481) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (ByteWriteChannelOperationsKt.writeFully(this.$first, this.$buffer, 0, this.$read, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$split$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: ByteChannels.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "io.ktor.util.ByteChannelsKt$split$1$2", f = "ByteChannels.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ byte[] $buffer;
            final /* synthetic */ int $read;
            final /* synthetic */ ByteChannel $second;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(ByteChannel byteChannel, byte[] bArr, int i, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$second = byteChannel;
                this.$buffer = bArr;
                this.$read = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$second, this.$buffer, this.$read, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (ByteWriteChannelOperationsKt.writeFully(this.$second, this.$buffer, 0, this.$read, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit split$lambda$0(ByteChannel byteChannel, ByteChannel byteChannel2, Throwable th) {
        if (th == null) {
            return Unit.INSTANCE;
        }
        byteChannel.cancel(th);
        byteChannel2.cancel(th);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: io.ktor.util.ByteChannelsKt$copyToBoth$1, reason: invalid class name */
    /* JADX INFO: compiled from: ByteChannels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.util.ByteChannelsKt$copyToBoth$1", f = "ByteChannels.kt", i = {1}, l = {64, 66, 67, 81, EACTags.HISTORICAL_BYTES, 81, EACTags.HISTORICAL_BYTES, 81, EACTags.HISTORICAL_BYTES}, m = "invokeSuspend", n = {"it"}, s = {"L$4"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteWriteChannel $first;
        final /* synthetic */ ByteWriteChannel $second;
        final /* synthetic */ ByteReadChannel $this_copyToBoth;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, ByteWriteChannel byteWriteChannel2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_copyToBoth = byteReadChannel;
            this.$first = byteWriteChannel;
            this.$second = byteWriteChannel2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_copyToBoth, this.$first, this.$second, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:60:0x0134, code lost:
        
            if (r8.$second.flushAndClose(r8) != r0) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x0167, code lost:
        
            if (r8.$second.flushAndClose(r8) != r0) goto L70;
         */
        /* JADX WARN: Removed duplicated region for block: B:28:0x007e A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:47:0x00fa, B:26:0x0076, B:28:0x007e, B:30:0x0086, B:32:0x008e, B:35:0x00aa, B:52:0x0102, B:53:0x0105, B:54:0x0106, B:62:0x0137, B:21:0x006c, B:50:0x0100, B:46:0x00f8, B:36:0x00b3, B:45:0x00ef), top: B:81:0x0007, inners: #1, #5 }] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00cf  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00ed  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x010e  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0137 A[Catch: all -> 0x0070, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:47:0x00fa, B:26:0x0076, B:28:0x007e, B:30:0x0086, B:32:0x008e, B:35:0x00aa, B:52:0x0102, B:53:0x0105, B:54:0x0106, B:62:0x0137, B:21:0x006c, B:50:0x0100, B:46:0x00f8, B:36:0x00b3, B:45:0x00ef), top: B:81:0x0007, inners: #1, #5 }] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x019a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ed -> B:46:0x00f8). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Source source;
            ByteReadChannel byteReadChannel;
            ByteWriteChannel byteWriteChannel;
            ByteWriteChannel byteWriteChannel2;
            AutoCloseable autoCloseable;
            AutoCloseable autoCloseable2;
            ByteWriteChannel byteWriteChannel3;
            ByteWriteChannel byteWriteChannel4;
            ByteReadChannel byteReadChannel2;
            Source sourcePeek;
            Source sourcePeek2;
            Throwable closedCause;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
            } catch (Throwable th) {
                try {
                    ByteWriteChannelOperationsKt.close(this.$first, th);
                    ByteWriteChannelOperationsKt.close(this.$second, th);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 6;
                    if (this.$first.flushAndClose(this) != coroutine_suspended) {
                        this.label = 7;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    this.L$0 = th;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 8;
                    if (this.$first.flushAndClose(this) != coroutine_suspended) {
                        this.L$0 = th;
                        this.label = 9;
                        if (this.$second.flushAndClose(this) != coroutine_suspended) {
                        }
                    }
                }
                return coroutine_suspended;
            }
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (this.$this_copyToBoth.isClosedForRead() && (!this.$first.isClosedForWrite() || !this.$second.isClosedForWrite())) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 1;
                        obj = ByteReadChannelOperationsKt.readRemaining(this.$this_copyToBoth, 4096L, this);
                        if (obj != coroutine_suspended) {
                            autoCloseable2 = (AutoCloseable) obj;
                            byteWriteChannel3 = this.$first;
                            byteWriteChannel4 = this.$second;
                            byteReadChannel2 = this.$this_copyToBoth;
                            try {
                                Source source2 = (Source) autoCloseable2;
                                sourcePeek2 = source2.peek();
                                this.L$0 = autoCloseable2;
                                this.L$1 = byteWriteChannel3;
                                this.L$2 = byteWriteChannel4;
                                this.L$3 = byteReadChannel2;
                                this.L$4 = source2;
                                this.label = 2;
                                if (ByteWriteChannelOperationsKt.writePacket(byteWriteChannel3, sourcePeek2, this) != coroutine_suspended) {
                                    autoCloseable = autoCloseable2;
                                    byteWriteChannel2 = byteWriteChannel3;
                                    byteWriteChannel = byteWriteChannel4;
                                    byteReadChannel = byteReadChannel2;
                                    source = source2;
                                    sourcePeek = source.peek();
                                    this.L$0 = autoCloseable;
                                    this.L$1 = byteWriteChannel2;
                                    this.L$2 = byteWriteChannel;
                                    this.L$3 = byteReadChannel;
                                    this.L$4 = null;
                                    this.label = 3;
                                    if (ByteWriteChannelOperationsKt.writePacket(byteWriteChannel, sourcePeek, this) != coroutine_suspended) {
                                        autoCloseable2 = autoCloseable;
                                        Unit unit = Unit.INSTANCE;
                                        AutoCloseableKt.closeFinally(autoCloseable2, null);
                                        if (this.$this_copyToBoth.isClosedForRead()) {
                                        }
                                        closedCause = this.$this_copyToBoth.getClosedCause();
                                        if (closedCause == null) {
                                        }
                                    }
                                }
                            } finally {
                            }
                        }
                    } else {
                        closedCause = this.$this_copyToBoth.getClosedCause();
                        if (closedCause == null) {
                            throw closedCause;
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 4;
                        if (this.$first.flushAndClose(this) != coroutine_suspended) {
                            this.label = 5;
                        }
                        break;
                    }
                    return coroutine_suspended;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    autoCloseable2 = (AutoCloseable) obj;
                    byteWriteChannel3 = this.$first;
                    byteWriteChannel4 = this.$second;
                    byteReadChannel2 = this.$this_copyToBoth;
                    Source source22 = (Source) autoCloseable2;
                    sourcePeek2 = source22.peek();
                    this.L$0 = autoCloseable2;
                    this.L$1 = byteWriteChannel3;
                    this.L$2 = byteWriteChannel4;
                    this.L$3 = byteReadChannel2;
                    this.L$4 = source22;
                    this.label = 2;
                    if (ByteWriteChannelOperationsKt.writePacket(byteWriteChannel3, sourcePeek2, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 2:
                    source = (Source) this.L$4;
                    byteReadChannel = (ByteReadChannel) this.L$3;
                    byteWriteChannel = (ByteWriteChannel) this.L$2;
                    byteWriteChannel2 = (ByteWriteChannel) this.L$1;
                    autoCloseable = (AutoCloseable) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th3) {
                        ByteReadChannel byteReadChannel3 = byteReadChannel;
                        ByteWriteChannel byteWriteChannel5 = byteWriteChannel;
                        ByteWriteChannel byteWriteChannel6 = byteWriteChannel2;
                        autoCloseable2 = autoCloseable;
                        byteReadChannel3.cancel(th3);
                        ByteWriteChannelOperationsKt.close(byteWriteChannel6, th3);
                        ByteWriteChannelOperationsKt.close(byteWriteChannel5, th3);
                        Unit unit2 = Unit.INSTANCE;
                        AutoCloseableKt.closeFinally(autoCloseable2, null);
                        if (this.$this_copyToBoth.isClosedForRead()) {
                        }
                        closedCause = this.$this_copyToBoth.getClosedCause();
                        if (closedCause == null) {
                        }
                    }
                    sourcePeek = source.peek();
                    this.L$0 = autoCloseable;
                    this.L$1 = byteWriteChannel2;
                    this.L$2 = byteWriteChannel;
                    this.L$3 = byteReadChannel;
                    this.L$4 = null;
                    this.label = 3;
                    if (ByteWriteChannelOperationsKt.writePacket(byteWriteChannel, sourcePeek, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                case 3:
                    byteReadChannel2 = (ByteReadChannel) this.L$3;
                    byteWriteChannel4 = (ByteWriteChannel) this.L$2;
                    byteWriteChannel3 = (ByteWriteChannel) this.L$1;
                    autoCloseable2 = (AutoCloseable) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th4) {
                        byteReadChannel2.cancel(th4);
                        ByteWriteChannelOperationsKt.close(byteWriteChannel3, th4);
                        ByteWriteChannelOperationsKt.close(byteWriteChannel4, th4);
                    }
                    Unit unit22 = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(autoCloseable2, null);
                    if (this.$this_copyToBoth.isClosedForRead()) {
                    }
                    closedCause = this.$this_copyToBoth.getClosedCause();
                    if (closedCause == null) {
                    }
                    break;
                case 4:
                    ResultKt.throwOnFailure(obj);
                    this.label = 5;
                    break;
                case 5:
                case 7:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 6:
                    ResultKt.throwOnFailure(obj);
                    this.label = 7;
                    break;
                case 8:
                    Throwable th5 = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    th = th5;
                    this.L$0 = th;
                    this.label = 9;
                    if (this.$second.flushAndClose(this) != coroutine_suspended) {
                        throw th;
                    }
                    return coroutine_suspended;
                case 9:
                    Throwable th6 = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw th6;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static final void copyToBoth(ByteReadChannel byteReadChannel, final ByteWriteChannel first, final ByteWriteChannel second) {
        Intrinsics.checkNotNullParameter(byteReadChannel, "<this>");
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getDefault(), null, new AnonymousClass1(byteReadChannel, first, second, null), 2, null).invokeOnCompletion(new Function1() { // from class: io.ktor.util.ByteChannelsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ByteChannelsKt.copyToBoth$lambda$1(first, second, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit copyToBoth$lambda$1(ByteWriteChannel byteWriteChannel, ByteWriteChannel byteWriteChannel2, Throwable th) {
        if (th == null) {
            return Unit.INSTANCE;
        }
        ByteWriteChannelOperationsKt.close(byteWriteChannel, th);
        ByteWriteChannelOperationsKt.close(byteWriteChannel2, th);
        return Unit.INSTANCE;
    }
}
