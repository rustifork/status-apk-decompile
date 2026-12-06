package io.ktor.client.request.forms;

import com.appsflyer.AppsFlyerProperties;
import io.bidmachine.displays.NativePlacementBuilder;
import io.ktor.client.request.forms.PreparedPart;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.PartData;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;

/* JADX INFO: compiled from: FormDataContent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R(\u0010#\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lio/ktor/client/request/forms/MultiPartFormDataContent;", "Lio/ktor/http/content/OutgoingContent$WriteChannelContent;", "", "Lio/ktor/http/content/PartData;", "parts", "", "boundary", "Lio/ktor/http/ContentType;", "contentType", "<init>", "(Ljava/util/List;Ljava/lang/String;Lio/ktor/http/ContentType;)V", "Lio/ktor/utils/io/ByteWriteChannel;", AppsFlyerProperties.CHANNEL, "", "writeTo", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/String;", "getBoundary", "()Ljava/lang/String;", "Lio/ktor/http/ContentType;", "getContentType", "()Lio/ktor/http/ContentType;", "", "BOUNDARY_BYTES", "[B", "LAST_BOUNDARY_BYTES", "", "BODY_OVERHEAD_SIZE", "I", "PART_OVERHEAD_SIZE", "Lio/ktor/client/request/forms/PreparedPart;", "rawParts", "Ljava/util/List;", "", "value", "contentLength", "Ljava/lang/Long;", "getContentLength", "()Ljava/lang/Long;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultiPartFormDataContent extends OutgoingContent.WriteChannelContent {
    private final int BODY_OVERHEAD_SIZE;
    private final byte[] BOUNDARY_BYTES;
    private final byte[] LAST_BOUNDARY_BYTES;
    private final int PART_OVERHEAD_SIZE;
    private final String boundary;
    private Long contentLength;
    private final ContentType contentType;
    private final List<PreparedPart> rawParts;

    /* JADX INFO: renamed from: io.ktor.client.request.forms.MultiPartFormDataContent$writeTo$1, reason: invalid class name */
    /* JADX INFO: compiled from: FormDataContent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.request.forms.MultiPartFormDataContent", f = "FormDataContent.kt", i = {0, 0, 1, 1, 2, 2, 3, 4, 5, 6}, l = {NativePlacementBuilder.ICON_ASSET_ID, 125, 126, 131, 135, 139, 142, 146, 146, 146}, m = "writeTo", n = {AppsFlyerProperties.CHANNEL, "part", AppsFlyerProperties.CHANNEL, "part", AppsFlyerProperties.CHANNEL, "part", AppsFlyerProperties.CHANNEL, AppsFlyerProperties.CHANNEL, AppsFlyerProperties.CHANNEL, AppsFlyerProperties.CHANNEL}, s = {"L$0", "L$2", "L$0", "L$2", "L$0", "L$2", "L$0", "L$0", "L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultiPartFormDataContent.this.writeTo(null, this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MultiPartFormDataContent(List list, String str, ContentType contentType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 2) != 0 ? FormDataContentKt.generateBoundary() : str;
        this(list, str, (i & 4) != 0 ? ContentType.MultiPart.INSTANCE.getFormData().withParameter("boundary", str) : contentType);
    }

    public final String getBoundary() {
        return this.boundary;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public ContentType getContentType() {
        return this.contentType;
    }

    public MultiPartFormDataContent(List<? extends PartData> parts, String boundary, ContentType contentType) {
        PreparedPart channelPart;
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.boundary = boundary;
        this.contentType = contentType;
        Long l = null;
        byte[] byteArray$default = StringsKt.toByteArray$default("--" + boundary + "\r\n", null, 1, null);
        this.BOUNDARY_BYTES = byteArray$default;
        byte[] byteArray$default2 = StringsKt.toByteArray$default("--" + boundary + "--\r\n", null, 1, null);
        this.LAST_BOUNDARY_BYTES = byteArray$default2;
        this.BODY_OVERHEAD_SIZE = byteArray$default2.length;
        this.PART_OVERHEAD_SIZE = (FormDataContentKt.RN_BYTES.length * 2) + byteArray$default.length;
        List<? extends PartData> list = parts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PartData partData : list) {
            Sink sinkBytePacketBuilder = BytePacketBuilderKt.BytePacketBuilder();
            for (Map.Entry<String, List<String>> entry : partData.getHeaders().entries()) {
                StringsKt.writeText$default(sinkBytePacketBuilder, entry.getKey() + ": " + CollectionsKt.joinToString$default(entry.getValue(), "; ", null, null, 0, null, null, 62, null), 0, 0, (Charset) null, 14, (Object) null);
                BytePacketBuilderKt.writeFully$default(sinkBytePacketBuilder, FormDataContentKt.RN_BYTES, 0, 0, 6, null);
            }
            String str = partData.getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
            Long lValueOf = str != null ? Long.valueOf(Long.parseLong(str)) : null;
            if (partData instanceof PartData.FileItem) {
                byte[] byteArray = SourcesKt.readByteArray(BytePacketBuilderKt.build(sinkBytePacketBuilder));
                channelPart = new PreparedPart.ChannelPart(byteArray, ((PartData.FileItem) partData).getProvider(), lValueOf != null ? Long.valueOf(lValueOf.longValue() + ((long) this.PART_OVERHEAD_SIZE) + ((long) byteArray.length)) : null);
            } else if (partData instanceof PartData.BinaryItem) {
                byte[] byteArray2 = SourcesKt.readByteArray(BytePacketBuilderKt.build(sinkBytePacketBuilder));
                channelPart = new PreparedPart.InputPart(byteArray2, ((PartData.BinaryItem) partData).getProvider(), lValueOf != null ? Long.valueOf(lValueOf.longValue() + ((long) this.PART_OVERHEAD_SIZE) + ((long) byteArray2.length)) : null);
            } else if (!(partData instanceof PartData.FormItem)) {
                if (!(partData instanceof PartData.BinaryChannelItem)) {
                    throw new NoWhenBranchMatchedException();
                }
                byte[] byteArray3 = SourcesKt.readByteArray(BytePacketBuilderKt.build(sinkBytePacketBuilder));
                channelPart = new PreparedPart.ChannelPart(byteArray3, ((PartData.BinaryChannelItem) partData).getProvider(), lValueOf != null ? Long.valueOf(lValueOf.longValue() + ((long) this.PART_OVERHEAD_SIZE) + ((long) byteArray3.length)) : null);
            } else {
                Buffer buffer = new Buffer();
                StringsKt.writeText$default(buffer, ((PartData.FormItem) partData).getValue(), 0, 0, (Charset) null, 14, (Object) null);
                final byte[] byteArray4 = SourcesKt.readByteArray(buffer);
                Function0 function0 = new Function0() { // from class: io.ktor.client.request.forms.MultiPartFormDataContent$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MultiPartFormDataContent.rawParts$lambda$3$lambda$2(byteArray4);
                    }
                };
                if (lValueOf == null) {
                    StringsKt.writeText$default(sinkBytePacketBuilder, HttpHeaders.INSTANCE.getContentLength() + ": " + byteArray4.length, 0, 0, (Charset) null, 14, (Object) null);
                    BytePacketBuilderKt.writeFully$default(sinkBytePacketBuilder, FormDataContentKt.RN_BYTES, 0, 0, 6, null);
                }
                channelPart = new PreparedPart.InputPart(SourcesKt.readByteArray(BytePacketBuilderKt.build(sinkBytePacketBuilder)), function0, Long.valueOf(byteArray4.length + this.PART_OVERHEAD_SIZE + r4.length));
            }
            arrayList.add(channelPart);
        }
        ArrayList arrayList2 = arrayList;
        this.rawParts = arrayList2;
        Long lValueOf2 = 0L;
        Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                l = lValueOf2;
                break;
            }
            Long size = ((PreparedPart) it.next()).getSize();
            if (size == null) {
                break;
            } else {
                lValueOf2 = lValueOf2 != null ? Long.valueOf(lValueOf2.longValue() + size.longValue()) : null;
            }
        }
        this.contentLength = l != null ? Long.valueOf(l.longValue() + ((long) this.BODY_OVERHEAD_SIZE)) : l;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public Long getContentLength() {
        return this.contentLength;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x01e2, code lost:
    
        if (r4.flushAndClose(r2) != r3) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01fd, code lost:
    
        if (r7.flushAndClose(r2) == r3) goto L120;
     */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0069: MOVE (r7 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:27:0x0069 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01c2 A[Catch: all -> 0x01e5, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01e5, blocks: (B:47:0x00c6, B:49:0x00cc, B:100:0x01c2), top: B:129:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc A[Catch: all -> 0x01e5, TRY_LEAVE, TryCatch #3 {all -> 0x01e5, blocks: (B:47:0x00c6, B:49:0x00cc, B:100:0x01c2), top: B:129:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0133 A[Catch: all -> 0x00b7, TRY_LEAVE, TryCatch #4 {all -> 0x00b7, blocks: (B:63:0x012f, B:65:0x0133, B:70:0x0156, B:78:0x0167, B:80:0x016b, B:92:0x01ac, B:93:0x01b1, B:34:0x008f, B:37:0x00a0, B:40:0x00b1), top: B:131:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0167 A[Catch: all -> 0x00b7, TRY_ENTER, TryCatch #4 {all -> 0x00b7, blocks: (B:63:0x012f, B:65:0x0133, B:70:0x0156, B:78:0x0167, B:80:0x016b, B:92:0x01ac, B:93:0x01b1, B:34:0x008f, B:37:0x00a0, B:40:0x00b1), top: B:131:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x01a5 -> B:22:0x0058). Please report as a decompilation issue!!! */
    @Override // io.ktor.http.content.OutgoingContent.WriteChannelContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object writeTo(ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ByteWriteChannel byteWriteChannel2;
        ByteWriteChannel byteWriteChannel3;
        Iterator<PreparedPart> it;
        ByteWriteChannel byteWriteChannel4;
        AnonymousClass1 anonymousClass12;
        PreparedPart next;
        Iterator<PreparedPart> it2;
        AnonymousClass1 anonymousClass13;
        ByteWriteChannel byteWriteChannel5;
        Source sourceInvoke;
        Iterator<PreparedPart> it3;
        ByteWriteChannel byteWriteChannel6;
        AnonymousClass1 anonymousClass14;
        byte[] bArr;
        byte[] bArr2;
        AnonymousClass1 anonymousClass15;
        ByteWriteChannel byteWriteChannel7;
        byte[] headers;
        ByteWriteChannel byteWriteChannel8;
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
        try {
            try {
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            byteWriteChannel3 = byteWriteChannel2;
        }
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                try {
                    it = this.rawParts.iterator();
                    byteWriteChannel4 = byteWriteChannel;
                    anonymousClass12 = anonymousClass1;
                    try {
                    } catch (Throwable th3) {
                        th = th3;
                        byteWriteChannel3 = byteWriteChannel4;
                        anonymousClass1 = anonymousClass12;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    byteWriteChannel3 = byteWriteChannel;
                }
                if (it.hasNext()) {
                    next = it.next();
                    byte[] bArr3 = this.BOUNDARY_BYTES;
                    anonymousClass12.L$0 = byteWriteChannel4;
                    anonymousClass12.L$1 = it;
                    anonymousClass12.L$2 = next;
                    anonymousClass12.label = 1;
                    if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel4, bArr3, 0, 0, anonymousClass12, 6, null) != coroutine_suspended) {
                        byteWriteChannel5 = byteWriteChannel4;
                        anonymousClass13 = anonymousClass12;
                        it2 = it;
                        try {
                            headers = next.getHeaders();
                            anonymousClass13.L$0 = byteWriteChannel5;
                            anonymousClass13.L$1 = it2;
                            anonymousClass13.L$2 = next;
                            anonymousClass13.label = 2;
                        } catch (Throwable th5) {
                            th = th5;
                            byteWriteChannel3 = byteWriteChannel5;
                            anonymousClass1 = anonymousClass13;
                        }
                        if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel5, headers, 0, 0, anonymousClass13, 6, null) != coroutine_suspended) {
                            byteWriteChannel3 = byteWriteChannel5;
                            anonymousClass1 = anonymousClass13;
                            try {
                                try {
                                    bArr2 = FormDataContentKt.RN_BYTES;
                                    anonymousClass1.L$0 = byteWriteChannel3;
                                    anonymousClass1.L$1 = it2;
                                    anonymousClass1.L$2 = next;
                                    anonymousClass1.label = 3;
                                } catch (Throwable th6) {
                                    th = th6;
                                    byteWriteChannel3 = byteWriteChannel7;
                                    anonymousClass1 = anonymousClass15;
                                }
                                anonymousClass15 = anonymousClass1;
                                byteWriteChannel7 = byteWriteChannel3;
                            } catch (Throwable th7) {
                                th = th7;
                            }
                            if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel7, bArr2, 0, 0, anonymousClass15, 6, null) != coroutine_suspended) {
                                byteWriteChannel3 = byteWriteChannel7;
                                anonymousClass1 = anonymousClass15;
                                if (next instanceof PreparedPart.InputPart) {
                                    sourceInvoke = ((PreparedPart.InputPart) next).getProvider().invoke();
                                    anonymousClass1.L$0 = byteWriteChannel3;
                                    anonymousClass1.L$1 = it2;
                                    anonymousClass1.L$2 = sourceInvoke;
                                    anonymousClass1.label = 4;
                                    if (FormDataContentKt.copyTo(sourceInvoke, byteWriteChannel3, anonymousClass1) == coroutine_suspended) {
                                    }
                                    Unit unit = Unit.INSTANCE;
                                    AutoCloseableKt.closeFinally(sourceInvoke, null);
                                    Unit unit2 = Unit.INSTANCE;
                                    it3 = it2;
                                    anonymousClass14 = anonymousClass1;
                                    bArr = FormDataContentKt.RN_BYTES;
                                    anonymousClass14.L$0 = byteWriteChannel3;
                                    anonymousClass14.L$1 = it3;
                                    anonymousClass14.L$2 = null;
                                    anonymousClass14.label = 6;
                                    if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel3, bArr, 0, 0, anonymousClass14, 6, null) != coroutine_suspended) {
                                    }
                                } else {
                                    if (!(next instanceof PreparedPart.ChannelPart)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    ByteReadChannel byteReadChannelInvoke = ((PreparedPart.ChannelPart) next).getProvider().invoke();
                                    anonymousClass1.L$0 = byteWriteChannel3;
                                    anonymousClass1.L$1 = it2;
                                    anonymousClass1.L$2 = null;
                                    anonymousClass1.label = 5;
                                    if (ByteReadChannelOperationsKt.copyTo(byteReadChannelInvoke, byteWriteChannel3, anonymousClass1) != coroutine_suspended) {
                                        try {
                                            it3 = it2;
                                            byteWriteChannel6 = byteWriteChannel3;
                                            byteWriteChannel3 = byteWriteChannel6;
                                            bArr = FormDataContentKt.RN_BYTES;
                                            anonymousClass14.L$0 = byteWriteChannel3;
                                            anonymousClass14.L$1 = it3;
                                            anonymousClass14.L$2 = null;
                                            anonymousClass14.label = 6;
                                            if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel3, bArr, 0, 0, anonymousClass14, 6, null) != coroutine_suspended) {
                                                byteWriteChannel4 = byteWriteChannel3;
                                                anonymousClass12 = anonymousClass14;
                                                it = it3;
                                                if (it.hasNext()) {
                                                    byte[] bArr4 = this.LAST_BOUNDARY_BYTES;
                                                    anonymousClass12.L$0 = byteWriteChannel4;
                                                    anonymousClass12.L$1 = null;
                                                    anonymousClass12.label = 7;
                                                    if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel4, bArr4, 0, 0, anonymousClass12, 6, null) != coroutine_suspended) {
                                                        byteWriteChannel8 = byteWriteChannel4;
                                                        anonymousClass1 = anonymousClass12;
                                                        anonymousClass1.L$0 = null;
                                                        anonymousClass1.label = 8;
                                                    }
                                                    break;
                                                }
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            anonymousClass1 = anonymousClass14;
                                        }
                                        anonymousClass14 = anonymousClass1;
                                    }
                                    try {
                                        ByteWriteChannelOperationsKt.close(byteWriteChannel3, th);
                                        anonymousClass1.L$0 = null;
                                        anonymousClass1.L$1 = null;
                                        anonymousClass1.L$2 = null;
                                        anonymousClass1.label = 9;
                                    } catch (Throwable th9) {
                                        anonymousClass1.L$0 = th9;
                                        anonymousClass1.L$1 = null;
                                        anonymousClass1.L$2 = null;
                                        anonymousClass1.label = 10;
                                        if (byteWriteChannel3.flushAndClose(anonymousClass1) != coroutine_suspended) {
                                            throw th9;
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 1:
                next = (PreparedPart) anonymousClass1.L$2;
                it2 = (Iterator) anonymousClass1.L$1;
                ByteWriteChannel byteWriteChannel9 = (ByteWriteChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                anonymousClass13 = anonymousClass1;
                byteWriteChannel5 = byteWriteChannel9;
                headers = next.getHeaders();
                anonymousClass13.L$0 = byteWriteChannel5;
                anonymousClass13.L$1 = it2;
                anonymousClass13.L$2 = next;
                anonymousClass13.label = 2;
                if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel5, headers, 0, 0, anonymousClass13, 6, null) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                next = (PreparedPart) anonymousClass1.L$2;
                it2 = (Iterator) anonymousClass1.L$1;
                byteWriteChannel3 = (ByteWriteChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                bArr2 = FormDataContentKt.RN_BYTES;
                anonymousClass1.L$0 = byteWriteChannel3;
                anonymousClass1.L$1 = it2;
                anonymousClass1.L$2 = next;
                anonymousClass1.label = 3;
                anonymousClass15 = anonymousClass1;
                byteWriteChannel7 = byteWriteChannel3;
                if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel7, bArr2, 0, 0, anonymousClass15, 6, null) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 3:
                next = (PreparedPart) anonymousClass1.L$2;
                it2 = (Iterator) anonymousClass1.L$1;
                byteWriteChannel3 = (ByteWriteChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                if (next instanceof PreparedPart.InputPart) {
                }
                return coroutine_suspended;
            case 4:
                sourceInvoke = (AutoCloseable) anonymousClass1.L$2;
                it2 = (Iterator) anonymousClass1.L$1;
                byteWriteChannel3 = (ByteWriteChannel) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    Unit unit3 = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(sourceInvoke, null);
                    Unit unit22 = Unit.INSTANCE;
                    it3 = it2;
                    anonymousClass14 = anonymousClass1;
                    bArr = FormDataContentKt.RN_BYTES;
                    anonymousClass14.L$0 = byteWriteChannel3;
                    anonymousClass14.L$1 = it3;
                    anonymousClass14.L$2 = null;
                    anonymousClass14.label = 6;
                    if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel3, bArr, 0, 0, anonymousClass14, 6, null) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                } catch (Throwable th10) {
                    AutoCloseable autoCloseable = sourceInvoke;
                    AnonymousClass1 anonymousClass16 = anonymousClass1;
                    try {
                        throw th10;
                    } catch (Throwable th11) {
                        try {
                            AutoCloseableKt.closeFinally(autoCloseable, th10);
                            throw th11;
                        } catch (Throwable th12) {
                            th = th12;
                            anonymousClass1 = anonymousClass16;
                        }
                    }
                }
                break;
            case 5:
                it3 = (Iterator) anonymousClass1.L$1;
                byteWriteChannel6 = (ByteWriteChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                byteWriteChannel3 = byteWriteChannel6;
                anonymousClass14 = anonymousClass1;
                bArr = FormDataContentKt.RN_BYTES;
                anonymousClass14.L$0 = byteWriteChannel3;
                anonymousClass14.L$1 = it3;
                anonymousClass14.L$2 = null;
                anonymousClass14.label = 6;
                if (ByteWriteChannelOperationsKt.writeFully$default(byteWriteChannel3, bArr, 0, 0, anonymousClass14, 6, null) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 6:
                it3 = (Iterator) anonymousClass1.L$1;
                byteWriteChannel4 = (ByteWriteChannel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                anonymousClass12 = anonymousClass1;
                it = it3;
                if (it.hasNext()) {
                }
                return coroutine_suspended;
            case 7:
                byteWriteChannel8 = (ByteWriteChannel) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 8;
                } catch (Throwable th13) {
                    th = th13;
                    byteWriteChannel3 = byteWriteChannel8;
                    ByteWriteChannelOperationsKt.close(byteWriteChannel3, th);
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 9;
                }
                break;
            case 8:
            case 9:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 10:
                Throwable th14 = (Throwable) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                throw th14;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Source rawParts$lambda$3$lambda$2(byte[] bArr) {
        Buffer buffer = new Buffer();
        BytePacketBuilderKt.writeFully$default(buffer, bArr, 0, 0, 6, null);
        return buffer;
    }
}
